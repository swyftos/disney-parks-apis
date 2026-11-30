package com.disney.wdpro.magicble.utils.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesConsts;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2&\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\f2&\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\"\u0010\u001a\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010#\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010&\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR\"\u0010)\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u0016\u0010-\u001a\u0004\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u0004\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/magicble/utils/analytics/MbleEventHelper;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "<init>", "(Lcom/disney/wdpro/analytics/o;Landroid/content/Context;Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/httpclient/l;)V", "", "eventType", "eventName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "attributes", "", "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "recordMbleEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Lcom/disney/wdpro/httpclient/l;", "swid", "Ljava/lang/String;", "getSwid$magic_ble_lib_release", "()Ljava/lang/String;", "setSwid$magic_ble_lib_release", "(Ljava/lang/String;)V", "tokenNumber", "getTokenNumber$magic_ble_lib_release", "setTokenNumber$magic_ble_lib_release", "token", "getToken$magic_ble_lib_release", "setToken$magic_ble_lib_release", "expirationTTL", "getExpirationTTL$magic_ble_lib_release", "setExpirationTTL$magic_ble_lib_release", "dropTTL", "getDropTTL$magic_ble_lib_release", "setDropTTL$magic_ble_lib_release", "Landroid/content/SharedPreferences;", "agentPrefs", "Landroid/content/SharedPreferences;", "attributeStorePrefs", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class MbleEventHelper {

    @Nullable
    private final SharedPreferences agentPrefs;

    @Nullable
    private final SharedPreferences attributeStorePrefs;

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final o crashHelper;

    @NotNull
    private String dropTTL;

    @NotNull
    private String expirationTTL;

    @NotNull
    private final l httpApiClient;

    @NotNull
    private String swid;

    @NotNull
    private String token;

    @NotNull
    private String tokenNumber;

    @Inject
    public MbleEventHelper(@NotNull o oVar, @NotNull Context context, @NotNull MbleConfigProvider mbleConfigProvider, @NotNull l lVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        this.crashHelper = oVar;
        this.configProvider = mbleConfigProvider;
        this.httpApiClient = lVar;
        this.swid = new String();
        this.tokenNumber = new String();
        this.token = new String();
        this.expirationTTL = new String();
        this.dropTTL = new String();
        this.agentPrefs = context.getSharedPreferences("com.newrelic.android.agent.v1_" + context.getPackageName(), 0);
        this.attributeStorePrefs = context.getSharedPreferences("NRAnalyticsAttributeStore", 0);
    }

    private final void recordCustomEvent(String eventType, String eventName, HashMap<String, Object> attributes) {
        l.d dVarT;
        l.d dVarT2;
        l.d dVarT3;
        l.d dVarP;
        if (this.configProvider.isReportingEnabled() && !this.crashHelper.recordCustomEvent(eventType, eventName, attributes)) {
            attributes.put("name", eventName);
            attributes.put("eventType", eventType);
            SharedPreferences sharedPreferences = this.attributeStorePrefs;
            attributes.put("swid", sharedPreferences != null ? sharedPreferences.getString("swid", this.swid) : null);
            SharedPreferences sharedPreferences2 = this.agentPrefs;
            attributes.put("appVersion", sharedPreferences2 != null ? sharedPreferences2.getString("appVersion", "") : null);
            SharedPreferences sharedPreferences3 = this.agentPrefs;
            attributes.put("deviceUuid", sharedPreferences3 != null ? sharedPreferences3.getString("deviceId", "") : null);
            SharedPreferences sharedPreferences4 = this.agentPrefs;
            attributes.put("osVersion", sharedPreferences4 != null ? sharedPreferences4.getString("osVersion", "") : null);
            SharedPreferences sharedPreferences5 = this.agentPrefs;
            attributes.put("osName", sharedPreferences5 != null ? sharedPreferences5.getString("osName", "") : null);
            SharedPreferences sharedPreferences6 = this.agentPrefs;
            attributes.put("appName", sharedPreferences6 != null ? sharedPreferences6.getString("appName", "") : null);
            SharedPreferences sharedPreferences7 = this.agentPrefs;
            attributes.put("deviceModel", sharedPreferences7 != null ? sharedPreferences7.getString("deviceModel", "") : null);
            String string = JSONObjectInstrumentation.toString(new JSONObject(attributes));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            l.d dVarI = this.httpApiClient.i(EventsConstantsKt.NEWRELIC_EVENT_URL, String.class);
            if (dVarI == null || (dVarT = dVarI.t("Content-Type", TicketSalesConsts.APPLICATION_JSON)) == null || (dVarT2 = dVarT.t("Accept-Encoding", "gzip, deflate, br")) == null || (dVarT3 = dVarT2.t("Api-Key", EventsConstantsKt.NEWRELIC_API_KEY)) == null || (dVarP = dVarT3.p(string)) == null) {
                return;
            }
            dVarP.j();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getDropTTL$magic_ble_lib_release, reason: from getter */
    public final String getDropTTL() {
        return this.dropTTL;
    }

    @NotNull
    /* JADX INFO: renamed from: getExpirationTTL$magic_ble_lib_release, reason: from getter */
    public final String getExpirationTTL() {
        return this.expirationTTL;
    }

    @NotNull
    /* JADX INFO: renamed from: getSwid$magic_ble_lib_release, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: getToken$magic_ble_lib_release, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* JADX INFO: renamed from: getTokenNumber$magic_ble_lib_release, reason: from getter */
    public final String getTokenNumber() {
        return this.tokenNumber;
    }

    public final void recordMbleEvent(@NotNull String eventName, @NotNull HashMap<String, Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        recordCustomEvent(EventsConstantsKt.EVENT_TYPE_EVENTS, eventName, attributes);
    }

    public final void setDropTTL$magic_ble_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dropTTL = str;
    }

    public final void setExpirationTTL$magic_ble_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expirationTTL = str;
    }

    public final void setSwid$magic_ble_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    public final void setToken$magic_ble_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final void setTokenNumber$magic_ble_lib_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tokenNumber = str;
    }
}
