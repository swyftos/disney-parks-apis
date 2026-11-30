package com.disney.wdpro.shdr_binding_lib.action;

import android.content.Intent;
import com.disney.wdpro.shdr_binding_lib.activities.ScanActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/action/SetResultBindingAction;", "Lcom/disney/wdpro/shdr_binding_lib/action/BindingAction;", "scanActivityReference", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "onResult", "", "result", "", "bindMethod", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SetResultBindingAction implements BindingAction {
    private final WeakReference<ScanActivity> scanActivityReference;

    public SetResultBindingAction(WeakReference<ScanActivity> scanActivityReference) {
        Intrinsics.checkNotNullParameter(scanActivityReference, "scanActivityReference");
        this.scanActivityReference = scanActivityReference;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.app.Activity, com.disney.wdpro.shdr_binding_lib.activities.ScanActivity] */
    @Override // com.disney.wdpro.shdr_binding_lib.action.BindingAction
    public void onResult(String result, String bindMethod) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(bindMethod, "bindMethod");
        ScanActivity scanActivity = this.scanActivityReference.get();
        if (scanActivity == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("ENTITLEMENT_ID", result);
        intent.putExtra("bind_method", bindMethod);
        scanActivity.setResult(-1, intent);
        scanActivity.finish();
    }
}
