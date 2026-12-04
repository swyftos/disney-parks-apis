package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface ComponentLifecycle<T> {
    boolean componentHasLifecycle();

    void dispose(PicoContainer picoContainer);

    boolean isStarted();

    void start(PicoContainer picoContainer);

    void stop(PicoContainer picoContainer);
}
