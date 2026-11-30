package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: classes3.dex */
public class InvalidSettingError extends ConfigurationError {
    public InvalidSettingError(String str) {
        super(String.format("Invalid %s. Check it in UmConfiguration.", str));
    }
}
