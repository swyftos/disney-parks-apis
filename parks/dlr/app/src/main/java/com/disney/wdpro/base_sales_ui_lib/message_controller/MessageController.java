package com.disney.wdpro.base_sales_ui_lib.message_controller;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface MessageController {
    public static final boolean ALLOW_STATE_LOSS = true;

    public static final class MessageControllerUtil {
        private MessageControllerUtil() {
            throw new UnsupportedOperationException("Not instantiable class.");
        }

        public static void dismissMessageController(MessageController messageController, boolean z) {
            if (messageController != null) {
                messageController.dismiss(z);
            }
        }

        public static void dismissMessageController(MessageController messageController) {
            dismissMessageController(messageController, false);
        }
    }

    public interface MessageListener {
        void onNegativeButtonClick();

        void onPositiveButtonClick();
    }

    void dismiss(boolean z);

    void show();
}
