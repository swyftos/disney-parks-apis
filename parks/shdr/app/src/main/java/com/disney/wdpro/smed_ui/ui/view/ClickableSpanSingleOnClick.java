package com.disney.wdpro.smed_ui.ui.view;

import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/view/ClickableSpanSingleOnClick;", "Landroid/text/style/ClickableSpan;", "minimumInterval", "", "<init>", "(J)V", "onSingleClick", "", "v", "Landroid/view/View;", "lastClickMap", "", "onClick", "clickedView", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ClickableSpanSingleOnClick extends ClickableSpan {
    private final Map<View, Long> lastClickMap = new WeakHashMap();
    private final long minimumInterval;

    public ClickableSpanSingleOnClick(long j) {
        this.minimumInterval = j;
    }

    @Override // android.text.style.ClickableSpan
    @SensorsDataInstrumented
    public void onClick(View clickedView) {
        NBSActionInstrumentation.onClickEventEnter(clickedView);
        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        Long l = this.lastClickMap.get(clickedView);
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.lastClickMap.put(clickedView, Long.valueOf(jUptimeMillis));
        if (l == null || jUptimeMillis - l.longValue() > this.minimumInterval) {
            onSingleClick(clickedView);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(clickedView);
        NBSActionInstrumentation.onClickEventExit();
    }

    public abstract void onSingleClick(View v);
}
