package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
            static final String ACTION_DISMISS = "Dismiss";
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
