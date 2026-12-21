package com.appdynamics.eumagent.runtime.p000private;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class n {
    public String a;
    public String b;

    public n(String str, String str2) {
        if (str == null || str2 == null) {
            this.a = null;
            this.b = null;
        } else if (Arrays.asList("React Native", "Cordova", "Xamarin", "Flutter").contains(str)) {
            this.a = str;
            this.b = str2;
        } else {
            this.a = null;
            this.b = null;
        }
    }
}
