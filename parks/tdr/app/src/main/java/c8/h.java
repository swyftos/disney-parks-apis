package C8;

import A8.EnumC0288u;
import D8.C0313o;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p020h9.PerTabFilterPredicators;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FilterReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/h;", "Lw8/r;", "LD8/o;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/o;Lp7/a;)LD8/o;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/o;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/o;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h extends p066w8.r<C0313o> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0313o a(C0313o state, Throwable error, Ka.a<? extends p7.a<C0313o, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("FilterReducer", message);
        }
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0313o b(C0313o state, p7.a<C0313o, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == EnumC0288u.INITIALIZE) {
            state.j(((C0313o) action.b).c());
            state.n(((C0313o) action.b).getSelectedTab());
            state.o(state.getFilterPredicators().c(((C0313o) action.b).getSelectedTab()));
            state.i(((C0313o) action.b).b());
            List<P7.a> listB = state.b();
            Ka.l<P7.a, Boolean> lVarD = state.getSupposeFilterPredicator().d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (((Boolean) lVarD.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            state.l(arrayList.size());
            return state;
        }
        if (iVar == EnumC0288u.UPDATE) {
            state.o(((C0313o) action.b).getSupposeFilterPredicator());
            List<P7.a> listB2 = state.b();
            Ka.l<P7.a, Boolean> lVarD2 = state.getSupposeFilterPredicator().d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listB2) {
                if (((Boolean) lVarD2.invoke(obj2)).booleanValue()) {
                    arrayList2.add(obj2);
                }
            }
            state.l(arrayList2.size());
            return state;
        }
        if (iVar == EnumC0288u.OK) {
            PerTabFilterPredicators perTabFilterPredicatorsB = PerTabFilterPredicators.b(state.getFilterPredicators(), null, null, null, null, 15, null);
            perTabFilterPredicatorsB.d(state.getSelectedTab(), state.getSupposeFilterPredicator());
            state.k(perTabFilterPredicatorsB);
            return state;
        }
        if (iVar == EnumC0288u.CLEAR) {
            state.o(new FacilityFilterPredicator(null, 1, null));
            state.l(-1);
            return state;
        }
        if (iVar == EnumC0288u.RESET) {
            state.j(C1321q.k());
            state.i(C1321q.k());
            state.l(-1);
        }
        return state;
    }
}
