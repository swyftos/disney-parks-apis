package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H'¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "", "getBadgeCounterById", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "subscriber", "", "getBadgeCounter", "insertBadgeCounter", "", "badgeCounterEntity", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BadgeCounterDao {
    BadgeCounterEntity getBadgeCounter(String subscriber);

    LiveData getBadgeCounterById(String subscriber);

    void insertBadgeCounter(BadgeCounterEntity badgeCounterEntity);
}
