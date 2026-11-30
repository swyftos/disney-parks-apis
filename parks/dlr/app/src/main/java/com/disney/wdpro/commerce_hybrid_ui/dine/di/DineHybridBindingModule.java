package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\n\u0010\b\u001a\u0004\u0018\u00010\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/di/DineHybridBindingModule;", "", "<init>", "()V", "contributeDineHybridActivity", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/activities/DineHybridActivity;", "contributeDineHybridFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment;", "contributeDineHybridDownScreenFragment", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DineHybridBindingModule {
    @Nullable
    public abstract DineHybridActivity contributeDineHybridActivity();

    @Nullable
    public abstract DineHybridDownScreenFragment contributeDineHybridDownScreenFragment();

    @Nullable
    public abstract DineHybridFragment contributeDineHybridFragment();
}
