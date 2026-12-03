package C8;

import D8.MainMapScreen;
import android.util.Log;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p070x8.F1;

/* JADX INFO: compiled from: MainMapReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/l;", "Lw8/r;", "LD8/w;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/w;Lp7/a;)LD8/w;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/w;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/w;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l extends p066w8.r<MainMapScreen> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public MainMapScreen a(MainMapScreen state, Throwable error, Ka.a<? extends p7.a<MainMapScreen, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("MainMapReducer", message);
        }
        state.k(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, 4, null));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MainMapScreen b(MainMapScreen state, p7.a<MainMapScreen, p066w8.i> action) {
        P7.c mapItem;
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        Object obj = null;
        if (iVar == F1.a.UPDATE_MAP_ITEMS) {
            state.l(((MainMapScreen) action.b).c());
            TdrClusterItem selectedItem = state.getSelectedItem();
            String strOk = (selectedItem == null || (mapItem = selectedItem.getMapItem()) == null) ? null : mapItem.Ok();
            if (strOk != null) {
                for (Object obj2 : ((MainMapScreen) action.b).c()) {
                    if (C1346t.a(((TdrClusterItem) obj2).getMapItem().Ok(), strOk)) {
                        obj = obj2;
                        break;
                    }
                }
                TdrClusterItem tdrClusterItem = (TdrClusterItem) obj;
                if (tdrClusterItem != null) {
                    state.q(tdrClusterItem);
                    return state;
                }
            }
        } else {
            if (iVar == F1.a.UPDATE_RESTROOMS) {
                state.p(((MainMapScreen) action.b).g());
                return state;
            }
            if (iVar == F1.a.UPDATE_HOTELS) {
                state.n(((MainMapScreen) action.b).e());
                return state;
            }
            if (iVar == F1.a.UPDATE_STATIONS) {
                state.s(((MainMapScreen) action.b).j());
                return state;
            }
            if (iVar == F1.a.SELECT_TAB) {
                state.r(((MainMapScreen) action.b).getSelectedTab());
                return state;
            }
            if (iVar == F1.a.SELECT_MAP_ITEM) {
                state.q(state.getDisplayMode().g() ? ((MainMapScreen) action.b).getSelectedItem() : null);
                return state;
            }
            if (iVar == F1.a.CHANGE_DISPLAY_MODE) {
                if (state.getDisplayMode().b(((MainMapScreen) action.b).getDisplayMode())) {
                    state.m(((MainMapScreen) action.b).getDisplayMode());
                    return state;
                }
            } else if (iVar == F1.a.CLEAR_ERROR) {
                state.k(null);
            }
        }
        return state;
    }
}
