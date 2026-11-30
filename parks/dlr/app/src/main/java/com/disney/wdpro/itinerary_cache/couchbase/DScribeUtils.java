package com.disney.wdpro.itinerary_cache.couchbase;

import android.content.Context;
import android.content.res.AssetManager;
import com.disney.wdpro.commons.deeplink.i0;
import com.disney.wdpro.commons.deeplink.j0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\t0\u001fj\b\u0012\u0004\u0012\u00020\t`!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b$\u0010#J'\u0010&\u001a\u0012\u0012\u0004\u0012\u00020%0\u001fj\b\u0012\u0004\u0012\u00020%`!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b&\u0010#J\u0019\u0010'\u001a\u0004\u0018\u00010%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b'\u0010(J\u001b\u0010+\u001a\u00020\r*\u00020)2\u0006\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/DScribeUtils;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/service/model/resort_dlr/DlrAccommodation;", "accommodation", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;", "ctas", "getDashboardResortCTA", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/service/model/resort_dlr/DlrAccommodation;Ljava/util/List;)Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryCTAAction", "reservationNumber", "hotelCode", "getPrimaryCTADeepLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getReservationDetailsDeepLink", "(Ljava/lang/String;)Ljava/lang/String;", "dScribeTitleImage", "getTitleImageForResortCard", "getTitleImageAnalyticsValue", "Ljava/util/Date;", "startDate", "endDate", "getDescriptionForDashboardCard", "(Lcom/disney/wdpro/commons/x;Ljava/util/Date;Ljava/util/Date;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardCTA;", "Lkotlin/collections/ArrayList;", "getLocalDlrMyPlansResortCardCTAs", "(Landroid/content/Context;)Ljava/util/ArrayList;", "getLocalDlrDashboardResortCardCTAs", "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", "getLocalDlrDashboardCardsConfigs", "getLocalDlrDashboardResortCardConfig", "(Landroid/content/Context;)Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardConfig;", "Landroid/content/res/AssetManager;", "fileName", "readAssetsFile", "(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/lang/String;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDScribeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DScribeUtils.kt\ncom/disney/wdpro/itinerary_cache/couchbase/DScribeUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n669#2,11:121\n669#2,11:132\n669#2,11:143\n669#2,11:154\n669#2,11:165\n669#2,11:176\n669#2,11:187\n669#2,11:198\n1#3:209\n*S KotlinDebug\n*F\n+ 1 DScribeUtils.kt\ncom/disney/wdpro/itinerary_cache/couchbase/DScribeUtils\n*L\n26#1:121,11\n27#1:132,11\n28#1:143,11\n29#1:154,11\n33#1:165,11\n35#1:176,11\n36#1:187,11\n37#1:198,11\n*E\n"})
public final class DScribeUtils {

