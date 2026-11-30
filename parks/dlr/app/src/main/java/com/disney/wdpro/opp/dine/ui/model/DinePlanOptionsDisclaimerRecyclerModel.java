package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/DinePlanOptionsDisclaimerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "disclaimer", "<init>", "(Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/ui/model/DinePlanOptionsDisclaimerRecyclerModel;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisclaimer", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanOptionsDisclaimerRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @NotNull
    private final String disclaimer;

    public DinePlanOptionsDisclaimerRecyclerModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "disclaimer");
        this.disclaimer = str;
    }

    public static /* synthetic */ DinePlanOptionsDisclaimerRecyclerModel copy$default(DinePlanOptionsDisclaimerRecyclerModel dinePlanOptionsDisclaimerRecyclerModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dinePlanOptionsDisclaimerRecyclerModel.disclaimer;
        }
        return dinePlanOptionsDisclaimerRecyclerModel.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final DinePlanOptionsDisclaimerRecyclerModel copy(@NotNull String disclaimer) {
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        return new DinePlanOptionsDisclaimerRecyclerModel(disclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DinePlanOptionsDisclaimerRecyclerModel) && Intrinsics.areEqual(this.disclaimer, ((DinePlanOptionsDisclaimerRecyclerModel) other).disclaimer);
    }

    @NotNull
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public int getViewType() {
        return OPPAdapterConstants.DINE_PLAN_OPTIONS_DISCLAIMER_VIEW_TYPE;
    }

    public int hashCode() {
        return this.disclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanOptionsDisclaimerRecyclerModel(disclaimer=" + this.disclaimer + ")";
    }
}
