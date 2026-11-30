package org.tensorflow.lite;

import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class TensorImpl {
    private long nativeHandle;

    private static native ByteBuffer buffer(long handle);

    private static native long create(long interpreterHandle, int tensorIndex, int subgraphIndex);

    private static native long createSignatureInputTensor(long signatureRunnerHandle, String inputName);

    private static native long createSignatureOutputTensor(long signatureRunnerHandle, String outputName);

    private static native void delete(long handle);

    private static native int dtype(long handle);

    private static native boolean hasDelegateBufferHandle(long handle);

    private static native int index(long handle);

    private static native String name(long handle);

    private static native int numBytes(long handle);

    private static native float quantizationScale(long handle);

    private static native int quantizationZeroPoint(long handle);

    private static native void readMultiDimensionalArray(long handle, Object dst);

    private static native int[] shape(long handle);

    private static native int[] shapeSignature(long handle);

    private static native void writeDirectBuffer(long handle, Buffer src);

    private static native void writeMultiDimensionalArray(long handle, Object src);

    private static native void writeScalar(long handle, Object src);

    void close() {
        delete(this.nativeHandle);
        this.nativeHandle = 0L;
    }
}
