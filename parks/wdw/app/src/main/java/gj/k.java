package gj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lgj/k;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "featureFlags", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class k {

    @NotNull
    public static final k a = new k();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final List<String> featureFlags = CollectionsKt.listOf(new String[]{"session_recording", "sr_detect_animations", "sr_new_image_processor", "sr_multiwindow", "sr_multiwindow_force_mask", "api_errors", "webview_javascript_errors", "webview_handle_data_assets", "webview_custom_errors", "xpf_cap_timestamp_override", "crash_reporter", "endofscreenview_event", "exposure_metrics", "snapshot_capture_SR", "enable_heap_triplet", "unified_session_definition", "telemetry", "telemetry_network", "telemetry_time", "telemetry_lifecycle", "telemetry_public_usage", "log_monitoring", "heatmap", "heatmap_compose", "surveys", "disable_analytics_tap_on_scrolling"});

    private k() {
    }

    @NotNull
    public final List<String> a() {
        return featureFlags;
    }
}
