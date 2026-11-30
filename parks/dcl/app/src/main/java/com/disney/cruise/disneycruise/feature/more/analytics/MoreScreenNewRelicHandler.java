package com.disney.cruise.disneycruise.feature.more.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.util.StringUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MoreScreenNewRelicHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J'\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/analytics/MoreScreenNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/cache/GuestData;)V", "", "timeInMillis", "", "trackLoadingTime", "(J)V", "", OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, "Lcom/google/gson/JsonObject;", "jsonObject", "trackMissingDeepLinkError", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "fieldName", "", "isArrayEmpty", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Z", "isStringFieldMissing", "isObjectFieldMissing", "moreScreenJsonObject", "trackMoreScreenContents", "(Lcom/google/gson/JsonObject;Ljava/lang/String;J)V", "", "missedFields", "eventName", "trackMissedFields$disney_dcl_release", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "trackMissedFields", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/cache/GuestData;", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreScreenNewRelicHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreScreenNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/more/analytics/MoreScreenNewRelicHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1863#2:138\n1863#2,2:139\n1864#2:141\n*S KotlinDebug\n*F\n+ 1 MoreScreenNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/more/analytics/MoreScreenNewRelicHandler\n*L\n60#1:138\n61#1:139,2\n60#1:141\n*E\n"})
public final class MoreScreenNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;
    private final GuestData guestData;

    @Inject
    public MoreScreenNewRelicHandler(AppMetricsHelper appMetricsHelper, GuestData guestData) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.appMetricsHelper = appMetricsHelper;
        this.guestData = guestData;
    }

    private final void trackLoadingTime(long timeInMillis) {
        HashMap map = new HashMap();
        map.put("stateroom", String.valueOf(this.guestData.getStateroom()));
        map.put("typeValue", String.valueOf(timeInMillis));
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.RETRIEVE_MORE_SCREEN_TIME, map);
    }

    private final void trackMissingDeepLinkError(String affectedView, JsonObject jsonObject) {
        JsonArray asJsonArray;
        JsonObject asJsonObject;
        JsonArray asJsonArray2 = jsonObject.get(OnBoardMetricsAnalyticsConstants.SECTIONS).getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
        Iterator<JsonElement> it = asJsonArray2.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement = it.next().getAsJsonObject().get(OnBoardMetricsAnalyticsConstants.ITEMS);
            if (jsonElement != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                Iterator<JsonElement> it2 = asJsonArray.iterator();
                while (it2.hasNext()) {
                    JsonElement jsonElement2 = it2.next().getAsJsonObject().get("action");
                    if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && isStringFieldMissing(asJsonObject, "value")) {
                        trackMissedFields$disney_dcl_release(affectedView, CollectionsKt.listOf(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_SECTIONS_ITEM_ACTION_VALUE), OnBoardMetricsAnalyticsConstants.ENTRY_POINT_ERROR_EVENT_NAME);
                        return;
                    }
                }
            }
        }
    }

    public final void trackMoreScreenContents(JsonObject moreScreenJsonObject, String affectedView, long timeInMillis) {
        Intrinsics.checkNotNullParameter(affectedView, "affectedView");
        trackLoadingTime(timeInMillis);
        ArrayList arrayList = new ArrayList();
        if (moreScreenJsonObject != null) {
            if (isStringFieldMissing(moreScreenJsonObject, "code")) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_CODE);
            }
            JsonObject asJsonObject = moreScreenJsonObject.get("header").getAsJsonObject().get("media").getAsJsonObject();
            Intrinsics.checkNotNull(asJsonObject);
            if (isStringFieldMissing(asJsonObject, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE)) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_HEADER_IMAGE_MEDIA_TYPE);
            }
            if (isStringFieldMissing(asJsonObject, OnBoardMetricsAnalyticsConstants.MEDIA_PATH)) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_HEADER_IMAGE_MEDIA_PATH);
            }
            if (isObjectFieldMissing(moreScreenJsonObject, OnBoardMetricsAnalyticsConstants.SECTIONS) || isArrayEmpty(moreScreenJsonObject, OnBoardMetricsAnalyticsConstants.SECTIONS)) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_SECTIONS);
            } else {
                trackMissingDeepLinkError(affectedView, moreScreenJsonObject);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        trackMissedFields$disney_dcl_release(affectedView, arrayList, "FlowError");
    }

    private final boolean isArrayEmpty(JsonObject jsonObject, String fieldName) {
        return jsonObject.get(fieldName).getAsJsonArray().size() == 0;
    }

    private final boolean isStringFieldMissing(JsonObject jsonObject, String fieldName) {
        JsonElement jsonElement = jsonObject.get(fieldName);
        if (isObjectFieldMissing(jsonObject, fieldName)) {
            return true;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        return asString.length() == 0;
    }

    private final boolean isObjectFieldMissing(JsonObject jsonObject, String fieldName) {
        JsonElement jsonElement = jsonObject.get(fieldName);
        return jsonElement == null || jsonElement.isJsonNull();
    }

    public final void trackMissedFields$disney_dcl_release(String affectedView, List<String> missedFields, String eventName) {
        Intrinsics.checkNotNullParameter(affectedView, "affectedView");
        Intrinsics.checkNotNullParameter(missedFields, "missedFields");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("stateroom", String.valueOf(this.guestData.getStateroom()));
        map.put("errorDescription", "missing.required.parameters");
        map.put("typeValue", StringUtils.join(missedFields, ", "));
        map.put(OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, affectedView);
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MORE_SCREEN_EVENT_TYPE, eventName, map);
    }
}
