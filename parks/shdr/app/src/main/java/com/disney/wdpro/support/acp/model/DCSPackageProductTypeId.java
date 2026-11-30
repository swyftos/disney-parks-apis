package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/acp/model/DCSPackageProductTypeId;", "Ljava/io/Serializable;", UIProperty.action_value, "", "schemaId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getSchemaId", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DCSPackageProductTypeId implements Serializable {
    private final String schemaId;
    private final String value;

    public DCSPackageProductTypeId(String value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        this.value = value;
        this.schemaId = schemaId;
    }

    public static /* synthetic */ DCSPackageProductTypeId copy$default(DCSPackageProductTypeId dCSPackageProductTypeId, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dCSPackageProductTypeId.value;
        }
        if ((i & 2) != 0) {
            str2 = dCSPackageProductTypeId.schemaId;
        }
        return dCSPackageProductTypeId.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchemaId() {
        return this.schemaId;
    }

    public final DCSPackageProductTypeId copy(String value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        return new DCSPackageProductTypeId(value, schemaId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DCSPackageProductTypeId)) {
            return false;
        }
        DCSPackageProductTypeId dCSPackageProductTypeId = (DCSPackageProductTypeId) other;
        return Intrinsics.areEqual(this.value, dCSPackageProductTypeId.value) && Intrinsics.areEqual(this.schemaId, dCSPackageProductTypeId.schemaId);
    }

    public final String getSchemaId() {
        return this.schemaId;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + this.schemaId.hashCode();
    }

    public String toString() {
        return "DCSPackageProductTypeId(value=" + this.value + ", schemaId=" + this.schemaId + ")";
    }
}
