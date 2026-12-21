package com.disney.id.android.services;

import androidx.annotation.Keep;
import com.disney.id.android.OneIDError;
import java.util.ArrayList;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;
import p314y0.e;

/* JADX INFO: compiled from: GCResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u001e\u001a\u00020\u0003J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/id/android/services/GCResponseError;", "", "keyCategory", "", "transactionId", "conversationId", "errors", "", "Lcom/disney/id/android/services/GCError;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "getErrors", "()Ljava/util/List;", "setErrors", "(Ljava/util/List;)V", "getKeyCategory", "setKeyCategory", "getTransactionId", "setTransactionId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getKeyErrorCode", "getKeyErrorMessage", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class GCResponseError {

    @c("conversationId")
    private String conversationId;
    private List<GCError> errors;
    private String keyCategory;

    @c("correlationId")
    private String transactionId;

    public GCResponseError(String str, String str2, String str3, List<GCError> list) {
        this.keyCategory = str;
        this.transactionId = str2;
        this.conversationId = str3;
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GCResponseError copy$default(GCResponseError gCResponseError, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gCResponseError.keyCategory;
        }
        if ((i10 & 2) != 0) {
            str2 = gCResponseError.transactionId;
        }
        if ((i10 & 4) != 0) {
            str3 = gCResponseError.conversationId;
        }
        if ((i10 & 8) != 0) {
            list = gCResponseError.errors;
        }
        return gCResponseError.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyCategory() {
        return this.keyCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<GCError> component4() {
        return this.errors;
    }

    public final GCResponseError copy(String keyCategory, String transactionId, String conversationId, List<GCError> errors) {
        return new GCResponseError(keyCategory, transactionId, conversationId, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GCResponseError)) {
            return false;
        }
        GCResponseError gCResponseError = (GCResponseError) other;
        return C4448t.a(this.keyCategory, gCResponseError.keyCategory) && C4448t.a(this.transactionId, gCResponseError.transactionId) && C4448t.a(this.conversationId, gCResponseError.conversationId) && C4448t.a(this.errors, gCResponseError.errors);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final List<GCError> getErrors() {
        return this.errors;
    }

    public final String getKeyCategory() {
        return this.keyCategory;
    }

    public final String getKeyErrorCode() {
        String code;
        List<GCError> list = this.errors;
        if (list == null) {
            return OneIDError.UNKNOWN;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (C4448t.a(((GCError) obj).getCategory(), this.keyCategory)) {
                arrayList.add(obj);
            }
        }
        GCError gCError = (GCError) arrayList.get(0);
        return (gCError == null || (code = gCError.getCode()) == null) ? OneIDError.UNKNOWN : code;
    }

    public final String getKeyErrorMessage() {
        GCError gCError;
        GCErrorContent content;
        String developerMessage;
        List<GCError> list = this.errors;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C4448t.a(((GCError) obj).getCategory(), this.keyCategory)) {
                    arrayList.add(obj);
                }
            }
            gCError = (GCError) arrayList.get(0);
        } else {
            gCError = null;
        }
        if (gCError != null && (developerMessage = gCError.getDeveloperMessage()) != null) {
            return developerMessage;
        }
        if (gCError == null || (content = gCError.getContent()) == null) {
            return null;
        }
        return content.getText();
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        String str = this.keyCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transactionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.conversationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<GCError> list = this.errors;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setErrors(List<GCError> list) {
        this.errors = list;
    }

    public final void setKeyCategory(String str) {
        this.keyCategory = str;
    }

    public final void setTransactionId(String str) {
        this.transactionId = str;
    }

    public String toString() {
        return "GCResponseError(keyCategory=" + this.keyCategory + ", transactionId=" + this.transactionId + ", conversationId=" + this.conversationId + ", errors=" + this.errors + ")";
    }
}
