package com.disney.wdpro.ma.support.core.extensions;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CheckBox;
import c80.a;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"applyDisneyStyle", MMEConstants.EMPTY, "Landroid/widget/CheckBox;", "sizeInDP", MMEConstants.EMPTY, "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class CheckboxExtensionsKt {
    public static final void applyDisneyStyle(CheckBox checkBox, float f) {
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        Context context = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable aVar = new a(context, R.font.peptasia, R.string.icon_selected_solid_checkbox, f, Integer.valueOf(R.color.ma_checkbox_selected_color));
        Context context2 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable aVar2 = new a(context2, R.font.peptasia, R.string.icon_empty_checkbox, f, Integer.valueOf(R.color.ma_checkbox_unselected_color));
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(androidx.core.content.a.getColor(checkBox.getContext(), R.color.ma_checkbox_disabled_fill_color));
        Context context3 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, new a(context3, R.font.peptasia, R.string.icon_selected_disabled, f, Integer.valueOf(R.color.ma_checkbox_disabled_border_color))});
        Context context4 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{colorDrawable, new a(context4, R.font.peptasia, R.string.icon_empty_checkbox, f, Integer.valueOf(R.color.ma_checkbox_disabled_border_color))});
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, aVar);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, -16842912}, aVar2);
        stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, layerDrawable);
        stateListDrawable.addState(new int[]{-16842910, -16842912}, layerDrawable2);
        int i = (int) f;
        stateListDrawable.setBounds(new Rect(0, 0, i, i));
        checkBox.setButtonDrawable(stateListDrawable);
    }
}
