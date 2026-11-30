package com.disney.wdpro.facilityui.viewmodels;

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
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\fJ\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\u0004\b\u001d\u0010\u001bJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/n;", "Landroidx/lifecycle/r1;", "Lro/y;", "finderItemSorter", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "<init>", "(Lro/y;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/n;)V", "", "E", "()V", "D", "Lcom/disney/wdpro/facilityui/manager/n$c;", "event", "B", "(Lcom/disney/wdpro/facilityui/manager/n$c;)V", "Lcom/disney/wdpro/facilityui/event/g;", "C", "(Lcom/disney/wdpro/facilityui/event/g;)V", "resume", "pause", "Landroidx/lifecycle/p0;", "", "Lro/x;", "y", "()Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/facilityui/event/i;", "A", "z", "Landroidx/lifecycle/r0;", "", "x", "()Landroidx/lifecycle/r0;", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "F", "Lro/y;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/facilityui/manager/n;", "fastPassFacilityListRequest", "Landroidx/lifecycle/p0;", "scheduleRequest", "waitTimes", "displayLoader", "Landroidx/lifecycle/r0;", "displayError", "isRegistered", "Z", "", "fastPassFacetId", "Ljava/lang/String;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFastPassAvailabilityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastPassAvailabilityViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FastPassAvailabilityViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n777#2:161\n873#2,2:162\n37#3,2:164\n1#4:166\n*S KotlinDebug\n*F\n+ 1 FastPassAvailabilityViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/FastPassAvailabilityViewModel\n*L\n50#1:161\n50#1:162,2\n145#1:164,2\n*E\n"})
public final class n extends androidx.lifecycle.r1 {

    @NotNull
    public static final String FASTPASS_FACET_ID = "17436946";

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> displayError;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> displayLoader;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;
    private String fastPassFacetId;

    @NotNull
    private final androidx.lifecycle.p0<List<ro.x>> fastPassFacilityListRequest;

    @NotNull
    private final ro.y finderItemSorter;
    private boolean isRegistered;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.g> scheduleRequest;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> waitTimes;

    @NotNull
    private static final List<Facility.FacilityDataType> FASTPASS_FACILITY_DATA_TYPES = ArraysKt.toList(Facility.FacilityDataType.values());

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    @Inject
    public n(@NotNull ro.y yVar, @NotNull StickyEventBus stickyEventBus, @NotNull com.disney.wdpro.facilityui.manager.n nVar) {
        Intrinsics.checkNotNullParameter(yVar, "finderItemSorter");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        this.finderItemSorter = yVar;
        this.bus = stickyEventBus;
        this.facilityManager = nVar;
        androidx.lifecycle.p0<List<ro.x>> p0Var = new androidx.lifecycle.p0<>();
        this.fastPassFacilityListRequest = p0Var;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.g> p0Var2 = new androidx.lifecycle.p0<>();
        this.scheduleRequest = p0Var2;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> p0Var3 = new androidx.lifecycle.p0<>();
        this.waitTimes = p0Var3;
        this.displayLoader = new androidx.lifecycle.r0<>();
        this.displayError = new androidx.lifecycle.r0<>();
        p0Var2.addSource(p0Var3, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.k
            public final Object invoke(Object obj) {
                return n.u(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
        p0Var.addSource(p0Var2, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.l
            public final Object invoke(Object obj) {
                return n.v(this.a, (com.disney.wdpro.facilityui.event.g) obj);
            }
        }));
    }

    private final void D() {
        this.displayLoader.setValue(Boolean.TRUE);
        if (this.fastPassFacetId == null) {
            this.fastPassFacetId = FASTPASS_FACET_ID;
        }
        com.disney.wdpro.facilityui.manager.n nVar = this.facilityManager;
        String str = this.fastPassFacetId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPassFacetId");
            str = null;
        }
        nVar.k(str);
    }

    private final void E() {
        this.displayLoader.setValue(Boolean.TRUE);
        com.disney.wdpro.facilityui.manager.n nVar = this.facilityManager;
        Facility.FacilityDataType[] facilityDataTypeArr = (Facility.FacilityDataType[]) FASTPASS_FACILITY_DATA_TYPES.toArray(new Facility.FacilityDataType[0]);
        nVar.t((Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(n nVar, com.disney.wdpro.facilityui.event.i iVar) {
        if (iVar != null) {
            nVar.waitTimes.setValue(iVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(n nVar, com.disney.wdpro.facilityui.event.i iVar) {
        nVar.E();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(n nVar, com.disney.wdpro.facilityui.event.g gVar) {
        nVar.D();
        return Unit.INSTANCE;
    }

    @NotNull
    public final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.i> A() {
        return this.waitTimes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void B(@NotNull com.disney.wdpro.facilityui.manager.n.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        androidx.lifecycle.p0<List<ro.x>> p0Var = this.fastPassFacilityListRequest;
        List listSort = null;
        boolean z = true;
        if (event.isSuccess()) {
            ro.y yVar = this.finderItemSorter;
            List list = (List) event.getPayload();
            if (list != null) {
                listSort = new ArrayList();
                for (Object obj : list) {
                    ro.x xVar = (ro.x) obj;
                    com.disney.wdpro.facilityui.event.i iVar = (com.disney.wdpro.facilityui.event.i) A().getValue();
                    if (iVar != null && iVar.m(xVar)) {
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
    public final void C(@NotNull com.disney.wdpro.facilityui.event.g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.scheduleRequest.setValue(event);
    }

    public final void F() {
        this.displayLoader.setValue(Boolean.TRUE);
        this.waitTimes.addSource(this.facilityManager.i(), new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.m
            public final Object invoke(Object obj) {
                return n.G(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
    }

    public final void pause() {
        if (this.isRegistered) {
            this.bus.unregister(this);
            this.isRegistered = false;
        }
    }

    public final void resume() {
        if (this.isRegistered) {
            return;
        }
        this.bus.register(this);
        this.isRegistered = true;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> w() {
        return this.displayError;
    }

    @NotNull
    public final androidx.lifecycle.r0<Boolean> x() {
        return this.displayLoader;
    }

    @NotNull
    public final androidx.lifecycle.p0<List<ro.x>> y() {
        return this.fastPassFacilityListRequest;
    }

    @NotNull
    public final androidx.lifecycle.p0<com.disney.wdpro.facilityui.event.g> z() {
        return this.scheduleRequest;
    }
}
