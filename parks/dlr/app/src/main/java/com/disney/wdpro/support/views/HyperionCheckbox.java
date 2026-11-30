package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR.\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R.\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010$R.\u0010(\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010$R.\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010$R*\u0010.\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u000fR*\u0010>\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<\"\u0004\b@\u0010\u000f¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionCheckbox;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "enable", "", "d", "(Z)V", "f", "()V", "", "getAccessibilityDescription", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/views/f0;", "getIconData", "()Lcom/disney/wdpro/support/views/f0;", "Landroid/widget/TextView;", "getCheckboxTitle", "()Landroid/widget/TextView;", "setDefaults", "Lp70/e;", "binding", "Lp70/e;", Constants.VALUE, "selectedIconStyle", "Lcom/disney/wdpro/support/views/f0;", "getSelectedIconStyle", "setSelectedIconStyle", "(Lcom/disney/wdpro/support/views/f0;)V", "unselectedIconStyle", "getUnselectedIconStyle", "setUnselectedIconStyle", "disableSelectedIconStyle", "getDisableSelectedIconStyle", "setDisableSelectedIconStyle", "disableUnselectedIconStyle", "getDisableUnselectedIconStyle", "setDisableUnselectedIconStyle", CBSpecialEventsConstants.TITLE, "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/support/views/d0;", "checkedCheckboxListener", "Lcom/disney/wdpro/support/views/d0;", "getCheckedCheckboxListener", "()Lcom/disney/wdpro/support/views/d0;", "setCheckedCheckboxListener", "(Lcom/disney/wdpro/support/views/d0;)V", "Z", "getEnable", "()Z", "setEnable", "checked", "getChecked", "setChecked", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionCheckbox.kt\ncom/disney/wdpro/support/views/HyperionCheckbox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class HyperionCheckbox extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final p70.e binding;
    private boolean checked;

    @Nullable
    private d0 checkedCheckboxListener;

    @Nullable
    private IconStyle disableSelectedIconStyle;

    @Nullable
    private IconStyle disableUnselectedIconStyle;
    private boolean enable;

    @Nullable
    private IconStyle selectedIconStyle;

    @NotNull
    private String title;

    @Nullable
    private IconStyle unselectedIconStyle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionCheckbox(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        p70.e eVarC = p70.e.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(eVarC, "inflate(...)");
        this.binding = eVarC;
        this.title = "";
        this.enable = true;
        View.inflate(context, h70.i.hyperion_checkbox, this);
        f();
        setEnable(true);
    }

    private final void d(boolean enable) {
        this.binding.checkboxContainer.setClickable(false);
        if (enable) {
            this.binding.checkboxContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HyperionCheckbox.e(this.a, view);
                }
            });
        } else {
            this.binding.checkboxContainer.setOnClickListener(null);
            this.binding.checkboxContainer.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(HyperionCheckbox hyperionCheckbox, View view) {
        hyperionCheckbox.setChecked(!hyperionCheckbox.checked);
        d0 d0Var = hyperionCheckbox.checkedCheckboxListener;
        if (d0Var != null) {
            d0Var.a(hyperionCheckbox.checked);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    private final void f() {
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
            this.binding.checkboxContainer.setContentDescription(accessibility + SpecialEventCommerceConstants.WHITESPACE + getAccessibilityDescription());
        }
        if (iconData == null || (iconId = iconData.getIconId()) == null) {
            return;
        }
        this.binding.checkboxIcon.setText(iconId);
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

    @NotNull
    public final TextView getCheckboxTitle() {
        TextView textView = this.binding.checkboxTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "checkboxTitle");
        return textView;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    @Nullable
    public final d0 getCheckedCheckboxListener() {
        return this.checkedCheckboxListener;
    }

    @Nullable
    public final IconStyle getDisableSelectedIconStyle() {
        return this.disableSelectedIconStyle;
    }

    @Nullable
    public final IconStyle getDisableUnselectedIconStyle() {
        return this.disableUnselectedIconStyle;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final IconStyle getSelectedIconStyle() {
        return this.selectedIconStyle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final IconStyle getUnselectedIconStyle() {
        return this.unselectedIconStyle;
    }

    public final void setChecked(boolean z) {
        this.checked = z;
        d0 d0Var = this.checkedCheckboxListener;
        if (d0Var != null) {
            d0Var.a(z);
        }
        f();
    }

    public final void setCheckedCheckboxListener(@Nullable d0 d0Var) {
        this.checkedCheckboxListener = d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setDefaults() {
        String string = getContext().getString(h70.l.icon_selected_solid_checkbox);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setSelectedIconStyle(new IconStyle(string, Integer.valueOf(getContext().getColor(h70.c.hyperion_green_700)), getContext().getString(h70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(h70.c.white)), ""));
        String string2 = getContext().getString(h70.l.icon_empty_checkbox);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setUnselectedIconStyle(new IconStyle(string2, Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_600)), getContext().getString(h70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_100)), ""));
        String string3 = getContext().getString(h70.l.icon_selected_disabled);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        setDisableSelectedIconStyle(new IconStyle(string3, Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_400)), getContext().getString(h70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_100)), ""));
        String string4 = getContext().getString(h70.l.icon_empty_checkbox);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        setDisableUnselectedIconStyle(new IconStyle(string4, Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_400)), getContext().getString(h70.l.icon_checkbox_backplate), Integer.valueOf(getContext().getColor(h70.c.hyperion_cool_gray_100)), ""));
    }

    public final void setDisableSelectedIconStyle(@Nullable IconStyle iconStyle) {
        this.disableSelectedIconStyle = iconStyle;
        f();
    }

    public final void setDisableUnselectedIconStyle(@Nullable IconStyle iconStyle) {
        this.disableUnselectedIconStyle = iconStyle;
        f();
    }

    public final void setEnable(boolean z) {
        this.enable = z;
        f();
        d(z);
    }

    public final void setSelectedIconStyle(@Nullable IconStyle iconStyle) {
        this.selectedIconStyle = iconStyle;
        f();
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, Constants.VALUE);
        this.title = str;
        this.binding.checkboxTitle.setText(str);
    }

    public final void setUnselectedIconStyle(@Nullable IconStyle iconStyle) {
        this.unselectedIconStyle = iconStyle;
        f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionCheckbox(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
