package B8;

import C8.C0756o;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p089g9.FacilityFilterPredicator;
import p089g9.PerTabFilterPredicators;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p335z8.EnumC5816u;

/* JADX INFO: compiled from: FilterReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/h;", "Lv8/s;", "LC8/o;", "<init>", "()V", "state", "Ll7/a;", "Lv8/j;", "action", "d", "(LC8/o;Ll7/a;)LC8/o;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LC8/o;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LC8/o;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends p283v8.s<C0756o> {
    @Override // p283v8.s
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0756o a(C0756o state, Throwable error, Ka.a<? extends p153l7.a<C0756o, p283v8.j>>[] actions, String errorTag) {
        C4448t.f(state, "state");
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("FilterReducer", message);
        }
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p283v8.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0756o b(C0756o state, p153l7.a<C0756o, p283v8.j> action) {
        C4448t.f(state, "state");
        C4448t.f(action, "action");
        p283v8.j jVar = (p283v8.j) action.f47454a;
        if (jVar == EnumC5816u.INITIALIZE) {
            state.j(action.f47455b.c());
            state.n(action.f47455b.getSelectedTab());
            state.o(state.getFilterPredicators().c(action.f47455b.getSelectedTab()));
            state.i(action.f47455b.b());
            List<M7.a> listB = state.b();
            Ka.l<M7.a, Boolean> lVarD = state.getSupposeFilterPredicator().d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (((Boolean) lVarD.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            state.l(arrayList.size());
            return state;
        }
        if (jVar == EnumC5816u.UPDATE) {
            state.o(action.f47455b.getSupposeFilterPredicator());
            List<M7.a> listB2 = state.b();
            Ka.l<M7.a, Boolean> lVarD2 = state.getSupposeFilterPredicator().d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listB2) {
                if (((Boolean) lVarD2.invoke(obj2)).booleanValue()) {
                    arrayList2.add(obj2);
                }
            }
            state.l(arrayList2.size());
            return state;
        }
        if (jVar == EnumC5816u.OK) {
            PerTabFilterPredicators perTabFilterPredicatorsB = PerTabFilterPredicators.b(state.getFilterPredicators(), null, null, null, null, 15, null);
            perTabFilterPredicatorsB.d(state.getSelectedTab(), state.getSupposeFilterPredicator());
            state.k(perTabFilterPredicatorsB);
            return state;
        }
        if (jVar == EnumC5816u.CLEAR) {
            state.o(new FacilityFilterPredicator(null, 1, null));
            state.l(-1);
            return state;
        }
        if (jVar == EnumC5816u.RESET) {
            state.j(C4423q.k());
            state.i(C4423q.k());
            state.l(-1);
        }
        return state;
    }
}
