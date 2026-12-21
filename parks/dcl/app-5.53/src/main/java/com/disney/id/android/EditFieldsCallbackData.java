package com.disney.id.android;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditFieldsCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/id/android/EditFieldsCallbackData;", "Lcom/disney/id/android/OneIDCallbackData;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "", "", "fields", "<init>", "(ZLcom/disney/id/android/OneIDError;Ljava/util/List;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Ljava/util/List;", "copy", "(ZLcom/disney/id/android/OneIDError;Ljava/util/List;)Lcom/disney/id/android/EditFieldsCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Ljava/util/List;", "getFields", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EditFieldsCallbackData extends OneIDCallbackData {
    private final OneIDError error;
    private final List<Object> fields;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditFieldsCallbackData copy$default(EditFieldsCallbackData editFieldsCallbackData, boolean z, OneIDError oneIDError, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = editFieldsCallbackData.success;
        }
        if ((i & 2) != 0) {
            oneIDError = editFieldsCallbackData.error;
        }
        if ((i & 4) != 0) {
            list = editFieldsCallbackData.fields;
        }
        return editFieldsCallbackData.copy(z, oneIDError, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OneIDError getError() {
        return this.error;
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
        return this.success == editFieldsCallbackData.success && Intrinsics.areEqual(this.error, editFieldsCallbackData.error) && Intrinsics.areEqual(this.fields, editFieldsCallbackData.fields);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        OneIDError oneIDError = this.error;
        int iHashCode2 = (iHashCode + (oneIDError == null ? 0 : oneIDError.hashCode())) * 31;
        List<Object> list = this.fields;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EditFieldsCallbackData(success=" + this.success + ", error=" + this.error + ", fields=" + this.fields + ")";
    }

    public /* synthetic */ EditFieldsCallbackData(boolean z, OneIDError oneIDError, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : oneIDError, (i & 4) != 0 ? null : list);
    }

    @Override // com.disney.id.android.OneIDCallbackData
    public boolean getSuccess() {
        return this.success;
    }

    @Override // com.disney.id.android.OneIDCallbackData
    public OneIDError getError() {
        return this.error;
    }

    public final List<Object> getFields() {
        return this.fields;
    }

    public EditFieldsCallbackData(boolean z, OneIDError oneIDError, List<Object> list) {
        super(z, oneIDError);
        this.success = z;
        this.error = oneIDError;
        this.fields = list;
    }
}
