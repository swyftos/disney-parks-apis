package ch.qos.logback.core.spi;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface LifeCycle {
    boolean isStarted();

    void start();

    void stop();
}
