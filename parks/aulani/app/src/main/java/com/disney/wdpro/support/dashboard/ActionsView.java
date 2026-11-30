package com.disney.wdpro.support.dashboard;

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
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.views.HyperionColor;
import com.disney.wdpro.support.views.SecondaryButtonStyle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionsView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J8\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\fH\u0016J\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eJ\u001c\u0010\u001b\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\u00132\b\b\u0003\u0010\u001d\u001a\u00020\u0013H\u0007J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eJ\u0010\u0010\u001e\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 J$\u0010!\u001a\u00020\b2\b\b\u0001\u0010\"\u001a\u00020\u00132\b\b\u0001\u0010#\u001a\u00020\u00132\b\b\u0001\u0010$\u001a\u00020\u0013J \u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0004¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/dashboard/ActionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "applySecondaryButtonStyle", "", TtmlNode.TAG_STYLE, "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "checkSetCtaColors", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "hasUserColors", "cta", "layoutResId", "", "setActions", "dataModelPrimary", "dataModelSecondary", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "primaryAccessibility", "secondaryAccessibility", "setPrimaryButtonColor", TtmlNode.ATTR_TTS_COLOR, "activeColor", "setSecondaryButtonColor", "colorString", "", "setSecondaryButtonFilled", "defaultColor", "textColor", "onPressedColor", "setupAction", "vw", "Landroid/widget/TextView;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ActionsView extends ConstraintLayout {
    public Map<Integer, View> _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void setPrimaryButtonColor(int i) {
        setPrimaryButtonColor$default(this, i, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        LayoutInflater.from(context).inflate(layoutResId(), (ViewGroup) this, true);
    }

    public /* synthetic */ ActionsView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public int layoutResId() {
        return R.layout.template_sub_actions;
    }

    protected final void setupAction(TextView vw, final CTA cta, final ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(vw, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        vw.setVisibility(0);
        vw.setText(cta.getText().getText());
        vw.setEnabled(cta.getEnabled());
        int i = vw instanceof Button ? R.string.accessibility_dashboard_no_button_text : R.string.accessibility_dashboard_button;
        String[] strArr = new String[2];
        Context context = getContext();
        String accessibilityText = cta.getText().getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = cta.getText().getText();
        }
        strArr[0] = context.getString(i, accessibilityText);
        strArr[1] = cta.getAccessibleHint();
        vw.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        vw.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.ActionsView.setupAction.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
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

    public void setActions(CTA dataModelPrimary, CTA dataModelSecondary, ActionHandler actionHandler, boolean primaryAccessibility, boolean secondaryAccessibility) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        if (dataModelPrimary != null) {
            AppCompatButton appCompatButton = (HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary);
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "tmpsubacts_primary");
            setupAction((TextView) appCompatButton, dataModelPrimary, actionHandler);
            if (primaryAccessibility) {
                ((HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary)).setImportantForAccessibility(2);
            }
            if (dataModelSecondary != null) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary);
                Intrinsics.checkNotNullExpressionValue(textView, "tmpsubacts_secondary");
                setupAction(textView, dataModelSecondary, actionHandler);
                if (secondaryAccessibility) {
                    ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setImportantForAccessibility(2);
                }
                ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.tmpsubacts_root);
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayoutFindViewById);
                constraintSet.clear(((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getId(), 1);
                constraintSet.connect(((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getId(), 2, 0, 2, 0);
                constraintSet.applyTo(constraintLayoutFindViewById);
                return;
            }
            ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setVisibility(8);
            return;
        }
        ((HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary)).setVisibility(8);
        if (dataModelSecondary != null) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary);
            Intrinsics.checkNotNullExpressionValue(textView2, "tmpsubacts_secondary");
            setupAction(textView2, dataModelSecondary, actionHandler);
            ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.tmpsubacts_root);
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(constraintLayoutFindViewById2);
            constraintSet2.clear(((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getId(), 2);
            constraintSet2.connect(((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getId(), 1, 0, 1);
            constraintSet2.applyTo(constraintLayoutFindViewById2);
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setVisibility(8);
    }

    public static /* synthetic */ void setPrimaryButtonColor$default(ActionsView actionsView, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPrimaryButtonColor");
        }
        if ((i3 & 2) != 0) {
            i2 = R.color.white;
        }
        actionsView.setPrimaryButtonColor(i, i2);
    }

    public final void setPrimaryButtonColor(int color, int activeColor) {
        HyperionButton hyperionButton = (HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary);
        if (hyperionButton != null) {
            hyperionButton.setCustomColors(new HyperionColor(ResourcesCompat.getColor(getResources(), android.R.color.transparent, getContext().getTheme()), ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), ResourcesCompat.getColor(getResources(), R.color.hub_pill_disabled_fill, getContext().getTheme())), new HyperionColor(ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), ResourcesCompat.getColor(getResources(), activeColor, getContext().getTheme()), ResourcesCompat.getColor(getResources(), R.color.hub_pill_disabled_text, getContext().getTheme())), new HyperionColor(ResourcesCompat.getColor(getResources(), color, getContext().getTheme()), 0, ResourcesCompat.getColor(getResources(), R.color.hub_pill_disabled_fill, getContext().getTheme())));
        }
    }

    public final void setPrimaryButtonColor(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        ((HyperionButton) _$_findCachedViewById(R.id.tmpsubacts_primary)).setButtonProperties(cta);
    }

    public final void setSecondaryButtonColor(int color) {
        ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setTextColor(ContextCompat.getColor(getContext(), color));
        Drawable[] compoundDrawables = ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "tmpsubacts_secondary.compoundDrawables");
        Drawable[] drawableArr = compoundDrawables;
        int length = drawableArr.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = drawableArr[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(getContext(), color), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setSecondaryButtonColor(String colorString) {
        int color;
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            color = Color.parseColor(colorString);
        } catch (Exception unused) {
            color = ContextCompat.getColor(getContext(), R.color.black);
        }
        ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setTextColor(color);
        Drawable[] compoundDrawables = ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "tmpsubacts_secondary.compoundDrawables");
        Drawable[] drawableArr = compoundDrawables;
        int length = drawableArr.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = drawableArr[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void setSecondaryButtonColor(CTA cta) {
        String disabledColorHex;
        Intrinsics.checkNotNullParameter(cta, "cta");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary);
        if (cta.getEnabled()) {
            disabledColorHex = cta.getDefaultColorHex();
        } else {
            disabledColorHex = cta.getDisabledColorHex();
        }
        int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(textView.getContext(), disabledColorHex, R.color.black);
        textView.setTextColor(iComputeEffectiveColor);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "compoundDrawables");
        Drawable[] drawableArr = compoundDrawables;
        int length = drawableArr.length;
        for (int i = 0; i < length; i++) {
            Drawable drawable = drawableArr[i];
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(iComputeEffectiveColor, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    private final boolean hasUserColors(CTA cta) {
        if (cta != null) {
            return (cta.getDefaultBackgroundColorHex() == null && cta.getDefaultBorderColorHex() == null && cta.getDefaultColorHex() == null && cta.getActiveBackgroundColorHex() == null && cta.getActiveBorderColorHex() == null && cta.getActiveColorHex() == null && cta.getDisabledBackgroundColorHex() == null && cta.getDisabledBorderColorHex() == null && cta.getDisabledColorHex() == null) ? false : true;
        }
        return false;
    }

    public final boolean checkSetCtaColors(CTA primaryCta, CTA secondaryCta) {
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

    public final void applySecondaryButtonStyle(SecondaryButtonStyle style) {
        if (style == SecondaryButtonStyle.regular || style == null) {
            ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setPaintFlags(1);
        } else {
            ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setPaintFlags(9);
        }
    }

    public final void setSecondaryButtonFilled(int defaultColor, int textColor, int onPressedColor) {
        ((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).setTextColor(ContextCompat.getColor(getContext(), textColor));
        Object obj = (TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary);
        PillButton pillButton = obj instanceof PillButton ? (PillButton) obj : null;
        if (pillButton != null) {
            if (((TextView) _$_findCachedViewById(R.id.tmpsubacts_secondary)).isEnabled()) {
                pillButton.setDefaultColor(ContextCompat.getColor(getContext(), textColor));
                pillButton.setBorderColor(ContextCompat.getColor(getContext(), defaultColor));
                pillButton.setFillColor(ContextCompat.getColor(getContext(), onPressedColor));
            } else {
                pillButton.setDefaultColor(ContextCompat.getColor(getContext(), R.color.hub_pill_disabled_text));
                pillButton.setBorderColor(ContextCompat.getColor(getContext(), R.color.hub_pill_disabled_fill));
                pillButton.setFillColor(ContextCompat.getColor(getContext(), R.color.hub_pill_disabled_fill));
            }
            pillButton.setBorderFillStyle();
        }
    }
}
