package dev.fluttercommunity.plus.share;

import android.content.Context;
import android.content.Intent;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.Analytics;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001d¨\u0006\u001f"}, d2 = {"Ldev/fluttercommunity/plus/share/a;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", Utils.Str.EMPTY_STRING, "result", Utils.Str.EMPTY_STRING, "b", "(Ljava/lang/String;)V", "Lio/flutter/plugin/common/MethodChannel$Result;", "callback", "c", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "d", "()V", "a", Utils.Str.EMPTY_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", Analytics.DataStore.COLUMN, Utils.Str.EMPTY_STRING, "onActivityResult", "(IILandroid/content/Intent;)Z", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel$Result;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCalledBack", "share_plus_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private MethodChannel.Result callback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private AtomicBoolean isCalledBack;

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isCalledBack = new AtomicBoolean(true);
    }

    private final void b(String result) {
        MethodChannel.Result result2;
        if (!this.isCalledBack.compareAndSet(false, true) || (result2 = this.callback) == null) {
            return;
        }
        Intrinsics.checkNotNull(result2);
        result2.success(result);
        this.callback = null;
    }

    public final void a() {
        this.isCalledBack.set(true);
        this.callback = null;
    }

    public final void c(@NotNull MethodChannel.Result callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isCalledBack.compareAndSet(true, false)) {
            SharePlusPendingIntent.INSTANCE.b(Utils.Str.EMPTY_STRING);
            this.isCalledBack.set(false);
            this.callback = callback;
        } else {
            MethodChannel.Result result = this.callback;
            if (result != null) {
                result.success("dev.fluttercommunity.plus/share/unavailable");
            }
            SharePlusPendingIntent.INSTANCE.b(Utils.Str.EMPTY_STRING);
            this.isCalledBack.set(false);
            this.callback = callback;
        }
    }

    public final void d() {
        b("dev.fluttercommunity.plus/share/unavailable");
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode != 22643) {
            return false;
        }
        b(SharePlusPendingIntent.INSTANCE.a());
        return true;
    }
}
