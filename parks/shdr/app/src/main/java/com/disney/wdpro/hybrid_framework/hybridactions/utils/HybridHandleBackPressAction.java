package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/HybridHandleBackPressAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "HybridHandleBackPressModel", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridHandleBackPressAction implements HybridAction {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/utils/HybridHandleBackPressAction$HybridHandleBackPressModel;", "", "needed", "", "<init>", "(Ljava/lang/Boolean;)V", "getNeeded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HybridHandleBackPressModel {
        private final Boolean needed;

        /* JADX WARN: Multi-variable type inference failed */
        public HybridHandleBackPressModel() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public HybridHandleBackPressModel(Boolean bool) {
            this.needed = bool;
        }

        public /* synthetic */ HybridHandleBackPressModel(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Boolean.FALSE : bool);
        }

        public final Boolean getNeeded() {
            return this.needed;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        try {
            HybridHandleBackPressModel hybridHandleBackPressModel = (HybridHandleBackPressModel) new Gson().fromJson(data, HybridHandleBackPressModel.class);
            Boolean needed = hybridHandleBackPressModel != null ? hybridHandleBackPressModel.getNeeded() : null;
            Intrinsics.checkNotNull(needed);
            if (needed.booleanValue()) {
                if (listener != null) {
                    listener.addToFunctions(HybridActionConstants.ACTION_HYBRID_HANDLE_BACK_PRESS, function);
                }
            } else if (listener != null) {
                listener.removeToFunctions(HybridActionConstants.ACTION_HYBRID_HANDLE_BACK_PRESS);
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }
}
