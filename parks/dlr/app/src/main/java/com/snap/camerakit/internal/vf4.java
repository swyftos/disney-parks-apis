package com.snap.camerakit.internal;

import com.looksery.sdk.domain.CreatorEventData;
import com.looksery.sdk.domain.CustomEventData;
import com.looksery.sdk.listener.AnalyticsListener;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensAnalyticsEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vf4 implements AnalyticsListener {
    public final Consumer a;

    public vf4(Consumer consumer) {
        vc0.j(consumer, "lensAnalyticsEventConsumer");
        this.a = consumer;
    }

    public final void onLensCreatorEventsReady(CreatorEventData[] creatorEventDataArr) {
    }

    public final void onLensCustomEventsReady(CustomEventData[] customEventDataArr) {
        if (customEventDataArr == null) {
            return;
        }
        mq0 mq0VarA = k01.a(customEventDataArr);
        while (mq0VarA.hasNext()) {
            CustomEventData customEventData = (CustomEventData) mq0VarA.next();
            Consumer consumer = this.a;
            String lensId = customEventData.getLensId();
            int sequence = customEventData.getSequence();
            String interactionName = customEventData.getInteractionName();
            String interactionValue = customEventData.getInteractionValue();
            int count = customEventData.getCount();
            boolean zIsFrontFacedCamera = customEventData.isFrontFacedCamera();
            vc0.i(lensId, "lensId");
            vc0.i(interactionName, "interactionName");
            vc0.i(interactionValue, "interactionValue");
            consumer.accept(new LensAnalyticsEvent(lensId, interactionName, interactionValue, count, sequence, zIsFrontFacedCamera));
        }
    }
}
