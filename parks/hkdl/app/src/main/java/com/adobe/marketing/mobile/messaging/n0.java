package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum n0 {
    UNKNOWN(0),
    HTML_CONTENT(1),
    JSON_CONTENT(2),
    RULESET(3),
    INAPP(4),
    FEED(5),
    NATIVE_ALERT(6),
    DEFAULT_CONTENT(7),
    CONTENT_CARD(8),
    EVENT_HISTORY_OPERATION(9);

    private final int value;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[n0.values().length];
            a = iArr;
            try {
                iArr[n0.HTML_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[n0.JSON_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[n0.RULESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[n0.INAPP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[n0.FEED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[n0.NATIVE_ALERT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[n0.DEFAULT_CONTENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[n0.CONTENT_CARD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[n0.EVENT_HISTORY_OPERATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    n0(int i) {
        this.value = i;
    }

    static n0 fromString(String str) {
        if (str == null) {
            return UNKNOWN;
        }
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

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (a.a[ordinal()]) {
            case 1:
                return "https://ns.adobe.com/personalization/html-content-item";
            case 2:
                return "https://ns.adobe.com/personalization/json-content-item";
            case 3:
                return "https://ns.adobe.com/personalization/ruleset-item";
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return "https://ns.adobe.com/personalization/message/in-app";
            case 5:
                return "https://ns.adobe.com/personalization/message/feed-item";
            case 6:
                return "https://ns.adobe.com/personalization/message/native-alert";
            case 7:
                return "https://ns.adobe.com/personalization/default-content-item";
            case 8:
                return "https://ns.adobe.com/personalization/message/content-card";
            case 9:
                return "https://ns.adobe.com/personalization/eventHistoryOperation";
            default:
                return "";
        }
    }
}
