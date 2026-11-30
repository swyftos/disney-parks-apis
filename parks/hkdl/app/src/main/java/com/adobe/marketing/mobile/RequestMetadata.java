package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class RequestMetadata {
    private Map<String, Object> a;
    private Map<String, Object> b;
    private Map<String, Object> c;
    private Map<String, Object> d;

    static class Builder {
        private final RequestMetadata a = new RequestMetadata();
        private boolean b = false;

        Builder() {
        }

        private void f() {
            if (this.b) {
                throw new UnsupportedOperationException("RequestMetadata.Builder - attempt to call setters after build() was called.");
            }
        }

        RequestMetadata a() {
            f();
            this.b = true;
            return this.a;
        }

        Builder b(Map<String, Object> map) {
            f();
            this.a.d = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder c(Map<String, Object> map) {
            f();
            this.a.a = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder d(Map<String, Object> map) {
            f();
            this.a.c = map != null ? new HashMap(map) : new HashMap();
            return this;
        }

        Builder e(Map<String, Object> map) {
            f();
            this.a.b = map != null ? new HashMap(map) : new HashMap();
            return this;
        }
    }

    Map<String, Object> e() {
        HashMap map = new HashMap();
        td.h.b(map, "konductorConfig", this.a);
        td.h.b(map, "state", this.b);
        td.h.b(map, "sdkConfig", this.c);
        td.h.b(map, "configOverrides", this.d);
        return map;
    }

    private RequestMetadata() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
