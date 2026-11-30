package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import com.disney.wdpro.eservices_ui.dine_plans.R;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"getIcon", "", "", "shouldShowDetails", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "resort-dine-plans_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DinePlansDetailsKt {
    public static final int getIcon(@Nullable String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2594) {
                if (iHashCode != 2619) {
                    if (iHashCode != 2651) {
                        if (iHashCode != 2669) {
                            if (iHashCode == 2671 && str.equals("TC")) {
                                return R.string.icon_prix_fixe_qsr;
                            }
                        } else if (str.equals("TA")) {
                            return R.string.icon_prix_fixe_tsr;
                        }
                    } else if (str.equals("SN")) {
                        return R.string.icon_movies;
                    }
                } else if (str.equals("RM")) {
                    return R.string.icon_beverages;
                }
            } else if (str.equals("QS")) {
                return R.string.icon_entrees_qsr;
            }
        }
        return R.string.icon_dining;
    }

    public static final boolean shouldShowDetails(@Nullable DinePlansDetails dinePlansDetails) {
        List<Entitlement> entitlements = dinePlansDetails != null ? dinePlansDetails.getEntitlements() : null;
        if (entitlements == null || entitlements.isEmpty()) {
            return false;
        }
        if ((dinePlansDetails != null ? dinePlansDetails.getGeneralInfo() : null) == null) {
            return false;
        }
        GeneralInfo generalInfo = dinePlansDetails.getGeneralInfo();
        String disclaimerText = generalInfo != null ? generalInfo.getDisclaimerText() : null;
        return (disclaimerText == null || disclaimerText.length() == 0) ? false : true;
    }
}
