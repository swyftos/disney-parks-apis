package J1;

import M0.C1466a;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitTargetBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f4168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4169e;

    public w(int i10, int i11) {
        this.f4165a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f4168d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i10, int i11) {
        if (this.f4166b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f4168d;
            int length = bArr2.length;
            int i13 = this.f4169e;
            if (length < i13 + i12) {
                this.f4168d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f4168d, this.f4169e, i12);
            this.f4169e += i12;
        }
    }

    public boolean b(int i10) {
        if (!this.f4166b) {
            return false;
        }
        this.f4169e -= i10;
        this.f4166b = false;
        this.f4167c = true;
        return true;
    }

    public boolean c() {
        return this.f4167c;
    }

    public void d() {
        this.f4166b = false;
        this.f4167c = false;
    }

    public void e(int i10) {
        C1466a.g(!this.f4166b);
        boolean z10 = i10 == this.f4165a;
        this.f4166b = z10;
        if (z10) {
            this.f4169e = 3;
            this.f4167c = false;
        }
    }
}
