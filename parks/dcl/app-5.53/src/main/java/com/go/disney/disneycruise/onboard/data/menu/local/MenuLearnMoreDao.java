package com.go.disney.disneycruise.onboard.data.menu.local;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.model.LearnMore;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MenuLearnMoreDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0002H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/menu/local/MenuLearnMoreDao;", "Lcom/go/disney/disneycruise/db/dao/BaseDao;", "Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "insert", "", "learnMore", "get", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface MenuLearnMoreDao extends BaseDao<LearnMore> {
    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    /* synthetic */ void delete(LearnMore learnMore);

    /* synthetic */ void delete(List list);

    /* synthetic */ void delete(Object[] objArr);

    LearnMore get();

    void insert(LearnMore learnMore);

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    /* synthetic */ void insert(LearnMore... learnMoreArr);

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    /* synthetic */ void insertAll(List<LearnMore> list);

    /* synthetic */ void insertAll(Object[] objArr);

    /* synthetic */ void update(Object... objArr);

    /* synthetic */ void updateAll(List list);

    /* synthetic */ void updateAll(Object[] objArr);
}
