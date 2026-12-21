package com.deploygate.sdk;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: ClientId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a {
    static String a() {
        return String.format(Locale.US, "%s%s", "c:", UUID.randomUUID().toString());
    }
}
