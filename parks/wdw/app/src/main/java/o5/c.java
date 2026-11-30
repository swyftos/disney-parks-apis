package o5;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f19729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f19730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f19733e = d.a();

    protected int a(int i6) {
        return i6 + this.f19730b.getInt(i6);
    }

    protected int b(int i6) {
        if (i6 < this.f19732d) {
            return this.f19730b.getShort(this.f19731c + i6);
        }
        return 0;
    }

    protected void c(int i6, ByteBuffer byteBuffer) {
        this.f19730b = byteBuffer;
        if (byteBuffer == null) {
            this.f19729a = 0;
            this.f19731c = 0;
            this.f19732d = 0;
        } else {
            this.f19729a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f19731c = i7;
            this.f19732d = this.f19730b.getShort(i7);
        }
    }

    protected int d(int i6) {
        int i7 = i6 + this.f19729a;
        return i7 + this.f19730b.getInt(i7) + 4;
    }

    protected int e(int i6) {
        int i7 = i6 + this.f19729a;
        return this.f19730b.getInt(i7 + this.f19730b.getInt(i7));
    }
}
