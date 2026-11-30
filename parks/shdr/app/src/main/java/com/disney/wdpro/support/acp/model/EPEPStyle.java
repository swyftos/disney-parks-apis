package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/acp/model/EPEPStyle;", "Ljava/io/Serializable;", UIProperty.action_value, "Lcom/disney/wdpro/support/acp/model/EPEPStyleValue;", "schemaId", "", "<init>", "(Lcom/disney/wdpro/support/acp/model/EPEPStyleValue;Ljava/lang/String;)V", "getValue", "()Lcom/disney/wdpro/support/acp/model/EPEPStyleValue;", "getSchemaId", "()Ljava/lang/String;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EPEPStyle implements Serializable {
    private final String schemaId;
    private final EPEPStyleValue value;

    public EPEPStyle(EPEPStyleValue value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        this.value = value;
        this.schemaId = schemaId;
    }

    public static /* synthetic */ EPEPStyle copy$default(EPEPStyle ePEPStyle, EPEPStyleValue ePEPStyleValue, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            ePEPStyleValue = ePEPStyle.value;
        }
        if ((i & 2) != 0) {
            str = ePEPStyle.schemaId;
        }
        return ePEPStyle.copy(ePEPStyleValue, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EPEPStyleValue getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchemaId() {
        return this.schemaId;
    }

    public final EPEPStyle copy(EPEPStyleValue value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        return new EPEPStyle(value, schemaId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EPEPStyle)) {
            return false;
        }
        EPEPStyle ePEPStyle = (EPEPStyle) other;
        return Intrinsics.areEqual(this.value, ePEPStyle.value) && Intrinsics.areEqual(this.schemaId, ePEPStyle.schemaId);
    }

    public final String getSchemaId() {
        return this.schemaId;
    }

    public final EPEPStyleValue getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + this.schemaId.hashCode();
    }

    public String toString() {
        return "EPEPStyle(value=" + this.value + ", schemaId=" + this.schemaId + ")";
    }
}
