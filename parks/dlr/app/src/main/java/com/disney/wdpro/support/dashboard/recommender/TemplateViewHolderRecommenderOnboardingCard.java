package com.disney.wdpro.support.dashboard.recommender;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderOnboardingCard;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderRecommenderOnboardingCard extends TemplateViewHolderRecommenderCard {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderOnboardingCard(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
    }

    @Override // com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderCard
    public void bind(@NotNull RecommenderCellCardItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        getSubtitle().setTextSize(0, ((RecyclerView.g0) this).itemView.getResources().getDimension(h70.d.font_size_16));
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(getCardContent());
        cVar.t(getCtaActions().getId(), 3, h70.g.cta_actions_top_barrier, 4, (int) ((RecyclerView.g0) this).itemView.getResources().getDimension(h70.d.margin_normal));
        cVar.i(getCardContent());
        getTitle().setTextColor(-1);
        getSubtitle().setTextColor(-1);
        getCtaActions().setPrimaryButtonColor(h70.c.text_white, h70.c.disney_blue);
        getCtaActions().setSecondaryButtonColor(h70.c.text_white);
    }
}
