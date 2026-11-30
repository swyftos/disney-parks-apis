package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.GetDataFromNativeStorageModel;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/GetDataFromNativeStorageAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetDataFromNativeStorageAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        if (data != null && data.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                String strOptString = jSONObject.has(ConfigurationName.KEY) ? jSONObject.optString(ConfigurationName.KEY) : "";
                if (strOptString != null && strOptString.length() != 0) {
                    String dataFromNativeStorageAction = listener != null ? listener.getDataFromNativeStorageAction(strOptString) : null;
                    GetDataFromNativeStorageModel getDataFromNativeStorageModel = new GetDataFromNativeStorageModel();
                    getDataFromNativeStorageModel.setResultCode(0);
                    if (dataFromNativeStorageAction != null && dataFromNativeStorageAction.length() != 0) {
                        getDataFromNativeStorageModel.setData((Map) new Gson().fromJson(dataFromNativeStorageAction, new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.utils.GetDataFromNativeStorageAction.onAction.1
                        }.getType()));
                    }
                    if (function != null) {
                        function.onCallBack(new Gson().toJson(getDataFromNativeStorageModel));
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
        }
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(1002);
        hybridResponse.setMessage("miss param");
        if (function != null) {
            function.onCallBack(new Gson().toJson(hybridResponse));
        }
    }
}
