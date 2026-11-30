package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b4 {
    public final a9 a;
    public com.contentsquare.android.core.features.config.model.a b;
    public dj.d c;
    public final aj.c d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dj.d.values().length];
            try {
                iArr[dj.d.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dj.d.CONNECTIVITY_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dj.d.WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public b4(dj.e eVar, a9 a9Var) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
        this.b = com.contentsquare.android.core.features.config.model.a.HIGH;
        this.c = eVar.c();
        this.d = new aj.c("QualityChangeProvider");
    }
}
