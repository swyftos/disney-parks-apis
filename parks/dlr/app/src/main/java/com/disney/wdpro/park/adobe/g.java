package com.disney.wdpro.park.adobe;

import android.location.Location;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Places;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationRegionsEventHandler;
import com.google.android.gms.location.Geofence;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00130!j\b\u0012\u0004\u0012\u00020\u0013`\"2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b(\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010-\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00100\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00101\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u00102\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00103\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010.R\u0014\u00104\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/park/adobe/g;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationRegionsEventHandler;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", "locationServicesHandler", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;)V", "", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "enteredRegions", "", "transitionType", "", "f", "(Ljava/util/Set;I)V", "", "Lcom/google/android/gms/location/Geofence;", "adobeGeofences", "e", "(Ljava/util/List;I)V", "", "errorMessage", "d", "(Ljava/lang/String;)V", "eventName", "regions", "g", "(Ljava/lang/String;Ljava/util/Set;)V", "Landroid/location/Location;", "location", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "h", "(Ljava/util/Set;ILandroid/location/Location;)Ljava/util/ArrayList;", "onRegionsEntered", "(Ljava/util/Set;)V", "exitingRegions", "onRegionsExited", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/analytics/o;", "ADOBE_PLACES_KEY", "Ljava/lang/String;", "GEOFENCE_EVENT", "GEOFENCE_ENTRY", "GEOFENCE_EXIT", "LOCATION_SERVICES_ID_KEY", "SOURCE_ID_KEY", "ADOBE_POI_LIMIT", "I", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdobeLocationEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdobeLocationEventHandler.kt\ncom/disney/wdpro/park/adobe/AdobeLocationEventHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1869#2,2:102\n1869#2,2:104\n1617#2,9:106\n1869#2:115\n1870#2:117\n1626#2:118\n1#3:116\n*S KotlinDebug\n*F\n+ 1 AdobeLocationEventHandler.kt\ncom/disney/wdpro/park/adobe/AdobeLocationEventHandler\n*L\n67#1:102,2\n79#1:104,2\n90#1:106,9\n90#1:115\n90#1:117\n90#1:118\n90#1:116\n*E\n"})
public final class g extends DisneyLocationRegionsEventHandler {
    public static final int $stable = 8;

    @NotNull
    private final String ADOBE_PLACES_KEY;
    private final int ADOBE_POI_LIMIT;

    @NotNull
    private final String GEOFENCE_ENTRY;

    @NotNull
    private final String GEOFENCE_EVENT;

    @NotNull
    private final String GEOFENCE_EXIT;

    @NotNull
    private final String LOCATION_SERVICES_ID_KEY;

    @NotNull
    private final String SOURCE_ID_KEY;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.adobe.AdobeLocationEventHandler$processRegions$1", f = "AdobeLocationEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAdobeLocationEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdobeLocationEventHandler.kt\ncom/disney/wdpro/park/adobe/AdobeLocationEventHandler$processRegions$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<Geofence> $adobeGeofences;
        final /* synthetic */ Location $location;
        final /* synthetic */ int $transitionType;
        int label;
        final /* synthetic */ g this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Location location, g gVar, ArrayList<Geofence> arrayList, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$location = location;
            this.this$0 = gVar;
            this.$adobeGeofences = arrayList;
            this.$transitionType = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(g gVar, ArrayList arrayList, int i, List list) {
            gVar.e(arrayList, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(g gVar, ArrayList arrayList, int i, com.adobe.marketing.mobile.places.n nVar) {
            gVar.e(arrayList, i);
            if (nVar != null) {
                gVar.d(nVar.toString());
            }
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$location, this.this$0, this.$adobeGeofences, this.$transitionType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Location location = this.$location;
            final g gVar = this.this$0;
            final ArrayList<Geofence> arrayList = this.$adobeGeofences;
            final int i = this.$transitionType;
            try {
                Result.Companion companion = Result.Companion;
                Places.c(location, gVar.ADOBE_POI_LIMIT, new AdobeCallback() { // from class: com.disney.wdpro.park.adobe.e
                    public final void b(Object obj3) {
                        g.a.d(gVar, arrayList, i, (List) obj3);
                    }
                }, new AdobeCallback() { // from class: com.disney.wdpro.park.adobe.f
                    public final void b(Object obj3) {
                        g.a.e(gVar, arrayList, i, (com.adobe.marketing.mobile.places.n) obj3);
                    }
                });
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            g gVar2 = this.this$0;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                gVar2.d(th2.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull LocationServicesEventHandler locationServicesEventHandler) {
        super(SetsKt.emptySet(), locationServicesEventHandler);
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(locationServicesEventHandler, "locationServicesHandler");
        this.locationMonitor = lVar;
        this.crashHelper = oVar;
        this.ADOBE_PLACES_KEY = "adobe_places";
        this.GEOFENCE_EVENT = "GeofenceEvent";
        this.GEOFENCE_ENTRY = "GeofenceEntry";
        this.GEOFENCE_EXIT = "GeofenceExit";
        this.LOCATION_SERVICES_ID_KEY = "locationServicesId";
        this.SOURCE_ID_KEY = "sourceId";
        this.ADOBE_POI_LIMIT = 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String errorMessage) {
        this.crashHelper.recordHandledException(new Exception("Adobe Place Exception: " + errorMessage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(List<? extends Geofence> adobeGeofences, int transitionType) {
        Iterator<T> it = adobeGeofences.iterator();
        while (it.hasNext()) {
            Places.f((Geofence) it.next(), transitionType);
        }
    }

    private final void f(Set<Region> enteredRegions, int transitionType) {
        Location locationC = this.locationMonitor.c(false);
        ArrayList<Geofence> arrayListH = h(enteredRegions, transitionType, locationC);
        if (arrayListH.isEmpty()) {
            return;
        }
        kotlinx.coroutines.i.d(x1.a, g1.a(), (r0) null, new a(locationC, this, arrayListH, transitionType, null), 2, (Object) null);
    }

    private final void g(String eventName, Set<Region> regions) {
        for (Region region : regions) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(this.LOCATION_SERVICES_ID_KEY, region.getId());
            String str = this.SOURCE_ID_KEY;
            String sourceId = region.getSourceId();
            if (sourceId == null) {
                sourceId = "";
            }
            linkedHashMap.put(str, sourceId);
            Map thirdPartyIdentifiers = region.getThirdPartyIdentifiers();
            if (thirdPartyIdentifiers == null) {
                thirdPartyIdentifiers = MapsKt.emptyMap();
            }
            linkedHashMap.putAll(thirdPartyIdentifiers);
            this.crashHelper.recordCustomEvent(this.GEOFENCE_EVENT, eventName, MapsKt.toMap(linkedHashMap));
        }
    }

    private final ArrayList<Geofence> h(Set<Region> enteredRegions, int transitionType, Location location) {
        Geofence geofenceBuild;
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = enteredRegions.iterator();
        while (it.hasNext()) {
            Map thirdPartyIdentifiers = ((Region) it.next()).getThirdPartyIdentifiers();
            if (thirdPartyIdentifiers == null || (str = (String) thirdPartyIdentifiers.get(this.ADOBE_PLACES_KEY)) == null) {
                geofenceBuild = null;
            } else {
                Geofence.Builder transitionTypes = new Geofence.Builder().setRequestId(str).setExpirationDuration(0L).setTransitionTypes(transitionType);
                Intrinsics.checkNotNullExpressionValue(transitionTypes, "setTransitionTypes(...)");
                if (location == null || transitionTypes.setCircularRegion(location.getLatitude(), location.getLongitude(), location.getAccuracy()) == null) {
                    Intrinsics.checkNotNullExpressionValue(transitionTypes.setCircularRegion(0.0d, 0.0d, 1.0f), "setCircularRegion(...)");
                }
                geofenceBuild = transitionTypes.build();
            }
            if (geofenceBuild != null) {
                arrayList.add(geofenceBuild);
            }
        }
        return new ArrayList<>(arrayList);
    }

    public void onRegionsEntered(@NotNull Set<Region> enteredRegions) {
        Intrinsics.checkNotNullParameter(enteredRegions, "enteredRegions");
        f(enteredRegions, 1);
        g(this.GEOFENCE_ENTRY, enteredRegions);
    }

    public void onRegionsExited(@NotNull Set<Region> exitingRegions) {
        Intrinsics.checkNotNullParameter(exitingRegions, "exitingRegions");
        f(exitingRegions, 2);
        g(this.GEOFENCE_EXIT, exitingRegions);
    }
}
