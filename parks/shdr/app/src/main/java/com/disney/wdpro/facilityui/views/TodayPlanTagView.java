package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.databinding.TodayPlanTagBinding;
import com.disney.wdpro.support.util.ColorUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u001e\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/views/TodayPlanTagView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/facilityui/databinding/TodayPlanTagBinding;", "tagTextView", "Landroid/widget/TextView;", "getTagTextView", "()Landroid/widget/TextView;", "setTagTextColor", "", "color", "", "setGradientBackground", "startColor", "endColor", "formatColorValue", "colorValue", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TodayPlanTagView extends FrameLayout {
    private TodayPlanTagBinding bindingView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TodayPlanTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TodayPlanTagBinding todayPlanTagBindingInflate = TodayPlanTagBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(todayPlanTagBindingInflate, "inflate(...)");
        this.bindingView = todayPlanTagBindingInflate;
    }

    private final String formatColorValue(String colorValue) {
        if (colorValue == null || colorValue.length() == 0 || !ColorUtil.INSTANCE.isValidColorFormat(colorValue) || colorValue.length() != 9) {
            if (ColorUtil.INSTANCE.isValidColorFormat(colorValue)) {
                return colorValue;
            }
            return null;
        }
        String strSubstring = colorValue.substring(1, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = colorValue.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return "#" + strSubstring2 + strSubstring;
    }

    public static /* synthetic */ void setGradientBackground$default(TodayPlanTagView todayPlanTagView, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        todayPlanTagView.setGradientBackground(str, str2);
    }

    public final TextView getTagTextView() {
        TextView todayPlanTagTv = this.bindingView.todayPlanTagTv;
        Intrinsics.checkNotNullExpressionValue(todayPlanTagTv, "todayPlanTagTv");
        return todayPlanTagTv;
    }

    public final void setGradientBackground(String startColor, String endColor) {
        ArrayList arrayList = new ArrayList();
        String colorValue = formatColorValue(startColor);
        if (colorValue != null) {
            arrayList.add(Integer.valueOf(Color.parseColor(colorValue)));
        }
        String colorValue2 = formatColorValue(endColor);
        if (colorValue2 != null) {
            arrayList.add(Integer.valueOf(Color.parseColor(colorValue2)));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int iIntValue = ((Number) CollectionsKt.first((List) arrayList)).intValue();
        int iIntValue2 = arrayList.size() > 1 ? ((Number) arrayList.get(1)).intValue() : iIntValue;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.today_tag_bg);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        Drawable drawable2 = layerDrawable.getDrawable(0);
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawable2).setColors(new int[]{iIntValue, iIntValue2});
        getTagTextView().setBackground(layerDrawable);
    }

    public final void setTagTextColor(String color) {
        String colorValue = formatColorValue(color);
        if (colorValue != null) {
            this.bindingView.todayPlanTagTv.setTextColor(Color.parseColor(colorValue));
        }
    }
}
