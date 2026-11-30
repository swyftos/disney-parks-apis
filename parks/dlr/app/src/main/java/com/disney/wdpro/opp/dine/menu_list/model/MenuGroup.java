package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuGroup implements Serializable {
    private static final long serialVersionUID = 1;
    private p<String> menuGroupType = p.a();
    private List<MenuItem> menuItems = new ArrayList();
    private boolean mickeyCheckItems;
    private boolean multiplePriceTypes;
    private Names names;

    public p<String> getMenuGroupType() {
        return this.menuGroupType;
    }

    public List<MenuItem> getMenuItems() {
        return this.menuItems;
    }

    public boolean getMickeyCheckItems() {
        return this.mickeyCheckItems;
    }

    public boolean getMultiplePriceTypes() {
        return this.multiplePriceTypes;
    }

    public Names getNames() {
        return this.names;
    }
}
