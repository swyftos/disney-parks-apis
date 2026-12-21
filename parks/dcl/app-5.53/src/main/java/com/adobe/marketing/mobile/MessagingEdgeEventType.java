package com.adobe.marketing.mobile;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum MessagingEdgeEventType {
    PUSH_APPLICATION_OPENED(4),
    PUSH_CUSTOM_ACTION(5),
    DISMISS(6),
    INTERACT(7),
    TRIGGER(8),
    DISPLAY(9),
    DISQUALIFY(10),
    SUPPRESS_DISPLAY(11);

    static final String PROPOSITION_EVENT_TYPE_DISMISS = "dismiss";
    static final String PROPOSITION_EVENT_TYPE_DISMISS_STRING = "decisioning.propositionDismiss";
    static final String PROPOSITION_EVENT_TYPE_DISPLAY = "display";
    static final String PROPOSITION_EVENT_TYPE_DISPLAY_STRING = "decisioning.propositionDisplay";
    static final String PROPOSITION_EVENT_TYPE_DISQUALIFY = "disqualify";
    static final String PROPOSITION_EVENT_TYPE_DISQUALIFY_STRING = "decisioning.propositionDisqualify";
    static final String PROPOSITION_EVENT_TYPE_INTERACT = "interact";
    static final String PROPOSITION_EVENT_TYPE_INTERACT_STRING = "decisioning.propositionInteract";
    static final String PROPOSITION_EVENT_TYPE_SUPPRESS_DISPLAY = "suppressDisplay";
    static final String PROPOSITION_EVENT_TYPE_SUPPRESS_DISPLAY_STRING = "decisioning.propositionSuppressDisplay";
    static final String PROPOSITION_EVENT_TYPE_TRIGGER = "trigger";
    static final String PROPOSITION_EVENT_TYPE_TRIGGER_STRING = "decisioning.propositionTrigger";
    static final String PUSH_NOTIFICATION_EVENT_TYPE_STRING_CUSTOM_ACTION = "pushTracking.customAction";
    static final String PUSH_NOTIFICATION_EVENT_TYPE_STRING_OPENED = "pushTracking.applicationOpened";
    final int value;

    MessagingEdgeEventType(int i) {
        this.value = i;
    }

    @Deprecated
    public int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MessagingEdgeEventType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType;

        static {
            int[] iArr = new int[MessagingEdgeEventType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType = iArr;
            try {
                iArr[MessagingEdgeEventType.DISMISS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.INTERACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.TRIGGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.DISPLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.DISQUALIFY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.SUPPRESS_DISPLAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.PUSH_APPLICATION_OPENED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[MessagingEdgeEventType.PUSH_CUSTOM_ACTION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public String getPropositionEventType() {
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[ordinal()]) {
            case 1:
                return "dismiss";
            case 2:
                return PROPOSITION_EVENT_TYPE_INTERACT;
            case 3:
                return PROPOSITION_EVENT_TYPE_TRIGGER;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return PROPOSITION_EVENT_TYPE_DISPLAY;
            case 5:
                return PROPOSITION_EVENT_TYPE_DISQUALIFY;
            case 6:
                return PROPOSITION_EVENT_TYPE_SUPPRESS_DISPLAY;
            default:
                return "";
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$MessagingEdgeEventType[ordinal()]) {
            case 1:
                return PROPOSITION_EVENT_TYPE_DISMISS_STRING;
            case 2:
                return PROPOSITION_EVENT_TYPE_INTERACT_STRING;
            case 3:
                return PROPOSITION_EVENT_TYPE_TRIGGER_STRING;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return PROPOSITION_EVENT_TYPE_DISPLAY_STRING;
            case 5:
                return PROPOSITION_EVENT_TYPE_DISQUALIFY_STRING;
            case 6:
                return PROPOSITION_EVENT_TYPE_SUPPRESS_DISPLAY_STRING;
            case 7:
                return PUSH_NOTIFICATION_EVENT_TYPE_STRING_OPENED;
            case 8:
                return PUSH_NOTIFICATION_EVENT_TYPE_STRING_CUSTOM_ACTION;
            default:
                return super.toString();
        }
    }
}
