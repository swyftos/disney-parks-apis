package org.jivesoftware.smack;

/* JADX INFO: loaded from: classes7.dex */
public class UnparseableStanza {
    private final CharSequence content;
    private final Exception e;

    UnparseableStanza(CharSequence charSequence, Exception exc) {
        this.content = charSequence;
        this.e = exc;
    }

    public Exception getParsingException() {
        return this.e;
    }

    public CharSequence getContent() {
        return this.content;
    }
}
