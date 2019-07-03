package org.nrg.testing

import org.testng.annotations.Test

import static org.testng.AssertJUnit.assertEquals

class TestTimeUtils {

    @Test
    void testTimestampFormatter() {
        assertEquals('20190702_163324', TimeUtils.getTimestamp(TimeUtils.TIMESTAMP_FORMATTER, new Date(119, 6, 2, 16, 33, 24)))
    }

}
