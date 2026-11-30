package com.disney.wdpro.opp.dine.menu_list.manager;

import com.disney.wdpro.opp.dine.menu_list.services.MenuApiClient;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuManagerImpl implements MenuManager {
    private final MenuApiClient menuApiClient;

    @Inject
    public MenuManagerImpl(MenuApiClient menuApiClient) {
        this.menuApiClient = menuApiClient;
    }

    @Override // com.disney.wdpro.opp.dine.menu_list.manager.MenuManager
    public MenuManager.ReturnDiningMenuEvent lookupMenusForFacility(String str, String str2) {
        MenuManager.ReturnDiningMenuEvent returnDiningMenuEvent = new MenuManager.ReturnDiningMenuEvent();
        try {
            returnDiningMenuEvent.setResult(this.menuApiClient.fetchMenusForFacility(str, null));
            return returnDiningMenuEvent;
        } catch (IOException e) {
            returnDiningMenuEvent.setException(e);
            return returnDiningMenuEvent;
        }
    }
}
