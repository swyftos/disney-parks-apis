package com.disney.ix.container.unity.core.service;

import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationServiceInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/ix/container/unity/core/service/NotificationServiceInfo;", "", "", "title", "contentTitle", "", InAppMessageBase.ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getContentTitle", "I", "getIcon", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NotificationServiceInfo {
    private final String contentTitle;
    private final int icon;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationServiceInfo)) {
            return false;
        }
        NotificationServiceInfo notificationServiceInfo = (NotificationServiceInfo) other;
        return Intrinsics.areEqual(this.title, notificationServiceInfo.title) && Intrinsics.areEqual(this.contentTitle, notificationServiceInfo.contentTitle) && this.icon == notificationServiceInfo.icon;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.contentTitle.hashCode()) * 31) + Integer.hashCode(this.icon);
    }

    public String toString() {
        return "NotificationServiceInfo(title=" + this.title + ", contentTitle=" + this.contentTitle + ", icon=" + this.icon + ")";
    }

    public NotificationServiceInfo(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "contentTitle");
        this.title = str;
        this.contentTitle = str2;
        this.icon = i;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getContentTitle() {
        return this.contentTitle;
    }

    public final int getIcon() {
        return this.icon;
    }
}
