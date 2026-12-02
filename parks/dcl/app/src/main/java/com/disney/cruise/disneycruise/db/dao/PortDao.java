package com.disney.cruise.disneycruise.db.dao;

import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.data.content.model.Port;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface PortDao extends BaseDao<Port> {
    String getNameById(String portId);
}
