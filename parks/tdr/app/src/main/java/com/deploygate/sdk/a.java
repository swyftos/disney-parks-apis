package com.deploygate.sdk;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: ClientId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a {
    static String a() {
        return String.format(Locale.US, "%s%s", "c:", UUID.randomUUID().toString());
    }
}
