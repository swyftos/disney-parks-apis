package C0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f275e = d.a();

    protected int a(int i5) {
        return i5 + this.f272b.getInt(i5);
    }

    protected int b(int i5) {
        if (i5 < this.f274d) {
            return this.f272b.getShort(this.f273c + i5);
        }
        return 0;
    }

    protected void c(int i5, ByteBuffer byteBuffer) {
        this.f272b = byteBuffer;
        if (byteBuffer == null) {
            this.f271a = 0;
            this.f273c = 0;
            this.f274d = 0;
        } else {
            this.f271a = i5;
            int i6 = i5 - byteBuffer.getInt(i5);
            this.f273c = i6;
            this.f274d = this.f272b.getShort(i6);
        }
    }

    protected int d(int i5) {
        int i6 = i5 + this.f271a;
        return i6 + this.f272b.getInt(i6) + 4;
    }

    protected int e(int i5) {
        int i6 = i5 + this.f271a;
        return this.f272b.getInt(i6 + this.f272b.getInt(i6));
    }
}
