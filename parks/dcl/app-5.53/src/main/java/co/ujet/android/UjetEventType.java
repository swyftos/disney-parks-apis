package co.ujet.android;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum UjetEventType {
    EmailClicked("Email Clicked"),
    EmailSubmitted("Email Submitted"),
    SessionResumed("Session Resumed"),
    SessionPaused("Session Paused"),
    SessionCreated("Session Created"),
    SessionEnded("Session Ended"),
    SdkTerminated("Sdk Terminated"),
    ContentCardClicked("Content Card Clicked"),
    ContentCardButtonClicked("Content Card Button Clicked"),
    QuickReplyClicked("Quick Reply Clicked"),
    MessageLinkClicked("Message Link Clicked");

    private String value;

    UjetEventType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
