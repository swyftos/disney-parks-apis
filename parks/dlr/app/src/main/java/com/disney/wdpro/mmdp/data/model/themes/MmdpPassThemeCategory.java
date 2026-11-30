package com.disney.wdpro.mmdp.data.model.themes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeCategory;", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpChangeThemeScreenModule;", "affiliation", "", "accessibilityText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "rank", "", "themes", "", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "isActive", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;ILjava/util/List;Z)V", "getRank", "()I", "getThemes", "()Ljava/util/List;", "()Z", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPassThemeCategory extends MmdpChangeThemeScreenModule {
    private final boolean isActive;
    private final int rank;

    @NotNull
    private final List<MmdpPassTheme> themes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpPassThemeCategory(@NotNull String str, @NotNull MmdpAccessibilityText mmdpAccessibilityText, int i, @NotNull List<MmdpPassTheme> list, boolean z) {
        super(str, mmdpAccessibilityText);
        Intrinsics.checkNotNullParameter(str, "affiliation");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(list, "themes");
        this.rank = i;
        this.themes = list;
        this.isActive = z;
    }

    public final int getRank() {
        return this.rank;
    }

    @NotNull
    public final List<MmdpPassTheme> getThemes() {
        return this.themes;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }
}
