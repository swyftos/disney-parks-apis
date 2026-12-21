package com.swmansion.rnscreens.safearea.paper;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.NativeViewHierarchyOptimizer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.firebase.messaging.Constants;
import com.swmansion.rnscreens.safearea.EdgeInsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0017R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/swmansion/rnscreens/safearea/paper/SafeAreaViewShadowNode;", "Lcom/facebook/react/uimanager/LayoutShadowNode;", "<init>", "()V", "localData", "Lcom/swmansion/rnscreens/safearea/paper/SafeAreaViewLocalData;", "margins", "", "needsUpdate", "", "updateInsets", "", "getEdgeValue", "", "edgeMode", "insetValue", "edgeValue", "onBeforeLayout", "nativeViewHierarchyOptimizer", "Lcom/facebook/react/uimanager/NativeViewHierarchyOptimizer;", "setLocalData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "setMargins", "index", "", "margin", "Lcom/facebook/react/bridge/Dynamic;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SafeAreaViewShadowNode extends LayoutShadowNode {

    @Nullable
    private SafeAreaViewLocalData localData;

    @NotNull
    private final float[] margins;
    private boolean needsUpdate;

    private final float getEdgeValue(boolean edgeMode, float insetValue, float edgeValue) {
        return edgeMode ? edgeValue + insetValue : edgeValue;
    }

    public SafeAreaViewShadowNode() {
        int[] iArr = ViewProps.PADDING_MARGIN_SPACING_TYPES;
        this.margins = new float[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            this.margins[i] = Float.NaN;
        }
    }

    private final void updateInsets() {
        SafeAreaViewLocalData safeAreaViewLocalData = this.localData;
        if (safeAreaViewLocalData == null) {
            return;
        }
        float f = this.margins[8];
        if (Float.isNaN(f)) {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        float f2 = f;
        float f3 = f2;
        float f4 = f3;
        float f5 = this.margins[7];
        if (!Float.isNaN(f5)) {
            f2 = f5;
            f4 = f2;
        }
        float f6 = this.margins[6];
        if (!Float.isNaN(f6)) {
            f = f6;
            f3 = f;
        }
        float f7 = this.margins[0];
        if (!Float.isNaN(f7)) {
            f = f7;
        }
        float f8 = this.margins[1];
        if (!Float.isNaN(f8)) {
            f2 = f8;
        }
        float f9 = this.margins[2];
        if (!Float.isNaN(f9)) {
            f3 = f9;
        }
        float f10 = this.margins[3];
        if (!Float.isNaN(f10)) {
            f4 = f10;
        }
        float pixelFromDIP = PixelUtil.toPixelFromDIP(f);
        float pixelFromDIP2 = PixelUtil.toPixelFromDIP(f2);
        float pixelFromDIP3 = PixelUtil.toPixelFromDIP(f3);
        float pixelFromDIP4 = PixelUtil.toPixelFromDIP(f4);
        SafeAreaViewEdges edges = safeAreaViewLocalData.getEdges();
        EdgeInsets insets = safeAreaViewLocalData.getInsets();
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.setMargin(0, getEdgeValue(edges.getLeft(), insets.getLeft(), pixelFromDIP));
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.setMargin(1, getEdgeValue(edges.getTop(), insets.getTop(), pixelFromDIP2));
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.setMargin(2, getEdgeValue(edges.getRight(), insets.getRight(), pixelFromDIP3));
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.setMargin(3, getEdgeValue(edges.getBottom(), insets.getBottom(), pixelFromDIP4));
    }

    public void onBeforeLayout(@NotNull NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        Intrinsics.checkNotNullParameter(nativeViewHierarchyOptimizer, "nativeViewHierarchyOptimizer");
        if (this.needsUpdate) {
            this.needsUpdate = false;
            updateInsets();
        }
    }

    public void setLocalData(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        if (data instanceof SafeAreaViewLocalData) {
            this.localData = (SafeAreaViewLocalData) data;
            this.needsUpdate = false;
            updateInsets();
        }
    }

    @ReactPropGroup(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int index, @NotNull Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.margins[ViewProps.PADDING_MARGIN_SPACING_TYPES[index]] = margin.getType() == ReadableType.Number ? (float) margin.asDouble() : Float.NaN;
        super.setMargins(index, margin);
        this.needsUpdate = true;
    }
}
