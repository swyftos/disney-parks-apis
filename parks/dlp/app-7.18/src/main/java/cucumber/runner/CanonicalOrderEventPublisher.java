package cucumber.runner;

import cucumber.api.event.Event;
import cucumber.api.event.TestRunFinished;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class CanonicalOrderEventPublisher extends AbstractEventPublisher {
    private final List queue = new LinkedList();

    public void handle(Event event) {
        this.queue.add(event);
        if (event instanceof TestRunFinished) {
            Collections.sort(this.queue, Event.CANONICAL_ORDER);
            sendAll(this.queue);
            this.queue.clear();
        }
    }
}
