package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.MenuElement;
import com.disney.cruise.disneycruise.model.MenuItem;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface MenuItemDao extends BaseDao<MenuItem> {
    List<MenuElement> getMenuElements(String menuGroupId);
}
