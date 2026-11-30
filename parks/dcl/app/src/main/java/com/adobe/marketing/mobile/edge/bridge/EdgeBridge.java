package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.Extension;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeBridge {
    public static final Class<? extends Extension> EXTENSION = EdgeBridgeExtension.class;
    private static final String LOG_SOURCE = "EdgeBridge";

    private EdgeBridge() {
    }

    public static String extensionVersion() {
        return "3.0.1";
    }
}
