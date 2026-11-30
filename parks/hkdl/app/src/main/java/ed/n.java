package ed;

import com.adobe.marketing.mobile.MobilePrivacyStatus;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class n {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MobilePrivacyStatus.values().length];
            a = iArr;
            try {
                iArr[MobilePrivacyStatus.OPT_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MobilePrivacyStatus.OPT_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public void d(MobilePrivacyStatus mobilePrivacyStatus) {
        int i = a.a[mobilePrivacyStatus.ordinal()];
        if (i == 1) {
            a();
        } else if (i != 2) {
            f();
        } else {
            f();
            b();
        }
    }

    public abstract boolean e(d dVar);

    public abstract void f();
}
