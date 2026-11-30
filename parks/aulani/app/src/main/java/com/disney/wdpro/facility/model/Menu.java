package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Menu implements Serializable {
    private static final long serialVersionUID = 1;
    private String id;
    private List<MenuGroup> menuGroups = new ArrayList();
    private String menuType;

    public String getId() {
        return this.id;
    }

    public String getMenuType() {
        return this.menuType;
    }

    public List<MenuGroup> getMenuGroups() {
        return this.menuGroups;
    }
}
