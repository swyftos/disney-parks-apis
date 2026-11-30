package com.disney.messaging.mobile.android.lib.webService.session;

import com.disney.messaging.mobile.android.lib.model.errors.UmError;

/* JADX INFO: loaded from: classes3.dex */
public class NoSessionException extends UmError {
    public NoSessionException() {
        super("A guest must be selected before calling this method");
    }
}
