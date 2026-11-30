package com.coroutines.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/CustomerMessageData;", "Ljava/io/Serializable;", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/ConfirmationData;", "priority", "(Ljava/lang/String;Lcom/inmobile/sse/models/ConfirmationData;Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "getData", "()Lcom/inmobile/sse/models/ConfirmationData;", "getPriority", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CustomerMessageData implements Serializable {

    @NotNull
    private final String contentType;

    @NotNull
    private final ConfirmationData data;

    @Nullable
    private final String priority;

    public CustomerMessageData(@NotNull String str, @NotNull ConfirmationData confirmationData, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(confirmationData, "data");
        this.contentType = str;
        this.data = confirmationData;
        this.priority = str2;
    }

    public static /* synthetic */ CustomerMessageData copy$default(CustomerMessageData customerMessageData, String str, ConfirmationData confirmationData, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerMessageData.contentType;
        }
        int iM1097044F044F044F = m1097044F044F044F();
        int iM1096044F044F044F044F = (iM1097044F044F044F * (m1096044F044F044F044F() + iM1097044F044F044F)) % m1099044F044F();
        if ((i & 2) != 0) {
            confirmationData = customerMessageData.data;
        }
        int iM1097044F044F044F2 = m1097044F044F044F();
        int iM1096044F044F044F044F2 = (iM1097044F044F044F2 * (m1096044F044F044F044F() + iM1097044F044F044F2)) % m1099044F044F();
        if ((i & 4) != 0) {
            str2 = customerMessageData.priority;
        }
        return customerMessageData.copy(str, confirmationData, str2);
    }

    /* JADX INFO: renamed from: я044F044F044Fяя044F, reason: contains not printable characters */
    public static int m1096044F044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044Fяя044F, reason: contains not printable characters */
    public static int m1097044F044F044F() {
        return 62;
    }

    /* JADX INFO: renamed from: яя044F044Fяя044F, reason: contains not printable characters */
    public static int m1098044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яяяя044Fя044F, reason: contains not printable characters */
    public static int m1099044F044F() {
        return 2;
    }

    @NotNull
    public final String component1() {
        if (((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F() != m1098044F044F044F()) {
            int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
            m1098044F044F044F();
        }
        return this.contentType;
    }

    @NotNull
    public final ConfirmationData component2() {
        ConfirmationData confirmationData = this.data;
        int iM1097044F044F044F = m1097044F044F044F();
        int iM1096044F044F044F044F = (iM1097044F044F044F * (m1096044F044F044F044F() + iM1097044F044F044F)) % m1099044F044F();
        return confirmationData;
    }

    @Nullable
    public final String component3() {
        if (((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F() != m1098044F044F044F()) {
            int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
            m1098044F044F044F();
        }
        return this.priority;
    }

    @NotNull
    public final CustomerMessageData copy(@NotNull String contentType, @NotNull ConfirmationData data, @Nullable String priority) {
        Intrinsics.checkNotNullParameter(contentType, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, "data");
        return new CustomerMessageData(contentType, data, priority);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F() != m1098044F044F044F()) {
            int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
            m1098044F044F044F();
        }
        if (!(other instanceof CustomerMessageData)) {
            return false;
        }
        CustomerMessageData customerMessageData = (CustomerMessageData) other;
        return Intrinsics.areEqual(this.contentType, customerMessageData.contentType) && Intrinsics.areEqual(this.data, customerMessageData.data) && Intrinsics.areEqual(this.priority, customerMessageData.priority);
    }

    @NotNull
    public final String getContentType() {
        String str = this.contentType;
        if (((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F() != m1098044F044F044F()) {
            int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
            m1098044F044F044F();
        }
        return str;
    }

    @NotNull
    public final ConfirmationData getData() {
        if (((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F() != m1098044F044F044F()) {
            int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
            m1098044F044F044F();
        }
        return this.data;
    }

    @Nullable
    public final String getPriority() {
        String str = this.priority;
        int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
        int iM1097044F044F044F2 = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
        m1098044F044F044F();
        m1098044F044F044F();
        return str;
    }

    public int hashCode() {
        int iHashCode = (this.contentType.hashCode() * 31) + this.data.hashCode();
        int iM1097044F044F044F = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
        m1098044F044F044F();
        int i = iHashCode * 31;
        String str = this.priority;
        int iHashCode2 = i + (str == null ? 0 : str.hashCode());
        int iM1097044F044F044F2 = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
        m1098044F044F044F();
        return iHashCode2;
    }

    @NotNull
    public String toString() {
        int iM1097044F044F044F = m1097044F044F044F();
        int iM1097044F044F044F2 = ((m1097044F044F044F() + m1096044F044F044F044F()) * m1097044F044F044F()) % m1099044F044F();
        m1098044F044F044F();
        int iM1096044F044F044F044F = (iM1097044F044F044F * (m1096044F044F044F044F() + iM1097044F044F044F)) % m1099044F044F();
        return "CustomerMessageData(contentType=" + this.contentType + ", data=" + this.data + ", priority=" + this.priority + ")";
    }
}
