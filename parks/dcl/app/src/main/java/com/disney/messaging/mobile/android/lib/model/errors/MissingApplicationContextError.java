package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: classes3.dex */
public class MissingApplicationContextError extends ConfigurationError {
    public MissingApplicationContextError() {
        super("Missing context. UMContextHolder.setContext should be called first.");
    }
}
