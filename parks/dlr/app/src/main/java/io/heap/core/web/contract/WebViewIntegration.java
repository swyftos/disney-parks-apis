package io.heap.core.web.contract;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import fm0.a;
import fm0.b;
import io.heap.core.common.proto.EnvironmentStateProtos$EnvironmentState;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ul0.HeapJsSettings;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH&¢\u0006\u0004\b\u0016\u0010\u001dJ1\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH&¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010!\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\n2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH&¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lio/heap/core/web/contract/WebViewIntegration;", Utils.Str.EMPTY_STRING, "Lfm0/a;", "sessionExtender", Utils.Str.EMPTY_STRING, "setSessionExtender", "(Lfm0/a;)V", "Landroid/webkit/WebView;", "webView", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "allowedOriginRules", "register", "(Landroid/webkit/WebView;Ljava/util/Set;)V", "Lfm0/b;", "settingsHandler", "Ljava/util/Date;", "timestamp", "applySettings", "(Lfm0/b;Ljava/util/Date;)V", "Lul0/a;", "heapJsSettings", "addHeapJsSettings", "(Lul0/a;)V", "Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;", StorageUtil.StorageKeyNames.ENVIRONMENT, "Landroid/webkit/ValueCallback;", Utils.Str.EMPTY_STRING, "callback", "(Lul0/a;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "updateAllWebViews", "(Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "environmentId", "removeHeapJsCookie", "(Lul0/a;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public interface WebViewIntegration {
    void addHeapJsSettings(@NotNull HeapJsSettings heapJsSettings);

    void addHeapJsSettings(@NotNull HeapJsSettings heapJsSettings, @Nullable EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback);

    void applySettings(@NotNull b settingsHandler, @NotNull Date timestamp);

    void register(@NotNull WebView webView, @NotNull Set<String> allowedOriginRules);

    void removeHeapJsCookie(@NotNull HeapJsSettings heapJsSettings, @NotNull String environmentId, @Nullable ValueCallback<Boolean> callback);

    void setSessionExtender(@Nullable a sessionExtender);

    void updateAllWebViews(@NotNull EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback);
}
