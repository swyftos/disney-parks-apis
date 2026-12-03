package C8;

import A8.j0;
import D8.User;
import android.util.Log;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: UserReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/r;", "Lw8/r;", "LD8/O;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/O;Lp7/a;)LD8/O;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/O;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/O;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class r extends p066w8.r<User> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public User a(User state, Throwable error, Ka.a<? extends p7.a<User, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("UserReducer", message);
        }
        state.p(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), errorTag));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public User b(User state, p7.a<User, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == j0.INITIALIZE) {
            state.u(((User) action.b).getLoginSession());
            state.B(((User) action.b).getUserInfo());
            return state;
        }
        if (iVar == j0.UPDATE) {
            if (state.getLoginSession() != null && ((User) action.b).getLoginSession() != null) {
                state.u(((User) action.b).getLoginSession());
                if (((User) action.b).getUserInfo() != null) {
                    state.B(((User) action.b).getUserInfo());
                }
            }
            Z7.g loginSession = state.getLoginSession();
            if (loginSession != null && !loginSession.f()) {
                state.B(null);
                state.A(C1321q.k());
            }
            state.t(((User) action.b).f());
            state.w(((User) action.b).getRadioNodeToken());
            return state;
        }
        if (iVar == j0.CLEAR_ERROR) {
            state.p(null);
            return state;
        }
        if (iVar == j0.UPDATE_USER_INFO) {
            state.B(((User) action.b).getUserInfo());
            return state;
        }
        if (iVar == j0.UPDATE_RESERVATIONS) {
            state.A(((User) action.b).n());
            return state;
        }
        if (iVar == j0.UPDATE_IGNORED_EXCEPTION) {
            state.t(((User) action.b).f());
            return state;
        }
        if (iVar == j0.CHECK_HAS_VISITED_TICKET) {
            state.s(((User) action.b).getHasVisitedTicket());
            return state;
        }
        if (iVar == j0.CLEAR_HAS_VISITED_TICKET) {
            state.s(null);
            return state;
        }
        if (iVar == j0.STORE_DATAUTILIZATION_DATA) {
            state.q(((User) action.b).c());
        }
        return state;
    }
}
