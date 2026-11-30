package br.com.rsmarques.flutter_branch_sdk;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class MethodResultWrapper implements MethodChannel.Result {
    private static final String DEBUG_NAME = "FlutterBranchSDK";
    private boolean called = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final MethodChannel.Result methodResult;

    MethodResultWrapper(MethodChannel.Result result) {
        this.methodResult = result;
    }

    private synchronized boolean isFirstCall() {
        if (this.called) {
            return false;
        }
        this.called = true;
        return true;
    }

    public void success(final Object obj) {
        if (isFirstCall()) {
            this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MethodResultWrapper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$success$0(obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$success$0(Object obj) {
        try {
            this.methodResult.success(obj);
        } catch (Exception e) {
            LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
        }
    }

    public void error(final String str, final String str2, final Object obj) {
        if (isFirstCall()) {
            this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MethodResultWrapper$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$error$1(str, str2, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$error$1(String str, String str2, Object obj) {
        try {
            this.methodResult.error(str, str2, obj);
        } catch (Exception e) {
            LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
        }
    }

    public void notImplemented() {
        if (isFirstCall()) {
            this.handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.MethodResultWrapper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notImplemented$2();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notImplemented$2() {
        try {
            this.methodResult.notImplemented();
        } catch (Exception e) {
            LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
        }
    }
}
