package iu;

import com.disney.wdpro.facility.model.Facility;
import et.FacilityCtaData;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001e8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u001e8\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u001e8\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001dR\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002000\u001e8\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b3\u0010\"¨\u00064"}, d2 = {"Liu/k0;", "Landroidx/lifecycle/r1;", "Lqt/m;", "facilityUIManager", "Lgu/p;", "fdsFacilityAvailabilityChecker", "<init>", "(Lqt/m;Lgu/p;)V", "", "W", "()V", "Lau/x;", "finderItem", "", "facilityId", "Q", "(Lau/x;Ljava/lang/String;)V", "U", "S", "(Lau/x;)V", "Lzs/m;", "finderDetailModel", "O", "(Lzs/m;)V", "Lqt/m;", "Lgu/p;", "Landroidx/lifecycle/p0;", "Lws/i;", "_waitTimesLiveData", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/m0;", "waitTimesLiveData", "Landroidx/lifecycle/m0;", "N", "()Landroidx/lifecycle/m0;", "Lep/g;", "Lcom/disney/wdpro/facility/model/Facility;", "_facilityLiveData", "facilityLiveData", "K", "", "_glueTextLiveData", "glueTextLiveData", "M", "Let/a;", "_fdsAvailabilityLiveData", "fdsAvailabilityLiveData", "L", "Lws/e;", "_charactersLiveData", "charactersLiveData", "J", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k0 extends androidx.lifecycle.r1 {
    private final androidx.lifecycle.p0<ws.e> _charactersLiveData;
    private final androidx.lifecycle.p0<ln0.g<Facility>> _facilityLiveData;
    private final androidx.lifecycle.p0<FacilityCtaData> _fdsAvailabilityLiveData;
    private final androidx.lifecycle.p0<Object> _glueTextLiveData;
    private final androidx.lifecycle.p0<ws.i> _waitTimesLiveData;
    private final androidx.lifecycle.m0<ws.e> charactersLiveData;
    private final androidx.lifecycle.m0<ln0.g<Facility>> facilityLiveData;
    private final qt.m facilityUIManager;
    private final androidx.lifecycle.m0<FacilityCtaData> fdsAvailabilityLiveData;
    private final gu.p fdsFacilityAvailabilityChecker;
    private final androidx.lifecycle.m0<Object> glueTextLiveData;
    private final androidx.lifecycle.m0<ws.i> waitTimesLiveData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public k0(qt.m mVar, gu.p pVar) {
        Intrinsics.checkNotNullParameter(mVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(pVar, "fdsFacilityAvailabilityChecker");
        this.facilityUIManager = mVar;
        this.fdsFacilityAvailabilityChecker = pVar;
        androidx.lifecycle.p0<ws.i> p0Var = new androidx.lifecycle.p0<>();
        this._waitTimesLiveData = p0Var;
        this.waitTimesLiveData = p0Var;
        androidx.lifecycle.p0<ln0.g<Facility>> p0Var2 = new androidx.lifecycle.p0<>();
        this._facilityLiveData = p0Var2;
        this.facilityLiveData = p0Var2;
        androidx.lifecycle.p0<Object> p0Var3 = new androidx.lifecycle.p0<>();
        this._glueTextLiveData = p0Var3;
        this.glueTextLiveData = p0Var3;
        androidx.lifecycle.p0<FacilityCtaData> p0Var4 = new androidx.lifecycle.p0<>();
        this._fdsAvailabilityLiveData = p0Var4;
        this.fdsAvailabilityLiveData = p0Var4;
        androidx.lifecycle.p0<ws.e> p0Var5 = new androidx.lifecycle.p0<>();
        this._charactersLiveData = p0Var5;
        this.charactersLiveData = p0Var5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(k0 k0Var, ws.e eVar) {
        k0Var._charactersLiveData.setValue(eVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(k0 k0Var, dp.g gVar) {
        androidx.lifecycle.p0<ln0.g<Facility>> p0Var = k0Var._facilityLiveData;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.dash.couchbase.CBResultList<com.disney.wdpro.facility.model.Facility>");
        p0Var.setValue((ln0.g) gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(k0 k0Var, FacilityCtaData facilityCtaData) {
        k0Var._fdsAvailabilityLiveData.setValue(facilityCtaData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(k0 k0Var, dp.g gVar) {
        k0Var._glueTextLiveData.setValue(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(k0 k0Var, ws.i iVar) {
        k0Var._waitTimesLiveData.setValue(iVar);
        return Unit.INSTANCE;
    }

    public final androidx.lifecycle.m0<ws.e> J() {
        return this.charactersLiveData;
    }

    public final androidx.lifecycle.m0<ln0.g<Facility>> K() {
        return this.facilityLiveData;
    }

    public final androidx.lifecycle.m0<FacilityCtaData> L() {
        return this.fdsAvailabilityLiveData;
    }

    public final androidx.lifecycle.m0<Object> M() {
        return this.glueTextLiveData;
    }

    public final androidx.lifecycle.m0<ws.i> N() {
        return this.waitTimesLiveData;
    }

    public final void O(zs.m finderDetailModel) {
        au.x xVarG;
        String id = (finderDetailModel == null || (xVarG = finderDetailModel.g()) == null) ? null : xVarG.getId();
        if (id == null || id.length() == 0) {
            return;
        }
        List<au.a0> listN = finderDetailModel.n();
        List<au.a0> list = listN;
        if (list == null || list.isEmpty()) {
            return;
        }
        gu.f fVarV = this.facilityUIManager.v(id, listN);
        this._charactersLiveData.removeSource(fVarV);
        this._charactersLiveData.addSource(fVarV, new a(new Function1() { // from class: iu.j0
            public final Object invoke(Object obj) {
                return k0.P(this.a, (ws.e) obj);
            }
        }));
    }

    public final void Q(au.x finderItem, String facilityId) {
        String id;
        if (finderItem != null && (id = finderItem.getId()) != null) {
            facilityId = id;
        }
        if (facilityId == null || facilityId.length() == 0) {
            return;
        }
        gu.i0 i0VarQ = this.facilityUIManager.q(facilityId);
        this._facilityLiveData.removeSource(i0VarQ);
        this._facilityLiveData.addSource(i0VarQ, new a(new Function1() { // from class: iu.g0
            public final Object invoke(Object obj) {
                return k0.R(this.a, (dp.g) obj);
            }
        }));
    }

    public final void S(au.x finderItem) {
        String id = finderItem != null ? finderItem.getId() : null;
        if (id == null || id.length() == 0) {
            return;
        }
        androidx.lifecycle.m0<FacilityCtaData> m0VarC = this.fdsFacilityAvailabilityChecker.c(id, finderItem.getAncestorThemeParkId());
        this._fdsAvailabilityLiveData.removeSource(m0VarC);
        this._fdsAvailabilityLiveData.addSource(m0VarC, new a(new Function1() { // from class: iu.f0
            public final Object invoke(Object obj) {
                return k0.T(this.a, (FacilityCtaData) obj);
            }
        }));
    }

    public final void U() {
        gu.i0 i0VarX = this.facilityUIManager.x();
        this._glueTextLiveData.removeSource(i0VarX);
        this._glueTextLiveData.addSource(i0VarX, new a(new Function1() { // from class: iu.h0
            public final Object invoke(Object obj) {
                return k0.V(this.a, (dp.g) obj);
            }
        }));
    }

    public final void W() {
        gu.o0 o0VarI = this.facilityUIManager.i();
        this._waitTimesLiveData.removeSource(o0VarI);
        this._waitTimesLiveData.addSource(o0VarI, new a(new Function1() { // from class: iu.i0
            public final Object invoke(Object obj) {
                return k0.X(this.a, (ws.i) obj);
            }
        }));
    }
}
