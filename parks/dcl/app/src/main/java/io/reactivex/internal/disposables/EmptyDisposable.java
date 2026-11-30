package io.reactivex.internal.disposables;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes3.dex */
public enum EmptyDisposable implements Disposable {
    INSTANCE,
    NEVER;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    public static void complete(MaybeObserver<?> maybeObserver) {
        maybeObserver.onSubscribe(INSTANCE);
        maybeObserver.onComplete();
    }
}
