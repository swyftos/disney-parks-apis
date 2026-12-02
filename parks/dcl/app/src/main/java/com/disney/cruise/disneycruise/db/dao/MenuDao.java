package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.feature.menu.model.MenuHeroImage;
import com.disney.cruise.disneycruise.model.Menu;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface MenuDao extends BaseDao<Menu> {
    List<Menu> getAll();

    MenuHeroImage getMenuHeroUrlByMenuId(String menuId);
}
