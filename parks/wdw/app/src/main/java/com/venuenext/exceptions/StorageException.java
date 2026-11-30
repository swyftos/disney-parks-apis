package com.venuenext.exceptions;

/* JADX INFO: loaded from: classes31.dex */
public class StorageException extends RuntimeException {
    public StorageException(String str, Throwable th) {
        super(str, th);
    }

    public StorageException(String str) {
        this(str, null);
    }
}
