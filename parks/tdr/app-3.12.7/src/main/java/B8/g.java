package B8;

import C8.FastPassNonStandardDetailScreen;
import java.util.Arrays;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p335z8.EnumC5814s;

/* JADX INFO: compiled from: FastPassNonStandardScreenReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/g;", "Lv8/s;", "LC8/m;", "<init>", "()V", "state", "Ll7/a;", "Lv8/j;", "action", "d", "(LC8/m;Ll7/a;)LC8/m;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LC8/m;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LC8/m;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g extends p283v8.s<FastPassNonStandardDetailScreen> {
    @Override // p283v8.s
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreen a(FastPassNonStandardDetailScreen state, Throwable error, Ka.a<? extends p153l7.a<FastPassNonStandardDetailScreen, p283v8.j>>[] actions, String errorTag) {
        C4448t.f(state, "state");
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        state.h(new A8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, null, 12, null));
        return state;
    }

    @Override // p283v8.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreen b(FastPassNonStandardDetailScreen state, p153l7.a<FastPassNonStandardDetailScreen, p283v8.j> action) {
        C4448t.f(state, "state");
        C4448t.f(action, "action");
        p283v8.j jVar = (p283v8.j) action.f47454a;
        if (jVar == EnumC5814s.INITIALIZE) {
            state.l(action.f47455b.getFastPassNonStandardInfo());
            return state;
        }
        if (jVar == EnumC5814s.GET_ATTRACTIONS) {
            state.j(action.f47455b.d());
            return state;
        }
        if (jVar == EnumC5814s.CLEAR_ERROR) {
            state.h(null);
            return state;
        }
        if (jVar == EnumC5814s.UPDATE_REASON) {
            state.k(action.f47455b.getEntitlementId());
        }
        return state;
    }
}
