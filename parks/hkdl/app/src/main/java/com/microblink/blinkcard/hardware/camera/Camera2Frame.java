package com.microblink.blinkcard.hardware.camera;

import java.nio.ByteBuffer;
import xg0.a;
import xg0.r1;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class Camera2Frame extends r1 {
    public Camera2Frame(a aVar) {
        super(aVar);
    }

    private static native long initializeNativeCamera2Frame(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    private static native double nativeGetCamera2FrameQuality(long j);

    private static native void terminateNativeCamera2Frame(long j);

    private static native void updateNativeCamera2Frame(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    @Override // xg0.r1
    public final double i(long j) {
        return nativeGetCamera2FrameQuality(j);
    }

    @Override // xg0.r1
    public final void j(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9) {
        updateNativeCamera2Frame(j, i, i2, z, z2, i3, f, f2, f3, f4, byteBuffer, i4, i5, byteBuffer2, i6, i7, byteBuffer3, i8, i9);
    }

    @Override // xg0.r1
    public final void k(long j) {
        terminateNativeCamera2Frame(j);
    }

    @Override // xg0.r1
    public final long l(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9) {
        return initializeNativeCamera2Frame(j, i, i2, z, z2, i3, f, f2, f3, f4, byteBuffer, i4, i5, byteBuffer2, i6, i7, byteBuffer3, i8, i9);
    }
}
