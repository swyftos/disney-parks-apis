package com.disney.wdpro.zootopia_ui_lib.http;

import com.disney.wdpro.zootopia_ui_lib.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiErrorCode;", "", "code", "", "defaultErrorHintId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getCode", "()Ljava/lang/String;", "getDefaultErrorHintId", "()I", "INVALIDTICKET", "NONPARKENTRY", "TICKETALREADYUSED", "ZIDNOTFOUND", "ZIDHASACTIVATED", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ZootopiaApiErrorCode {
    INVALIDTICKET("60481001", R.string.zootopia_activate_error_invalid_ticket),
    NONPARKENTRY("60481002", R.string.zootopia_activate_error_non_park_entry),
    TICKETALREADYUSED("60481003", R.string.zootopia_activate_error_ticket_used),
    ZIDNOTFOUND("60481005", R.string.zootopia_activate_error_zid_not_found),
    ZIDHASACTIVATED("60481006", R.string.zootopia_activate_error_zid_already_activated);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String code;
    private final int defaultErrorHintId;

    ZootopiaApiErrorCode(String str, int i) {
        this.code = str;
        this.defaultErrorHintId = i;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getDefaultErrorHintId() {
        return this.defaultErrorHintId;
    }
}
