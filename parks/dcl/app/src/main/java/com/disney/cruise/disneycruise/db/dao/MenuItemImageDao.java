package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.MenuItemImage;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface MenuItemImageDao extends BaseDao<MenuItemImage> {
    List<MenuItemImage> getByMenuItemIds(List<String> menuItemIds);
}
