package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.util.j;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class BmObject implements AutoCloseable {
    private static final boolean DEBUG = false;
    private boolean isRelease;
    private String mName;
    protected final int mObjType;
    private String mTag;
    protected final long nativeInstance;

    class a implements Runnable {
        final /* synthetic */ long a;

        a(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            BmFinalizerObject.a(this.a);
        }
    }

    private BmObject() {
        this.mName = "";
        this.mTag = "";
        this.isRelease = false;
        this.mObjType = 0;
        this.nativeInstance = 0L;
    }

    private synchronized void dispose() {
        long j = this.nativeInstance;
        if (j != 0 && !this.isRelease) {
            this.isRelease = true;
            j.b().submit(new a(j));
        }
    }

    private static native void nativeFinalizer(long j);

    private static native boolean nativeSetLayerTag(long j, String str);

    private void printDebugFinalize() {
    }

    private void printDebugNew() {
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        try {
            dispose();
        } catch (Throwable unused) {
        }
    }

    public String getName() {
        return this.mName;
    }

    public long getNativeInstance() {
        if (this.isRelease) {
            return 0L;
        }
        return this.nativeInstance;
    }

    public int getObjType() {
        return this.mObjType;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean setLayerTag(String str) {
        return nativeSetLayerTag(this.nativeInstance, str);
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public BmObject(int i, long j) {
        this.mName = "";
        this.mTag = "";
        this.isRelease = false;
        this.mObjType = i;
        this.nativeInstance = j;
    }
}
