package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/HeaderWithDescriptionModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HeaderWithDescriptionAccessibilityDA implements com.disney.wdpro.commons.adapter.a<HeaderWithDescriptionDA.ViewHolder, HeaderWithDescriptionModel> {
    @Inject
    public HeaderWithDescriptionAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull HeaderWithDescriptionDA.ViewHolder holder, @NotNull HeaderWithDescriptionModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String accessibilityTitle = item.getAccessibilityTitle();
        if (accessibilityTitle != null) {
            holder.getBinding().tvTitle.setContentDescription(new d(holder.getBinding().tvTitle.getContext()).f(accessibilityTitle).k(R.string.dine_accessibility_heading_suffix).p());
        }
    }
}
