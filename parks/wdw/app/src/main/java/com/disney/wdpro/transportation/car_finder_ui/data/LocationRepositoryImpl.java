package com.disney.wdpro.transportation.car_finder_ui.data;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModelKt;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0096@¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0002\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepositoryImpl;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "disneyLocationRegionsMonitor", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "getCountryCode", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocation", "Lcom/disney/wdpro/transportation/car_finder_ui/util/Result;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "startLocationTracking", "", "stopLocationTracking", "isLocationTracking", "", "Companion", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class LocationRepositoryImpl implements LocationRepository {
    public static final long CACHE_TTL_REGIONS = 0;

    @NotNull
    private final DisneyLocationRegionsMonitor disneyLocationRegionsMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.data.LocationRepositoryImpl$getLocation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.data.LocationRepositoryImpl", f = "LocationRepositoryImpl.kt", i = {}, l = {20}, m = "getLocation", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationRepositoryImpl.this.getLocation(this);
        }
    }

    @Inject
    public LocationRepositoryImpl(@NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "disneyLocationRegionsMonitor");
        this.disneyLocationRegionsMonitor = disneyLocationRegionsMonitor;
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository
    @Nullable
    public Object getCountryCode(@NotNull Continuation<? super Result<String, ? extends DisneyLocationRegionsMonitorError>> continuation) {
        return this.disneyLocationRegionsMonitor.getCountryCode(continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository
    @Nullable
    public Object getLocation(@NotNull Continuation<? super com.disney.wdpro.transportation.car_finder_ui.util.Result<? extends LocationModel>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object enteredRegions = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(enteredRegions);
            DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.disneyLocationRegionsMonitor;
            anonymousClass1.label = 1;
            enteredRegions = disneyLocationRegionsMonitor.getEnteredRegions(0L, anonymousClass1);
            if (enteredRegions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(enteredRegions);
        }
        Result.Success success = (Result) enteredRegions;
        if (success instanceof Result.Success) {
            return new com.disney.wdpro.transportation.car_finder_ui.util.Result.Success(LocationModelKt.filterCarFinderLocation((Set) success.getData()));
        }
        if (!(success instanceof Result.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        DisneyLocationRegionsMonitorError.UnknownException unknownException = (DisneyLocationRegionsMonitorError) ((Result.Error) success).getError();
        if (unknownException instanceof DisneyLocationRegionsMonitorError.UnknownException) {
            return new com.disney.wdpro.transportation.car_finder_ui.util.Result.Failure(unknownException.getException());
        }
        if (unknownException instanceof DisneyLocationRegionsMonitorError.NoLocationPermissions) {
            return new com.disney.wdpro.transportation.car_finder_ui.util.Result.Failure(new Exception("User has not granted location permissions"));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository
    public boolean isLocationTracking() {
        return this.disneyLocationRegionsMonitor.isTrackingStarted();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository
    public void startLocationTracking() {
        this.disneyLocationRegionsMonitor.startTracking();
    }

    @Override // com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository
    public void stopLocationTracking() {
        this.disneyLocationRegionsMonitor.stopTracking();
    }
}
