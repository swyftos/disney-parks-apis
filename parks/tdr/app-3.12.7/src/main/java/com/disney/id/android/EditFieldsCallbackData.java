package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EditFieldsCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/id/android/EditFieldsCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "", "", "fields", "<init>", "(ZLcom/disney/id/android/OneIDError;Ljava/util/List;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Ljava/util/List;", "copy", "(ZLcom/disney/id/android/OneIDError;Ljava/util/List;)Lcom/disney/id/android/EditFieldsCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Ljava/util/List;", "getFields", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class EditFieldsCallbackData extends C2557v {
    private final OneIDError error;
    private final List<Object> fields;
    private final boolean success;

    public /* synthetic */ EditFieldsCallbackData(boolean z10, OneIDError oneIDError, List list, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError, (i10 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditFieldsCallbackData copy$default(EditFieldsCallbackData editFieldsCallbackData, boolean z10, OneIDError oneIDError, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = editFieldsCallbackData.getSuccess();
        }
        if ((i10 & 2) != 0) {
            oneIDError = editFieldsCallbackData.getError();
        }
        if ((i10 & 4) != 0) {
            list = editFieldsCallbackData.fields;
        }
        return editFieldsCallbackData.copy(z10, oneIDError, list);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    public final List<Object> component3() {
        return this.fields;
    }

    public final EditFieldsCallbackData copy(boolean success, OneIDError error, List<Object> fields) {
        return new EditFieldsCallbackData(success, error, fields);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditFieldsCallbackData)) {
            return false;
        }
        EditFieldsCallbackData editFieldsCallbackData = (EditFieldsCallbackData) other;
        return getSuccess() == editFieldsCallbackData.getSuccess() && C4448t.a(getError(), editFieldsCallbackData.getError()) && C4448t.a(this.fields, editFieldsCallbackData.fields);
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    public final List<Object> getFields() {
        return this.fields;
    }

    @Override // com.disney.id.android.C2557v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        boolean success = getSuccess();
        int i10 = success;
        if (success) {
            i10 = 1;
        }
        int iHashCode = ((i10 * 31) + (getError() == null ? 0 : getError().hashCode())) * 31;
        List<Object> list = this.fields;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EditFieldsCallbackData(success=" + getSuccess() + ", error=" + getError() + ", fields=" + this.fields + ")";
    }

    public EditFieldsCallbackData(boolean z10, OneIDError oneIDError, List<Object> list) {
        super(z10, oneIDError);
        this.success = z10;
        this.error = oneIDError;
        this.fields = list;
    }
}
