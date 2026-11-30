package com.disney.wdpro.httpclient.authentication.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LogoutReminderResponse {
    private String code;
    private LogoutReminderData data;
    private String msg;

    public static class LogoutReminderData {
        private String popupMessageContent;
        private boolean popupOn;

        public String getPopupMessageContent() {
            return this.popupMessageContent;
        }

        public boolean isWaitingToReminder() {
            return this.popupOn;
        }

        public void setPopupMessageContent(String str) {
            this.popupMessageContent = str;
        }

        public void setWaitingToReminder(boolean z) {
            this.popupOn = z;
        }
    }

    public String getCode() {
        return this.code;
    }

    public LogoutReminderData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setData(LogoutReminderData logoutReminderData) {
        this.data = logoutReminderData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
