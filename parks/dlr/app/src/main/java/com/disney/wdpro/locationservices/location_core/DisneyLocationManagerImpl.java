package com.disney.wdpro.locationservices.location_core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.core.content.a;
import androidx.lifecycle.d0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationReceiver;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u00018B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0097@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001c\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\tH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\u00020\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b\u001f\u0010\u001dJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\tH\u0096@¢\u0006\u0004\b \u0010\u0019J\u0010\u0010\u001f\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/locationservices/location_core/LocationManagerConfig;", "config", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "geofenceRepository", "<init>", "(Lcom/disney/wdpro/locationservices/location_core/LocationManagerConfig;Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "permissions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hasPermissions", "(Ljava/util/List;)Z", "Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;", "Lcom/google/android/gms/location/LocationRequest;", "getLocationRequest", "(Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;)Lcom/google/android/gms/location/LocationRequest;", "locationRequestConfig", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "start", "(Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;)V", "Landroid/location/Location;", "getImmediateLocation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "geofences", "addGeofences", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "geofenceIds", "removeAllGeofences", "getAllGeofences", "isActive", "()Z", "getActiveLocationRequestConfig", "()Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;", "stopLocationPolling", "()V", "stop", "Lcom/disney/wdpro/locationservices/location_core/LocationManagerConfig;", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "Lcom/disney/wdpro/locationservices/location_core/GeofenceHelper;", "geofenceHelper", "Lcom/disney/wdpro/locationservices/location_core/GeofenceHelper;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState;", "pollingState", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState;", "currentRequestConfig", "Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;", "PollingState", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDisneyLocationManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyLocationManagerImpl.kt\ncom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1740#2,3:176\n*S KotlinDebug\n*F\n+ 1 DisneyLocationManagerImpl.kt\ncom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl\n*L\n140#1:176,3\n*E\n"})
public final class DisneyLocationManagerImpl implements DisneyLocationManager, d0 {

    @NotNull
    private final Context appContext;

    @NotNull
    private final LocationManagerConfig config;
    private LocationRequestConfig currentRequestConfig;

    @NotNull
    private final FusedLocationProviderClient fusedLocationClient;

    @NotNull
    private final GeofenceHelper geofenceHelper;

    @NotNull
    private final DisneyLocationGeofenceRepository geofenceRepository;

    @NotNull
    private PollingState pollingState;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Running", "Stopped", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState$Running;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState$Stopped;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PollingState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState$Running;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState;", "<init>", "()V", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Running extends PollingState {

            @NotNull
            public static final Running INSTANCE = new Running();

            private Running() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState$Stopped;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$PollingState;", "<init>", "()V", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Stopped extends PollingState {

            @NotNull
            public static final Stopped INSTANCE = new Stopped();

            private Stopped() {
                super(null);
            }
        }

        public /* synthetic */ PollingState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PollingState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationRequestAccuracy.values().length];
            try {
                iArr[LocationRequestAccuracy.HIGH_ACCURACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationRequestAccuracy.NORMAL_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocationRequestAccuracy.LOW_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$addGeofences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl", f = "DisneyLocationManagerImpl.kt", i = {0, 1, 1}, l = {108, 114}, m = "addGeofences", n = {"geofences", "geofences", "disneyGeofences"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationManagerImpl.this.addGeofences(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$getImmediateLocation$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/location/Location;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/location/Location;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$getImmediateLocation$2", f = "DisneyLocationManagerImpl.kt", i = {0}, l = {176}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDisneyLocationManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyLocationManagerImpl.kt\ncom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$getImmediateLocation$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,175:1\n426#2,11:176\n*S KotlinDebug\n*F\n+ 1 DisneyLocationManagerImpl.kt\ncom/disney/wdpro/locationservices/location_core/DisneyLocationManagerImpl$getImmediateLocation$2\n*L\n77#1:176,11\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Location>, Object> {
        int I$0;
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationManagerImpl.this.new AnonymousClass2(continuation);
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
            final DisneyLocationManagerImpl disneyLocationManagerImpl = DisneyLocationManagerImpl.this;
            this.L$0 = disneyLocationManagerImpl;
            this.I$0 = 0;
            this.label = 1;
            final p pVar = new p(IntrinsicsKt.intercepted(this), 1);
            pVar.C();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (DisneyLocationManagerImpl.hasPermissions$default(disneyLocationManagerImpl, null, 1, null)) {
                FusedLocationProviderClient fusedLocationProviderClient = disneyLocationManagerImpl.fusedLocationClient;
                LocationRequest locationRequestCreate = LocationRequest.create();
                locationRequestCreate.setPriority(100);
                locationRequestCreate.setInterval(0L);
                locationRequestCreate.setFastestInterval(0L);
                locationRequestCreate.setExpirationDuration(20000L);
                locationRequestCreate.setSmallestDisplacement(BitmapDescriptorFactory.HUE_RED);
                fusedLocationProviderClient.requestLocationUpdates(locationRequestCreate, new LocationCallback() { // from class: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$getImmediateLocation$2$1$2
                    @Override // com.google.android.gms.location.LocationCallback
                    public void onLocationResult(LocationResult p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        disneyLocationManagerImpl.fusedLocationClient.removeLocationUpdates(this);
                        Location lastLocation = p0.getLastLocation();
                        if (!booleanRef.element) {
                            pVar.resumeWith(Result.constructor-impl(lastLocation));
                        }
                        booleanRef.element = true;
                    }
                }, Looper.getMainLooper());
            } else {
                if (!booleanRef.element) {
                    pVar.resumeWith(Result.constructor-impl((Object) null));
                }
                booleanRef.element = true;
            }
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return objU == coroutine_suspended ? coroutine_suspended : objU;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Location> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$removeAllGeofences$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl", f = "DisneyLocationManagerImpl.kt", i = {0, 1, 2, 3, 3}, l = {118, 119, 121, 123}, m = "removeAllGeofences", n = {"geofenceIds", "geofenceIds", "geofenceIds", "geofenceIds", "remainingGeofences"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1"}, v = 1)
    static final class C00241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00241(Continuation<? super C00241> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationManagerImpl.this.removeAllGeofences(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$removeAllGeofences$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl", f = "DisneyLocationManagerImpl.kt", i = {}, l = {132, 133}, m = "removeAllGeofences", n = {}, s = {}, v = 1)
    static final class C00252 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00252(Continuation<? super C00252> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationManagerImpl.this.removeAllGeofences(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$stop$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$stop$1", f = "DisneyLocationManagerImpl.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00261(Continuation<? super C00261> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationManagerImpl.this.new C00261(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisneyLocationManagerImpl disneyLocationManagerImpl = DisneyLocationManagerImpl.this;
                this.label = 1;
                if (disneyLocationManagerImpl.removeAllGeofences(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public DisneyLocationManagerImpl(@NotNull LocationManagerConfig locationManagerConfig, @NotNull DisneyLocationGeofenceRepository disneyLocationGeofenceRepository) {
        Intrinsics.checkNotNullParameter(locationManagerConfig, "config");
        Intrinsics.checkNotNullParameter(disneyLocationGeofenceRepository, "geofenceRepository");
        this.config = locationManagerConfig;
        this.geofenceRepository = disneyLocationGeofenceRepository;
        Context context = locationManagerConfig.getAppContext().get();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Context context2 = context;
        this.appContext = context2;
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context2);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        this.fusedLocationClient = fusedLocationProviderClient;
        this.geofenceHelper = new GeofenceHelper(context2);
        this.pollingState = PollingState.Stopped.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final LocationRequest getLocationRequest(LocationRequestConfig config) throws NoWhenBranchMatchedException {
        int i;
        int i2 = WhenMappings.$EnumSwitchMapping$0[config.getAccuracy().ordinal()];
        if (i2 == 1) {
            i = 100;
        } else if (i2 == 2) {
            i = 102;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = 104;
        }
        LocationRequest locationRequestCreate = LocationRequest.create();
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "create(...)");
        locationRequestCreate.setInterval(config.getIntervalInMillis());
        locationRequestCreate.setFastestInterval(10000L);
        locationRequestCreate.setPriority(i);
        locationRequestCreate.setSmallestDisplacement(config.getSmallestDisplacement());
        return locationRequestCreate;
    }

    private final boolean hasPermissions(List<String> permissions) {
        List<String> list = permissions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (a.checkSelfPermission(this.appContext, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean hasPermissions$default(DisneyLocationManagerImpl disneyLocationManagerImpl, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.listOf(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        }
        return disneyLocationManagerImpl.hasPermissions(list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (r6.addGeofences(r8, r0) == r1) goto L21;
     */
    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object addGeofences(@NotNull List<DisneyGeofence> list, @NotNull Continuation<? super Unit> continuation) {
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0VarB = g1.b();
            DisneyLocationManagerImpl$addGeofences$disneyGeofences$1 disneyLocationManagerImpl$addGeofences$disneyGeofences$1 = new DisneyLocationManagerImpl$addGeofences$disneyGeofences$1(this, list, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            anonymousClass1.label = 1;
            objG = i.g(l0VarB, disneyLocationManagerImpl$addGeofences$disneyGeofences$1, anonymousClass1);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            list = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objG);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        return Unit.INSTANCE;
        List<DisneyGeofence> list2 = (List) objG;
        GeofenceHelper geofenceHelper = this.geofenceHelper;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list2);
        anonymousClass1.label = 2;
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @NotNull
    public LocationRequestConfig getActiveLocationRequestConfig() {
        LocationRequestConfig locationRequestConfig = this.currentRequestConfig;
        if (locationRequestConfig != null) {
            return locationRequestConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentRequestConfig");
        return null;
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @Nullable
    public Object getAllGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation) {
        return this.geofenceRepository.getGeofences(continuation);
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @SuppressLint({"MissingPermission"})
    @Nullable
    public Object getImmediateLocation(@NotNull Continuation<? super Location> continuation) {
        return i.g(g1.c(), new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    public boolean isActive() {
        return Intrinsics.areEqual(this.pollingState, PollingState.Running.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008d A[PHI: r8 r9
  0x008d: PHI (r8v3 java.util.List<java.lang.String>) = (r8v2 java.util.List<java.lang.String>), (r8v11 java.util.List<java.lang.String>) binds: [B:27:0x008a, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x008d: PHI (r9v8 java.lang.Object) = (r9v7 java.lang.Object), (r9v1 java.lang.Object) binds: [B:27:0x008a, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ac, code lost:
    
        if (r7.addGeofences(r9, r0) == r1) goto L33;
     */
    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object removeAllGeofences(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        C00241 c00241;
        List<DisneyGeofence> list2;
        if (continuation instanceof C00241) {
            c00241 = (C00241) continuation;
            int i = c00241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00241.label = i - Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuation);
            }
        } else {
            c00241 = new C00241(continuation);
        }
        Object geofences = c00241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(geofences);
            GeofenceHelper geofenceHelper = this.geofenceHelper;
            c00241.L$0 = list;
            c00241.label = 1;
            if (geofenceHelper.removeGeofences(c00241) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            list = (List) c00241.L$0;
            ResultKt.throwOnFailure(geofences);
        } else {
            if (i2 == 2) {
                list = (List) c00241.L$0;
                ResultKt.throwOnFailure(geofences);
                DisneyLocationGeofenceRepository disneyLocationGeofenceRepository = this.geofenceRepository;
                c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c00241.label = 3;
                geofences = disneyLocationGeofenceRepository.getGeofences(c00241);
                if (geofences != coroutine_suspended) {
                    list2 = (List) geofences;
                    if (list2.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    GeofenceHelper geofenceHelper2 = this.geofenceHelper;
                    c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    c00241.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                    c00241.label = 4;
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                list = (List) c00241.L$0;
                ResultKt.throwOnFailure(geofences);
                list2 = (List) geofences;
                if (list2.isEmpty()) {
                    return Unit.INSTANCE;
                }
                GeofenceHelper geofenceHelper3 = this.geofenceHelper;
                c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c00241.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                c00241.label = 4;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(geofences);
            }
        }
        return Unit.INSTANCE;
        DisneyLocationGeofenceRepository disneyLocationGeofenceRepository2 = this.geofenceRepository;
        c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
        c00241.label = 2;
        if (disneyLocationGeofenceRepository2.removeGeofences(list, c00241) != coroutine_suspended) {
            DisneyLocationGeofenceRepository disneyLocationGeofenceRepository3 = this.geofenceRepository;
            c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c00241.label = 3;
            geofences = disneyLocationGeofenceRepository3.getGeofences(c00241);
            if (geofences != coroutine_suspended) {
                list2 = (List) geofences;
                if (list2.isEmpty()) {
                    return Unit.INSTANCE;
                }
                GeofenceHelper geofenceHelper4 = this.geofenceHelper;
                c00241.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c00241.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                c00241.label = 4;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @SuppressLint({"MissingPermission"})
    public void start(@Nullable LocationRequestConfig locationRequestConfig) throws NoWhenBranchMatchedException {
        LogInstrumentation.d("LocationManager", "resuming");
        LocationRequestConfig locationRequestConfig2 = null;
        if (hasPermissions$default(this, null, 1, null)) {
            this.pollingState = PollingState.Running.INSTANCE;
            if (locationRequestConfig != null) {
                this.currentRequestConfig = locationRequestConfig;
            }
            LocationRequestConfig locationRequestConfig3 = this.currentRequestConfig;
            if (locationRequestConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentRequestConfig");
            } else {
                locationRequestConfig2 = locationRequestConfig3;
            }
            this.fusedLocationClient.requestLocationUpdates(getLocationRequest(locationRequestConfig2), DisneyLocationReceiver.INSTANCE.getLocationPendingIntent$location_core_release(this.appContext));
        }
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    public void stop() {
        stopLocationPolling();
        i.d(AppScope.INSTANCE, (CoroutineContext) null, (r0) null, new C00261(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    public void stopLocationPolling() {
        this.fusedLocationClient.removeLocationUpdates(DisneyLocationReceiver.INSTANCE.getLocationPendingIntent$location_core_release(this.appContext));
        this.pollingState = PollingState.Stopped.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r5.removeAllGeofences(r0) == r1) goto L21;
     */
    @Override // com.disney.wdpro.locationservices.location_core.DisneyLocationManager
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object removeAllGeofences(@NotNull Continuation<? super Unit> continuation) {
        C00252 c00252;
        if (continuation instanceof C00252) {
            c00252 = (C00252) continuation;
            int i = c00252.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00252.label = i - Integer.MIN_VALUE;
            } else {
                c00252 = new C00252(continuation);
            }
        } else {
            c00252 = new C00252(continuation);
        }
        Object obj = c00252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00252.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            GeofenceHelper geofenceHelper = this.geofenceHelper;
            c00252.label = 1;
            if (geofenceHelper.removeGeofences(c00252) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        DisneyLocationGeofenceRepository disneyLocationGeofenceRepository = this.geofenceRepository;
        c00252.label = 2;
    }
}
