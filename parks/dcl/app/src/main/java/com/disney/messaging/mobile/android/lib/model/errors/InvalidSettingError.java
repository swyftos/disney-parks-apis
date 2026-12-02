package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class InvalidSettingError extends ConfigurationError {
    public InvalidSettingError(String str) {
        super(String.format("Invalid %s. Check it in UmConfiguration.", str));
    }
}
