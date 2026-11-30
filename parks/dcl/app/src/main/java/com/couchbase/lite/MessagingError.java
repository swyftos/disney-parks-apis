package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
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
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
