package com.disney.wdpro.hybrid_framework.hybridactions.unifiedparty;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/unifiedparty/PartyToDSPHybridAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PartyToDSPHybridAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(function, "function");
        if (data.length() > 0) {
            listener.addToFunctions(HybridActionConstants.ACTION_NAVIGATION_PARTY_TO_DSP, function);
            try {
                JSONObject jSONObject = new JSONObject(data);
                String strOptString = jSONObject.optString(HybridConstant.SBP_CATEGORY_CODE);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("member");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(HybridConstant.SBP_FACILITY_SEQUENCE);
                if (strOptString != null && strOptString.length() != 0 && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    listener.navigatePartyToDSP(data);
                }
            } catch (JSONException e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
    }
}
