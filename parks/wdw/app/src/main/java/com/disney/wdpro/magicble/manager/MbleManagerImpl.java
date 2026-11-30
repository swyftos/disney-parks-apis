package com.disney.wdpro.magicble.manager;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.geofence.model.GeofenceWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.beacon.MbleBeaconManager;
import com.disney.wdpro.magicble.beacon.model.MbleBeacon;
import com.disney.wdpro.magicble.common.config.MbleBeaconConfig;
import com.disney.wdpro.magicble.common.config.MbleCastAreaConfig;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.geofence.MbleGeofenceManager;
import com.disney.wdpro.magicble.services.GeofenceUpdateScheduler;
import com.disney.wdpro.magicble.utils.MbleUtils;
import com.disney.wdpro.magicble.utils.analytics.EventsConstantsKt;
import com.disney.wdpro.magicble.utils.analytics.MbleAnalyticsHelper;
import com.disney.wdpro.magicble.utils.analytics.MbleAnalyticsState;
import com.disney.wdpro.magicble.utils.analytics.MbleCrashHelper;
import com.disney.wdpro.magicble.utils.analytics.MbleCrashHelperErrorTypeAttr;
import com.disney.wdpro.magicble.utils.analytics.MbleEventHelper;
import com.disney.wdpro.mblecore.common.MbleErrorCode;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001By\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010&J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020$H\u0002¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00020$H\u0002¢\u0006\u0004\b0\u0010&J!\u00105\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020$H\u0002¢\u0006\u0004\b7\u0010&J\u000f\u00108\u001a\u00020$H\u0016¢\u0006\u0004\b8\u0010&J\u000f\u00109\u001a\u00020$H\u0016¢\u0006\u0004\b9\u0010&J\u000f\u0010:\u001a\u00020$H\u0016¢\u0006\u0004\b:\u0010&J\u000f\u0010;\u001a\u00020$H\u0016¢\u0006\u0004\b;\u0010&J\u0017\u0010>\u001a\u00020$2\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020$2\u0006\u0010=\u001a\u00020@H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020$2\u0006\u0010=\u001a\u00020CH\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020$2\u0006\u0010=\u001a\u00020FH\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020$2\u0006\u0010=\u001a\u00020IH\u0007¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010NR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010PR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010RR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010UR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010VR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010WR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006b"}, d2 = {"Lcom/disney/wdpro/magicble/manager/MbleManagerImpl;", "Lcom/disney/wdpro/magicble/manager/MbleManager;", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/magicble/beacon/MbleBeaconManager;", "mbleBeaconManager", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "mbleGeofenceManager", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "mbleCoreManager", "Lcom/disney/wdpro/magicble/utils/analytics/MbleEventHelper;", "mbleEventHelper", "Lcom/disney/wdpro/magicble/utils/analytics/MbleCrashHelper;", "mbleCrashHelper", "Lcom/disney/wdpro/magicble/utils/analytics/MbleAnalyticsHelper;", "mbleAnalyticsHelper", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleLocalStorageManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "disneyLocationMonitor", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "locationRegionConfig", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/magicble/beacon/MbleBeaconManager;Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;Lcom/disney/wdpro/magicble/utils/analytics/MbleEventHelper;Lcom/disney/wdpro/magicble/utils/analytics/MbleCrashHelper;Lcom/disney/wdpro/magicble/utils/analytics/MbleAnalyticsHelper;Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;)V", "", "Lcom/disney/wdpro/magicble/beacon/model/MbleBeacon;", "getBeaconRegions", "()Ljava/util/List;", "", "initGeofenceAndBeaconPostDelayed", "()V", "startAdvertisingIfInGeofenceOrOutsideFlagOn", "startAdvertisingIfNotDisabledInCastArea", "initGeofenceAndBeacon", "initGeofence", "", "getGuestSwid", "()Ljava/lang/String;", "checkAndUpdateTokens", "startAdvertisingTokens", "trackInitializeMBLESuccess", "", "errorCode", "", "throwable", "trackInitializeMBLEFail", "(Ljava/lang/Integer;Ljava/lang/Throwable;)V", "deleteDataAndStopAdvertising", "initialize", "start", "stop", "startLocationTracking", "Lcom/disney/wdpro/commons/monitor/m$d;", "event", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleTokenFetchEvent;", "onTokenListFetchedAndStored", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleTokenFetchEvent;)V", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;", "onStartAdvertisingEvent", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;)V", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStopAdvertisingEvent;", "onStopAdvertisingEvent", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStopAdvertisingEvent;)V", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "pickUnusedTokenEvent", "(Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/magicble/beacon/MbleBeaconManager;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Lcom/disney/wdpro/magicble/utils/analytics/MbleEventHelper;", "Lcom/disney/wdpro/magicble/utils/analytics/MbleCrashHelper;", "Lcom/disney/wdpro/magicble/utils/analytics/MbleAnalyticsHelper;", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "", "isRegisteredForBeaconNotification", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMbleInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/p0;", "mainScope", "Lkotlinx/coroutines/p0;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMbleManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MbleManagerImpl.kt\ncom/disney/wdpro/magicble/manager/MbleManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n1563#2:431\n1634#2,3:432\n*S KotlinDebug\n*F\n+ 1 MbleManagerImpl.kt\ncom/disney/wdpro/magicble/manager/MbleManagerImpl\n*L\n171#1:431\n171#1:432,3\n*E\n"})
public final class MbleManagerImpl implements MbleManager {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final DisneyLocationRegionsMonitor disneyLocationMonitor;

