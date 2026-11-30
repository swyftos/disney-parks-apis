package androidx.core.os;

import java.lang.Throwable;

/* JADX INFO: loaded from: aulani-dex\classes2.dex */
public interface OutcomeReceiverCompat<R, E extends Throwable> {
    default void onError(E e) {
    }

    void onResult(R r);
}
