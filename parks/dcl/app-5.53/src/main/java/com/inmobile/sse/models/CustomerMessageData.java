package com.inmobile.sse.models;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/CustomerMessageData;", "Ljava/io/Serializable;", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "", EventKeys.DATA, "Lcom/inmobile/sse/models/ConfirmationData;", "priority", "(Ljava/lang/String;Lcom/inmobile/sse/models/ConfirmationData;Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "getData", "()Lcom/inmobile/sse/models/ConfirmationData;", "getPriority", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CustomerMessageData implements Serializable {
    private final String contentType;
    private final ConfirmationData data;
    private final String priority;

    public CustomerMessageData(String str, ConfirmationData confirmationData, String str2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(confirmationData, EventKeys.DATA);
        this.contentType = str;
        this.data = confirmationData;
        this.priority = str2;
    }

    public static /* synthetic */ CustomerMessageData copy$default(CustomerMessageData customerMessageData, String str, ConfirmationData confirmationData, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerMessageData.contentType;
        }
        int iM788044F044F044F = m788044F044F044F();
        int iM787044F044F044F044F = (iM788044F044F044F * (m787044F044F044F044F() + iM788044F044F044F)) % m790044F044F();
        if ((i & 2) != 0) {
            confirmationData = customerMessageData.data;
        }
        int iM788044F044F044F2 = m788044F044F044F();
        int iM787044F044F044F044F2 = (iM788044F044F044F2 * (m787044F044F044F044F() + iM788044F044F044F2)) % m790044F044F();
        if ((i & 4) != 0) {
            str2 = customerMessageData.priority;
        }
        return customerMessageData.copy(str, confirmationData, str2);
    }

    /* JADX INFO: renamed from: я044F044F044Fяя044F, reason: contains not printable characters */
    public static int m787044F044F044F044F() {
        return 1;
    }

    /* JADX INFO: renamed from: я044Fя044Fяя044F, reason: contains not printable characters */
    public static int m788044F044F044F() {
        return 62;
    }

    /* JADX INFO: renamed from: яя044F044Fяя044F, reason: contains not printable characters */
    public static int m789044F044F044F() {
        return 0;
    }

    /* JADX INFO: renamed from: яяяя044Fя044F, reason: contains not printable characters */
    public static int m790044F044F() {
        return 2;
    }

    public final String component1() {
        if (((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F() != m789044F044F044F()) {
            int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
            m789044F044F044F();
        }
        return this.contentType;
    }

    public final ConfirmationData component2() {
        ConfirmationData confirmationData = this.data;
        int iM788044F044F044F = m788044F044F044F();
        int iM787044F044F044F044F = (iM788044F044F044F * (m787044F044F044F044F() + iM788044F044F044F)) % m790044F044F();
        return confirmationData;
    }

    public final String component3() {
        if (((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F() != m789044F044F044F()) {
            int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
            m789044F044F044F();
        }
        return this.priority;
    }

    public final CustomerMessageData copy(String contentType, ConfirmationData data, String priority) {
        Intrinsics.checkNotNullParameter(contentType, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        return new CustomerMessageData(contentType, data, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F() != m789044F044F044F()) {
            int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
            m789044F044F044F();
        }
        if (!(other instanceof CustomerMessageData)) {
            return false;
        }
        CustomerMessageData customerMessageData = (CustomerMessageData) other;
        return Intrinsics.areEqual(this.contentType, customerMessageData.contentType) && Intrinsics.areEqual(this.data, customerMessageData.data) && Intrinsics.areEqual(this.priority, customerMessageData.priority);
    }

    public final String getContentType() {
        String str = this.contentType;
        if (((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F() != m789044F044F044F()) {
            int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
            m789044F044F044F();
        }
        return str;
    }

    public final ConfirmationData getData() {
        if (((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F() != m789044F044F044F()) {
            int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
            m789044F044F044F();
        }
        return this.data;
    }

    public final String getPriority() {
        String str = this.priority;
        int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
        int iM788044F044F044F2 = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
        m789044F044F044F();
        m789044F044F044F();
        return str;
    }

    public int hashCode() {
        int iHashCode = (this.contentType.hashCode() * 31) + this.data.hashCode();
        int iM788044F044F044F = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
        m789044F044F044F();
        int i = iHashCode * 31;
        String str = this.priority;
        int iHashCode2 = i + (str == null ? 0 : str.hashCode());
        int iM788044F044F044F2 = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
        m789044F044F044F();
        return iHashCode2;
    }

    public String toString() {
        int iM788044F044F044F = m788044F044F044F();
        int iM788044F044F044F2 = ((m788044F044F044F() + m787044F044F044F044F()) * m788044F044F044F()) % m790044F044F();
        m789044F044F044F();
        int iM787044F044F044F044F = (iM788044F044F044F * (m787044F044F044F044F() + iM788044F044F044F)) % m790044F044F();
        return "CustomerMessageData(contentType=" + this.contentType + ", data=" + this.data + ", priority=" + this.priority + ")";
    }
}
