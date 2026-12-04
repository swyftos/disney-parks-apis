package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface;
import com.swmansion.rnscreens.events.HeaderAttachedEvent;
import com.swmansion.rnscreens.events.HeaderDetachedEvent;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.Map;
import javax.annotation.Nonnull;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@ReactModule(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\\B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00122\b\b\u0001\u0010\u001a\u001a\u00020\u0002H\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0018\u0010#\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0014J\u001a\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\tH\u0017J\u001a\u0010*\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\tH\u0017J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0017H\u0017J\u001a\u0010.\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\tH\u0017J\u001f\u00100\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0002\u00102J\u001f\u00103\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0002\u00102J\u0018\u00105\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u00106\u001a\u00020%H\u0017J\u0018\u00107\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u00108\u001a\u00020%H\u0017J\u0018\u00109\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010:\u001a\u00020%H\u0017J\u001f\u0010;\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0002\u00102J\u0018\u0010=\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010>\u001a\u00020%H\u0017J\u0018\u0010?\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010@\u001a\u00020%H\u0017J\u0018\u0010A\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010B\u001a\u00020%H\u0017J\u001a\u0010C\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\tH\u0017J\u0014\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190FH\u0016J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\u0010\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\tH\u0002J\u001c\u0010J\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010L\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010M\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020\u0017H\u0016J\u001a\u0010N\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020%H\u0016J\u001a\u0010O\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020%H\u0016J\u001c\u0010P\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010Q\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020\u0017H\u0016J\u001c\u0010R\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J!\u0010S\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u00102J\u001a\u0010T\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020%H\u0016J!\u0010U\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u00102J\u001a\u0010V\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u00020%H\u0016J\u001c\u0010W\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010X\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010Y\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010ZH\u0016J\u001c\u0010[\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010K\u001a\u0004\u0018\u00010ZH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;", "Lcom/facebook/react/viewmanagers/RNSScreenStackHeaderConfigManagerInterface;", "<init>", "()V", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getName", "", "createViewInstance", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "createShadowNodeInstance", "Lcom/facebook/react/uimanager/LayoutShadowNode;", TCEventPropertiesNames.TCE_CONTEXT, "Lcom/facebook/react/bridge/ReactApplicationContext;", "addView", "", "parent", "child", "Landroid/view/View;", "index", "", "updateState", "", "view", "props", "Lcom/facebook/react/uimanager/ReactStylesDiffMap;", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "onDropViewInstance", "removeAllViews", "removeViewAt", "getChildCount", "getChildAt", "needsCustomLayoutForChildren", "", "onAfterUpdateTransaction", "setTitle", "config", "title", "setTitleFontFamily", "titleFontFamily", "setTitleFontSize", "titleFontSize", "setTitleFontWeight", "titleFontWeight", "setTitleColor", "titleColor", "(Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;Ljava/lang/Integer;)V", "setBackgroundColor", "backgroundColor", "setHideShadow", "hideShadow", "setHideBackButton", "hideBackButton", "setTopInsetEnabled", "topInsetEnabled", "setColor", "color", "setHidden", "hidden", "setTranslucent", "translucent", "setBackButtonInCustomView", "backButtonInCustomView", "setDirection", "direction", "getExportedCustomDirectEventTypeConstants", "", "getDelegate", "logNotAvailable", "propName", "setBackTitle", "value", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "setHeaderLeftBarButtonItems", "Lcom/facebook/react/bridge/ReadableArray;", "setHeaderRightBarButtonItems", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<ScreenStackHeaderConfig> implements RNSScreenStackHeaderConfigManagerInterface<ScreenStackHeaderConfig> {

    @NotNull
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";

    @NotNull
    private final ViewManagerDelegate<ScreenStackHeaderConfig> delegate = new RNSScreenStackHeaderConfigManagerDelegate(this);

    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public ScreenStackHeaderConfig createViewInstance(@NotNull ThemedReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return new ScreenStackHeaderConfig(reactContext);
    }

    @NotNull
    /* JADX INFO: renamed from: createShadowNodeInstance, reason: merged with bridge method [inline-methods] */
    public LayoutShadowNode m514createShadowNodeInstance(@NotNull ReactApplicationContext context) {
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        return new ScreenStackHeaderConfigShadowNode(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.JSApplicationCausedNativeException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.JSApplicationIllegalArgumentException */
    public void addView(@NotNull ScreenStackHeaderConfig parent, @NotNull View child, int index) throws JSApplicationIllegalArgumentException, JSApplicationCausedNativeException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (!(child instanceof ScreenStackHeaderSubview)) {
            throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
        }
        parent.addConfigSubview((ScreenStackHeaderSubview) child, index);
    }

    @Nullable
    public Object updateState(@NotNull ScreenStackHeaderConfig view, @Nullable ReactStylesDiffMap props, @Nullable StateWrapper stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setStateWrapper(stateWrapper);
        return super/*com.facebook.react.uimanager.ViewManager*/.updateState(view, props, stateWrapper);
    }

    public void onDropViewInstance(@Nonnull @NotNull ScreenStackHeaderConfig view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.destroy();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.JSApplicationIllegalArgumentException */
    public void removeAllViews(@NotNull ScreenStackHeaderConfig parent) throws JSApplicationIllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.removeAllConfigSubviews();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.JSApplicationIllegalArgumentException */
    public void removeViewAt(@NotNull ScreenStackHeaderConfig parent, int index) throws JSApplicationIllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.removeConfigSubview(index);
    }

    public int getChildCount(@NotNull ScreenStackHeaderConfig parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent.getConfigSubviewsCount();
    }

    @NotNull
    public View getChildAt(@NotNull ScreenStackHeaderConfig parent, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent.getConfigSubview(index);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.react.bridge.JSApplicationIllegalArgumentException */
    public void onAfterUpdateTransaction(@NotNull ScreenStackHeaderConfig parent) throws JSApplicationIllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super/*com.facebook.react.uimanager.BaseViewManager*/.onAfterUpdateTransaction(parent);
        parent.onUpdate();
    }

    @ReactProp(name = "title")
    public void setTitle(@NotNull ScreenStackHeaderConfig config, @Nullable String title) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitle(title);
    }

    @ReactProp(name = "titleFontFamily")
    public void setTitleFontFamily(@NotNull ScreenStackHeaderConfig config, @Nullable String titleFontFamily) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontFamily(titleFontFamily);
    }

    @ReactProp(name = "titleFontSize")
    public void setTitleFontSize(@NotNull ScreenStackHeaderConfig config, int titleFontSize) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontSize(titleFontSize);
    }

    @ReactProp(name = "titleFontWeight")
    public void setTitleFontWeight(@NotNull ScreenStackHeaderConfig config, @Nullable String titleFontWeight) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontWeight(titleFontWeight);
    }

    @ReactProp(customType = "Color", name = "titleColor")
    public void setTitleColor(@NotNull ScreenStackHeaderConfig config, @Nullable Integer titleColor) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    @ReactProp(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(@NotNull ScreenStackHeaderConfig config, @Nullable Integer backgroundColor) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setBackgroundColor(backgroundColor);
    }

    @ReactProp(name = "hideShadow")
    public void setHideShadow(@NotNull ScreenStackHeaderConfig config, boolean hideShadow) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHideShadow(hideShadow);
    }

    @ReactProp(name = "hideBackButton")
    public void setHideBackButton(@NotNull ScreenStackHeaderConfig config, boolean hideBackButton) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHideBackButton(hideBackButton);
    }

    @ReactProp(name = "topInsetEnabled")
    public void setTopInsetEnabled(@NotNull ScreenStackHeaderConfig config, boolean topInsetEnabled) {
        Intrinsics.checkNotNullParameter(config, "config");
        logNotAvailable("topInsetEnabled");
    }

    @ReactProp(customType = "Color", name = "color")
    public void setColor(@NotNull ScreenStackHeaderConfig config, @Nullable Integer color) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    @ReactProp(name = "hidden")
    public void setHidden(@NotNull ScreenStackHeaderConfig config, boolean hidden) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHidden(hidden);
    }

    @ReactProp(name = "translucent")
    public void setTranslucent(@NotNull ScreenStackHeaderConfig config, boolean translucent) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTranslucent(translucent);
    }

    @ReactProp(name = "backButtonInCustomView")
    public void setBackButtonInCustomView(@NotNull ScreenStackHeaderConfig config, boolean backButtonInCustomView) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    @ReactProp(name = "direction")
    public void setDirection(@NotNull ScreenStackHeaderConfig config, @Nullable String direction) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setDirection(direction);
    }

    @NotNull
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to(HeaderAttachedEvent.EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("registrationName", "onAttached")})), TuplesKt.to(HeaderDetachedEvent.EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("registrationName", "onDetached")}))});
    }

    @NotNull
    protected ViewManagerDelegate<ScreenStackHeaderConfig> getDelegate() {
        return this.delegate;
    }

    private final void logNotAvailable(String propName) {
        Log.w("[RNScreens]", propName + " prop is not available on Android");
    }

    public void setBackTitle(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("backTitle");
    }

    public void setBackTitleFontFamily(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("backTitleFontFamily");
    }

    public void setBackTitleFontSize(@Nullable ScreenStackHeaderConfig view, int value) {
        logNotAvailable("backTitleFontSize");
    }

    public void setBackTitleVisible(@Nullable ScreenStackHeaderConfig view, boolean value) {
        logNotAvailable("backTitleVisible");
    }

    public void setLargeTitle(@Nullable ScreenStackHeaderConfig view, boolean value) {
        logNotAvailable("largeTitle");
    }

    public void setLargeTitleFontFamily(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("largeTitleFontFamily");
    }

    public void setLargeTitleFontSize(@Nullable ScreenStackHeaderConfig view, int value) {
        logNotAvailable("largeTitleFontSize");
    }

    public void setLargeTitleFontWeight(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("largeTitleFontWeight");
    }

    public void setLargeTitleBackgroundColor(@Nullable ScreenStackHeaderConfig view, @Nullable Integer value) {
        logNotAvailable("largeTitleBackgroundColor");
    }

    public void setLargeTitleHideShadow(@Nullable ScreenStackHeaderConfig view, boolean value) {
        logNotAvailable("largeTitleHideShadow");
    }

    public void setLargeTitleColor(@Nullable ScreenStackHeaderConfig view, @Nullable Integer value) {
        logNotAvailable("largeTitleColor");
    }

    public void setDisableBackButtonMenu(@Nullable ScreenStackHeaderConfig view, boolean value) {
        logNotAvailable("disableBackButtonMenu");
    }

    public void setBackButtonDisplayMode(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("backButtonDisplayMode");
    }

    public void setBlurEffect(@Nullable ScreenStackHeaderConfig view, @Nullable String value) {
        logNotAvailable("blurEffect");
    }

    public void setHeaderLeftBarButtonItems(@Nullable ScreenStackHeaderConfig view, @Nullable ReadableArray value) {
        logNotAvailable("headerLeftBarButtonItems");
    }

    public void setHeaderRightBarButtonItems(@Nullable ScreenStackHeaderConfig view, @Nullable ReadableArray value) {
        logNotAvailable("headerRightBarButtonItems");
    }
}
