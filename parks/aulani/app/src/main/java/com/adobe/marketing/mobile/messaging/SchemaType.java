package com.adobe.marketing.mobile.messaging;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum SchemaType {
    UNKNOWN(0),
    HTML_CONTENT(1),
    JSON_CONTENT(2),
    RULESET(3),
    INAPP(4),
    FEED(5),
    NATIVE_ALERT(6),
    DEFAULT_CONTENT(7),
    CONTENT_CARD(8),
    EVENT_HISTORY_OPERATION(9),
    INBOX(10);

    private final int value;

    SchemaType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.SchemaType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType;

        static {
            int[] iArr = new int[SchemaType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType = iArr;
            try {
                iArr[SchemaType.HTML_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.JSON_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.RULESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.INAPP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.FEED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.NATIVE_ALERT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.DEFAULT_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.CONTENT_CARD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.EVENT_HISTORY_OPERATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.INBOX.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[ordinal()]) {
            case 1:
                return "https://ns.adobe.com/personalization/html-content-item";
            case 2:
                return "https://ns.adobe.com/personalization/json-content-item";
            case 3:
                return "https://ns.adobe.com/personalization/ruleset-item";
            case 4:
                return "https://ns.adobe.com/personalization/message/in-app";
            case 5:
                return "https://ns.adobe.com/personalization/message/feed-item";
            case 6:
                return "https://ns.adobe.com/personalization/message/native-alert";
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                return "https://ns.adobe.com/personalization/default-content-item";
            case 8:
                return "https://ns.adobe.com/personalization/message/content-card";
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return "https://ns.adobe.com/personalization/eventHistoryOperation";
            case 10:
                return "https://ns.adobe.com/personalization/message/inbox";
            default:
                return "";
        }
    }

    static SchemaType fromString(String str) {
        if (str == null) {
            return UNKNOWN;
        }
        str.hashCode();
        switch (str) {
            case "https://ns.adobe.com/personalization/eventHistoryOperation":
                return EVENT_HISTORY_OPERATION;
            case "https://ns.adobe.com/personalization/default-content-item":
                return DEFAULT_CONTENT;
            case "https://ns.adobe.com/personalization/message/content-card":
                return CONTENT_CARD;
            case "https://ns.adobe.com/personalization/message/native-alert":
                return NATIVE_ALERT;
            case "https://ns.adobe.com/personalization/html-content-item":
                return HTML_CONTENT;
            case "https://ns.adobe.com/personalization/message/in-app":
                return INAPP;
            case "https://ns.adobe.com/personalization/message/inbox":
                return INBOX;
            case "https://ns.adobe.com/personalization/ruleset-item":
                return RULESET;
            case "https://ns.adobe.com/personalization/message/feed-item":
                return FEED;
            case "https://ns.adobe.com/personalization/json-content-item":
                return JSON_CONTENT;
            default:
                return UNKNOWN;
        }
    }
}
