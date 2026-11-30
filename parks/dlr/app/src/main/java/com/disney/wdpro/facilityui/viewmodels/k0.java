package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.Facility;
import io.FacilityCtaData;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u001e8\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u001e8\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u001e8\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001dR\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002000\u001e8\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b3\u0010\"¨\u00064"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/k0;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/util/p;", "fdsFacilityAvailabilityChecker", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/facilityui/util/p;)V", "", "J", "()V", "Lro/x;", "finderItem", "", "facilityId", "D", "(Lro/x;Ljava/lang/String;)V", "H", "F", "(Lro/x;)V", "Lcom/disney/wdpro/facilityui/fragments/detail/p;", "finderDetailModel", "B", "(Lcom/disney/wdpro/facilityui/fragments/detail/p;)V", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/facilityui/util/p;", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/facilityui/event/i;", "_waitTimesLiveData", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/m0;", "waitTimesLiveData", "Landroidx/lifecycle/m0;", "A", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dash/couchbase/g;", "Lcom/disney/wdpro/facility/model/Facility;", "_facilityLiveData", "facilityLiveData", "x", "", "_glueTextLiveData", "glueTextLiveData", "z", "Lio/a;", "_fdsAvailabilityLiveData", "fdsAvailabilityLiveData", "y", "Lcom/disney/wdpro/facilityui/event/e;", "_charactersLiveData", "charactersLiveData", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k0 extends androidx.lifecycle.r1 {

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.e> _charactersLiveData;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.dash.couchbase.g<Facility>> _facilityLiveData;

    @NotNull
    private final androidx.lifecycle.p0<FacilityCtaData> _fdsAvailabilityLiveData;

    @NotNull
    private final androidx.lifecycle.p0<Object> _glueTextLiveData;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> _waitTimesLiveData;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.e> charactersLiveData;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.dash.couchbase.g<Facility>> facilityLiveData;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityUIManager;

    @NotNull
    private final androidx.lifecycle.m0<FacilityCtaData> fdsAvailabilityLiveData;

    @NotNull
    private final com.disney.wdpro.facilityui.util.p fdsFacilityAvailabilityChecker;

    @NotNull
    private final androidx.lifecycle.m0<Object> glueTextLiveData;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> waitTimesLiveData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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

    public k0(@NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull com.disney.wdpro.facilityui.util.p pVar) {
        Intrinsics.checkNotNullParameter(nVar, "facilityUIManager");
        Intrinsics.checkNotNullParameter(pVar, "fdsFacilityAvailabilityChecker");
        this.facilityUIManager = nVar;
        this.fdsFacilityAvailabilityChecker = pVar;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> p0Var = new androidx.lifecycle.p0<>();
        this._waitTimesLiveData = p0Var;
        this.waitTimesLiveData = p0Var;
        androidx.lifecycle.p0<com.disney.wdpro.dash.couchbase.g<Facility>> p0Var2 = new androidx.lifecycle.p0<>();
        this._facilityLiveData = p0Var2;
        this.facilityLiveData = p0Var2;
        androidx.lifecycle.p0<Object> p0Var3 = new androidx.lifecycle.p0<>();
        this._glueTextLiveData = p0Var3;
        this.glueTextLiveData = p0Var3;
        androidx.lifecycle.p0<FacilityCtaData> p0Var4 = new androidx.lifecycle.p0<>();
        this._fdsAvailabilityLiveData = p0Var4;
        this.fdsAvailabilityLiveData = p0Var4;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.e> p0Var5 = new androidx.lifecycle.p0<>();
        this._charactersLiveData = p0Var5;
        this.charactersLiveData = p0Var5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(k0 k0Var, com.disney.wdpro.facilityui.event.e eVar) {
        k0Var._charactersLiveData.setValue(eVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(k0 k0Var, com.disney.wdpro.dash.g gVar) {
        androidx.lifecycle.p0<com.disney.wdpro.dash.couchbase.g<Facility>> p0Var = k0Var._facilityLiveData;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.dash.couchbase.CBResultList<com.disney.wdpro.facility.model.Facility>");
        p0Var.setValue((com.disney.wdpro.dash.couchbase.g) gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(k0 k0Var, FacilityCtaData facilityCtaData) {
        k0Var._fdsAvailabilityLiveData.setValue(facilityCtaData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(k0 k0Var, com.disney.wdpro.dash.g gVar) {
        k0Var._glueTextLiveData.setValue(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(k0 k0Var, com.disney.wdpro.facilityui.event.i iVar) {
        k0Var._waitTimesLiveData.setValue(iVar);
        return Unit.INSTANCE;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.i> A() {
        return this.waitTimesLiveData;
    }

    public final void B(@Nullable com.disney.wdpro.facilityui.fragments.detail.p finderDetailModel) {
        ro.x xVarG;
        String id = (finderDetailModel == null || (xVarG = finderDetailModel.g()) == null) ? null : xVarG.getId();
        if (id == null || id.length() == 0) {
            return;
        }
        List<ro.a0> listN = finderDetailModel.n();
        List<ro.a0> list = listN;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.disney.wdpro.facilityui.util.f fVarW = this.facilityUIManager.w(id, listN);
        this._charactersLiveData.removeSource(fVarW);
        this._charactersLiveData.addSource(fVarW, new a(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.j0
            public final Object invoke(Object obj) {
                return k0.C(this.a, (com.disney.wdpro.facilityui.event.e) obj);
            }
        }));
    }

    public final void D(@Nullable ro.x finderItem, @Nullable String facilityId) {
        String id;
        if (finderItem != null && (id = finderItem.getId()) != null) {
            facilityId = id;
        }
        if (facilityId == null || facilityId.length() == 0) {
            return;
        }
        com.disney.wdpro.facilityui.util.g0 g0VarS = this.facilityUIManager.s(facilityId);
        this._facilityLiveData.removeSource(g0VarS);
        this._facilityLiveData.addSource(g0VarS, new a(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.g0
            public final Object invoke(Object obj) {
                return k0.E(this.a, (com.disney.wdpro.dash.g) obj);
            }
        }));
    }

    public final void F(@Nullable ro.x finderItem) {
        String id = finderItem != null ? finderItem.getId() : null;
        if (id == null || id.length() == 0) {
            return;
        }
        androidx.lifecycle.m0<FacilityCtaData> m0VarC = this.fdsFacilityAvailabilityChecker.c(id, finderItem.getAncestorThemeParkId());
        this._fdsAvailabilityLiveData.removeSource(m0VarC);
        this._fdsAvailabilityLiveData.addSource(m0VarC, new a(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.f0
            public final Object invoke(Object obj) {
                return k0.G(this.a, (FacilityCtaData) obj);
            }
        }));
    }

    public final void H() {
        com.disney.wdpro.facilityui.util.g0 g0VarZ = this.facilityUIManager.z();
        this._glueTextLiveData.removeSource(g0VarZ);
        this._glueTextLiveData.addSource(g0VarZ, new a(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.h0
            public final Object invoke(Object obj) {
                return k0.I(this.a, (com.disney.wdpro.dash.g) obj);
            }
        }));
    }

    public final void J() {
        com.disney.wdpro.facilityui.util.m0 m0VarI = this.facilityUIManager.i();
        this._waitTimesLiveData.removeSource(m0VarI);
        this._waitTimesLiveData.addSource(m0VarI, new a(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.i0
            public final Object invoke(Object obj) {
                return k0.K(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.e> w() {
        return this.charactersLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.dash.couchbase.g<Facility>> x() {
        return this.facilityLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<FacilityCtaData> y() {
        return this.fdsAvailabilityLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<Object> z() {
        return this.glueTextLiveData;
    }
}
