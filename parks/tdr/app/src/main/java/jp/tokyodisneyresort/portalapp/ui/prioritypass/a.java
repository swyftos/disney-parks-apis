package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import O1.m;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1823q3;

/* JADX INFO: compiled from: BackToPriorityPassSelectHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "", "LO1/m;", "navController", "Lx8/q3;", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "sharedStore", "Lw8/d;", "dispatcher", "Ljava/util/Date;", "targetDate", "Lza/G;", "l", "(LO1/m;Lx8/q3;Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;Lw8/d;Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.prioritypass.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackToPriorityPassSelectHandler.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0155a {
        public static void a(a aVar, m navController, C1823q3 actionCreator, PriorityPassScreenStore sharedStore, d dispatcher, Date date) {
            C1346t.f(navController, "navController");
            C1346t.f(actionCreator, "actionCreator");
            C1346t.f(sharedStore, "sharedStore");
            C1346t.f(dispatcher, "dispatcher");
            String str = (String) sharedStore.d().e();
            if (str == null) {
                str = "";
            }
            d.c(dispatcher, new ActionCreate[]{actionCreator.p(str), actionCreator.v()}, null, null, 6, null);
            navController.U(R.id.priorityPassFacilitySelectFragment, false);
        }

        public static /* synthetic */ void b(a aVar, m mVar, C1823q3 c1823q3, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBack");
            }
            if ((i & 16) != 0) {
                date = null;
            }
            aVar.l(mVar, c1823q3, priorityPassScreenStore, dVar, date);
        }
    }

    void l(m navController, C1823q3 actionCreator, PriorityPassScreenStore sharedStore, d dispatcher, Date targetDate);
}
