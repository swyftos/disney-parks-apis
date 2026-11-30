package bl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lbl/f;", "Lio/flutter/plugin/platform/PlatformView;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lbl/a;", "config", "<init>", "(Landroid/content/Context;Lio/flutter/plugin/common/MethodChannel;Lbl/a;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "", "dispose", "()V", "a", "Lio/flutter/plugin/common/MethodChannel;", "Landroid/widget/FrameLayout;", "b", "Landroid/widget/FrameLayout;", "container", "Lbl/h;", "c", "Lbl/h;", "handle", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class f implements PlatformView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final MethodChannel channel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final FrameLayout container;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private h handle;

    public f(@NotNull Context context, @NotNull MethodChannel methodChannel, @NotNull NativeMapConfig nativeMapConfig) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(methodChannel, "channel");
        Intrinsics.checkNotNullParameter(nativeMapConfig, "config");
        this.channel = methodChannel;
        FrameLayout frameLayout = new FrameLayout(context);
        this.container = frameLayout;
        i iVarB = d.a.b();
        if (iVarB != null) {
            h hVarA = iVarB.a(context, nativeMapConfig, new Function1() { // from class: bl.e
                public final Object invoke(Object obj) {
                    return f.b(this.a, (String) obj);
                }
            });
            this.handle = hVarA;
            frameLayout.addView(hVarA.getCom.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW java.lang.String(), new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(f fVar, String str) {
        Intrinsics.checkNotNullParameter(str, "pinId");
        fVar.channel.invokeMethod("onPinSelected", str);
        return Unit.INSTANCE;
    }

    public void dispose() {
        Function0<Unit> function0A;
        this.channel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        h hVar = this.handle;
        if (hVar != null && (function0A = hVar.a()) != null) {
            function0A.invoke();
        }
        this.handle = null;
        this.container.removeAllViews();
    }

    @NotNull
    public View getView() {
        return this.container;
    }
}
