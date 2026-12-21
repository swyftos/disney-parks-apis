package B8;

import C8.User;
import Y7.LoginSession;
import android.util.Log;
import java.util.Arrays;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p335z8.j0;

/* JADX INFO: compiled from: UserReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/r;", "Lv8/s;", "LC8/P;", "<init>", "()V", "state", "Ll7/a;", "Lv8/j;", "action", "d", "(LC8/P;Ll7/a;)LC8/P;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LC8/P;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LC8/P;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends p283v8.s<User> {
    @Override // p283v8.s
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public User a(User state, Throwable error, Ka.a<? extends p153l7.a<User, p283v8.j>>[] actions, String errorTag) {
        C4448t.f(state, "state");
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("UserReducer", message);
        }
        state.p(new A8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), errorTag, null, 8, null));
        return state;
    }

    @Override // p283v8.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public User b(User state, p153l7.a<User, p283v8.j> action) {
        C4448t.f(state, "state");
        C4448t.f(action, "action");
        p283v8.j jVar = (p283v8.j) action.f47454a;
        if (jVar == j0.INITIALIZE) {
            state.u(action.f47455b.getLoginSession());
            state.B(action.f47455b.getUserInfo());
            return state;
        }
        if (jVar == j0.UPDATE) {
            if (state.getLoginSession() != null && action.f47455b.getLoginSession() != null) {
                state.u(action.f47455b.getLoginSession());
                if (action.f47455b.getUserInfo() != null) {
                    state.B(action.f47455b.getUserInfo());
                }
            }
            LoginSession loginSession = state.getLoginSession();
            if (loginSession != null && !loginSession.f()) {
                state.B(null);
                state.A(C4423q.k());
            }
            state.t(action.f47455b.f());
            state.w(action.f47455b.getRadioNodeToken());
            return state;
        }
        if (jVar == j0.CLEAR_ERROR) {
            state.p(null);
            return state;
        }
        if (jVar == j0.UPDATE_USER_INFO) {
            state.B(action.f47455b.getUserInfo());
            return state;
        }
        if (jVar == j0.UPDATE_RESERVATIONS) {
            state.A(action.f47455b.n());
            return state;
        }
        if (jVar == j0.UPDATE_IGNORED_EXCEPTION) {
            state.t(action.f47455b.f());
            return state;
        }
        if (jVar == j0.CHECK_HAS_VISITED_TICKET) {
            state.s(action.f47455b.getHasVisitedTicket());
            return state;
        }
        if (jVar == j0.CLEAR_HAS_VISITED_TICKET) {
            state.s(null);
            return state;
        }
        if (jVar == j0.STORE_DATAUTILIZATION_DATA) {
            state.q(action.f47455b.c());
        }
        return state;
    }
}
