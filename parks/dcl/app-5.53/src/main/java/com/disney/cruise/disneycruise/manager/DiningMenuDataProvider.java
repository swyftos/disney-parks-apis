package com.disney.cruise.disneycruise.manager;

import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.dao.MenuGroupDao;
import com.disney.cruise.disneycruise.feature.menu.model.MenuHeroImage;
import com.disney.cruise.disneycruise.feature.menu.model.MultiplePricing;
import com.disney.cruise.disneycruise.feature.menu.model.Pricing;
import com.disney.cruise.disneycruise.model.DiningMenu;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.MenuElement;
import com.disney.cruise.disneycruise.model.MenuGroup;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenuDataProvider extends DatabaseHandler<DiningMenu> {
    private List<String> menuGroupId;
    private String menuType;
    private String scheduleId;

    public DiningMenuDataProvider(String menuType, String scheduleId, List<String> menuGroupId) {
        this.menuType = menuType;
        this.scheduleId = scheduleId;
        this.menuGroupId = menuGroupId;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super DiningMenu> $completion) throws Exception {
        List<MenuGroup> byMenuTypeAndScheduleId;
        DiningMenu diningMenu = new DiningMenu();
        DCLDatabase frontDB = DCLDatabaseManager.getInstance().getFrontDB();
        ArrayList arrayList = new ArrayList();
        MenuGroupDao menuGroupDao = frontDB.menuGroupDao();
        List<String> list = this.menuGroupId;
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            byMenuTypeAndScheduleId = menuGroupDao.getByMenuTypeAndScheduleId(this.menuType, this.scheduleId, this.menuGroupId.get(0));
        } else {
            byMenuTypeAndScheduleId = menuGroupDao.getByMenuTypeAndScheduleId(this.menuType, this.scheduleId);
        }
        String url = "";
        int i = 0;
        boolean z2 = false;
        String str = "";
        while (i < byMenuTypeAndScheduleId.size()) {
            MenuGroup menuGroup = byMenuTypeAndScheduleId.get(i);
            String menuId = menuGroup.getMenuId();
            List<MenuElement> menuElements = frontDB.menuItemDao().getMenuElements(menuGroup.getId());
            if (menuElements != null) {
                for (int i2 = 0; i2 < menuElements.size(); i2++) {
                    Pricing pricing = menuElements.get(i2).getPricing();
                    if (!z2 && pricing != null) {
                        List<MultiplePricing> multiplePricing = pricing.getMultiplePricing();
                        int singlePricing = pricing.getSinglePricing();
                        if (multiplePricing == null || multiplePricing.size() <= 0) {
                            if (singlePricing > 0) {
                                z2 = true;
                            }
                        } else if (multiplePricing.get(0).getPrice() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
            menuGroup.setMenuElementList(menuElements);
            arrayList.addAll(menuGroup.getMenuItems());
            i++;
            str = menuId;
        }
        MenuHeroImage menuHeroUrlByMenuId = frontDB.menuDao().getMenuHeroUrlByMenuId(str);
        if (menuHeroUrlByMenuId != null) {
            url = menuHeroUrlByMenuId.getUrl();
        }
        diningMenu.setMenuHeroUrl(url);
        diningMenu.setMenuGroupList(byMenuTypeAndScheduleId);
        List<MenuItemImage> byMenuItemIds = frontDB.menuItemImageDao().getByMenuItemIds(arrayList);
        Collections.sort(byMenuItemIds);
        diningMenu.setMenuItemImageLegendList(byMenuItemIds);
        if (menuGroupDao.hasVegetarianDisclaimer(this.scheduleId) && this.menuType.equals(Menu.MenuType.ADULT.toString())) {
            z = true;
        }
        diningMenu.setVegetarianDisclaimer(z);
        diningMenu.setHasPrice(z2);
        return diningMenu;
    }
}
