package com.disney.wdpro.support.dashboard.recommender;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderUpcomingVirtualQueueCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderRecommenderUpcomingVirtualQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u000b*\u0004\u0018\u00010\u00130\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderUpcomingVirtualQueue;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "actionViews", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "kotlin.jvm.PlatformType", "backgroundTranslucentImage", "Landroid/widget/ImageView;", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintSet", "Landroidx/constraintlayout/widget/ConstraintSet;", "descriptionIconId", "Landroid/widget/TextView;", "firstLineDescription", "firstLineDescriptionBold", "header", "headerIconId", "secondLineDescription", "secondLineDescriptionBold", "title", "bind", "", "cardViewItem", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderRecommenderUpcomingVirtualQueue extends ViewHolder<CardViewItem<RecommenderUpcomingVirtualQueueCardItem>> {
    public static final int HEXADECIMAL_RADIX = 16;
    private final ActionHandler actionHandler;
    private ActionsView actionViews;
    private ImageView backgroundTranslucentImage;
    private final ConstraintLayout constraintLayout;
    private final ConstraintSet constraintSet;
    private TextView descriptionIconId;
    private TextView firstLineDescription;
    private TextView firstLineDescriptionBold;
    private TextView header;
    private TextView headerIconId;
    private TextView secondLineDescription;
    private TextView secondLineDescriptionBold;
    private TextView title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderUpcomingVirtualQueue(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.headerIconId = (TextView) view.findViewById(R.id._headerIconId);
        this.header = (TextView) view.findViewById(R.id._header);
        this.title = (TextView) view.findViewById(R.id._title);
        this.descriptionIconId = (TextView) view.findViewById(R.id._descriptionIconId);
        this.firstLineDescription = (TextView) view.findViewById(R.id._firstLineDescription);
        this.firstLineDescriptionBold = (TextView) view.findViewById(R.id._firstLineBoldDescription);
        this.secondLineDescription = (TextView) view.findViewById(R.id._secondLineDescription);
        this.secondLineDescriptionBold = (TextView) view.findViewById(R.id._secondLineBoldDescription);
        this.actionViews = (ActionsView) view.findViewById(R.id.ctas_action_view);
        this.backgroundTranslucentImage = (ImageView) view.findViewById(R.id.background_translucent_star_image);
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.parent_constraint_layout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.parent_constraint_layout");
        this.constraintLayout = constraintLayoutFindViewById;
        this.constraintSet = new ConstraintSet();
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<RecommenderUpcomingVirtualQueueCardItem> cardViewItem) {
        CharSequence text;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundGradientStart()), Color.parseColor(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundGradientEnd())});
        Uri uri = Uri.parse(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getBackgroundImageUrl());
        this.constraintLayout.setBackground(gradientDrawable);
        TextView textView = this.headerIconId;
        Integer intOrNull2 = StringsKt.toIntOrNull(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeaderIconId(), 16);
        textView.setText(intOrNull2 != null ? Character.valueOf((char) intOrNull2.intValue()).toString() : null);
        this.header.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeader());
        this.title.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getTitle());
        TextView textView2 = this.descriptionIconId;
        String descriptionIconId = ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getDescriptionIconId();
        textView2.setText((descriptionIconId == null || (intOrNull = StringsKt.toIntOrNull(descriptionIconId, 16)) == null) ? null : Character.valueOf((char) intOrNull.intValue()).toString());
        this.firstLineDescription.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineDescription());
        this.firstLineDescriptionBold.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineBoldDescription());
        this.secondLineDescription.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescription());
        this.secondLineDescriptionBold.setText(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescriptionBold());
        ActionsView actionsView = this.actionViews;
        Intrinsics.checkNotNullExpressionValue(actionsView, "actionViews");
        ActionsView.setPrimaryButtonColor$default(actionsView, R.color.white, 0, 2, null);
        this.actionViews.setSecondaryButtonColor(R.color.white);
        ActionsView actionsView2 = this.actionViews;
        Intrinsics.checkNotNullExpressionValue(actionsView2, "actionViews");
        ActionsView.setActions$default(actionsView2, ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getPrimaryCTA(), ((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryCTA(), this.actionHandler, false, false, 24, null);
        this.actionViews.applySecondaryButtonStyle(((RecommenderUpcomingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryButtonStyle());
        Glide.with(((RecyclerView.ViewHolder) this).itemView).load(uri).into(this.backgroundTranslucentImage);
        CharSequence text2 = this.descriptionIconId.getText();
        if (text2 == null || text2.length() == 0) {
            this.descriptionIconId.setVisibility(8);
            this.constraintSet.clone(this.constraintLayout);
            this.constraintSet.connect(R.id._firstLineDescription, 6, R.id.parent_constraint_layout, 6, ViewUtil.convertDpToPixel(16.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.constraintLayout);
        } else {
            this.descriptionIconId.setVisibility(0);
            this.constraintSet.clone(this.constraintLayout);
            this.constraintSet.connect(R.id._firstLineDescription, 6, R.id._descriptionIconId, 7, ViewUtil.convertDpToPixel(4.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.constraintLayout);
        }
        CharSequence text3 = this.secondLineDescription.getText();
        if (text3 == null || text3.length() == 0 || (text = this.secondLineDescriptionBold.getText()) == null || text.length() == 0) {
            this.secondLineDescription.setVisibility(8);
            this.secondLineDescriptionBold.setVisibility(8);
            this.constraintSet.clone(this.constraintLayout);
            this.constraintSet.connect(R.id.ctas_action_view, 3, R.id._firstLineDescription, 4, ViewUtil.convertDpToPixel(7.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.constraintLayout);
            return;
        }
        this.secondLineDescription.setVisibility(0);
        this.secondLineDescriptionBold.setVisibility(0);
        this.constraintSet.clone(this.constraintLayout);
        this.constraintSet.connect(R.id.ctas_action_view, 3, R.id._secondLineDescription, 4, ViewUtil.convertDpToPixel(7.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
        this.constraintSet.applyTo(this.constraintLayout);
    }
}
