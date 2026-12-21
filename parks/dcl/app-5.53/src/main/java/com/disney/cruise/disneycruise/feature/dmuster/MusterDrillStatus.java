package com.disney.cruise.disneycruise.feature.dmuster;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MusterDrillStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "", "statusString", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatusString", "()Ljava/lang/String;", "INCOMPLETE", "COMPLETE_NOW", "OVERDUE", "COMPLETE", "INCOMPLETE_DEFAULT", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum MusterDrillStatus {
    INCOMPLETE("Incomplete"),
    COMPLETE_NOW("CompleteNow"),
    OVERDUE("Overdue"),
    COMPLETE("Complete"),
    INCOMPLETE_DEFAULT("");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String statusString;

    MusterDrillStatus(String str) {
        this.statusString = str;
    }

    public final String getStatusString() {
        return this.statusString;
    }
}
