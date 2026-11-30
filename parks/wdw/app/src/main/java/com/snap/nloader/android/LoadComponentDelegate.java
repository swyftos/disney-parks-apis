package com.snap.nloader.android;

/* JADX INFO: loaded from: classes31.dex */
public interface LoadComponentDelegate {

    public static class DlopenHandle {
        final long handle;
        final String loadName;

        public DlopenHandle(long j, String str) {
            this.handle = j;
            this.loadName = str;
        }
    }

    DlopenHandle getDlopenHandle(String str);

    void loadLibrary(String str);
}
