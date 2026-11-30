package co.ujet.android;

/* JADX INFO: loaded from: classes2.dex */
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
