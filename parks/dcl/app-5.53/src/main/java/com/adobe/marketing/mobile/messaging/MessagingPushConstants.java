package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MessagingPushConstants {
    static final String LOG_TAG = "Messaging";

    MessagingPushConstants() {
    }

    class NotificationAction {
        static final String BUTTON_CLICKED = "Notification Button Clicked";
        static final String DISMISSED = "Notification Dismissed";
        static final String OPENED = "Notification Opened";

        private NotificationAction() {
        }
    }

    class Tracking {

        class Keys {
            static final String ACTION_ID = "actionId";
            static final String ACTION_URI = "actionUri";
            static final String MESSAGE_ID = "messageId";

            private Keys() {
            }
        }

        private Tracking() {
        }
    }
}
