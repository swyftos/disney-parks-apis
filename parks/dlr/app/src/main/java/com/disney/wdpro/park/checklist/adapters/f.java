package com.disney.wdpro.park.checklist.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.support.dashboard.HeroImageView;
import com.disney.wdpro.support.views.HyperionCheckbox;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010#\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010,\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R\u0017\u0010.\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010 ¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/checklist/adapters/f;", "Lie0/b;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "subtitle", "description", "", "itemHasSubtitle", "", "l", "(Landroid/widget/TextView;Landroid/widget/TextView;Z)V", "statusLabel", "parent", "itemHasStatus", "m", "(Landroid/widget/TextView;Landroid/view/View;Z)V", "Lcom/disney/wdpro/support/dashboard/HeroImageView;", "checklistItemImage", "Lcom/disney/wdpro/support/dashboard/HeroImageView;", "f", "()Lcom/disney/wdpro/support/dashboard/HeroImageView;", "Lcom/disney/wdpro/support/views/HyperionCheckbox;", "checklistItemCheckbox", "Lcom/disney/wdpro/support/views/HyperionCheckbox;", "d", "()Lcom/disney/wdpro/support/views/HyperionCheckbox;", "checklistItemSubtitle", "Landroid/widget/TextView;", "k", "()Landroid/widget/TextView;", "checklistItemDescription", "e", "checklistItemStatusLabel", "j", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cardContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "c", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "checklistItemSecondary", "g", "checklistItemSecondaryText", "i", "checklistItemSecondaryIcon", "h", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistExpandableAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ItemChecklistViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,383:1\n339#2:384\n357#2,10:385\n339#2:395\n357#2,10:396\n*S KotlinDebug\n*F\n+ 1 ChecklistExpandableAdapter.kt\ncom/disney/wdpro/park/checklist/adapters/ItemChecklistViewHolder\n*L\n325#1:384\n325#1:385,10\n331#1:395\n335#1:396,10\n*E\n"})
public final class f extends ie0.b {
    public static final int $stable = 8;

    @NotNull
    private final ConstraintLayout cardContainer;

    @NotNull
    private final HyperionCheckbox checklistItemCheckbox;

    @NotNull
    private final TextView checklistItemDescription;

    @NotNull
    private final HeroImageView checklistItemImage;

    @NotNull
    private final ConstraintLayout checklistItemSecondary;

    @NotNull
    private final TextView checklistItemSecondaryIcon;

    @NotNull
    private final TextView checklistItemSecondaryText;

    @NotNull
    private final TextView checklistItemStatusLabel;

    @NotNull
    private final TextView checklistItemSubtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        HeroImageView heroImageViewFindViewById = view.findViewById(w6.checklist_item_image);
        Intrinsics.checkNotNullExpressionValue(heroImageViewFindViewById, "findViewById(...)");
        this.checklistItemImage = heroImageViewFindViewById;
        HyperionCheckbox hyperionCheckboxFindViewById = view.findViewById(w6.checklist_item_checkbox);
        Intrinsics.checkNotNullExpressionValue(hyperionCheckboxFindViewById, "findViewById(...)");
        this.checklistItemCheckbox = hyperionCheckboxFindViewById;
        View viewFindViewById = view.findViewById(w6.checklist_item_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.checklistItemSubtitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(w6.checklist_item_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.checklistItemDescription = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(w6.checklist_item_status_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.checklistItemStatusLabel = (TextView) viewFindViewById3;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(w6.cardContainer);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.cardContainer = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(w6.checklist_item_secondary);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        ConstraintLayout constraintLayout = constraintLayoutFindViewById2;
        this.checklistItemSecondary = constraintLayout;
        View viewFindViewById4 = constraintLayout.findViewById(w6.checklist_item_secondary_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.checklistItemSecondaryText = (TextView) viewFindViewById4;
        View viewFindViewById5 = constraintLayout.findViewById(w6.checklist_item_secondary_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.checklistItemSecondaryIcon = (TextView) viewFindViewById5;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ConstraintLayout getCardContainer() {
        return this.cardContainer;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HyperionCheckbox getChecklistItemCheckbox() {
        return this.checklistItemCheckbox;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextView getChecklistItemDescription() {
        return this.checklistItemDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final HeroImageView getChecklistItemImage() {
        return this.checklistItemImage;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final ConstraintLayout getChecklistItemSecondary() {
        return this.checklistItemSecondary;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextView getChecklistItemSecondaryIcon() {
        return this.checklistItemSecondaryIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextView getChecklistItemSecondaryText() {
        return this.checklistItemSecondaryText;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextView getChecklistItemStatusLabel() {
        return this.checklistItemStatusLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextView getChecklistItemSubtitle() {
        return this.checklistItemSubtitle;
    }

    public final void l(@NotNull TextView subtitle, @NotNull TextView description, boolean itemHasSubtitle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        ViewGroup.LayoutParams layoutParams = description.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (itemHasSubtitle) {
            subtitle.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = description.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i = marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams3 = description.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i2 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
            ViewGroup.LayoutParams layoutParams4 = description.getLayoutParams();
            marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            bVar.setMargins(i, 0, i2, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            description.setLayoutParams(bVar);
            return;
        }
        subtitle.setVisibility(8);
        ViewGroup.LayoutParams layoutParams5 = description.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        int i3 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
        int dimensionPixelSize = description.getContext().getResources().getDimensionPixelSize(u6.checklist_item_text_image_margin);
        ViewGroup.LayoutParams layoutParams6 = description.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        int i4 = marginLayoutParams5 != null ? marginLayoutParams5.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams7 = description.getLayoutParams();
        marginLayoutParams = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
        bVar.setMargins(i3, dimensionPixelSize, i4, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        description.setLayoutParams(bVar);
    }

    public final void m(@NotNull TextView statusLabel, @NotNull View parent, boolean itemHasStatus) {
        Intrinsics.checkNotNullParameter(statusLabel, "statusLabel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (itemHasStatus) {
            statusLabel.setVisibility(0);
            parent.setPadding(parent.getPaddingLeft(), parent.getContext().getResources().getDimensionPixelSize(u6.checklist_item_parent_padding_top), parent.getPaddingRight(), parent.getPaddingBottom());
        } else {
            statusLabel.setVisibility(8);
            parent.setPadding(parent.getPaddingLeft(), parent.getContext().getResources().getDimensionPixelSize(u6.checklist_item_parent_padding_top_no_status), parent.getPaddingRight(), parent.getPaddingBottom());
        }
    }
}
