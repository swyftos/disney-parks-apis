package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestTypeItemBinding;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.squareup.picasso.v;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestTypeDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SpecialRequestTypeRecyclerModel> {
    public static final int VIEW_TYPE = 402;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestTypeItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpecialRequestTypeDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestTypeDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,141:1\n20#2:142\n*S KotlinDebug\n*F\n+ 1 SpecialRequestTypeDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeDA$ViewHolder\n*L\n37#1:142\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSpecialRequestTypeItemBinding> {
        final /* synthetic */ SpecialRequestTypeDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull SpecialRequestTypeDA specialRequestTypeDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = specialRequestTypeDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSpecialRequestTypeItemBinding dineUiSpecialRequestTypeItemBindingInflate = DineUiSpecialRequestTypeItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSpecialRequestTypeItemBindingInflate, "create(...)");
            super(dineUiSpecialRequestTypeItemBindingInflate);
        }

        public final void bind(@NotNull SpecialRequestTypeRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            DineUiSpecialRequestTypeItemBinding binding = getBinding();
            binding.headingTextView.setText(item.getHeadingText());
            Integer headingTextColor = item.getHeadingTextColor();
            if (headingTextColor != null) {
                binding.headingTextView.setTextColor(androidx.core.content.a.getColor(binding.getRoot().getContext(), headingTextColor.intValue()));
            }
            Float headingTextSize = item.getHeadingTextSize();
            if (headingTextSize != null) {
                binding.headingTextView.setTextSize(1, headingTextSize.floatValue());
            }
            String headingTextAccessibility = item.getHeadingTextAccessibility();
            if (headingTextAccessibility != null) {
                binding.headingTextView.setContentDescription(headingTextAccessibility);
            }
            String subHeadingText = item.getSubHeadingText();
            if (subHeadingText != null) {
                binding.subHeadingTextView.setText(subHeadingText);
            }
            Integer subHeadingTextColor = item.getSubHeadingTextColor();
            if (subHeadingTextColor != null) {
                binding.subHeadingTextView.setTextColor(androidx.core.content.a.getColor(binding.getRoot().getContext(), subHeadingTextColor.intValue()));
            }
            Float subHeadingTextSize = item.getSubHeadingTextSize();
            if (subHeadingTextSize != null) {
                binding.subHeadingTextView.setTextSize(1, subHeadingTextSize.floatValue());
            }
            String subHeadingTextAccessibility = item.getSubHeadingTextAccessibility();
            if (subHeadingTextAccessibility != null) {
                binding.subHeadingTextView.setContentDescription(subHeadingTextAccessibility);
            }
            String imageAccessibility = item.getImageAccessibility();
            if (imageAccessibility != null) {
                binding.imageView.setContentDescription(imageAccessibility);
            }
            String loadRoundedImageFromUrl = item.getLoadRoundedImageFromUrl();
            if (loadRoundedImageFromUrl != null) {
                v.h().l(loadRoundedImageFromUrl).q(R.drawable.mickeydefault).d(R.drawable.mickeydefault).j(binding.imageView);
            }
            String imageUrl = item.getImageUrl();
            if (imageUrl != null) {
                v.h().l(imageUrl).q(R.drawable.mickeydefault).d(R.drawable.mickeydefault).j(binding.imageView);
            }
            Integer imageDrawableResource = item.getImageDrawableResource();
            if (imageDrawableResource != null) {
                binding.imageView.setBackgroundResource(imageDrawableResource.intValue());
            }
            Integer loadRoundedImageFromDrawable = item.getLoadRoundedImageFromDrawable();
            if (loadRoundedImageFromDrawable != null) {
                DineViewUtils.loadRoundedImageFromDrawable(loadRoundedImageFromDrawable.intValue(), binding.getRoot().getContext(), binding.imageView);
            }
            Boolean splitViewForAccessibility = item.getSplitViewForAccessibility();
            if (splitViewForAccessibility != null) {
                if (splitViewForAccessibility.booleanValue()) {
                    binding.getRoot().setImportantForAccessibility(2);
                } else {
                    binding.getRoot().setImportantForAccessibility(1);
                }
            }
            String contentDescription = item.getContentDescription();
            if (contentDescription != null) {
                binding.rootContainer.setContentDescription(contentDescription);
            }
            Integer marginTop = item.getMarginTop();
            if (marginTop != null) {
                int iIntValue = marginTop.intValue();
                ViewGroup.LayoutParams layoutParams = binding.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = binding.getRoot().getResources().getDimensionPixelSize(iIntValue);
                binding.getRoot().setLayoutParams(marginLayoutParams);
            }
            Integer marginBottom = item.getMarginBottom();
            if (marginBottom != null) {
                int iIntValue2 = marginBottom.intValue();
                ViewGroup.LayoutParams layoutParams2 = binding.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = binding.getRoot().getResources().getDimensionPixelSize(iIntValue2);
                binding.getRoot().setLayoutParams(marginLayoutParams2);
            }
            Integer marginRight = item.getMarginRight();
            if (marginRight != null) {
                int iIntValue3 = marginRight.intValue();
                ViewGroup.LayoutParams layoutParams3 = binding.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.rightMargin = binding.getRoot().getResources().getDimensionPixelSize(iIntValue3);
                binding.getRoot().setLayoutParams(marginLayoutParams3);
            }
            Integer marginLeft = item.getMarginLeft();
            if (marginLeft != null) {
                int iIntValue4 = marginLeft.intValue();
                ViewGroup.LayoutParams layoutParams4 = binding.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams4.leftMargin = binding.getRoot().getResources().getDimensionPixelSize(iIntValue4);
                binding.getRoot().setLayoutParams(marginLayoutParams4);
            }
        }
    }

    @Inject
    public SpecialRequestTypeDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@Nullable ViewHolder holder, @NotNull SpecialRequestTypeRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (holder != null) {
            holder.bind(item);
        }
    }
}
