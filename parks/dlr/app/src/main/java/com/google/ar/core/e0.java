package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class e0 extends com.google.ar.core.dependencies.a {
    private final long a;
    private final int b;
    final /* synthetic */ ArImage c;

    public e0(ArImage arImage, long j, int i) {
        this.c = arImage;
        this.a = j;
        this.b = i;
    }

    @Override // android.media.Image.Plane
    public final ByteBuffer getBuffer() {
        ArImage arImage = this.c;
        return arImage.c(arImage.n().nativeWrapperHandle, this.a, this.b).asReadOnlyBuffer();
    }

    @Override // android.media.Image.Plane
    public final int getPixelStride() {
        ArImage arImage = this.c;
        int iB = arImage.b(arImage.n().nativeWrapperHandle, this.a, this.b);
        if (iB != -1) {
            return iB;
        }
        throw new FatalException("Unknown error in ArImage.Plane.getPixelStride().");
    }

    @Override // android.media.Image.Plane
    public final int getRowStride() {
        ArImage arImage = this.c;
        int iA = arImage.a(arImage.n().nativeWrapperHandle, this.a, this.b);
        if (iA != -1) {
            return iA;
        }
        throw new FatalException("Unknown error in ArImage.Plane.getRowStride().");
    }
}
