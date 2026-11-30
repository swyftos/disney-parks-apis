package com.disney.wdpro.support.dashboard.recommender;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderOnboardingCard;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderRecommenderOnboardingCard extends TemplateViewHolderRecommenderCard {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderOnboardingCard(View view, ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
    }

    @Override // com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderCard
    public void bind(RecommenderCellCardItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        getSubtitle().setTextSize(0, ((RecyclerView.ViewHolder) this).itemView.getResources().getDimension(R.dimen.font_size_16));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(getCardContent());
        constraintSet.connect(getCtaActions().getId(), 3, R.id.cta_actions_top_barrier, 4, (int) ((RecyclerView.ViewHolder) this).itemView.getResources().getDimension(R.dimen.margin_normal));
        constraintSet.applyTo(getCardContent());
        getTitle().setTextColor(-1);
        getSubtitle().setTextColor(-1);
        getCtaActions().setPrimaryButtonColor(R.color.text_white, R.color.disney_blue);
        getCtaActions().setSecondaryButtonColor(R.color.text_white);
    }
}
