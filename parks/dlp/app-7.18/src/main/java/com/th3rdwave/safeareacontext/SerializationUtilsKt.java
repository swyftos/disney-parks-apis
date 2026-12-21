package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n\u001a\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, d2 = {"edgeInsetsToJsMap", "Lcom/facebook/react/bridge/WritableMap;", "insets", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "edgeInsetsToJavaMap", "", "", "", "rectToJsMap", "rect", "Lcom/th3rdwave/safeareacontext/Rect;", "rectToJavaMap", "react-native-safe-area-context_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SerializationUtilsKt {
    @NotNull
    public static final WritableMap edgeInsetsToJsMap(@NotNull EdgeInsets edgeInsets) {
        Intrinsics.checkNotNullParameter(edgeInsets, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", PixelUtil.toDIPFromPixel(edgeInsets.getTop()));
        writableMapCreateMap.putDouble("right", PixelUtil.toDIPFromPixel(edgeInsets.getRight()));
        writableMapCreateMap.putDouble("bottom", PixelUtil.toDIPFromPixel(edgeInsets.getBottom()));
        writableMapCreateMap.putDouble("left", PixelUtil.toDIPFromPixel(edgeInsets.getLeft()));
        Intrinsics.checkNotNull(writableMapCreateMap);
        return writableMapCreateMap;
    }

    @NotNull
    public static final Map<String, Float> edgeInsetsToJavaMap(@NotNull EdgeInsets edgeInsets) {
        Intrinsics.checkNotNullParameter(edgeInsets, "insets");
        return MapsKt.mapOf(TuplesKt.to("top", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getTop()))), TuplesKt.to("right", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getRight()))), TuplesKt.to("bottom", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getBottom()))), TuplesKt.to("left", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getLeft()))));
    }

    @NotNull
    public static final WritableMap rectToJsMap(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(rect.getX()));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(rect.getY()));
        writableMapCreateMap.putDouble("width", PixelUtil.toDIPFromPixel(rect.getWidth()));
        writableMapCreateMap.putDouble("height", PixelUtil.toDIPFromPixel(rect.getHeight()));
        Intrinsics.checkNotNull(writableMapCreateMap);
        return writableMapCreateMap;
    }

    @NotNull
    public static final Map<String, Float> rectToJavaMap(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return MapsKt.mapOf(TuplesKt.to("x", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getX()))), TuplesKt.to("y", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getY()))), TuplesKt.to("width", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getWidth()))), TuplesKt.to("height", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getHeight()))));
    }
}
