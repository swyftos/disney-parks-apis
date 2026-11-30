package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum ContentType {
    APPLICATION_JSON(0),
    TEXT_HTML(1),
    TEXT_XML(2),
    TEXT_PLAIN(3),
    UNKNOWN(4);

    private final int value;

    ContentType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType;

        static {
            int[] iArr = new int[ContentType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType = iArr;
            try {
                iArr[ContentType.APPLICATION_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_XML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_PLAIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ordinal()];
        if (i == 1) {
            return "application/json";
        }
        if (i == 2) {
            return "text/html";
        }
        if (i == 3) {
            return "text/xml";
        }
        if (i == 4) {
            return "text/plain";
        }
        return "";
    }

    static ContentType fromString(String str) {
        if (str == null) {
            return UNKNOWN;
        }
        str.hashCode();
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
}
