package com.disney.wdpro.opp.dine.menu_list.services;

import com.disney.wdpro.opp.dine.menu_list.model.Menus;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface MenuApiClient {
    Menus fetchMenusForFacility(String str, String str2) throws IOException;
}
