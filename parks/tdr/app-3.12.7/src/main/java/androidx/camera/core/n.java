package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p261u.H;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface n extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        int a();

        ByteBuffer b();

        int c();
    }

    H K0();

    void Q(Rect rect);

    Image Q0();

    @Override // java.lang.AutoCloseable
    void close();

    int e();

    int g();

    int j();

    @SuppressLint({"ArrayReturn"})
    a[] j0();
}
