package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/sse/models/ConfirmationData;", "Ljava/io/Serializable;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "confirmationId", "confirmationMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationId", "()Ljava/lang/String;", "getConfirmationMessage", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ConfirmationData implements Serializable {
    private final String confirmationId;

    @SerializedName("message")
    private final String confirmationMessage;
    private final String type;

    public ConfirmationData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "confirmationId");
        Intrinsics.checkNotNullParameter(str3, "confirmationMessage");
        this.type = str;
        this.confirmationId = str2;
        this.confirmationMessage = str3;
    }

    public static /* synthetic */ ConfirmationData copy$default(ConfirmationData confirmationData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = confirmationData.type;
        }
        if ((i & 2) != 0) {
            if (((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F() != m781044F044F044F044F()) {
                int iM780044F044F044F044F = m780044F044F044F044F();
                int iM779044F044F044F044F044F = (iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F();
            }
            str2 = confirmationData.confirmationId;
        }
        if ((i & 4) != 0) {
            str3 = confirmationData.confirmationMessage;
        }
        return confirmationData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: я044F044F044F044F044Fя, reason: contains not printable characters */
    public static int m779044F044F044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044F044F044Fя, reason: contains not printable characters */
    public static int m780044F044F044F044F() {
        return 61;
    }

    /* JADX INFO: renamed from: яя044F044F044F044Fя, reason: contains not printable characters */
    public static int m781044F044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яяяяяя044F, reason: contains not printable characters */
    public static int m782044F() {
        return 2;
    }

    public final String component1() {
        int iM780044F044F044F044F = (m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F();
        int iM780044F044F044F044F2 = m780044F044F044F044F();
        int iM779044F044F044F044F044F = (iM780044F044F044F044F2 * (m779044F044F044F044F044F() + iM780044F044F044F044F2)) % m782044F();
        int iM782044F = iM780044F044F044F044F % m782044F();
        m781044F044F044F044F();
        return this.type;
    }

    public final String component2() {
        int iM780044F044F044F044F = m780044F044F044F044F();
        if ((iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F() != 0) {
            int iM780044F044F044F044F2 = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
            m781044F044F044F044F();
        }
        return this.confirmationId;
    }

    public final String component3() {
        int iM780044F044F044F044F = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        return this.confirmationMessage;
    }

    public final ConfirmationData copy(String type, String confirmationId, String confirmationMessage) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        int iM780044F044F044F044F = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
        ConfirmationData confirmationData = new ConfirmationData(type, confirmationId, confirmationMessage);
        int iM780044F044F044F044F2 = m780044F044F044F044F();
        int iM779044F044F044F044F044F = (iM780044F044F044F044F2 * (m779044F044F044F044F044F() + iM780044F044F044F044F2)) % m782044F();
        return confirmationData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmationData)) {
            return false;
        }
        ConfirmationData confirmationData = (ConfirmationData) other;
        if (Intrinsics.areEqual(this.type, confirmationData.type)) {
            return Intrinsics.areEqual(this.confirmationId, confirmationData.confirmationId) && Intrinsics.areEqual(this.confirmationMessage, confirmationData.confirmationMessage);
        }
        int iM780044F044F044F044F = m780044F044F044F044F();
        int iM779044F044F044F044F044F = (iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F();
        return false;
    }

    public final String getConfirmationId() {
        String str = this.confirmationId;
        int iM780044F044F044F044F = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        return str;
    }

    public final String getConfirmationMessage() {
        int iM780044F044F044F044F = m780044F044F044F044F();
        int iM779044F044F044F044F044F = (iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F();
        String str = this.confirmationMessage;
        int iM780044F044F044F044F2 = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        return str;
    }

    public final String getType() {
        int iM780044F044F044F044F = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        int iM780044F044F044F044F2 = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode();
        if (((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F() != m781044F044F044F044F()) {
            int iM780044F044F044F044F = m780044F044F044F044F();
            int iM779044F044F044F044F044F = (iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F();
        }
        return (((iHashCode * 31) + this.confirmationId.hashCode()) * 31) + this.confirmationMessage.hashCode();
    }

    public String toString() {
        String str = this.type;
        int iM780044F044F044F044F = m780044F044F044F044F();
        int iM780044F044F044F044F2 = ((m780044F044F044F044F() + m779044F044F044F044F044F()) * m780044F044F044F044F()) % m782044F();
        m781044F044F044F044F();
        int iM779044F044F044F044F044F = (iM780044F044F044F044F * (m779044F044F044F044F044F() + iM780044F044F044F044F)) % m782044F();
        return "ConfirmationData(type=" + str + ", confirmationId=" + this.confirmationId + ", confirmationMessage=" + this.confirmationMessage + ")";
    }
}
