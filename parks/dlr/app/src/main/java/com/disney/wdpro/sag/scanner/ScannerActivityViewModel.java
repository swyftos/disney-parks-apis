package com.disney.wdpro.sag.scanner;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\"B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "priceCheckerSession", "Lyn/l;", "facilityRepository", "<init>", "(Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;Lyn/l;)V", "", "priceCheckerFacilityId", "", "startOnManualEnterCode", "", "initFlow", "(Ljava/lang/String;Z)V", "Landroidx/lifecycle/e0;", "owner", "onResume", "(Landroidx/lifecycle/e0;)V", "onDestroy", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Lyn/l;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "scannerActivityEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/facility/model/Facility;", "priceCheckerFacility", "Lcom/disney/wdpro/facility/model/Facility;", "Landroidx/lifecycle/m0;", "getScannerActivityEvents", "()Landroidx/lifecycle/m0;", "scannerActivityEvents", "ScannerActivityEvents", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScannerActivityViewModel extends r1 implements DefaultLifecycleObserver {
    public static final int $stable = 8;

    @NotNull
    private final l facilityRepository;

    @Nullable
    private Facility priceCheckerFacility;

    @NotNull
    private final PriceCheckerSession priceCheckerSession;

    @NotNull
    private final b<ScannerActivityEvents> scannerActivityEventMutableLiveData;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "", "<init>", "()V", "NavigateToPriceCheckerStart", "NavigateToScanner", "NavigateToManualEnterCode", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToManualEnterCode;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToPriceCheckerStart;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToScanner;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ScannerActivityEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToManualEnterCode;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToManualEnterCode extends ScannerActivityEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToManualEnterCode INSTANCE = new NavigateToManualEnterCode();

            private NavigateToManualEnterCode() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToPriceCheckerStart;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToPriceCheckerStart extends ScannerActivityEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToPriceCheckerStart INSTANCE = new NavigateToPriceCheckerStart();

            private NavigateToPriceCheckerStart() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents$NavigateToScanner;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToScanner extends ScannerActivityEvents {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToScanner INSTANCE = new NavigateToScanner();

            private NavigateToScanner() {
                super(null);
            }
        }

        public /* synthetic */ ScannerActivityEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ScannerActivityEvents() {
        }
    }

    @Inject
    public ScannerActivityViewModel(@NotNull PriceCheckerSession priceCheckerSession, @NotNull l lVar) {
        Intrinsics.checkNotNullParameter(priceCheckerSession, "priceCheckerSession");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.priceCheckerSession = priceCheckerSession;
        this.facilityRepository = lVar;
        this.scannerActivityEventMutableLiveData = new b<>();
    }

    @NotNull
    public final m0<ScannerActivityEvents> getScannerActivityEvents() {
        return this.scannerActivityEventMutableLiveData;
    }

    public final void initFlow(@Nullable String priceCheckerFacilityId, boolean startOnManualEnterCode) {
        Object obj;
        if (priceCheckerFacilityId != null) {
            this.priceCheckerFacility = this.facilityRepository.findWithId(priceCheckerFacilityId);
        }
        this.priceCheckerSession.setFacility(this.priceCheckerFacility);
        b<ScannerActivityEvents> bVar = this.scannerActivityEventMutableLiveData;
        if (priceCheckerFacilityId != null) {
            obj = ScannerActivityEvents.NavigateToPriceCheckerStart.INSTANCE;
        } else {
            obj = startOnManualEnterCode ? ScannerActivityEvents.NavigateToManualEnterCode.INSTANCE : ScannerActivityEvents.NavigateToScanner.INSTANCE;
        }
        bVar.postValue(obj);
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public void onDestroy(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.priceCheckerSession.getFacility() != null) {
            this.priceCheckerSession.clean();
        }
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        this.priceCheckerSession.setFacility(this.priceCheckerFacility);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
