package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationPermissionChecker;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.UserSavedRegions;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CountryCodeInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CountryCodePrefs;
import com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.LocationRegionsMonitorUseCaseException;
import java.util.Iterator;
import java.util.Map;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "enteredRegionsSavedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "countryCodePrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CountryCodePrefs;", "geocoderHelper", "Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/CountryCodePrefs;Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;)V", "execute", "parameters", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nGetCountryCodeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCountryCodeUseCase.kt\ncom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n295#2,2:58\n*S KotlinDebug\n*F\n+ 1 GetCountryCodeUseCase.kt\ncom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase\n*L\n40#1:58,2\n*E\n"})
public final class GetCountryCodeUseCase extends BaseIOUseCase<LocationRegionsConfiguration, String> {
    private static final long COUNTRY_CODE_CACHE_TTL = 3600000;

    @NotNull
    private final CountryCodePrefs countryCodePrefs;

    @NotNull
    private final DisneyLocationManager disneyLocationManager;

    @NotNull
    private final UsersEnteredRegionsSavedPrefs enteredRegionsSavedPrefs;

    @NotNull
    private final GeocoderHelper geocoderHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code.GetCountryCodeUseCase$execute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code.GetCountryCodeUseCase", f = "GetCountryCodeUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {33, 38, 48, 49}, m = "execute", n = {"parameters", "context", "hasLocationPermissions", "parameters", "context", "savedCountryCodeInfo", "hasLocationPermissions", "parameters", "context", "savedCountryCodeInfo", "cachedRegions", "destinationCountryCode", "hasLocationPermissions", "parameters", "context", "savedCountryCodeInfo", "cachedRegions", "destinationCountryCode", "location", "hasLocationPermissions"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return GetCountryCodeUseCase.this.execute((LocationRegionsConfiguration) null, (Continuation<? super String>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GetCountryCodeUseCase(@NotNull UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, @NotNull CountryCodePrefs countryCodePrefs, @NotNull GeocoderHelper geocoderHelper, @NotNull DisneyLocationManager disneyLocationManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(usersEnteredRegionsSavedPrefs, "enteredRegionsSavedPrefs");
        Intrinsics.checkNotNullParameter(countryCodePrefs, "countryCodePrefs");
        Intrinsics.checkNotNullParameter(geocoderHelper, "geocoderHelper");
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        this.enteredRegionsSavedPrefs = usersEnteredRegionsSavedPrefs;
        this.countryCodePrefs = countryCodePrefs;
        this.geocoderHelper = geocoderHelper;
        this.disneyLocationManager = disneyLocationManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0140  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01be  */
    /* JADX WARN: Code duplicated, block: B:74:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a9, code lost:
    
        if (r15 == r1) goto L61;
     */
    @Override // com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Continuation<? super String> continuation) throws LocationRegionsMonitorUseCaseException {
        AnonymousClass1 anonymousClass1;
        Context context;
        boolean zHasMinimumLocationPermissions$default;
        Object obj;
        CountryCodeInfo countryCodeInfo;
        Context context2;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        boolean z;
        Context context3;
        UserSavedRegions userSavedRegions;
        Iterator<T> it;
        Object next;
        RegionDTO regionDTO;
        Object immediateLocation;
        UserSavedRegions userSavedRegions2;
        LocationRegionsConfiguration locationRegionsConfiguration3;
        String str;
        Map<String, String> thirdPartyIdentifiers;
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
        Object countryCode = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        String str2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(countryCode);
            context = locationRegionsConfiguration.getAppContext().get();
            if (context == null) {
                throw new IllegalStateException("No app context.");
            }
            zHasMinimumLocationPermissions$default = LocationPermissionChecker.hasMinimumLocationPermissions$default(LocationPermissionChecker.INSTANCE, context, null, 2, null);
            if (!zHasMinimumLocationPermissions$default) {
                throw new LocationRegionsMonitorUseCaseException(DisneyLocationRegionsMonitorError.NoLocationPermissions.INSTANCE);
            }
            CountryCodePrefs countryCodePrefs = this.countryCodePrefs;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.Z$0 = zHasMinimumLocationPermissions$default;
            anonymousClass1.label = 1;
            obj = countryCodePrefs.get(anonymousClass1);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            boolean z2 = anonymousClass1.Z$0;
            context = (Context) anonymousClass1.L$1;
            LocationRegionsConfiguration locationRegionsConfiguration4 = (LocationRegionsConfiguration) anonymousClass1.L$0;
            ResultKt.throwOnFailure(countryCode);
            zHasMinimumLocationPermissions$default = z2;
            locationRegionsConfiguration = locationRegionsConfiguration4;
            obj = countryCode;
        } else {
            if (i2 == 2) {
                z = anonymousClass1.Z$0;
                CountryCodeInfo countryCodeInfo2 = (CountryCodeInfo) anonymousClass1.L$2;
                Context context4 = (Context) anonymousClass1.L$1;
                LocationRegionsConfiguration locationRegionsConfiguration5 = (LocationRegionsConfiguration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(countryCode);
                context2 = context4;
                countryCodeInfo = countryCodeInfo2;
                locationRegionsConfiguration2 = locationRegionsConfiguration5;
                context3 = context2;
                userSavedRegions = (UserSavedRegions) countryCode;
                it = userSavedRegions.getRegions().iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((RegionDTO) next).getRegionLevel() != RegionLevelDTO.DESTINATION);
                regionDTO = (RegionDTO) next;
                if (regionDTO != null && (thirdPartyIdentifiers = regionDTO.getThirdPartyIdentifiers()) != null) {
                    str2 = thirdPartyIdentifiers.get("country_code");
                }
                if (str2 != null) {
                    this.countryCodePrefs.save(str2);
                    return str2;
                }
                DisneyLocationManager disneyLocationManager = this.disneyLocationManager;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(userSavedRegions);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 3;
                immediateLocation = disneyLocationManager.getImmediateLocation(anonymousClass1);
                if (immediateLocation != coroutine_suspended) {
                    userSavedRegions2 = userSavedRegions;
                    countryCode = immediateLocation;
                    String str3 = str2;
                    locationRegionsConfiguration3 = locationRegionsConfiguration2;
                    str = str3;
                    location = (Location) countryCode;
                    if (location == null) {
                        throw new IllegalStateException("No location found.");
                    }
                    GeocoderHelper geocoderHelper = this.geocoderHelper;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(location);
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.label = 4;
                    countryCode = geocoderHelper.getCountryCode(location, anonymousClass1);
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                z = anonymousClass1.Z$0;
                str = (String) anonymousClass1.L$4;
                userSavedRegions2 = (UserSavedRegions) anonymousClass1.L$3;
                countryCodeInfo = (CountryCodeInfo) anonymousClass1.L$2;
                context3 = (Context) anonymousClass1.L$1;
                locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass1.L$0;
                ResultKt.throwOnFailure(countryCode);
                location = (Location) countryCode;
                if (location == null) {
                    throw new IllegalStateException("No location found.");
                }
                GeocoderHelper geocoderHelper2 = this.geocoderHelper;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(location);
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 4;
                countryCode = geocoderHelper2.getCountryCode(location, anonymousClass1);
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(countryCode);
            }
        }
        String str4 = (String) countryCode;
        if (str4 == null) {
            throw new IllegalStateException("No Country Code");
        }
        this.countryCodePrefs.save(str4);
        return str4;
        countryCodeInfo = (CountryCodeInfo) obj;
        if (countryCodeInfo != null && System.currentTimeMillis() - countryCodeInfo.getTimeSaved() < COUNTRY_CODE_CACHE_TTL) {
            return countryCodeInfo.getCountryCode();
        }
        UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs = this.enteredRegionsSavedPrefs;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
        anonymousClass1.Z$0 = zHasMinimumLocationPermissions$default;
        anonymousClass1.label = 2;
        Object userEnteredRegions = usersEnteredRegionsSavedPrefs.getUserEnteredRegions(anonymousClass1);
        if (userEnteredRegions != coroutine_suspended) {
            context2 = context;
            locationRegionsConfiguration2 = locationRegionsConfiguration;
            z = zHasMinimumLocationPermissions$default;
            countryCode = userEnteredRegions;
            context3 = context2;
            userSavedRegions = (UserSavedRegions) countryCode;
            it = userSavedRegions.getRegions().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((RegionDTO) next).getRegionLevel() != RegionLevelDTO.DESTINATION);
            regionDTO = (RegionDTO) next;
            if (regionDTO != null) {
                str2 = thirdPartyIdentifiers.get("country_code");
            }
            if (str2 != null) {
                this.countryCodePrefs.save(str2);
                return str2;
            }
            DisneyLocationManager disneyLocationManager2 = this.disneyLocationManager;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(userSavedRegions);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 3;
            immediateLocation = disneyLocationManager2.getImmediateLocation(anonymousClass1);
            if (immediateLocation != coroutine_suspended) {
                userSavedRegions2 = userSavedRegions;
                countryCode = immediateLocation;
                String str5 = str2;
                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                str = str5;
                location = (Location) countryCode;
                if (location == null) {
                    throw new IllegalStateException("No location found.");
                }
                GeocoderHelper geocoderHelper3 = this.geocoderHelper;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(countryCodeInfo);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(userSavedRegions2);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(location);
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 4;
                countryCode = geocoderHelper3.getCountryCode(location, anonymousClass1);
            }
        }
        return coroutine_suspended;
    }
}
