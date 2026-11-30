package com.inmobile;

import android.util.Base64;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.inmobile.sse.models.ConfirmationData;
import com.inmobile.sse.models.CustomerMessage;
import com.inmobile.sse.models.CustomerMessageData;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J'\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R*\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR*\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR*\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00038F@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000e¨\u0006."}, d2 = {"Lcom/inmobile/InAuthenticateMessage;", "Ljava/io/Serializable;", "messageID", "", "timeStamp", "", "customerMessage", "Lcom/inmobile/sse/models/CustomerMessage;", "(Ljava/lang/String;JLcom/inmobile/sse/models/CustomerMessage;)V", "<set-?>", "confirmationID", "getConfirmationID", "()Ljava/lang/String;", "setConfirmationID$sse_stNormalRelease", "(Ljava/lang/String;)V", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "getContentType", "setContentType$sse_stNormalRelease", "getCustomerMessage", "()Lcom/inmobile/sse/models/CustomerMessage;", "date", "getDate", "setDate$sse_stNormalRelease", "message", "getMessage", "setMessage$sse_stNormalRelease", "getMessageID", "priority", "getPriority", "setPriority$sse_stNormalRelease", "getTimeStamp", "()J", "type", "getType", "setType$sse_stNormalRelease", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class InAuthenticateMessage implements Serializable {
    private String confirmationID;
    private String contentType;

    @SerializedName("message")
    private final CustomerMessage customerMessage;
    private String date;
    private transient String message;

    @SerializedName("messageId")
    private final String messageID;
    private String priority;

    @SerializedName(AnalyticsConstants.ANALYTICS_REQUEST_STRING_TIMESTAMP_KEY)
    private final long timeStamp;
    private String type;

    public InAuthenticateMessage(String messageID, long j, CustomerMessage customerMessage) {
        Intrinsics.checkNotNullParameter(messageID, "messageID");
        Intrinsics.checkNotNullParameter(customerMessage, "customerMessage");
        this.messageID = messageID;
        this.timeStamp = j;
        this.customerMessage = customerMessage;
    }

    public /* synthetic */ InAuthenticateMessage(String str, long j, CustomerMessage customerMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 0L : j, customerMessage);
    }

    public static /* synthetic */ InAuthenticateMessage copy$default(InAuthenticateMessage inAuthenticateMessage, String str, long j, CustomerMessage customerMessage, int i, Object obj) {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        if ((i & 1) != 0) {
            str = inAuthenticateMessage.messageID;
        }
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        if ((i & 2) != 0) {
            j = inAuthenticateMessage.timeStamp;
        }
        if ((i & 4) != 0) {
            customerMessage = inAuthenticateMessage.customerMessage;
        }
        return inAuthenticateMessage.copy(str, j, customerMessage);
    }

    /* JADX INFO: renamed from: к043A043A043Aкк043A, reason: contains not printable characters */
    public static int m4896043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: к043Aк043Aкк043A, reason: contains not printable characters */
    public static int m4897043A043A043A() {
        return 0;
    }

    /* JADX INFO: renamed from: кк043A043Aкк043A, reason: contains not printable characters */
    public static int m4898043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: ккк043Aкк043A, reason: contains not printable characters */
    public static int m4899043A043A() {
        return 53;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageID() {
        return this.messageID;
    }

    public final long component2() {
        long j = this.timeStamp;
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        int iM4899043A043A2 = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        return j;
    }

    public final CustomerMessage component3() {
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        return this.customerMessage;
    }

    public final InAuthenticateMessage copy(String messageID, long timeStamp, CustomerMessage customerMessage) {
        Intrinsics.checkNotNullParameter(messageID, "messageID");
        Intrinsics.checkNotNullParameter(customerMessage, "customerMessage");
        if (((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A() != m4897043A043A043A()) {
            int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
            m4897043A043A043A();
        }
        return new InAuthenticateMessage(messageID, timeStamp, customerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAuthenticateMessage)) {
            return false;
        }
        InAuthenticateMessage inAuthenticateMessage = (InAuthenticateMessage) other;
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        if (!Intrinsics.areEqual(this.messageID, inAuthenticateMessage.messageID) || this.timeStamp != inAuthenticateMessage.timeStamp) {
            return false;
        }
        CustomerMessage customerMessage = this.customerMessage;
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        return Intrinsics.areEqual(customerMessage, inAuthenticateMessage.customerMessage);
    }

    public final String getConfirmationID() {
        ConfirmationData data = this.customerMessage.getData().getData();
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        return data.getConfirmationId();
    }

    public final String getContentType() {
        CustomerMessageData data = this.customerMessage.getData();
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A2 = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        return data.getContentType();
    }

    public final CustomerMessage getCustomerMessage() {
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        int iM4899043A043A2 = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        return this.customerMessage;
    }

    public final String getDate() {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        return MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(this.timeStamp);
    }

    public final String getMessage() {
        String contentType = this.customerMessage.getData().getContentType();
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        if (!Intrinsics.areEqual(contentType, MMEConstants.TYPE_INAUTHENTICATE)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(this.customerMessage.getData().getData().getConfirmationMessage(), 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(customerMessage.d…nMessage, Base64.NO_WRAP)");
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A2 = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        return new String(bArrDecode, Charsets.UTF_8);
    }

    public final String getMessageID() {
        String str = this.messageID;
        if (((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A() != m4897043A043A043A()) {
            int iM4899043A043A = m4899043A043A();
            int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        }
        return str;
    }

    public final String getPriority() {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        CustomerMessage customerMessage = this.customerMessage;
        int iM4899043A043A2 = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        return customerMessage.getData().getPriority();
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getType() {
        CustomerMessage customerMessage = this.customerMessage;
        int iM4899043A043A = m4899043A043A() + m4898043A043A043A();
        int iM4899043A043A2 = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        int iM4899043A043A3 = (iM4899043A043A * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        return customerMessage.getType();
    }

    public int hashCode() {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        int iHashCode = (this.messageID.hashCode() * 31) + Long.hashCode(this.timeStamp);
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        return (iHashCode * 31) + this.customerMessage.hashCode();
    }

    public final void setConfirmationID$sse_stNormalRelease(String str) {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        this.confirmationID = str;
    }

    public final void setContentType$sse_stNormalRelease(String str) {
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A2 = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        this.contentType = str;
    }

    public final void setDate$sse_stNormalRelease(String str) {
        if (((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A() != m4897043A043A043A()) {
            int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
            m4897043A043A043A();
        }
        this.date = str;
    }

    public final void setMessage$sse_stNormalRelease(String str) {
        this.message = str;
        if (((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A() != m4897043A043A043A()) {
            int iM4899043A043A = m4899043A043A();
            int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        }
    }

    public final void setPriority$sse_stNormalRelease(String str) {
        int iM4899043A043A = m4899043A043A();
        int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        int iM4899043A043A2 = m4899043A043A();
        int iM4898043A043A043A2 = (iM4899043A043A2 * (m4898043A043A043A() + iM4899043A043A2)) % m4896043A043A043A043A();
        this.priority = str;
    }

    public final void setType$sse_stNormalRelease(String str) {
        int iM4899043A043A = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
        this.type = str;
        int iM4899043A043A2 = ((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A();
        m4897043A043A043A();
    }

    public String toString() {
        String str = "InAuthenticateMessage(messageID=" + this.messageID + ", timeStamp=" + this.timeStamp + ", customerMessage=" + this.customerMessage + ")";
        if (((m4899043A043A() + m4898043A043A043A()) * m4899043A043A()) % m4896043A043A043A043A() != m4897043A043A043A()) {
            int iM4899043A043A = m4899043A043A();
            int iM4898043A043A043A = (iM4899043A043A * (m4898043A043A043A() + iM4899043A043A)) % m4896043A043A043A043A();
        }
        return str;
    }
}
