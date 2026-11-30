package com.it_nomads.fluttersecurestorage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public class FlutterSecureStoragePlugin implements MethodChannel.MethodCallHandler, FlutterPlugin {
    private static final String TAG = "FlutterSecureStoragePlugin";
    private MethodChannel channel;
    private FlutterSecureStorage secureStorage;
    private HandlerThread workerThread;
    private Handler workerThreadHandler;

    public void initInstance(BinaryMessenger binaryMessenger, Context context) {
        try {
            this.secureStorage = new FlutterSecureStorage(context);
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.workerThread = handlerThread;
            handlerThread.start();
            this.workerThreadHandler = new Handler(this.workerThread.getLooper());
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.it_nomads.com/flutter_secure_storage");
            this.channel = methodChannel;
            methodChannel.setMethodCallHandler(this);
        } catch (Exception e) {
            Log.e(TAG, "Registration failed", e);
        }
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        initInstance(flutterPluginBinding.getBinaryMessenger(), flutterPluginBinding.getApplicationContext());
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        if (this.channel != null) {
            this.workerThread.quitSafely();
            this.workerThread = null;
            this.channel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            this.channel = null;
        }
        this.secureStorage = null;
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        this.workerThreadHandler.post(new MethodRunner(methodCall, new MethodResultWrapper(result)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getKeyFromCall(MethodCall methodCall) {
        return this.secureStorage.addPrefixToKey((String) ((Map) methodCall.arguments).get("key"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getValueFromCall(MethodCall methodCall) {
        return (String) ((Map) methodCall.arguments).get("value");
    }

    static class MethodResultWrapper implements MethodChannel.Result {
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final MethodChannel.Result methodResult;

        MethodResultWrapper(MethodChannel.Result result) {
            this.methodResult = result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$success$0(Object obj) {
            this.methodResult.success(obj);
        }

        public void success(final Object obj) {
            this.handler.post(new Runnable() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$success$0(obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$error$1(String str, String str2, Object obj) {
            this.methodResult.error(str, str2, obj);
        }

        public void error(final String str, final String str2, final Object obj) {
            this.handler.post(new Runnable() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$error$1(str, str2, obj);
                }
            });
        }

        public void notImplemented() {
            Handler handler = this.handler;
            final MethodChannel.Result result = this.methodResult;
            Objects.requireNonNull(result);
            handler.post(new Runnable() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin$MethodResultWrapper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.notImplemented();
                }
            });
        }
    }

    class MethodRunner implements Runnable {
        private final MethodCall call;
        private final MethodChannel.Result result;

        MethodRunner(MethodCall methodCall, MethodChannel.Result result) {
            this.call = methodCall;
            this.result = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            final FlutterSecureStorageConfig flutterSecureStorageConfig = new FlutterSecureStorageConfig((Map) ((Map) this.call.arguments).get("options"));
            FlutterSecureStoragePlugin.this.secureStorage.initialize(flutterSecureStorageConfig, new SecurePreferencesCallback<Void>() { // from class: com.it_nomads.fluttersecurestorage.FlutterSecureStoragePlugin.MethodRunner.1
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                public void onSuccess(Void r4) {
                    try {
                        String str = MethodRunner.this.call.method;
                        switch (str.hashCode()) {
                            case -1703690313:
                                if (str.equals("isDeviceSecure")) {
                                    MethodRunner.this.result.success(Boolean.valueOf(FlutterSecureStoragePlugin.this.secureStorage.isDeviceSecure()));
                                    return;
                                }
                                break;
                            case -1413382213:
                                if (str.equals("isBiometricAvailable")) {
                                    MethodRunner.this.result.success(Boolean.valueOf(FlutterSecureStoragePlugin.this.secureStorage.isBiometricAvailable()));
                                    return;
                                }
                                break;
                            case -1335458389:
                                if (str.equals("delete")) {
                                    FlutterSecureStoragePlugin.this.secureStorage.delete(FlutterSecureStoragePlugin.this.getKeyFromCall(MethodRunner.this.call));
                                    MethodRunner.this.result.success((Object) null);
                                    return;
                                }
                                break;
                            case -358737930:
                                if (str.equals("deleteAll")) {
                                    FlutterSecureStoragePlugin.this.secureStorage.deleteAll();
                                    MethodRunner.this.result.success((Object) null);
                                    return;
                                }
                                break;
                            case 3496342:
                                if (str.equals("read")) {
                                    String keyFromCall = FlutterSecureStoragePlugin.this.getKeyFromCall(MethodRunner.this.call);
                                    if (!FlutterSecureStoragePlugin.this.secureStorage.containsKey(keyFromCall)) {
                                        MethodRunner.this.result.success((Object) null);
                                        return;
                                    } else {
                                        MethodRunner.this.result.success(FlutterSecureStoragePlugin.this.secureStorage.read(keyFromCall));
                                        return;
                                    }
                                }
                                break;
                            case 113399775:
                                if (str.equals("write")) {
                                    String keyFromCall2 = FlutterSecureStoragePlugin.this.getKeyFromCall(MethodRunner.this.call);
                                    String valueFromCall = FlutterSecureStoragePlugin.this.getValueFromCall(MethodRunner.this.call);
                                    if (valueFromCall == null) {
                                        MethodRunner.this.result.error("null", (String) null, (Object) null);
                                        return;
                                    } else {
                                        FlutterSecureStoragePlugin.this.secureStorage.write(keyFromCall2, valueFromCall);
                                        MethodRunner.this.result.success((Object) null);
                                        return;
                                    }
                                }
                                break;
                            case 208013248:
                                if (str.equals("containsKey")) {
                                    MethodRunner.this.result.success(Boolean.valueOf(FlutterSecureStoragePlugin.this.secureStorage.containsKey(FlutterSecureStoragePlugin.this.getKeyFromCall(MethodRunner.this.call))));
                                    return;
                                }
                                break;
                            case 1080375339:
                                if (str.equals("readAll")) {
                                    MethodRunner.this.result.success(FlutterSecureStoragePlugin.this.secureStorage.readAll());
                                    return;
                                }
                                break;
                        }
                        MethodRunner.this.result.notImplemented();
                    } catch (Exception e) {
                        if (!flutterSecureStorageConfig.shouldDeleteOnFailure()) {
                            MethodRunner.this.handleException(e);
                            return;
                        }
                        try {
                            FlutterSecureStoragePlugin.this.secureStorage.deleteAll();
                            MethodRunner.this.result.success("Data has been reset");
                        } catch (Exception e2) {
                            MethodRunner.this.handleException(e2);
                        }
                    }
                }

                @Override // com.it_nomads.fluttersecurestorage.SecurePreferencesCallback
                public void onError(Exception exc) {
                    MethodRunner.this.handleException(exc);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleException(Exception exc) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            this.result.error("Exception encountered", exc.getMessage() != null ? exc.getMessage() : "Unknown error", stringWriter.toString());
        }
    }
}
