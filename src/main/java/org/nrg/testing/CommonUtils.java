package org.nrg.testing;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.StopWatch;

import java.text.SimpleDateFormat;
import java.util.*;

@SuppressWarnings("unused")
public class CommonUtils {

    private static final SimpleDateFormat TIMESTAMP_FORMATTER = new SimpleDateFormat("yyyyMMdd_HHmmss");

    public static String formatUrl(Object... components) {
        final String[] stringComponents = new String[components.length];

        for (int i = 0; i < components.length; i++) {
            stringComponents[i] = String.valueOf(components[i]);
        }
        final String[] trimmedComponents = StringUtils.stripAll(stringComponents, "/");

        return StringUtils.join(trimmedComponents, "/");
    }

    public static String getTimestamp() {
        return TIMESTAMP_FORMATTER.format(new Date());
    }

    public static String getTimestamp(String format) {
        return new SimpleDateFormat(format).format(new Date());
    }

    public static void sleep(long millis) {
        // <b>Use VERY sparingly (although there certainly are legitimate uses, like when you know XNAT takes X time to do something)</b>
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ie) {
            throw new RuntimeException("Thread.sleep broke.");
        }
    }

    public static StopWatch launchStopWatch() {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        return stopWatch;
    }

    public static void checkStopWatch(StopWatch stopWatch, int timeout, String failureMessage) {
        if (stopWatch.getTime()/1000.0 > timeout) {
            throw new AssertionError(failureMessage);
        }
    }

    public static boolean maxTimeReached(StopWatch stopWatch, int timeout) {
        return stopWatch.getTime() / 1000.0 > timeout;
    }

    @SafeVarargs
    public static <T> Set<T> newHashSet(T... elements) {
        Set<T> set = new HashSet<>();
        Collections.addAll(set, elements);
        return set;
    }

    public static <T> T last(T[] input) {
        return input[input.length - 1];
    }

    @SuppressWarnings("unchecked")
    public static <T> Collection<T> ofType(Collection<? super T> superList, Class<T> type) {
        final List<T> sublist = new ArrayList<>();
        for (Object o : superList) {
            if (type.isInstance(o)) sublist.add((T)o);
        }
        return sublist;
    }

}
