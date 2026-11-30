package com.disney.wdpro.mmdp.data.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/DigitalPassChangeThemeBody;", "", "passId", "", "newThemeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPassId", "()Ljava/lang/String;", "getNewThemeId", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DigitalPassChangeThemeBody {
    private final String newThemeId;
    private final String passId;

    public DigitalPassChangeThemeBody(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "passId");
        Intrinsics.checkNotNullParameter(str2, "newThemeId");
        this.passId = str;
        this.newThemeId = str2;
    }

    public static /* synthetic */ DigitalPassChangeThemeBody copy$default(DigitalPassChangeThemeBody digitalPassChangeThemeBody, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = digitalPassChangeThemeBody.passId;
        }
        if ((i & 2) != 0) {
            str2 = digitalPassChangeThemeBody.newThemeId;
        }
        return digitalPassChangeThemeBody.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPassId() {
        return this.passId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewThemeId() {
        return this.newThemeId;
    }

    public final DigitalPassChangeThemeBody copy(String passId, String newThemeId) {
        Intrinsics.checkNotNullParameter(passId, "passId");
        Intrinsics.checkNotNullParameter(newThemeId, "newThemeId");
        return new DigitalPassChangeThemeBody(passId, newThemeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalPassChangeThemeBody)) {
            return false;
        }
        DigitalPassChangeThemeBody digitalPassChangeThemeBody = (DigitalPassChangeThemeBody) other;
        return Intrinsics.areEqual(this.passId, digitalPassChangeThemeBody.passId) && Intrinsics.areEqual(this.newThemeId, digitalPassChangeThemeBody.newThemeId);
    }

    public final String getNewThemeId() {
        return this.newThemeId;
    }

    public final String getPassId() {
        return this.passId;
    }

    public int hashCode() {
        return (this.passId.hashCode() * 31) + this.newThemeId.hashCode();
    }

    public String toString() {
        return "DigitalPassChangeThemeBody(passId=" + this.passId + ", newThemeId=" + this.newThemeId + ")";
    }
}
