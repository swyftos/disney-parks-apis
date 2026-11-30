package net.cubiclab.clipboard;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ClipboardPlugin implements FlutterPlugin {
    private EventChannel eventChannel;
    private ClipboardChannelHandler handler;
    private MethodChannel methodChannel;

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.handler = new ClipboardChannelHandler(flutterPluginBinding.getApplicationContext());
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "net.cubiclab.clipboard/methods");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this.handler);
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "net.cubiclab.clipboard/events");
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this.handler);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        this.eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        this.handler = null;
    }
}
