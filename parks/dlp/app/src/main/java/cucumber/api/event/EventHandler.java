package cucumber.api.event;

import cucumber.api.event.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface EventHandler<T extends Event> {
    void receive(T t);
}
