package org.nrg.testing

import org.testng.annotations.Test

import static org.testng.AssertJUnit.assertEquals

class TestFileIOUtils {

    @Test
    void testMD5() {
        assertEquals('2c5b6738324c29dbb58d0a7111c8ce32', FileIOUtils.calculateMD5(FileIOUtils.loadTestResource('testfile.txt')))
    }

}
