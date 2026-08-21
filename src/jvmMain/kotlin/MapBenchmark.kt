package org.example

import kotlinx.benchmark.*
import org.openjdk.jmh.annotations.Level
import org.openjdk.jmh.infra.IterationParams
import org.openjdk.jmh.runner.IterationType
import java.util.concurrent.TimeUnit
import kotlin.collections.withDefault

@Warmup(iterations = 40, time = 100, timeUnit = TimeUnit.MILLISECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
open class MapBenchmark {
    private val keys = List(100_000) { it }
    private val map = keys.associateWith { it * 31 + 7 }
    private val mapWithDefault = map.withDefault { 42 }
    private val maps = arrayOf(map, mapWithDefault)
    private var currentKey = keys.random()
    private var nonExistingKey = -1
    private var currentMap = maps.last()
    private var otherMap = maps.first()
    private var iterationNumber = 0

    @Param("true", "false")
    var bimorphicCallSite: Boolean = false

    @org.openjdk.jmh.annotations.Setup(Level.Iteration)
    fun selectMap(params: IterationParams) {
        when (params.type) {
            IterationType.WARMUP -> {
                currentKey = keys.random()
                if (bimorphicCallSite) {
                    otherMap = currentMap
                    currentMap = maps[iterationNumber % maps.size]
                }
                nonExistingKey = if (iterationNumber % 2 == 0) keys.last() else -keys.last()
            }

            IterationType.MEASUREMENT -> {
                currentKey = keys.last()
                nonExistingKey = -1
                currentMap = maps.last()
                otherMap = maps.first()
            }
        }
        iterationNumber++
    }

    @Benchmark
    fun getFromDefaultMap(): Int = currentMap.get(currentKey)!!

    @Benchmark
    fun getValueFromDefaultMap(): Int = currentMap.getValue(currentKey)

    @Benchmark
    fun getFromRegularMap(): Int = otherMap.get(currentKey)!!

    @Benchmark
    fun getValueFromRegularMap(): Int = otherMap.getValue(currentKey)

    @Benchmark
    fun getNonExistingValueFromDefaultMap(): Int = mapWithDefault.getValue(nonExistingKey)
}
