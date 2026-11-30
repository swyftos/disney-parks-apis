package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.accessibility.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA$Model;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryHeaderDA$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<AddOnSummaryHeaderDA.ViewHolder, AddOnSummaryHeaderDA.Model> {
    @Inject
    public AddOnSummaryHeaderAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull AddOnSummaryHeaderDA.ViewHolder holder, @NotNull AddOnSummaryHeaderDA.Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = holder.getBinding().addOnInfoTitle;
        textView.setContentDescription(new d(textView.getContext()).f(item.getTitle()).k(R.string.dine_accessibility_heading_suffix).p());
    }
}
