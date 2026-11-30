package com.google.android.gms.tasks;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> task) throws Exception;
}
