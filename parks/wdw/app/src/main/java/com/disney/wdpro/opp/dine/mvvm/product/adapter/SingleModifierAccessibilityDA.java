package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleModifierAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA;", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$BeverageModifierViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SingleModifierAccessibilityDA implements com.disney.wdpro.commons.adapter.a<SingleRequiredModifiersDA.BeverageModifierViewHolder, RequiredModifierRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull SingleRequiredModifiersDA.BeverageModifierViewHolder holder, @Nullable RequiredModifierRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext());
        TextView textView = holder.title;
        dVar.f(textView.getText().toString()).k(R.string.opp_dine_accessibility_sub_header_suffix);
        textView.setContentDescription(dVar.p());
        AccessibilityUtil.setDescriptionToModifiers(holder.getRadioGroup());
    }
}
