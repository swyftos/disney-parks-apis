package com.disney.wdpro.hybrid_framework.hybridactions.zootopia;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.zootopia.IsFirstEnterZootopiaData;
import com.disney.wdpro.hybrid_framework.model.zootopia.IsFirstEnterZootopiaModel;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/zootopia/IsFirstEnterZootopiaAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IsFirstEnterZootopiaAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        Boolean boolIsFirstEnterZootopia;
        try {
            IsFirstEnterZootopiaData data2 = ((IsFirstEnterZootopiaModel) new Gson().fromJson(data, IsFirstEnterZootopiaModel.class)).getData();
            boolean zBooleanValue = (data2 == null || (boolIsFirstEnterZootopia = data2.isFirstEnterZootopia()) == null) ? false : boolIsFirstEnterZootopia.booleanValue();
            if (listener != null) {
                listener.saveIsFirstEnterZootopia(Boolean.valueOf(zBooleanValue));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
