package org.example

import kotlinx.benchmark.*
import kotlin.collections.withDefault

@Warmup(iterations = 5, time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = BenchmarkTimeUnit.SECONDS)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(BenchmarkTimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
open class CommonMapBenchmark {
    private val keys = List(100_000) { it }
    private val map = keys.associateWith { it * 31 + 7 }
    private val mapWithDefault = map.withDefault { 42 }
    private val maps = arrayOf(map, mapWithDefault)
    private var currentKey = keys.last()
    private var nonExistingKey = -1
    private var currentMap = maps.last()
    private var otherMap = maps.first()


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
