package com.bumptech.glide.request;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Request {
    void begin();

    void clear();

    boolean isAnyResourceSet();

    boolean isCleared();

    boolean isComplete();

    boolean isEquivalentTo(Request request);

    boolean isRunning();

    void pause();
}
