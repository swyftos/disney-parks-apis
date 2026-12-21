package cucumber.api.event;

import cucumber.runtime.StepDefinition;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class StepDefinedEvent extends TimeStampedEvent {
    public final StepDefinition stepDefinition;

    @Override // cucumber.api.event.TimeStampedEvent, cucumber.api.event.Event
    public /* bridge */ /* synthetic */ Long getTimeStamp() {
        return super.getTimeStamp();
    }

    @Override // cucumber.api.event.TimeStampedEvent
    public /* bridge */ /* synthetic */ long getTimeStampMillis() {
        return super.getTimeStampMillis();
    }

    public StepDefinedEvent(Long l, Long l2, StepDefinition stepDefinition) {
        super(l, l2);
        this.stepDefinition = stepDefinition;
    }
}
