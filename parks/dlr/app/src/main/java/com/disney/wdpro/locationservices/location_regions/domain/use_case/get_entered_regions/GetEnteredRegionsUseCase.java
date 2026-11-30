package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationPermissionChecker;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.commons.models.RegionMapper;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.UserSavedRegions;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.extensions.GeoPolygonExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.google.android.gms.vision.barcode.Barcode;
import gn0.a;
import gn0.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.m3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001,B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0019\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0012\u00060\u0015j\u0002`\u00160\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0002H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\u001a\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0012\u00060\u0015j\u0002`\u00160\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0097B¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0094@¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "enteredRegionsSavedPrefs", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "availableRegionsManager", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "eventLogger", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper;", "regionMapper", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "cacheTTL", "parameters", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invokeWithCacheTTL$location_regions_release", "(JLcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeWithCacheTTL", "invoke", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper;", "<set-?>", "cacheTTL$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCacheTTL", "()J", "setCacheTTL", "(J)V", "Lgn0/a;", "mutex", "Lgn0/a;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nGetEnteredRegionsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetEnteredRegionsUseCase.kt\ncom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n116#2,8:123\n125#2,2:134\n774#3:131\n865#3,2:132\n*S KotlinDebug\n*F\n+ 1 GetEnteredRegionsUseCase.kt\ncom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase\n*L\n69#1:123,8\n69#1:134,2\n108#1:131\n108#1:132,2\n*E\n"})
public final class GetEnteredRegionsUseCase extends BaseIOUseCase<LocationRegionsConfiguration, Set<? extends Region>> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(GetEnteredRegionsUseCase.class, "cacheTTL", "getCacheTTL()J", 0))};
    private static final long IMMEDIATE_LOCATION_TIMEOUT_IN_MILLIS = 10000;
    public static final long USER_CACHED_REGIONS_VALID_TTL_IN_MILLIS = 10000;

    @NotNull
    private final AvailableRegionsManager availableRegionsManager;

    /* JADX INFO: renamed from: cacheTTL$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty cacheTTL;

    @NotNull
    private final DisneyLocationManager disneyLocationManager;

    @NotNull
    private final UsersEnteredRegionsSavedPrefs enteredRegionsSavedPrefs;

    @NotNull
    private final DisneyLocationEventLogger eventLogger;

    @NotNull
    private final a mutex;

    @NotNull
    private final RegionMapper regionMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase$execute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase", f = "GetEnteredRegionsUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {Barcode.ITF, 70, 87, 92, 98, 101, 103, 106}, m = "execute", n = {"parameters", "$this$withLock_u24default$iv", "$i$f$withLock", "parameters", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "location", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "location", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "location", "allRegions", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "location", "allRegions", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions", "parameters", "$this$withLock_u24default$iv", "cachedRegions", "context", "location", "allRegions", "$i$f$withLock", "$i$a$-withLock$default-GetEnteredRegionsUseCase$execute$2", "hasLocationPermissions"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetEnteredRegionsUseCase.this.execute2((LocationRegionsConfiguration) null, (Continuation<? super Set<Region>>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetEnteredRegionsUseCase(@NotNull UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, @NotNull DisneyLocationManager disneyLocationManager, @NotNull AvailableRegionsManager availableRegionsManager, @NotNull DisneyLocationEventLogger disneyLocationEventLogger, @NotNull RegionMapper regionMapper) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(usersEnteredRegionsSavedPrefs, "enteredRegionsSavedPrefs");
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        Intrinsics.checkNotNullParameter(availableRegionsManager, "availableRegionsManager");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(regionMapper, "regionMapper");
        this.enteredRegionsSavedPrefs = usersEnteredRegionsSavedPrefs;
        this.disneyLocationManager = disneyLocationManager;
        this.availableRegionsManager = availableRegionsManager;
        this.eventLogger = disneyLocationEventLogger;
        this.regionMapper = regionMapper;
        this.cacheTTL = Delegates.INSTANCE.notNull();
        this.mutex = g.b(false, 1, (Object) null);
    }

    private final long getCacheTTL() {
        return ((Number) this.cacheTTL.getValue(this, $$delegatedProperties[0])).longValue();
    }

    private final void setCacheTTL(long j) {
        this.cacheTTL.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    @Override // com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase
    public /* bridge */ /* synthetic */ Object execute(LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super Set<? extends Region>> continuation) {
        return execute2(locationRegionsConfiguration, (Continuation<? super Set<Region>>) continuation);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase
    public /* bridge */ /* synthetic */ Object invoke(LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super Result<? extends Set<? extends Region>, ? extends Exception>> continuation) {
        return invoke2(locationRegionsConfiguration, (Continuation<? super Result<? extends Set<Region>, ? extends Exception>>) continuation);
    }

    @Nullable
    public final Object invokeWithCacheTTL$location_regions_release(long j, @NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Continuation<? super Result<? extends Set<Region>, ? extends Exception>> continuation) {
        setCacheTTL(j);
        return super.invoke(locationRegionsConfiguration, (Continuation) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x035d A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:107:0x037a A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0382 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x015c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0176 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0190 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x019c A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a4 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d6 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0201  */
    /* JADX WARN: Code duplicated, block: B:66:0x021f A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0244  */
    /* JADX WARN: Code duplicated, block: B:72:0x0254 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:25:0x00b5, B:70:0x0250, B:72:0x0254, B:76:0x0263, B:78:0x0269, B:83:0x02b4, B:33:0x00f8), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0269 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:25:0x00b5, B:70:0x0250, B:72:0x0254, B:76:0x0263, B:78:0x0269, B:83:0x02b4, B:33:0x00f8), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:80:0x029a  */
    /* JADX WARN: Code duplicated, block: B:81:0x029c  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b4 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:25:0x00b5, B:70:0x0250, B:72:0x0254, B:76:0x0263, B:78:0x0269, B:83:0x02b4, B:33:0x00f8), top: B:115:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0318  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x031d A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:90:0x0319, B:92:0x031d, B:94:0x0323, B:95:0x032e, B:97:0x0334, B:99:0x0352, B:100:0x0356, B:104:0x0361, B:103:0x035d, B:86:0x02e9, B:30:0x00dd, B:65:0x0203, B:60:0x01d2, B:62:0x01d6, B:66:0x021f, B:49:0x0161, B:51:0x0176, B:52:0x0190, B:54:0x019c, B:56:0x01a4, B:107:0x037a, B:108:0x0381, B:109:0x0382, B:110:0x0389), top: B:115:0x002a }] */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02e6, code lost:
    
        if (com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager.syncRegions$default(r3, r4, null, r6, 2, null) == r2) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00c5: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:28:0x00c5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Nullable
    /* JADX INFO: renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object execute2(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Continuation<? super Set<Region>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        a aVar;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        int i;
        Object userEnteredRegions;
        LocationRegionsConfiguration locationRegionsConfiguration3;
        a aVar2;
        int i2;
        int i3;
        UserSavedRegions userSavedRegions;
        Context context;
        boolean zHasMinimumLocationPermissions$default;
        Object objE;
        Context context2;
        UserSavedRegions userSavedRegions2;
        Set<Region> setMap2;
        Location location;
        Object allRegions;
        Location location2;
        int i4;
        Context context3;
        UserSavedRegions userSavedRegions3;
        LocationRegionsConfiguration locationRegionsConfiguration4;
        a aVar3;
        boolean z;
        int i5;
        AvailableRegionsDTO availableRegionsDTO;
        AvailableRegionsDTO availableRegionsDTO2;
        boolean z2;
        int i6;
        int i7;
        Location location3;
        Context context4;
        LocationRegionsConfiguration locationRegionsConfiguration5;
        a aVar4;
        UserSavedRegions userSavedRegions4;
        AvailableRegionsManager availableRegionsManager;
        Location location4;
        AvailableRegionsDTO availableRegionsDTO3;
        Set<RegionDTO> setEmptySet;
        List<RegionDTO> availableRegions;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i8 = anonymousClass1.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i8 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object userEnteredRegions2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        a aVar5 = anonymousClass2.label;
        try {
            try {
                switch (aVar5) {
                    case 0:
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        aVar = this.mutex;
                        locationRegionsConfiguration2 = locationRegionsConfiguration;
                        anonymousClass2.L$0 = locationRegionsConfiguration2;
                        anonymousClass2.L$1 = aVar;
                        anonymousClass2.I$0 = 0;
                        anonymousClass2.label = 1;
                        if (aVar.q((Object) null, anonymousClass2) != coroutine_suspended) {
                            i = 0;
                            try {
                                UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs = this.enteredRegionsSavedPrefs;
                                anonymousClass2.L$0 = locationRegionsConfiguration2;
                                anonymousClass2.L$1 = aVar;
                                anonymousClass2.I$0 = i;
                                anonymousClass2.I$1 = 0;
                                anonymousClass2.label = 2;
                                userEnteredRegions = usersEnteredRegionsSavedPrefs.getUserEnteredRegions(anonymousClass2);
                                if (userEnteredRegions != coroutine_suspended) {
                                    locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                    aVar2 = aVar;
                                    userEnteredRegions2 = userEnteredRegions;
                                    i2 = i;
                                    i3 = 0;
                                    userSavedRegions = (UserSavedRegions) userEnteredRegions2;
                                    if (System.currentTimeMillis() - userSavedRegions.getSavedTime() >= getCacheTTL()) {
                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions.getRegions(), true));
                                        setMap2 = this.regionMapper.map2(userSavedRegions.getRegions());
                                    } else {
                                        context = locationRegionsConfiguration3.getAppContext().get();
                                        if (context == null) {
                                            throw new IllegalStateException("No app context.");
                                        }
                                        zHasMinimumLocationPermissions$default = LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, context, null, 2, null);
                                        if (!zHasMinimumLocationPermissions$default) {
                                            throw new LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError.NoLocationPermissions.INSTANCE);
                                        }
                                        GetEnteredRegionsUseCase$execute$2$location$1 getEnteredRegionsUseCase$execute$2$location$1 = new GetEnteredRegionsUseCase$execute$2$location$1(this, null);
                                        anonymousClass2.L$0 = locationRegionsConfiguration3;
                                        anonymousClass2.L$1 = aVar2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions);
                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context);
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                        anonymousClass2.label = 3;
                                        objE = m3.e(10000L, getEnteredRegionsUseCase$execute$2$location$1, anonymousClass2);
                                        if (objE != coroutine_suspended) {
                                            context2 = context;
                                            userEnteredRegions2 = objE;
                                            userSavedRegions2 = userSavedRegions;
                                            location = (Location) userEnteredRegions2;
                                            if (location == null) {
                                                UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs2 = this.enteredRegionsSavedPrefs;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = aVar2;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(location);
                                                anonymousClass2.I$0 = i2;
                                                anonymousClass2.I$1 = i3;
                                                anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                                anonymousClass2.label = 4;
                                                userEnteredRegions2 = usersEnteredRegionsSavedPrefs2.getUserEnteredRegions(anonymousClass2);
                                                if (userEnteredRegions2 == coroutine_suspended) {
                                                }
                                                UserSavedRegions userSavedRegions5 = (UserSavedRegions) userEnteredRegions2;
                                                this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions5.getRegions(), true));
                                                setMap2 = this.regionMapper.map2(userSavedRegions5.getRegions());
                                            } else {
                                                AvailableRegionsManager availableRegionsManager2 = this.availableRegionsManager;
                                                anonymousClass2.L$0 = locationRegionsConfiguration3;
                                                anonymousClass2.L$1 = aVar2;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                                anonymousClass2.L$4 = location;
                                                anonymousClass2.I$0 = i2;
                                                anonymousClass2.I$1 = i3;
                                                anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                                anonymousClass2.label = 5;
                                                allRegions = availableRegionsManager2.getAllRegions(anonymousClass2);
                                                if (allRegions != coroutine_suspended) {
                                                    location2 = location;
                                                    userEnteredRegions2 = allRegions;
                                                    i4 = i2;
                                                    context3 = context2;
                                                    userSavedRegions3 = userSavedRegions2;
                                                    locationRegionsConfiguration4 = locationRegionsConfiguration3;
                                                    aVar3 = aVar2;
                                                    z = zHasMinimumLocationPermissions$default;
                                                    i5 = i3;
                                                    availableRegionsDTO = (AvailableRegionsDTO) userEnteredRegions2;
                                                    if (availableRegionsDTO == null && !availableRegionsDTO.getAvailableRegions().isEmpty()) {
                                                        aVar2 = aVar3;
                                                        location3 = location2;
                                                        AvailableRegionsManager availableRegionsManager3 = this.availableRegionsManager;
                                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                        anonymousClass2.L$1 = aVar2;
                                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                        anonymousClass2.L$4 = location3;
                                                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                        anonymousClass2.I$0 = i4;
                                                        anonymousClass2.I$1 = i5;
                                                        anonymousClass2.Z$0 = z;
                                                        anonymousClass2.label = 8;
                                                        userEnteredRegions2 = availableRegionsManager3.getAllRegions(anonymousClass2);
                                                        if (userEnteredRegions2 != coroutine_suspended) {
                                                            location4 = location3;
                                                            availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                                            if (availableRegionsDTO3 != null) {
                                                                setEmptySet = SetsKt.emptySet();
                                                            } else {
                                                                setEmptySet = SetsKt.emptySet();
                                                            }
                                                            this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                                            this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                                            setMap2 = this.regionMapper.map2(setEmptySet);
                                                        }
                                                    } else if (locationRegionsConfiguration4.getSyncUsingParentRegionId()) {
                                                        AvailableRegionsManager availableRegionsManager4 = this.availableRegionsManager;
                                                        String parentRegionId = locationRegionsConfiguration4.getParentRegionId();
                                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                        anonymousClass2.L$1 = aVar3;
                                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                        anonymousClass2.L$4 = location2;
                                                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                        anonymousClass2.I$0 = i4;
                                                        anonymousClass2.I$1 = i5;
                                                        anonymousClass2.Z$0 = z;
                                                        anonymousClass2.label = 7;
                                                        break;
                                                    } else {
                                                        availableRegionsManager = this.availableRegionsManager;
                                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                        anonymousClass2.L$1 = aVar3;
                                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                        anonymousClass2.L$4 = location2;
                                                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                        anonymousClass2.I$0 = i4;
                                                        anonymousClass2.I$1 = i5;
                                                        anonymousClass2.Z$0 = z;
                                                        anonymousClass2.label = 6;
                                                        if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, anonymousClass2, 3, null) != coroutine_suspended) {
                                                            availableRegionsDTO2 = availableRegionsDTO;
                                                            z2 = z;
                                                            i6 = i5;
                                                            i7 = i4;
                                                            location3 = location2;
                                                            context4 = context3;
                                                            locationRegionsConfiguration5 = locationRegionsConfiguration4;
                                                            aVar4 = aVar3;
                                                            userSavedRegions4 = userSavedRegions3;
                                                            availableRegionsDTO = availableRegionsDTO2;
                                                            context3 = context4;
                                                            userSavedRegions3 = userSavedRegions4;
                                                            locationRegionsConfiguration4 = locationRegionsConfiguration5;
                                                            z = z2;
                                                            i4 = i7;
                                                            aVar2 = aVar4;
                                                            i5 = i6;
                                                            AvailableRegionsManager availableRegionsManager5 = this.availableRegionsManager;
                                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                            anonymousClass2.L$1 = aVar2;
                                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                            anonymousClass2.L$4 = location3;
                                                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                            anonymousClass2.I$0 = i4;
                                                            anonymousClass2.I$1 = i5;
                                                            anonymousClass2.Z$0 = z;
                                                            anonymousClass2.label = 8;
                                                            userEnteredRegions2 = availableRegionsManager5.getAllRegions(anonymousClass2);
                                                            if (userEnteredRegions2 != coroutine_suspended) {
                                                                location4 = location3;
                                                                availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                                                if (availableRegionsDTO3 != null || (availableRegions = availableRegionsDTO3.getAvailableRegions()) == null) {
                                                                    setEmptySet = SetsKt.emptySet();
                                                                } else {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    for (Object obj2 : availableRegions) {
                                                                        if (GeoPolygonExtensionsKt.contains(((RegionDTO) obj2).getGeoPolygon(), new Coordinates(location4.getLatitude(), location4.getLongitude()))) {
                                                                            arrayList.add(obj2);
                                                                        }
                                                                    }
                                                                    setEmptySet = CollectionsKt.toSet(arrayList);
                                                                    if (setEmptySet == null) {
                                                                        setEmptySet = SetsKt.emptySet();
                                                                    }
                                                                }
                                                                this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                                                this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                                                setMap2 = this.regionMapper.map2(setEmptySet);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar2.u((Object) null);
                                    return setMap2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                aVar5 = aVar;
                                aVar5.u((Object) null);
                                throw th;
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        int i9 = anonymousClass2.I$0;
                        a aVar6 = (a) anonymousClass2.L$1;
                        LocationRegionsConfiguration locationRegionsConfiguration6 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        aVar = aVar6;
                        i = i9;
                        locationRegionsConfiguration2 = locationRegionsConfiguration6;
                        UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs3 = this.enteredRegionsSavedPrefs;
                        anonymousClass2.L$0 = locationRegionsConfiguration2;
                        anonymousClass2.L$1 = aVar;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.I$1 = 0;
                        anonymousClass2.label = 2;
                        userEnteredRegions = usersEnteredRegionsSavedPrefs3.getUserEnteredRegions(anonymousClass2);
                        if (userEnteredRegions != coroutine_suspended) {
                            locationRegionsConfiguration3 = locationRegionsConfiguration2;
                            aVar2 = aVar;
                            userEnteredRegions2 = userEnteredRegions;
                            i2 = i;
                            i3 = 0;
                            userSavedRegions = (UserSavedRegions) userEnteredRegions2;
                            if (System.currentTimeMillis() - userSavedRegions.getSavedTime() >= getCacheTTL()) {
                                this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions.getRegions(), true));
                                setMap2 = this.regionMapper.map2(userSavedRegions.getRegions());
                            } else {
                                context = locationRegionsConfiguration3.getAppContext().get();
                                if (context == null) {
                                    throw new IllegalStateException("No app context.");
                                }
                                zHasMinimumLocationPermissions$default = LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, context, null, 2, null);
                                if (!zHasMinimumLocationPermissions$default) {
                                    throw new LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError.NoLocationPermissions.INSTANCE);
                                }
                                GetEnteredRegionsUseCase$execute$2$location$1 getEnteredRegionsUseCase$execute$2$location$2 = new GetEnteredRegionsUseCase$execute$2$location$1(this, null);
                                anonymousClass2.L$0 = locationRegionsConfiguration3;
                                anonymousClass2.L$1 = aVar2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions);
                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context);
                                anonymousClass2.I$0 = i2;
                                anonymousClass2.I$1 = i3;
                                anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                anonymousClass2.label = 3;
                                objE = m3.e(10000L, getEnteredRegionsUseCase$execute$2$location$2, anonymousClass2);
                                if (objE != coroutine_suspended) {
                                    context2 = context;
                                    userEnteredRegions2 = objE;
                                    userSavedRegions2 = userSavedRegions;
                                    location = (Location) userEnteredRegions2;
                                    if (location == null) {
                                        AvailableRegionsManager availableRegionsManager6 = this.availableRegionsManager;
                                        anonymousClass2.L$0 = locationRegionsConfiguration3;
                                        anonymousClass2.L$1 = aVar2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$4 = location;
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                        anonymousClass2.label = 5;
                                        allRegions = availableRegionsManager6.getAllRegions(anonymousClass2);
                                        if (allRegions != coroutine_suspended) {
                                            location2 = location;
                                            userEnteredRegions2 = allRegions;
                                            i4 = i2;
                                            context3 = context2;
                                            userSavedRegions3 = userSavedRegions2;
                                            locationRegionsConfiguration4 = locationRegionsConfiguration3;
                                            aVar3 = aVar2;
                                            z = zHasMinimumLocationPermissions$default;
                                            i5 = i3;
                                            availableRegionsDTO = (AvailableRegionsDTO) userEnteredRegions2;
                                            if (availableRegionsDTO == null) {
                                            }
                                            if (locationRegionsConfiguration4.getSyncUsingParentRegionId()) {
                                                AvailableRegionsManager availableRegionsManager7 = this.availableRegionsManager;
                                                String parentRegionId2 = locationRegionsConfiguration4.getParentRegionId();
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                anonymousClass2.L$1 = aVar3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$4 = location2;
                                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                anonymousClass2.I$0 = i4;
                                                anonymousClass2.I$1 = i5;
                                                anonymousClass2.Z$0 = z;
                                                anonymousClass2.label = 7;
                                                break;
                                            } else {
                                                availableRegionsManager = this.availableRegionsManager;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                anonymousClass2.L$1 = aVar3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$4 = location2;
                                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                anonymousClass2.I$0 = i4;
                                                anonymousClass2.I$1 = i5;
                                                anonymousClass2.Z$0 = z;
                                                anonymousClass2.label = 6;
                                                if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, anonymousClass2, 3, null) != coroutine_suspended) {
                                                    availableRegionsDTO2 = availableRegionsDTO;
                                                    z2 = z;
                                                    i6 = i5;
                                                    i7 = i4;
                                                    location3 = location2;
                                                    context4 = context3;
                                                    locationRegionsConfiguration5 = locationRegionsConfiguration4;
                                                    aVar4 = aVar3;
                                                    userSavedRegions4 = userSavedRegions3;
                                                    availableRegionsDTO = availableRegionsDTO2;
                                                    context3 = context4;
                                                    userSavedRegions3 = userSavedRegions4;
                                                    locationRegionsConfiguration4 = locationRegionsConfiguration5;
                                                    z = z2;
                                                    i4 = i7;
                                                    aVar2 = aVar4;
                                                    i5 = i6;
                                                    AvailableRegionsManager availableRegionsManager8 = this.availableRegionsManager;
                                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                    anonymousClass2.L$1 = aVar2;
                                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                    anonymousClass2.L$4 = location3;
                                                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                    anonymousClass2.I$0 = i4;
                                                    anonymousClass2.I$1 = i5;
                                                    anonymousClass2.Z$0 = z;
                                                    anonymousClass2.label = 8;
                                                    userEnteredRegions2 = availableRegionsManager8.getAllRegions(anonymousClass2);
                                                    if (userEnteredRegions2 != coroutine_suspended) {
                                                        location4 = location3;
                                                        availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                                        if (availableRegionsDTO3 != null) {
                                                            setEmptySet = SetsKt.emptySet();
                                                        } else {
                                                            setEmptySet = SetsKt.emptySet();
                                                        }
                                                        this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                                        setMap2 = this.regionMapper.map2(setEmptySet);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs4 = this.enteredRegionsSavedPrefs;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                        anonymousClass2.L$1 = aVar2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(location);
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                        anonymousClass2.label = 4;
                                        userEnteredRegions2 = usersEnteredRegionsSavedPrefs4.getUserEnteredRegions(anonymousClass2);
                                        if (userEnteredRegions2 == coroutine_suspended) {
                                        }
                                        UserSavedRegions userSavedRegions6 = (UserSavedRegions) userEnteredRegions2;
                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions6.getRegions(), true));
                                        setMap2 = this.regionMapper.map2(userSavedRegions6.getRegions());
                                    }
                                }
                            }
                            aVar2.u((Object) null);
                            return setMap2;
                        }
                        return coroutine_suspended;
                    case 2:
                        int i10 = anonymousClass2.I$1;
                        int i11 = anonymousClass2.I$0;
                        a aVar7 = (a) anonymousClass2.L$1;
                        LocationRegionsConfiguration locationRegionsConfiguration7 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(userEnteredRegions2);
                            i3 = i10;
                            aVar2 = aVar7;
                            i2 = i11;
                            locationRegionsConfiguration3 = locationRegionsConfiguration7;
                            userSavedRegions = (UserSavedRegions) userEnteredRegions2;
                            if (System.currentTimeMillis() - userSavedRegions.getSavedTime() >= getCacheTTL()) {
                                context = locationRegionsConfiguration3.getAppContext().get();
                                if (context == null) {
                                    throw new IllegalStateException("No app context.");
                                }
                                zHasMinimumLocationPermissions$default = LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, context, null, 2, null);
                                if (!zHasMinimumLocationPermissions$default) {
                                    throw new LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError.NoLocationPermissions.INSTANCE);
                                }
                                GetEnteredRegionsUseCase$execute$2$location$1 getEnteredRegionsUseCase$execute$2$location$3 = new GetEnteredRegionsUseCase$execute$2$location$1(this, null);
                                anonymousClass2.L$0 = locationRegionsConfiguration3;
                                anonymousClass2.L$1 = aVar2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions);
                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context);
                                anonymousClass2.I$0 = i2;
                                anonymousClass2.I$1 = i3;
                                anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                anonymousClass2.label = 3;
                                objE = m3.e(10000L, getEnteredRegionsUseCase$execute$2$location$3, anonymousClass2);
                                if (objE != coroutine_suspended) {
                                    context2 = context;
                                    userEnteredRegions2 = objE;
                                    userSavedRegions2 = userSavedRegions;
                                    location = (Location) userEnteredRegions2;
                                    if (location == null) {
                                        AvailableRegionsManager availableRegionsManager9 = this.availableRegionsManager;
                                        anonymousClass2.L$0 = locationRegionsConfiguration3;
                                        anonymousClass2.L$1 = aVar2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$4 = location;
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                        anonymousClass2.label = 5;
                                        allRegions = availableRegionsManager9.getAllRegions(anonymousClass2);
                                        if (allRegions != coroutine_suspended) {
                                            location2 = location;
                                            userEnteredRegions2 = allRegions;
                                            i4 = i2;
                                            context3 = context2;
                                            userSavedRegions3 = userSavedRegions2;
                                            locationRegionsConfiguration4 = locationRegionsConfiguration3;
                                            aVar3 = aVar2;
                                            z = zHasMinimumLocationPermissions$default;
                                            i5 = i3;
                                            availableRegionsDTO = (AvailableRegionsDTO) userEnteredRegions2;
                                            if (availableRegionsDTO == null) {
                                            }
                                            if (locationRegionsConfiguration4.getSyncUsingParentRegionId()) {
                                                AvailableRegionsManager availableRegionsManager10 = this.availableRegionsManager;
                                                String parentRegionId3 = locationRegionsConfiguration4.getParentRegionId();
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                anonymousClass2.L$1 = aVar3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$4 = location2;
                                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                anonymousClass2.I$0 = i4;
                                                anonymousClass2.I$1 = i5;
                                                anonymousClass2.Z$0 = z;
                                                anonymousClass2.label = 7;
                                                break;
                                            } else {
                                                availableRegionsManager = this.availableRegionsManager;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                anonymousClass2.L$1 = aVar3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$4 = location2;
                                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                anonymousClass2.I$0 = i4;
                                                anonymousClass2.I$1 = i5;
                                                anonymousClass2.Z$0 = z;
                                                anonymousClass2.label = 6;
                                                if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, anonymousClass2, 3, null) != coroutine_suspended) {
                                                    availableRegionsDTO2 = availableRegionsDTO;
                                                    z2 = z;
                                                    i6 = i5;
                                                    i7 = i4;
                                                    location3 = location2;
                                                    context4 = context3;
                                                    locationRegionsConfiguration5 = locationRegionsConfiguration4;
                                                    aVar4 = aVar3;
                                                    userSavedRegions4 = userSavedRegions3;
                                                    availableRegionsDTO = availableRegionsDTO2;
                                                    context3 = context4;
                                                    userSavedRegions3 = userSavedRegions4;
                                                    locationRegionsConfiguration4 = locationRegionsConfiguration5;
                                                    z = z2;
                                                    i4 = i7;
                                                    aVar2 = aVar4;
                                                    i5 = i6;
                                                    AvailableRegionsManager availableRegionsManager11 = this.availableRegionsManager;
                                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                                    anonymousClass2.L$1 = aVar2;
                                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                                    anonymousClass2.L$4 = location3;
                                                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                                    anonymousClass2.I$0 = i4;
                                                    anonymousClass2.I$1 = i5;
                                                    anonymousClass2.Z$0 = z;
                                                    anonymousClass2.label = 8;
                                                    userEnteredRegions2 = availableRegionsManager11.getAllRegions(anonymousClass2);
                                                    if (userEnteredRegions2 != coroutine_suspended) {
                                                        location4 = location3;
                                                        availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                                        if (availableRegionsDTO3 != null) {
                                                            setEmptySet = SetsKt.emptySet();
                                                        } else {
                                                            setEmptySet = SetsKt.emptySet();
                                                        }
                                                        this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                                        setMap2 = this.regionMapper.map2(setEmptySet);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs5 = this.enteredRegionsSavedPrefs;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                        anonymousClass2.L$1 = aVar2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(location);
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                                        anonymousClass2.label = 4;
                                        userEnteredRegions2 = usersEnteredRegionsSavedPrefs5.getUserEnteredRegions(anonymousClass2);
                                        if (userEnteredRegions2 == coroutine_suspended) {
                                        }
                                        UserSavedRegions userSavedRegions7 = (UserSavedRegions) userEnteredRegions2;
                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions7.getRegions(), true));
                                        setMap2 = this.regionMapper.map2(userSavedRegions7.getRegions());
                                    }
                                }
                                return coroutine_suspended;
                            }
                            this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions.getRegions(), true));
                            setMap2 = this.regionMapper.map2(userSavedRegions.getRegions());
                            aVar2.u((Object) null);
                            return setMap2;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar5 = aVar7;
                            aVar5.u((Object) null);
                            throw th;
                        }
                    case 3:
                        boolean z3 = anonymousClass2.Z$0;
                        int i12 = anonymousClass2.I$1;
                        int i13 = anonymousClass2.I$0;
                        Context context5 = (Context) anonymousClass2.L$3;
                        UserSavedRegions userSavedRegions8 = (UserSavedRegions) anonymousClass2.L$2;
                        a aVar8 = (a) anonymousClass2.L$1;
                        locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        zHasMinimumLocationPermissions$default = z3;
                        aVar2 = aVar8;
                        userSavedRegions2 = userSavedRegions8;
                        context2 = context5;
                        i2 = i13;
                        i3 = i12;
                        location = (Location) userEnteredRegions2;
                        if (location == null) {
                            UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs6 = this.enteredRegionsSavedPrefs;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                            anonymousClass2.L$1 = aVar2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(location);
                            anonymousClass2.I$0 = i2;
                            anonymousClass2.I$1 = i3;
                            anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                            anonymousClass2.label = 4;
                            userEnteredRegions2 = usersEnteredRegionsSavedPrefs6.getUserEnteredRegions(anonymousClass2);
                            if (userEnteredRegions2 == coroutine_suspended) {
                            }
                            UserSavedRegions userSavedRegions9 = (UserSavedRegions) userEnteredRegions2;
                            this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions9.getRegions(), true));
                            setMap2 = this.regionMapper.map2(userSavedRegions9.getRegions());
                            aVar2.u((Object) null);
                            return setMap2;
                        }
                        AvailableRegionsManager availableRegionsManager12 = this.availableRegionsManager;
                        anonymousClass2.L$0 = locationRegionsConfiguration3;
                        anonymousClass2.L$1 = aVar2;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                        anonymousClass2.L$4 = location;
                        anonymousClass2.I$0 = i2;
                        anonymousClass2.I$1 = i3;
                        anonymousClass2.Z$0 = zHasMinimumLocationPermissions$default;
                        anonymousClass2.label = 5;
                        allRegions = availableRegionsManager12.getAllRegions(anonymousClass2);
                        if (allRegions != coroutine_suspended) {
                            location2 = location;
                            userEnteredRegions2 = allRegions;
                            i4 = i2;
                            context3 = context2;
                            userSavedRegions3 = userSavedRegions2;
                            locationRegionsConfiguration4 = locationRegionsConfiguration3;
                            aVar3 = aVar2;
                            z = zHasMinimumLocationPermissions$default;
                            i5 = i3;
                            availableRegionsDTO = (AvailableRegionsDTO) userEnteredRegions2;
                            if (availableRegionsDTO == null) {
                            }
                            if (locationRegionsConfiguration4.getSyncUsingParentRegionId()) {
                                AvailableRegionsManager availableRegionsManager13 = this.availableRegionsManager;
                                String parentRegionId4 = locationRegionsConfiguration4.getParentRegionId();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                anonymousClass2.L$1 = aVar3;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$4 = location2;
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                anonymousClass2.I$0 = i4;
                                anonymousClass2.I$1 = i5;
                                anonymousClass2.Z$0 = z;
                                anonymousClass2.label = 7;
                                break;
                            } else {
                                availableRegionsManager = this.availableRegionsManager;
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                anonymousClass2.L$1 = aVar3;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$4 = location2;
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                anonymousClass2.I$0 = i4;
                                anonymousClass2.I$1 = i5;
                                anonymousClass2.Z$0 = z;
                                anonymousClass2.label = 6;
                                if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, anonymousClass2, 3, null) != coroutine_suspended) {
                                    availableRegionsDTO2 = availableRegionsDTO;
                                    z2 = z;
                                    i6 = i5;
                                    i7 = i4;
                                    location3 = location2;
                                    context4 = context3;
                                    locationRegionsConfiguration5 = locationRegionsConfiguration4;
                                    aVar4 = aVar3;
                                    userSavedRegions4 = userSavedRegions3;
                                    availableRegionsDTO = availableRegionsDTO2;
                                    context3 = context4;
                                    userSavedRegions3 = userSavedRegions4;
                                    locationRegionsConfiguration4 = locationRegionsConfiguration5;
                                    z = z2;
                                    i4 = i7;
                                    aVar2 = aVar4;
                                    i5 = i6;
                                    AvailableRegionsManager availableRegionsManager14 = this.availableRegionsManager;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                    anonymousClass2.L$1 = aVar2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                    anonymousClass2.L$4 = location3;
                                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                    anonymousClass2.I$0 = i4;
                                    anonymousClass2.I$1 = i5;
                                    anonymousClass2.Z$0 = z;
                                    anonymousClass2.label = 8;
                                    userEnteredRegions2 = availableRegionsManager14.getAllRegions(anonymousClass2);
                                    if (userEnteredRegions2 != coroutine_suspended) {
                                        location4 = location3;
                                        availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                        if (availableRegionsDTO3 != null) {
                                            setEmptySet = SetsKt.emptySet();
                                        } else {
                                            setEmptySet = SetsKt.emptySet();
                                        }
                                        this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                        setMap2 = this.regionMapper.map2(setEmptySet);
                                        aVar2.u((Object) null);
                                        return setMap2;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 4:
                        aVar2 = (a) anonymousClass2.L$1;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        UserSavedRegions userSavedRegions10 = (UserSavedRegions) userEnteredRegions2;
                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(userSavedRegions10.getRegions(), true));
                        setMap2 = this.regionMapper.map2(userSavedRegions10.getRegions());
                        aVar2.u((Object) null);
                        return setMap2;
                    case 5:
                        boolean z4 = anonymousClass2.Z$0;
                        int i14 = anonymousClass2.I$1;
                        int i15 = anonymousClass2.I$0;
                        Location location5 = (Location) anonymousClass2.L$4;
                        Context context6 = (Context) anonymousClass2.L$3;
                        UserSavedRegions userSavedRegions11 = (UserSavedRegions) anonymousClass2.L$2;
                        aVar3 = (a) anonymousClass2.L$1;
                        LocationRegionsConfiguration locationRegionsConfiguration8 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        i4 = i15;
                        location2 = location5;
                        context3 = context6;
                        userSavedRegions3 = userSavedRegions11;
                        locationRegionsConfiguration4 = locationRegionsConfiguration8;
                        z = z4;
                        i5 = i14;
                        availableRegionsDTO = (AvailableRegionsDTO) userEnteredRegions2;
                        if (availableRegionsDTO == null) {
                        }
                        if (locationRegionsConfiguration4.getSyncUsingParentRegionId()) {
                            AvailableRegionsManager availableRegionsManager15 = this.availableRegionsManager;
                            String parentRegionId5 = locationRegionsConfiguration4.getParentRegionId();
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                            anonymousClass2.L$1 = aVar3;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                            anonymousClass2.L$4 = location2;
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                            anonymousClass2.I$0 = i4;
                            anonymousClass2.I$1 = i5;
                            anonymousClass2.Z$0 = z;
                            anonymousClass2.label = 7;
                            break;
                        } else {
                            availableRegionsManager = this.availableRegionsManager;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                            anonymousClass2.L$1 = aVar3;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                            anonymousClass2.L$4 = location2;
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                            anonymousClass2.I$0 = i4;
                            anonymousClass2.I$1 = i5;
                            anonymousClass2.Z$0 = z;
                            anonymousClass2.label = 6;
                            if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, anonymousClass2, 3, null) != coroutine_suspended) {
                                availableRegionsDTO2 = availableRegionsDTO;
                                z2 = z;
                                i6 = i5;
                                i7 = i4;
                                location3 = location2;
                                context4 = context3;
                                locationRegionsConfiguration5 = locationRegionsConfiguration4;
                                aVar4 = aVar3;
                                userSavedRegions4 = userSavedRegions3;
                                availableRegionsDTO = availableRegionsDTO2;
                                context3 = context4;
                                userSavedRegions3 = userSavedRegions4;
                                locationRegionsConfiguration4 = locationRegionsConfiguration5;
                                z = z2;
                                i4 = i7;
                                aVar2 = aVar4;
                                i5 = i6;
                                AvailableRegionsManager availableRegionsManager16 = this.availableRegionsManager;
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                anonymousClass2.L$1 = aVar2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$4 = location3;
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                                anonymousClass2.I$0 = i4;
                                anonymousClass2.I$1 = i5;
                                anonymousClass2.Z$0 = z;
                                anonymousClass2.label = 8;
                                userEnteredRegions2 = availableRegionsManager16.getAllRegions(anonymousClass2);
                                if (userEnteredRegions2 != coroutine_suspended) {
                                    location4 = location3;
                                    availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                    if (availableRegionsDTO3 != null) {
                                        setEmptySet = SetsKt.emptySet();
                                    } else {
                                        setEmptySet = SetsKt.emptySet();
                                    }
                                    this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                    this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                    setMap2 = this.regionMapper.map2(setEmptySet);
                                    aVar2.u((Object) null);
                                    return setMap2;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 6:
                        z2 = anonymousClass2.Z$0;
                        i6 = anonymousClass2.I$1;
                        i7 = anonymousClass2.I$0;
                        availableRegionsDTO2 = (AvailableRegionsDTO) anonymousClass2.L$5;
                        location3 = (Location) anonymousClass2.L$4;
                        context4 = (Context) anonymousClass2.L$3;
                        userSavedRegions4 = (UserSavedRegions) anonymousClass2.L$2;
                        aVar4 = (a) anonymousClass2.L$1;
                        locationRegionsConfiguration5 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(userEnteredRegions2);
                            availableRegionsDTO = availableRegionsDTO2;
                            context3 = context4;
                            userSavedRegions3 = userSavedRegions4;
                            locationRegionsConfiguration4 = locationRegionsConfiguration5;
                            z = z2;
                            i4 = i7;
                            aVar2 = aVar4;
                            i5 = i6;
                            AvailableRegionsManager availableRegionsManager17 = this.availableRegionsManager;
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                            anonymousClass2.L$1 = aVar2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                            anonymousClass2.L$4 = location3;
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                            anonymousClass2.I$0 = i4;
                            anonymousClass2.I$1 = i5;
                            anonymousClass2.Z$0 = z;
                            anonymousClass2.label = 8;
                            userEnteredRegions2 = availableRegionsManager17.getAllRegions(anonymousClass2);
                            if (userEnteredRegions2 != coroutine_suspended) {
                                location4 = location3;
                                availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                                if (availableRegionsDTO3 != null) {
                                    setEmptySet = SetsKt.emptySet();
                                } else {
                                    setEmptySet = SetsKt.emptySet();
                                }
                                this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                                this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                                setMap2 = this.regionMapper.map2(setEmptySet);
                                aVar2.u((Object) null);
                                return setMap2;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th3) {
                            th = th3;
                            aVar5 = aVar4;
                            aVar5.u((Object) null);
                            throw th;
                        }
                    case 7:
                        z2 = anonymousClass2.Z$0;
                        i6 = anonymousClass2.I$1;
                        i7 = anonymousClass2.I$0;
                        availableRegionsDTO2 = (AvailableRegionsDTO) anonymousClass2.L$5;
                        location3 = (Location) anonymousClass2.L$4;
                        context4 = (Context) anonymousClass2.L$3;
                        userSavedRegions4 = (UserSavedRegions) anonymousClass2.L$2;
                        aVar4 = (a) anonymousClass2.L$1;
                        locationRegionsConfiguration5 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        availableRegionsDTO = availableRegionsDTO2;
                        context3 = context4;
                        userSavedRegions3 = userSavedRegions4;
                        locationRegionsConfiguration4 = locationRegionsConfiguration5;
                        z = z2;
                        i4 = i7;
                        aVar2 = aVar4;
                        i5 = i6;
                        AvailableRegionsManager availableRegionsManager18 = this.availableRegionsManager;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                        anonymousClass2.L$1 = aVar2;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userSavedRegions3);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(context3);
                        anonymousClass2.L$4 = location3;
                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(availableRegionsDTO);
                        anonymousClass2.I$0 = i4;
                        anonymousClass2.I$1 = i5;
                        anonymousClass2.Z$0 = z;
                        anonymousClass2.label = 8;
                        userEnteredRegions2 = availableRegionsManager18.getAllRegions(anonymousClass2);
                        if (userEnteredRegions2 != coroutine_suspended) {
                            location4 = location3;
                            availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                            if (availableRegionsDTO3 != null) {
                                setEmptySet = SetsKt.emptySet();
                            } else {
                                setEmptySet = SetsKt.emptySet();
                            }
                            this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                            this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                            setMap2 = this.regionMapper.map2(setEmptySet);
                            aVar2.u((Object) null);
                            return setMap2;
                        }
                        return coroutine_suspended;
                    case 8:
                        location4 = (Location) anonymousClass2.L$4;
                        aVar2 = (a) anonymousClass2.L$1;
                        ResultKt.throwOnFailure(userEnteredRegions2);
                        availableRegionsDTO3 = (AvailableRegionsDTO) userEnteredRegions2;
                        if (availableRegionsDTO3 != null) {
                            setEmptySet = SetsKt.emptySet();
                        } else {
                            setEmptySet = SetsKt.emptySet();
                        }
                        this.enteredRegionsSavedPrefs.saveEnteredRegions(setEmptySet);
                        this.eventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsQueried(setEmptySet, false));
                        setMap2 = this.regionMapper.map2(setEmptySet);
                        aVar2.u((Object) null);
                        return setMap2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            aVar5 = obj;
        }
    }

    @Deprecated(message = "Use invokeWithCacheTTL instead", replaceWith = @ReplaceWith(expression = "invokeWithCacheTTL(USER_CACHED_REGIONS_VALID_TTL_IN_MILLIS, parameters)", imports = {"com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase.Companion.USER_CACHED_REGIONS_VALID_TTL_IN_MILLIS"}))
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public Object invoke2(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Continuation<? super Result<? extends Set<Region>, ? extends Exception>> continuation) {
        return invokeWithCacheTTL$location_regions_release(10000L, locationRegionsConfiguration, continuation);
    }
}
