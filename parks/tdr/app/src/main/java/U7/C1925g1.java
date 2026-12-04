package U7;

import O7.K0;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: ya.g1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: TicketSpecificCategoryExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LO7/K0;", "Landroid/content/Context;", "context", "LA9/a$s;", "b", "(LO7/K0;Landroid/content/Context;)LA9/a$s;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1925g1 {

    /* JADX INFO: renamed from: ya.g1$a */
    /* JADX INFO: compiled from: TicketSpecificCategoryExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[K0.values().length];
            try {
                iArr[K0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final A9.a.TicketDeleteNotice b(K0 k0, Context context) {
        C1346t.f(k0, "<this>");
        C1346t.f(context, "context");
        if (a.a[k0.ordinal()] != 1) {
            return null;
        }
        String string = context.getString(R.string.label_ticket_selectvp_title);
        C1346t.e(string, "getString(...)");
        String string2 = context.getString(R.string.label_ticket_selectvp_description);
        C1346t.e(string2, "getString(...)");
        return new A9.a.TicketDeleteNotice(string, string2, new Ka.a() { // from class: ya.f1
            @Override // Ka.a
            public final Object invoke() {
                return C1925g1.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c() {
        return G.a;
    }
}
