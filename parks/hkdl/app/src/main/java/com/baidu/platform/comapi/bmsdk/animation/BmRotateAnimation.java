package com.baidu.platform.comapi.bmsdk.animation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BmRotateAnimation extends BmAnimation {
    private float a;
    private float b;

    public BmRotateAnimation(float f, float f2) {
        super(84, nativeCreate());
        this.a = f;
        this.b = f2;
        nativeBuildAnimation(this.nativeInstance, f, f2);
    }

    private static native boolean nativeBuildAnimation(long j, float f, float f2);

    private static native long nativeCreate();
}
