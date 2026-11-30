package com.venuenext.exceptions;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class StorageException extends RuntimeException {
    public StorageException(String str, Throwable th) {
        super(str, th);
    }

    public StorageException(String str) {
        this(str, null);
    }
}
