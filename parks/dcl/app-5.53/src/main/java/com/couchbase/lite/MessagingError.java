package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MessagingError {
    private final Exception error;
    private final boolean recoverable;

    public MessagingError(Exception exc, boolean z) {
        Preconditions.assertNotNull(exc, "error");
        this.error = exc;
        this.recoverable = z;
    }

    public Exception getError() {
        return this.error;
    }

    public boolean isRecoverable() {
        return this.recoverable;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MessagingError");
        sb.append(this.recoverable ? "+" : "!");
        sb.append("{");
        sb.append(this.error);
        sb.append('}');
        return sb.toString();
    }
}
