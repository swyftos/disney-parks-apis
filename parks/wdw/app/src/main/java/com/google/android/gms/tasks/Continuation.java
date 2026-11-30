package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes30.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> task) throws Exception;
}
