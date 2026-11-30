package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryLastUpdatedViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "lastUpdated", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getLastUpdated", "()Ljava/lang/String;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHistoryLastUpdatedViewModel implements g {

    @Nullable
    private final String lastUpdated;

    public DineHistoryLastUpdatedViewModel(@Nullable String str) {
        this.lastUpdated = str;
    }

    @Nullable
    public final String getLastUpdated() {
        return this.lastUpdated;
    }

    public int getViewType() {
        return 4000;
    }
}
