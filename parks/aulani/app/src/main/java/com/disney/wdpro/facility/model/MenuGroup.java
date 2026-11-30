package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MenuGroup implements Serializable {
    private static final long serialVersionUID = 1;
    private Optional<String> menuGroupType = Optional.absent();
    private List<MenuItem> menuItems = new ArrayList();
    private boolean mickeyCheckItems;
    private boolean multiplePriceTypes;
    private Names names;

    public Optional<String> getMenuGroupType() {
        return this.menuGroupType;
    }

    public boolean getMultiplePriceTypes() {
        return this.multiplePriceTypes;
    }

    public boolean getMickeyCheckItems() {
        return this.mickeyCheckItems;
    }

    public Names getNames() {
        return this.names;
    }

    public List<MenuItem> getMenuItems() {
        return this.menuItems;
    }
}
