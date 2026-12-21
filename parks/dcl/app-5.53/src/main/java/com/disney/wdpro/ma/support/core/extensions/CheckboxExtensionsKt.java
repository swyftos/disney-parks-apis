package com.disney.wdpro.ma.support.core.extensions;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CheckBox;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.support.core.R$color;
import com.disney.wdpro.ma.support.core.R$font;
import com.disney.wdpro.ma.support.core.R$string;
import com.disney.wdpro.support.drawable.FontDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckboxExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"applyDisneyStyle", "", "Landroid/widget/CheckBox;", "sizeInDP", "", "ma-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CheckboxExtensionsKt {
    public static final void applyDisneyStyle(CheckBox checkBox, float f) {
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        Context context = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Drawable fontDrawable = new FontDrawable(context, R$font.peptasia, R$string.icon_selected_solid_checkbox, f, Integer.valueOf(R$color.ma_checkbox_selected_color));
        Context context2 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        Drawable fontDrawable2 = new FontDrawable(context2, R$font.peptasia, R$string.icon_empty_checkbox, f, Integer.valueOf(R$color.ma_checkbox_unselected_color));
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(ContextCompat.getColor(checkBox.getContext(), R$color.ma_checkbox_disabled_fill_color));
        Context context3 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, new FontDrawable(context3, R$font.peptasia, R$string.icon_selected_disabled, f, Integer.valueOf(R$color.ma_checkbox_disabled_border_color))});
        Context context4 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{colorDrawable, new FontDrawable(context4, R$font.peptasia, R$string.icon_empty_checkbox, f, Integer.valueOf(R$color.ma_checkbox_disabled_border_color))});
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled, R.attr.state_checked}, fontDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_enabled, -16842912}, fontDrawable2);
        stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, layerDrawable);
        stateListDrawable.addState(new int[]{-16842910, -16842912}, layerDrawable2);
        int i = (int) f;
        stateListDrawable.setBounds(new Rect(0, 0, i, i));
        checkBox.setButtonDrawable(stateListDrawable);
    }
}
