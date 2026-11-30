package com.looksery.sdk.motion;

import com.looksery.sdk.DeviceMotionTracker;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class DeviceMotionDelegateDeviceMotionListener implements DeviceMotionTracker.DeviceMotionListener {
    private volatile long mNativeHandle;

    private native void nativeOnDeviceMotion(long j, long[] jArr, float[] fArr, float[] fArr2);

    public synchronized void attachToNative(long j) {
        if (this.mNativeHandle != 0) {
            throw new IllegalStateException("attached already");
        }
        this.mNativeHandle = j;
    }

    public synchronized void detachFromNative() {
        this.mNativeHandle = 0L;
    }

    @Override // com.looksery.sdk.DeviceMotionTracker.DeviceMotionListener
    public synchronized void onDeviceMotion(long[] jArr, float[] fArr, float[] fArr2) throws Throwable {
        DeviceMotionDelegateDeviceMotionListener deviceMotionDelegateDeviceMotionListener;
        try {
            try {
                if (this.mNativeHandle != 0) {
                    deviceMotionDelegateDeviceMotionListener = this;
                    deviceMotionDelegateDeviceMotionListener.nativeOnDeviceMotion(this.mNativeHandle, jArr, fArr, fArr2);
                } else {
                    deviceMotionDelegateDeviceMotionListener = this;
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }
}
