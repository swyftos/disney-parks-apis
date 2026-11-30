package com.disney.wdpro.flutter.commons.fragments;

import com.disney.wdpro.support.bottombar.l0;
import io.flutter.embedding.engine.FlutterEngine;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterTabFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterFragment;", "Lcom/disney/wdpro/support/bottombar/l0;", "<init>", "()V", "", "onTabReselected", "Lqk/a;", "resolveLifecyclePlugin", "()Lqk/a;", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseFlutterTabFragment extends BaseFlutterFragment implements l0 {

    @NotNull
    private static final String TAG = "BaseFlutterTabFragment";

    public void onTabReselected() {
        qk.a aVarResolveLifecyclePlugin = resolveLifecyclePlugin();
        if (aVarResolveLifecyclePlugin == null) {
            return;
        }
        aVarResolveLifecyclePlugin.b();
    }

    @Nullable
    protected qk.a resolveLifecyclePlugin() {
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine == null) {
            return null;
        }
        qk.a aVar = flutterEngine.getPlugins().get(qk.a.class);
        if (aVar instanceof qk.a) {
            return aVar;
        }
        return null;
    }
}
