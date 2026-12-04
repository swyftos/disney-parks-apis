package C8;

import A8.EnumC0284p;
import D8.C0305g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FastPassCancelScreenReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/d;", "Lw8/r;", "LD8/g;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/g;Lp7/a;)LD8/g;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/g;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/g;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class d extends p066w8.r<C0305g> {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((FastPassStandardEntitlementV2) t).eh(), ((FastPassStandardEntitlementV2) t2).eh());
        }
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0305g a(C0305g state, Throwable error, Ka.a<? extends p7.a<C0305g, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        state.g(new B8.a<>(error, (Ka.a[]) Arrays.copyOf(actions, actions.length), null, 4, null));
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0305g b(C0305g state, p7.a<C0305g, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == EnumC0284p.INITIALIZE) {
            List<FastPassStandardEntitlementV2> listF = ((C0305g) action.b).f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                FastPassStandardEntitlementV2 fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) obj;
                if (fastPassStandardEntitlementV2.P8() == O7.q.b || fastPassStandardEntitlementV2.P8() == O7.q.c) {
                    arrayList.add(obj);
                }
            }
            state.j(C1321q.T0(arrayList, new a()));
            return state;
        }
        if (iVar == EnumC0284p.UPDATE_SELECTED_TICKET) {
            List<? extends FastPassStandardEntitlementV2> listE1 = C1321q.e1(state.e());
            for (FastPassStandardEntitlementV2 fastPassStandardEntitlementV3 : ((C0305g) action.b).e()) {
                if (listE1.contains(fastPassStandardEntitlementV3)) {
                    listE1.remove(fastPassStandardEntitlementV3);
                } else {
                    listE1.add(fastPassStandardEntitlementV3);
                }
            }
            state.i(listE1);
            return state;
        }
        if (iVar == EnumC0284p.SELECT_ALL_TICKETS) {
            List<FastPassStandardEntitlementV2> listF2 = state.f();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listF2) {
                if (((FastPassStandardEntitlementV2) obj2).Zm()) {
                    arrayList2.add(obj2);
                }
            }
            state.i(arrayList2);
            return state;
        }
        if (iVar == EnumC0284p.DESELECT_ALL_TICKETS) {
            state.i(C1321q.k());
            return state;
        }
        if (iVar == EnumC0284p.CANCEL_TICKETS) {
            state.h(((C0305g) action.b).c());
            return state;
        }
        if (iVar == EnumC0284p.CLEAR_ERROR) {
            state.g(null);
        }
        return state;
    }
}
