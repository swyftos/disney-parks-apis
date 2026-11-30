package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationPermissionChecker;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import com.disney.wdpro.locationservices.location_core.geofence.model.CurrentPlace;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CurrentPlaceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CurrentPlacePrefs;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.LocationRegionsMonitorUseCaseException;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_current_place/GetCurrentPlaceUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "currentPlacePrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CurrentPlacePrefs;", "geocoderHelper", "Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CurrentPlacePrefs;Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;)V", "execute", "parameters", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@Instrumented
public final class GetCurrentPlaceUseCase extends BaseIOUseCase<LocationRegionsConfiguration, CurrentPlace> {
    private static final long CURRENT_PLACE_CODE_CACHE_TTL = 3600000;

    @NotNull
    private final CurrentPlacePrefs currentPlacePrefs;

    @NotNull
    private final DisneyLocationManager disneyLocationManager;

    @NotNull
    private final GeocoderHelper geocoderHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place.GetCurrentPlaceUseCase$execute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place.GetCurrentPlaceUseCase", f = "GetCurrentPlaceUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {33, 39, 40}, m = "execute", n = {"parameters", "context", "hasLocationPermissions", "parameters", "context", "savedCurrentPlaceInfo", "hasLocationPermissions", "parameters", "context", "savedCurrentPlaceInfo", "location", "hasLocationPermissions"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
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
            return GetCurrentPlaceUseCase.this.execute((LocationRegionsConfiguration) null, (Continuation<? super CurrentPlace>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetCurrentPlaceUseCase(@NotNull CurrentPlacePrefs currentPlacePrefs, @NotNull GeocoderHelper geocoderHelper, @NotNull DisneyLocationManager disneyLocationManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(currentPlacePrefs, "currentPlacePrefs");
        Intrinsics.checkNotNullParameter(geocoderHelper, "geocoderHelper");
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        this.currentPlacePrefs = currentPlacePrefs;
        this.geocoderHelper = geocoderHelper;
        this.disneyLocationManager = disneyLocationManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0115, code lost:
    
        if (r13 == r1) goto L40;
     */
    @Override // com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Continuation<? super CurrentPlace> continuation) throws LocationRegionsMonitorUseCaseException {
        AnonymousClass1 anonymousClass1;
        boolean zHasMinimumLocationPermissions$default;
        Context context;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        boolean z;
        CurrentPlaceInfo currentPlaceInfo;
        Location location;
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
        Object currentPlaceCode = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(currentPlaceCode);
            Context context2 = locationRegionsConfiguration.getAppContext().get();
            if (context2 == null) {
                throw new IllegalStateException("No app context.");
            }
            zHasMinimumLocationPermissions$default = LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, context2, null, 2, null);
            if (!zHasMinimumLocationPermissions$default) {
                throw new LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError.NoLocationPermissions.INSTANCE);
            }
            CurrentPlacePrefs currentPlacePrefs = this.currentPlacePrefs;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context2);
            anonymousClass1.Z$0 = zHasMinimumLocationPermissions$default;
            anonymousClass1.label = 1;
            Object obj = currentPlacePrefs.get(anonymousClass1);
            if (obj != coroutine_suspended) {
                context = context2;
                currentPlaceCode = obj;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            boolean z2 = anonymousClass1.Z$0;
            Context context3 = (Context) anonymousClass1.L$1;
            LocationRegionsConfiguration locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass1.L$0;
            ResultKt.throwOnFailure(currentPlaceCode);
            zHasMinimumLocationPermissions$default = z2;
            locationRegionsConfiguration = locationRegionsConfiguration3;
            context = context3;
        } else if (i2 == 2) {
            z = anonymousClass1.Z$0;
            currentPlaceInfo = (CurrentPlaceInfo) anonymousClass1.L$2;
            context = (Context) anonymousClass1.L$1;
            locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass1.L$0;
            ResultKt.throwOnFailure(currentPlaceCode);
            location = (Location) currentPlaceCode;
            if (location != null) {
                throw new IllegalStateException("No location found.");
            }
            GeocoderHelper geocoderHelper = this.geocoderHelper;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(currentPlaceInfo);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(location);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 3;
            currentPlaceCode = geocoderHelper.getCurrentPlaceCode(location, anonymousClass1);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(currentPlaceCode);
        }
        CurrentPlace currentPlace = (CurrentPlace) currentPlaceCode;
        if (currentPlace == null) {
            throw new IllegalStateException("No Country Code");
        }
        this.currentPlacePrefs.save(currentPlace);
        return currentPlace;
        CurrentPlaceInfo currentPlaceInfo2 = (CurrentPlaceInfo) currentPlaceCode;
        if (currentPlaceInfo2 != null && System.currentTimeMillis() - currentPlaceInfo2.getTimeSaved() < CURRENT_PLACE_CODE_CACHE_TTL) {
            Object objFromJson = GsonInstrumentation.fromJson(new Gson(), currentPlaceInfo2.getCurrentPlace(), CurrentPlace.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return objFromJson;
        }
        DisneyLocationManager disneyLocationManager = this.disneyLocationManager;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(currentPlaceInfo2);
        anonymousClass1.Z$0 = zHasMinimumLocationPermissions$default;
        anonymousClass1.label = 2;
        Object immediateLocation = disneyLocationManager.getImmediateLocation(anonymousClass1);
        if (immediateLocation != coroutine_suspended) {
            locationRegionsConfiguration2 = locationRegionsConfiguration;
            z = zHasMinimumLocationPermissions$default;
            currentPlaceInfo = currentPlaceInfo2;
            currentPlaceCode = immediateLocation;
            location = (Location) currentPlaceCode;
            if (location != null) {
                throw new IllegalStateException("No location found.");
            }
            GeocoderHelper geocoderHelper2 = this.geocoderHelper;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(currentPlaceInfo);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(location);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 3;
            currentPlaceCode = geocoderHelper2.getCurrentPlaceCode(location, anonymousClass1);
        }
        return coroutine_suspended;
    }
}
