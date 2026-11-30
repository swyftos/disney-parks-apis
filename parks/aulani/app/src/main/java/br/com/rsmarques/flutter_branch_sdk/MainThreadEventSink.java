package br.com.rsmarques.flutter_branch_sdk;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class MainThreadEventSink implements EventChannel.EventSink {
    private final EventChannel.EventSink eventSink;
    private final String DEBUG_NAME = "FlutterBranchSDK";
    private final Handler handler = new Handler(Looper.getMainLooper());

    MainThreadEventSink(EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }

    public void success(final Object obj) {
        this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MainThreadEventSink$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$success$0(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$success$0(Object obj) {
        try {
            EventChannel.EventSink eventSink = this.eventSink;
            if (eventSink != null) {
                eventSink.success(obj);
            }
        } catch (Exception e) {
            LogUtils.debug("FlutterBranchSDK", e.getLocalizedMessage());
        }
    }

    public void error(final String str, final String str2, final Object obj) {
        this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MainThreadEventSink$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$error$1(str, str2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$error$1(String str, String str2, Object obj) {
        try {
            EventChannel.EventSink eventSink = this.eventSink;
            if (eventSink != null) {
                eventSink.error(str, str2, obj);
            }
        } catch (Exception e) {
            LogUtils.debug("FlutterBranchSDK", e.getLocalizedMessage());
        }
    }

    public void endOfStream() {
        this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MainThreadEventSink$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$endOfStream$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$endOfStream$2() {
        try {
            EventChannel.EventSink eventSink = this.eventSink;
            if (eventSink != null) {
                eventSink.endOfStream();
            }
        } catch (Exception e) {
            LogUtils.debug("FlutterBranchSDK", e.getLocalizedMessage());
        }
    }
}
