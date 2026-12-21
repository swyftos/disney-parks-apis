package B0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f435e = d.a();

    protected int a(int i10) {
        return i10 + this.f432b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f434d) {
            return this.f432b.getShort(this.f433c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f432b = byteBuffer;
        if (byteBuffer == null) {
            this.f431a = 0;
            this.f433c = 0;
            this.f434d = 0;
        } else {
            this.f431a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f433c = i11;
            this.f434d = this.f432b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f431a;
        return i11 + this.f432b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f431a;
        return this.f432b.getInt(i11 + this.f432b.getInt(i11));
    }
}
