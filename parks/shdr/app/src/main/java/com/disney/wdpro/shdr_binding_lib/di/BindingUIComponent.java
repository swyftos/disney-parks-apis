package com.disney.wdpro.shdr_binding_lib.di;

import com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity;
import com.disney.wdpro.shdr_binding_lib.activities.ScanActivity;
import com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.shdr_binding_lib.views.AutoScanView;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/di/BindingUIComponent;", "", "inject", "", "scanActivity", "Lcom/disney/wdpro/shdr_binding_lib/activities/ScanActivity;", "scanFragment", "Lcom/disney/wdpro/shdr_binding_lib/fragments/ScanFragment;", "inputNumberActivity", "Lcom/disney/wdpro/shdr_binding_lib/activities/InputNumberActivity;", "inputNumberFragment", "Lcom/disney/wdpro/shdr_binding_lib/fragments/InputNumberFragment;", "autoScanView", "Lcom/disney/wdpro/shdr_binding_lib/views/AutoScanView;", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BindingUIComponent {
    void inject(InputNumberActivity inputNumberActivity);

    void inject(ScanActivity scanActivity);

    void inject(InputNumberFragment inputNumberFragment);

    void inject(ScanFragment scanFragment);

    void inject(AutoScanView autoScanView);
}
