package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "", "<init>", "()V", "RACardTrackingContent", "ReminderCardTrackingContent", "PremierBannerTrackingContent", "BundleBannerTrackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class RecommenderTrackingContent {
    public static final int $stable = 0;

    public /* synthetic */ RecommenderTrackingContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecommenderTrackingContent() {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jk\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u000bHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "selectedPark", "", "selectedDate", "Ljava/util/Date;", "isOnboarded", "", "vqTypeEnum", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "orderIndex", "", "subOrderIndex", "type", "time", "Ljava/time/LocalDateTime;", "productContentId", "<init>", "(Ljava/lang/String;Ljava/util/Date;ZLcom/disney/wdpro/recommender/core/utils/VQTypeEnum;IILjava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;)V", "getSelectedPark", "()Ljava/lang/String;", "getSelectedDate", "()Ljava/util/Date;", "()Z", "getVqTypeEnum", "()Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "getOrderIndex", "()I", "getSubOrderIndex", "getType", "getTime", "()Ljava/time/LocalDateTime;", "getProductContentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ReminderCardTrackingContent extends RecommenderTrackingContent {
        public static final int $stable = 8;
        private final boolean isOnboarded;
        private final int orderIndex;

        @Nullable
        private final String productContentId;

        @Nullable
        private final Date selectedDate;

        @NotNull
        private final String selectedPark;
        private final int subOrderIndex;

        @Nullable
        private final LocalDateTime time;

        @NotNull
        private final String type;

        @Nullable
        private final VQTypeEnum vqTypeEnum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReminderCardTrackingContent(@NotNull String str, @Nullable Date date, boolean z, @Nullable VQTypeEnum vQTypeEnum, int i, int i2, @NotNull String str2, @Nullable LocalDateTime localDateTime, @Nullable String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "selectedPark");
            Intrinsics.checkNotNullParameter(str2, "type");
            this.selectedPark = str;
            this.selectedDate = date;
            this.isOnboarded = z;
            this.vqTypeEnum = vQTypeEnum;
            this.orderIndex = i;
            this.subOrderIndex = i2;
            this.type = str2;
            this.time = localDateTime;
            this.productContentId = str3;
        }

        public static /* synthetic */ ReminderCardTrackingContent copy$default(ReminderCardTrackingContent reminderCardTrackingContent, String str, Date date, boolean z, VQTypeEnum vQTypeEnum, int i, int i2, String str2, LocalDateTime localDateTime, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = reminderCardTrackingContent.selectedPark;
            }
            if ((i3 & 2) != 0) {
                date = reminderCardTrackingContent.selectedDate;
            }
            if ((i3 & 4) != 0) {
                z = reminderCardTrackingContent.isOnboarded;
            }
            if ((i3 & 8) != 0) {
                vQTypeEnum = reminderCardTrackingContent.vqTypeEnum;
            }
            if ((i3 & 16) != 0) {
                i = reminderCardTrackingContent.orderIndex;
            }
            if ((i3 & 32) != 0) {
                i2 = reminderCardTrackingContent.subOrderIndex;
            }
            if ((i3 & 64) != 0) {
                str2 = reminderCardTrackingContent.type;
            }
            if ((i3 & 128) != 0) {
                localDateTime = reminderCardTrackingContent.time;
            }
            if ((i3 & 256) != 0) {
                str3 = reminderCardTrackingContent.productContentId;
            }
            LocalDateTime localDateTime2 = localDateTime;
            String str4 = str3;
            int i4 = i2;
            String str5 = str2;
            int i5 = i;
            boolean z2 = z;
            return reminderCardTrackingContent.copy(str, date, z2, vQTypeEnum, i5, i4, str5, localDateTime2, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VQTypeEnum getVqTypeEnum() {
            return this.vqTypeEnum;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getOrderIndex() {
            return this.orderIndex;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final LocalDateTime getTime() {
            return this.time;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final ReminderCardTrackingContent copy(@NotNull String selectedPark, @Nullable Date selectedDate, boolean isOnboarded, @Nullable VQTypeEnum vqTypeEnum, int orderIndex, int subOrderIndex, @NotNull String type, @Nullable LocalDateTime time, @Nullable String productContentId) {
            Intrinsics.checkNotNullParameter(selectedPark, "selectedPark");
            Intrinsics.checkNotNullParameter(type, "type");
            return new ReminderCardTrackingContent(selectedPark, selectedDate, isOnboarded, vqTypeEnum, orderIndex, subOrderIndex, type, time, productContentId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReminderCardTrackingContent)) {
                return false;
            }
            ReminderCardTrackingContent reminderCardTrackingContent = (ReminderCardTrackingContent) other;
            return Intrinsics.areEqual(this.selectedPark, reminderCardTrackingContent.selectedPark) && Intrinsics.areEqual(this.selectedDate, reminderCardTrackingContent.selectedDate) && this.isOnboarded == reminderCardTrackingContent.isOnboarded && this.vqTypeEnum == reminderCardTrackingContent.vqTypeEnum && this.orderIndex == reminderCardTrackingContent.orderIndex && this.subOrderIndex == reminderCardTrackingContent.subOrderIndex && Intrinsics.areEqual(this.type, reminderCardTrackingContent.type) && Intrinsics.areEqual(this.time, reminderCardTrackingContent.time) && Intrinsics.areEqual(this.productContentId, reminderCardTrackingContent.productContentId);
        }

        public final int getOrderIndex() {
            return this.orderIndex;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @NotNull
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @Nullable
        public final LocalDateTime getTime() {
            return this.time;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final VQTypeEnum getVqTypeEnum() {
            return this.vqTypeEnum;
        }

        public int hashCode() {
            int iHashCode = this.selectedPark.hashCode() * 31;
            Date date = this.selectedDate;
            int iHashCode2 = (((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
            VQTypeEnum vQTypeEnum = this.vqTypeEnum;
            int iHashCode3 = (((((((iHashCode2 + (vQTypeEnum == null ? 0 : vQTypeEnum.hashCode())) * 31) + Integer.hashCode(this.orderIndex)) * 31) + Integer.hashCode(this.subOrderIndex)) * 31) + this.type.hashCode()) * 31;
            LocalDateTime localDateTime = this.time;
            int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
            String str = this.productContentId;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "ReminderCardTrackingContent(selectedPark=" + this.selectedPark + ", selectedDate=" + this.selectedDate + ", isOnboarded=" + this.isOnboarded + ", vqTypeEnum=" + this.vqTypeEnum + ", orderIndex=" + this.orderIndex + ", subOrderIndex=" + this.subOrderIndex + ", type=" + this.type + ", time=" + this.time + ", productContentId=" + this.productContentId + ")";
        }

        public /* synthetic */ ReminderCardTrackingContent(String str, Date date, boolean z, VQTypeEnum vQTypeEnum, int i, int i2, String str2, LocalDateTime localDateTime, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, date, z, vQTypeEnum, (i3 & 16) != 0 ? 0 : i, i2, (i3 & 64) != 0 ? "" : str2, (i3 & 128) != 0 ? null : localDateTime, str3);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jq\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006/"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "orderIndex", "", "type", "", "moduleTitle", "subOrderIndex", "oneSourceID", "section", "entitlement", "selectedDate", "Ljava/util/Date;", "selectedPark", "productContentId", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "getOrderIndex", "()I", "getType", "()Ljava/lang/String;", "getModuleTitle", "getSubOrderIndex", "getOneSourceID", "getSection", "getEntitlement", "getSelectedDate", "()Ljava/util/Date;", "getSelectedPark", "getProductContentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PremierBannerTrackingContent extends RecommenderTrackingContent {
        public static final int $stable = 8;

        @NotNull
        private final String entitlement;

        @NotNull
        private final String moduleTitle;

        @NotNull
        private final String oneSourceID;
        private final int orderIndex;

        @Nullable
        private final String productContentId;

        @NotNull
        private final String section;

        @NotNull
        private final Date selectedDate;

        @Nullable
        private final String selectedPark;
        private final int subOrderIndex;

        @NotNull
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierBannerTrackingContent(int i, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Date date, @Nullable String str6, @Nullable String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(str2, "moduleTitle");
            Intrinsics.checkNotNullParameter(str3, "oneSourceID");
            Intrinsics.checkNotNullParameter(str4, "section");
            Intrinsics.checkNotNullParameter(str5, "entitlement");
            Intrinsics.checkNotNullParameter(date, "selectedDate");
            this.orderIndex = i;
            this.type = str;
            this.moduleTitle = str2;
            this.subOrderIndex = i2;
            this.oneSourceID = str3;
            this.section = str4;
            this.entitlement = str5;
            this.selectedDate = date;
            this.selectedPark = str6;
            this.productContentId = str7;
        }

        public static /* synthetic */ PremierBannerTrackingContent copy$default(PremierBannerTrackingContent premierBannerTrackingContent, int i, String str, String str2, int i2, String str3, String str4, String str5, Date date, String str6, String str7, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = premierBannerTrackingContent.orderIndex;
            }
            if ((i3 & 2) != 0) {
                str = premierBannerTrackingContent.type;
            }
            if ((i3 & 4) != 0) {
                str2 = premierBannerTrackingContent.moduleTitle;
            }
            if ((i3 & 8) != 0) {
                i2 = premierBannerTrackingContent.subOrderIndex;
            }
            if ((i3 & 16) != 0) {
                str3 = premierBannerTrackingContent.oneSourceID;
            }
            if ((i3 & 32) != 0) {
                str4 = premierBannerTrackingContent.section;
            }
            if ((i3 & 64) != 0) {
                str5 = premierBannerTrackingContent.entitlement;
            }
            if ((i3 & 128) != 0) {
                date = premierBannerTrackingContent.selectedDate;
            }
            if ((i3 & 256) != 0) {
                str6 = premierBannerTrackingContent.selectedPark;
            }
            if ((i3 & 512) != 0) {
                str7 = premierBannerTrackingContent.productContentId;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            Date date2 = date;
            String str11 = str3;
            String str12 = str4;
            return premierBannerTrackingContent.copy(i, str, str2, i2, str11, str12, str10, date2, str8, str9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOrderIndex() {
            return this.orderIndex;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOneSourceID() {
            return this.oneSourceID;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSection() {
            return this.section;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getEntitlement() {
            return this.entitlement;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        @NotNull
        public final PremierBannerTrackingContent copy(int orderIndex, @NotNull String type, @NotNull String moduleTitle, int subOrderIndex, @NotNull String oneSourceID, @NotNull String section, @NotNull String entitlement, @NotNull Date selectedDate, @Nullable String selectedPark, @Nullable String productContentId) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
            Intrinsics.checkNotNullParameter(oneSourceID, "oneSourceID");
            Intrinsics.checkNotNullParameter(section, "section");
            Intrinsics.checkNotNullParameter(entitlement, "entitlement");
            Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
            return new PremierBannerTrackingContent(orderIndex, type, moduleTitle, subOrderIndex, oneSourceID, section, entitlement, selectedDate, selectedPark, productContentId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierBannerTrackingContent)) {
                return false;
            }
            PremierBannerTrackingContent premierBannerTrackingContent = (PremierBannerTrackingContent) other;
            return this.orderIndex == premierBannerTrackingContent.orderIndex && Intrinsics.areEqual(this.type, premierBannerTrackingContent.type) && Intrinsics.areEqual(this.moduleTitle, premierBannerTrackingContent.moduleTitle) && this.subOrderIndex == premierBannerTrackingContent.subOrderIndex && Intrinsics.areEqual(this.oneSourceID, premierBannerTrackingContent.oneSourceID) && Intrinsics.areEqual(this.section, premierBannerTrackingContent.section) && Intrinsics.areEqual(this.entitlement, premierBannerTrackingContent.entitlement) && Intrinsics.areEqual(this.selectedDate, premierBannerTrackingContent.selectedDate) && Intrinsics.areEqual(this.selectedPark, premierBannerTrackingContent.selectedPark) && Intrinsics.areEqual(this.productContentId, premierBannerTrackingContent.productContentId);
        }

        @NotNull
        public final String getEntitlement() {
            return this.entitlement;
        }

        @NotNull
        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        @NotNull
        public final String getOneSourceID() {
            return this.oneSourceID;
        }

        public final int getOrderIndex() {
            return this.orderIndex;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final String getSection() {
            return this.section;
        }

        @NotNull
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((Integer.hashCode(this.orderIndex) * 31) + this.type.hashCode()) * 31) + this.moduleTitle.hashCode()) * 31) + Integer.hashCode(this.subOrderIndex)) * 31) + this.oneSourceID.hashCode()) * 31) + this.section.hashCode()) * 31) + this.entitlement.hashCode()) * 31) + this.selectedDate.hashCode()) * 31;
            String str = this.selectedPark;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productContentId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PremierBannerTrackingContent(orderIndex=" + this.orderIndex + ", type=" + this.type + ", moduleTitle=" + this.moduleTitle + ", subOrderIndex=" + this.subOrderIndex + ", oneSourceID=" + this.oneSourceID + ", section=" + this.section + ", entitlement=" + this.entitlement + ", selectedDate=" + this.selectedDate + ", selectedPark=" + this.selectedPark + ", productContentId=" + this.productContentId + ")";
        }

        public /* synthetic */ PremierBannerTrackingContent(int i, String str, String str2, int i2, String str3, String str4, String str5, Date date, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, str, str2, i2, str3, str4, str5, date, (i3 & 256) != 0 ? null : str6, str7);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008a\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\u0007HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u000b\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00065"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "selectedPark", "", "selectedDate", "Ljava/util/Date;", "orderIndex", "", "subOrderIndex", "raBullets", "", "isOnboarded", "", "vqTypeEnum", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "partySizeMakeup", "recommendedActivityType", "productContentId", "<init>", "(Ljava/lang/String;Ljava/util/Date;IILjava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSelectedPark", "()Ljava/lang/String;", "getSelectedDate", "()Ljava/util/Date;", "getOrderIndex", "()I", "getSubOrderIndex", "getRaBullets", "()Ljava/util/Map;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVqTypeEnum", "()Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "getPartySizeMakeup", "getRecommendedActivityType", "getProductContentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/util/Date;IILjava/util/Map;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "equals", "other", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class RACardTrackingContent extends RecommenderTrackingContent {
        public static final int $stable = 8;

        @Nullable
        private final Boolean isOnboarded;
        private final int orderIndex;

        @NotNull
        private final String partySizeMakeup;

        @Nullable
        private final String productContentId;

        @Nullable
        private final Map<String, String> raBullets;

        @Nullable
        private final String recommendedActivityType;

        @Nullable
        private final Date selectedDate;

        @NotNull
        private final String selectedPark;
        private final int subOrderIndex;

        @Nullable
        private final VQTypeEnum vqTypeEnum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RACardTrackingContent(@NotNull String str, @Nullable Date date, int i, int i2, @Nullable Map<String, String> map, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "selectedPark");
            Intrinsics.checkNotNullParameter(str2, "partySizeMakeup");
            this.selectedPark = str;
            this.selectedDate = date;
            this.orderIndex = i;
            this.subOrderIndex = i2;
            this.raBullets = map;
            this.isOnboarded = bool;
            this.vqTypeEnum = vQTypeEnum;
            this.partySizeMakeup = str2;
            this.recommendedActivityType = str3;
            this.productContentId = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RACardTrackingContent copy$default(RACardTrackingContent rACardTrackingContent, String str, Date date, int i, int i2, Map map, Boolean bool, VQTypeEnum vQTypeEnum, String str2, String str3, String str4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = rACardTrackingContent.selectedPark;
            }
            if ((i3 & 2) != 0) {
                date = rACardTrackingContent.selectedDate;
            }
            if ((i3 & 4) != 0) {
                i = rACardTrackingContent.orderIndex;
            }
            if ((i3 & 8) != 0) {
                i2 = rACardTrackingContent.subOrderIndex;
            }
            if ((i3 & 16) != 0) {
                map = rACardTrackingContent.raBullets;
            }
            if ((i3 & 32) != 0) {
                bool = rACardTrackingContent.isOnboarded;
            }
            if ((i3 & 64) != 0) {
                vQTypeEnum = rACardTrackingContent.vqTypeEnum;
            }
            if ((i3 & 128) != 0) {
                str2 = rACardTrackingContent.partySizeMakeup;
            }
            if ((i3 & 256) != 0) {
                str3 = rACardTrackingContent.recommendedActivityType;
            }
            if ((i3 & 512) != 0) {
                str4 = rACardTrackingContent.productContentId;
            }
            String str5 = str3;
            String str6 = str4;
            VQTypeEnum vQTypeEnum2 = vQTypeEnum;
            String str7 = str2;
            Map map2 = map;
            Boolean bool2 = bool;
            return rACardTrackingContent.copy(str, date, i, i2, map2, bool2, vQTypeEnum2, str7, str5, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOrderIndex() {
            return this.orderIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @Nullable
        public final Map<String, String> component5() {
            return this.raBullets;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final VQTypeEnum getVqTypeEnum() {
            return this.vqTypeEnum;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPartySizeMakeup() {
            return this.partySizeMakeup;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getRecommendedActivityType() {
            return this.recommendedActivityType;
        }

        @NotNull
        public final RACardTrackingContent copy(@NotNull String selectedPark, @Nullable Date selectedDate, int orderIndex, int subOrderIndex, @Nullable Map<String, String> raBullets, @Nullable Boolean isOnboarded, @Nullable VQTypeEnum vqTypeEnum, @NotNull String partySizeMakeup, @Nullable String recommendedActivityType, @Nullable String productContentId) {
            Intrinsics.checkNotNullParameter(selectedPark, "selectedPark");
            Intrinsics.checkNotNullParameter(partySizeMakeup, "partySizeMakeup");
            return new RACardTrackingContent(selectedPark, selectedDate, orderIndex, subOrderIndex, raBullets, isOnboarded, vqTypeEnum, partySizeMakeup, recommendedActivityType, productContentId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RACardTrackingContent)) {
                return false;
            }
            RACardTrackingContent rACardTrackingContent = (RACardTrackingContent) other;
            return Intrinsics.areEqual(this.selectedPark, rACardTrackingContent.selectedPark) && Intrinsics.areEqual(this.selectedDate, rACardTrackingContent.selectedDate) && this.orderIndex == rACardTrackingContent.orderIndex && this.subOrderIndex == rACardTrackingContent.subOrderIndex && Intrinsics.areEqual(this.raBullets, rACardTrackingContent.raBullets) && Intrinsics.areEqual(this.isOnboarded, rACardTrackingContent.isOnboarded) && this.vqTypeEnum == rACardTrackingContent.vqTypeEnum && Intrinsics.areEqual(this.partySizeMakeup, rACardTrackingContent.partySizeMakeup) && Intrinsics.areEqual(this.recommendedActivityType, rACardTrackingContent.recommendedActivityType) && Intrinsics.areEqual(this.productContentId, rACardTrackingContent.productContentId);
        }

        public final int getOrderIndex() {
            return this.orderIndex;
        }

        @NotNull
        public final String getPartySizeMakeup() {
            return this.partySizeMakeup;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @Nullable
        public final Map<String, String> getRaBullets() {
            return this.raBullets;
        }

        @Nullable
        public final String getRecommendedActivityType() {
            return this.recommendedActivityType;
        }

        @Nullable
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @NotNull
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        @Nullable
        public final VQTypeEnum getVqTypeEnum() {
            return this.vqTypeEnum;
        }

        public int hashCode() {
            int iHashCode = this.selectedPark.hashCode() * 31;
            Date date = this.selectedDate;
            int iHashCode2 = (((((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Integer.hashCode(this.orderIndex)) * 31) + Integer.hashCode(this.subOrderIndex)) * 31;
            Map<String, String> map = this.raBullets;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            Boolean bool = this.isOnboarded;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            VQTypeEnum vQTypeEnum = this.vqTypeEnum;
            int iHashCode5 = (((iHashCode4 + (vQTypeEnum == null ? 0 : vQTypeEnum.hashCode())) * 31) + this.partySizeMakeup.hashCode()) * 31;
            String str = this.recommendedActivityType;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productContentId;
            return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
        }

        @Nullable
        public final Boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "RACardTrackingContent(selectedPark=" + this.selectedPark + ", selectedDate=" + this.selectedDate + ", orderIndex=" + this.orderIndex + ", subOrderIndex=" + this.subOrderIndex + ", raBullets=" + this.raBullets + ", isOnboarded=" + this.isOnboarded + ", vqTypeEnum=" + this.vqTypeEnum + ", partySizeMakeup=" + this.partySizeMakeup + ", recommendedActivityType=" + this.recommendedActivityType + ", productContentId=" + this.productContentId + ")";
        }

        public /* synthetic */ RACardTrackingContent(String str, Date date, int i, int i2, Map map, Boolean bool, VQTypeEnum vQTypeEnum, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : date, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? null : map, (i3 & 32) != 0 ? null : bool, (i3 & 64) != 0 ? null : vQTypeEnum, str2, (i3 & 256) != 0 ? null : str3, (i3 & 512) != 0 ? null : str4);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u009f\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0007HÖ\u0001J\t\u0010;\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 ¨\u0006<"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "state", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "isDayOf", "", "orderIndex", "", "subOrderIndex", "isOnboarded", "selectedDate", "Ljava/util/Date;", "selectedPark", "", "facilityName", "oneSourceID", "moduleTitle", "mustDo", "entitlement", "parkName", "productContentId", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;ZIIZLjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getState", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "()Z", "getOrderIndex", "()I", "getSubOrderIndex", "getSelectedDate", "()Ljava/util/Date;", "getSelectedPark", "()Ljava/lang/String;", "getFacilityName", "getOneSourceID", "getModuleTitle", "getMustDo", "getEntitlement", "getParkName", "getProductContentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BundleBannerTrackingContent extends RecommenderTrackingContent {
        public static final int $stable = 8;

        @NotNull
        private final String entitlement;

        @Nullable
        private final String facilityName;
        private final boolean isDayOf;
        private final boolean isOnboarded;

        @NotNull
        private final String moduleTitle;

        @NotNull
        private final String mustDo;

        @Nullable
        private final String oneSourceID;
        private final int orderIndex;

        @Nullable
        private final String parkName;

        @Nullable
        private final String productContentId;

        @NotNull
        private final Date selectedDate;

        @Nullable
        private final String selectedPark;

        @NotNull
        private final RecommenderLLBundleContent.BundleBannerStates state;
        private final int subOrderIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BundleBannerTrackingContent(@NotNull RecommenderLLBundleContent.BundleBannerStates bundleBannerStates, boolean z, int i, int i2, boolean z2, @NotNull Date date, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8) {
            super(null);
            Intrinsics.checkNotNullParameter(bundleBannerStates, "state");
            Intrinsics.checkNotNullParameter(date, "selectedDate");
            Intrinsics.checkNotNullParameter(str4, "moduleTitle");
            Intrinsics.checkNotNullParameter(str5, "mustDo");
            Intrinsics.checkNotNullParameter(str6, "entitlement");
            this.state = bundleBannerStates;
            this.isDayOf = z;
            this.orderIndex = i;
            this.subOrderIndex = i2;
            this.isOnboarded = z2;
            this.selectedDate = date;
            this.selectedPark = str;
            this.facilityName = str2;
            this.oneSourceID = str3;
            this.moduleTitle = str4;
            this.mustDo = str5;
            this.entitlement = str6;
            this.parkName = str7;
            this.productContentId = str8;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecommenderLLBundleContent.BundleBannerStates getState() {
            return this.state;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getMustDo() {
            return this.mustDo;
        }

        @NotNull
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getEntitlement() {
            return this.entitlement;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsDayOf() {
            return this.isDayOf;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOrderIndex() {
            return this.orderIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getOneSourceID() {
            return this.oneSourceID;
        }

        @NotNull
        public final BundleBannerTrackingContent copy(@NotNull RecommenderLLBundleContent.BundleBannerStates state, boolean isDayOf, int orderIndex, int subOrderIndex, boolean isOnboarded, @NotNull Date selectedDate, @Nullable String selectedPark, @Nullable String facilityName, @Nullable String oneSourceID, @NotNull String moduleTitle, @NotNull String mustDo, @NotNull String entitlement, @Nullable String parkName, @Nullable String productContentId) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
            Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
            Intrinsics.checkNotNullParameter(mustDo, "mustDo");
            Intrinsics.checkNotNullParameter(entitlement, "entitlement");
            return new BundleBannerTrackingContent(state, isDayOf, orderIndex, subOrderIndex, isOnboarded, selectedDate, selectedPark, facilityName, oneSourceID, moduleTitle, mustDo, entitlement, parkName, productContentId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleBannerTrackingContent)) {
                return false;
            }
            BundleBannerTrackingContent bundleBannerTrackingContent = (BundleBannerTrackingContent) other;
            return this.state == bundleBannerTrackingContent.state && this.isDayOf == bundleBannerTrackingContent.isDayOf && this.orderIndex == bundleBannerTrackingContent.orderIndex && this.subOrderIndex == bundleBannerTrackingContent.subOrderIndex && this.isOnboarded == bundleBannerTrackingContent.isOnboarded && Intrinsics.areEqual(this.selectedDate, bundleBannerTrackingContent.selectedDate) && Intrinsics.areEqual(this.selectedPark, bundleBannerTrackingContent.selectedPark) && Intrinsics.areEqual(this.facilityName, bundleBannerTrackingContent.facilityName) && Intrinsics.areEqual(this.oneSourceID, bundleBannerTrackingContent.oneSourceID) && Intrinsics.areEqual(this.moduleTitle, bundleBannerTrackingContent.moduleTitle) && Intrinsics.areEqual(this.mustDo, bundleBannerTrackingContent.mustDo) && Intrinsics.areEqual(this.entitlement, bundleBannerTrackingContent.entitlement) && Intrinsics.areEqual(this.parkName, bundleBannerTrackingContent.parkName) && Intrinsics.areEqual(this.productContentId, bundleBannerTrackingContent.productContentId);
        }

        @NotNull
        public final String getEntitlement() {
            return this.entitlement;
        }

        @Nullable
        public final String getFacilityName() {
            return this.facilityName;
        }

        @NotNull
        public final String getModuleTitle() {
            return this.moduleTitle;
        }

        @NotNull
        public final String getMustDo() {
            return this.mustDo;
        }

        @Nullable
        public final String getOneSourceID() {
            return this.oneSourceID;
        }

        public final int getOrderIndex() {
            return this.orderIndex;
        }

        @Nullable
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final Date getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        public final String getSelectedPark() {
            return this.selectedPark;
        }

        @NotNull
        public final RecommenderLLBundleContent.BundleBannerStates getState() {
            return this.state;
        }

        public final int getSubOrderIndex() {
            return this.subOrderIndex;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.state.hashCode() * 31) + Boolean.hashCode(this.isDayOf)) * 31) + Integer.hashCode(this.orderIndex)) * 31) + Integer.hashCode(this.subOrderIndex)) * 31) + Boolean.hashCode(this.isOnboarded)) * 31) + this.selectedDate.hashCode()) * 31;
            String str = this.selectedPark;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.facilityName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.oneSourceID;
            int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.moduleTitle.hashCode()) * 31) + this.mustDo.hashCode()) * 31) + this.entitlement.hashCode()) * 31;
            String str4 = this.parkName;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.productContentId;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public final boolean isDayOf() {
            return this.isDayOf;
        }

        public final boolean isOnboarded() {
            return this.isOnboarded;
        }

        @NotNull
        public String toString() {
            return "BundleBannerTrackingContent(state=" + this.state + ", isDayOf=" + this.isDayOf + ", orderIndex=" + this.orderIndex + ", subOrderIndex=" + this.subOrderIndex + ", isOnboarded=" + this.isOnboarded + ", selectedDate=" + this.selectedDate + ", selectedPark=" + this.selectedPark + ", facilityName=" + this.facilityName + ", oneSourceID=" + this.oneSourceID + ", moduleTitle=" + this.moduleTitle + ", mustDo=" + this.mustDo + ", entitlement=" + this.entitlement + ", parkName=" + this.parkName + ", productContentId=" + this.productContentId + ")";
        }

        public /* synthetic */ BundleBannerTrackingContent(RecommenderLLBundleContent.BundleBannerStates bundleBannerStates, boolean z, int i, int i2, boolean z2, Date date, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(bundleBannerStates, z, (i3 & 4) != 0 ? 0 : i, i2, z2, date, str, str2, str3, str4, str5, str6, (i3 & 4096) != 0 ? null : str7, str8);
        }
    }
}
