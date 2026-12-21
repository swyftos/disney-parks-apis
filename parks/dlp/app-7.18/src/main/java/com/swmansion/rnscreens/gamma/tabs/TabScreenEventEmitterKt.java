package com.swmansion.rnscreens.gamma.tabs;

import com.swmansion.rnscreens.utils.RNSLog;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"logEventDispatch", "", "viewTag", "", "eventName", "", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TabScreenEventEmitterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEventDispatch(int i, String str) {
        RNSLog.INSTANCE.d(TabScreenEventEmitter.TAG, "TabScreen [" + i + "] emits event: " + str);
    }
}
