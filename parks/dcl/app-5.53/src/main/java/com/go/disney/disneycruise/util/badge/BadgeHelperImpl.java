package com.go.disney.disneycruise.util.badge;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeHelperImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/util/badge/BadgeHelperImpl;", "Lcom/go/disney/disneycruise/util/badge/BadgeHelper;", "<init>", "()V", "_badgeListener", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/util/badge/BadgeModel;", "badgeListener", "Landroidx/lifecycle/LiveData;", "getBadgeListener", "()Landroidx/lifecycle/LiveData;", "postBadge", "", "badgeModel", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class BadgeHelperImpl implements BadgeHelper {
    private final MutableLiveData<BadgeModel> _badgeListener = new MutableLiveData<>();

    @Override // com.go.disney.disneycruise.util.badge.BadgeHelper
    public LiveData<BadgeModel> getBadgeListener() {
        return this._badgeListener;
    }

    @Override // com.go.disney.disneycruise.util.badge.BadgeHelper
    public void postBadge(BadgeModel badgeModel) {
        Intrinsics.checkNotNullParameter(badgeModel, "badgeModel");
        this._badgeListener.postValue(badgeModel);
    }
}
