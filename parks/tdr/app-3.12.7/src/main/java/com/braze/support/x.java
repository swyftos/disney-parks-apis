package com.braze.support;

import Ua.C1878d;
import com.braze.support.x;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f24857a = new x();

    public static final String a(String key) {
        C4448t.f(key, "key");
        try {
            InputStream inputStream = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", key}).getInputStream();
            C4448t.e(inputStream, "getInputStream(...)");
            return new BufferedReader(new InputStreamReader(inputStream, C1878d.UTF_8), 8192).readLine();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24857a, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: b3.q1
                @Override // Ka.a
                public final Object invoke() {
                    return x.a();
                }
            }, 4, (Object) null);
            return "";
        }
    }

    public static final String a() {
        return "Caught exception while trying to read BrazeLogger tag from system properties.";
    }
}
