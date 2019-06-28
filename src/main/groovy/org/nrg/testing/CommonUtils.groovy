package org.nrg.testing

import org.apache.commons.lang3.StringUtils
import org.apache.commons.lang3.time.StopWatch

import java.text.SimpleDateFormat

@SuppressWarnings('unused')
class CommonUtils {

    private static final String TIMESTAMP_FORMATTER = 'yyyyMMdd_HHmmss"'

    static String formatUrl(Object... components) {
        components.collect { component ->
            StringUtils.strip(component.toString(), '/')
        }.join('/')
    }

    static String getTimestamp() {
        getTimestamp(TIMESTAMP_FORMATTER)
    }

    static String getTimestamp(String format) {
        new SimpleDateFormat(format).format(new Date())
    }

    static String replaceEach(String base, Map<String, String> replacements) {
        StringUtils.replaceEach(base, replacements.keySet() as String[], replacements.values() as String[])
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

    @Deprecated
    static <T> T last(T[] input) {
        return input[input.length - 1]
    }

    static <T> Collection<T> ofType(Collection<? super T> superList, Class<T> type) {
        superList.findAll { entry ->
            type.isInstance(entry)
        } as Collection<T>
    }

}
