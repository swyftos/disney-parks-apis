package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.Menus;
import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface MenuApiClient {
    Menus fetchMenusForFacility(String str, String str2) throws IOException;

    Menus fetchMenusForFacility(String str, String str2, boolean z) throws IOException;
}
