package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p098u.H;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface n extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        int a();

        ByteBuffer b();

        int c();
    }

    H J0();

    void N(Rect rect);

    Image Q0();

    @Override // java.lang.AutoCloseable
    void close();

    int e();

    int g();

    @SuppressLint({"ArrayReturn"})
    a[] g0();

    int j();
}
