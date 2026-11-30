package com.disney.wdpro.httpclient.authentication.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplication;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "clientId", "isInformationRequired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getClientId", "()Z", "equals", "other", "hashCode", "", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyApplication {
    private final String clientId;
    private final String id;
    private final boolean isInformationRequired;

    public DisneyApplication(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(str2, "clientId");
        this.id = str;
        this.clientId = str2;
        this.isInformationRequired = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        String str = this.id;
        DisneyApplication disneyApplication = other instanceof DisneyApplication ? (DisneyApplication) other : null;
        return Intrinsics.areEqual(str, disneyApplication != null ? disneyApplication.id : null);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    /* JADX INFO: renamed from: isInformationRequired, reason: from getter */
    public final boolean getIsInformationRequired() {
        return this.isInformationRequired;
    }
}
