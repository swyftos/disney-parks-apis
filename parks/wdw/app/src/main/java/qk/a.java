package qk;

import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lqk/a;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", C4Constants.LogDomain.DEFAULT, "hidden", C4Constants.LogDomain.DEFAULT, "a", "(Landroidx/fragment/app/Fragment;Z)V", "b", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "binding", "onDetachedFromEngine", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "activityBinding", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Lqk/k;", "Lqk/k;", "streamHandler", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "Lio/flutter/embedding/engine/FlutterEngine;", "c", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "d", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements FlutterPlugin, ActivityAware {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private k streamHandler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private FlutterPlugin.FlutterPluginBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private FlutterEngine flutterEngine;

    public final void a(@NotNull Fragment fragment, boolean hidden) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        k kVar = this.streamHandler;
        if (kVar != null) {
            kVar.j(fragment, hidden);
        }
    }

    public final void b() {
        k kVar = this.streamHandler;
        if (kVar != null) {
            kVar.m(g.TAB_RESELECTED);
        }
    }

    public void onAttachedToActivity(@NotNull ActivityPluginBinding activityBinding) {
        Intrinsics.checkNotNullParameter(activityBinding, "activityBinding");
        k kVar = this.streamHandler;
        if (kVar != null) {
            kVar.o(new WeakReference<>(activityBinding.getActivity()));
        }
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        this.binding = flutterPluginBinding;
        this.flutterEngine = flutterPluginBinding.getFlutterEngine();
        this.streamHandler = new k(null, new WeakReference(this.flutterEngine));
        j.Companion companion = j.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        k kVar = this.streamHandler;
        Intrinsics.checkNotNull(kVar);
        j.Companion.b(companion, binaryMessenger, kVar, null, 4, null);
    }

    public void onDetachedFromActivity() {
        this.streamHandler = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = null;
        this.streamHandler = null;
    }

    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        k kVar = this.streamHandler;
        if (kVar != null) {
            kVar.o(new WeakReference<>(binding.getActivity()));
        }
    }
}
