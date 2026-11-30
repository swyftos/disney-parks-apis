package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.snap.camerakit.ImageProcessor;
import java.io.Closeable;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bn3 implements Closeable {
    public final TextureView a;
    public final ImageProcessor b;
    public final Set c;
    public final ImageProcessor.c.f d;
    public final AtomicReference e;

    public bn3(ImageProcessor imageProcessor, TextureView textureView, Set set) throws IOException {
        ImageProcessor.c.f fVar = ImageProcessor.c.f.PREVIEW;
        vc0.j(textureView, "textureView");
        vc0.j(imageProcessor, "imageProcessor");
        vc0.j(set, "imageProcessorOutputOptions");
        vc0.j(fVar, "imageProcessorOutputPurpose");
        this.a = textureView;
        this.b = imageProcessor;
        this.c = set;
        this.d = fVar;
        AtomicReference atomicReference = new AtomicReference();
        this.e = atomicReference;
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null && ((Closeable) atomicReference.get()) == null) {
            Closeable closeableConnectOutput = imageProcessor.connectOutput(dk0.b.f(surfaceTexture, fVar, 0, 4, (Object) null), set);
            while (!a0.d1.a(this.e, (Object) null, closeableConnectOutput)) {
                Closeable closeable = (Closeable) this.e.getAndSet(null);
                if (closeable != null) {
                    closeable.close();
                }
            }
        }
        textureView.setSurfaceTextureListener(new cc3(this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Closeable closeable = (Closeable) this.e.getAndSet(null);
        if (closeable != null) {
            closeable.close();
        }
        this.a.setSurfaceTextureListener(null);
    }
}
