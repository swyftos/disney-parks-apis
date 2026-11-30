package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR.\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R.\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010$R.\u0010(\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010$R.\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010$R*\u0010.\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u000fR*\u0010>\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<\"\u0004\b@\u0010\u000f¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionCheckbox;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "enable", "", "f", "(Z)V", "k", "()V", "", "getAccessibilityDescription", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/views/e0;", "getIconData", "()Lcom/disney/wdpro/support/views/e0;", "Landroid/widget/TextView;", "getCheckboxTitle", "()Landroid/widget/TextView;", "setDefaults", "Lz70/d;", "binding", "Lz70/d;", Constants.VALUE, "selectedIconStyle", "Lcom/disney/wdpro/support/views/e0;", "getSelectedIconStyle", "setSelectedIconStyle", "(Lcom/disney/wdpro/support/views/e0;)V", "unselectedIconStyle", "getUnselectedIconStyle", "setUnselectedIconStyle", "disableSelectedIconStyle", "getDisableSelectedIconStyle", "setDisableSelectedIconStyle", "disableUnselectedIconStyle", "getDisableUnselectedIconStyle", "setDisableUnselectedIconStyle", "title", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/views/c0;", "checkedCheckboxListener", "Lcom/disney/wdpro/support/views/c0;", "getCheckedCheckboxListener", "()Lcom/disney/wdpro/support/views/c0;", "setCheckedCheckboxListener", "(Lcom/disney/wdpro/support/views/c0;)V", "Z", "getEnable", "()Z", "setEnable", "checked", "getChecked", "setChecked", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionCheckbox.kt\ncom/disney/wdpro/support/views/HyperionCheckbox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class HyperionCheckbox extends ConstraintLayout {
    private final z70.d binding;
    private boolean checked;
    private c0 checkedCheckboxListener;
    private IconStyle disableSelectedIconStyle;
    private IconStyle disableUnselectedIconStyle;
    private boolean enable;
    private IconStyle selectedIconStyle;
    private String title;
    private IconStyle unselectedIconStyle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionCheckbox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        z70.d dVarC = z70.d.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        this.binding = dVarC;
        this.title = "";
        this.enable = true;
        View.inflate(context, j70.i.hyperion_checkbox, this);
        k();
        setEnable(true);
    }

    private final void f(boolean enable) {
        this.binding.checkboxContainer.setClickable(false);
        if (enable) {
            this.binding.checkboxContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HyperionCheckbox.g(this.a, view);
                }
            });
        } else {
            this.binding.checkboxContainer.setOnClickListener(null);
            this.binding.checkboxContainer.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(HyperionCheckbox hyperionCheckbox, View view) {
        hyperionCheckbox.setChecked(!hyperionCheckbox.checked);
        c0 c0Var = hyperionCheckbox.checkedCheckboxListener;
        if (c0Var != null) {
            c0Var.a(hyperionCheckbox.checked);
        }
    }

    private final String getAccessibilityDescription() {
        StringBuilder sb = new StringBuilder();
        if (!this.enable) {
            sb.append("disabled ");
        }
        sb.append("button");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final IconStyle getIconData() {
        if (this.enable) {
            return this.checked ? this.selectedIconStyle : this.unselectedIconStyle;
        }
        return this.checked ? this.disableSelectedIconStyle : this.disableUnselectedIconStyle;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    private final void k() {
        String iconId;
        String accessibility;
        Integer textColor;
        String backgroundId;
        Unit unit;
        IconStyle iconData = getIconData();
        if (iconData == null || (backgroundId = iconData.getBackgroundId()) == null) {
            this.binding.checkboxBackgroundIcon.setVisibility(4);
        } else {
            this.binding.checkboxBackgroundIcon.setVisibility(0);
            this.binding.checkboxBackgroundIcon.setText(backgroundId);
            if (iconData.getBackgroundColor() != null) {
                this.binding.checkboxBackgroundIcon.setTextColor(iconData.getBackgroundColor().intValue());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.binding.checkboxBackgroundIcon.setVisibility(4);
            }
        }
        if (iconData != null && (textColor = iconData.getTextColor()) != null) {
            this.binding.checkboxIcon.setTextColor(textColor.intValue());
        }
        if (iconData != null && (accessibility = iconData.getAccessibility()) != null) {
            this.binding.checkboxContainer.setContentDescription(accessibility + " " + getAccessibilityDescription());
        }
        if (iconData == null || (iconId = iconData.getIconId()) == null) {
            return;
        }
        this.binding.checkboxIcon.setText(iconId);
    }

    public final TextView getCheckboxTitle() {
        TextView textView = this.binding.checkboxTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "checkboxTitle");
        return textView;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final c0 getCheckedCheckboxListener() {
        return this.checkedCheckboxListener;
    }

    public final IconStyle getDisableSelectedIconStyle() {
        return this.disableSelectedIconStyle;
    }

    public final IconStyle getDisableUnselectedIconStyle() {
        return this.disableUnselectedIconStyle;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final IconStyle getSelectedIconStyle() {
        return this.selectedIconStyle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final IconStyle getUnselectedIconStyle() {
        return this.unselectedIconStyle;
    }

    public final void setChecked(boolean z) {
        this.checked = z;
        c0 c0Var = this.checkedCheckboxListener;
        if (c0Var != null) {
            c0Var.a(z);
        }
        k();
    }

    public final void setCheckedCheckboxListener(c0 c0Var) {
        this.checkedCheckboxListener = c0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDefaults() {
        String string = getContext().getString(j70.l.icon_selected_solid_checkbox);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setSelectedIconStyle(new IconStyle(string, Integer.valueOf(getContext().getColor(j70.c.hyperion_green_700)), getContext().getString(j70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(j70.c.white)), ""));
        String string2 = getContext().getString(j70.l.icon_empty_checkbox);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setUnselectedIconStyle(new IconStyle(string2, Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_600)), getContext().getString(j70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_100)), ""));
        String string3 = getContext().getString(j70.l.icon_selected_disabled);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        setDisableSelectedIconStyle(new IconStyle(string3, Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_400)), getContext().getString(j70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_100)), ""));
        String string4 = getContext().getString(j70.l.icon_empty_checkbox);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        setDisableUnselectedIconStyle(new IconStyle(string4, Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_400)), getContext().getString(j70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(j70.c.hyperion_cool_gray_100)), ""));
    }

    public final void setDisableSelectedIconStyle(IconStyle iconStyle) {
        this.disableSelectedIconStyle = iconStyle;
        k();
    }

    public final void setDisableUnselectedIconStyle(IconStyle iconStyle) {
        this.disableUnselectedIconStyle = iconStyle;
        k();
    }

    public final void setEnable(boolean z) {
        this.enable = z;
        k();
        f(z);
    }

    public final void setSelectedIconStyle(IconStyle iconStyle) {
        this.selectedIconStyle = iconStyle;
        k();
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, Constants.VALUE);
        this.title = str;
        this.binding.checkboxTitle.setText(str);
    }

    public final void setUnselectedIconStyle(IconStyle iconStyle) {
        this.unselectedIconStyle = iconStyle;
        k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionCheckbox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
