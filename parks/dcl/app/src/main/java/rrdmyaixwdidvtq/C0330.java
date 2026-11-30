package rrdmyaixwdidvtq;

import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννΰΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/Unsupported;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "()V", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0330 implements InterfaceC0297 {

    /* JADX INFO: renamed from: СС04210421С04210421, reason: contains not printable characters */
    public static final C0330 f29520421042104210421;

    /* JADX INFO: renamed from: Ѫ046A046AѪѪ046AѪ, reason: contains not printable characters */
    public static int f2953046A046A046A = 1;

    /* JADX INFO: renamed from: ѪѪ046A046AѪ046AѪ, reason: contains not printable characters */
    public static int f2954046A046A046A = 0;

    /* JADX INFO: renamed from: ѪѪ046AѪѪ046AѪ, reason: contains not printable characters */
    public static int f2955046A046A = 96;

    /* JADX INFO: renamed from: ѪѪѪ046AѪ046AѪ, reason: contains not printable characters */
    public static int f2956046A046A = 2;

    static {
        C0330 c0330 = new C0330();
        int i = f2955046A046A;
        if (((f2953046A046A046A + i) * i) % f2956046A046A != m9449046A046A046A046A()) {
            f2955046A046A = m9450046A046A046A();
            f2954046A046A046A = m9450046A046A046A();
        }
        f29520421042104210421 = c0330;
    }

    private C0330() {
    }

    /* JADX INFO: renamed from: Ѫ046A046A046AѪ046AѪ, reason: contains not printable characters */
    public static int m9449046A046A046A046A() {
        return 0;
    }

    /* JADX INFO: renamed from: Ѫ046AѪ046AѪ046AѪ, reason: contains not printable characters */
    public static int m9450046A046A046A() {
        return 18;
    }

    public String toString() {
        int i = f2955046A046A;
        int i2 = i * (f2953046A046A046A + i);
        int i3 = f2956046A046A;
        if (i2 % i3 != 0) {
            f2955046A046A = 26;
            f2953046A046A046A = 91;
        }
        int i4 = f2955046A046A;
        if ((i4 * (f2953046A046A046A + i4)) % i3 != 0) {
            f2955046A046A = m9450046A046A046A();
            f2953046A046A046A = 29;
        }
        return "Unsupported";
    }
}
