package com.disney.wdpro.support.dashboard.hub;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.b;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.z;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.HubMainCopyCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.views.HyperionButton;
import h70.c;
import h70.d;
import h70.g;
import h70.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0003H\u0002J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/hub/TemplateHubCopy;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/HubMainCopyCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "contentWrapper", "Landroidx/constraintlayout/widget/ConstraintLayout;", "hubMainCopyTitleView", "Landroid/widget/TextView;", "hubMainCopyTextView", "ctasWrapper", "primaryCta", "Lcom/disney/wdpro/support/views/HyperionButton;", "secondaryCta", "secondaryCtaText", "secondaryCtaIcon", "bind", "", "cardViewItem", "setCTAs", "hubMainCopyCardItem", "setSecondaryCtaProperties", "ctaVw", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateHubCopy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateHubCopy.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateHubCopy\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n299#2,2:177\n299#2,2:179\n255#2:182\n161#2,8:183\n257#2,2:191\n255#2:193\n257#2,2:194\n257#2,2:196\n327#2,4:198\n327#2,4:202\n327#2,4:206\n327#2,4:210\n1#3:181\n*S KotlinDebug\n*F\n+ 1 TemplateHubCopy.kt\ncom/disney/wdpro/support/dashboard/hub/TemplateHubCopy\n*L\n58#1:177,2\n59#1:179,2\n83#1:182\n81#1:183,8\n98#1:191,2\n100#1:193\n106#1:194,2\n111#1:196,2\n118#1:198,4\n122#1:202,4\n128#1:206,4\n134#1:210,4\n*E\n"})
public final class TemplateHubCopy extends ViewHolder<CardViewItem<HubMainCopyCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ConstraintLayout contentWrapper;

    @NotNull
    private final ConstraintLayout ctasWrapper;

    @NotNull
    private final TextView hubMainCopyTextView;

    @NotNull
    private final TextView hubMainCopyTitleView;

    @NotNull
    private final HyperionButton primaryCta;

    @NotNull
    private final ConstraintLayout secondaryCta;

    @NotNull
    private final TextView secondaryCtaIcon;

    @NotNull
    private final TextView secondaryCtaText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateHubCopy(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.content_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentWrapper = constraintLayoutFindViewById;
        View viewFindViewById = view.findViewById(g.hub_main_copy_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.hubMainCopyTitleView = textView;
        View viewFindViewById2 = view.findViewById(g.hub_main_copy_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.hubMainCopyTextView = textView2;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(g.ctas_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.ctasWrapper = constraintLayoutFindViewById2;
        Object objFindViewById = view.findViewById(g.primary_cta);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.primaryCta = (HyperionButton) objFindViewById;
        ConstraintLayout constraintLayoutFindViewById3 = view.findViewById(g.secondary_cta);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.secondaryCta = constraintLayoutFindViewById3;
        View viewFindViewById3 = view.findViewById(g.secondary_cta_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.secondaryCtaText = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(g.secondary_cta_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.secondaryCtaIcon = (TextView) viewFindViewById4;
        i.k(textView, view.getResources().getDimensionPixelSize(d.hub_title_line_height));
        i.k(textView2, view.getResources().getDimensionPixelSize(d.hub_copy_line_height));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setCTAs(HubMainCopyCardItem hubMainCopyCardItem) {
        this.ctasWrapper.setVisibility(hubMainCopyCardItem.getPrimaryCta() != null || hubMainCopyCardItem.getSecondaryCta() != null ? 0 : 8);
        if (this.ctasWrapper.getVisibility() == 0) {
            AppCompatButton appCompatButton = this.primaryCta;
            CTA primaryCta = hubMainCopyCardItem.getPrimaryCta();
            CTA cta = null;
            if (primaryCta != null) {
                setHyperionButtonProperties(this.primaryCta, primaryCta, this.actionHandler);
            } else {
                primaryCta = null;
            }
            appCompatButton.setVisibility(primaryCta != null ? 0 : 8);
            ConstraintLayout constraintLayout = this.secondaryCta;
            CTA secondaryCta = hubMainCopyCardItem.getSecondaryCta();
            if (secondaryCta != null) {
                setSecondaryCtaProperties(this.secondaryCta, secondaryCta);
                cta = secondaryCta;
            }
            constraintLayout.setVisibility(cta != null ? 0 : 8);
            if (hubMainCopyCardItem.getPrimaryCta() != null && hubMainCopyCardItem.getSecondaryCta() != null) {
                AppCompatButton appCompatButton2 = this.primaryCta;
                ViewGroup.LayoutParams layoutParams = appCompatButton2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.v = -1;
                ((ViewGroup.MarginLayoutParams) bVar).width = -2;
                appCompatButton2.setLayoutParams(bVar);
                ConstraintLayout constraintLayout2 = this.secondaryCta;
                ConstraintLayout.b layoutParams2 = constraintLayout2.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar2 = layoutParams2;
                bVar2.v = 0;
                bVar2.t = -1;
                constraintLayout2.setLayoutParams(bVar2);
            } else if (hubMainCopyCardItem.getPrimaryCta() != null) {
                AppCompatButton appCompatButton3 = this.primaryCta;
                ViewGroup.LayoutParams layoutParams3 = appCompatButton3.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                ((ViewGroup.MarginLayoutParams) bVar3).width = -1;
                bVar3.v = 0;
                appCompatButton3.setLayoutParams(bVar3);
            } else if (hubMainCopyCardItem.getSecondaryCta() != null) {
                ConstraintLayout constraintLayout3 = this.secondaryCta;
                ConstraintLayout.b layoutParams4 = constraintLayout3.getLayoutParams();
                if (layoutParams4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.b bVar4 = layoutParams4;
                bVar4.t = 0;
                bVar4.v = -1;
                constraintLayout3.setLayoutParams(bVar4);
            }
            this.ctasWrapper.requestLayout();
        }
    }

    private final void setSecondaryCtaProperties(ConstraintLayout ctaVw, CTA cta) {
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ctaVw.setContentDescription(m.e(string, new Object[]{cta.getText().getAccessibilityText()}));
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_enabled}};
        int iB = e0.b(context, cta.getDefaultColorHex(), c.black);
        int[] iArr2 = {e0.b(context, cta.getDisabledColorHex(), c.gray), e0.b(context, cta.getActiveColorHex(), c.black), iB};
        TextView textView = this.secondaryCtaText;
        textView.setText(cta.getText().getText());
        textView.setTextColor(new ColorStateList(iArr, iArr2));
        textView.setEnabled(cta.getEnabled());
        TextView textView2 = this.secondaryCtaIcon;
        textView2.setTextColor(new ColorStateList(iArr, iArr2));
        textView2.setEnabled(cta.getEnabled());
        ctaVw.setEnabled(cta.getEnabled());
        Intrinsics.checkNotNull(ctaVw, "null cannot be cast to non-null type android.view.View");
        setupAction((View) ctaVw, cta, this.actionHandler);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<HubMainCopyCardItem> cardViewItem) {
        String text;
        String text2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        HubMainCopyCardItem hubMainCopyCardItem = (HubMainCopyCardItem) cardViewItem.getCardItem();
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Text header = hubMainCopyCardItem.getHeader();
        boolean z = (header == null || (text2 = header.getText()) == null || !(StringsKt.isBlank(text2) ^ true)) ? false : true;
        Text copy = hubMainCopyCardItem.getCopy();
        boolean z2 = (copy == null || (text = copy.getText()) == null || !(StringsKt.isBlank(text) ^ true)) ? false : true;
        this.hubMainCopyTitleView.setVisibility(!z ? 8 : 0);
        this.hubMainCopyTextView.setVisibility(z2 ? 0 : 8);
        TextView textView = this.hubMainCopyTitleView;
        Text header2 = hubMainCopyCardItem.getHeader();
        String text3 = header2 != null ? header2.getText() : null;
        if (text3 == null) {
            text3 = "";
        }
        Text header3 = hubMainCopyCardItem.getHeader();
        z.e(textView, text3, e0.b(context, header3 != null ? header3.getTextColorHex() : null, R.color.black));
        TextView textView2 = this.hubMainCopyTextView;
        Text copy2 = hubMainCopyCardItem.getCopy();
        String text4 = copy2 != null ? copy2.getText() : null;
        String str = text4 != null ? text4 : "";
        Text copy3 = hubMainCopyCardItem.getCopy();
        z.e(textView2, str, e0.b(context, copy3 != null ? copy3.getTextColorHex() : null, R.color.black));
        TextView textView3 = this.hubMainCopyTitleView;
        Text header4 = hubMainCopyCardItem.getHeader();
        b.B(textView3, z.a(header4 != null ? header4.getAccessibilityText() : null), Boolean.valueOf(z));
        TextView textView4 = this.hubMainCopyTextView;
        Text copy4 = hubMainCopyCardItem.getCopy();
        b.B(textView4, z.a(copy4 != null ? copy4.getAccessibilityText() : null), Boolean.FALSE);
        setCTAs(hubMainCopyCardItem);
        ConstraintLayout constraintLayout = this.contentWrapper;
        Resources resources = view.getResources();
        Integer numValueOf = this.ctasWrapper.getVisibility() == 0 ? null : Integer.valueOf(d.hub_copy_bottom_margin);
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), resources.getDimensionPixelSize(numValueOf != null ? numValueOf.intValue() : d.hub_copy_bottom_margin_buttons));
        this.contentWrapper.setBackgroundColor(e0.b(context, hubMainCopyCardItem.getBackgroundColor(), R.color.white));
    }
}
