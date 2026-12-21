package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.MenuGroup;
import com.go.disney.disneycruise.db.dao.BaseDao;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface MenuGroupDao extends BaseDao<MenuGroup> {
    List<MenuGroup> getByMenuTypeAndScheduleId(String menuType, String scheduleId);

    List<MenuGroup> getByMenuTypeAndScheduleId(String menuType, String scheduleId, String menuGroupId);

    boolean hasVegetarianDisclaimer(String scheduleId);
}
