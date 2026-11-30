package io.flutter.embedding.engine.plugins.lifecycle;

import androidx.lifecycle.u;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* JADX INFO: loaded from: classes31.dex */
public class FlutterLifecycleAdapter {
    public static u getActivityLifecycle(ActivityPluginBinding activityPluginBinding) {
        return ((HiddenLifecycleReference) activityPluginBinding.getLifecycle()).getLifecycle();
    }
}
