package o5;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f20384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f20385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f20388e = d.a();

    protected int a(int i6) {
        return i6 + this.f20385b.getInt(i6);
    }

    protected int b(int i6) {
        if (i6 < this.f20387d) {
            return this.f20385b.getShort(this.f20386c + i6);
        }
        return 0;
    }

    protected void c(int i6, ByteBuffer byteBuffer) {
        this.f20385b = byteBuffer;
        if (byteBuffer == null) {
            this.f20384a = 0;
            this.f20386c = 0;
            this.f20387d = 0;
        } else {
            this.f20384a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f20386c = i7;
            this.f20387d = this.f20385b.getShort(i7);
        }
    }

    protected int d(int i6) {
        int i7 = i6 + this.f20384a;
        return i7 + this.f20385b.getInt(i7) + 4;
    }

    protected int e(int i6) {
        int i7 = i6 + this.f20384a;
        return this.f20385b.getInt(i7 + this.f20385b.getInt(i7));
    }
}
