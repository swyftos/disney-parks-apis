package cucumber.runner;

import cucumber.api.event.Event;
import cucumber.api.event.EventPublisher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface EventBus extends EventPublisher {
    Long getTime();

    Long getTimeMillis();

    void send(Event event);

    void sendAll(Iterable<Event> iterable);
}
