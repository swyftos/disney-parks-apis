package com.disney.wdpro.apcommerce.analytics;

import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.google.common.base.l;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.math.BigDecimal;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes33.dex */
public class ProductStringBuilder {
    private static final String EVAR_36 = "eVar36=";
    private static final String EVAR_67 = "eVar67=";
    private static final String JOIN_TOKEN = ";";
    public static final String NO_PRICE = "0.00";
    private static final String PIPE_TOKEN = "|";
    public static final l PRODUCT_STRING_JOINER = l.k(",");
    private static final String PRODUCT_STRING_LIST_JOINER = ",";
    public static final int SINGLE_UNIT = 1;
    private static final String TIX_PREFIX = "tix";
    private static final String TRIPLE_COLON = ":::";
    private PassChangeType passChangeType = PassChangeType.NONE;
    private String passFriendlyName;
    private String price;
    private String sku;
    private String units;

    public ProductStringBuilder(String str) {
        this.sku = str;
    }

    public String build() {
        ArrayList arrayListI = q1.i();
        arrayListI.add(this.sku);
        arrayListI.add(this.units);
        arrayListI.add(this.price);
        if (!y.b(this.passFriendlyName)) {
            arrayListI.add("");
            if (PassChangeType.NONE == this.passChangeType) {
                arrayListI.add(EVAR_36 + this.passFriendlyName);
            } else {
                arrayListI.add(EVAR_36 + this.passFriendlyName + PIPE_TOKEN + EVAR_67 + this.passChangeType.getAnalyticsName());
            }
        }
        return "tix;:::" + StringUtils.join(JOIN_TOKEN, arrayListI);
    }

    public ProductStringBuilder changeType(PassChangeType passChangeType) {
        this.passChangeType = passChangeType;
        return this;
    }

    public ProductStringBuilder price(String str) {
        this.price = str;
        return this;
    }

    public ProductStringBuilder setPassFriendlyName(String str) {
        this.passFriendlyName = str;
        return this;
    }

    public ProductStringBuilder units(int i) {
        this.units = String.valueOf(i);
        return this;
    }

    public enum PassChangeType {
        UPGRADE("Upgrade"),
        DOWNGRADE("Downgrade"),
        SAME("Same"),
        NONE(AnalyticsContextDataConstants.NONE_ASSET_ID);

        private String analyticsName;

        PassChangeType(String str) {
            this.analyticsName = str;
        }

        public static PassChangeType getChangeType(SelectedPassItem selectedPassItem, SelectedPassItem selectedPassItem2) {
            return getChangeType(new BigDecimal(selectedPassItem.getPrice()), new BigDecimal(selectedPassItem2.getPrice()));
        }

        public String getAnalyticsName() {
            return this.analyticsName;
        }

        public static PassChangeType getChangeType(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
            int iCompareTo = bigDecimal2.compareTo(bigDecimal);
            if (iCompareTo == -1) {
                return DOWNGRADE;
            }
            if (iCompareTo != 1) {
                return SAME;
            }
            return UPGRADE;
        }
    }
}
