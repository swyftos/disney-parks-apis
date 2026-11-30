package com.google.android.gms.tasks;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> task) throws Exception;
}
