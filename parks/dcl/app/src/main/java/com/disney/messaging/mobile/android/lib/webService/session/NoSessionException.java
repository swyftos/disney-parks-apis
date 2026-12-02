package com.disney.messaging.mobile.android.lib.webService.session;

import com.disney.messaging.mobile.android.lib.model.errors.UmError;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class NoSessionException extends UmError {
    public NoSessionException() {
        super("A guest must be selected before calling this method");
    }
}
