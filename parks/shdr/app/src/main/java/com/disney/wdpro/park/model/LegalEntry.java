package com.disney.wdpro.park.model;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0006H&¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/model/LegalEntry;", "", "getTitleResourceId", "", "getContentResourceId", "getContentResourceString", "", "getLegalEntryType", "Lcom/disney/wdpro/park/model/LegalEntry$LegalEntryTypes;", "getDetailFragment", "Landroidx/fragment/app/Fragment;", "getAnalyticsAction", "LegalEntryTypes", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface LegalEntry {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/model/LegalEntry$LegalEntryTypes;", "", "<init>", "(Ljava/lang/String;I)V", "FIX_CONTENT", "URL", "DETAIL_FRAGMENT", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum LegalEntryTypes {
        FIX_CONTENT,
        URL,
        DETAIL_FRAGMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    String getAnalyticsAction();

    int getContentResourceId();

    String getContentResourceString();

    Fragment getDetailFragment();

    LegalEntryTypes getLegalEntryType();

    int getTitleResourceId();
}
