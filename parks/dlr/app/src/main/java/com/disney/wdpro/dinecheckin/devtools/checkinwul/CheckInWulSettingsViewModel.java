package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.DestinationCodeExtKt;
import com.disney.wdpro.commons.monitor.DestinationCodeStringExtKt;
import com.disney.wdpro.commons.monitor.LocationSettingsResponseExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.common.DefaultDispatcherProvider;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatchers", "", "destinationCodeFromIntent", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;Ljava/lang/String;)V", "", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/WulPresetRestaurant;", "loadToolboxPresetsFromFacilityPipeline", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loadToolboxPresets", "()V", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Ljava/lang/String;", "Landroidx/lifecycle/r0;", "_toolboxPresets", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "toolboxPresets", "Landroidx/lifecycle/m0;", "getToolboxPresets", "()Landroidx/lifecycle/m0;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInWulSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInWulSettingsViewModel.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1669#2,8:82\n1617#2,9:90\n1869#2:99\n1870#2:101\n1626#2:102\n1056#2:103\n1#3:100\n*S KotlinDebug\n*F\n+ 1 CheckInWulSettingsViewModel.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsViewModel\n*L\n71#1:82,8\n72#1:90,9\n72#1:99\n72#1:101\n72#1:102\n78#1:103\n72#1:100\n*E\n"})
public final class CheckInWulSettingsViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<List<WulPresetRestaurant>> _toolboxPresets;

    @Nullable
    private final String destinationCodeFromIntent;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final DispatcherProvider dispatchers;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n syncFacilityManager;

    @NotNull
    private final androidx.lifecycle.m0<List<WulPresetRestaurant>> toolboxPresets;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel$loadToolboxPresets$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel$loadToolboxPresets$1", f = "CheckInWulSettingsViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInWulSettingsViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List<WulPresetRestaurant> listFallbackPresets;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CheckInWulSettingsViewModel checkInWulSettingsViewModel = CheckInWulSettingsViewModel.this;
                    this.label = 1;
                    obj = checkInWulSettingsViewModel.loadToolboxPresetsFromFacilityPipeline(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                listFallbackPresets = (List) obj;
            } catch (Throwable unused) {
                listFallbackPresets = CheckInWulPresetRestaurants.fallbackPresets(CheckInWulSettingsViewModel.this.destinationCodeFromIntent);
            }
            r0 r0Var = CheckInWulSettingsViewModel.this._toolboxPresets;
            if (listFallbackPresets.isEmpty()) {
                listFallbackPresets = CheckInWulPresetRestaurants.fallbackPresets(CheckInWulSettingsViewModel.this.destinationCodeFromIntent);
            }
            r0Var.postValue(listFallbackPresets);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel$loadToolboxPresetsFromFacilityPipeline$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel", f = "CheckInWulSettingsViewModel.kt", i = {}, l = {59}, m = "loadToolboxPresetsFromFacilityPipeline", n = {}, s = {}, v = 1)
    static final class C00181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckInWulSettingsViewModel.this.loadToolboxPresetsFromFacilityPipeline(this);
        }
    }

    public CheckInWulSettingsViewModel(@Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull DispatcherProvider dispatcherProvider, @Nullable String str) {
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatchers");
        this.syncFacilityManager = nVar;
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.dispatchers = dispatcherProvider;
        this.destinationCodeFromIntent = str;
        r0<List<WulPresetRestaurant>> r0Var = new r0<>((Object) null);
        this._toolboxPresets = r0Var;
        this.toolboxPresets = r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object loadToolboxPresetsFromFacilityPipeline(Continuation<? super List<WulPresetRestaurant>> continuation) {
        C00181 c00181;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            int i = c00181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00181.label = i - Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        C00181 c00182 = c00181;
        Object locationSettings$default = c00182.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00182.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(locationSettings$default);
            DiningReservationWalkUpManager diningReservationWalkUpManager = this.diningReservationWalkUpManager;
            c00182.label = 1;
            locationSettings$default = DiningReservationWalkUpManager.getLocationSettings$default(diningReservationWalkUpManager, null, false, c00182, 2, null);
            if (locationSettings$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(locationSettings$default);
        }
        LocationSettingsResponse locationSettingsResponse = (LocationSettingsResponse) locationSettings$default;
        if (locationSettingsResponse == null) {
            return CheckInWulPresetRestaurants.fallbackPresets(this.destinationCodeFromIntent);
        }
        com.disney.wdpro.facilityui.manager.n.c cVarP = this.syncFacilityManager.p(CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.DINING, Facility.FacilityDataType.DINING_EVENT}), new String[]{DestinationCodeExtKt.getWalkUpFacet(DestinationCodeStringExtKt.toDestinationCodeForWalkUp(this.destinationCodeFromIntent))});
        if (!cVarP.isSuccess()) {
            return CheckInWulPresetRestaurants.fallbackPresets(this.destinationCodeFromIntent);
        }
        List listEmptyList = (List) cVarP.getPayload();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        HashSet hashSet = new HashSet();
        ArrayList<ro.x> arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (hashSet.add(((ro.x) obj).getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ro.x xVar : arrayList) {
            Coordinates walkUpCoordinates = LocationSettingsResponseExtKt.getWalkUpCoordinates(locationSettingsResponse, xVar);
            WulPresetRestaurant wulPresetRestaurant = null;
            if (walkUpCoordinates != null && (walkUpCoordinates.a() != 0.0d || walkUpCoordinates.b() != 0.0d)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%.6f,%.6f", Arrays.copyOf(new Object[]{Boxing.boxDouble(walkUpCoordinates.a()), Boxing.boxDouble(walkUpCoordinates.b())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String name = xVar.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                wulPresetRestaurant = new WulPresetRestaurant(name, str);
            }
            if (wulPresetRestaurant != null) {
                arrayList2.add(wulPresetRestaurant);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel$loadToolboxPresetsFromFacilityPipeline$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String displayName = ((WulPresetRestaurant) t).getDisplayName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = displayName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String displayName2 = ((WulPresetRestaurant) t2).getDisplayName();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = displayName2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }

    @NotNull
    public final androidx.lifecycle.m0<List<WulPresetRestaurant>> getToolboxPresets() {
        return this.toolboxPresets;
    }

    public final void loadToolboxPresets() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatchers.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public /* synthetic */ CheckInWulSettingsViewModel(com.disney.wdpro.facilityui.manager.n nVar, DiningReservationWalkUpManager diningReservationWalkUpManager, DispatcherProvider dispatcherProvider, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, diningReservationWalkUpManager, (i & 4) != 0 ? new DefaultDispatcherProvider() : dispatcherProvider, str);
    }
}
