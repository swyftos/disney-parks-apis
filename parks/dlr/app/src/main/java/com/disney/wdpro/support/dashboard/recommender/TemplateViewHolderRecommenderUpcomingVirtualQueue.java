package com.disney.wdpro.support.dashboard.recommender;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderUpcomingVirtualQueueCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderUpcomingVirtualQueue;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "cardViewItem", "", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Landroid/widget/TextView;", "headerIconId", "Landroid/widget/TextView;", "header", CBSpecialEventsConstants.TITLE, "descriptionIconId", "firstLineDescription", "firstLineDescriptionBold", "secondLineDescription", "secondLineDescriptionBold", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "actionViews", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "Landroid/widget/ImageView;", "backgroundTranslucentImage", "Landroid/widget/ImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/c;", "constraintSet", "Landroidx/constraintlayout/widget/c;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderRecommenderUpcomingVirtualQueue extends ViewHolder<CardViewItem<RecommenderUpcomingVirtualQueueCardItem>> {
    public static final int HEXADECIMAL_RADIX = 16;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private ActionsView actionViews;

    @NotNull
    private ImageView backgroundTranslucentImage;

    @NotNull
    private final ConstraintLayout constraintLayout;

    @NotNull
    private final androidx.constraintlayout.widget.c constraintSet;

    @NotNull
    private TextView descriptionIconId;

    @NotNull
    private TextView firstLineDescription;

    @NotNull
    private TextView firstLineDescriptionBold;

    @NotNull
    private TextView header;

    @NotNull
    private TextView headerIconId;

    @NotNull
    private TextView secondLineDescription;

    @NotNull
    private TextView secondLineDescriptionBold;

    @NotNull
    private TextView title;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderUpcomingVirtualQueue(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g._headerIconId);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerIconId = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g._header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g._title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g._descriptionIconId);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.descriptionIconId = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(h70.g._firstLineDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.firstLineDescription = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(h70.g._firstLineBoldDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.firstLineDescriptionBold = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(h70.g._secondLineDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.secondLineDescription = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(h70.g._secondLineBoldDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.secondLineDescriptionBold = (TextView) viewFindViewById8;
        Object objFindViewById = view.findViewById(h70.g.ctas_action_view);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.actionViews = (ActionsView) objFindViewById;
        View viewFindViewById9 = view.findViewById(h70.g.background_translucent_star_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.backgroundTranslucentImage = (ImageView) viewFindViewById9;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.parent_constraint_layout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.constraintLayout = constraintLayoutFindViewById;
        this.constraintSet = new androidx.constraintlayout.widget.c();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<RecommenderUpcomingVirtualQueueCardItem> cardViewItem) {
        CharSequence text;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundGradientStart()), Color.parseColor(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundGradientEnd())});
        Uri uri = Uri.parse(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundImageUrl());
        this.constraintLayout.setBackground(gradientDrawable);
        TextView textView = this.headerIconId;
        Integer intOrNull2 = StringsKt.toIntOrNull(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeaderIconId(), 16);
        textView.setText(intOrNull2 != null ? String.valueOf((char) intOrNull2.intValue()) : null);
        this.header.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeader());
        this.title.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getTitle());
        TextView textView2 = this.descriptionIconId;
        String descriptionIconId = ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getDescriptionIconId();
        textView2.setText((descriptionIconId == null || (intOrNull = StringsKt.toIntOrNull(descriptionIconId, 16)) == null) ? null : String.valueOf((char) intOrNull.intValue()));
        this.firstLineDescription.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineDescription());
        this.firstLineDescriptionBold.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineBoldDescription());
        this.secondLineDescription.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescription());
        this.secondLineDescriptionBold.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescriptionBold());
        ActionsView.setPrimaryButtonColor$default(this.actionViews, h70.c.white, 0, 2, null);
        this.actionViews.setSecondaryButtonColor(h70.c.white);
        ActionsView.setActions$default(this.actionViews, ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getPrimaryCTA(), ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryCTA(), this.actionHandler, false, false, 24, null);
        this.actionViews.applySecondaryButtonStyle(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryButtonStyle());
        com.bumptech.glide.b.u(((RecyclerView.g0) this).itemView).k(uri).D0(this.backgroundTranslucentImage);
        CharSequence text2 = this.descriptionIconId.getText();
        if (text2 == null || text2.length() == 0) {
            this.descriptionIconId.setVisibility(8);
            this.constraintSet.p(this.constraintLayout);
            this.constraintSet.t(h70.g._firstLineDescription, 6, h70.g.parent_constraint_layout, 6, e0.d(16.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.constraintLayout);
        } else {
            this.descriptionIconId.setVisibility(0);
            this.constraintSet.p(this.constraintLayout);
            this.constraintSet.t(h70.g._firstLineDescription, 6, h70.g._descriptionIconId, 7, e0.d(4.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.constraintLayout);
        }
        CharSequence text3 = this.secondLineDescription.getText();
        if (text3 == null || text3.length() == 0 || (text = this.secondLineDescriptionBold.getText()) == null || text.length() == 0) {
            this.secondLineDescription.setVisibility(8);
            this.secondLineDescriptionBold.setVisibility(8);
            this.constraintSet.p(this.constraintLayout);
            this.constraintSet.t(h70.g.ctas_action_view, 3, h70.g._firstLineDescription, 4, e0.d(7.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.constraintLayout);
            return;
        }
        this.secondLineDescription.setVisibility(0);
        this.secondLineDescriptionBold.setVisibility(0);
        this.constraintSet.p(this.constraintLayout);
        this.constraintSet.t(h70.g.ctas_action_view, 3, h70.g._secondLineDescription, 4, e0.d(7.0f, ((RecyclerView.g0) this).itemView.getContext()));
        this.constraintSet.i(this.constraintLayout);
    }
}
