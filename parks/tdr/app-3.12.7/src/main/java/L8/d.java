package L8;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;

/* JADX INFO: compiled from: ServiceType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\u0006j\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"LL8/d;", "", "<init>", "(Ljava/lang/String;I)V", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "b", "()Ljava/util/List;", "", "g", "()Ljava/lang/String;", "a", "c", "d", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum d {
    STANDBY_PASS,
    ENTRY_REQUEST,
    PREMIER_ACCESS,
    PRIORITY_PASS,
    MOBILE_ORDER;


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f7302g = Ea.b.a(a());

    /* JADX INFO: compiled from: ServiceType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7303a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.STANDBY_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.PREMIER_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.PRIORITY_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.MOBILE_ORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f7303a = iArr;
        }
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> b() {
        int i10 = a.f7303a[ordinal()];
        if (i10 == 1) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.f();
        }
        if (i10 == 2) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.c();
        }
        if (i10 == 3) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.d();
        }
        if (i10 == 4) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.e();
        }
        if (i10 == 5) {
            return C4423q.k();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String g() {
        int i10 = a.f7303a[ordinal()];
        if (i10 == 1) {
            return "StandbyPass_CategorySelect";
        }
        if (i10 == 2) {
            return "EntryRequest_CategorySelect";
        }
        if (i10 == 3) {
            return "DisneyPremierAccess_CategorySelect";
        }
        if (i10 == 4) {
            return "PriorityPass_CategorySelect";
        }
        if (i10 == 5) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
