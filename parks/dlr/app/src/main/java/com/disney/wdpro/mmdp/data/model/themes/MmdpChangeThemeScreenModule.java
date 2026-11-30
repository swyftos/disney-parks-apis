package com.disney.wdpro.mmdp.data.model.themes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/themes/MmdpChangeThemeScreenModule;", "", "affiliationCategoryId", "", "accessibilityText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;)V", "getAffiliationCategoryId", "()Ljava/lang/String;", "getAccessibilityText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class MmdpChangeThemeScreenModule {

    @NotNull
    private final MmdpAccessibilityText accessibilityText;

    @NotNull
    private final String affiliationCategoryId;

    public MmdpChangeThemeScreenModule(@NotNull String str, @NotNull MmdpAccessibilityText mmdpAccessibilityText) {
        Intrinsics.checkNotNullParameter(str, "affiliationCategoryId");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "accessibilityText");
        this.affiliationCategoryId = str;
        this.accessibilityText = mmdpAccessibilityText;
    }

    @NotNull
    public final MmdpAccessibilityText getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final String getAffiliationCategoryId() {
        return this.affiliationCategoryId;
    }
}
