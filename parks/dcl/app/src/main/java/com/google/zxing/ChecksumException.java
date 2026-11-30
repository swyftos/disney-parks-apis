package com.google.zxing;

/* JADX INFO: loaded from: classes6.dex */
public final class ChecksumException extends ReaderException {
    private static final ChecksumException instance = new ChecksumException();

    private ChecksumException() {
    }

    public static ChecksumException getChecksumInstance() {
        if (ReaderException.isStackTrace) {
            return new ChecksumException();
        }
        return instance;
    }
}
