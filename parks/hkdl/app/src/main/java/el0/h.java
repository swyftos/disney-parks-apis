package el0;

import android.app.Activity;
import android.content.Context;
import com.google.common.util.concurrent.v;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class h implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {
    private static final v<Map<String, String>> c;
    public static final Future<Map<String, String>> d;
    private MethodChannel a;
    private Activity b;

    static {
        v<Map<String, String>> vVarF = v.F();
        c = vVarF;
        d = vVarF;
    }

    private void a(Context context, BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.io/integration_test");
        this.a = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.b = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        a(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.b = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.a.setMethodCallHandler(null);
        this.a = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "captureScreenshot":
                if (g.l()) {
                    try {
                        result.success(g.h());
                    } catch (IOException e) {
                        result.error("Could not capture screenshot", "UiAutomation failed", e);
                        return;
                    }
                    break;
                } else {
                    Activity activity = this.b;
                    if (activity != null) {
                        g.g(activity, this.a, result);
                    } else {
                        result.error("Could not capture screenshot", "Activity not initialized", null);
                    }
                    break;
                }
                break;
            case "convertFlutterSurfaceToImage":
                Activity activity2 = this.b;
                if (activity2 == null) {
                    result.error("Could not convert to image", "Activity not initialized", null);
                    break;
                } else {
                    g.i(activity2);
                    result.success(null);
                    break;
                }
                break;
            case "revertFlutterImage":
                Activity activity3 = this.b;
                if (activity3 == null) {
                    result.error("Could not revert Flutter image", "Activity not initialized", null);
                    break;
                } else {
                    g.m(activity3);
                    result.success(null);
                    break;
                }
                break;
            case "allTestsFinished":
                c.B((Map) methodCall.argument("results"));
                result.success(null);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.b = activityPluginBinding.getActivity();
    }
}
