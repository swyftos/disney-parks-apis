package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.di;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.ChaseActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/di/UniversalCheckoutComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity;", "dvicActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity;", "chaseActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/ChaseActivity;", "universalCheckoutFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment;", "universalCheckoutDownScreenFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UniversalCheckoutComponent {
    void inject(@Nullable ChaseActivity chaseActivity);

    void inject(@Nullable DVICActivity dvicActivity);

    void inject(@Nullable UniversalCheckoutActivity activity);

    void inject(@Nullable UniversalCheckoutDownScreenFragment universalCheckoutDownScreenFragment);

    void inject(@Nullable UniversalCheckoutFragment universalCheckoutFragment);
}
