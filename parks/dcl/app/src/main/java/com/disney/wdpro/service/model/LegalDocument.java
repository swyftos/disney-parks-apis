package com.disney.wdpro.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.iot.data.element.IoTDataReadOutAccepted;

/* JADX INFO: compiled from: LegalDocument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/LegalDocument;", "Ljava/io/Serializable;", "code", "", "isAccepted", "", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "()Z", "isTermsAndConditions", "hasTermsAndConditionsBeenUpdated", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LegalDocument implements Serializable {
    private final String code;

    @SerializedName(IoTDataReadOutAccepted.ELEMENT)
    private final boolean isAccepted;

    public final boolean hasTermsAndConditionsBeenUpdated() {
        return false;
    }

    public LegalDocument(String code, boolean z) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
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
