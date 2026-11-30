package com.disney.wdpro.support.dashboard.hub;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubSectionHeaderCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import h70.d;
import h70.g;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubSectionHeader;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubSectionHeaderCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "ctx", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "headerTxtVw", "Landroid/widget/TextView;", "iconVw", "contentWrapper", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bind", "", "cardViewItem", "disableCTAView", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderHubSectionHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderHubSectionHeader.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubSectionHeader\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,73:1\n257#2,2:74\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderHubSectionHeader.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateViewHolderHubSectionHeader\n*L\n64#1:74,2\n*E\n"})
public final class TemplateViewHolderHubSectionHeader extends ViewHolder<CardViewItem<HubSectionHeaderCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ConstraintLayout contentWrapper;
    private final Context ctx;

    @NotNull
    private final TextView headerTxtVw;

    @NotNull
    private final TextView iconVw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderHubSectionHeader(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.ctx = view.getContext();
        View viewFindViewById = view.findViewById(g.header_txt_vw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.headerTxtVw = textView;
        View viewFindViewById2 = view.findViewById(g.icon_vw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.iconVw = (TextView) viewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentWrapper = constraintLayoutFindViewById;
        i.k(textView, view.getResources().getDimensionPixelSize(d.hub_section_header_line_height));
    }

    private final void disableCTAView() {
        ((RecyclerView.g0) this).itemView.setEnabled(false);
        ((RecyclerView.g0) this).itemView.setOnClickListener(null);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubSectionHeaderCardItem> cardViewItem) {
        Text text;
        Text text2;
        Text text3;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        HubSectionHeaderCardItem hubSectionHeaderCardItem = (HubSectionHeaderCardItem) cardViewItem.getCardItem();
        this.contentWrapper.setBackgroundColor(e0.b(this.ctx, hubSectionHeaderCardItem.getBackgroundColorHex(), R.color.black));
        CTA cta = hubSectionHeaderCardItem.getCta();
        String textColorHex = null;
        Action action = cta != null ? cta.getAction() : null;
        Action.DeepLink deepLink = action instanceof Action.DeepLink ? (Action.DeepLink) action : null;
        if (deepLink == null || StringsKt.isBlank(deepLink.getUrl())) {
            disableCTAView();
        } else {
            ((RecyclerView.g0) this).itemView.setEnabled(true);
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            setupAction(view, hubSectionHeaderCardItem.getCta(), this.actionHandler);
        }
        TextView textView = this.headerTxtVw;
        CTA cta2 = hubSectionHeaderCardItem.getCta();
        textView.setText((cta2 == null || (text3 = cta2.getText()) == null) ? null : text3.getText());
        TextView textView2 = this.headerTxtVw;
        CTA cta3 = hubSectionHeaderCardItem.getCta();
        b.D(textView2, (cta3 == null || (text2 = cta3.getText()) == null) ? null : text2.getAccessibilityText(), Boolean.TRUE);
        TextView textView3 = this.headerTxtVw;
        Context context = this.ctx;
        CTA cta4 = hubSectionHeaderCardItem.getCta();
        if (cta4 != null && (text = cta4.getText()) != null) {
            textColorHex = text.getTextColorHex();
        }
        textView3.setTextColor(e0.b(context, textColorHex, R.color.white));
        String icon = hubSectionHeaderCardItem.getIcon();
        if (icon != null) {
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = ((RecyclerView.g0) this).itemView.getContext().getString(l.view_all);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            b.C(this.iconVw, m.e(string, new Object[]{string2}));
            this.iconVw.setTextColor(e0.b(this.ctx, hubSectionHeaderCardItem.getIconColorHex(), R.color.white));
            this.iconVw.setText(icon);
        }
        this.iconVw.setVisibility(hubSectionHeaderCardItem.getIcon() != null ? 0 : 8);
    }
}
