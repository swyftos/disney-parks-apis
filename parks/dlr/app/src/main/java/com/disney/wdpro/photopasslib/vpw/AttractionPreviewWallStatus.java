package com.disney.wdpro.photopasslib.vpw;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION_PHOTOS_TO_BE_SELECTED", "ATTRACTION_PHOTO_SELECTIONS_SENT", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AttractionPreviewWallStatus {
    ATTRACTION_PHOTOS_TO_BE_SELECTED,
    ATTRACTION_PHOTO_SELECTIONS_SENT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AttractionPreviewWallStatus> getEntries() {
        return $ENTRIES;
    }
}
