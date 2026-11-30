package io.flutter.embedding.engine.plugins.lifecycle;

import androidx.lifecycle.u;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class FlutterLifecycleAdapter {
    public static u getActivityLifecycle(ActivityPluginBinding activityPluginBinding) {
        return ((HiddenLifecycleReference) activityPluginBinding.getLifecycle()).getLifecycle();
    }
}
