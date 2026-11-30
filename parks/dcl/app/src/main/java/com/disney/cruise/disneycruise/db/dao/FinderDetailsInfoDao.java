package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.FinderDetailsInfo;

/* JADX INFO: loaded from: classes3.dex */
public interface FinderDetailsInfoDao {
    FinderDetailsInfo getByActivityId(String activityId);

    FinderDetailsInfo getByVenueId(String venueId);
}
