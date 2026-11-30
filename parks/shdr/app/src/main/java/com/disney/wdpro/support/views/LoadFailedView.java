package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.support.databinding.LoadFailedLayoutBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0014\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/views/LoadFailedView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/support/databinding/LoadFailedLayoutBinding;", "onRetryClick", "Lkotlin/Function0;", "", "failedRetryButton", "Lcom/disney/wdpro/support/views/CountdownButton;", "getFailedRetryButton", "()Lcom/disney/wdpro/support/views/CountdownButton;", "setVisibility", "visibility", "", "setRetryClickListener", "listener", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadFailedView extends FrameLayout {
    private LoadFailedLayoutBinding bindingView;
    private Function0 onRetryClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFailedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = LoadFailedLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        getFailedRetryButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.LoadFailedView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadFailedView._init_$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$0(LoadFailedView loadFailedView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        loadFailedView.getFailedRetryButton().startCountdown();
        Function0 function0 = loadFailedView.onRetryClick;
        if (function0 != null) {
            function0.mo3339invoke();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final CountdownButton getFailedRetryButton() {
        CountdownButton buttonNetworkRetry = this.bindingView.buttonNetworkRetry;
        Intrinsics.checkNotNullExpressionValue(buttonNetworkRetry, "buttonNetworkRetry");
        return buttonNetworkRetry;
    }

    public final void setRetryClickListener(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRetryClick = listener;
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        getFailedRetryButton().setCountdownSeconds(5);
        getFailedRetryButton().stopCountdown();
        if (visibility == 0) {
            getFailedRetryButton().startCountdown();
        } else {
            getFailedRetryButton().stopCountdown();
        }
    }
}
