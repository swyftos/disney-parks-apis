package com.go.disney.disneycruise.network;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b\t\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010!\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010\u001eJ\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010%\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\u001eJ\u0015\u0010'\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010\u001eJ\u0015\u0010+\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020)¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/network/NetworkPreferences;", "", "Landroid/content/SharedPreferences;", "prefs", "<init>", "(Landroid/content/SharedPreferences;)V", "Lcom/go/disney/disneycruise/network/ServiceResponseData;", "serviceResponseData", "", "serviceResponseDataToJson", "(Lcom/go/disney/disneycruise/network/ServiceResponseData;)Ljava/lang/String;", "", "serviceResponseDataList", "(Ljava/util/List;)Ljava/lang/String;", "preferenceName", "preferenceDefaultValue", "jsonToServiceResponseData", "(Ljava/lang/String;Ljava/lang/String;)Lcom/go/disney/disneycruise/network/ServiceResponseData;", "key", "value", "", "putServiceResponseDataPreference", "(Ljava/lang/String;Lcom/go/disney/disneycruise/network/ServiceResponseData;)V", "", "getHistoricalFailedCalls", "()Ljava/util/List;", "putHistoricalFailedCallItem", "(Lcom/go/disney/disneycruise/network/ServiceResponseData;)V", "putConfigFailedCall", "getConfigFailedCall", "()Lcom/go/disney/disneycruise/network/ServiceResponseData;", "putContentFailedCall", "getContentFailedCall", "putConfigSuccessCall", "getConfigSuccessCall", "putContentSuccessCall", "getContentSuccessCall", "putFutureCruiseContentFailedCall", "getFutureCruiseContentFailedCall", "putFutureCruiseContentSuccessCall", "getFutureCruiseContentSuccessCall", "", "isShipSpecificWiFiEnabled", "putIsShipSpecificWiFiEnabled", "(Z)V", "getIsShipSpecificWiFiEnabled", "()Z", "Landroid/content/SharedPreferences;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class NetworkPreferences {
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    @Inject
    public NetworkPreferences(@Named("networkPreferences") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "prefs");
        this.prefs = sharedPreferences;
    }

    public final List<ServiceResponseData> getHistoricalFailedCalls() {
        Type type = new TypeToken<ArrayList<ServiceResponseData>>() { // from class: com.go.disney.disneycruise.network.NetworkPreferences$getHistoricalFailedCalls$listType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String string = this.prefs.getString("historicalFailedCalls", "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), this.prefs.getString("historicalFailedCalls", ""), type);
    }

    public final void putHistoricalFailedCallItem(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        List<ServiceResponseData> historicalFailedCalls = getHistoricalFailedCalls();
        if (historicalFailedCalls != null) {
            if (historicalFailedCalls.size() == 3) {
                historicalFailedCalls.remove(0);
            }
        } else {
            historicalFailedCalls = new ArrayList<>();
        }
        historicalFailedCalls.add(serviceResponseData);
        editorEdit.putString("historicalFailedCalls", serviceResponseDataToJson(historicalFailedCalls));
        editorEdit.apply();
    }

    public final void putConfigFailedCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("configFailedCall", serviceResponseData);
    }

    public final ServiceResponseData getConfigFailedCall() {
        return jsonToServiceResponseData("configFailedCall", "");
    }

    public final void putContentFailedCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("contentFailedCall", serviceResponseData);
    }

    public final ServiceResponseData getContentFailedCall() {
        return jsonToServiceResponseData("contentFailedCall", "");
    }

    public final void putConfigSuccessCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("configSuccessCall", serviceResponseData);
    }

    public final ServiceResponseData getConfigSuccessCall() {
        return jsonToServiceResponseData("configSuccessCall", "");
    }

    public final void putContentSuccessCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("contentSuccessCall", serviceResponseData);
    }

    public final ServiceResponseData getContentSuccessCall() {
        return jsonToServiceResponseData("contentSuccessCall", "");
    }

    public final void putFutureCruiseContentFailedCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("futureCruiseContentFailedCall", serviceResponseData);
    }

    public final ServiceResponseData getFutureCruiseContentFailedCall() {
        return jsonToServiceResponseData("futureCruiseContentFailedCall", "");
    }

    public final void putFutureCruiseContentSuccessCall(ServiceResponseData serviceResponseData) {
        Intrinsics.checkNotNullParameter(serviceResponseData, "serviceResponseData");
        putServiceResponseDataPreference("futureCruiseContentSuccessCall", serviceResponseData);
    }

    public final ServiceResponseData getFutureCruiseContentSuccessCall() {
        return jsonToServiceResponseData("futureCruiseContentSuccessCall", "");
    }

    public final void putIsShipSpecificWiFiEnabled(boolean isShipSpecificWiFiEnabled) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("isShipSpecificWiFiEnabled", isShipSpecificWiFiEnabled);
        editorEdit.apply();
    }

    public final boolean getIsShipSpecificWiFiEnabled() {
        return this.prefs.getBoolean("isShipSpecificWiFiEnabled", false);
    }

    private final String serviceResponseDataToJson(ServiceResponseData serviceResponseData) {
        String json = GsonInstrumentation.toJson(new Gson(), serviceResponseData);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private final String serviceResponseDataToJson(List<ServiceResponseData> serviceResponseDataList) {
        String json = GsonInstrumentation.toJson(new Gson(), serviceResponseDataList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private final ServiceResponseData jsonToServiceResponseData(String preferenceName, String preferenceDefaultValue) {
        String string = this.prefs.getString(preferenceName, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return (ServiceResponseData) GsonInstrumentation.fromJson(new Gson(), this.prefs.getString(preferenceName, preferenceDefaultValue), ServiceResponseData.class);
    }

    private final void putServiceResponseDataPreference(String key, ServiceResponseData value) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(key, serviceResponseDataToJson(value));
        editorEdit.apply();
    }
}
