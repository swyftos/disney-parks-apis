package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/DinePlanBalanceFaqRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "faqQuestionsBTA", "<init>", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getFaqQuestionsBTA", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanBalanceFaqRecyclerModel implements g {
    public static final int $stable = 0;

    @NotNull
    private final String faqQuestionsBTA;

    public DinePlanBalanceFaqRecyclerModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "faqQuestionsBTA");
        this.faqQuestionsBTA = str;
    }

    @NotNull
    public final String getFaqQuestionsBTA() {
        return this.faqQuestionsBTA;
    }

    public int getViewType() {
        return DinePlanBalanceFaqDA.VIEW_TYPE;
    }
}
