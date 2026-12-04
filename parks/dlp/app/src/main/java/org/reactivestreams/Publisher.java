package org.reactivestreams;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface Publisher<T> {
    void subscribe(Subscriber<? super T> subscriber);
}
