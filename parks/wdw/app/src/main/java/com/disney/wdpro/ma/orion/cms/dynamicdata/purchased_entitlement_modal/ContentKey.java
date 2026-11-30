package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/ContentKey;", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "MODIFY", "PURCHASE_ANOTHER", "AUDIO_TALES", "PHOTO_PASS_LENSES", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ContentKey {
    MODIFY("MODIFY"),
    PURCHASE_ANOTHER("PURCHASE_ANOTHER"),
    AUDIO_TALES("AUDIO_TALES"),
    PHOTO_PASS_LENSES("PHOTO_PASS_LENSES");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    ContentKey(String str) {
    }

    @NotNull
    public static EnumEntries<ContentKey> getEntries() {
        return $ENTRIES;
    }
}
