package org.picocontainer.lifecycle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface LifecycleState {
    void disposed();

    void disposing();

    boolean isDisposed();

    boolean isStarted();

    boolean isStopped();

    void removingComponent();

    void starting();

    void stopped();

    void stopping();
}
