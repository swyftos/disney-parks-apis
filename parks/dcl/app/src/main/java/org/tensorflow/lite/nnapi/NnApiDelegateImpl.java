package org.tensorflow.lite.nnapi;

import org.tensorflow.lite.Delegate;

/* JADX INFO: loaded from: classes3.dex */
public class NnApiDelegateImpl implements Delegate, AutoCloseable {
    private long delegateHandle;

    private static native long createDelegate(int preference, String deviceName, String cacheDir, String modelToken, int maxDelegatedPartitions, boolean overrideDisallowCpu, boolean disallowCpuValue, boolean allowFp16, long nnApiSupportLibraryHandle);

    private static native void deleteDelegate(long delegateHandle);

    private static native int getNnapiErrno(long delegateHandle);

    @Override // org.tensorflow.lite.Delegate, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.delegateHandle;
        if (j != 0) {
            deleteDelegate(j);
            this.delegateHandle = 0L;
        }
    }
}
