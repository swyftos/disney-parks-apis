package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.disney.wdpro.commons.monitor.i;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppCountDownTimer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import oq.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00015B+\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase;", "Lcom/disney/wdpro/commons/monitor/l$a;", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Loq/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/facilityui/maps/r;Landroid/content/Context;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Loq/b;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "checkLocationServices", "()V", "askForLocationUpdatesWithTimeout", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "onPropertyResult", "resumeOnPropertyResult", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;)V", "Landroid/location/Location;", "location", "onLocationResult", "(Landroid/location/Location;)V", "getOnPropertyResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onNoLocationProvider", "onLocationUpdate", "lastLocation", "onLocationUnchanged", "onLocationAlreadyListening", "onConnected", "onTimerOver", "Lcom/disney/wdpro/facilityui/maps/r;", "Landroid/content/Context;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Loq/b;", "Landroid/location/LocationManager;", "locationManager", "Landroid/location/LocationManager;", "Lcom/disney/wdpro/commons/monitor/i;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/i;", "Lkotlin/Function1;", "callback", "Lkotlin/jvm/functions/Function1;", "Lkotlin/coroutines/Continuation;", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "noGpsUpdateSignalTimer", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "OnPropertyResult", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IsGuestOnPropertyUseCase implements l.a, OppCountDownTimer.Listener {
    public static final int $stable = 8;

    @Nullable
    private Function1<? super OnPropertyResult, Unit> callback;

    @NotNull
    private final Context context;

    @Nullable
    private Continuation<? super OnPropertyResult> continuation;

    @NotNull
    private final b dispatcherProvider;

    @Nullable
    private LocationManager locationManager;

    @NotNull
    private i locationMonitor;

    @NotNull
    private final r mapConfiguration;

    @NotNull
    private final OppCountDownTimer noGpsUpdateSignalTimer;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0000J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isOnProperty", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "location", "Landroid/location/Location;", "<init>", "(ZLandroid/location/Location;)V", "()Z", "getLocation", "()Landroid/location/Location;", "hasChanged", "other", "component1", "component2", "copy", "equals", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnPropertyResult {
        public static final int $stable = 8;
        private final boolean isOnProperty;

        @Nullable
        private final Location location;

        /* JADX WARN: Illegal instructions before constructor call */
        public OnPropertyResult() {
            Location location = null;
            this(false, location, 3, location);
        }

        public static /* synthetic */ OnPropertyResult copy$default(OnPropertyResult onPropertyResult, boolean z, Location location, int i, Object obj) {
            if ((i & 1) != 0) {
                z = onPropertyResult.isOnProperty;
            }
            if ((i & 2) != 0) {
                location = onPropertyResult.location;
            }
            return onPropertyResult.copy(z, location);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOnProperty() {
            return this.isOnProperty;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final OnPropertyResult copy(boolean isOnProperty, @Nullable Location location) {
            return new OnPropertyResult(isOnProperty, location);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPropertyResult)) {
                return false;
            }
            OnPropertyResult onPropertyResult = (OnPropertyResult) other;
            return this.isOnProperty == onPropertyResult.isOnProperty && Intrinsics.areEqual(this.location, onPropertyResult.location);
        }

        @Nullable
        public final Location getLocation() {
            return this.location;
        }

        public final boolean hasChanged(@Nullable OnPropertyResult other) {
            if (other == null || other.isOnProperty != this.isOnProperty) {
                return true;
            }
            Location location = other.location;
            Double dValueOf = location != null ? Double.valueOf(location.getLatitude()) : null;
            Location location2 = this.location;
            if (!Intrinsics.areEqual(dValueOf, location2 != null ? Double.valueOf(location2.getLatitude()) : null)) {
                return true;
            }
            Location location3 = other.location;
            Double dValueOf2 = location3 != null ? Double.valueOf(location3.getLongitude()) : null;
            Location location4 = this.location;
            return !Intrinsics.areEqual(dValueOf2, location4 != null ? Double.valueOf(location4.getLongitude()) : null);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isOnProperty) * 31;
            Location location = this.location;
            return iHashCode + (location == null ? 0 : location.hashCode());
        }

        public final boolean isOnProperty() {
            return this.isOnProperty;
        }

        @NotNull
        public String toString() {
            return "OnPropertyResult(isOnProperty=" + this.isOnProperty + ", location=" + this.location + ")";
        }

        public OnPropertyResult(boolean z, @Nullable Location location) {
            this.isOnProperty = z;
            this.location = location;
        }

        public /* synthetic */ OnPropertyResult(boolean z, Location location, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : location);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.IsGuestOnPropertyUseCase$getOnPropertyResult$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.IsGuestOnPropertyUseCase$getOnPropertyResult$2", f = "IsGuestOnPropertyUseCase.kt", i = {}, l = {FetchFoodPodPickupQrUseCaseImpl.DEFAULT_REFRESH_SECONDS}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super OnPropertyResult>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IsGuestOnPropertyUseCase.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = IsGuestOnPropertyUseCase.this;
            this.L$0 = isGuestOnPropertyUseCase;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            isGuestOnPropertyUseCase.continuation = safeContinuation;
            isGuestOnPropertyUseCase.checkLocationServices();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        public final Object invoke(p0 p0Var, Continuation<? super OnPropertyResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public IsGuestOnPropertyUseCase(@NotNull r rVar, @NotNull Context context, @NotNull OppConfiguration oppConfiguration, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.mapConfiguration = rVar;
        this.context = context;
        this.oppConfiguration = oppConfiguration;
        this.dispatcherProvider = bVar;
        Object systemService = context.getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        this.locationManager = locationManager;
        this.locationMonitor = new i(context, this, locationManager);
        this.noGpsUpdateSignalTimer = new OppCountDownTimer(15000L, this);
    }

    private final void askForLocationUpdatesWithTimeout() {
        this.locationMonitor.b(false);
        this.noGpsUpdateSignalTimer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkLocationServices() {
        LocationManager locationManager;
        if (!h.c(this.context, "android.permission.ACCESS_FINE_LOCATION") || (locationManager = this.locationManager) == null || !locationManager.isProviderEnabled("gps")) {
            onNoLocationProvider();
            return;
        }
        Location locationA = y.a(this.oppConfiguration.getLocationCoordinatesOverride());
        if (locationA != null) {
            onLocationResult(locationA);
        } else {
            askForLocationUpdatesWithTimeout();
        }
    }

    private final void onLocationResult(Location location) {
        boolean zB;
        this.noGpsUpdateSignalTimer.cancelTimer();
        if (location != null) {
            zB = this.mapConfiguration.getDestinationPropertyBounds().b(new p(location.getLatitude(), location.getLongitude()));
        } else {
            zB = false;
        }
        OnPropertyResult onPropertyResult = new OnPropertyResult(zB, location);
        Function1<? super OnPropertyResult, Unit> function1 = this.callback;
        if (function1 != null) {
            function1.invoke(onPropertyResult);
        }
        resumeOnPropertyResult(onPropertyResult);
    }

    private final void resumeOnPropertyResult(OnPropertyResult onPropertyResult) {
        Continuation<? super OnPropertyResult> continuation = this.continuation;
        if (continuation != null) {
            continuation.resumeWith(Result.constructor-impl(onPropertyResult));
        }
        this.continuation = null;
    }

    @Nullable
    public final Object getOnPropertyResult(@NotNull Continuation<? super OnPropertyResult> continuation) {
        return kotlinx.coroutines.i.g(this.dispatcherProvider.main(), new AnonymousClass2(null), continuation);
    }

    public void onConnected() {
    }

    public void onLocationAlreadyListening() {
    }

    public void onLocationUnchanged(@Nullable Location lastLocation) {
        onLocationResult(lastLocation);
    }

    public void onLocationUpdate(@Nullable Location location) {
        onLocationResult(location);
    }

    public void onNoLocationProvider() {
        Location location = null;
        OnPropertyResult onPropertyResult = new OnPropertyResult(false, location, 3, location);
        Function1<? super OnPropertyResult, Unit> function1 = this.callback;
        if (function1 != null) {
            function1.invoke(onPropertyResult);
        }
        resumeOnPropertyResult(onPropertyResult);
    }

    public void onTimerOver() {
        onNoLocationProvider();
    }
}
