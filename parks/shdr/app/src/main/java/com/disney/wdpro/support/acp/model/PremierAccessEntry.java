package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/PremierAccessEntry;", "Ljava/io/Serializable;", UIProperty.action_value, "Lcom/disney/wdpro/support/acp/model/PremierAccessEntryPoint;", "schemaId", "", "<init>", "(Lcom/disney/wdpro/support/acp/model/PremierAccessEntryPoint;Ljava/lang/String;)V", "getValue", "()Lcom/disney/wdpro/support/acp/model/PremierAccessEntryPoint;", "setValue", "(Lcom/disney/wdpro/support/acp/model/PremierAccessEntryPoint;)V", "getSchemaId", "()Ljava/lang/String;", "setSchemaId", "(Ljava/lang/String;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PremierAccessEntry implements Serializable {
    private String schemaId;
    private PremierAccessEntryPoint value;

    public PremierAccessEntry(PremierAccessEntryPoint value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        this.value = value;
        this.schemaId = schemaId;
    }

    public static /* synthetic */ PremierAccessEntry copy$default(PremierAccessEntry premierAccessEntry, PremierAccessEntryPoint premierAccessEntryPoint, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            premierAccessEntryPoint = premierAccessEntry.value;
        }
        if ((i & 2) != 0) {
            str = premierAccessEntry.schemaId;
        }
        return premierAccessEntry.copy(premierAccessEntryPoint, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PremierAccessEntryPoint getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchemaId() {
        return this.schemaId;
    }

    public final PremierAccessEntry copy(PremierAccessEntryPoint value, String schemaId) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        return new PremierAccessEntry(value, schemaId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessEntry)) {
            return false;
        }
        PremierAccessEntry premierAccessEntry = (PremierAccessEntry) other;
        return Intrinsics.areEqual(this.value, premierAccessEntry.value) && Intrinsics.areEqual(this.schemaId, premierAccessEntry.schemaId);
    }

    public final String getSchemaId() {
        return this.schemaId;
    }

    public final PremierAccessEntryPoint getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + this.schemaId.hashCode();
    }

    public final void setSchemaId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schemaId = str;
    }

    public final void setValue(PremierAccessEntryPoint premierAccessEntryPoint) {
        Intrinsics.checkNotNullParameter(premierAccessEntryPoint, "<set-?>");
        this.value = premierAccessEntryPoint;
    }

    public String toString() {
        return "PremierAccessEntry(value=" + this.value + ", schemaId=" + this.schemaId + ")";
    }
}