    @NotNull
    private AtomicBoolean isMbleInitialized;
    private boolean isRegisteredForBeaconNotification;

    @NotNull
    private final LocationRegionsConfiguration locationRegionConfig;

    @NotNull
    private final p0 mainScope;

    @NotNull
    private final MbleAnalyticsHelper mbleAnalyticsHelper;

    @NotNull
    private final MbleBeaconManager mbleBeaconManager;

    @NotNull
    private final MbleCoreManager mbleCoreManager;

    @NotNull
    private final MbleCrashHelper mbleCrashHelper;

    @NotNull
    private final MbleEventHelper mbleEventHelper;

    @NotNull
    private final MbleGeofenceManager mbleGeofenceManager;

    @NotNull
    private final MbleLocalStorageManager mbleLocalStorageManager;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.magicble.manager.MbleManagerImpl$checkAndUpdateTokens$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.magicble.manager.MbleManagerImpl$checkAndUpdateTokens$1", f = "MbleManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleManagerImpl.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleCoreManager.fetchTokens$default(MbleManagerImpl.this.mbleCoreManager, null, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.magicble.manager.MbleManagerImpl$deleteDataAndStopAdvertising$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.magicble.manager.MbleManagerImpl$deleteDataAndStopAdvertising$1", f = "MbleManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00001 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00001(Continuation<? super C00001> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleManagerImpl.this.new C00001(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleManagerImpl.this.mbleCoreManager.turnOff(Boxing.boxInt(1));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.magicble.manager.MbleManagerImpl$initGeofenceAndBeaconPostDelayed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.magicble.manager.MbleManagerImpl$initGeofenceAndBeaconPostDelayed$1", f = "MbleManagerImpl.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00011 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00011(Continuation<? super C00011> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleManagerImpl.this.new C00011(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(3000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MbleManagerImpl.this.initGeofenceAndBeacon();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.magicble.manager.MbleManagerImpl$startAdvertisingIfNotDisabledInCastArea$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.magicble.manager.MbleManagerImpl$startAdvertisingIfNotDisabledInCastArea$1", f = "MbleManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00021 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00021(Continuation<? super C00021> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MbleManagerImpl.this.new C00021(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MbleManagerImpl.this.mbleCoreManager.turnOn(Boxing.boxInt(1));
            MbleManagerImpl.this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.MAGIC_BLE_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.MBLE_ON), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.TURN_ON_SUCCESS)}));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MbleManagerImpl(@NotNull Context context, @NotNull StickyEventBus stickyEventBus, @NotNull AuthenticationManager authenticationManager, @NotNull MbleBeaconManager mbleBeaconManager, @NotNull MbleGeofenceManager mbleGeofenceManager, @NotNull MbleCoreManager mbleCoreManager, @NotNull MbleEventHelper mbleEventHelper, @NotNull MbleCrashHelper mbleCrashHelper, @NotNull MbleAnalyticsHelper mbleAnalyticsHelper, @NotNull MbleConfigProvider mbleConfigProvider, @NotNull MbleLocalStorageManager mbleLocalStorageManager, @NotNull x xVar, @NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, @NotNull LocationRegionsConfiguration locationRegionsConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mbleBeaconManager, "mbleBeaconManager");
        Intrinsics.checkNotNullParameter(mbleGeofenceManager, "mbleGeofenceManager");
        Intrinsics.checkNotNullParameter(mbleCoreManager, "mbleCoreManager");
        Intrinsics.checkNotNullParameter(mbleEventHelper, "mbleEventHelper");
        Intrinsics.checkNotNullParameter(mbleCrashHelper, "mbleCrashHelper");
        Intrinsics.checkNotNullParameter(mbleAnalyticsHelper, "mbleAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "mbleLocalStorageManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "disneyLocationMonitor");
        Intrinsics.checkNotNullParameter(locationRegionsConfiguration, "locationRegionConfig");
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.mbleBeaconManager = mbleBeaconManager;
        this.mbleGeofenceManager = mbleGeofenceManager;
        this.mbleCoreManager = mbleCoreManager;
        this.mbleEventHelper = mbleEventHelper;
        this.mbleCrashHelper = mbleCrashHelper;
        this.mbleAnalyticsHelper = mbleAnalyticsHelper;
        this.configProvider = mbleConfigProvider;
        this.mbleLocalStorageManager = mbleLocalStorageManager;
        this.time = xVar;
        this.disneyLocationMonitor = disneyLocationRegionsMonitor;
        this.locationRegionConfig = locationRegionsConfiguration;
        this.isMbleInitialized = new AtomicBoolean(false);
        this.mainScope = q0.a(g1.c().getImmediate());
        stickyEventBus.register(this);
    }

    private final void checkAndUpdateTokens() {
        if (this.configProvider.isMagicBleEnabled()) {
            boolean zIsValidTokensAvailable = this.mbleCoreManager.isValidTokensAvailable();
            MbleUtils.INSTANCE.showLog("Valid Tokens Avail : " + zIsValidTokensAvailable + ".");
            if (zIsValidTokensAvailable) {
                startAdvertisingTokens();
            } else {
                i.d(this.mainScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
            }
        }
    }

    private final void deleteDataAndStopAdvertising() {
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new C00001(null), 3, (Object) null);
        this.mbleLocalStorageManager.clearCastAreaLastScanTimestamp();
        this.mbleLocalStorageManager.clearFastPingModeLastScanTimestamp();
    }

    private final List<MbleBeacon> getBeaconRegions() {
        List<String> beaconUuids = this.configProvider.getBeaconUuids();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(beaconUuids, 10));
        Iterator<T> it = beaconUuids.iterator();
        while (it.hasNext()) {
            arrayList.add(new MbleBeacon((String) it.next(), 0, 0, 6, null));
        }
        List<MbleBeacon> mutableList = CollectionsKt.toMutableList(arrayList);
        MbleCastAreaConfig castAreaConfig = this.configProvider.getCastAreaConfig();
        if (this.configProvider.getCastAreaConfig().getDisableAdvertForHours() > 0) {
            List<MbleBeacon> beacons = castAreaConfig.getBeacons();
            if (beacons == null) {
                beacons = CollectionsKt.emptyList();
            }
            Iterator<MbleBeacon> it2 = beacons.iterator();
            while (it2.hasNext()) {
                mutableList.add(it2.next());
            }
        }
        MbleBeaconConfig beaconConfig = this.configProvider.getBeaconConfig();
        if (beaconConfig.getFastPingTimePeriodMins() > 0) {
            List<MbleBeacon> fastPingBeacons = beaconConfig.getFastPingBeacons();
            if (fastPingBeacons == null) {
                fastPingBeacons = CollectionsKt.emptyList();
            }
            Iterator<MbleBeacon> it3 = fastPingBeacons.iterator();
            while (it3.hasNext()) {
                mutableList.add(it3.next());
            }
        }
        return mutableList;
    }

    private final String getGuestSwid() {
        return this.authenticationManager.getUserSwid();
    }

    private final void initGeofence() {
        if (this.configProvider.isAdvertiseOutsideGeofenceEnabled()) {
            return;
        }
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        if (mbleUtils.isLocationPermissionGranted(this.context)) {
            List<GeofenceWrapper> listRegisterGeofences = this.mbleGeofenceManager.registerGeofences();
            if (listRegisterGeofences.isEmpty()) {
                return;
            }
            mbleUtils.showLog(" geofence list " + listRegisterGeofences.size());
            GeofenceUpdateScheduler.Companion.schedule$default(GeofenceUpdateScheduler.INSTANCE, this.context, 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initGeofenceAndBeacon() {
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        if (mbleUtils.isLocationPermissionGranted(this.context)) {
            initGeofence();
            mbleUtils.showLog("RegisteredForBeaconNotification : " + this.isRegisteredForBeaconNotification + ".");
            if (!this.configProvider.isBeaconDetectionEnabled()) {
                mbleUtils.showLog("Init Geofence And Beacon : Unregister beacon.");
                this.mbleBeaconManager.unregister();
                this.isRegisteredForBeaconNotification = false;
            } else {
                if (this.isRegisteredForBeaconNotification) {
                    return;
                }
                List<MbleBeacon> beaconRegions = getBeaconRegions();
                mbleUtils.showLog("Register Beacon. List size : " + beaconRegions.size() + ".");
                if (beaconRegions.isEmpty()) {
                    return;
                }
                this.mbleBeaconManager.register(beaconRegions);
                this.isRegisteredForBeaconNotification = true;
            }
        }
    }

    private final void initGeofenceAndBeaconPostDelayed() {
        i.d(q0.a(g1.a()), (CoroutineContext) null, (r0) null, new C00011(null), 3, (Object) null);
    }

    private final void startAdvertisingIfInGeofenceOrOutsideFlagOn() {
        startAdvertisingIfNotDisabledInCastArea();
    }

    private final void startAdvertisingIfNotDisabledInCastArea() {
        if (MbleUtils.INSTANCE.isAdvertisingDisabledInCastArea(this.configProvider, this.time, this.mbleLocalStorageManager)) {
            return;
        }
        i.d(this.mainScope, (CoroutineContext) null, (r0) null, new C00021(null), 3, (Object) null);
    }

    private final void startAdvertisingTokens() {
        if (this.configProvider.isMagicBleEnabled()) {
            startAdvertisingIfInGeofenceOrOutsideFlagOn();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r4.intValue() == r0.getMBLE_TOKEN_NOT_SAVED_ERROR()) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void trackInitializeMBLEFail(Integer errorCode, Throwable throwable) {
        if (this.isMbleInitialized.get()) {
            return;
        }
        if (errorCode != null) {
            MbleErrorCode.Companion companion = MbleErrorCode.INSTANCE;
            if (errorCode.intValue() != companion.getMBLE_TOKEN_NOT_FETCHED_ERROR()) {
            }
            this.mbleAnalyticsHelper.trackMbleVmmsApiFail(throwable);
            return;
        }
        this.mbleAnalyticsHelper.trackMbleStartAdvertisingFailEvent(errorCode);
    }

    private final void trackInitializeMBLESuccess() {
        if (this.isMbleInitialized.get()) {
            return;
        }
        this.mbleAnalyticsHelper.trackMbleInitialized(new MbleAnalyticsState(true, Integer.valueOf(this.configProvider.isAdvertiseOutsideGeofenceEnabled() ? -1 : 1), 0, 0, 0, 0, 60, null));
    }

    @Override // com.disney.wdpro.magicble.manager.MbleManager
    public void initialize() {
        MbleUtils.INSTANCE.showLog("[MagicBLE] Initializing module, user authenticated.");
        this.disneyLocationMonitor.initialize(this.locationRegionConfig);
    }

    @Subscribe
    public final void onLocationUpdate(@NotNull m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        mbleUtils.showLog("Location event : " + event.a());
        if (this.configProvider.isMagicBleEnabled() && !this.configProvider.isAdvertiseOutsideGeofenceEnabled() && this.mbleCoreManager.isValidTokensAvailable()) {
            Location locationA = event.a();
            Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
            if (mbleUtils.isLocationWithinGeofence(locationA, this.mbleGeofenceManager.getGeofenceRegions())) {
                startAdvertisingIfNotDisabledInCastArea();
            }
        }
    }

    @Subscribe
    public final void onStartAdvertisingEvent(@NotNull MbleCoreManager.MbleStartAdvertisingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            MbleUtils.INSTANCE.showLog(" Start Advertising Event : " + event.getRequestCode());
            MbleEventHelper mbleEventHelper = this.mbleEventHelper;
            mbleEventHelper.recordMbleEvent("Advertising", MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, "Advertising"), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.START_ADVERTISING), TuplesKt.to(EventsConstantsKt.TOKEN_NUMBER, "Token " + mbleEventHelper.getTokenNumber() + " of 25"), TuplesKt.to(EventsConstantsKt.TOKEN, mbleEventHelper.getToken()), TuplesKt.to(EventsConstantsKt.TOKEN_EXPIRATION_TTL, mbleEventHelper.getExpirationTTL()), TuplesKt.to(EventsConstantsKt.TOKEN_DROP_TTL, mbleEventHelper.getDropTTL())}));
            return;
        }
        Integer errorCode = event.getErrorCode();
        if (errorCode != null) {
            int iIntValue = errorCode.intValue();
            MbleErrorCode.Companion companion = MbleErrorCode.INSTANCE;
            if (iIntValue == companion.getMBLE_TOKEN_NOT_FETCHED_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getTOKEN_LIST_FETCH_ERROR(), event);
                return;
            }
            if (iIntValue == companion.getMBLE_TOKEN_NOT_SAVED_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getTOKEN_LIST_SAVE_ERROR(), event);
                return;
            }
            if (iIntValue == companion.getMBLE_BLUETOOTH_NOT_ENABLED_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getBLUETOOTH_NOT_ENABLED_ERROR(), event);
                return;
            }
            if (iIntValue == companion.getMBLE_ADVERTISING_FAILED_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getSTART_ADVERT_ERROR(), event);
                return;
            }
            if (iIntValue == companion.getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getSTART_ADVERTISING_NOT_ALLOWED(), event);
            } else if (iIntValue == companion.getMBLE_ADVERTISING_NO_DATA_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getUNKNOWN_ERROR(), event);
            } else if (iIntValue == companion.getMBLE_INVALID_SWID_ERROR()) {
                this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getINVALID_SWID(), event);
            }
        }
    }

    @Subscribe
    public final void onStopAdvertisingEvent(@NotNull MbleCoreManager.MbleStopAdvertisingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            event.getRequestCode();
        }
    }

    @Subscribe
    public final void onTokenListFetchedAndStored(@NotNull MbleCoreManager.MbleTokenFetchEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MbleUtils.INSTANCE.showLog("Tokens Fetched And Store Event : " + event.isSuccess());
        if (!event.isSuccess()) {
            this.mbleCrashHelper.recordMbleErrorEvent(MbleCrashHelperErrorTypeAttr.INSTANCE.getTOKEN_LIST_FETCH_ERROR(), event);
            Integer errorCode = event.getErrorCode();
            Throwable throwable = event.getThrowable();
            Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
            trackInitializeMBLEFail(errorCode, throwable);
            return;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type java.util.HashMap<*, *>");
        HashMap map = (HashMap) payload;
        MbleEventHelper mbleEventHelper = this.mbleEventHelper;
        mbleEventHelper.setToken$magic_ble_lib_release(String.valueOf(map.get("tokens")));
        mbleEventHelper.setExpirationTTL$magic_ble_lib_release(String.valueOf(map.get("expirationTTL")));
        mbleEventHelper.setDropTTL$magic_ble_lib_release(String.valueOf(map.get("dropTTL")));
        String strValueOf = String.valueOf(map.get("lastFetch"));
        if (Integer.parseInt(strValueOf) > 24) {
            this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.TOKEN_MANAGEMENT_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.TOKEN_FETCH), TuplesKt.to(EventsConstantsKt.MESSAGE, "Token fetch required due to:  " + strValueOf + " hours to last fetch")}));
        } else {
            this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.TOKEN_MANAGEMENT_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.TOKEN_FETCH), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.FETCH_TOKEN_SUCCESS)}));
        }
        this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.TOKEN_MANAGEMENT_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.TOKENS_STORED), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.TOKENS_STORED_MESSAGE), TuplesKt.to(EventsConstantsKt.TOKENS, mbleEventHelper.getToken()), TuplesKt.to(EventsConstantsKt.TOKEN_EXPIRATION_TTL, mbleEventHelper.getExpirationTTL()), TuplesKt.to(EventsConstantsKt.TOKEN_DROP_TTL, mbleEventHelper.getDropTTL())}));
        trackInitializeMBLESuccess();
        this.isMbleInitialized.set(true);
        startAdvertisingTokens();
    }

    @Subscribe
    public final void pickUnusedTokenEvent(@NotNull MbleDataManager.UnusedTokenEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            MbleUtils.INSTANCE.showLog(" Pick Token Event " + event.isSuccess());
            Object payload = event.getPayload();
            Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type java.util.HashMap<*, *>");
            HashMap map = (HashMap) payload;
            MbleEventHelper mbleEventHelper = this.mbleEventHelper;
            mbleEventHelper.setTokenNumber$magic_ble_lib_release(String.valueOf(map.get("tokenIndex")));
            mbleEventHelper.setToken$magic_ble_lib_release(String.valueOf(map.get("token")));
            mbleEventHelper.setExpirationTTL$magic_ble_lib_release(String.valueOf(map.get("expirationTTL")));
            mbleEventHelper.setDropTTL$magic_ble_lib_release(String.valueOf(map.get("dropTTL")));
            mbleEventHelper.recordMbleEvent("Advertising", MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, "Advertising"), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.NEXT_TOKEN_ADVERTISED), TuplesKt.to(EventsConstantsKt.TOKEN, mbleEventHelper.getToken()), TuplesKt.to(EventsConstantsKt.TOKEN_NUMBER, "Token " + mbleEventHelper.getTokenNumber() + " of 25"), TuplesKt.to(EventsConstantsKt.TOKEN_EXPIRATION_TTL, mbleEventHelper.getExpirationTTL()), TuplesKt.to(EventsConstantsKt.TOKEN_DROP_TTL, mbleEventHelper.getDropTTL())}));
        }
    }

    @Override // com.disney.wdpro.magicble.manager.MbleManager
    public void start() {
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        mbleUtils.showLog("[MagicBLE] start()");
        if (!this.configProvider.isMagicBleEnabled() || !this.authenticationManager.isUserAuthenticated()) {
            mbleUtils.showLog("OptOut or user not authenticated.");
            this.mbleAnalyticsHelper.trackMbleOptOut();
            return;
        }
        mbleUtils.showLog("[MagicBLE] User logged in & enabled, starting MagicBLE");
        checkAndUpdateTokens();
        initGeofenceAndBeaconPostDelayed();
        if (this.configProvider.isDisneyLocationServicesEnabled()) {
            this.disneyLocationMonitor.startTracking();
        }
        String guestSwid = getGuestSwid();
        if (guestSwid != null) {
            this.mbleEventHelper.setSwid$magic_ble_lib_release(guestSwid);
            this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.SIGN_IN_OUT_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.SIGNED_IN), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.SIGNED_IN_MESSAGE + this.mbleEventHelper.getSwid())}));
        }
    }

    @Override // com.disney.wdpro.magicble.manager.MbleManager
    public void startLocationTracking() {
        MbleUtils.INSTANCE.showLog("[MagicBLE] Starting location tracking");
        this.disneyLocationMonitor.startTracking();
    }

    @Override // com.disney.wdpro.magicble.manager.MbleManager
    public void stop() {
        MbleUtils.INSTANCE.showLog("[MagicBLE] Stopping MagicBLE");
        deleteDataAndStopAdvertising();
        this.mbleEventHelper.recordMbleEvent("Advertising", MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, "Advertising"), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.ADVERTISING_STOPPED)}));
        this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.MAGIC_BLE_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.MBLE_OFF), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.TURN_OFF_SUCCESS)}));
        this.mbleEventHelper.recordMbleEvent(EventsConstantsKt.SIGN_IN_OUT_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(EventsConstantsKt.TYPE, EventsConstantsKt.SIGNED_OUT), TuplesKt.to(EventsConstantsKt.MESSAGE, EventsConstantsKt.SIGNED_OUT_MESSAGE + this.mbleEventHelper.getSwid())}));
        this.disneyLocationMonitor.stopTracking();
    }
}
