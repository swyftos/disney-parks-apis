package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensAnalyticsEvent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c00 implements Consumer {
    private final cs1 a;
    private final r8 b;

    public c00(cs1 cs1Var, r8 r8Var) {
        vc0.j(cs1Var, "businessMetricReporter");
        vc0.j(r8Var, "clock");
        this.a = cs1Var;
        this.b = r8Var;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(LensAnalyticsEvent lensAnalyticsEvent) {
        vc0.j(lensAnalyticsEvent, "event");
        long jA = this.b.a(TimeUnit.MILLISECONDS);
        this.a.a(new he1(lensAnalyticsEvent.getLensId(), lensAnalyticsEvent.getInteractionName(), lensAnalyticsEvent.getInteractionValue(), lensAnalyticsEvent.getSessionTotalCount(), lensAnalyticsEvent.getActionSequenceCount(), lensAnalyticsEvent.isFrontFacingCamera() ? rt2.CAMERA_KIT_CAMERA_TYPE_FRONT : rt2.CAMERA_KIT_CAMERA_TYPE_BACK, jA));
    }

    public /* synthetic */ c00(cs1 cs1Var, r8 r8Var, int i, c4 c4Var) {
        this(cs1Var, (i & 2) != 0 ? a.a : r8Var);
    }
}
