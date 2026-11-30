package com.coroutines.sse.models.appobjectdata;

import com.coroutines.sse.models.IAppObjectData;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006&"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/InAuthenticateAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "deviceToken", "confirmationId", "response", "priority", "eventId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationId", "()Ljava/lang/String;", "setConfirmationId", "(Ljava/lang/String;)V", "getDeviceToken", "setDeviceToken", "getEventId", "setEventId", "getPriority", "setPriority", "getResponse", "setResponse", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class InAuthenticateAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Ѱ047004700470ѰѰѰ, reason: contains not printable characters */
    public static int f865047004700470 = 0;

    /* JADX INFO: renamed from: Ѱ0470Ѱ0470ѰѰѰ, reason: contains not printable characters */
    public static int f86604700470 = 2;

    /* JADX INFO: renamed from: ѰѰ04700470ѰѰѰ, reason: contains not printable characters */
    public static int f86704700470 = 38;

    /* JADX INFO: renamed from: ѰѰѰѰ0470ѰѰ, reason: contains not printable characters */
    public static int f8680470 = 1;

    @Nullable
    private String confirmationId;

    @Nullable
    private String deviceToken;

    @Nullable
    private String eventId;

    @Nullable
    private String priority;

    @Nullable
    private String response;

    @Nullable
    private String type;

    public InAuthenticateAppObjData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ InAuthenticateAppObjData copy$default(InAuthenticateAppObjData inAuthenticateAppObjData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inAuthenticateAppObjData.getType();
        }
        if ((i & 2) != 0) {
            str2 = inAuthenticateAppObjData.deviceToken;
        }
        if ((i & 4) != 0) {
            str3 = inAuthenticateAppObjData.confirmationId;
        }
        if ((i & 8) != 0) {
            str4 = inAuthenticateAppObjData.response;
        }
        if ((i & 16) != 0) {
            str5 = inAuthenticateAppObjData.priority;
        }
        if ((i & 32) != 0) {
            str6 = inAuthenticateAppObjData.eventId;
        }
        int iM12700470 = f86704700470 + m12700470();
        int i2 = f86704700470;
        int i3 = iM12700470 * i2;
        int i4 = f86604700470;
        if (((f8680470 + i2) * i2) % i4 != m126904700470()) {
            f86704700470 = 76;
            f865047004700470 = 18;
        }
        if (i3 % i4 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = 32;
        }
        String str7 = str5;
        String str8 = str6;
        return inAuthenticateAppObjData.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: Ѱ04700470ѰѰѰѰ, reason: contains not printable characters */
    public static int m126704700470() {
        return 9;
    }

    /* JADX INFO: renamed from: Ѱ0470ѰѰ0470ѰѰ, reason: contains not printable characters */
    public static int m126804700470() {
        return 2;
    }

    /* JADX INFO: renamed from: ѰѰ0470Ѱ0470ѰѰ, reason: contains not printable characters */
    public static int m126904700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰѰ0470ѰѰѰ, reason: contains not printable characters */
    public static int m12700470() {
        return 1;
    }

    @Nullable
    public final String component1() {
        String type = getType();
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            f86704700470 = 0;
            f865047004700470 = 30;
        }
        return type;
    }

    @Nullable
    public final String component2() {
        int i = f86704700470;
        if (((f8680470 + i) * i) % f86604700470 != f865047004700470) {
            f86704700470 = 80;
            f865047004700470 = 10;
            if ((80 * (m12700470() + 80)) % f86604700470 != 0) {
                f86704700470 = 45;
                f865047004700470 = 33;
            }
        }
        return this.deviceToken;
    }

    @Nullable
    public final String component3() {
        int i = f86704700470;
        int i2 = f8680470;
        int i3 = f86604700470;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f86704700470 = 8;
                f865047004700470 = m126704700470();
            }
            f86704700470 = m126704700470();
            f865047004700470 = 91;
        }
        return this.confirmationId;
    }

    @Nullable
    public final String component4() {
        int i = f86704700470;
        if (((f8680470 + i) * i) % f86604700470 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        int i2 = f86704700470;
        if (((f8680470 + i2) * i2) % f86604700470 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        return this.response;
    }

    @Nullable
    public final String component5() {
        String str = this.priority;
        int i = f86704700470;
        int i2 = f8680470 + i;
        if (((i + m12700470()) * f86704700470) % f86604700470 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        if ((i2 * f86704700470) % f86604700470 != f865047004700470) {
            f86704700470 = 75;
            f865047004700470 = m126704700470();
        }
        return str;
    }

    @Nullable
    public final String component6() {
        String str = this.eventId;
        int i = f86704700470;
        if ((i * (f8680470 + i)) % m126804700470() != 0) {
            int iM126704700470 = m126704700470();
            f86704700470 = iM126704700470;
            if (((f8680470 + iM126704700470) * iM126704700470) % f86604700470 != f865047004700470) {
                f86704700470 = 47;
                f865047004700470 = m126704700470();
            }
            f865047004700470 = m126704700470();
        }
        return str;
    }

    @NotNull
    public final InAuthenticateAppObjData copy(@Nullable String type, @Nullable String deviceToken, @Nullable String confirmationId, @Nullable String response, @Nullable String priority, @Nullable String eventId) {
        InAuthenticateAppObjData inAuthenticateAppObjData = new InAuthenticateAppObjData(type, deviceToken, confirmationId, response, priority, eventId);
        int i = f86704700470;
        int i2 = f8680470;
        int i3 = i * (i + i2);
        int i4 = f86604700470;
        if (i3 % i4 != 0) {
            f86704700470 = 81;
            f865047004700470 = 54;
        }
        int i5 = f86704700470;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f86704700470 = m126704700470();
            f865047004700470 = 79;
        }
        return inAuthenticateAppObjData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAuthenticateAppObjData)) {
            return false;
        }
        InAuthenticateAppObjData inAuthenticateAppObjData = (InAuthenticateAppObjData) other;
        if (!Intrinsics.areEqual(getType(), inAuthenticateAppObjData.getType())) {
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceToken, inAuthenticateAppObjData.deviceToken)) {
            int i = f86704700470;
            if (((f8680470 + i) * i) % f86604700470 != m126904700470()) {
                f86704700470 = m126704700470();
                f865047004700470 = 47;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.confirmationId, inAuthenticateAppObjData.confirmationId) || !Intrinsics.areEqual(this.response, inAuthenticateAppObjData.response) || !Intrinsics.areEqual(this.priority, inAuthenticateAppObjData.priority)) {
            return false;
        }
        int i2 = f86704700470;
        if (((f8680470 + i2) * i2) % f86604700470 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        return Intrinsics.areEqual(this.eventId, inAuthenticateAppObjData.eventId);
    }

    @Nullable
    public final String getConfirmationId() {
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        return this.confirmationId;
    }

    @Nullable
    public final String getDeviceToken() {
        int i = f86704700470;
        int iM12700470 = i * (m12700470() + i);
        int i2 = f86604700470;
        if (iM12700470 % i2 != 0) {
            int i3 = f86704700470;
            if ((i3 * (f8680470 + i3)) % i2 != 0) {
                f86704700470 = 62;
                f865047004700470 = m126704700470();
            }
            f86704700470 = 78;
            f865047004700470 = m126704700470();
        }
        return this.deviceToken;
    }

    @Nullable
    public final String getEventId() {
        int iM126704700470 = m126704700470();
        int i = f8680470;
        int i2 = f86704700470;
        if ((i2 * (m12700470() + i2)) % f86604700470 != 0) {
            f86704700470 = 14;
            f865047004700470 = 78;
        }
        if (((iM126704700470 + i) * m126704700470()) % f86604700470 != f865047004700470) {
            f86704700470 = 42;
            f865047004700470 = m126704700470();
        }
        return this.eventId;
    }

    @Nullable
    public final String getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getResponse() {
        int iM126704700470 = m126704700470();
        if ((iM126704700470 * (f8680470 + iM126704700470)) % f86604700470 != 0) {
            f86704700470 = 41;
            f865047004700470 = m126704700470();
        }
        return this.response;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    @Nullable
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = (getType() == null ? 0 : getType().hashCode()) * 31;
        String str = this.deviceToken;
        int i = f86704700470;
        if (((f8680470 + i) * i) % f86604700470 != f865047004700470) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : this.deviceToken.hashCode())) * 31;
        String str2 = this.confirmationId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.response;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.priority;
        if (str4 == null) {
            int iM126704700470 = m126704700470();
            if ((iM126704700470 * (f8680470 + iM126704700470)) % f86604700470 != 0) {
                f86704700470 = 94;
                f865047004700470 = 63;
            }
            iHashCode = 0;
        } else {
            iHashCode = str4.hashCode();
        }
        int i2 = (iHashCode5 + iHashCode) * 31;
        String str5 = this.eventId;
        return i2 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setConfirmationId(@Nullable String str) {
        int i = f86704700470;
        if ((i * (m12700470() + i)) % m126804700470() != 0) {
            int iM126704700470 = m126704700470();
            f86704700470 = iM126704700470;
            f865047004700470 = 9;
            if ((iM126704700470 * (f8680470 + iM126704700470)) % f86604700470 != 0) {
                f86704700470 = 24;
                f865047004700470 = m126704700470();
            }
        }
        this.confirmationId = str;
    }

    public final void setDeviceToken(@Nullable String str) {
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            f86704700470 = 8;
            f865047004700470 = 49;
        }
        this.deviceToken = str;
    }

    public final void setEventId(@Nullable String str) {
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            int iM126704700470 = m126704700470();
            f86704700470 = iM126704700470;
            f865047004700470 = 40;
            if (((iM126704700470 + m12700470()) * f86704700470) % f86604700470 != m126904700470()) {
                f86704700470 = m126704700470();
                f865047004700470 = m126704700470();
            }
        }
        this.eventId = str;
    }

    public final void setPriority(@Nullable String str) {
        int iM12700470 = f86704700470 + m12700470();
        int i = f86704700470;
        int i2 = f86604700470;
        if ((iM12700470 * i) % i2 != f865047004700470) {
            if ((i * (f8680470 + i)) % i2 != 0) {
                f86704700470 = 55;
                f865047004700470 = 5;
            }
            f86704700470 = 32;
            f865047004700470 = 26;
        }
        this.priority = str;
    }

    public final void setResponse(@Nullable String str) {
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            f86704700470 = 69;
            f865047004700470 = m126704700470();
        }
        this.response = str;
        int i2 = f86704700470;
        if (((f8680470 + i2) * i2) % f86604700470 != f865047004700470) {
            f86704700470 = 70;
            f865047004700470 = 14;
        }
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    public void setType(@Nullable String str) {
        int i = f86704700470;
        if ((i * (f8680470 + i)) % m126804700470() != 0) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        this.type = str;
        int i2 = f86704700470;
        if ((i2 * (f8680470 + i2)) % f86604700470 != 0) {
            f86704700470 = 21;
            f865047004700470 = 1;
        }
    }

    @NotNull
    public String toString() {
        String type = getType();
        String str = this.deviceToken;
        String str2 = this.confirmationId;
        String str3 = this.response;
        int i = f86704700470;
        if ((i * (f8680470 + i)) % f86604700470 != 0) {
            f86704700470 = m126704700470();
            f865047004700470 = m126704700470();
        }
        return "InAuthenticateAppObjData(type=" + type + ", deviceToken=" + str + ", confirmationId=" + str2 + ", response=" + str3 + ", priority=" + this.priority + ", eventId=" + this.eventId + ")";
    }

    public InAuthenticateAppObjData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.type = str;
        this.deviceToken = str2;
        this.confirmationId = str3;
        this.response = str4;
        this.priority = str5;
        this.eventId = str6;
    }

    public /* synthetic */ InAuthenticateAppObjData(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
