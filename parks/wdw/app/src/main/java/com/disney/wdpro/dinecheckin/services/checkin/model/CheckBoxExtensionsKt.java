package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CheckBox;
import com.disney.wdpro.dine.ui.R;
import h80.f;
import h80.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r80.a;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"applyDisneyStyle", "", "Landroid/widget/CheckBox;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckBoxExtensionsKt {
    public static final void applyDisneyStyle(@NotNull CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        Context context = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable aVar = new a(context, f.peptasia, l.icon_selected_solid_checkbox, 24.0f, Integer.valueOf(R.color.ma_checkbox_selected_color));
        Context context2 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable aVar2 = new a(context2, f.peptasia, l.icon_empty_checkbox, 24.0f, Integer.valueOf(R.color.ma_checkbox_unselected_color));
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(androidx.core.content.a.getColor(checkBox.getContext(), R.color.ma_checkbox_disabled_fill_color));
        Context context3 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, new a(context3, f.peptasia, l.icon_selected_disabled, 24.0f, Integer.valueOf(R.color.ma_checkbox_disabled_border_color))});
        Context context4 = checkBox.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{colorDrawable, new a(context4, f.peptasia, l.icon_empty_checkbox, 24.0f, Integer.valueOf(R.color.ma_checkbox_disabled_border_color))});
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, aVar);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled, -16842912}, aVar2);
        stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, layerDrawable);
        stateListDrawable.addState(new int[]{-16842910, -16842912}, layerDrawable2);
        int i = (int) 24.0f;
        stateListDrawable.setBounds(new Rect(0, 0, i, i));
        checkBox.setButtonDrawable(stateListDrawable);
    }
}
