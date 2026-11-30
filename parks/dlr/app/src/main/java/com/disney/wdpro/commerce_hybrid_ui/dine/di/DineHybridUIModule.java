package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.ForbiddenCountriesHelper;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/di/DineHybridUIModule;", "", "<init>", "()V", "provideForbiddenCountriesHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/ForbiddenCountriesHelper;", "context", "Landroid/content/Context;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridUIModule {
    @Singleton
    @NotNull
    public final ForbiddenCountriesHelper provideForbiddenCountriesHelper(@NotNull Context context, @NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "commerceHybridConfiguration");
        return new ForbiddenCountriesHelper(context, commerceHybridConfiguration.getOriginalDeviceLocale());
    }
}
