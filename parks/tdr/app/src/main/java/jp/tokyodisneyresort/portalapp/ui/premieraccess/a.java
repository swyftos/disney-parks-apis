package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import O1.m;
import java.util.ArrayList;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1802o3;

/* JADX INFO: compiled from: BackToPremierAccessSelectHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackToPremierAccessSelectHandler.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0153a {
        public static void a(a aVar, m navController, C1802o3 actionCreator, PremierAccessScreenStore sharedStore, p066w8.d dispatcher, int i) {
            C1346t.f(navController, "navController");
            C1346t.f(actionCreator, "actionCreator");
            C1346t.f(sharedStore, "sharedStore");
            C1346t.f(dispatcher, "dispatcher");
            ArrayList arrayList = new ArrayList();
            if (i == R.id.premierAccessTimeSelectFragment) {
                String str = (String) sharedStore.d().e();
                if (str == null) {
                    str = "";
                }
                arrayList.add(actionCreator.K(str));
                navController.U(R.id.premierAccessFacilitySelectFragment, false);
            } else {
                navController.R();
            }
            ActionCreate[] actionCreateArr = (ActionCreate[]) arrayList.toArray(new ActionCreate[0]);
            p066w8.d.c(dispatcher, (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), u.FULL_SCREEN, null, 4, null);
        }

        public static void b(a aVar, m navController, C1802o3 actionCreator, p066w8.d dispatcher, int i) {
            C1346t.f(navController, "navController");
            C1346t.f(actionCreator, "actionCreator");
            C1346t.f(dispatcher, "dispatcher");
            if (i == R.id.premierAccessSelectChildSeatFragment) {
                p066w8.d.c(dispatcher, new ActionCreate[]{actionCreator.S(), actionCreator.l0()}, null, null, 6, null);
            } else if (i == R.id.premierAccessSelectDurationFragment) {
                p066w8.d.c(dispatcher, new ActionCreate[]{actionCreator.U()}, null, null, 6, null);
            } else if (i == R.id.premierAccessSelectAreaFragment) {
                p066w8.d.c(dispatcher, new ActionCreate[]{actionCreator.N()}, null, null, 6, null);
            }
            navController.R();
        }
    }
}
