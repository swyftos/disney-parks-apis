package org.chromium.base;

import internal.org.jni_zero.CalledByNative;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@FunctionalInterface
public interface Callback<T> {

    public static abstract class Helper {
        @CalledByNative
        static void onBooleanResultFromNative(Callback callback, boolean z) {
            callback.onResult(Boolean.valueOf(z));
        }

        @CalledByNative
        static void onIntResultFromNative(Callback callback, int i) {
            callback.onResult(Integer.valueOf(i));
        }

        @CalledByNative
        static void onLongResultFromNative(Callback callback, long j) {
            callback.onResult(Long.valueOf(j));
        }

        @CalledByNative
        static void onObjectResultFromNative(Callback callback, Object obj) {
            callback.onResult(obj);
        }

        @CalledByNative
        static void onOptionalStringResultFromNative(Callback<Optional<String>> callback, boolean z, String str) {
            callback.onResult(z ? Optional.of(str) : Optional.empty());
        }

        @CalledByNative
        static void onTimeResultFromNative(Callback callback, long j) {
            callback.onResult(Long.valueOf(j));
        }

        @CalledByNative
        static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }

    void onResult(T t);
}
