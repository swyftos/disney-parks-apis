package com.disney.wdpro.locationservices.location_core.geocoder;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_core.geofence.model.CurrentPlace;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;", C4Constants.LogDomain.DEFAULT, "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getCountryCode", C4Constants.LogDomain.DEFAULT, "location", "Landroid/location/Location;", "(Landroid/location/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentPlaceCode", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GeocoderHelper {
    private final Context appContext;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper$getCountryCode$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper$getCountryCode$2", f = "GeocoderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ Location $location;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Location location, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$location = location;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GeocoderHelper.this.new AnonymousClass2(this.$location, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String countryCode;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeocoderHelper geocoderHelper = GeocoderHelper.this;
            Location location = this.$location;
            try {
                Result.Companion companion = Result.Companion;
                List<Address> fromLocation = new Geocoder(geocoderHelper.appContext, Locale.US).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (fromLocation == null) {
                    countryCode = null;
                    break;
                }
                Iterator<T> it = fromLocation.iterator();
                do {
                    if (!it.hasNext()) {
                        countryCode = null;
                        break;
                    }
                    countryCode = ((Address) it.next()).getCountryCode();
                } while (countryCode == null);
                obj2 = Result.constructor-impl(countryCode);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                return null;
            }
            return obj2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper$getCurrentPlaceCode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper$getCurrentPlaceCode$2", f = "GeocoderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03402 extends SuspendLambda implements Function2<p0, Continuation<? super CurrentPlace>, Object> {
        final /* synthetic */ Location $location;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03402(Location location, Continuation<? super C03402> continuation) {
            super(2, continuation);
            this.$location = location;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03402 c03402 = GeocoderHelper.this.new C03402(this.$location, continuation);
            c03402.L$0 = obj;
            return c03402;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x006d  */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            CurrentPlace currentPlace;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeocoderHelper geocoderHelper = GeocoderHelper.this;
            Location location = this.$location;
            try {
                Result.Companion companion = Result.Companion;
                List<Address> fromLocation = new Geocoder(geocoderHelper.appContext, Locale.US).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                if (fromLocation != null) {
                    Iterator<T> it = fromLocation.iterator();
                    if (it.hasNext()) {
                        Address address = (Address) it.next();
                        String countryCode = address.getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        String adminArea = address.getAdminArea();
                        Intrinsics.checkNotNullExpressionValue(adminArea, "getAdminArea(...)");
                        String locality = address.getLocality();
                        Intrinsics.checkNotNullExpressionValue(locality, "getLocality(...)");
                        currentPlace = new CurrentPlace(countryCode, adminArea, locality, address.getLatitude(), address.getLongitude());
                    } else {
                        currentPlace = null;
                    }
                } else {
                    currentPlace = null;
                }
                obj2 = Result.constructor-impl(currentPlace);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                return null;
            }
            return obj2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super CurrentPlace> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GeocoderHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
    }

    public final Object getCountryCode(Location location, Continuation<? super String> continuation) {
        return i.g(g1.b(), new AnonymousClass2(location, null), continuation);
    }

    public final Object getCurrentPlaceCode(Location location, Continuation<? super CurrentPlace> continuation) {
        return i.g(g1.b(), new C03402(location, null), continuation);
    }
}
