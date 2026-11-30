package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003\u001a\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\f\u001a\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0002\u001a\u0014\u0010\u000e\u001a\u00020\u00032\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"gson", "Lcom/google/gson/Gson;", "SALES_CHAT_PERMISSIONS_EXTENSION_KEY", "", "SALES_CHAT_JSON_INFORMATION_KEY", "SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY", "SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY", "SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY", "getPageIdInfo", "page", "error", "Ljava/lang/Error;", "Lkotlin/Error;", "getInternalPageIdInfo", "getErrorInformationSharedInfo", "commerce-hybrid-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@JvmName(name = "SalesChatSharedInformationUtil")
public final class SalesChatSharedInformationUtil {

    @NotNull
    public static final String SALES_CHAT_JSON_INFORMATION_KEY = "SDE";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY = "campaignId";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY = "engagementId";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY = "LiveChatTileExtension";

    @NotNull
    public static final String SALES_CHAT_PERMISSIONS_EXTENSION_KEY = "permissionsExtension";

    @NotNull
    private static final Gson gson = new Gson();

    private static final String getErrorInformationSharedInfo(Error error) {
        Gson gson2 = gson;
        ErrorInformation errorInformation = new ErrorInformation(error, null, 2, null);
        String json = gson2 == null ? gson2.toJson(errorInformation) : GsonInstrumentation.toJson(gson2, errorInformation);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private static final String getInternalPageIdInfo(String str) {
        Gson gson2 = gson;
        PageId pageId = new PageId(new Lead(str, null, 2, null), null, 2, null);
        String json = gson2 == null ? gson2.toJson(pageId) : GsonInstrumentation.toJson(gson2, pageId);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public static final String getPageIdInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "page");
        return CollectionsKt.listOf(getInternalPageIdInfo(str)).toString();
    }

    @NotNull
    public static final String getPageIdInfo(@NotNull String str, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(error, "error");
        return CollectionsKt.listOf(new String[]{getInternalPageIdInfo(str), getErrorInformationSharedInfo(error)}).toString();
    }
}
