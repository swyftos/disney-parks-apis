package com.disney.wdpro.zootopia_ui_lib.entrance;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelperImpl;", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "entryManager", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;", "<init>", "(Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;)V", "getZidInfoManager", "()Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getEntryManager", "()Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;", "isFirstEntry", "", "isAlreadyRegisterZid", "isAlreadyActivated", "isAlreadyLogin", "onRefreshZProfileInfo", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaEntranceHelperImpl implements ZootopiaEntranceHelper {
    private final AuthenticationManager authenticationManager;
    private final ZootopiaEntryManager entryManager;
    private final ZootopiaZidInfoManager zidInfoManager;

    @Inject
    public ZootopiaEntranceHelperImpl(ZootopiaZidInfoManager zidInfoManager, AuthenticationManager authenticationManager, ZootopiaEntryManager entryManager) {
        Intrinsics.checkNotNullParameter(zidInfoManager, "zidInfoManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(entryManager, "entryManager");
        this.zidInfoManager = zidInfoManager;
        this.authenticationManager = authenticationManager;
        this.entryManager = entryManager;
    }

    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    public final ZootopiaEntryManager getEntryManager() {
        return this.entryManager;
    }

    public final ZootopiaZidInfoManager getZidInfoManager() {
        return this.zidInfoManager;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper
    public boolean isAlreadyActivated() {
        return this.zidInfoManager.isAlreadyActivated();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper
    public boolean isAlreadyLogin() {
        return this.authenticationManager.isUserAuthenticated();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper
    public boolean isAlreadyRegisterZid() {
        return this.zidInfoManager.isAlreadyRegisterZid();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper
    public boolean isFirstEntry() {
        return this.entryManager.isFirstEntry();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper
    public void onRefreshZProfileInfo() {
        this.zidInfoManager.onFirstLoad();
    }
}
