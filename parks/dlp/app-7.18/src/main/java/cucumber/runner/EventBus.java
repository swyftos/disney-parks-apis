package cucumber.runner;

import cucumber.api.event.Event;
import cucumber.api.event.EventPublisher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface EventBus extends EventPublisher {
    Long getTime();

    Long getTimeMillis();

    void send(Event event);

    void sendAll(Iterable<Event> iterable);
}
