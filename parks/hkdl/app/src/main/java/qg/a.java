package qg;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a {

    /* JADX INFO: renamed from: qg.a$a, reason: collision with other inner class name */
    public interface InterfaceC0236a {
        byte[] a(int i);

        Bitmap b(int i, int i2, Bitmap.Config config);

        void c(Bitmap bitmap);

        int[] d(int i);

        void e(byte[] bArr);

        void f(int[] iArr);
    }

    void a();

    void b(Bitmap.Config config);

    void c();

    void clear();

    int d();

    int e();

    Bitmap f();

    int g();

    ByteBuffer getData();

    int h();

    int i();
}
