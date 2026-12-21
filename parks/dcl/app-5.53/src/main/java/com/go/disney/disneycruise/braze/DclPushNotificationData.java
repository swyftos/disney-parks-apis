package com.go.disney.disneycruise.braze;

import android.os.Bundle;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclPushNotificationData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R(\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R(\u0010\u001d\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R$\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R$\u0010\"\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R$\u0010%\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R$\u0010(\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/braze/DclPushNotificationData;", "Ljava/io/Serializable;", "Landroid/os/Bundle;", "bundle", "<init>", "(Landroid/os/Bundle;)V", "", "isVideoPushMissingAttributes", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "typeOfAlert", "getTypeOfAlert", "setTypeOfAlert", "value", "content", "getContent", "deeplinkUrl", "getDeeplinkUrl", "mobileEventKey", "getMobileEventKey", "setMobileEventKey", "title", "getTitle", "setTitle", "body", "getBody", "setBody", "experienceType", "getExperienceType", "setExperienceType", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclPushNotificationData implements Serializable {
    private String body;
    private String content;
    private String deeplinkUrl;
    private String experienceType;
    private String mobileEventKey;
    private String title;
    private String type;
    private String typeOfAlert;
    public static final int $stable = 8;

    public DclPushNotificationData(Bundle bundle) {
        this.type = bundle != null ? bundle.getString("type") : null;
        this.deeplinkUrl = bundle != null ? bundle.getString("deeplink-url") : null;
        this.content = bundle != null ? bundle.getString("content") : null;
        this.mobileEventKey = bundle != null ? bundle.getString("mobileEventKey") : null;
        this.title = bundle != null ? bundle.getString("title") : null;
        this.typeOfAlert = bundle != null ? bundle.getString("typeOfAlert") : null;
        this.body = bundle != null ? bundle.getString("body") : null;
        this.experienceType = bundle != null ? bundle.getString("experienceType") : null;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTypeOfAlert() {
        return this.typeOfAlert;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getMobileEventKey() {
        return this.mobileEventKey;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getExperienceType() {
        return this.experienceType;
    }

    public final boolean isVideoPushMissingAttributes() {
        String str;
        String str2;
        String str3 = this.type;
        return str3 == null || str3.length() == 0 || (str = this.deeplinkUrl) == null || str.length() == 0 || (str2 = this.content) == null || str2.length() == 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(DclPushNotificationData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.braze.DclPushNotificationData");
        DclPushNotificationData dclPushNotificationData = (DclPushNotificationData) other;
        if (Intrinsics.areEqual(this.type, dclPushNotificationData.type) && Intrinsics.areEqual(this.typeOfAlert, dclPushNotificationData.typeOfAlert) && Intrinsics.areEqual(this.content, dclPushNotificationData.content) && Intrinsics.areEqual(this.deeplinkUrl, dclPushNotificationData.deeplinkUrl) && Intrinsics.areEqual(this.mobileEventKey, dclPushNotificationData.mobileEventKey) && Intrinsics.areEqual(this.title, dclPushNotificationData.title) && Intrinsics.areEqual(this.body, dclPushNotificationData.body)) {
            return Intrinsics.areEqual(this.experienceType, dclPushNotificationData.experienceType);
        }
        return false;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.typeOfAlert;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.deeplinkUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.mobileEventKey;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.title;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.body;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.experienceType;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }
}
