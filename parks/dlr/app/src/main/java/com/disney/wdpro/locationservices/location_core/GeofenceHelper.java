package com.disney.wdpro.locationservices.location_core;

import android.annotation.SuppressLint;
import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationReceiver;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0087@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fH\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/GeofenceHelper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "geofencingClient", "Lcom/google/android/gms/location/GeofencingClient;", "addGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeGeofences", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeofenceHelper {
    private static final float MINIMUM_GEOFENCE_RADIUS = 100.0f;

    @NotNull
    private final Context appContext;

    @NotNull
    private final GeofencingClient geofencingClient;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.GeofenceHelper$addGeofences$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.GeofenceHelper$addGeofences$2", f = "GeofenceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nGeofenceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeofenceHelper.kt\ncom/disney/wdpro/locationservices/location_core/GeofenceHelper$addGeofences$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1563#2:62\n1634#2,2:63\n2783#2,7:65\n1636#2:72\n*S KotlinDebug\n*F\n+ 1 GeofenceHelper.kt\ncom/disney/wdpro/locationservices/location_core/GeofenceHelper$addGeofences$2\n*L\n35#1:62\n35#1:63,2\n40#1:65,7\n35#1:72\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<DisneyGeofence> $geofences;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<DisneyGeofence> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$geofences = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeofenceHelper.this.new AnonymousClass2(this.$geofences, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, GeofenceHelper.this.appContext, null, 2, null)) {
                return Unit.INSTANCE;
            }
            List<DisneyGeofence> list = this.$geofences;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DisneyGeofence disneyGeofence : list) {
                Geofence.Builder expirationDuration = new Geofence.Builder().setRequestId(disneyGeofence.getId()).setCircularRegion(disneyGeofence.getLatitude(), disneyGeofence.getLongitude(), RangesKt.coerceAtLeast(disneyGeofence.getRadius(), GeofenceHelper.MINIMUM_GEOFENCE_RADIUS)).setExpirationDuration(-1L);
                Iterator<T> it = disneyGeofence.getTransitionTypes().iterator();
                if (!it.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object next = it.next();
                while (it.hasNext()) {
                    next = Boxing.boxInt(((Number) next).intValue() | ((Number) it.next()).intValue());
                }
                arrayList.add(expirationDuration.setTransitionTypes(((Number) next).intValue()).build());
            }
            GeofencingRequest geofencingRequestBuild = new GeofencingRequest.Builder().addGeofences(arrayList).setInitialTrigger(4).build();
            Intrinsics.checkNotNullExpressionValue(geofencingRequestBuild, "build(...)");
            GeofenceHelper.this.geofencingClient.addGeofences(geofencingRequestBuild, DisneyLocationReceiver.INSTANCE.getGeofencePendingIntent$location_core_release(GeofenceHelper.this.appContext));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.GeofenceHelper$removeGeofences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.GeofenceHelper", f = "GeofenceHelper.kt", i = {}, l = {54}, m = "removeGeofences", n = {}, s = {}, v = 1)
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
            return GeofenceHelper.this.removeGeofences(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.GeofenceHelper$removeGeofences$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0015\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001¢\u0006\u0002\b\u0004*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/google/android/gms/tasks/Task;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.GeofenceHelper$removeGeofences$2", f = "GeofenceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00272 extends SuspendLambda implements Function2<p0, Continuation<? super Task<Void>>, Object> {
        int label;

        C00272(Continuation<? super C00272> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeofenceHelper.this.new C00272(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return GeofenceHelper.this.geofencingClient.removeGeofences(DisneyLocationReceiver.INSTANCE.getGeofencePendingIntent$location_core_release(GeofenceHelper.this.appContext));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Task<Void>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GeofenceHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
        GeofencingClient geofencingClient = LocationServices.getGeofencingClient(context);
        Intrinsics.checkNotNullExpressionValue(geofencingClient, "getGeofencingClient(...)");
        this.geofencingClient = geofencingClient;
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public final Object addGeofences(@NotNull List<DisneyGeofence> list, @NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.c(), new AnonymousClass2(list, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object removeGeofences(@NotNull Continuation<? super Task<Void>> continuation) {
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
            p2 p2VarC = g1.c();
            C00272 c00272 = new C00272(null);
            anonymousClass1.label = 1;
            objG = i.g(p2VarC, c00272, anonymousClass1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        Intrinsics.checkNotNullExpressionValue(objG, "withContext(...)");
        return objG;
    }
}
