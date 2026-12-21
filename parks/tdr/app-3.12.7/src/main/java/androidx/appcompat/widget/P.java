package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16096a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16097b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16098c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16099d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16100e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16101f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16102g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16103h = false;

    P() {
    }

    public int a() {
        return this.f16102g ? this.f16096a : this.f16097b;
    }

    public int b() {
        return this.f16096a;
    }

    public int c() {
        return this.f16097b;
    }

    public int d() {
        return this.f16102g ? this.f16097b : this.f16096a;
    }

    public void e(int i10, int i11) {
        this.f16103h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f16100e = i10;
            this.f16096a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f16101f = i11;
            this.f16097b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f16102g) {
            return;
        }
        this.f16102g = z10;
        if (!this.f16103h) {
            this.f16096a = this.f16100e;
            this.f16097b = this.f16101f;
            return;
        }
        if (z10) {
            int i10 = this.f16099d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f16100e;
            }
            this.f16096a = i10;
            int i11 = this.f16098c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f16101f;
            }
            this.f16097b = i11;
            return;
        }
        int i12 = this.f16098c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f16100e;
        }
        this.f16096a = i12;
        int i13 = this.f16099d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f16101f;
        }
        this.f16097b = i13;
    }

    public void g(int i10, int i11) {
        this.f16098c = i10;
        this.f16099d = i11;
        this.f16103h = true;
        if (this.f16102g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f16096a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f16097b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f16096a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f16097b = i11;
        }
    }
}
