package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum f {
    APPLICATION_JSON(0),
    TEXT_HTML(1),
    TEXT_XML(2),
    TEXT_PLAIN(3),
    UNKNOWN(4);

    private final int value;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            a = iArr;
            try {
                iArr[f.APPLICATION_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.TEXT_HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.TEXT_XML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.TEXT_PLAIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    f(int i) {
        this.value = i;
    }

    static f fromString(String str) {
        if (str == null) {
            return UNKNOWN;
        }
        switch (str) {
            case "text/html":
                return TEXT_HTML;
            case "text/xml":
                return TEXT_XML;
            case "application/json":
                return APPLICATION_JSON;
            case "text/plain":
                return TEXT_PLAIN;
            default:
                return UNKNOWN;
        }
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = a.a[ordinal()];
        if (i == 1) {
            return "application/json";
        }
        if (i == 2) {
            return "text/html";
        }
        if (i != 3) {
            return i != 4 ? "" : "text/plain";
        }
        return "text/xml";
    }
}
