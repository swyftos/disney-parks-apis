package org.slf4j;

import java.io.Closeable;
import java.util.Deque;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.SubstituteServiceProvider;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: loaded from: classes10.dex */
public class MDC {
    private static final String MDC_APAPTER_CANNOT_BE_NULL_MESSAGE = "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA";
    static MDCAdapter a;

    public static class MDCCloseable implements Closeable {
        private final String key;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.remove(this.key);
        }

        private MDCCloseable(String str) {
            this.key = str;
        }
    }

    private MDC() {
    }

    static void a(MDCAdapter mDCAdapter) {
        if (mDCAdapter == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        a = mDCAdapter;
    }

    public static void clear() {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        getMDCAdapter().clear();
    }

    private static void emitTemporaryMDCAdapterWarningIfNeeded(SLF4JServiceProvider sLF4JServiceProvider) {
        if (sLF4JServiceProvider instanceof SubstituteServiceProvider) {
            Reporter.info("Temporary mdcAdapter given by SubstituteServiceProvider.");
            Reporter.info("This mdcAdapter will be replaced after backend initialization has completed.");
        }
    }

    public static String get(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() != null) {
            return getMDCAdapter().get(str);
        }
        throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
    }

    public static Map<String, String> getCopyOfContextMap() {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().getCopyOfContextMap();
        }
        throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
    }

    public static MDCAdapter getMDCAdapter() {
        if (a == null) {
            a = getMDCAdapterGivenByProvider();
        }
        return a;
    }

    private static MDCAdapter getMDCAdapterGivenByProvider() {
        SLF4JServiceProvider sLF4JServiceProviderE = LoggerFactory.e();
        if (sLF4JServiceProviderE != null) {
            MDCAdapter mDCAdapter = sLF4JServiceProviderE.getMDCAdapter();
            emitTemporaryMDCAdapterWarningIfNeeded(sLF4JServiceProviderE);
            return mDCAdapter;
        }
        Reporter.error("Failed to find provider.");
        Reporter.error("Defaulting to no-operation MDCAdapter implementation.");
        return new NOPMDCAdapter();
    }

    public static String popByKey(String str) {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().popByKey(str);
        }
        throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
    }

    public static void pushByKey(String str, String str2) {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        getMDCAdapter().pushByKey(str, str2);
    }

    public static void put(String str, String str2) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        getMDCAdapter().put(str, str2);
    }

    public static MDCCloseable putCloseable(String str, String str2) throws IllegalArgumentException {
        put(str, str2);
        return new MDCCloseable(str);
    }

    public static void remove(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        getMDCAdapter().remove(str);
    }

    public static void setContextMap(Map<String, String> map) {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
        }
        getMDCAdapter().setContextMap(map);
    }

    public Deque<String> getCopyOfDequeByKey(String str) {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().getCopyOfDequeByKey(str);
        }
        throw new IllegalStateException(MDC_APAPTER_CANNOT_BE_NULL_MESSAGE);
    }
}
