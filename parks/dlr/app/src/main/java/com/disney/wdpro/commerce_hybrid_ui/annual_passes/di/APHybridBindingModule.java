package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/di/APHybridBindingModule;", "", "<init>", "()V", "contributeAPHybridActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity;", "contributeAPHybridDownFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class APHybridBindingModule {
    @Nullable
    public abstract APHybridActivity contributeAPHybridActivity();

    @Nullable
    public abstract APHybridDownFragment contributeAPHybridDownFragment();
}
