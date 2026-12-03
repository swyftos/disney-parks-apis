package M8;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;

/* JADX INFO: compiled from: ServiceType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\u0006j\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"LM8/d;", "", "<init>", "(Ljava/lang/String;I)V", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "b", "()Ljava/util/List;", "", "g", "()Ljava/lang/String;", "a", "c", "d", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum d {
    STANDBY_PASS,
    ENTRY_REQUEST,
    PREMIER_ACCESS,
    PRIORITY_PASS,
    MOBILE_ORDER;

    private static final /* synthetic */ Ea.a g = Ea.b.a(a());

    /* JADX INFO: compiled from: ServiceType.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> b() {
        int i = a.a[ordinal()];
        if (i == 1) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.f();
        }
        if (i == 2) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.c();
        }
        if (i == 3) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.d();
        }
        if (i == 4) {
            return jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.e();
        }
        if (i == 5) {
            return C1321q.k();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String g() {
        int i = a.a[ordinal()];
        if (i == 1) {
            return "StandbyPass_CategorySelect";
        }
        if (i == 2) {
            return "EntryRequest_CategorySelect";
        }
        if (i == 3) {
            return "DisneyPremierAccess_CategorySelect";
        }
        if (i == 4) {
            return "PriorityPass_CategorySelect";
        }
        if (i == 5) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
