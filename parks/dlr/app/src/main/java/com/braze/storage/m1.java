package com.braze.storage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class m1 {
    public static String a(String str) {
        Intrinsics.checkNotNullParameter(str, "apiKey");
        return "com.braze.storage.server_config." + str;
    }
}
