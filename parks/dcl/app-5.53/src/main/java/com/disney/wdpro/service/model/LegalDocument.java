package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LegalDocument.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/LegalDocument;", "Ljava/io/Serializable;", "code", "", "isAccepted", "", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "()Z", "isTermsAndConditions", "hasTermsAndConditionsBeenUpdated", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LegalDocument implements Serializable {
    private final String code;

    @SerializedName("accepted")
    private final boolean isAccepted;

    public final boolean hasTermsAndConditionsBeenUpdated() {
        return false;
    }

    public LegalDocument(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
        this.isAccepted = z;
    }

    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: isAccepted, reason: from getter */
    public final boolean getIsAccepted() {
        return this.isAccepted;
    }

    public final boolean isTermsAndConditions() {
        return StringsKt.endsWith$default(this.code, "TOU", false, 2, (Object) null);
    }
}
