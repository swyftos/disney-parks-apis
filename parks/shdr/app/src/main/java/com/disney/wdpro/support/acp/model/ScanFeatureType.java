package com.disney.wdpro.support.acp.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ScanFeatureType;", "Ljava/io/Serializable;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "SINGLE", "MULTIPLE", "COUPLE", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ScanFeatureType implements Serializable {
    SINGLE("single"),
    MULTIPLE("multiple"),
    COUPLE("couple");

    private final String type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ScanFeatureType$Companion;", "", "<init>", "()V", "fromType", "Lcom/disney/wdpro/support/acp/model/ScanFeatureType;", "type", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScanFeatureType fromType(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            for (ScanFeatureType scanFeatureType : ScanFeatureType.values()) {
                if (Intrinsics.areEqual(scanFeatureType.getType(), type)) {
                    return scanFeatureType;
                }
            }
            return null;
        }
    }

    ScanFeatureType(String str) {
        this.type = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
