package org.nrg.testing

import org.apache.commons.lang3.time.StopWatch

import java.text.SimpleDateFormat

class TimeUtils {

    public static final String TIMESTAMP_FORMATTER = 'yyyyMMdd_HHmmss'

    static String getTimestamp() {
        getTimestamp(TIMESTAMP_FORMATTER)
    }

    static String getTimestamp(String format) {
        getTimestamp(format, new Date())
    }

    static String getTimestamp(String format, Date date) {
        new SimpleDateFormat(format).format(date)
    }

    /**
     * Use VERY sparingly (although there certainly are legitimate uses, like when you know XNAT takes X time to do something)
     * @param millis time to wait, in milliseconds
     */
    static void sleep(long millis) {
        Thread.sleep(millis)
    }

    static StopWatch launchStopWatch() {
        final StopWatch stopWatch = new StopWatch()
        stopWatch.start()
        stopWatch
    }

    static void checkStopWatch(StopWatch stopWatch, int timeout, String failureMessage) {
        if (maxTimeReached(stopWatch, timeout)) {
            throw new AssertionError(failureMessage)
        }
    }

    static boolean maxTimeReached(StopWatch stopWatch, int timeout) {
        stopWatch.getTime() / 1000.0 > timeout
    }

}
