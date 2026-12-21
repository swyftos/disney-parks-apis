package com.disney.id.android.services;

import androidx.annotation.Keep;
import com.disney.id.android.Guest;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p165m6.k;
import p314y0.e;

/* JADX INFO: compiled from: GCResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJn\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010)R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u00103R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u00107R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010)R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/disney/id/android/services/GCError;", "", "", "code", "category", "inputName", "errorId", "Ljava/util/Date;", "timestamp", "Lm6/k;", Guest.DATA, "developerMessage", "Lcom/disney/id/android/services/GCErrorContent;", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Lm6/k;Ljava/lang/String;Lcom/disney/id/android/services/GCErrorContent;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/Date;", "component6", "()Lm6/k;", "component7", "component8", "()Lcom/disney/id/android/services/GCErrorContent;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Lm6/k;Ljava/lang/String;Lcom/disney/id/android/services/GCErrorContent;)Lcom/disney/id/android/services/GCError;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "setCode", "(Ljava/lang/String;)V", "getCategory", "setCategory", "getInputName", "setInputName", "getErrorId", "setErrorId", "Ljava/util/Date;", "getTimestamp", "setTimestamp", "(Ljava/util/Date;)V", "Lm6/k;", "getData", "setData", "(Lm6/k;)V", "getDeveloperMessage", "setDeveloperMessage", "Lcom/disney/id/android/services/GCErrorContent;", "getContent", "setContent", "(Lcom/disney/id/android/services/GCErrorContent;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class GCError {
    private String category;
    private String code;
    private GCErrorContent content;
    private k data;
    private String developerMessage;
    private String errorId;
    private String inputName;
    private Date timestamp;

    public GCError(String str, String str2, String str3, String str4, Date date, k kVar, String str5, GCErrorContent content) {
        C4448t.f(content, "content");
        this.code = str;
        this.category = str2;
        this.inputName = str3;
        this.errorId = str4;
        this.timestamp = date;
        this.data = kVar;
        this.developerMessage = str5;
        this.content = content;
    }

    public static /* synthetic */ GCError copy$default(GCError gCError, String str, String str2, String str3, String str4, Date date, k kVar, String str5, GCErrorContent gCErrorContent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gCError.code;
        }
        if ((i10 & 2) != 0) {
            str2 = gCError.category;
        }
        if ((i10 & 4) != 0) {
            str3 = gCError.inputName;
        }
        if ((i10 & 8) != 0) {
            str4 = gCError.errorId;
        }
        if ((i10 & 16) != 0) {
            date = gCError.timestamp;
        }
        if ((i10 & 32) != 0) {
            kVar = gCError.data;
        }
        if ((i10 & 64) != 0) {
            str5 = gCError.developerMessage;
        }
        if ((i10 & 128) != 0) {
            gCErrorContent = gCError.content;
        }
        String str6 = str5;
        GCErrorContent gCErrorContent2 = gCErrorContent;
        Date date2 = date;
        k kVar2 = kVar;
        return gCError.copy(str, str2, str3, str4, date2, kVar2, str6, gCErrorContent2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInputName() {
        return this.inputName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorId() {
        return this.errorId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final k getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GCErrorContent getContent() {
        return this.content;
    }

    public final GCError copy(String code, String category, String inputName, String errorId, Date timestamp, k data, String developerMessage, GCErrorContent content) {
        C4448t.f(content, "content");
        return new GCError(code, category, inputName, errorId, timestamp, data, developerMessage, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GCError)) {
            return false;
        }
        GCError gCError = (GCError) other;
        return C4448t.a(this.code, gCError.code) && C4448t.a(this.category, gCError.category) && C4448t.a(this.inputName, gCError.inputName) && C4448t.a(this.errorId, gCError.errorId) && C4448t.a(this.timestamp, gCError.timestamp) && C4448t.a(this.data, gCError.data) && C4448t.a(this.developerMessage, gCError.developerMessage) && C4448t.a(this.content, gCError.content);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCode() {
        return this.code;
    }

    public final GCErrorContent getContent() {
        return this.content;
    }

    public final k getData() {
        return this.data;
    }

    public final String getDeveloperMessage() {
        return this.developerMessage;
    }

    public final String getErrorId() {
        return this.errorId;
    }

    public final String getInputName() {
        return this.inputName;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inputName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Date date = this.timestamp;
        int iHashCode5 = (iHashCode4 + (date == null ? 0 : date.hashCode())) * 31;
        k kVar = this.data;
        int iHashCode6 = (iHashCode5 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        String str5 = this.developerMessage;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.content.hashCode();
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setContent(GCErrorContent gCErrorContent) {
        C4448t.f(gCErrorContent, "<set-?>");
        this.content = gCErrorContent;
    }

    public final void setData(k kVar) {
        this.data = kVar;
    }

    public final void setDeveloperMessage(String str) {
        this.developerMessage = str;
    }

    public final void setErrorId(String str) {
        this.errorId = str;
    }

    public final void setInputName(String str) {
        this.inputName = str;
    }

    public final void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public String toString() {
        return "GCError(code=" + this.code + ", category=" + this.category + ", inputName=" + this.inputName + ", errorId=" + this.errorId + ", timestamp=" + this.timestamp + ", data=" + this.data + ", developerMessage=" + this.developerMessage + ", content=" + this.content + ")";
    }
}
