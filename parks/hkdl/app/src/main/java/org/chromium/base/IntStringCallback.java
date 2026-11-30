package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface IntStringCallback {
    @CalledByNative
    void onResult(int i, String str);
}
