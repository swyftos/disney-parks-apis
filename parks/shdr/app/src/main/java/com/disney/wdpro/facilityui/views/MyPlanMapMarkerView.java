package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.disney.wdpro.facilityui.databinding.MyplanMapMarkerLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/views/MyPlanMapMarkerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindingView", "Lcom/disney/wdpro/facilityui/databinding/MyplanMapMarkerLayoutBinding;", "setIndex", "", "indexStr", "", "getBitmapDescriptor", "Lcom/baidu/mapapi/map/BitmapDescriptor;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanMapMarkerView extends FrameLayout {
    private MyplanMapMarkerLayoutBinding bindingView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyPlanMapMarkerView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyPlanMapMarkerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanMapMarkerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MyplanMapMarkerLayoutBinding myplanMapMarkerLayoutBindingInflate = MyplanMapMarkerLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(myplanMapMarkerLayoutBindingInflate, "inflate(...)");
        this.bindingView = myplanMapMarkerLayoutBindingInflate;
    }

    public final BitmapDescriptor getBitmapDescriptor() {
        invalidate();
        BitmapDescriptor bitmapDescriptorFromView = BitmapDescriptorFactory.fromView(this);
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromView, "fromView(...)");
        return bitmapDescriptorFromView;
    }

    public final void setIndex(String indexStr) {
        if (indexStr == null || indexStr.length() == 0) {
            return;
        }
        this.bindingView.contentTv.setText(indexStr);
    }
}
