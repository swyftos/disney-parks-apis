package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCase;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "", "", "", "replacements", "invoke", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl implements RecommenderReplaceTemplateInTextWithAccessibilityUseCase {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderReplaceTemplateInTextWithAccessibilityUseCase
    @NotNull
    public TextWithAccessibility invoke(@Nullable TextWithAccessibility textWithAccessibility, @NotNull Map<String, ? extends Object> replacements) {
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        if ((textWithAccessibility != null ? textWithAccessibility.getText() : null) == null) {
            return new TextWithAccessibility("", "");
        }
        String text = textWithAccessibility.getText();
        String accessibilityText = textWithAccessibility.getAccessibilityText();
        for (Map.Entry<String, ? extends Object> entry : replacements.entrySet()) {
            if (StringsKt.contains$default(textWithAccessibility.getText(), entry.getKey(), false, 2, (Object) null)) {
                text = StringUtils.getThemedString(text, MapsKt.mapOf(TuplesKt.to(entry.getKey(), entry.getValue())), this.crashHelper, "{", "}");
                accessibilityText = StringUtils.getThemedString(accessibilityText, MapsKt.mapOf(TuplesKt.to(entry.getKey(), entry.getValue())), this.crashHelper, "{", "}");
            }
        }
        return new TextWithAccessibility(text, accessibilityText);
    }
}
