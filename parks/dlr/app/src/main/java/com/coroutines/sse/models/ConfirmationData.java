package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/inmobile/sse/models/ConfirmationData;", "Ljava/io/Serializable;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "confirmationId", "confirmationMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationId", "()Ljava/lang/String;", "getConfirmationMessage", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ConfirmationData implements Serializable {

    @NotNull
    private final String confirmationId;

    @SerializedName("message")
    @NotNull
    private final String confirmationMessage;

    @NotNull
    private final String type;

    public ConfirmationData(@NotNull String str, @NotNull String str2, @NotNull String str3) {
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
            if (((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F() != m1090044F044F044F044F()) {
                int iM1089044F044F044F044F = m1089044F044F044F044F();
                int iM1088044F044F044F044F044F = (iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F();
            }
            str2 = confirmationData.confirmationId;
        }
        if ((i & 4) != 0) {
            str3 = confirmationData.confirmationMessage;
        }
        return confirmationData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: я044F044F044F044F044Fя, reason: contains not printable characters */
    public static int m1088044F044F044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044F044F044Fя, reason: contains not printable characters */
    public static int m1089044F044F044F044F() {
        return 61;
    }

    /* JADX INFO: renamed from: яя044F044F044F044Fя, reason: contains not printable characters */
    public static int m1090044F044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яяяяяя044F, reason: contains not printable characters */
    public static int m1091044F() {
        return 2;
    }

    @NotNull
    public final String component1() {
        int iM1089044F044F044F044F = (m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F();
        int iM1089044F044F044F044F2 = m1089044F044F044F044F();
        int iM1088044F044F044F044F044F = (iM1089044F044F044F044F2 * (m1088044F044F044F044F044F() + iM1089044F044F044F044F2)) % m1091044F();
        int iM1091044F = iM1089044F044F044F044F % m1091044F();
        m1090044F044F044F044F();
        return this.type;
    }

    @NotNull
    public final String component2() {
        int iM1089044F044F044F044F = m1089044F044F044F044F();
        if ((iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F() != 0) {
            int iM1089044F044F044F044F2 = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
            m1090044F044F044F044F();
        }
        return this.confirmationId;
    }

    @NotNull
    public final String component3() {
        int iM1089044F044F044F044F = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        return this.confirmationMessage;
    }

    @NotNull
    public final ConfirmationData copy(@NotNull String type, @NotNull String confirmationId, @NotNull String confirmationMessage) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        int iM1089044F044F044F044F = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
        Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
        ConfirmationData confirmationData = new ConfirmationData(type, confirmationId, confirmationMessage);
        int iM1089044F044F044F044F2 = m1089044F044F044F044F();
        int iM1088044F044F044F044F044F = (iM1089044F044F044F044F2 * (m1088044F044F044F044F044F() + iM1089044F044F044F044F2)) % m1091044F();
        return confirmationData;
    }

    public boolean equals(@Nullable Object other) {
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
        int iM1089044F044F044F044F = m1089044F044F044F044F();
        int iM1088044F044F044F044F044F = (iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F();
        return false;
    }

    @NotNull
    public final String getConfirmationId() {
        String str = this.confirmationId;
        int iM1089044F044F044F044F = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        return str;
    }

    @NotNull
    public final String getConfirmationMessage() {
        int iM1089044F044F044F044F = m1089044F044F044F044F();
        int iM1088044F044F044F044F044F = (iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F();
        String str = this.confirmationMessage;
        int iM1089044F044F044F044F2 = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        return str;
    }

    @NotNull
    public final String getType() {
        int iM1089044F044F044F044F = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        int iM1089044F044F044F044F2 = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode();
        if (((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F() != m1090044F044F044F044F()) {
            int iM1089044F044F044F044F = m1089044F044F044F044F();
            int iM1088044F044F044F044F044F = (iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F();
        }
        return (((iHashCode * 31) + this.confirmationId.hashCode()) * 31) + this.confirmationMessage.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.type;
        int iM1089044F044F044F044F = m1089044F044F044F044F();
        int iM1089044F044F044F044F2 = ((m1089044F044F044F044F() + m1088044F044F044F044F044F()) * m1089044F044F044F044F()) % m1091044F();
        m1090044F044F044F044F();
        int iM1088044F044F044F044F044F = (iM1089044F044F044F044F * (m1088044F044F044F044F044F() + iM1089044F044F044F044F)) % m1091044F();
        return "ConfirmationData(type=" + str + ", confirmationId=" + this.confirmationId + ", confirmationMessage=" + this.confirmationMessage + ")";
    }
}
