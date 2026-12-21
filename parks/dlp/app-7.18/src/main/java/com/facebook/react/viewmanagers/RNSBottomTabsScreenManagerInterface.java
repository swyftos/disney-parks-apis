package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public interface RNSBottomTabsScreenManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBadgeValue(T t, @Nullable String str);

    void setBottomScrollEdgeEffect(T t, @Nullable String str);

    void setDrawableIconResourceName(T t, @Nullable String str);

    void setIconImageSource(T t, @Nullable ReadableMap readableMap);

    void setIconSfSymbolName(T t, @Nullable String str);

    void setIconType(T t, @Nullable String str);

    void setImageIconResource(T t, @Nullable ReadableMap readableMap);

    void setIsFocused(T t, boolean z);

    void setLeftScrollEdgeEffect(T t, @Nullable String str);

    void setOrientation(T t, @Nullable String str);

    void setOverrideScrollViewContentInsetAdjustmentBehavior(T t, boolean z);

    void setRightScrollEdgeEffect(T t, @Nullable String str);

    void setScrollEdgeAppearance(T t, Dynamic dynamic);

    void setSelectedIconImageSource(T t, @Nullable ReadableMap readableMap);

    void setSelectedIconSfSymbolName(T t, @Nullable String str);

    void setSpecialEffects(T t, @Nullable ReadableMap readableMap);

    void setStandardAppearance(T t, Dynamic dynamic);

    void setSystemItem(T t, @Nullable String str);

    void setTabBarItemBadgeBackgroundColor(T t, @Nullable Integer num);

    void setTabBarItemBadgeTextColor(T t, @Nullable Integer num);

    void setTabKey(T t, @Nullable String str);

    void setTitle(T t, @Nullable String str);

    void setTopScrollEdgeEffect(T t, @Nullable String str);
}
