package com.disney.wdpro.photopasslib.ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/PhotoPassEntries;", "", "<init>", "(Ljava/lang/String;I)V", "LINKING_FLOW", "PURCHASE_FLOW", "VIRTUAL_PREVIEW_WALL", "TICKETS_PASSES_FLOW", "EXPLORE_LEGACY", "EXPLORE_LEGACY_SHAREID", "LEAVE_LEGACY", "LOADING_PURCHASE_SCREEN", "EXTENSION_SCREEN", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PhotoPassEntries {
    LINKING_FLOW,
    PURCHASE_FLOW,
    VIRTUAL_PREVIEW_WALL,
    TICKETS_PASSES_FLOW,
    EXPLORE_LEGACY,
    EXPLORE_LEGACY_SHAREID,
    LEAVE_LEGACY,
    LOADING_PURCHASE_SCREEN,
    EXTENSION_SCREEN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<PhotoPassEntries> getEntries() {
        return $ENTRIES;
    }
}
