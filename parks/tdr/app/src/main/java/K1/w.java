package K1;

import N0.C0574a;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitTargetBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f2613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2614e;

    public w(int i5, int i6) {
        this.f2610a = i5;
        byte[] bArr = new byte[i6 + 3];
        this.f2613d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i5, int i6) {
        if (this.f2611b) {
            int i7 = i6 - i5;
            byte[] bArr2 = this.f2613d;
            int length = bArr2.length;
            int i8 = this.f2614e;
            if (length < i8 + i7) {
                this.f2613d = Arrays.copyOf(bArr2, (i8 + i7) * 2);
            }
            System.arraycopy(bArr, i5, this.f2613d, this.f2614e, i7);
            this.f2614e += i7;
        }
    }

    public boolean b(int i5) {
        if (!this.f2611b) {
            return false;
        }
        this.f2614e -= i5;
        this.f2611b = false;
        this.f2612c = true;
        return true;
    }

    public boolean c() {
        return this.f2612c;
    }

    public void d() {
        this.f2611b = false;
        this.f2612c = false;
    }

    public void e(int i5) {
        C0574a.g(!this.f2611b);
        boolean z4 = i5 == this.f2610a;
        this.f2611b = z4;
        if (z4) {
            this.f2614e = 3;
            this.f2612c = false;
        }
    }
}
