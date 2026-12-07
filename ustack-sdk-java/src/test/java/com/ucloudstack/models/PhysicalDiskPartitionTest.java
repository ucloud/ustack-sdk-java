package com.ucloudstack.models;

import static org.junit.Assert.assertEquals;

import com.google.gson.Gson;
import org.junit.Test;

public class PhysicalDiskPartitionTest {

    @Test
    public void parsesPartitionSizesLargerThanIntegerMaxValue() {
        // 该容量值来自真实接口响应，超过 Integer 上限但可由 Long 表示。
        PhysicalDiskPartition partition =
                new Gson().fromJson(
                        "{\"Size\":477711302656,\"Used\":477711302656}",
                        PhysicalDiskPartition.class);

        assertEquals(Long.valueOf(477711302656L), partition.getSize());
        assertEquals(Long.valueOf(477711302656L), partition.getUsed());
    }
}
