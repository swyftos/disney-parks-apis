package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MissingApplicationContextError extends ConfigurationError {
    public MissingApplicationContextError() {
        super("Missing context. UMContextHolder.setContext should be called first.");
    }
}
