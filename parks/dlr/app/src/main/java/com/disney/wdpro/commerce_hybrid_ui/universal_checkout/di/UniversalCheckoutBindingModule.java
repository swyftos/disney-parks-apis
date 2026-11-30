package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\n\u0010\b\u001a\u0004\u0018\u00010\tH'J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH'J\n\u0010\f\u001a\u0004\u0018\u00010\rH'¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/di/UniversalCheckoutBindingModule;", "", "<init>", "()V", "contributeChaseActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity;", "contributeDVICActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity;", "contributeUniversalCheckoutActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity;", "contributeDownScreenFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutDownScreenFragment;", "contributeUniversalCheckoutFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class UniversalCheckoutBindingModule {
    @Nullable
    public abstract ChaseActivity contributeChaseActivity();

    @Nullable
    public abstract DVICActivity contributeDVICActivity();

    @Nullable
    public abstract UniversalCheckoutDownScreenFragment contributeDownScreenFragment();

    @Nullable
    public abstract UniversalCheckoutActivity contributeUniversalCheckoutActivity();

    @Nullable
    public abstract UniversalCheckoutFragment contributeUniversalCheckoutFragment();
}
