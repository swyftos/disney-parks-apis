package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.dao.DisneyGeofenceDao;
import com.google.android.gms.maps.model.PinConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u0096@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRoomRepository;", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "geofenceDatabase", "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/DisneyGeofenceDatabase;", "mapper", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyGeofenceToEntityMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/DisneyGeofenceDatabase;Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyGeofenceToEntityMapper;)V", "geofencesDao", "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/dao/DisneyGeofenceDao;", "upsertGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "keepExisting", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeofences", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeGeofences", "geofenceIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAllGeofences", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationGeofenceRoomRepository implements DisneyLocationGeofenceRepository {

    @NotNull
    private final DisneyGeofenceDatabase geofenceDatabase;

    @NotNull
    private final DisneyGeofenceDao geofencesDao;

    @NotNull
    private final DisneyGeofenceToEntityMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$getGeofences$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository", f = "DisneyLocationGeofenceRepository.kt", i = {0, 0}, l = {38}, m = "getGeofences", n = {"$this$getGeofences_u24lambda_u240", "$i$a$-runCatching-DisneyLocationGeofenceRoomRepository$getGeofences$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationGeofenceRoomRepository.this.getGeofences(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$removeAllGeofences$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository", f = "DisneyLocationGeofenceRepository.kt", i = {0, 0}, l = {58}, m = "removeAllGeofences", n = {"$this$removeAllGeofences_u24lambda_u240", "$i$a$-runCatching-DisneyLocationGeofenceRoomRepository$removeAllGeofences$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00291 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationGeofenceRoomRepository.this.removeAllGeofences(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$removeGeofences$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository", f = "DisneyLocationGeofenceRepository.kt", i = {0, 0, 0}, l = {50}, m = "removeGeofences", n = {"geofenceIds", "$this$removeGeofences_u24lambda_u240", "$i$a$-runCatching-DisneyLocationGeofenceRoomRepository$removeGeofences$2"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C00301 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationGeofenceRoomRepository.this.removeGeofences(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$upsertGeofences$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository", f = "DisneyLocationGeofenceRepository.kt", i = {0, 0, 0, 0}, l = {PinConfig.BITMAP_WIDTH_DP}, m = "upsertGeofences", n = {"geofences", "$this$upsertGeofences_u24lambda_u240", "keepExisting", "$i$a$-runCatching-DisneyLocationGeofenceRoomRepository$upsertGeofences$2"}, s = {"L$0", "L$1", "Z$0", "I$0"}, v = 1)
    static final class C00311 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00311(Continuation<? super C00311> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationGeofenceRoomRepository.this.upsertGeofences(null, false, this);
        }
    }

    @Inject
    public DisneyLocationGeofenceRoomRepository(@NotNull DisneyGeofenceDatabase disneyGeofenceDatabase, @NotNull DisneyGeofenceToEntityMapper disneyGeofenceToEntityMapper) {
        Intrinsics.checkNotNullParameter(disneyGeofenceDatabase, "geofenceDatabase");
        Intrinsics.checkNotNullParameter(disneyGeofenceToEntityMapper, "mapper");
        this.geofenceDatabase = disneyGeofenceDatabase;
        this.mapper = disneyGeofenceToEntityMapper;
        this.geofencesDao = disneyGeofenceDatabase.geofencesDao();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository
    @Nullable
    public Object getGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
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
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                DisneyLocationGeofenceRoomRepository$getGeofences$2$1 disneyLocationGeofenceRoomRepository$getGeofences$2$1 = new DisneyLocationGeofenceRoomRepository$getGeofences$2$1(this, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, disneyLocationGeofenceRoomRepository$getGeofences$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            obj = Result.constructor-impl((List) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isFailure-impl(obj) ? CollectionsKt.emptyList() : obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository
    @Nullable
    public Object removeAllGeofences(@NotNull Continuation<? super Unit> continuation) {
        C00291 c00291;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            int i = c00291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00291.label = i - Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object obj = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00291.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                DisneyLocationGeofenceRoomRepository$removeAllGeofences$2$1 disneyLocationGeofenceRoomRepository$removeAllGeofences$2$1 = new DisneyLocationGeofenceRoomRepository$removeAllGeofences$2$1(this, null);
                c00291.L$0 = SpillingKt.nullOutSpilledVariable(this);
                c00291.I$0 = 0;
                c00291.label = 1;
                if (i.g(l0VarB, disneyLocationGeofenceRoomRepository$removeAllGeofences$2$1, c00291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository
    @Nullable
    public Object removeGeofences(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        C00301 c00301;
        if (continuation instanceof C00301) {
            c00301 = (C00301) continuation;
            int i = c00301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00301.label = i - Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(continuation);
            }
        } else {
            c00301 = new C00301(continuation);
        }
        Object obj = c00301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00301.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                DisneyLocationGeofenceRoomRepository$removeGeofences$2$1 disneyLocationGeofenceRoomRepository$removeGeofences$2$1 = new DisneyLocationGeofenceRoomRepository$removeGeofences$2$1(this, list, null);
                c00301.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c00301.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c00301.I$0 = 0;
                c00301.label = 1;
                if (i.g(l0VarB, disneyLocationGeofenceRoomRepository$removeGeofences$2$1, c00301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository
    @Nullable
    public Object upsertGeofences(@NotNull List<DisneyGeofence> list, boolean z, @NotNull Continuation<? super Unit> continuation) {
        C00311 c00311;
        if (continuation instanceof C00311) {
            c00311 = (C00311) continuation;
            int i = c00311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00311.label = i - Integer.MIN_VALUE;
            } else {
                c00311 = new C00311(continuation);
            }
        } else {
            c00311 = new C00311(continuation);
        }
        Object objG = c00311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00311.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                Result.Companion companion = Result.Companion;
                l0 l0VarB = g1.b();
                DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1 disneyLocationGeofenceRoomRepository$upsertGeofences$2$1 = new DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1(this, list, null);
                c00311.L$0 = SpillingKt.nullOutSpilledVariable(list);
                c00311.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c00311.Z$0 = z;
                c00311.I$0 = 0;
                c00311.label = 1;
                objG = i.g(l0VarB, disneyLocationGeofenceRoomRepository$upsertGeofences$2$1, c00311);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            Result.constructor-impl((List) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
