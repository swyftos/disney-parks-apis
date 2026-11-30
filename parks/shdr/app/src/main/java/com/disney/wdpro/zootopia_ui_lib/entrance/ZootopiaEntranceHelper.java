package com.disney.wdpro.zootopia_ui_lib.entrance;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;", "", "isFirstEntry", "", "isAlreadyRegisterZid", "isAlreadyActivated", "isAlreadyLogin", "onRefreshZProfileInfo", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ZootopiaEntranceHelper {
    boolean isAlreadyActivated();

    boolean isAlreadyLogin();

    boolean isAlreadyRegisterZid();

    boolean isFirstEntry();

    void onRefreshZProfileInfo();
}
