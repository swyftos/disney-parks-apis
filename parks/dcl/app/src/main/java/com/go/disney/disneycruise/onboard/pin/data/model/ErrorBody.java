package com.go.disney.disneycruise.onboard.pin.data.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorBody.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/model/ErrorBody;", "", "status", "", "<init>", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ErrorBody {

    @SerializedName("status")
    private final String status;

    public static /* synthetic */ ErrorBody copy$default(ErrorBody errorBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorBody.status;
        }
        return errorBody.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final ErrorBody copy(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ErrorBody(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorBody) && Intrinsics.areEqual(this.status, ((ErrorBody) other).status);
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    public String toString() {
        return "ErrorBody(status=" + this.status + ")";
    }

    public ErrorBody(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
    }

    public final String getStatus() {
        return this.status;
    }
}
