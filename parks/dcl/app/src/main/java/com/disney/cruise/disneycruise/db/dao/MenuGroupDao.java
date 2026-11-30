package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.MenuGroup;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface MenuGroupDao extends BaseDao<MenuGroup> {
    List<MenuGroup> getByMenuTypeAndScheduleId(String menuType, String scheduleId);

    List<MenuGroup> getByMenuTypeAndScheduleId(String menuType, String scheduleId, String menuGroupId);

    boolean hasVegetarianDisclaimer(String scheduleId);
}
