package cucumber.runner;

import cucumber.api.event.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
abstract class AbstractEventBus extends AbstractEventPublisher implements EventBus {
    AbstractEventBus() {
    }

    @Override // cucumber.runner.AbstractEventPublisher, cucumber.runner.EventBus
    public void send(Event event) {
        super.send(event);
    }

    @Override // cucumber.runner.AbstractEventPublisher, cucumber.runner.EventBus
    public void sendAll(Iterable iterable) {
        super.sendAll(iterable);
    }
}