    @NotNull
    public static final DScribeUtils INSTANCE = new DScribeUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccommodationStatus.values().length];
            try {
                iArr[AccommodationStatus.OLCI_UNAVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccommodationStatus.OLCI_ELIGIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccommodationStatus.OLCI_COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccommodationStatus.ROOM_ASSIGNED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccommodationStatus.ROOM_READY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AccommodationStatus.OLCO_ELIGIBLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AccommodationStatus.CHECKED_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DScribeUtils() {
    }

    @JvmStatic
    @Nullable
    public static final DashboardCardCTA getDashboardResortCTA(@NotNull x time, @NotNull DlrAccommodation accommodation, @NotNull List<DashboardCardCTA> ctas) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(accommodation, "accommodation");
        Intrinsics.checkNotNullParameter(ctas, "ctas");
        AccommodationStatus status = accommodation.getStatus();
        boolean z = false;
        Object obj = null;
        switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
                Object obj2 = null;
                for (Object obj3 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj3).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_UNAVAILABLE)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj2 = obj3;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj2;
                }
                return (DashboardCardCTA) obj;
            case 2:
                Object obj4 = null;
                for (Object obj5 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj5).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_ELIGIBLE)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj4 = obj5;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj4;
                }
                return (DashboardCardCTA) obj;
            case 3:
                Object obj6 = null;
                for (Object obj7 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj7).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCI_COMPLETE)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj6 = obj7;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj6;
                }
                return (DashboardCardCTA) obj;
            case 4:
                Object obj8 = null;
                for (Object obj9 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj9).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_ASSIGNED)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj8 = obj9;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj8;
                }
                return (DashboardCardCTA) obj;
            case 5:
                String str = time.K(time.R(accommodation.getArrivalDateTime()), time.w()) ? MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_READY_DAY_OF_ARRIVAL : MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_ROOM_READY;
                Object obj10 = null;
                for (Object obj11 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj11).getValue(), str)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj10 = obj11;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj10;
                }
                return (DashboardCardCTA) obj;
            case 6:
                Object obj12 = null;
                for (Object obj13 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj13).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_OLCO_ELIGIBLE)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj12 = obj13;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj12;
                }
                return (DashboardCardCTA) obj;
            case 7:
                Object obj14 = null;
                for (Object obj15 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj15).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_CHECKED_OUT)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj14 = obj15;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj14;
                }
                return (DashboardCardCTA) obj;
            default:
                Object obj16 = null;
                for (Object obj17 : ctas) {
                    if (Intrinsics.areEqual(((DashboardCardCTA) obj17).getValue(), MyPlansDScribeConstants.DashboardCardCTAValues.Value.DASHBOARD_RESORT_UNKNOWN)) {
                        if (z) {
                            return (DashboardCardCTA) obj;
                        }
                        obj16 = obj17;
                        z = true;
                    }
                }
                if (z) {
                    obj = obj16;
                }
                return (DashboardCardCTA) obj;
        }
    }

    @JvmStatic
    @NotNull
    public static final String getDescriptionForDashboardCard(@NotNull x time, @NotNull Date startDate, @Nullable Date endDate) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        if (endDate == null || time.K(startDate, endDate)) {
            String strA = time.A(startDate);
            Intrinsics.checkNotNull(strA);
            return strA;
        }
        return time.A(startDate) + " - " + time.A(endDate);
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<DashboardCardConfig> getLocalDlrDashboardCardsConfigs(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = new Gson();
        DScribeUtils dScribeUtils = INSTANCE;
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Object objFromJson = GsonInstrumentation.fromJson(gson, dScribeUtils.readAssetsFile(assets, "itinerary_dlr_dashboard_cards_configs.json"), DashboardCardConfig[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = ArraysKt.toList((Object[]) objFromJson);
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.itinerary_cache.couchbase.DashboardCardConfig>");
        return (ArrayList) list;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<DashboardCardCTA> getLocalDlrDashboardResortCardCTAs(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = new Gson();
        DScribeUtils dScribeUtils = INSTANCE;
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Object objFromJson = GsonInstrumentation.fromJson(gson, dScribeUtils.readAssetsFile(assets, "itinerary_dlr_dashboard_resort_card_ctas.json"), DashboardCardCTA[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = ArraysKt.toList((Object[]) objFromJson);
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.itinerary_cache.couchbase.DashboardCardCTA>");
        return (ArrayList) list;
    }

    @JvmStatic
    @Nullable
    public static final DashboardCardConfig getLocalDlrDashboardResortCardConfig(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<T> it = getLocalDlrDashboardCardsConfigs(context).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((DashboardCardConfig) next).getType(), "RESORT")) {
                return (DashboardCardConfig) next;
            }
        }
        next = null;
        return (DashboardCardConfig) next;
    }

    @JvmStatic
    @NotNull
    public static final ArrayList<CardCTA> getLocalDlrMyPlansResortCardCTAs(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = new Gson();
        DScribeUtils dScribeUtils = INSTANCE;
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Object objFromJson = GsonInstrumentation.fromJson(gson, dScribeUtils.readAssetsFile(assets, "itinerary_dlr_myplans_resort_card_ctas.json"), CardCTA[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = ArraysKt.toList((Object[]) objFromJson);
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.itinerary_cache.couchbase.CardCTA>");
        return (ArrayList) list;
    }

    @JvmStatic
    @Nullable
    public static final String getPrimaryCTADeepLink(@Nullable String primaryCTAAction, @Nullable String reservationNumber, @Nullable String hotelCode) {
        if (Intrinsics.areEqual(primaryCTAAction, "OLCI")) {
            return j0.OLCI.getLink() + "?reservationNumber=" + reservationNumber + "/&hotelCode=" + hotelCode;
        }
        if (!Intrinsics.areEqual(primaryCTAAction, "UNLOCK_DOOR")) {
            return null;
        }
        return i0.DIGITAL_KEY.getLink() + "?TravelPlanSegmentId=" + reservationNumber;
    }

    @JvmStatic
    @NotNull
    public static final String getReservationDetailsDeepLink(@NotNull String reservationNumber) {
        Intrinsics.checkNotNullParameter(reservationNumber, "reservationNumber");
        return j0.RESERVATION_DETAILS.getLink() + "?reservationNumber=" + reservationNumber;
    }

    @JvmStatic
    @NotNull
    public static final String getTitleImageAnalyticsValue(@Nullable String dScribeTitleImage) {
        if (dScribeTitleImage == null || StringsKt.isBlank(dScribeTitleImage)) {
            return "resortReservation.json";
        }
        return dScribeTitleImage + ".json";
    }

    @JvmStatic
    @NotNull
    public static final String getTitleImageForResortCard(@Nullable String dScribeTitleImage) {
        if (dScribeTitleImage == null || StringsKt.isBlank(dScribeTitleImage)) {
            return "dashboard/resortReservation.json";
        }
        return "dashboard/" + dScribeTitleImage + ".json";
    }

    private final String readAssetsFile(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }
}
