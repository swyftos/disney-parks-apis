package wk0;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class e implements MethodChannel.MethodCallHandler {
    private final a a;

    e(a aVar) {
        this.a = aVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("check".equals(methodCall.method)) {
            result.success(this.a.d());
        } else {
            result.notImplemented();
        }
    }
}
