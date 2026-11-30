package com.disney.wdpro.support.dashboard.recommender;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommendarCardIconText;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderSectionCard;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "cornerRadius", "", "curvedCard", "Landroidx/cardview/widget/CardView;", "kotlin.jvm.PlatformType", "sectionTextIconContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "makeCustomOutline", "card", "radius", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderRecommenderSectionCard extends TemplateViewHolderRecommenderCard {
    private final float cornerRadius;
    private final CardView curvedCard;
    private final ConstraintLayout sectionTextIconContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderSectionCard(View view, ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.curvedCard = view.findViewById(R.id.card_recommender_sub_card);
        this.cornerRadius = view.getContext().getResources().getDimension(R.dimen.vertical_module_recommended_card_corner_size);
        this.sectionTextIconContainer = view.findViewById(R.id.section_text_icon_container);
    }

    @Override // com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderCard
    public void bind(RecommenderCellCardItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        CardView cardView = this.curvedCard;
        Intrinsics.checkNotNullExpressionValue(cardView, "curvedCard");
        makeCustomOutline(cardView, this.cornerRadius);
        this.curvedCard.setCardElevation(0.0f);
        TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.txt_section_title);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.txt_section_title");
        CommonExtensionsKt.setTextWithVisibilityToggle$default(textView, cardViewItem.getSectionTitle(), 0, 2, (Object) null);
        super.bind(cardViewItem);
        if (cardViewItem.getSectionFooter() != null) {
            this.sectionTextIconContainer.setVisibility(0);
            TextView textView2 = (TextView) this.sectionTextIconContainer.findViewById(R.id.txt_section_description);
            Intrinsics.checkNotNullExpressionValue(textView2, "sectionTextIconContainer.txt_section_description");
            RecommendarCardIconText sectionFooter = cardViewItem.getSectionFooter();
            CommonExtensionsKt.setTextWithVisibilityToggle$default(textView2, sectionFooter != null ? sectionFooter.getText() : null, 0, 2, (Object) null);
            TextView textView3 = (TextView) this.sectionTextIconContainer.findViewById(R.id.txt_section_icon);
            Intrinsics.checkNotNullExpressionValue(textView3, "sectionTextIconContainer.txt_section_icon");
            RecommendarCardIconText sectionFooter2 = cardViewItem.getSectionFooter();
            String icon = sectionFooter2 != null ? sectionFooter2.getIcon() : null;
            RecommendarCardIconText sectionFooter3 = cardViewItem.getSectionFooter();
            String iconBackgroundColor = sectionFooter3 != null ? sectionFooter3.getIconBackgroundColor() : null;
            RecommendarCardIconText sectionFooter4 = cardViewItem.getSectionFooter();
            CommonExtensionsKt.setPeptasiaIcon(textView3, icon, iconBackgroundColor, sectionFooter4 != null ? sectionFooter4.getIconTextColor() : null);
            return;
        }
        this.sectionTextIconContainer.setVisibility(8);
    }

    private final void makeCustomOutline(CardView card, final float radius) {
        card.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderSectionCard.makeCustomOutline.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth() + ((int) radius), view.getHeight(), radius);
            }
        });
        card.setClipToOutline(true);
    }
}
