package com.venuenext.exceptions;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class StorageException extends RuntimeException {
    public StorageException(String str, Throwable th) {
        super(str, th);
    }

    public StorageException(String str) {
        this(str, null);
    }
}
