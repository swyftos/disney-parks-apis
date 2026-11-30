package com.disney.wdpro.hybrid_framework.hybridactions.zootopia;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.model.zootopia.NavigationZootopiaARModel;
import com.disney.wdpro.hybrid_framework.model.zootopia.NavigationZootopiaData;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/zootopia/NavigationZootopiaARAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationZootopiaARAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        NavigationZootopiaData data2;
        try {
            NavigationZootopiaARModel navigationZootopiaARModel = (NavigationZootopiaARModel) new Gson().fromJson(data, NavigationZootopiaARModel.class);
            if (Intrinsics.areEqual((navigationZootopiaARModel == null || (data2 = navigationZootopiaARModel.getData()) == null) ? null : data2.getType(), "ARGame")) {
                if (listener != null) {
                    listener.navigationZootopiaARGame(data);
                }
            } else if (listener != null) {
                listener.navigationZootopiaARCamera(data);
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            if (listener != null) {
                listener.navigationZootopiaARCamera(data);
            }
        }
        if (function != null) {
            function.onCallBack(new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
        }
    }
}
