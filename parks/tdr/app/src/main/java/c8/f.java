package C8;

import D8.C0309k;
import java.util.Arrays;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FastPassInfoScreenReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/f;", "Lw8/r;", "LD8/k;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/k;Lp7/a;)LD8/k;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/k;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/k;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f extends p066w8.r<C0309k> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0309k a(C0309k state, Throwable error, Ka.a<? extends p7.a<C0309k, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        state.g(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, 4, null));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0309k b(C0309k state, p7.a<C0309k, p066w8.i> action) {
        List listPe;
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == A8.r.UPDATE_FAST_PASS_INFO) {
            state.h(((C0309k) action.b).getFastPassInfo());
            U7.c fastPassInfo = state.getFastPassInfo();
            int i = 0;
            if (fastPassInfo != null && (listPe = fastPassInfo.Pe()) != null && listPe.isEmpty()) {
                i = 1;
            }
            state.j(i ^ 1);
            return state;
        }
        if (iVar == A8.r.UPDATE_SELECTED_POSITION) {
            state.j(((C0309k) action.b).getSelectedPosition() + 1);
            return state;
        }
        if (iVar == A8.r.REQUEST_FUTURE_MULTI_ASSIGN) {
            state.i(((C0309k) action.b).getFutureMultiAssignResponse());
            return state;
        }
        if (iVar == A8.r.CLEAR_FUTURE_MULTI_ASSIGN_RESPONSE) {
            state.i(null);
            return state;
        }
        if (iVar == A8.r.CLEAR_ERROR) {
            state.g(null);
        }
        return state;
    }
}
