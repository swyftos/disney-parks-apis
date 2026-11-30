package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/commons/adapter/f$a;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/commons/adapter/f$a;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LearnMoreAccessibilityDA implements com.disney.wdpro.commons.adapter.a<com.disney.wdpro.commons.adapter.f.a, LearnMoreRecyclerModel> {
    @Inject
    public LearnMoreAccessibilityDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.a
    public void onBindViewHolderAccessibility(@NotNull com.disney.wdpro.commons.adapter.f.a holder, @NotNull LearnMoreRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String contentDescription = item.getContentDescription();
        if (contentDescription != null) {
            ((TextView) ((RecyclerView.g0) holder).itemView.findViewById(R.id.tv_more_about_special_request)).setContentDescription(contentDescription);
        }
    }
}
