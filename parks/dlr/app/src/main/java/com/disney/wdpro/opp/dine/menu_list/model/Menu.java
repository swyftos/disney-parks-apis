package com.disney.wdpro.opp.dine.menu_list.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Menu implements Serializable {
    private static final long serialVersionUID = 1;
    private String id;
    private List<MenuGroup> menuGroups = new ArrayList();
    private String menuType;

    public String getId() {
        return this.id;
    }

    public List<MenuGroup> getMenuGroups() {
        return this.menuGroups;
    }

    public String getMenuType() {
        return this.menuType;
    }
}
