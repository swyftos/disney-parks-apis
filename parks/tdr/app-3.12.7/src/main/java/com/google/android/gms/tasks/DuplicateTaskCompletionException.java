package com.google.android.gms.tasks;

import W4.AbstractC2002j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC2002j<?> abstractC2002j) {
        String strConcat;
        if (!abstractC2002j.q()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excM = abstractC2002j.m();
        if (excM != null) {
            strConcat = "failure";
        } else if (abstractC2002j.r()) {
            strConcat = "result ".concat(String.valueOf(abstractC2002j.n()));
        } else {
            strConcat = abstractC2002j.p() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excM);
    }
}
