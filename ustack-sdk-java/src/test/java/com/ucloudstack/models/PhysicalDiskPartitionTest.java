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

    @Test
    public void parsesOtherLargeCapacityFields() {
        // 覆盖服务端使用 64 位容量字段的 OSD、逻辑卷、文件和磁盘位置信息。
        Gson gson = new Gson();
        OSDStat osd = gson.fromJson("{\"Size\":477711302656,\"Used\":477711302656}", OSDStat.class);
        LogicalVolume logicalVolume =
                gson.fromJson("{\"LVMSize\":477711302656}", LogicalVolume.class);
        FileInfo file = gson.fromJson("{\"Size\":477711302656}", FileInfo.class);
        Location location = gson.fromJson("{\"Size\":477711302656}", Location.class);

        assertEquals(Long.valueOf(477711302656L), osd.getSize());
        assertEquals(Long.valueOf(477711302656L), osd.getUsed());
        assertEquals(Long.valueOf(477711302656L), logicalVolume.getLVMSize());
        assertEquals(Long.valueOf(477711302656L), file.getSize());
        assertEquals(Long.valueOf(477711302656L), location.getSize());
    }
}
