package com.go.disney.disneycruise.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobePushNotificationMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/util/AdobePushNotificationMessage;", "", "", "title", "body", "bigStyleText", "mobileEventKey", "mediaAttachmentUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getBody", "getBigStyleText", "getMobileEventKey", "getMediaAttachmentUrl", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdobePushNotificationMessage {
    private final String bigStyleText;
    private final String body;
    private final String mediaAttachmentUrl;
    private final String mobileEventKey;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdobePushNotificationMessage)) {
            return false;
        }
        AdobePushNotificationMessage adobePushNotificationMessage = (AdobePushNotificationMessage) other;
        return Intrinsics.areEqual(this.title, adobePushNotificationMessage.title) && Intrinsics.areEqual(this.body, adobePushNotificationMessage.body) && Intrinsics.areEqual(this.bigStyleText, adobePushNotificationMessage.bigStyleText) && Intrinsics.areEqual(this.mobileEventKey, adobePushNotificationMessage.mobileEventKey) && Intrinsics.areEqual(this.mediaAttachmentUrl, adobePushNotificationMessage.mediaAttachmentUrl);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + this.bigStyleText.hashCode()) * 31) + this.mobileEventKey.hashCode()) * 31) + this.mediaAttachmentUrl.hashCode();
    }

    public String toString() {
        return "AdobePushNotificationMessage(title=" + this.title + ", body=" + this.body + ", bigStyleText=" + this.bigStyleText + ", mobileEventKey=" + this.mobileEventKey + ", mediaAttachmentUrl=" + this.mediaAttachmentUrl + ')';
    }

    public AdobePushNotificationMessage(String title, String body, String bigStyleText, String mobileEventKey, String mediaAttachmentUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(bigStyleText, "bigStyleText");
        Intrinsics.checkNotNullParameter(mobileEventKey, "mobileEventKey");
        Intrinsics.checkNotNullParameter(mediaAttachmentUrl, "mediaAttachmentUrl");
        this.title = title;
        this.body = body;
        this.bigStyleText = bigStyleText;
        this.mobileEventKey = mobileEventKey;
        this.mediaAttachmentUrl = mediaAttachmentUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getBigStyleText() {
        return this.bigStyleText;
    }

    public final String getMobileEventKey() {
        return this.mobileEventKey;
    }

    public final String getMediaAttachmentUrl() {
        return this.mediaAttachmentUrl;
    }
}
