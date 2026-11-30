package com.disney.wdpro.tangram.util;

import com.disney.wdpro.tangram.TangramBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LogUtils {
    private static final String GLOBAL_TAG = "Tangram";
    private static LogDelegate sDefaultLogDelegate = new DefaultLogDelegate();

    static class DefaultLogDelegate implements LogDelegate {
        DefaultLogDelegate() {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void d(String str, String str2) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void e(String str, String str2) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void e(String str, String str2, Throwable th) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void i(String str, String str2) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void v(String str, String str2) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void w(String str, String str2) {
        }

        @Override // com.disney.wdpro.tangram.util.LogUtils.LogDelegate
        public void w(String str, String str2, Throwable th) {
        }
    }

    interface LogDelegate {
        void d(String str, String str2);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th);

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);

        void w(String str, String str2, Throwable th);
    }

    public static void d(String str, String str2) {
        if (TangramBuilder.isPrintLog()) {
            sDefaultLogDelegate.d(globalTag(str), str2);
        }
    }

    public static void e(String str, String str2) {
        sDefaultLogDelegate.e(globalTag(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        sDefaultLogDelegate.e(globalTag(str), str2, th);
    }

    private static String globalTag(String str) {
        return "Tangram[" + str + "]";
    }

    public static void i(String str, String str2) {
        if (TangramBuilder.isPrintLog()) {
            sDefaultLogDelegate.i(globalTag(str), str2);
        }
    }

    public static void setLogDelegate(LogDelegate logDelegate) {
        if (logDelegate == null) {
            throw new RuntimeException("LogDelegate should not be null");
        }
        sDefaultLogDelegate = logDelegate;
    }

    public static void v(String str, String str2) {
        if (TangramBuilder.isPrintLog()) {
            sDefaultLogDelegate.v(globalTag(str), str2);
        }
    }

    public static void w(String str, String str2) {
        if (TangramBuilder.isPrintLog()) {
            sDefaultLogDelegate.w(globalTag(str), str2);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (TangramBuilder.isPrintLog()) {
            sDefaultLogDelegate.w(globalTag(str), str2, th);
        }
    }
}
