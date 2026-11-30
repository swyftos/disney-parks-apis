package com.disney.wdpro.ma.detail.ui.common.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/ui/MADetailFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Instrumented
public abstract class MADetailFragment extends Fragment implements MALoaderExtensions, TraceFieldInterface {
    public Trace _nr_trace;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissFullScreenLoader(fragment);
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissMAFullScreenLoader(fragment);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(fragment, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(fragment, mAFullScreenLoaderConfig);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull r rVar) {
        super.dismissFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull r rVar) {
        super.dismissMAFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(rVar, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(rVar, mAFullScreenLoaderConfig);
    }
}
