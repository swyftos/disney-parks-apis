package com.disney.dpep_ui;

import androidx.fragment.app.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/dpep_ui/UiUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "hierarchyInt", "Lcom/disney/wdpro/support/dialog/Banner$c;", "getHierarchyFromInt", "(Ljava/lang/Integer;)Lcom/disney/wdpro/support/dialog/Banner$c;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "data", "Lio/flutter/plugin/common/EventChannel$EventSink;", "eventSink", "Landroidx/fragment/app/r;", "activity", C4Constants.LogDomain.DEFAULT, "showBanner", "(Ljava/util/Map;Lio/flutter/plugin/common/EventChannel$EventSink;Landroidx/fragment/app/r;)V", "dpep_ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UiUtils {

    @NotNull
    public static final UiUtils INSTANCE = new UiUtils();

    private UiUtils() {
    }

    private final Banner.c getHierarchyFromInt(Integer hierarchyInt) {
        if (hierarchyInt == null) {
            return null;
        }
        switch (hierarchyInt.intValue()) {
            case 0:
                return Banner.c.PROMOTIONAL_ALERT;
            case 1:
                return Banner.c.POSITIVE_ALERT;
            case 2:
                return Banner.c.VALIDATION_ALERT;
            case 3:
                return Banner.c.NETWORK_ERROR;
            case 4:
                return Banner.c.SERVICE_ERROR;
            case 5:
                return Banner.c.SERVICE_ERROR_RETRY;
            case 6:
                return Banner.c.TRANSACTIONAL;
            default:
                return null;
        }
    }

    public final void showBanner(@NotNull Map<String, ? extends Object> data, @Nullable final EventChannel.EventSink eventSink, @Nullable r activity) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = (String) data.get("title");
        String str2 = (String) data.get("message");
        String str3 = (String) data.get("tag");
        Banner.c hierarchyFromInt = getHierarchyFromInt((Integer) data.get("type"));
        Boolean bool = (Boolean) data.get("enableRetryButton");
        Boolean bool2 = (Boolean) data.get("autoDismiss");
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Banner.b bVarC = Banner.from(str2, str3, activity).C(str);
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool2, bool3)) {
            bVarC.d();
        }
        if (Intrinsics.areEqual(bool, bool3)) {
            bVarC.B().c(new p.d() { // from class: com.disney.dpep_ui.UiUtils.showBanner.1
                public void onErrorBannerDismiss(String tag) {
                    EventChannel.EventSink eventSink2 = eventSink;
                    if (eventSink2 != null) {
                        eventSink2.success("onBannerDismiss");
                    }
                }

                public void onErrorBannerRetry(String tag) {
                    EventChannel.EventSink eventSink2 = eventSink;
                    if (eventSink2 != null) {
                        eventSink2.success("onRetry");
                    }
                }
            });
        } else {
            bVarC.c(new p.d() { // from class: com.disney.dpep_ui.UiUtils.showBanner.2
                public void onErrorBannerDismiss(String tag) {
                    EventChannel.EventSink eventSink2 = eventSink;
                    if (eventSink2 != null) {
                        eventSink2.success("onBannerDismiss");
                    }
                }

                public void onErrorBannerRetry(String tag) {
                }
            });
        }
        if (hierarchyFromInt != null) {
            bVarC.x(hierarchyFromInt);
        }
        bVarC.y();
    }
}
