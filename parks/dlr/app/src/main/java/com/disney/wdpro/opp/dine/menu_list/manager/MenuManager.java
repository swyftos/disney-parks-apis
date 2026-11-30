package com.disney.wdpro.opp.dine.menu_list.manager;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.menu_list.model.Menus;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface MenuManager {

    public static class ReturnDiningMenuEvent extends ResponseEvent<Menus> {
    }

    @UIEvent
    ReturnDiningMenuEvent lookupMenusForFacility(String str, String str2);
}
