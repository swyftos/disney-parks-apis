package com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/shoppingcart/NavigationToMyPlanAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "NavigationToMyPlanModel", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationToMyPlanAction implements HybridAction {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/shoppingcart/NavigationToMyPlanAction$NavigationToMyPlanModel;", "", "type", "", "isForceUpgrade", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getType", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NavigationToMyPlanModel {
        private final Boolean isForceUpgrade;
        private final String type;

        /* JADX WARN: Multi-variable type inference failed */
        public NavigationToMyPlanModel() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public NavigationToMyPlanModel(String str, Boolean bool) {
            this.type = str;
            this.isForceUpgrade = bool;
        }

        public /* synthetic */ NavigationToMyPlanModel(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? HybridActionConstants.INTENT_TYPE_MY_PLAN : str, (i & 2) != 0 ? Boolean.TRUE : bool);
        }

        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: isForceUpgrade, reason: from getter */
        public final Boolean getIsForceUpgrade() {
            return this.isForceUpgrade;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        NavigationToMyPlanModel navigationToMyPlanModel;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(function, "function");
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (data != null) {
            try {
                navigationToMyPlanModel = (NavigationToMyPlanModel) new Gson().fromJson(data, NavigationToMyPlanModel.class);
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                return;
            }
        } else {
            navigationToMyPlanModel = null;
        }
        if (navigationToMyPlanModel == null) {
            navigationToMyPlanModel = new NavigationToMyPlanModel(str, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        if (listener.getHybridActivity() instanceof HybridWebViewActivity) {
            listener.setMyPlanModel(navigationToMyPlanModel);
            listener.addToFunctions(HybridActionConstants.ACTION_NAVIGATION_TO_MY_PLAN, function);
        }
    }
}
