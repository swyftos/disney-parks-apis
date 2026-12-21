package com.cisa;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00050\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001b\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00172\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/cisa/BridgeUtilities;", "", "<init>", "()V", "fromJSValue", "E", "", LiveUpdateRequest.TYPE, "Ljava/lang/Class;", "ordinal", "", "(Ljava/lang/Class;I)Ljava/lang/Enum;", "toJSValue", "javaValue", "sendEvent", "", "reactContext", "Lcom/facebook/react/bridge/ReactContext;", "eventName", "", "data", "Lcom/facebook/react/bridge/WritableMap;", "toLockIdsArray", "", "readableArray", "Lcom/facebook/react/bridge/ReadableArray;", "(Lcom/facebook/react/bridge/ReadableArray;)[Ljava/lang/String;", "dlp-mobile_react-native-cisa_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BridgeUtilities {

    @NotNull
    public static final BridgeUtilities INSTANCE = new BridgeUtilities();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BridgeUtilities() {
    }

    @Nullable
    public final <E extends Enum<E>> E fromJSValue(@NotNull Class<E> type, int ordinal) {
        Intrinsics.checkNotNullParameter(type, LiveUpdateRequest.TYPE);
        try {
            E[] enumConstants = type.getEnumConstants();
            if (enumConstants != null) {
                return enumConstants[ordinal];
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @NotNull
    public final Object toJSValue(@NotNull Object javaValue) {
        Intrinsics.checkNotNullParameter(javaValue, "javaValue");
        return javaValue instanceof Enum ? Integer.valueOf(((Enum) javaValue).ordinal()) : javaValue;
    }

    public final void sendEvent(@NotNull ReactContext reactContext, @NotNull String eventName, @Nullable WritableMap data) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class).emit(eventName, data);
    }

    @NotNull
    public final String[] toLockIdsArray(@NotNull ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(readableArray, "readableArray");
        String[] strArr = new String[readableArray.size()];
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            if (WhenMappings.$EnumSwitchMapping$0[readableArray.getType(i).ordinal()] == 1) {
                strArr[i] = readableArray.getString(i);
            }
        }
        return strArr;
    }
}
