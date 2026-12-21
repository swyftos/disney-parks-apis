package com.swmansion.rnscreens;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.google.firebase.messaging.Constants;
import com.swmansion.rnscreens.utils.PaddingBundle;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigShadowNode;", "Lcom/facebook/react/uimanager/LayoutShadowNode;", TCEventPropertiesNames.TCE_CONTEXT, "Lcom/facebook/react/bridge/ReactContext;", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "paddingStart", "", "getPaddingStart", "()F", "setPaddingStart", "(F)V", "paddingEnd", "getPaddingEnd", "setPaddingEnd", "height", "getHeight", "setHeight", "setLocalData", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenStackHeaderConfigShadowNode extends LayoutShadowNode {

    @NotNull
    private ReactContext context;
    private float height;
    private float paddingEnd;
    private float paddingStart;

    public ScreenStackHeaderConfigShadowNode(@NotNull ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, TCEventPropertiesNames.TCE_CONTEXT);
        this.context = reactContext;
    }

    public final float getPaddingStart() {
        return this.paddingStart;
    }

    public final void setPaddingStart(float f) {
        this.paddingStart = f;
    }

    public final float getPaddingEnd() {
        return this.paddingEnd;
    }

    public final void setPaddingEnd(float f) {
        this.paddingEnd = f;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public void setLocalData(@Nullable Object data) {
        if (data instanceof PaddingBundle) {
            PaddingBundle paddingBundle = (PaddingBundle) data;
            this.paddingStart = paddingBundle.getPaddingStart();
            this.paddingEnd = paddingBundle.getPaddingEnd();
            this.height = paddingBundle.getHeight();
            setPadding(4, this.paddingStart);
            setPadding(5, this.paddingEnd);
            setPosition(1, -this.height);
            return;
        }
        super/*com.facebook.react.uimanager.ReactShadowNodeImpl*/.setLocalData(data);
    }
}
