package gm0;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import em0.b;
import em0.e;
import em0.f;
import io.heap.core.common.proto.EnvironmentStateProtos$EnvironmentState;
import io.heap.core.web.contract.WebViewIntegration;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ul0.HeapJsSettings;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\f2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u0018\u0010\"J/\u0010#\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lgm0/a;", "Lio/heap/core/web/contract/WebViewIntegration;", "<init>", "()V", "Lfm0/a;", "sessionExtender", Utils.Str.EMPTY_STRING, "setSessionExtender", "(Lfm0/a;)V", "Landroid/webkit/WebView;", "webView", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "allowedOriginRules", "register", "(Landroid/webkit/WebView;Ljava/util/Set;)V", "Lfm0/b;", "settingsHandler", "Ljava/util/Date;", "timestamp", "applySettings", "(Lfm0/b;Ljava/util/Date;)V", "Lul0/a;", "heapJsSettings", "addHeapJsSettings", "(Lul0/a;)V", "environmentId", "Landroid/webkit/ValueCallback;", Utils.Str.EMPTY_STRING, "callback", "removeHeapJsCookie", "(Lul0/a;Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;", StorageUtil.StorageKeyNames.ENVIRONMENT, "(Lul0/a;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "updateAllWebViews", "(Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;Ljava/util/Date;Landroid/webkit/ValueCallback;)V", "Lem0/b;", "a", "Lem0/b;", "heapJsSettingsHolder", "Lem0/e;", "b", "Lem0/e;", "heapJsCookieManager", "webview-heapjs_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a implements WebViewIntegration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b heapJsSettingsHolder = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final e heapJsCookieManager = new e();

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void addHeapJsSettings(@NotNull HeapJsSettings heapJsSettings) {
        Intrinsics.checkNotNullParameter(heapJsSettings, "heapJsSettings");
        this.heapJsSettingsHolder.a(heapJsSettings);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void applySettings(@NotNull fm0.b settingsHandler, @NotNull Date timestamp) {
        Intrinsics.checkNotNullParameter(settingsHandler, "settingsHandler");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.heapJsSettingsHolder.b(settingsHandler, timestamp);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void register(@NotNull WebView webView, @NotNull Set<String> allowedOriginRules) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(allowedOriginRules, "allowedOriginRules");
        f.a.c(webView, allowedOriginRules);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void removeHeapJsCookie(@NotNull HeapJsSettings heapJsSettings, @NotNull String environmentId, @Nullable ValueCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(heapJsSettings, "heapJsSettings");
        Intrinsics.checkNotNullParameter(environmentId, "environmentId");
        e.INSTANCE.h(heapJsSettings, environmentId, callback);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void setSessionExtender(@Nullable fm0.a sessionExtender) {
        f.a.d(sessionExtender);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void updateAllWebViews(@NotNull EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.heapJsCookieManager.i(environment, timestamp, callback);
    }

    @Override // io.heap.core.web.contract.WebViewIntegration
    public void addHeapJsSettings(@NotNull HeapJsSettings heapJsSettings, @Nullable EnvironmentStateProtos$EnvironmentState environment, @NotNull Date timestamp, @Nullable ValueCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(heapJsSettings, "heapJsSettings");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.heapJsCookieManager.d(heapJsSettings, environment, timestamp, callback);
    }
}
