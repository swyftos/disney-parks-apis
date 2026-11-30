package iu;

import com.disney.wdpro.facility.model.Facility;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\u0004\b\u001d\u0010\u001bJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Liu/n;", "Landroidx/lifecycle/r1;", "Lau/y;", "finderItemSorter", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lqt/m;", "facilityManager", "<init>", "(Lau/y;Lcom/squareup/otto/StickyEventBus;Lqt/m;)V", "", "Q", "()V", "P", "Lqt/m$c;", "event", "onFastPassFacilityQuery", "(Lqt/m$c;)V", "Lws/g;", "onScheduleEvent", "(Lws/g;)V", "T", "O", "Landroidx/lifecycle/p0;", "", "Lau/x;", "L", "()Landroidx/lifecycle/p0;", "Lws/i;", "N", "M", "Landroidx/lifecycle/r0;", "", "K", "()Landroidx/lifecycle/r0;", "J", "R", "Lau/y;", "Lcom/squareup/otto/StickyEventBus;", "Lqt/m;", "fastPassFacilityListRequest", "Landroidx/lifecycle/p0;", "scheduleRequest", "waitTimes", "displayLoader", "Landroidx/lifecycle/r0;", "displayError", "isRegistered", "Z", "", "fastPassFacetId", "Ljava/lang/String;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFastPassAvailabilityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastPassAvailabilityViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FastPassAvailabilityViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n777#2:161\n873#2,2:162\n37#3,2:164\n1#4:166\n*S KotlinDebug\n*F\n+ 1 FastPassAvailabilityViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FastPassAvailabilityViewModel\n*L\n50#1:161\n50#1:162,2\n145#1:164,2\n*E\n"})
public final class n extends androidx.lifecycle.r1 {
    private static final List<Facility.FacilityDataType> FASTPASS_FACILITY_DATA_TYPES = ArraysKt.toList(Facility.FacilityDataType.values());
    private final StickyEventBus bus;
    private final androidx.lifecycle.r0<Boolean> displayError;
    private final androidx.lifecycle.r0<Boolean> displayLoader;
    private final qt.m facilityManager;
    private String fastPassFacetId;
    private final androidx.lifecycle.p0<List<au.x>> fastPassFacilityListRequest;
    private final au.y finderItemSorter;
    private boolean isRegistered;
    private final androidx.lifecycle.p0<ws.g> scheduleRequest;
    private final androidx.lifecycle.p0<ws.i> waitTimes;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    @Inject
    public n(au.y yVar, StickyEventBus stickyEventBus, qt.m mVar) {
        Intrinsics.checkNotNullParameter(yVar, "finderItemSorter");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(mVar, "facilityManager");
        this.finderItemSorter = yVar;
        this.bus = stickyEventBus;
        this.facilityManager = mVar;
        androidx.lifecycle.p0<List<au.x>> p0Var = new androidx.lifecycle.p0<>();
        this.fastPassFacilityListRequest = p0Var;
        androidx.lifecycle.p0<ws.g> p0Var2 = new androidx.lifecycle.p0<>();
        this.scheduleRequest = p0Var2;
        androidx.lifecycle.p0<ws.i> p0Var3 = new androidx.lifecycle.p0<>();
        this.waitTimes = p0Var3;
        this.displayLoader = new androidx.lifecycle.r0<>();
        this.displayError = new androidx.lifecycle.r0<>();
        p0Var2.addSource(p0Var3, new b(new Function1() { // from class: iu.k
            public final Object invoke(Object obj) {
                return n.H(this.a, (ws.i) obj);
            }
        }));
        p0Var.addSource(p0Var2, new b(new Function1() { // from class: iu.l
            public final Object invoke(Object obj) {
                return n.I(this.a, (ws.g) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(n nVar, ws.i iVar) {
        nVar.Q();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(n nVar, ws.g gVar) {
        nVar.P();
        return Unit.INSTANCE;
    }

    private final void P() {
        this.displayLoader.setValue(Boolean.TRUE);
        if (this.fastPassFacetId == null) {
            this.fastPassFacetId = "17436946";
        }
        qt.m mVar = this.facilityManager;
        String str = this.fastPassFacetId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassFacetId");
            str = null;
        }
        mVar.k(str);
    }

    private final void Q() {
        this.displayLoader.setValue(Boolean.TRUE);
        qt.m mVar = this.facilityManager;
        Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) FASTPASS_FACILITY_DATA_TYPES.toArray(new Facility.FacilityDataType[0]);
        mVar.s((Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(n nVar, ws.i iVar) {
        if (iVar != null) {
            nVar.waitTimes.setValue(iVar);
        }
        return Unit.INSTANCE;
    }

    public final androidx.lifecycle.r0<Boolean> J() {
        return this.displayError;
    }

    public final androidx.lifecycle.r0<Boolean> K() {
        return this.displayLoader;
    }

    public final androidx.lifecycle.p0<List<au.x>> L() {
        return this.fastPassFacilityListRequest;
    }

    public final androidx.lifecycle.p0<ws.g> M() {
        return this.scheduleRequest;
    }

    public final androidx.lifecycle.p0<ws.i> N() {
        return this.waitTimes;
    }

    public final void O() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    public final void R() {
        this.displayLoader.setValue(Boolean.TRUE);
        this.waitTimes.addSource(this.facilityManager.i(), new b(new Function1() { // from class: iu.m
            public final Object invoke(Object obj) {
                return n.S(this.a, (ws.i) obj);
            }
        }));
    }

    public final void T() {
        if (this.isRegistered) {
            return;
        }
        this.bus.register(this);
        this.isRegistered = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFastPassFacilityQuery(qt.m.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        androidx.lifecycle.p0<List<au.x>> p0Var = this.fastPassFacilityListRequest;
        List listSort = null;
        boolean z = true;
        if (event.isSuccess()) {
            au.y yVar = this.finderItemSorter;
            List list = (List) event.getPayload();
            if (list != null) {
                listSort = new ArrayList();
                for (Object obj : list) {
                    au.x xVar = (au.x) obj;
                    ws.i iVar = (ws.i) N().getValue();
                    if (iVar != null && iVar.l(xVar)) {
                        listSort.add(obj);
                    }
                }
            }
            listSort = yVar.sort(listSort);
        }
        p0Var.setValue(listSort);
        androidx.lifecycle.r0<Boolean> r0Var = this.displayError;
        Collection collection = (Collection) this.fastPassFacilityListRequest.getValue();
        if (collection != null && !collection.isEmpty()) {
            z = false;
        }
        r0Var.setValue(Boolean.valueOf(z));
        this.displayLoader.setValue(Boolean.FALSE);
    }

    @Subscribe
    public final void onScheduleEvent(ws.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.scheduleRequest.setValue(event);
    }
}
