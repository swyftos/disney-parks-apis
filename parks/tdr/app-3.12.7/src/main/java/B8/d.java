package B8;

import C8.C0748g;
import L7.EnumC1457q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p335z8.EnumC5812p;

/* JADX INFO: compiled from: FastPassCancelScreenReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/d;", "Lv8/s;", "LC8/g;", "<init>", "()V", "state", "Ll7/a;", "Lv8/j;", "action", "d", "(LC8/g;Ll7/a;)LC8/g;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LC8/g;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LC8/g;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends p283v8.s<C0748g> {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((FastPassStandardEntitlementV2) t10).getTicketNo(), ((FastPassStandardEntitlementV2) t11).getTicketNo());
        }
    }

    @Override // p283v8.s
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0748g a(C0748g state, Throwable error, Ka.a<? extends p153l7.a<C0748g, p283v8.j>>[] actions, String errorTag) {
        C4448t.f(state, "state");
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        state.g(new A8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, null, 12, null));
        return state;
    }

    @Override // p283v8.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0748g b(C0748g state, p153l7.a<C0748g, p283v8.j> action) {
        C4448t.f(state, "state");
        C4448t.f(action, "action");
        p283v8.j jVar = (p283v8.j) action.f47454a;
        if (jVar == EnumC5812p.INITIALIZE) {
            List<FastPassStandardEntitlementV2> listF = action.f47455b.f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) obj;
                if (fastPassStandardEntitlementV2.getUseStatus() == EnumC1457q.BOOKED || fastPassStandardEntitlementV2.getUseStatus() == EnumC1457q.IN_QUEUE) {
                    arrayList.add(obj);
                }
            }
            state.j(C4423q.T0(arrayList, new a()));
            return state;
        }
        if (jVar == EnumC5812p.UPDATE_SELECTED_TICKET) {
            List<? extends FastPassStandardEntitlementV2> listE1 = C4423q.e1(state.e());
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 : action.f47455b.e()) {
                if (listE1.contains(fastPassStandardEntitlementV3)) {
                    listE1.remove(fastPassStandardEntitlementV3);
                } else {
                    listE1.add(fastPassStandardEntitlementV3);
                }
            }
            state.i(listE1);
            return state;
        }
        if (jVar == EnumC5812p.SELECT_ALL_TICKETS) {
            List<FastPassStandardEntitlementV2> listF2 = state.f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listF2) {
                if (((FastPassStandardEntitlementV2) obj2).Fn()) {
                    arrayList2.add(obj2);
                }
            }
            state.i(arrayList2);
            return state;
        }
        if (jVar == EnumC5812p.DESELECT_ALL_TICKETS) {
            state.i(C4423q.k());
            return state;
        }
        if (jVar == EnumC5812p.CANCEL_TICKETS) {
            state.h(action.f47455b.c());
            return state;
        }
        if (jVar == EnumC5812p.CLEAR_ERROR) {
            state.g(null);
        }
        return state;
    }
}
