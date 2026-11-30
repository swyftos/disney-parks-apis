package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderRawGpPurchaseReminderPeekMenu;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderRawTextConfig;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderTextWithAccessibility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMenuMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderRawGpPurchaseReminderPeekMenu;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$PeekMenuContent;", "<init>", "()V", "map", "input", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGpPurchaseReminderMenuMapper implements ModelMapper<RecommenderRawGpPurchaseReminderPeekMenu, RecommenderReminderCardContent.PeekMenuContent> {
    @Inject
    public RecommenderGpPurchaseReminderMenuMapper() {
    }

    @NotNull
    public RecommenderReminderCardContent.PeekMenuContent map(@NotNull RecommenderRawGpPurchaseReminderPeekMenu input) {
        RecommenderTextWithAccessibility textWithAccessibility;
        RecommenderTextWithAccessibility textWithAccessibility2;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        RecommenderRawTextConfig title = input.getTitle();
        String textAccessibility = null;
        String text = (title == null || (textWithAccessibility2 = title.getTextWithAccessibility()) == null) ? null : textWithAccessibility2.getText();
        RecommenderRawTextConfig title2 = input.getTitle();
        if (title2 != null && (textWithAccessibility = title2.getTextWithAccessibility()) != null) {
            textAccessibility = textWithAccessibility.getTextAccessibility();
        }
        return new RecommenderReminderCardContent.PeekMenuContent(companion.toAccessibilityText(text, textAccessibility));
    }
}
