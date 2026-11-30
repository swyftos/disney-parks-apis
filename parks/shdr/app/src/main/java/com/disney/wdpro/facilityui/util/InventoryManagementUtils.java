package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.support.acp.model.PremierAccessSetting;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.text.ParseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/util/InventoryManagementUtils;", "", "<init>", "()V", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InventoryManagementUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001e\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/util/InventoryManagementUtils$Companion;", "", "<init>", "()V", "getComparePrice", "", "premium", "Lcom/disney/wdpro/facilityui/model/Premium;", "getShowPremium", "setting", "Lcom/disney/wdpro/support/acp/model/PremierAccessSetting;", "premiumList", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float getComparePrice(Premium premium) {
            if (premium != null) {
                try {
                    String price = premium.getPrice();
                    if (price != null) {
                        return Float.parseFloat(price);
                    }
                } catch (ParseException e) {
                    ExceptionHandler.parse(e).handleException();
                }
            }
            return 0.0f;
        }

        public final Premium getShowPremium(PremierAccessSetting setting, List<Premium> premiumList) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            Intrinsics.checkNotNullParameter(premiumList, "premiumList");
            float f = Float.MAX_VALUE;
            Premium premium = null;
            for (Premium premium2 : premiumList) {
                try {
                    String price = premium2.getPrice();
                    float f2 = price != null ? Float.parseFloat(price) : 0.0f;
                    if (f2 < f && premium2.getAvailableCount() > InventoryUtils.INSTANCE.getInventoryBuff(setting, premium2) && f2 > 0.0f) {
                        premium = premium2;
                        f = f2;
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                }
            }
            return (premium != null || premiumList.size() <= 0) ? premium : premiumList.get(0);
        }
    }
}
