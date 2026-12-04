package com.braze.support;

import com.braze.support.x;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f15379a = new x();

    public static final String a(String str) {
        t.f(str, "key");
        try {
            InputStream inputStream = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", str}).getInputStream();
            t.e(inputStream, "getInputStream(...)");
            return new BufferedReader(new InputStreamReader(inputStream, Ua.d.b), 8192).readLine();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15379a, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.q1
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
