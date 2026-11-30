package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.commons.RecommenderIconDefaults;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderCardStatus;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderHeaderStatus;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderReminderCardCTA;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderRawTextConfig;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderTextWithAccessibility;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderGpPurchaseReminderMappingData;", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "<init>", "()V", "map", "input", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderReminderCardContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderReminderCardContentMapper.kt\ncom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,69:1\n126#2:70\n153#2,3:71\n*S KotlinDebug\n*F\n+ 1 RecommenderReminderCardContentMapper.kt\ncom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentMapper\n*L\n38#1:70\n38#1:71,3\n*E\n"})
public final class RecommenderReminderCardContentMapper implements ModelMapper<RecommenderGpPurchaseReminderMappingData, RecommenderReminderCardContent> {
    @Inject
    public RecommenderReminderCardContentMapper() {
    }

    @NotNull
    public RecommenderReminderCardContent map(@NotNull RecommenderGpPurchaseReminderMappingData input) {
        RecommenderReminderCardContent.HeaderState headerState;
        String deeplink;
        RecommenderTextWithAccessibility textWithAccessibility;
        RecommenderTextWithAccessibility textWithAccessibility2;
        RecommenderTextWithAccessibility textWithAccessibility3;
        RecommenderTextWithAccessibility textWithAccessibility4;
        RecommenderTextWithAccessibility textWithAccessibility5;
        RecommenderTextWithAccessibility textWithAccessibility6;
        RecommenderTextWithAccessibility textWithAccessibility7;
        RecommenderTextWithAccessibility textWithAccessibility8;
        RecommenderTextWithAccessibility textWithAccessibility9;
        RecommenderTextWithAccessibility textWithAccessibility10;
        RecommenderTextWithAccessibility textWithAccessibility11;
        RecommenderTextWithAccessibility textWithAccessibility12;
        Intrinsics.checkNotNullParameter(input, "input");
        RecommenderHeaderStatus headerState2 = input.getHeaderState();
        if (headerState2 != null) {
            String icon = headerState2.getIcon();
            if (icon == null) {
                icon = RecommenderIconDefaults.UNAVAILABLE_PEPTASIA_ICON;
            }
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            RecommenderRawTextConfig subtitle = headerState2.getSubtitle();
            String text = (subtitle == null || (textWithAccessibility12 = subtitle.getTextWithAccessibility()) == null) ? null : textWithAccessibility12.getText();
            RecommenderRawTextConfig subtitle2 = headerState2.getSubtitle();
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, (subtitle2 == null || (textWithAccessibility11 = subtitle2.getTextWithAccessibility()) == null) ? null : textWithAccessibility11.getTextAccessibility());
            RecommenderRawTextConfig title = headerState2.getTitle();
            String text2 = (title == null || (textWithAccessibility10 = title.getTextWithAccessibility()) == null) ? null : textWithAccessibility10.getText();
            RecommenderRawTextConfig title2 = headerState2.getTitle();
            headerState = new RecommenderReminderCardContent.HeaderState(icon, accessibilityText, companion.toAccessibilityText(text2, (title2 == null || (textWithAccessibility9 = title2.getTextWithAccessibility()) == null) ? null : textWithAccessibility9.getTextAccessibility()));
        } else {
            headerState = null;
        }
        Map<String, RecommenderCardStatus> cardMap = input.getCardMap();
        ArrayList arrayList = new ArrayList(cardMap.size());
        for (Map.Entry<String, RecommenderCardStatus> entry : cardMap.entrySet()) {
            RecommenderCardStatus value = entry.getValue();
            RecommenderReminderCardCTA cardCTA = value.getCardCTA();
            if (cardCTA == null || (deeplink = cardCTA.getDeeplink()) == null) {
                deeplink = "";
            }
            TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
            RecommenderReminderCardCTA cardCTA2 = value.getCardCTA();
            String text3 = (cardCTA2 == null || (textWithAccessibility8 = cardCTA2.getTextWithAccessibility()) == null) ? null : textWithAccessibility8.getText();
            RecommenderReminderCardCTA cardCTA3 = value.getCardCTA();
            RecommenderReminderCardContent.ReminderCardCTA reminderCardCTA = new RecommenderReminderCardContent.ReminderCardCTA(deeplink, companion2.toAccessibilityText(text3, (cardCTA3 == null || (textWithAccessibility7 = cardCTA3.getTextWithAccessibility()) == null) ? null : textWithAccessibility7.getTextAccessibility()));
            RecommenderRawTextConfig cardDescription = value.getCardDescription();
            String text4 = (cardDescription == null || (textWithAccessibility6 = cardDescription.getTextWithAccessibility()) == null) ? null : textWithAccessibility6.getText();
            RecommenderRawTextConfig cardDescription2 = value.getCardDescription();
            TextWithAccessibility accessibilityText2 = companion2.toAccessibilityText(text4, (cardDescription2 == null || (textWithAccessibility5 = cardDescription2.getTextWithAccessibility()) == null) ? null : textWithAccessibility5.getTextAccessibility());
            RecommenderRawTextConfig cardHeader = value.getCardHeader();
            String text5 = (cardHeader == null || (textWithAccessibility4 = cardHeader.getTextWithAccessibility()) == null) ? null : textWithAccessibility4.getText();
            RecommenderRawTextConfig cardHeader2 = value.getCardHeader();
            TextWithAccessibility accessibilityText3 = companion2.toAccessibilityText(text5, (cardHeader2 == null || (textWithAccessibility3 = cardHeader2.getTextWithAccessibility()) == null) ? null : textWithAccessibility3.getTextAccessibility());
            Map<String, MediaFileData> cardThumbnail = value.getCardThumbnail();
            if (cardThumbnail == null) {
                cardThumbnail = MapsKt.emptyMap();
            }
            String cardTypeIcon = value.getCardTypeIcon();
            String str = cardTypeIcon != null ? cardTypeIcon : "";
            RecommenderRawTextConfig cardTypeText = value.getCardTypeText();
            String text6 = (cardTypeText == null || (textWithAccessibility2 = cardTypeText.getTextWithAccessibility()) == null) ? null : textWithAccessibility2.getText();
            RecommenderRawTextConfig cardTypeText2 = value.getCardTypeText();
            arrayList.add(new RecommenderReminderCardContent.CardState(reminderCardCTA, accessibilityText2, accessibilityText3, cardThumbnail, str, companion2.toAccessibilityText(text6, (cardTypeText2 == null || (textWithAccessibility = cardTypeText2.getTextWithAccessibility()) == null) ? null : textWithAccessibility.getTextAccessibility()), entry.getKey()));
        }
        return new RecommenderReminderCardContent(headerState, arrayList);
    }
}
