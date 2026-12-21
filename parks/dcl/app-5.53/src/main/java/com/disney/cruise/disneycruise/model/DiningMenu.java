package com.disney.cruise.disneycruise.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenu {
    private boolean hasPrice;
    private List<MenuGroup> menuGroupList;
    private String menuHeroUrl;
    private List<MenuItemImage> menuItemImageLegendList;
    private boolean vegetarianDisclaimer;

    public List<MenuGroup> getMenuGroupList() {
        return this.menuGroupList;
    }

    public void setMenuGroupList(List<MenuGroup> menuGroupList) {
        this.menuGroupList = menuGroupList;
    }

    public List<MenuItemImage> getMenuItemImageLegendList() {
        return this.menuItemImageLegendList;
    }

    public void setMenuItemImageLegendList(List<MenuItemImage> menuItemImageList) {
        this.menuItemImageLegendList = menuItemImageList;
    }

    public boolean hasVegetarianDisclaimer() {
        return this.vegetarianDisclaimer;
    }

    public void setVegetarianDisclaimer(boolean vegetarianDisclaimer) {
        this.vegetarianDisclaimer = vegetarianDisclaimer;
    }

    public void setMenuHeroUrl(String menuHeroUrl) {
        this.menuHeroUrl = menuHeroUrl;
    }

    public boolean isHasPrice() {
        return this.hasPrice;
    }

    public void setHasPrice(boolean hasPrice) {
        this.hasPrice = hasPrice;
    }
}
