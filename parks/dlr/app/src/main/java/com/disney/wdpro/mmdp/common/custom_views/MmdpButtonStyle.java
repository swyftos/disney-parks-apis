package com.disney.wdpro.mmdp.common.custom_views;

import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButtonStyle;", "", "textColorStateListResource", "", "backgroundResource", "<init>", "(Ljava/lang/String;III)V", "getTextColorStateListResource", "()I", "getBackgroundResource", "PRIMARY", "SECONDARY", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public enum MmdpButtonStyle {
    PRIMARY(R.color.mmdp_primary_btn_text_color, R.drawable.mmdp_primary_blue_btn_background),
    SECONDARY(R.color.mmdp_secondary_btn_text_color, R.drawable.mmdp_primary_btn_background);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int backgroundResource;
    private final int textColorStateListResource;

    MmdpButtonStyle(int i, int i2) {
        this.textColorStateListResource = i;
        this.backgroundResource = i2;
    }

    @NotNull
    public static EnumEntries<MmdpButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getBackgroundResource() {
        return this.backgroundResource;
    }

    public final int getTextColorStateListResource() {
        return this.textColorStateListResource;
    }
}
