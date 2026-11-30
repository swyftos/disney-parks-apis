package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.facilityui.model.PremiumFacility;
import com.disney.wdpro.support.acp.model.PremierAccessSetting;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/util/InventoryUtils;", "", "<init>", "()V", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InventoryUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ENTERTAINMENT_TYPE = "entertainment";

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001J\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/util/InventoryUtils$Companion;", "", "<init>", "()V", "ENTERTAINMENT_TYPE", "", "getENTERTAINMENT_TYPE", "()Ljava/lang/String;", "getInventoryBuff", "", "setting", "Lcom/disney/wdpro/support/acp/model/PremierAccessSetting;", "data", "getShowPremium", "Lcom/disney/wdpro/facilityui/model/Premium;", "premiums", "", "isEntertainmentPremium", "", "premium", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getENTERTAINMENT_TYPE() {
            return InventoryUtils.ENTERTAINMENT_TYPE;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0045  */
        public final int getInventoryBuff(PremierAccessSetting setting, Object data) {
            boolean z;
            List<PremiumFacility> facilities;
            PremiumFacility premiumFacility;
            String type;
            List<PremiumFacility> facilities2;
            Intrinsics.checkNotNullParameter(setting, "setting");
            if (!(data == null ? true : data instanceof Premium)) {
                return 0;
            }
            Premium premium = (Premium) data;
            if (((premium == null || (facilities2 = premium.getFacilities()) == null) ? 0 : facilities2.size()) > 0) {
                z = (premium == null || (facilities = premium.getFacilities()) == null || (premiumFacility = facilities.get(0)) == null || (type = premiumFacility.getType()) == null) ? false : type.equals(getENTERTAINMENT_TYPE());
            }
            return z ? setting.getEntertainmentInventoryBuff() : setting.getAttractionInventoryBuff();
        }

        public final Premium getShowPremium(PremierAccessSetting setting, List<Premium> premiums) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            Intrinsics.checkNotNullParameter(premiums, "premiums");
            float f = Float.MAX_VALUE;
            Premium premium = null;
            for (Premium premium2 : premiums) {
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
            return (premium != null || premiums.size() <= 0) ? premium : premiums.get(0);
        }

        public final boolean isEntertainmentPremium(Premium premium) {
            Intrinsics.checkNotNullParameter(premium, "premium");
            List<PremiumFacility> facilities = premium.getFacilities();
            if (facilities == null) {
                return false;
            }
            Iterator<T> it = facilities.iterator();
            while (it.hasNext()) {
                if (StringsKt.equals(((PremiumFacility) it.next()).getType(), InventoryUtils.INSTANCE.getENTERTAINMENT_TYPE(), true)) {
                    return true;
                }
            }
            return false;
        }
    }
}
