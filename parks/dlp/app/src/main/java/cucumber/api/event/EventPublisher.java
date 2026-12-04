package cucumber.api.event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface EventPublisher {
    <T extends Event> void registerHandlerFor(Class<T> cls, EventHandler<T> eventHandler);

    <T extends Event> void removeHandlerFor(Class<T> cls, EventHandler<T> eventHandler);
}
