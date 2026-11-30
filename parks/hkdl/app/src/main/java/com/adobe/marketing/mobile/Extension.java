package com.adobe.marketing.mobile;

import ed.t;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class Extension {
    private final ExtensionApi a;

    protected Extension(ExtensionApi extensionApi) {
        this.a = extensionApi;
    }

    private String c() {
        return "Extension[" + e() + "(" + f() + ")]";
    }

    public final ExtensionApi a() {
        return this.a;
    }

    protected String b() {
        return null;
    }

    protected Map<String, String> d() {
        return null;
    }

    protected abstract String e();

    protected String f() {
        return null;
    }

    protected void g() {
        t.e("MobileCore", c(), "Extension registered successfully.", new Object[0]);
    }

    protected void h() {
        t.e("MobileCore", c(), "Extension unregistered successfully.", new Object[0]);
    }

    public boolean i(Event event) {
        return true;
    }
}
