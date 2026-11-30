package com.disney.wdpro.my_plans_ui.viewholder;

import android.view.ViewGroup;
import com.disney.wdpro.my_plans_ui.distinctly.DistinctlyConstants;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.support.views.AnimatedImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/viewholder/ItineraryItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;", "", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Landroid/view/ViewGroup;)V", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NonStandardFastPassItemViewHolder extends ItineraryItemViewHolder<UINonStandardFastPassItem> {
    public NonStandardFastPassItemViewHolder(@Nullable ViewGroup viewGroup) {
        super(viewGroup);
    }

    @NotNull
    public AnimatedImageView getAnimatedImageView() {
        AnimatedImageView animatedImageView = this.animatedImageView;
        Intrinsics.checkNotNullExpressionValue(animatedImageView, "animatedImageView");
        return animatedImageView;
    }

    @NotNull
    public String getAnimationSectionKey() {
        return DistinctlyConstants.MY_PLANS_SECTION_ANIMATION;
    }

    @Nullable
    public String getAnimationUrl() {
        UINonStandardFastPassItem itineraryItem = getItineraryItem();
        if (itineraryItem != null) {
            return itineraryItem.getSquareAnimationUrl();
        }
        return null;
    }
}
