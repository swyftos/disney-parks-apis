package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RegisterConfigCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/id/android/RegisterConfigCallbackData;", "Lcom/disney/id/android/v;", "Lcom/disney/id/android/ComplianceDetails;", "complianceDetails", "", "Lcom/disney/id/android/Field;", "fieldDetails", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(Lcom/disney/id/android/ComplianceDetails;Ljava/util/List;ZLcom/disney/id/android/OneIDError;)V", "component1", "()Lcom/disney/id/android/ComplianceDetails;", "component2", "()Ljava/util/List;", "component3", "()Z", "component4", "()Lcom/disney/id/android/OneIDError;", "copy", "(Lcom/disney/id/android/ComplianceDetails;Ljava/util/List;ZLcom/disney/id/android/OneIDError;)Lcom/disney/id/android/RegisterConfigCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/id/android/ComplianceDetails;", "getComplianceDetails", "Ljava/util/List;", "getFieldDetails", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class RegisterConfigCallbackData extends C2557v {
    private final ComplianceDetails complianceDetails;
    private final OneIDError error;
    private final List<Field> fieldDetails;
    private final boolean success;

    public /* synthetic */ RegisterConfigCallbackData(ComplianceDetails complianceDetails, List list, boolean z10, OneIDError oneIDError, int i10, C4440k c4440k) {
        this(complianceDetails, list, z10, (i10 & 8) != 0 ? null : oneIDError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterConfigCallbackData copy$default(RegisterConfigCallbackData registerConfigCallbackData, ComplianceDetails complianceDetails, List list, boolean z10, OneIDError oneIDError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            complianceDetails = registerConfigCallbackData.complianceDetails;
        }
        if ((i10 & 2) != 0) {
            list = registerConfigCallbackData.fieldDetails;
        }
        if ((i10 & 4) != 0) {
            z10 = registerConfigCallbackData.getSuccess();
        }
        if ((i10 & 8) != 0) {
            oneIDError = registerConfigCallbackData.getError();
        }
        return registerConfigCallbackData.copy(complianceDetails, list, z10, oneIDError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ComplianceDetails getComplianceDetails() {
        return this.complianceDetails;
    }

    public final List<Field> component2() {
        return this.fieldDetails;
    }

    public final boolean component3() {
        return getSuccess();
    }

    public final OneIDError component4() {
        return getError();
    }

    public final RegisterConfigCallbackData copy(ComplianceDetails complianceDetails, List<Field> fieldDetails, boolean success, OneIDError error) {
        C4448t.f(fieldDetails, "fieldDetails");
        return new RegisterConfigCallbackData(complianceDetails, fieldDetails, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterConfigCallbackData)) {
            return false;
        }
        RegisterConfigCallbackData registerConfigCallbackData = (RegisterConfigCallbackData) other;
        return C4448t.a(this.complianceDetails, registerConfigCallbackData.complianceDetails) && C4448t.a(this.fieldDetails, registerConfigCallbackData.fieldDetails) && getSuccess() == registerConfigCallbackData.getSuccess() && C4448t.a(getError(), registerConfigCallbackData.getError());
    }

    public final ComplianceDetails getComplianceDetails() {
        return this.complianceDetails;
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    public final List<Field> getFieldDetails() {
        return this.fieldDetails;
    }

    @Override // com.disney.id.android.C2557v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        ComplianceDetails complianceDetails = this.complianceDetails;
        int iHashCode = (((complianceDetails == null ? 0 : complianceDetails.hashCode()) * 31) + this.fieldDetails.hashCode()) * 31;
        boolean success = getSuccess();
        int i10 = success;
        if (success) {
            i10 = 1;
        }
        return ((iHashCode + i10) * 31) + (getError() != null ? getError().hashCode() : 0);
    }

    public String toString() {
        return "RegisterConfigCallbackData(complianceDetails=" + this.complianceDetails + ", fieldDetails=" + this.fieldDetails + ", success=" + getSuccess() + ", error=" + getError() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterConfigCallbackData(ComplianceDetails complianceDetails, List<Field> fieldDetails, boolean z10, OneIDError oneIDError) {
        super(z10, oneIDError);
        C4448t.f(fieldDetails, "fieldDetails");
        this.complianceDetails = complianceDetails;
        this.fieldDetails = fieldDetails;
        this.success = z10;
        this.error = oneIDError;
    }
}
