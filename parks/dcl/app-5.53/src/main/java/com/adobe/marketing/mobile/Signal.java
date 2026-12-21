package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.signal.internal.SignalExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Signal {
    private static final String CLASS_NAME = "Signal";
    public static final Class<? extends Extension> EXTENSION = SignalExtension.class;
    private static final String EXTENSION_VERSION = "3.0.1";

    private Signal() {
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }
}
