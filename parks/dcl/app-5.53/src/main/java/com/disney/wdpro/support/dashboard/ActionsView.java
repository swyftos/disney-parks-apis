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
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.HyperionColor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0003\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0017J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ActionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "layoutResId", "()I", "color", "activeColor", "", "setPrimaryButtonColor", "(II)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "setSecondaryButtonColor", "(I)V", "", "colorString", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "tmpsubactsPrimary", "Lcom/disney/wdpro/support/views/HyperionButton;", "getTmpsubactsPrimary", "()Lcom/disney/wdpro/support/views/HyperionButton;", "setTmpsubactsPrimary", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "Landroid/widget/TextView;", "tmpsubactsSecondary", "Landroid/widget/TextView;", "getTmpsubactsSecondary", "()Landroid/widget/TextView;", "setTmpsubactsSecondary", "(Landroid/widget/TextView;)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nActionsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionsView.kt\ncom/disney/wdpro/support/dashboard/ActionsView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n13309#2,2:581\n13309#2,2:583\n13309#2,2:585\n1#3:587\n*S KotlinDebug\n*F\n+ 1 ActionsView.kt\ncom/disney/wdpro/support/dashboard/ActionsView\n*L\n164#1:581,2\n180#1:583,2\n202#1:585,2\n*E\n"})
public class ActionsView extends ConstraintLayout {
    private HyperionButton tmpsubactsPrimary;
    private TextView tmpsubactsSecondary;

    @JvmOverloads
    public final void setPrimaryButtonColor(int i) {
        setPrimaryButtonColor$default(this, i, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(layoutResId(), (ViewGroup) this, true);
        Object objFindViewById = viewInflate.findViewById(R$id.tmpsubacts_primary);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "view.findViewById(R.id.tmpsubacts_primary)");
        this.tmpsubactsPrimary = (HyperionButton) objFindViewById;
        View viewFindViewById = viewInflate.findViewById(R$id.tmpsubacts_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.tmpsubacts_secondary)");
        this.tmpsubactsSecondary = (TextView) viewFindViewById;
    }

    public int layoutResId() {
        return R$layout.template_sub_actions;
    }

    public final HyperionButton getTmpsubactsPrimary() {
        return this.tmpsubactsPrimary;
    }

    public final void setTmpsubactsPrimary(HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.tmpsubactsPrimary = hyperionButton;
    }

    public final TextView getTmpsubactsSecondary() {
        return this.tmpsubactsSecondary;
    }

    public final void setTmpsubactsSecondary(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tmpsubactsSecondary = textView;
    }

    public static /* synthetic */ void setPrimaryButtonColor$default(ActionsView actionsView, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPrimaryButtonColor");
        }
        if ((i3 & 2) != 0) {
            i2 = R$color.white;
        }
        actionsView.setPrimaryButtonColor(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setPrimaryButtonColor(int color, int activeColor) {
        this.tmpsubactsPrimary.setCustomColors(new HyperionColor(ResourcesCompat.getColor(getResources(), R.color.transparent, getContext().getTheme()), ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), ResourcesCompat.getColor(getResources(), R$color.hub_pill_disabled_fill, getContext().getTheme())), new HyperionColor(ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), ResourcesCompat.getColor(getResources(), activeColor, getContext().getTheme()), ResourcesCompat.getColor(getResources(), R$color.hub_pill_disabled_text, getContext().getTheme())), new HyperionColor(ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), 0, ResourcesCompat.getColor(getResources(), R$color.hub_pill_disabled_fill, getContext().getTheme())));
    }

    public final void setPrimaryButtonColor(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.tmpsubactsPrimary.setButtonProperties(cta);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSecondaryButtonColor(int color) {
        this.tmpsubactsSecondary.setTextColor(ContextCompat.getColor(getContext(), color));
        Drawable[] compoundDrawables = this.tmpsubactsSecondary.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "tmpsubactsSecondary.compoundDrawables");
        int length = compoundDrawables.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = compoundDrawables[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(getContext(), color), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSecondaryButtonColor(String colorString) {
        int color;
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            color = Color.parseColor(colorString);
        } catch (Exception unused) {
            color = ContextCompat.getColor(getContext(), R$color.black);
        }
        this.tmpsubactsSecondary.setTextColor(color);
        Drawable[] compoundDrawables = this.tmpsubactsSecondary.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "tmpsubactsSecondary.compoundDrawables");
        int length = compoundDrawables.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = compoundDrawables[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setSecondaryButtonColor(CTA cta) {
        String disabledColorHex;
        Intrinsics.checkNotNullParameter(cta, "cta");
        TextView textView = this.tmpsubactsSecondary;
        if (cta.getEnabled()) {
            disabledColorHex = cta.getDefaultColorHex();
        } else {
            disabledColorHex = cta.getDisabledColorHex();
        }
        int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(textView.getContext(), disabledColorHex, R$color.black);
        textView.setTextColor(iComputeEffectiveColor);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "compoundDrawables");
        int length = compoundDrawables.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = compoundDrawables[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(iComputeEffectiveColor, PorterDuff.Mode.SRC_IN));
            }
        }
    }
}
