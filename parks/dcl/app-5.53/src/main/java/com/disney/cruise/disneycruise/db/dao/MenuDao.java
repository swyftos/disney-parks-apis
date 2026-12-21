package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.feature.menu.model.MenuHeroImage;
import com.disney.cruise.disneycruise.model.Menu;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface MenuDao extends BaseDao<Menu> {
    List<Menu> getAll();

    MenuHeroImage getMenuHeroUrlByMenuId(String menuId);
}
