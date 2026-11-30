package io.reactivex;

import io.reactivex.functions.Cancellable;

/* JADX INFO: loaded from: classes3.dex */
public interface ObservableEmitter<T> extends Emitter<T> {
    void setCancellable(Cancellable cancellable);
}
