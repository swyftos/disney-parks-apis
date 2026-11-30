package com.google.common.util.concurrent;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@ElementTypesAreNonnullByDefault
public interface AsyncFunction<I, O> {
    ListenableFuture<O> apply(@ParametricNullness I input) throws Exception;
}
