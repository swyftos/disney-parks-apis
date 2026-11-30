package com.google.android.gms.tasks;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    Task<TContinuationResult> then(TResult tresult) throws Exception;
}
