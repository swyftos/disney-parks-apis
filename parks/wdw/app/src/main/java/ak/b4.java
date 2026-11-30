package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b4 {

    @NotNull
    public final a9 a;

    @NotNull
    public com.contentsquare.android.core.features.config.model.a b;

    @NotNull
    public fj.d c;

    @NotNull
    public final cj.c d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fj.d.values().length];
            try {
                iArr[fj.d.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fj.d.CONNECTIVITY_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[fj.d.WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public b4(@NotNull fj.e eVar, @NotNull a9 a9Var) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
        this.b = com.contentsquare.android.core.features.config.model.a.HIGH;
        this.c = eVar.c();
        this.d = new cj.c("QualityChangeProvider");
    }
}
