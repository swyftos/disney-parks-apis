package com.disney.wdpro.support.dashboard.multisinglepass;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.disney.wdpro.facility.flex.animation.d;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.PassesContainerModuleItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.VerticalModuleSubCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.extensions.a;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.picasso.Picasso;
import h80.c;
import h80.e;
import h80.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/dashboard/multisinglepass/VerticalPassesModuleViewHolder;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/PassesContainerModuleItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Landroid/widget/TextView;", "view", "", "text", "", "setAccessibilityText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "cardViewItem", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "rootBackground", "Landroid/view/View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "headerSection", "Landroidx/constraintlayout/widget/ConstraintLayout;", "moduleTitle", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "moduleIcon", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "Landroidx/recyclerview/widget/RecyclerView;", "subCardRv", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/dashboard/multisinglepass/PassesContainerAdapter;", "passesSubCardsAdapter", "Lcom/disney/wdpro/support/dashboard/multisinglepass/PassesContainerAdapter;", "Landroidx/recyclerview/widget/i;", "divider", "Landroidx/recyclerview/widget/i;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class VerticalPassesModuleViewHolder extends ViewHolder<CardViewItem<PassesContainerModuleItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final i divider;

    @NotNull
    private final ConstraintLayout headerSection;

    @NotNull
    private AnimatedImageView moduleIcon;

    @NotNull
    private TextView moduleTitle;

    @NotNull
    private final PassesContainerAdapter passesSubCardsAdapter;

    @NotNull
    private View rootBackground;

    @NotNull
    private final RecyclerView subCardRv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalPassesModuleViewHolder(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(g.vertical_sp_module_root_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootBackground = viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.header_section);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.headerSection = constraintLayoutFindViewById;
        View viewFindViewById2 = view.findViewById(g.vertical_sp_module_card_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.moduleTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.vertical_sp_module_card_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.moduleIcon = (AnimatedImageView) viewFindViewById3;
        RecyclerView recyclerViewFindViewById = view.findViewById(g.sp_sub_cards_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.subCardRv = recyclerViewFindViewById;
        this.passesSubCardsAdapter = new PassesContainerAdapter(new ArrayList(), actionHandler);
        this.divider = new i(view.getContext(), 1);
    }

    private final void setAccessibilityText(TextView view, String text) {
        if (text == null || text.length() == 0) {
            return;
        }
        view.setContentDescription(text);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<PassesContainerModuleItem> cardViewItem) {
        int color;
        ColorUI textColor;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        PassesContainerModuleItem passesContainerModuleItem = (PassesContainerModuleItem) cardViewItem.getCardItem();
        this.headerSection.getLayoutTransition().enableTransitionType(4);
        com.disney.wdpro.facility.flex.i.f(com.disney.wdpro.facility.flex.i.INSTANCE, this.rootBackground, passesContainerModuleItem.getBackgroundGradient(), null, 4, null);
        TextView textView = this.moduleTitle;
        Text title = ((PassesContainerModuleItem) cardViewItem.getCardItem()).getTitle();
        a.g(textView, title != null ? title.getText() : null, 0, 2, null);
        TextView textView2 = this.moduleTitle;
        Text title2 = passesContainerModuleItem.getTitle();
        if (title2 == null || (textColor = title2.getTextColor()) == null) {
            color = -16777216;
        } else {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            color = textColor.getColor(context, c.black);
        }
        textView2.setTextColor(color);
        setAccessibilityText(this.moduleTitle, ((PassesContainerModuleItem) cardViewItem.getCardItem()).getTitleAccessibility());
        String iconURL = ((PassesContainerModuleItem) cardViewItem.getCardItem()).getIconURL();
        if (iconURL != null) {
            Picasso.get().load(iconURL).into(this.moduleIcon.getStaticImageView());
        }
        List<VerticalModuleSubCardItem> cards = ((PassesContainerModuleItem) cardViewItem.getCardItem()).getCards();
        List<VerticalModuleSubCardItem> list = cards;
        if (list == null || list.isEmpty()) {
            this.subCardRv.setVisibility(8);
            return;
        }
        this.passesSubCardsAdapter.setData(cards);
        this.subCardRv.setVisibility(0);
        this.subCardRv.setAdapter(this.passesSubCardsAdapter);
        this.subCardRv.setItemAnimator(new d());
        this.subCardRv.setNestedScrollingEnabled(false);
        this.subCardRv.setLayoutManager(new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false));
        this.subCardRv.setHasFixedSize(false);
        try {
            this.subCardRv.removeItemDecorationAt(0);
        } catch (IndexOutOfBoundsException e) {
            LogInstrumentation.e(PassesContainerModuleItem.class.getName(), String.valueOf(e.getMessage()));
        }
        Drawable drawable = androidx.core.content.a.getDrawable(((RecyclerView.g0) this).itemView.getContext(), e.divider_passes_sub_cards);
        if (drawable != null) {
            this.divider.setDrawable(drawable);
            this.subCardRv.addItemDecoration(this.divider);
        }
    }
}
