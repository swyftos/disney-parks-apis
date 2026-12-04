package C8;

import A8.B;
import D8.LocationState;
import O7.N;
import android.util.Log;
import com.google.android.gms.maps.model.LatLng;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LocationReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LC8/k;", "Lw8/r;", "LD8/u;", "<init>", "()V", "state", "Lp7/a;", "Lw8/i;", "action", "d", "(LD8/u;Lp7/a;)LD8/u;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LD8/u;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/u;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k extends p066w8.r<LocationState> {
    @Override // p066w8.r
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LocationState a(LocationState state, Throwable error, Ka.a<? extends p7.a<LocationState, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("LocationReducer", message);
        }
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocationState b(LocationState state, p7.a<LocationState, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == B.UPDATE) {
            S8.e eVar = S8.e.a;
            N parkType = eVar.b().j() ? ((LocationState) action.b).getParkType() : eVar.b().g();
            state.k(parkType != null);
            state.p(parkType);
            state.o(eVar.b().j() ? ((LocationState) action.b).e() : C1321q.o(eVar.b().b()));
            state.m(eVar.b().j() ? ((LocationState) action.b).getLatlng() : U7.N.e(eVar.b().g()));
            state.l(((LocationState) action.b).getIsInParkMeasure());
            return state;
        }
        if (iVar == B.NO_LOCATION) {
            state.m(new LatLng(0.0d, 0.0d));
            S8.e eVar2 = S8.e.a;
            N nG = eVar2.b().j() ? null : eVar2.b().g();
            state.k(nG != null);
            state.p(nG);
            state.o(eVar2.b().j() ? C1321q.k() : C1321q.o(eVar2.b().b()));
            return state;
        }
        if (iVar != B.CHECK_PARK_CONDITIONS) {
            if (iVar == B.UPDATE_MAP_CAMERA_POSITION) {
                state.j(((LocationState) action.b).getCameraPosition());
            }
            return state;
        }
        S8.e eVar3 = S8.e.a;
        Boolean isOpen = eVar3.a().getIsOpen();
        boolean zBooleanValue = isOpen != null ? isOpen.booleanValue() : ((LocationState) action.b).getOpenState().d(N.b);
        Boolean isOpen2 = eVar3.f().getIsOpen();
        boolean zBooleanValue2 = isOpen2 != null ? isOpen2.booleanValue() : ((LocationState) action.b).getOpenState().d(N.c);
        boolean zD = ((LocationState) action.b).getOpenState().d(N.d);
        g8.a openState = ((LocationState) action.b).getOpenState();
        N n = N.b;
        boolean zA = openState.a(n);
        g8.a openState2 = ((LocationState) action.b).getOpenState();
        N n2 = N.c;
        state.n(new g8.a(zBooleanValue, zBooleanValue2, zA, zD, openState2.a(n2), ((LocationState) action.b).getOpenState().b(n), ((LocationState) action.b).getOpenState().b(n2)));
        return state;
    }
}
