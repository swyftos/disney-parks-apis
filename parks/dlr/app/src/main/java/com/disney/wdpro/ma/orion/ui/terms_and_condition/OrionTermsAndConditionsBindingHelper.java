package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsOutput;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "", "<init>", "()V", "getTermsAndConditionsNavData", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "data", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsOutput;", "detailType", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTermsAndConditionsBindingHelper {
    public static final int $stable = 0;

    @Inject
    public OrionTermsAndConditionsBindingHelper() {
    }

    @NotNull
    public final OrionTermsAndConditionsNavData getTermsAndConditionsNavData(@NotNull OrionTermsAndConditionsOutput data, @NotNull String detailType) {
        OrionTermsAndConditionsNavData.Location location;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(detailType, "detailType");
        String location2 = data.getLocation();
        if (Intrinsics.areEqual(location2, "ONTARIO")) {
            location = OrionTermsAndConditionsNavData.Location.ONTARIO;
        } else {
            location = Intrinsics.areEqual(location2, "OTHER") ? OrionTermsAndConditionsNavData.Location.OTHER : OrionTermsAndConditionsNavData.Location.OTHER;
        }
        return new OrionTermsAndConditionsNavData(location, detailType);
    }
}
