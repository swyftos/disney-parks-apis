package mh0;

import android.os.Handler;
import android.os.Looper;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lmh0/i;", "Lio/flutter/plugin/common/MethodChannel$Result;", "methodResult", "<init>", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", MMEConstants.EMPTY, "result", MMEConstants.EMPTY, "success", "(Ljava/lang/Object;)V", MMEConstants.EMPTY, "errorCode", "errorMessage", "errorDetails", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "notImplemented", "()V", "a", "Lio/flutter/plugin/common/MethodChannel$Result;", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "file_picker_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class i implements MethodChannel.Result {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MethodChannel.Result methodResult;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Handler handler;

    public i(MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(result, "methodResult");
        this.methodResult = result;
        this.handler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(i iVar, String str, String str2, Object obj) {
        iVar.methodResult.error(str, str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(i iVar) {
        iVar.methodResult.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(i iVar, Object obj) {
        iVar.methodResult.success(obj);
    }

    public void error(final String errorCode, final String errorMessage, final Object errorDetails) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.handler.post(new Runnable() { // from class: mh0.f
            @Override // java.lang.Runnable
            public final void run() {
                i.d(this.a, errorCode, errorMessage, errorDetails);
            }
        });
    }

    public void notImplemented() {
        this.handler.post(new Runnable() { // from class: mh0.h
            @Override // java.lang.Runnable
            public final void run() {
                i.e(this.a);
            }
        });
    }

    public void success(final Object result) {
        this.handler.post(new Runnable() { // from class: mh0.g
            @Override // java.lang.Runnable
            public final void run() {
                i.f(this.a, result);
            }
        });
    }
}
