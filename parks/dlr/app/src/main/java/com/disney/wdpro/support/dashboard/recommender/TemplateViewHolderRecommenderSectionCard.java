package com.disney.wdpro.support.dashboard.recommender;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.RecommendarCardIconText;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderSectionCard;", "Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "curvedCard", "Landroidx/cardview/widget/CardView;", "cornerRadius", "", "sectionTextIconContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "txtSectionTitle", "Landroid/widget/TextView;", "txtSectionDescription", "txtSectionIcon", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "makeCustomOutline", "card", "radius", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderRecommenderSectionCard extends TemplateViewHolderRecommenderCard {
    public static final int $stable = 8;
    private final float cornerRadius;

    @NotNull
    private final CardView curvedCard;

    @NotNull
    private final ConstraintLayout sectionTextIconContainer;

    @NotNull
    private final TextView txtSectionDescription;

    @NotNull
    private final TextView txtSectionIcon;

    @NotNull
    private final TextView txtSectionTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderSectionCard(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        CardView cardViewFindViewById = view.findViewById(h70.g.card_recommender_sub_card);
        Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
        this.curvedCard = cardViewFindViewById;
        this.cornerRadius = view.getContext().getResources().getDimension(h70.d.vertical_module_recommended_card_corner_size);
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.section_text_icon_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById;
        this.sectionTextIconContainer = constraintLayout;
        View viewFindViewById = view.findViewById(h70.g.txt_section_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.txtSectionTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(h70.g.txt_section_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.txtSectionDescription = (TextView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(h70.g.txt_section_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.txtSectionIcon = (TextView) viewFindViewById3;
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

    @Override // com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderCard
    public void bind(@NotNull RecommenderCellCardItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        makeCustomOutline(this.curvedCard, this.cornerRadius);
        this.curvedCard.setCardElevation(0.0f);
        com.disney.wdpro.support.extensions.a.g(this.txtSectionTitle, cardViewItem.getSectionTitle(), 0, 2, null);
        super.bind(cardViewItem);
        if (cardViewItem.getSectionFooter() == null) {
            this.sectionTextIconContainer.setVisibility(8);
            return;
        }
        this.sectionTextIconContainer.setVisibility(0);
        TextView textView = this.txtSectionDescription;
        RecommendarCardIconText sectionFooter = cardViewItem.getSectionFooter();
        com.disney.wdpro.support.extensions.a.g(textView, sectionFooter != null ? sectionFooter.getText() : null, 0, 2, null);
        TextView textView2 = this.txtSectionIcon;
        RecommendarCardIconText sectionFooter2 = cardViewItem.getSectionFooter();
        String icon = sectionFooter2 != null ? sectionFooter2.getIcon() : null;
        RecommendarCardIconText sectionFooter3 = cardViewItem.getSectionFooter();
        String iconBackgroundColor = sectionFooter3 != null ? sectionFooter3.getIconBackgroundColor() : null;
        RecommendarCardIconText sectionFooter4 = cardViewItem.getSectionFooter();
        com.disney.wdpro.support.extensions.a.b(textView2, icon, iconBackgroundColor, sectionFooter4 != null ? sectionFooter4.getIconTextColor() : null);
    }
}
