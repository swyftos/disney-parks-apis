package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.os.Build;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.CodeVerifyUtil;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.SystemInfoResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.gson.Gson;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J8\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/GetSystemInfoAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "getMarketName", "getProp", ConfigurationName.KEY, "getSignature", "deviceId", "deviceModel", "deviceBrand", "deviceSystemVersion", "timestamp", "nonce", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetSystemInfoAction implements HybridAction {
    private ACPUtils acpUtils;

    public GetSystemInfoAction(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
    }

    private final String getMarketName() {
        String prop = getProp("ro.product.marketname");
        if (prop != null || (prop = getProp("ro.product.market.name")) != null || (prop = getProp("ro.huawei.marketname")) != null || (prop = getProp("ro.config.marketing_name")) != null || (prop = getProp("ro.oppo.marketname")) != null || (prop = getProp("ro.product.model.market")) != null || (prop = getProp("ro.vivo.marketname")) != null) {
            return prop;
        }
        String prop2 = getProp("ro.vivo.product.model");
        if (prop2 != null) {
            return prop2;
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    private final String getProp(String key) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, key);
            if (objInvoke == null || !(objInvoke instanceof String) || StringsKt.isBlank((CharSequence) objInvoke)) {
                objInvoke = null;
            }
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final String getSignature(String deviceId, String deviceModel, String deviceBrand, String deviceSystemVersion, String timestamp, String nonce) {
        SortedMap sortedMap = MapsKt.toSortedMap(MapsKt.mapOf(TuplesKt.to("deviceId", deviceId), TuplesKt.to("deviceModel", deviceModel), TuplesKt.to("deviceBrand", deviceBrand), TuplesKt.to("deviceSystemVersion", deviceSystemVersion), TuplesKt.to("timestamp", timestamp), TuplesKt.to("nonce", nonce)));
        ArrayList arrayList = new ArrayList(sortedMap.size());
        for (Map.Entry entry : sortedMap.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        String hashVerifierString = CodeVerifyUtil.getHashVerifierString(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList, (Object) this.acpUtils.getClientIdConfig().getProfile()), "&", null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullExpressionValue(hashVerifierString, "let(...)");
        return hashVerifierString;
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(function, "function");
        String string = SharedPreferenceUtility.getString(listener.getHybridActivity(), JPushConstant.DEVICE_ID, "");
        String marketName = getMarketName();
        String str = Build.VERSION.RELEASE;
        String str2 = Build.BRAND;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String randomString = CodeVerifyUtil.getRandomString(43, 128);
        Intrinsics.checkNotNull(string);
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(randomString);
        function.onCallBack(new Gson().toJson(new SystemInfoResponse(marketName, string, str, str2, strValueOf, randomString, getSignature(string, marketName, str2, str, strValueOf, randomString))));
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }
}
