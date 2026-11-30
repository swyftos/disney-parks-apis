package rrdmyaixwdidvtq;

import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰνν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/NotApplicable;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "()V", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0294 implements InterfaceC0297 {

    /* JADX INFO: renamed from: С0421ССС04210421, reason: contains not printable characters */
    public static final C0294 f2745042104210421;

    /* JADX INFO: renamed from: Ѫ046AѪѪѪѪѪ, reason: contains not printable characters */
    public static int f2746046A = 1;

    /* JADX INFO: renamed from: ѪѪ046AѪѪѪѪ, reason: contains not printable characters */
    public static int f2747046A = 2;

    /* JADX INFO: renamed from: ѵ0475ѵ0475047504750475, reason: contains not printable characters */
    public static int f274804750475047504750475 = 32;

    /* JADX INFO: renamed from: ѵѵ04750475047504750475, reason: contains not printable characters */
    public static int f274904750475047504750475;

    static {
        int i = f274804750475047504750475;
        if ((i * (f2746046A + i)) % f2747046A != 0) {
            f274804750475047504750475 = m9282046A046A();
            f274904750475047504750475 = 2;
        }
        f2745042104210421 = new C0294();
        int i2 = f274804750475047504750475;
        if (((f2746046A + i2) * i2) % f2747046A != m9283046A046A()) {
            f274804750475047504750475 = 56;
            f274904750475047504750475 = m9282046A046A();
        }
    }

    private C0294() {
    }

    /* JADX INFO: renamed from: Ѫ046A046AѪѪѪѪ, reason: contains not printable characters */
    public static int m9282046A046A() {
        return 53;
    }

    /* JADX INFO: renamed from: Ѫ046AѪ046AѪѪѪ, reason: contains not printable characters */
    public static int m9283046A046A() {
        return 0;
    }

    /* JADX INFO: renamed from: ѪѪѪ046AѪѪѪ, reason: contains not printable characters */
    public static int m9284046A() {
        return 2;
    }

    public String toString() {
        int i = f274804750475047504750475;
        if (((f2746046A + i) * i) % f2747046A != f274904750475047504750475) {
            f274804750475047504750475 = m9282046A046A();
            f274904750475047504750475 = m9282046A046A();
            int i2 = f274804750475047504750475;
            if ((i2 * (f2746046A + i2)) % m9284046A() != 0) {
                f274804750475047504750475 = 90;
                f274904750475047504750475 = m9282046A046A();
            }
        }
        return "Not Applicable";
    }
}
