package B8;

import C8.LocationState;
import L7.N;
import android.util.Log;
import com.google.android.gms.maps.model.LatLng;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.G0;
import p335z8.B;

/* JADX INFO: compiled from: LocationReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000f\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e0\r\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00060\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LB8/k;", "Lv8/s;", "LC8/u;", "<init>", "()V", "state", "Ll7/a;", "Lv8/j;", "action", "d", "(LC8/u;Ll7/a;)LC8/u;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "c", "(LC8/u;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LC8/u;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends p283v8.s<LocationState> {
    @Override // p283v8.s
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LocationState a(LocationState state, Throwable error, Ka.a<? extends p153l7.a<LocationState, p283v8.j>>[] actions, String errorTag) {
        C4448t.f(state, "state");
        C4448t.f(error, "error");
        C4448t.f(actions, "actions");
        C4448t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("LocationReducer", message);
        }
        return state;
    }

    @Override // p283v8.s
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocationState b(LocationState state, p153l7.a<LocationState, p283v8.j> action) {
        C4448t.f(state, "state");
        C4448t.f(action, "action");
        p283v8.j jVar = (p283v8.j) action.f47454a;
        if (jVar == B.UPDATE) {
            R8.e eVar = R8.e.f10734a;
            N parkType = eVar.b().j() ? action.f47455b.getParkType() : eVar.b().g();
            state.k(parkType != null);
            state.p(parkType);
            state.o(eVar.b().j() ? action.f47455b.e() : C4423q.o(eVar.b().b()));
            state.m(eVar.b().j() ? action.f47455b.getLatlng() : G0.e(eVar.b().g()));
            state.l(action.f47455b.getIsInParkMeasure());
            return state;
        }
        if (jVar == B.NO_LOCATION) {
            state.m(new LatLng(0.0d, 0.0d));
            R8.e eVar2 = R8.e.f10734a;
            N nG = eVar2.b().j() ? null : eVar2.b().g();
            state.k(nG != null);
            state.p(nG);
            state.o(eVar2.b().j() ? C4423q.k() : C4423q.o(eVar2.b().b()));
            return state;
        }
        if (jVar != B.CHECK_PARK_CONDITIONS) {
            if (jVar == B.UPDATE_MAP_CAMERA_POSITION) {
                state.j(action.f47455b.getCameraPosition());
            }
            return state;
        }
        R8.e eVar3 = R8.e.f10734a;
        Boolean isOpen = eVar3.a().getIsOpen();
        boolean zBooleanValue = isOpen != null ? isOpen.booleanValue() : action.f47455b.getOpenState().d(N.TDL);
        Boolean isOpen2 = eVar3.f().getIsOpen();
        boolean zBooleanValue2 = isOpen2 != null ? isOpen2.booleanValue() : action.f47455b.getOpenState().d(N.TDS);
        boolean zD = action.f47455b.getOpenState().d(N.TDR);
        OpenState openState = action.f47455b.getOpenState();
        N n10 = N.TDL;
        boolean zA = openState.a(n10);
        OpenState openState2 = action.f47455b.getOpenState();
        N n11 = N.TDS;
        state.n(new OpenState(zBooleanValue, zBooleanValue2, zA, zD, openState2.a(n11), action.f47455b.getOpenState().b(n10), action.f47455b.getOpenState().b(n11)));
        return state;
    }
}
