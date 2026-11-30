package com.disney.wdpro.shdr_binding_lib.action;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.shdr_binding_lib.BindingEnvironment;
import com.disney.wdpro.shdr_binding_lib.BindingNavigationEntriesProvider;
import com.disney.wdpro.shdr_binding_lib.activities.ScanActivity;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/action/DefaultBindingAction;", "Lcom/disney/wdpro/shdr_binding_lib/action/BindingAction;", "scanActivityReference", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity;", "navigationEntriesProvider", "Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;", "navigator", "Lcom/disney/wdpro/aligator/Navigator;", "environment", "Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;", "entryPoint", "", "featureType", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/disney/wdpro/shdr_binding_lib/BindingNavigationEntriesProvider;Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/shdr_binding_lib/BindingEnvironment;Ljava/lang/String;Ljava/lang/String;)V", "onResult", "", "result", "bindMethod", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultBindingAction implements BindingAction {
    private final String entryPoint;
    private final BindingEnvironment environment;
    private final String featureType;
    private final BindingNavigationEntriesProvider navigationEntriesProvider;
    private final Navigator navigator;
    private final WeakReference<ScanActivity> scanActivityReference;

    public DefaultBindingAction(WeakReference<ScanActivity> scanActivityReference, BindingNavigationEntriesProvider navigationEntriesProvider, Navigator navigator, BindingEnvironment environment, String entryPoint, String featureType) {
        Intrinsics.checkNotNullParameter(scanActivityReference, "scanActivityReference");
        Intrinsics.checkNotNullParameter(navigationEntriesProvider, "navigationEntriesProvider");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        this.scanActivityReference = scanActivityReference;
        this.navigationEntriesProvider = navigationEntriesProvider;
        this.navigator = navigator;
        this.environment = environment;
        this.entryPoint = entryPoint;
        this.featureType = featureType;
    }

    @Override // com.disney.wdpro.shdr_binding_lib.action.BindingAction
    public void onResult(String result, String bindMethod) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(bindMethod, "bindMethod");
        ScanActivity scanActivity = this.scanActivityReference.get();
        if (scanActivity == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.environment.getScanBindingServiceUrl(), Arrays.copyOf(new Object[]{ScanFragment.SERVICE_URL_ACTION_PARAM, result, "UTF-8"}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.navigator.navigateTo((NavigationEntry) BindingNavigationEntriesProvider.bindingNavigationEntry$default(this.navigationEntriesProvider, str + "&bind_method=" + bindMethod + "&callback=closeHybridView&entryPoint=" + this.entryPoint + "&feature=" + this.featureType + "&isGoCallback=false", false, 2, null));
        scanActivity.finish();
    }
}
