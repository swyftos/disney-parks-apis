package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.Extension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class EdgeBridge {
    public static final Class<? extends Extension> EXTENSION = EdgeBridgeExtension.class;
    private static final String LOG_SOURCE = "EdgeBridge";

    private EdgeBridge() {
    }

    public static String extensionVersion() {
        return "3.0.1";
    }
}
