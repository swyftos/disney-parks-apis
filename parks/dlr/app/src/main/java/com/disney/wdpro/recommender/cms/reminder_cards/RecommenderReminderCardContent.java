package com.disney.wdpro.recommender.cms.reminder_cards;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u001bB\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "", "headerType", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$HeaderState;", "cardTypes", "", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$CardState;", "<init>", "(Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$HeaderState;Ljava/util/List;)V", "getHeaderType", "()Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$HeaderState;", "getCardTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HeaderState", "CardState", "ReminderCardCTA", "PeekMenuContent", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderReminderCardContent {

    @NotNull
    public static final String REPLACE_DATE = "{monthDay}";

    @NotNull
    public static final String REPLACE_TIME = "{time}";

    @NotNull
    private final List<CardState> cardTypes;

    @Nullable
    private final HeaderState headerType;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\tJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÂ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$CardState;", "", "cardCTA", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$ReminderCardCTA;", "cardDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardHeader", "cardThumbnail", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "cardTypeIcon", "cardTypeText", "statusKey", "<init>", "(Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$ReminderCardCTA;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getCardCTA", "()Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$ReminderCardCTA;", "getCardHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardThumbnail", "()Ljava/util/Map;", "getCardTypeIcon", "()Ljava/lang/String;", "getCardTypeText", "getStatusKey", "getDescription", "time", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CardState {

        @Nullable
        private final ReminderCardCTA cardCTA;

        @NotNull
        private final TextWithAccessibility cardDescription;

        @NotNull
        private final TextWithAccessibility cardHeader;

        @NotNull
        private final Map<String, MediaFileData> cardThumbnail;

        @NotNull
        private final String cardTypeIcon;

        @NotNull
        private final TextWithAccessibility cardTypeText;

        @NotNull
        private final String statusKey;

        public CardState(@Nullable ReminderCardCTA reminderCardCTA, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Map<String, MediaFileData> map, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "cardDescription");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "cardHeader");
            Intrinsics.checkNotNullParameter(map, "cardThumbnail");
            Intrinsics.checkNotNullParameter(str, "cardTypeIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "cardTypeText");
            Intrinsics.checkNotNullParameter(str2, "statusKey");
            this.cardCTA = reminderCardCTA;
            this.cardDescription = textWithAccessibility;
            this.cardHeader = textWithAccessibility2;
            this.cardThumbnail = map;
            this.cardTypeIcon = str;
            this.cardTypeText = textWithAccessibility3;
            this.statusKey = str2;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final TextWithAccessibility getCardDescription() {
            return this.cardDescription;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CardState copy$default(CardState cardState, ReminderCardCTA reminderCardCTA, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Map map, String str, TextWithAccessibility textWithAccessibility3, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                reminderCardCTA = cardState.cardCTA;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = cardState.cardDescription;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = cardState.cardHeader;
            }
            if ((i & 8) != 0) {
                map = cardState.cardThumbnail;
            }
            if ((i & 16) != 0) {
                str = cardState.cardTypeIcon;
            }
            if ((i & 32) != 0) {
                textWithAccessibility3 = cardState.cardTypeText;
            }
            if ((i & 64) != 0) {
                str2 = cardState.statusKey;
            }
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            String str3 = str2;
            String str4 = str;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility2;
            return cardState.copy(reminderCardCTA, textWithAccessibility, textWithAccessibility5, map, str4, textWithAccessibility4, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReminderCardCTA getCardCTA() {
            return this.cardCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getCardHeader() {
            return this.cardHeader;
        }

        @NotNull
        public final Map<String, MediaFileData> component4() {
            return this.cardThumbnail;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCardTypeIcon() {
            return this.cardTypeIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getCardTypeText() {
            return this.cardTypeText;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getStatusKey() {
            return this.statusKey;
        }

        @NotNull
        public final CardState copy(@Nullable ReminderCardCTA cardCTA, @NotNull TextWithAccessibility cardDescription, @NotNull TextWithAccessibility cardHeader, @NotNull Map<String, MediaFileData> cardThumbnail, @NotNull String cardTypeIcon, @NotNull TextWithAccessibility cardTypeText, @NotNull String statusKey) {
            Intrinsics.checkNotNullParameter(cardDescription, "cardDescription");
            Intrinsics.checkNotNullParameter(cardHeader, "cardHeader");
            Intrinsics.checkNotNullParameter(cardThumbnail, "cardThumbnail");
            Intrinsics.checkNotNullParameter(cardTypeIcon, "cardTypeIcon");
            Intrinsics.checkNotNullParameter(cardTypeText, "cardTypeText");
            Intrinsics.checkNotNullParameter(statusKey, "statusKey");
            return new CardState(cardCTA, cardDescription, cardHeader, cardThumbnail, cardTypeIcon, cardTypeText, statusKey);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardState)) {
                return false;
            }
            CardState cardState = (CardState) other;
            return Intrinsics.areEqual(this.cardCTA, cardState.cardCTA) && Intrinsics.areEqual(this.cardDescription, cardState.cardDescription) && Intrinsics.areEqual(this.cardHeader, cardState.cardHeader) && Intrinsics.areEqual(this.cardThumbnail, cardState.cardThumbnail) && Intrinsics.areEqual(this.cardTypeIcon, cardState.cardTypeIcon) && Intrinsics.areEqual(this.cardTypeText, cardState.cardTypeText) && Intrinsics.areEqual(this.statusKey, cardState.statusKey);
        }

        @Nullable
        public final ReminderCardCTA getCardCTA() {
            return this.cardCTA;
        }

        @NotNull
        public final TextWithAccessibility getCardHeader() {
            return this.cardHeader;
        }

        @NotNull
        public final Map<String, MediaFileData> getCardThumbnail() {
            return this.cardThumbnail;
        }

        @NotNull
        public final String getCardTypeIcon() {
            return this.cardTypeIcon;
        }

        @NotNull
        public final TextWithAccessibility getCardTypeText() {
            return this.cardTypeText;
        }

        @NotNull
        public final TextWithAccessibility getDescription(@Nullable String time) {
            return time != null ? new TextWithAccessibility(StringsKt.replace$default(this.cardDescription.getText(), RecommenderReminderCardContent.REPLACE_TIME, time, false, 4, (Object) null), StringsKt.replace$default(this.cardDescription.getAccessibilityText(), RecommenderReminderCardContent.REPLACE_TIME, time, false, 4, (Object) null)) : this.cardDescription;
        }

        @NotNull
        public final String getStatusKey() {
            return this.statusKey;
        }

        public int hashCode() {
            ReminderCardCTA reminderCardCTA = this.cardCTA;
            return ((((((((((((reminderCardCTA == null ? 0 : reminderCardCTA.hashCode()) * 31) + this.cardDescription.hashCode()) * 31) + this.cardHeader.hashCode()) * 31) + this.cardThumbnail.hashCode()) * 31) + this.cardTypeIcon.hashCode()) * 31) + this.cardTypeText.hashCode()) * 31) + this.statusKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardState(cardCTA=" + this.cardCTA + ", cardDescription=" + this.cardDescription + ", cardHeader=" + this.cardHeader + ", cardThumbnail=" + this.cardThumbnail + ", cardTypeIcon=" + this.cardTypeIcon + ", cardTypeText=" + this.cardTypeText + ", statusKey=" + this.statusKey + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÂ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$HeaderState;", "", "icon", "", "subtitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Ljava/lang/String;", "getSubtitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitle", "time", "date", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeaderState {

        @NotNull
        private final String icon;

        @NotNull
        private final TextWithAccessibility subtitle;

        @NotNull
        private final TextWithAccessibility title;

        public HeaderState(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(str, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "subtitle");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
            this.icon = str;
            this.subtitle = textWithAccessibility;
            this.title = textWithAccessibility2;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final TextWithAccessibility getTitle() {
            return this.title;
        }

        public static /* synthetic */ HeaderState copy$default(HeaderState headerState, String str, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = headerState.icon;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = headerState.subtitle;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = headerState.title;
            }
            return headerState.copy(str, textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final HeaderState copy(@NotNull String icon, @NotNull TextWithAccessibility subtitle, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(title, "title");
            return new HeaderState(icon, subtitle, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderState)) {
                return false;
            }
            HeaderState headerState = (HeaderState) other;
            return Intrinsics.areEqual(this.icon, headerState.icon) && Intrinsics.areEqual(this.subtitle, headerState.subtitle) && Intrinsics.areEqual(this.title, headerState.title);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final TextWithAccessibility getTitle(@Nullable String time, @Nullable String date) {
            String str = time == null ? "" : time;
            String str2 = date == null ? "" : date;
            return new TextWithAccessibility(StringsKt.replace$default(StringsKt.replace$default(this.title.getText(), RecommenderReminderCardContent.REPLACE_DATE, str2, false, 4, (Object) null), RecommenderReminderCardContent.REPLACE_TIME, str, false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(this.title.getAccessibilityText(), RecommenderReminderCardContent.REPLACE_DATE, str2, false, 4, (Object) null), RecommenderReminderCardContent.REPLACE_TIME, str, false, 4, (Object) null));
        }

        public int hashCode() {
            return (((this.icon.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeaderState(icon=" + this.icon + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$PeekMenuContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PeekMenuContent {

        @NotNull
        private final TextWithAccessibility title;

        public PeekMenuContent(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ PeekMenuContent copy$default(PeekMenuContent peekMenuContent, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = peekMenuContent.title;
            }
            return peekMenuContent.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final PeekMenuContent copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new PeekMenuContent(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PeekMenuContent) && Intrinsics.areEqual(this.title, ((PeekMenuContent) other).title);
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "PeekMenuContent(title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$ReminderCardCTA;", "", "deeplink", "", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDeeplink", "()Ljava/lang/String;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReminderCardCTA {

        @NotNull
        private final String deeplink;

        @NotNull
        private final TextWithAccessibility textWithAccessibility;

        public ReminderCardCTA(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(str, "deeplink");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            this.deeplink = str;
            this.textWithAccessibility = textWithAccessibility;
        }

        public static /* synthetic */ ReminderCardCTA copy$default(ReminderCardCTA reminderCardCTA, String str, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reminderCardCTA.deeplink;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = reminderCardCTA.textWithAccessibility;
            }
            return reminderCardCTA.copy(str, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        @NotNull
        public final ReminderCardCTA copy(@NotNull String deeplink, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            return new ReminderCardCTA(deeplink, textWithAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReminderCardCTA)) {
                return false;
            }
            ReminderCardCTA reminderCardCTA = (ReminderCardCTA) other;
            return Intrinsics.areEqual(this.deeplink, reminderCardCTA.deeplink) && Intrinsics.areEqual(this.textWithAccessibility, reminderCardCTA.textWithAccessibility);
        }

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        public int hashCode() {
            return (this.deeplink.hashCode() * 31) + this.textWithAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReminderCardCTA(deeplink=" + this.deeplink + ", textWithAccessibility=" + this.textWithAccessibility + ")";
        }
    }

    public RecommenderReminderCardContent(@Nullable HeaderState headerState, @NotNull List<CardState> list) {
        Intrinsics.checkNotNullParameter(list, "cardTypes");
        this.headerType = headerState;
        this.cardTypes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderReminderCardContent copy$default(RecommenderReminderCardContent recommenderReminderCardContent, HeaderState headerState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            headerState = recommenderReminderCardContent.headerType;
        }
        if ((i & 2) != 0) {
            list = recommenderReminderCardContent.cardTypes;
        }
        return recommenderReminderCardContent.copy(headerState, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeaderState getHeaderType() {
        return this.headerType;
    }

    @NotNull
    public final List<CardState> component2() {
        return this.cardTypes;
    }

    @NotNull
    public final RecommenderReminderCardContent copy(@Nullable HeaderState headerType, @NotNull List<CardState> cardTypes) {
        Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
        return new RecommenderReminderCardContent(headerType, cardTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderReminderCardContent)) {
            return false;
        }
        RecommenderReminderCardContent recommenderReminderCardContent = (RecommenderReminderCardContent) other;
        return Intrinsics.areEqual(this.headerType, recommenderReminderCardContent.headerType) && Intrinsics.areEqual(this.cardTypes, recommenderReminderCardContent.cardTypes);
    }

    @NotNull
    public final List<CardState> getCardTypes() {
        return this.cardTypes;
    }

    @Nullable
    public final HeaderState getHeaderType() {
        return this.headerType;
    }

    public int hashCode() {
        HeaderState headerState = this.headerType;
        return ((headerState == null ? 0 : headerState.hashCode()) * 31) + this.cardTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "RecommenderReminderCardContent(headerType=" + this.headerType + ", cardTypes=" + this.cardTypes + ")";
    }
}
