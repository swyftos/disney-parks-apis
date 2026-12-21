package com.couchbase.lite;

import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Collation {
    private boolean ignoreAccents;
    private boolean ignoreCase;
    private final boolean isUnicode;
    private String locale;

    public static final class ASCII extends Collation {
        ASCII() {
            super(false, null);
        }

        @Override // com.couchbase.lite.Collation
        public ASCII setIgnoreCase(boolean z) {
            return (ASCII) super.setIgnoreCase(z);
        }
    }

    public static final class Unicode extends Collation {
        Unicode() {
            super(true, System.getProperty("user.language"));
        }

        @Override // com.couchbase.lite.Collation
        public Unicode setLocale(String str) {
            return (Unicode) super.setLocale(str);
        }

        @Override // com.couchbase.lite.Collation
        public Unicode setIgnoreAccents(boolean z) {
            return (Unicode) super.setIgnoreAccents(z);
        }

        @Override // com.couchbase.lite.Collation
        public Unicode setIgnoreCase(boolean z) {
            return (Unicode) super.setIgnoreCase(z);
        }
    }

    public static ASCII ascii() {
        return new ASCII();
    }

    public static Unicode unicode() {
        return new Unicode();
    }

    protected Collation(boolean z, String str) {
        this.isUnicode = z;
        this.locale = str;
    }

    protected Collation setLocale(String str) {
        this.locale = str;
        return this;
    }

    protected Collation setIgnoreAccents(boolean z) {
        this.ignoreAccents = z;
        return this;
    }

    protected Collation setIgnoreCase(boolean z) {
        this.ignoreCase = z;
        return this;
    }

    public String toString() {
        return "Collation{" + this.locale + ", " + this.isUnicode + ", " + this.ignoreAccents + ", " + this.ignoreCase + '}';
    }

    Object asJSON() {
        HashMap map = new HashMap();
        map.put("UNICODE", Boolean.valueOf(this.isUnicode));
        map.put("LOCALE", this.locale);
        map.put("CASE", Boolean.valueOf(!this.ignoreCase));
        map.put("DIAC", Boolean.valueOf(!this.ignoreAccents));
        return map;
    }
}
