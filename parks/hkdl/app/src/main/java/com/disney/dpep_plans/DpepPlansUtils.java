package com.disney.dpep_plans;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.dpep_plans.util.serializers.DateSerializer;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.google.common.base.p;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mw.t;
import tw.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J1\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010#2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010#¢\u0006\u0004\b%\u0010&R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010(¨\u0006)"}, d2 = {"Lcom/disney/dpep_plans/DpepPlansUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "extractDestinationCode", "(Ljava/lang/String;)Lcom/disney/wdpro/service/business/DestinationCode;", "serviceCallSource", "Lcom/disney/wdpro/service/business/ItineraryServiceCallSource;", "extractServiceCallSource", "(Ljava/lang/String;)Lcom/disney/wdpro/service/business/ItineraryServiceCallSource;", "plansRequestType", "Ltw/a;", "extractPlansRequestType", "(Ljava/lang/String;)Ltw/a;", C4Constants.LogDomain.DEFAULT, "strItineraryTypes", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/service/business/ItineraryType;", "extractItineraryTypes", "(Ljava/util/List;)Ljava/util/List;", "groups", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/service/business/GuestLocatorGroupsType;", "extractGuestLocatorGroups", "(Ljava/util/List;)Ljava/util/Set;", "Lmw/t;", "itineraryCacheApiClient", "Lcom/disney/wdpro/commons/x;", "time", C4Constants.LogDomain.DEFAULT, "init", "(Lmw/t;Lcom/disney/wdpro/commons/x;)V", C4Constants.LogDomain.DEFAULT, MethodChannelParams.DATA, "getItineraryPlansFlutterResponse", "(Ljava/util/Map;)Ljava/util/Map;", "Lmw/t;", "Lcom/disney/wdpro/commons/x;", "dpep_plans_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nDpepPlansUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpepPlansUtils.kt\ncom/disney/dpep_plans/DpepPlansUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1869#2,2:130\n1869#2,2:132\n*S KotlinDebug\n*F\n+ 1 DpepPlansUtils.kt\ncom/disney/dpep_plans/DpepPlansUtils\n*L\n107#1:130,2\n119#1:132,2\n*E\n"})
public final class DpepPlansUtils {
    public static final DpepPlansUtils INSTANCE = new DpepPlansUtils();
    private static t itineraryCacheApiClient;
    private static x time;

    private DpepPlansUtils() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final DestinationCode extractDestinationCode(String destinationCode) {
        if (destinationCode == null) {
            return null;
        }
        switch (destinationCode.hashCode()) {
            case 67501:
                if (destinationCode.equals("DCL")) {
                    return DestinationCode.DCL;
                }
                return null;
            case 67786:
                if (destinationCode.equals("DLR")) {
                    return DestinationCode.DLR;
                }
                return null;
            case 85802:
                if (destinationCode.equals("WDW")) {
                    return DestinationCode.WDW;
                }
                return null;
            case 2219211:
                if (destinationCode.equals("HKDL")) {
                    return DestinationCode.HKDL;
                }
                return null;
            default:
                return null;
        }
    }

