package com.swmansion.rnscreens.safearea;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, d2 = {"Lcom/swmansion/rnscreens/safearea/InsetType;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "SYSTEM", "INTERFACE", "containsSystem", "", "containsInterface", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum InsetType {
    ALL,
    SYSTEM,
    INTERFACE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<InsetType> getEntries() {
        return $ENTRIES;
    }

    public final boolean containsSystem() {
        return this == ALL || this == SYSTEM;
    }

    public final boolean containsInterface() {
        return this == ALL || this == INTERFACE;
    }
}
