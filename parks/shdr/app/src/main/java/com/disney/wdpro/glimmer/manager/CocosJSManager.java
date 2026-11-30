package com.disney.wdpro.glimmer.manager;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.cocos.lib.JsbBridge;
import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CocosJSManager {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CocosJSManager with() {
            return new CocosJSManager(null);
        }
    }

    private CocosJSManager() {
    }

    public /* synthetic */ CocosJSManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerJSCallback$lambda$1(Map map, CoroutineScope coroutineScope, Lifecycle lifecycle, GlimmerListener glimmerListener, String arg0, String arg1) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        Intrinsics.checkNotNullParameter(arg1, "arg1");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                GlimmerAction glimmerAction = (GlimmerAction) entry.getValue();
                if (Intrinsics.areEqual(arg0, str)) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new CocosJSManager$registerJSCallback$1$1$1(lifecycle, glimmerAction, arg1, glimmerListener, null), 2, null);
                }
            }
        }
    }

    public final void registerJSCallback(final Map map, final GlimmerListener listener, final Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(LifecycleKt.getCoroutineScope(lifecycle).getCoroutineContext()));
        JsbBridge.setCallback(new JsbBridge.ICallback() { // from class: com.disney.wdpro.glimmer.manager.CocosJSManager$$ExternalSyntheticLambda0
            @Override // com.cocos.lib.JsbBridge.ICallback
            public final void onScript(String str, String str2) {
                CocosJSManager.registerJSCallback$lambda$1(map, CoroutineScope, lifecycle, listener, str, str2);
            }
        });
    }

    public final void sendToScript(String arg0, Object model) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        Intrinsics.checkNotNullParameter(model, "model");
        JsbBridge.sendToScript(arg0, new Gson().toJson(model));
    }

    public final void sendToScript(String arg0, String str) {
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        Intrinsics.checkNotNullParameter(str, "str");
        JsbBridge.sendToScript(arg0, str);
    }

    public final void unregisterJSCallback() {
        JsbBridge.setCallback(null);
    }
}
