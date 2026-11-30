package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceUpdatedRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lastUpdateDate", "lastUpdateTime", "lastUpdateCopy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLastUpdateDate", "()Ljava/lang/String;", "getLastUpdateTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getLastUpdateCopy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceUpdatedRecyclerModel implements g {
    public static final int $stable = 0;

    @NotNull
    private final String lastUpdateCopy;

    @Nullable
    private final String lastUpdateDate;

    @Nullable
    private final String lastUpdateTime;

    public DinePlanBalanceUpdatedRecyclerModel(@Nullable String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str3, "lastUpdateCopy");
        this.lastUpdateDate = str;
        this.lastUpdateTime = str2;
        this.lastUpdateCopy = str3;
    }

    @NotNull
    public final String getLastUpdateCopy() {
        return this.lastUpdateCopy;
    }

    @Nullable
    public final String getLastUpdateDate() {
        return this.lastUpdateDate;
    }

    @Nullable
    public final String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public int getViewType() {
        return DinePlanBalanceUpdatedDA.VIEW_TYPE;
    }
}
