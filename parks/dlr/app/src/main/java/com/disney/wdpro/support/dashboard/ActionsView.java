package com.disney.wdpro.support.dashboard;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.HyperionColor;
import com.disney.wdpro.support.views.h0;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0019\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00112\b\b\u0001\u0010\u001b\u001a\u00020\b2\b\b\u0003\u0010\u001c\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u0015\u0010 \u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b \u0010$J\u0015\u0010 \u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010%\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J+\u00102\u001a\u00020\u00112\b\b\u0001\u0010/\u001a\u00020\b2\b\b\u0001\u00100\u001a\u00020\b2\b\b\u0001\u00101\u001a\u00020\b¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010;\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ActionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "layoutResId", "()I", "Landroid/widget/TextView;", "vw", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "", "setupAction", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "dataModelPrimary", "dataModelSecondary", "", "primaryAccessibility", "secondaryAccessibility", "setActions", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ActionHandler;ZZ)V", "color", "activeColor", "setPrimaryButtonColor", "(II)V", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "setSecondaryButtonColor", "(I)V", "", "colorString", "(Ljava/lang/String;)V", "hasUserColors", "(Lcom/disney/wdpro/support/dashboard/CTA;)Z", "primaryCta", "secondaryCta", "checkSetCtaColors", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)Z", "Lcom/disney/wdpro/support/views/h0;", "style", "applySecondaryButtonStyle", "(Lcom/disney/wdpro/support/views/h0;)V", "defaultColor", "textColor", "onPressedColor", "setSecondaryButtonFilled", "(III)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "tmpsubactsPrimary", "Lcom/disney/wdpro/support/views/HyperionButton;", "getTmpsubactsPrimary", "()Lcom/disney/wdpro/support/views/HyperionButton;", "setTmpsubactsPrimary", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "tmpsubactsSecondary", "Landroid/widget/TextView;", "getTmpsubactsSecondary", "()Landroid/widget/TextView;", "setTmpsubactsSecondary", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionsView.kt\ncom/disney/wdpro/support/dashboard/ActionsView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n13805#2,2:581\n13805#2,2:583\n13805#2,2:585\n1#3:587\n*S KotlinDebug\n*F\n+ 1 ActionsView.kt\ncom/disney/wdpro/support/dashboard/ActionsView\n*L\n164#1:581,2\n180#1:583,2\n202#1:585,2\n*E\n"})
public class ActionsView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private HyperionButton tmpsubactsPrimary;

    @NotNull
    private TextView tmpsubactsSecondary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActionsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(layoutResId(), (ViewGroup) this, true);
        Object objFindViewById = viewInflate.findViewById(h70.g.tmpsubacts_primary);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmpsubactsPrimary = (HyperionButton) objFindViewById;
        View viewFindViewById = viewInflate.findViewById(h70.g.tmpsubacts_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpsubactsSecondary = (TextView) viewFindViewById;
    }

    public static /* synthetic */ void setActions$default(ActionsView actionsView, CTA cta, CTA cta2, ActionHandler actionHandler, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setActions");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        actionsView.setActions(cta, cta2, actionHandler, z, z2);
    }

    public static /* synthetic */ void setPrimaryButtonColor$default(ActionsView actionsView, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPrimaryButtonColor");
        }
        if ((i3 & 2) != 0) {
            i2 = h70.c.white;
        }
        actionsView.setPrimaryButtonColor(i, i2);
    }

    public final void applySecondaryButtonStyle(@Nullable h0 style) {
        if (style == h0.regular || style == null) {
            this.tmpsubactsSecondary.setPaintFlags(1);
        } else {
            this.tmpsubactsSecondary.setPaintFlags(9);
        }
    }

    public final boolean checkSetCtaColors(@Nullable CTA primaryCta, @Nullable CTA secondaryCta) {
        if (!hasUserColors(primaryCta) && !hasUserColors(secondaryCta)) {
            return false;
        }
        if (primaryCta != null) {
            setPrimaryButtonColor(primaryCta);
        }
        if (secondaryCta == null) {
            return true;
        }
        setSecondaryButtonColor(secondaryCta);
        return true;
    }

    @NotNull
    public final HyperionButton getTmpsubactsPrimary() {
        return this.tmpsubactsPrimary;
    }

    @NotNull
    public final TextView getTmpsubactsSecondary() {
        return this.tmpsubactsSecondary;
    }

    public final boolean hasUserColors(@Nullable CTA cta) {
        if (cta != null) {
            return (cta.getDefaultBackgroundColorHex() == null && cta.getDefaultBorderColorHex() == null && cta.getDefaultColorHex() == null && cta.getActiveBackgroundColorHex() == null && cta.getActiveBorderColorHex() == null && cta.getActiveColorHex() == null && cta.getDisabledBackgroundColorHex() == null && cta.getDisabledBorderColorHex() == null && cta.getDisabledColorHex() == null) ? false : true;
        }
        return false;
    }

    public int layoutResId() {
        return h70.i.template_sub_actions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setActions(@Nullable CTA dataModelPrimary, @Nullable CTA dataModelSecondary, @NotNull ActionHandler actionHandler, boolean primaryAccessibility, boolean secondaryAccessibility) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (dataModelPrimary == null) {
            this.tmpsubactsPrimary.setVisibility(8);
            if (dataModelSecondary == null) {
                this.tmpsubactsSecondary.setVisibility(8);
                return;
            }
            setupAction(this.tmpsubactsSecondary, dataModelSecondary, actionHandler);
            ConstraintLayout constraintLayoutFindViewById = findViewById(h70.g.tmpsubacts_root);
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(constraintLayoutFindViewById);
            cVar.n(this.tmpsubactsSecondary.getId(), 2);
            cVar.s(this.tmpsubactsSecondary.getId(), 1, 0, 1);
            cVar.i(constraintLayoutFindViewById);
            return;
        }
        setupAction(this.tmpsubactsPrimary, dataModelPrimary, actionHandler);
        if (primaryAccessibility) {
            this.tmpsubactsPrimary.setImportantForAccessibility(2);
        }
        if (dataModelSecondary == null) {
            this.tmpsubactsSecondary.setVisibility(8);
            return;
        }
        setupAction(this.tmpsubactsSecondary, dataModelSecondary, actionHandler);
        if (secondaryAccessibility) {
            this.tmpsubactsSecondary.setImportantForAccessibility(2);
        }
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(h70.g.tmpsubacts_root);
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.p(constraintLayoutFindViewById2);
        cVar2.n(this.tmpsubactsSecondary.getId(), 1);
        cVar2.t(this.tmpsubactsSecondary.getId(), 2, 0, 2, 0);
        cVar2.i(constraintLayoutFindViewById2);
    }

    @JvmOverloads
    public final void setPrimaryButtonColor(int i) {
        setPrimaryButtonColor$default(this, i, 0, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSecondaryButtonColor(int color) {
        Drawable drawableMutate;
        this.tmpsubactsSecondary.setTextColor(androidx.core.content.a.getColor(getContext(), color));
        Drawable[] compoundDrawables = this.tmpsubactsSecondary.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(androidx.core.content.a.getColor(getContext(), color), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSecondaryButtonFilled(int defaultColor, int textColor, int onPressedColor) {
        this.tmpsubactsSecondary.setTextColor(androidx.core.content.a.getColor(getContext(), textColor));
        TextView textView = this.tmpsubactsSecondary;
        PillButton pillButton = textView instanceof PillButton ? (PillButton) textView : null;
        if (pillButton != null) {
            if (textView.isEnabled()) {
                pillButton.setDefaultColor(androidx.core.content.a.getColor(getContext(), textColor));
                pillButton.setBorderColor(androidx.core.content.a.getColor(getContext(), defaultColor));
                pillButton.setFillColor(androidx.core.content.a.getColor(getContext(), onPressedColor));
            } else {
                pillButton.setDefaultColor(androidx.core.content.a.getColor(getContext(), h70.c.hub_pill_disabled_text));
                pillButton.setBorderColor(androidx.core.content.a.getColor(getContext(), h70.c.hub_pill_disabled_fill));
                pillButton.setFillColor(androidx.core.content.a.getColor(getContext(), h70.c.hub_pill_disabled_fill));
            }
            pillButton.setBorderFillStyle();
        }
    }

    public final void setTmpsubactsPrimary(@NotNull HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.tmpsubactsPrimary = hyperionButton;
    }

    public final void setTmpsubactsSecondary(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tmpsubactsSecondary = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setupAction(@NotNull TextView vw, @NotNull final CTA cta, @NotNull final ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setVisibility(0);
        vw.setText(cta.getText().getText());
        vw.setEnabled(cta.getEnabled());
        String string = getContext().getString(h70.l.accessibility_dashboard_no_button_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getContext().getString(h70.l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (!(vw instanceof Button)) {
            string = string2;
        }
        String strA = com.disney.wdpro.commons.utils.m.a(string);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String accessibilityText = cta.getText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = cta.getText().getText();
        }
        String str = String.format(strA, Arrays.copyOf(new Object[]{accessibilityText}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        vw.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str, cta.getAccessibleHint()}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        vw.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.ActionsView.setupAction.1
            @Override // com.disney.wdpro.support.views.n
            public void onDebouncedClick(View v) {
                ActionHandler actionHandler2 = actionHandler;
                Action action = cta.getAction();
                Map<String, String> analytics = cta.getAnalytics();
                Set<String> forceAnalyticsKeys = cta.getForceAnalyticsKeys();
                if (forceAnalyticsKeys == null) {
                    forceAnalyticsKeys = SetsKt.emptySet();
                }
                actionHandler2.handleAction(action, analytics, forceAnalyticsKeys);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setPrimaryButtonColor(int color, int activeColor) {
        this.tmpsubactsPrimary.setCustomColors(new HyperionColor(l4.h.d(getResources(), R.color.transparent, getContext().getTheme()), l4.h.d(getResources(), color, getContext().getTheme()), l4.h.d(getResources(), h70.c.hub_pill_disabled_fill, getContext().getTheme())), new HyperionColor(l4.h.d(getResources(), color, getContext().getTheme()), l4.h.d(getResources(), activeColor, getContext().getTheme()), l4.h.d(getResources(), h70.c.hub_pill_disabled_text, getContext().getTheme())), new HyperionColor(l4.h.d(getResources(), color, getContext().getTheme()), 0, l4.h.d(getResources(), h70.c.hub_pill_disabled_fill, getContext().getTheme())));
    }

    public /* synthetic */ ActionsView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSecondaryButtonColor(@NotNull String colorString) {
        int color;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            color = Color.parseColor(colorString);
        } catch (Exception unused) {
            color = androidx.core.content.a.getColor(getContext(), h70.c.black);
        }
        this.tmpsubactsSecondary.setTextColor(color);
        Drawable[] compoundDrawables = this.tmpsubactsSecondary.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setSecondaryButtonColor(@NotNull CTA cta) {
        String disabledColorHex;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(cta, "cta");
        TextView textView = this.tmpsubactsSecondary;
        if (cta.getEnabled()) {
            disabledColorHex = cta.getDefaultColorHex();
        } else {
            disabledColorHex = cta.getDisabledColorHex();
        }
        int iB = e0.b(textView.getContext(), disabledColorHex, h70.c.black);
        textView.setTextColor(iB);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(iB, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setPrimaryButtonColor(@NotNull CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.tmpsubactsPrimary.setButtonProperties(cta);
    }
}
