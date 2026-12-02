package com.disney.messaging.mobile.android.lib.model.errors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MissingSettingError extends ConfigurationError {
    public MissingSettingError(String str) {
        super(String.format("Property %s not found. Set it in UmConfiguration.", str));
    }
}
