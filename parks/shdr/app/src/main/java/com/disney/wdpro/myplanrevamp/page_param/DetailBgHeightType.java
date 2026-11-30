package com.disney.wdpro.myplanrevamp.page_param;

import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/DetailBgHeightType;", "", UIProperty.action_value, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "NO_QR_CODE", "STATIC_QR_CODE", "DYNAMIC_QR_CODE", "REDEMPTION", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum DetailBgHeightType {
    NO_QR_CODE("NO_QR_CODE"),
    STATIC_QR_CODE("STATIC_QR_CODE"),
    DYNAMIC_QR_CODE("DYNAMIC_QR_CODE"),
    REDEMPTION("REDEMPTION");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    DetailBgHeightType(String str) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
