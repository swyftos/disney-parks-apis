package com.google.android.gms.tasks;

import X4.AbstractC0766j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC0766j<?> abstractC0766j) {
        String strConcat;
        if (!abstractC0766j.q()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excM = abstractC0766j.m();
        if (excM != null) {
            strConcat = "failure";
        } else if (abstractC0766j.r()) {
            strConcat = "result ".concat(String.valueOf(abstractC0766j.n()));
        } else {
            strConcat = abstractC0766j.p() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excM);
    }
}
