package com.disney.wdpro.shdr_binding_lib.action;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.shdr_binding_lib.BindingEnvironment;
import com.disney.wdpro.shdr_binding_lib.BindingNavigationEntriesProvider;
import com.disney.wdpro.shdr_binding_lib.activities.ScanActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/action/BindingActionLauncher;", "", "bindingActionValue", "", "scanActivityReference", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity;", "navigationEntriesProvider", "Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "environment", "Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;", "entryPoint", "featureType", "<init>", "(Ljava/lang/String;Ljava/lang/ref/WeakReference;Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;Ljava/lang/String;Ljava/lang/String;)V", "getBindingActionValue", "()Ljava/lang/String;", "bindingAction", "Lcom/disney/wdpro/shdr_binding_lib/action/BindingAction;", "onResult", "", "result", "bindMethod", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingActionLauncher {
    private final BindingAction bindingAction;
    private final String bindingActionValue;

    public BindingActionLauncher(String bindingActionValue, WeakReference<ScanActivity> scanActivityReference, BindingNavigationEntriesProvider navigationEntriesProvider, Navigator navigator, BindingEnvironment environment, String entryPoint, String featureType) {
        Intrinsics.checkNotNullParameter(bindingActionValue, "bindingActionValue");
        Intrinsics.checkNotNullParameter(scanActivityReference, "scanActivityReference");
        Intrinsics.checkNotNullParameter(navigationEntriesProvider, "navigationEntriesProvider");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        this.bindingActionValue = bindingActionValue;
        this.bindingAction = Intrinsics.areEqual(bindingActionValue, BindingActionKt.SetResultBindingActionValue) ? new SetResultBindingAction(scanActivityReference) : Intrinsics.areEqual(bindingActionValue, BindingActionKt.ZootopiaBindingActionValue) ? new ZootopiaBindingAction(scanActivityReference, navigationEntriesProvider, navigator, environment, entryPoint, featureType) : new DefaultBindingAction(scanActivityReference, navigationEntriesProvider, navigator, environment, entryPoint, featureType);
    }

    public final String getBindingActionValue() {
        return this.bindingActionValue;
    }

    public final void onResult(String result, String bindMethod) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(bindMethod, "bindMethod");
        this.bindingAction.onResult(result, bindMethod);
    }
}
