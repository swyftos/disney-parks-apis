package i5;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f17366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f17367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f17370e = d.a();

    protected int a(int i6) {
        return i6 + this.f17367b.getInt(i6);
    }

    protected int b(int i6) {
        if (i6 < this.f17369d) {
            return this.f17367b.getShort(this.f17368c + i6);
        }
        return 0;
    }

    protected void c(int i6, ByteBuffer byteBuffer) {
        this.f17367b = byteBuffer;
        if (byteBuffer == null) {
            this.f17366a = 0;
            this.f17368c = 0;
            this.f17369d = 0;
        } else {
            this.f17366a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f17368c = i7;
            this.f17369d = this.f17367b.getShort(i7);
        }
    }

    protected int d(int i6) {
        int i7 = i6 + this.f17366a;
        return i7 + this.f17367b.getInt(i7) + 4;
    }

    protected int e(int i6) {
        int i7 = i6 + this.f17366a;
        return this.f17367b.getInt(i7 + this.f17367b.getInt(i7));
    }
}
