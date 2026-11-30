package com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.adapter.NewOrderButtonDA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cta", "<init>", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/NewOrderButtonRecyclerModel;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NewOrderButtonRecyclerModel implements g {
    public static final int $stable = 0;

    @NotNull
    private final String cta;

    public NewOrderButtonRecyclerModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "cta");
        this.cta = str;
    }

    public static /* synthetic */ NewOrderButtonRecyclerModel copy$default(NewOrderButtonRecyclerModel newOrderButtonRecyclerModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newOrderButtonRecyclerModel.cta;
        }
        return newOrderButtonRecyclerModel.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCta() {
        return this.cta;
    }

    @NotNull
    public final NewOrderButtonRecyclerModel copy(@NotNull String cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new NewOrderButtonRecyclerModel(cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NewOrderButtonRecyclerModel) && Intrinsics.areEqual(this.cta, ((NewOrderButtonRecyclerModel) other).cta);
    }

    @NotNull
    public final String getCta() {
        return this.cta;
    }

    public int getViewType() {
        return NewOrderButtonDA.VIEW_TYPE;
    }

    public int hashCode() {
        return this.cta.hashCode();
    }

    @NotNull
    public String toString() {
        return "NewOrderButtonRecyclerModel(cta=" + this.cta + ")";
    }
}
