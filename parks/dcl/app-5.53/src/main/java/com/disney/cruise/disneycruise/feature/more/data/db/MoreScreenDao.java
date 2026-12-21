package com.disney.cruise.disneycruise.feature.more.data.db;

import androidx.lifecycle.LiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.model.more.MoreScreenContent;
import kotlin.Metadata;

/* JADX INFO: compiled from: MoreScreenDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H'J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007H'J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDao;", "Lcom/go/disney/disneycruise/db/dao/BaseDao;", "Lcom/go/disney/disneycruise/onboard/model/more/MoreScreenContent;", "insert", "", "moreScreen", "getMoreScreenContentLiveData", "Landroidx/lifecycle/LiveData;", "getMoreScreenContent", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MoreScreenDao extends BaseDao<MoreScreenContent> {
    MoreScreenContent getMoreScreenContent();

    LiveData<MoreScreenContent> getMoreScreenContentLiveData();

    void insert(MoreScreenContent moreScreen);
}
