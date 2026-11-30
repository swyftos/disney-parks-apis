package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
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