    private final Set<GuestLocatorGroupsType> extractGuestLocatorGroups(List<String> groups) {
        List<String> list = groups;
        if (list == null || list.isEmpty()) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : groups) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1514517483) {
                if (iHashCode != -1077867290) {
                    if (iHashCode == -763803305 && str.equals("MY_FAMILY")) {
                        linkedHashSet.add(GuestLocatorGroupsType.MY_FAMILY);
                    }
                } else if (str.equals("GUEST_PASSES")) {
                    linkedHashSet.add(GuestLocatorGroupsType.GUEST_PASSES);
                }
            } else if (str.equals("TRIPS_PARTY")) {
                linkedHashSet.add(GuestLocatorGroupsType.TRIPS_PARTY);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return linkedHashSet;
    }

    private final List<ItineraryType> extractItineraryTypes(List<String> strItineraryTypes) {
        ArrayList arrayList = new ArrayList();
        if (strItineraryTypes != null) {
            Iterator<T> it = strItineraryTypes.iterator();
            while (it.hasNext()) {
                ItineraryType itineraryTypeFindType = ItineraryType.findType((String) it.next());
                if (itineraryTypeFindType != null) {
                    arrayList.add(itineraryTypeFindType);
                }
            }
        }
        return arrayList;
    }

    private final a extractPlansRequestType(String plansRequestType) {
        if (Intrinsics.areEqual(plansRequestType, "today")) {
            return a.TODAY_PLANS;
        }
        return Intrinsics.areEqual(plansRequestType, "tomorrowOnwards") ? a.TOMORROW_ONWARDS_PLANS : a.FULL_PLANS;
    }

    private final ItineraryServiceCallSource extractServiceCallSource(String serviceCallSource) {
        ItineraryServiceCallSource itineraryServiceCallSourceFindStatus = ItineraryServiceCallSource.findStatus(serviceCallSource);
        Intrinsics.checkNotNullExpressionValue(itineraryServiceCallSourceFindStatus, "findStatus(...)");
        return itineraryServiceCallSourceFindStatus;
    }

    public final Map<String, Object> getItineraryPlansFlutterResponse(Map<String, ? extends Object> data) throws IOException {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        DestinationCode destinationCodeExtractDestinationCode = extractDestinationCode((String) data.get("destinationCode"));
        p.u(destinationCodeExtractDestinationCode, "DestinationCode cannot be null.", new Object[0]);
        Boolean bool = (Boolean) data.get("invalidateCache");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        ItineraryServiceCallSource itineraryServiceCallSourceExtractServiceCallSource = extractServiceCallSource((String) data.get("serviceCallSource"));
        Boolean bool2 = (Boolean) data.get("includeUserPlansOnly");
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        a aVarExtractPlansRequestType = extractPlansRequestType((String) data.get("dateOfPlans"));
        List<ItineraryType> listExtractItineraryTypes = extractItineraryTypes((List) data.get("itineraryTypes"));
        Object obj = data.get("guestLocatorGroups");
        Set<GuestLocatorGroupsType> setExtractGuestLocatorGroups = extractGuestLocatorGroups(obj instanceof List ? (List) obj : null);
        ow.a.C0143a c0143aY = new ow.a.C0143a().r(destinationCodeExtractDestinationCode).u(zBooleanValue).z(itineraryServiceCallSourceExtractServiceCallSource).v(listExtractItineraryTypes).x(zBooleanValue2).y(aVarExtractPlansRequestType);
        if (setExtractGuestLocatorGroups != null) {
            c0143aY.s(setExtractGuestLocatorGroups);
        }
        ow.a aVarQ = c0143aY.q();
        t tVar = itineraryCacheApiClient;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itineraryCacheApiClient");
            tVar = null;
        }
        ItineraryResponse itineraryResponseA = tVar.a(aVarQ);
        Intrinsics.checkNotNullExpressionValue(itineraryResponseA, "retrieveMyPlans(...)");
        GsonBuilder gsonBuilder = new GsonBuilder();
        x xVar = time;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar = null;
        }
        Gson gsonCreate = gsonBuilder.registerTypeAdapter(Date.class, new DateSerializer(xVar)).create();
        List itineraryItems = itineraryResponseA.getItineraryItems();
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("itineraryItems", gsonCreate == null ? gsonCreate.toJson(itineraryItems) : GsonInstrumentation.toJson(gsonCreate, itineraryItems)), TuplesKt.to("destinationCode", destinationCodeExtractDestinationCode != null ? destinationCodeExtractDestinationCode.getDestinationCode() : null)});
    }

    public final void init(t itineraryCacheApiClient2, x time2) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient2, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(time2, "time");
        time = time2;
        itineraryCacheApiClient = itineraryCacheApiClient2;
    }
}
