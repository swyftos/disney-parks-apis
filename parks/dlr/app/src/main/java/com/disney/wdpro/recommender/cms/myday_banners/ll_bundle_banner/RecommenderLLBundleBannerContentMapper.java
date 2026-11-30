package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderCTAData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderIconData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderImageData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016JD\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper$InputLLBundleBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "<init>", "()V", "map", "input", "getPeekMenuContent", "", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContentCTA;", "cta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTAData;", "halfStack", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "isDayOf", "", "InputLLBundleBanner", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderLLBundleBannerContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderLLBundleBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,165:1\n1#2:166\n4#3:167\n5#3:169\n6#3:171\n1400#4:168\n1401#4:170\n216#5,2:172\n216#5,2:174\n*S KotlinDebug\n*F\n+ 1 RecommenderLLBundleBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper\n*L\n93#1:167\n93#1:169\n93#1:171\n93#1:168\n93#1:170\n119#1:172,2\n129#1:174,2\n*E\n"})
public final class RecommenderLLBundleBannerContentMapper implements ModelMapper<InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> {

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\u0095\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0001J\u0013\u00104\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper$InputLLBundleBanner;", "", "bannerType", "", "bannerData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "heading", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", RecommenderConstants.PRODUCT_NAME, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", RecommenderThemerConstants.DESCRIPTION, "cta", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTAData;", "halfStack", "isDayOf", "", "bannerHeaderData", "facilities", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ZLcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;Ljava/util/List;)V", "getBannerType", "()Ljava/lang/String;", "getBannerData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "getHeading", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "getProductName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getCta", "()Ljava/util/Map;", "getHalfStack", "()Z", "getBannerHeaderData", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InputLLBundleBanner {

        @NotNull
        private final MyDayBannersData.LLBundleBannerDetailsData bannerData;

        @Nullable
        private final MyDayBannersData.LLBundleBannerDetailsData bannerHeaderData;

        @NotNull
        private final String bannerType;

        @NotNull
        private final Map<String, MyDayBannersData.CTAData> cta;

        @Nullable
        private final String description;

        @Nullable
        private List<? extends MAFacility> facilities;

        @NotNull
        private final Map<String, MyDayBannersData.LLBundleBannerDetailsData> halfStack;

        @Nullable
        private final MyDayBannersData.Heading heading;
        private final boolean isDayOf;

        @Nullable
        private final TextWithAccessibility productName;

        public InputLLBundleBanner(@NotNull String str, @NotNull MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData, @Nullable MyDayBannersData.Heading heading, @Nullable TextWithAccessibility textWithAccessibility, @Nullable String str2, @NotNull Map<String, MyDayBannersData.CTAData> map, @NotNull Map<String, MyDayBannersData.LLBundleBannerDetailsData> map2, boolean z, @Nullable MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData2, @Nullable List<? extends MAFacility> list) {
            Intrinsics.checkNotNullParameter(str, "bannerType");
            Intrinsics.checkNotNullParameter(lLBundleBannerDetailsData, "bannerData");
            Intrinsics.checkNotNullParameter(map, "cta");
            Intrinsics.checkNotNullParameter(map2, "halfStack");
            this.bannerType = str;
            this.bannerData = lLBundleBannerDetailsData;
            this.heading = heading;
            this.productName = textWithAccessibility;
            this.description = str2;
            this.cta = map;
            this.halfStack = map2;
            this.isDayOf = z;
            this.bannerHeaderData = lLBundleBannerDetailsData2;
            this.facilities = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InputLLBundleBanner copy$default(InputLLBundleBanner inputLLBundleBanner, String str, MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData, MyDayBannersData.Heading heading, TextWithAccessibility textWithAccessibility, String str2, Map map, Map map2, boolean z, MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = inputLLBundleBanner.bannerType;
            }
            if ((i & 2) != 0) {
                lLBundleBannerDetailsData = inputLLBundleBanner.bannerData;
            }
            if ((i & 4) != 0) {
                heading = inputLLBundleBanner.heading;
            }
            if ((i & 8) != 0) {
                textWithAccessibility = inputLLBundleBanner.productName;
            }
            if ((i & 16) != 0) {
                str2 = inputLLBundleBanner.description;
            }
            if ((i & 32) != 0) {
                map = inputLLBundleBanner.cta;
            }
            if ((i & 64) != 0) {
                map2 = inputLLBundleBanner.halfStack;
            }
            if ((i & 128) != 0) {
                z = inputLLBundleBanner.isDayOf;
            }
            if ((i & 256) != 0) {
                lLBundleBannerDetailsData2 = inputLLBundleBanner.bannerHeaderData;
            }
            if ((i & 512) != 0) {
                list = inputLLBundleBanner.facilities;
            }
            MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData3 = lLBundleBannerDetailsData2;
            List list2 = list;
            Map map3 = map2;
            boolean z2 = z;
            String str3 = str2;
            Map map4 = map;
            return inputLLBundleBanner.copy(str, lLBundleBannerDetailsData, heading, textWithAccessibility, str3, map4, map3, z2, lLBundleBannerDetailsData3, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBannerType() {
            return this.bannerType;
        }

        @Nullable
        public final List<MAFacility> component10() {
            return this.facilities;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MyDayBannersData.LLBundleBannerDetailsData getBannerData() {
            return this.bannerData;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MyDayBannersData.Heading getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getProductName() {
            return this.productName;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final Map<String, MyDayBannersData.CTAData> component6() {
            return this.cta;
        }

        @NotNull
        public final Map<String, MyDayBannersData.LLBundleBannerDetailsData> component7() {
            return this.halfStack;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsDayOf() {
            return this.isDayOf;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MyDayBannersData.LLBundleBannerDetailsData getBannerHeaderData() {
            return this.bannerHeaderData;
        }

        @NotNull
        public final InputLLBundleBanner copy(@NotNull String bannerType, @NotNull MyDayBannersData.LLBundleBannerDetailsData bannerData, @Nullable MyDayBannersData.Heading heading, @Nullable TextWithAccessibility productName, @Nullable String description, @NotNull Map<String, MyDayBannersData.CTAData> cta, @NotNull Map<String, MyDayBannersData.LLBundleBannerDetailsData> halfStack, boolean isDayOf, @Nullable MyDayBannersData.LLBundleBannerDetailsData bannerHeaderData, @Nullable List<? extends MAFacility> facilities) {
            Intrinsics.checkNotNullParameter(bannerType, "bannerType");
            Intrinsics.checkNotNullParameter(bannerData, "bannerData");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(halfStack, "halfStack");
            return new InputLLBundleBanner(bannerType, bannerData, heading, productName, description, cta, halfStack, isDayOf, bannerHeaderData, facilities);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputLLBundleBanner)) {
                return false;
            }
            InputLLBundleBanner inputLLBundleBanner = (InputLLBundleBanner) other;
            return Intrinsics.areEqual(this.bannerType, inputLLBundleBanner.bannerType) && Intrinsics.areEqual(this.bannerData, inputLLBundleBanner.bannerData) && Intrinsics.areEqual(this.heading, inputLLBundleBanner.heading) && Intrinsics.areEqual(this.productName, inputLLBundleBanner.productName) && Intrinsics.areEqual(this.description, inputLLBundleBanner.description) && Intrinsics.areEqual(this.cta, inputLLBundleBanner.cta) && Intrinsics.areEqual(this.halfStack, inputLLBundleBanner.halfStack) && this.isDayOf == inputLLBundleBanner.isDayOf && Intrinsics.areEqual(this.bannerHeaderData, inputLLBundleBanner.bannerHeaderData) && Intrinsics.areEqual(this.facilities, inputLLBundleBanner.facilities);
        }

        @NotNull
        public final MyDayBannersData.LLBundleBannerDetailsData getBannerData() {
            return this.bannerData;
        }

        @Nullable
        public final MyDayBannersData.LLBundleBannerDetailsData getBannerHeaderData() {
            return this.bannerHeaderData;
        }

        @NotNull
        public final String getBannerType() {
            return this.bannerType;
        }

        @NotNull
        public final Map<String, MyDayBannersData.CTAData> getCta() {
            return this.cta;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final List<MAFacility> getFacilities() {
            return this.facilities;
        }

        @NotNull
        public final Map<String, MyDayBannersData.LLBundleBannerDetailsData> getHalfStack() {
            return this.halfStack;
        }

        @Nullable
        public final MyDayBannersData.Heading getHeading() {
            return this.heading;
        }

        @Nullable
        public final TextWithAccessibility getProductName() {
            return this.productName;
        }

        public int hashCode() {
            int iHashCode = ((this.bannerType.hashCode() * 31) + this.bannerData.hashCode()) * 31;
            MyDayBannersData.Heading heading = this.heading;
            int iHashCode2 = (iHashCode + (heading == null ? 0 : heading.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility = this.productName;
            int iHashCode3 = (iHashCode2 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
            String str = this.description;
            int iHashCode4 = (((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.cta.hashCode()) * 31) + this.halfStack.hashCode()) * 31) + Boolean.hashCode(this.isDayOf)) * 31;
            MyDayBannersData.LLBundleBannerDetailsData lLBundleBannerDetailsData = this.bannerHeaderData;
            int iHashCode5 = (iHashCode4 + (lLBundleBannerDetailsData == null ? 0 : lLBundleBannerDetailsData.hashCode())) * 31;
            List<? extends MAFacility> list = this.facilities;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        public final boolean isDayOf() {
            return this.isDayOf;
        }

        public final void setFacilities(@Nullable List<? extends MAFacility> list) {
            this.facilities = list;
        }

        @NotNull
        public String toString() {
            return "InputLLBundleBanner(bannerType=" + this.bannerType + ", bannerData=" + this.bannerData + ", heading=" + this.heading + ", productName=" + this.productName + ", description=" + this.description + ", cta=" + this.cta + ", halfStack=" + this.halfStack + ", isDayOf=" + this.isDayOf + ", bannerHeaderData=" + this.bannerHeaderData + ", facilities=" + this.facilities + ")";
        }
    }

    @Inject
    public RecommenderLLBundleBannerContentMapper() {
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[PHI: r7 r8
  0x00c6: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v1 java.lang.String), (r7v6 java.lang.String), (r7v6 java.lang.String) binds: [B:68:0x00ec, B:70:0x00f2, B:50:0x00be, B:52:0x00c4] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r8v7 java.lang.String) = (r8v5 java.lang.String), (r8v5 java.lang.String), (r8v14 java.lang.String), (r8v14 java.lang.String) binds: [B:68:0x00ec, B:70:0x00f2, B:50:0x00be, B:52:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    private final Map<String, RecommenderLLBundleBannerSectionContent.PeekMenuContentCTA> getPeekMenuContent(Map<String, MyDayBannersData.CTAData> cta, Map<String, MyDayBannersData.LLBundleBannerDetailsData> halfStack, boolean isDayOf) {
        String title;
        String deepLink;
        String accessibility;
        MyDayBannersData.TextWithAccessibility title2;
        TextWithAccessibility textWithAccessibility;
        String hexCharacter;
        TextWithAccessibility textWithAccessibility2;
        String hexCharacter2;
        String deepLink2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, MyDayBannersData.CTAData>> it = cta.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, MyDayBannersData.CTAData> next = it.next();
            String key = next.getKey();
            MyDayBannersData.CTAData value = next.getValue();
            MyDayBannersData.CTADetailsData cta2 = value.getCta();
            String str = (cta2 == null || (deepLink2 = cta2.getDeepLink()) == null) ? "" : deepLink2;
            MyDayBannersData.IconData icon = value.getIcon();
            String str2 = (icon == null || (hexCharacter2 = icon.getHexCharacter()) == null) ? "" : hexCharacter2;
            MyDayBannersData.TextWithAccessibility title3 = value.getTitle();
            if (title3 != null) {
                String text = title3.getText();
                if (text == null) {
                    text = "";
                }
                String accessibility2 = title3.getAccessibility();
                textWithAccessibility2 = new TextWithAccessibility(text, accessibility2 != null ? accessibility2 : "");
            } else {
                textWithAccessibility2 = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
            }
            linkedHashMap.put(key, new RecommenderLLBundleBannerSectionContent.PeekMenuContentCTA(str, str2, textWithAccessibility2, null, 8, null));
        }
        for (Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> entry : halfStack.entrySet()) {
            String key2 = entry.getKey();
            MyDayBannersData.LLBundleBannerDetailsData value2 = entry.getValue();
            if (isDayOf) {
                RecommenderCTAData dayOfCta = value2.getDayOfCta();
                if (dayOfCta == null || (title = dayOfCta.getTitle()) == null) {
                    title = "";
                }
                if (dayOfCta == null || (deepLink = dayOfCta.getDeepLink()) == null) {
                    RecommenderCTAData cta3 = value2.getCta();
                    deepLink = cta3 != null ? cta3.getDeepLink() : null;
                    if (deepLink == null) {
                        deepLink = "";
                    }
                }
                if (dayOfCta == null || (accessibility = dayOfCta.getAccessibility()) == null) {
                    accessibility = "";
                }
            } else {
                RecommenderCTAData preArrivalCta = value2.getPreArrivalCta();
                if (preArrivalCta == null || (title = preArrivalCta.getTitle()) == null) {
                    title = "";
                }
                if (preArrivalCta == null || (deepLink = preArrivalCta.getDeepLink()) == null) {
                    RecommenderCTAData cta4 = value2.getCta();
                    deepLink = cta4 != null ? cta4.getDeepLink() : null;
                    if (deepLink == null) {
                        deepLink = "";
                    }
                }
                if (preArrivalCta == null || (accessibility = preArrivalCta.getAccessibility()) == null) {
                    accessibility = "";
                }
            }
            if (isDayOf) {
                MyDayBannersData.LLBundleBannerDetailsData.RecommenderMyDayBannersTitle dayOf = value2.getDayOf();
                if (dayOf == null || (title2 = dayOf.getTitle()) == null) {
                    title2 = value2.getTitle();
                }
            } else {
                MyDayBannersData.LLBundleBannerDetailsData.RecommenderMyDayBannersTitle preArrival = value2.getPreArrival();
                if (preArrival == null || (title2 = preArrival.getTitle()) == null) {
                    title2 = value2.getTitle();
                }
            }
            if (title2 != null) {
                String text2 = title2.getText();
                if (text2 == null) {
                    text2 = "";
                }
                String accessibility3 = title2.getAccessibility();
                if (accessibility3 == null) {
                    accessibility3 = "";
                }
                textWithAccessibility = new TextWithAccessibility(text2, accessibility3);
            } else {
                textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
            }
            TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(title, accessibility);
            RecommenderIconData icon2 = value2.getIcon();
            if (icon2 == null || (hexCharacter = icon2.getHexCharacter()) == null) {
                hexCharacter = "";
            }
            linkedHashMap.put(key2, new RecommenderLLBundleBannerSectionContent.PeekMenuContentCTA(deepLink, hexCharacter, textWithAccessibility, textWithAccessibility3));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x010a A[PHI: r3
  0x010a: PHI (r3v8 java.lang.String) = (r3v6 java.lang.String), (r3v10 java.lang.String) binds: [B:78:0x0118, B:71:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public RecommenderLLBundleBannerSectionContent map(@NotNull InputLLBundleBanner input) throws RecommenderCMSException {
        MyDayBannersData.TextWithAccessibility title;
        String text;
        String accessibility;
        String hexCharacter;
        String text2;
        String accessibility2;
        String url;
        String text3;
        String accessibility3;
        String title2;
        String deepLink;
        RecommenderLLBundleBannerSectionContent.BundleBannerHeaderContent bundleBannerHeaderContent;
        String str;
        Enum r17;
        String text4;
        String accessibility4;
        TextWithAccessibility textWithAccessibility;
        String url2;
        Intrinsics.checkNotNullParameter(input, "input");
        MyDayBannersData.LLBundleBannerDetailsData bannerData = input.getBannerData();
        TextWithAccessibility productName = input.getProductName();
        String description = input.getDescription();
        TextWithAccessibility textWithAccessibility2 = description != null ? new TextWithAccessibility(description, (String) null, 2, (DefaultConstructorMarker) null) : null;
        if (input.isDayOf()) {
            MyDayBannersData.LLBundleBannerDetailsData.RecommenderMyDayBannersTitle dayOf = bannerData.getDayOf();
            if (dayOf == null || (title = dayOf.getTitle()) == null) {
                title = bannerData.getTitle();
            }
        } else {
            MyDayBannersData.LLBundleBannerDetailsData.RecommenderMyDayBannersTitle preArrival = bannerData.getPreArrival();
            if (preArrival == null || (title = preArrival.getTitle()) == null) {
                title = bannerData.getTitle();
            }
        }
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
        if (title == null || (text = title.getText()) == null) {
            text = "";
        }
        if (title == null || (accessibility = title.getAccessibility()) == null) {
            accessibility = "";
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(text, accessibility);
        RecommenderIconData icon = bannerData.getIcon();
        if (icon == null || (hexCharacter = icon.getHexCharacter()) == null) {
            hexCharacter = "";
        }
        MyDayBannersData.TextWithAccessibility subtitle = bannerData.getSubtitle();
        if (subtitle == null || (text2 = subtitle.getText()) == null) {
            text2 = "";
        }
        if (subtitle == null || (accessibility2 = subtitle.getAccessibility()) == null) {
            accessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(text2, accessibility2);
        RecommenderImageData image = bannerData.getImage();
        if (image == null || (url = image.getUrl()) == null) {
            url = "";
        }
        MyDayBannersData.Heading heading = input.getHeading();
        MyDayBannersData.TextWithAccessibility name = heading != null ? heading.getName() : null;
        if (name == null || (text3 = name.getText()) == null) {
            text3 = "";
        }
        if (name == null || (accessibility3 = name.getAccessibility()) == null) {
            accessibility3 = "";
        }
        RecommenderLLBundleBannerSectionContent.PeekMenuContent peekMenuContent = new RecommenderLLBundleBannerSectionContent.PeekMenuContent(new TextWithAccessibility(text3, accessibility3), getPeekMenuContent(input.getCta(), input.getHalfStack(), input.isDayOf()));
        if (bannerData.getCta() != null) {
            title2 = bannerData.getCta().getTitle();
            deepLink = bannerData.getCta().getDeepLink();
        } else if (input.isDayOf()) {
            RecommenderCTAData dayOfCta = bannerData.getDayOfCta();
            title2 = dayOfCta != null ? dayOfCta.getTitle() : null;
            if (dayOfCta != null) {
                deepLink = dayOfCta.getDeepLink();
            } else {
                deepLink = null;
            }
        } else {
            RecommenderCTAData preArrivalCta = bannerData.getPreArrivalCta();
            title2 = preArrivalCta != null ? preArrivalCta.getTitle() : null;
            if (preArrivalCta != null) {
                deepLink = preArrivalCta.getDeepLink();
            } else {
                deepLink = null;
            }
        }
        String str2 = title2;
        String str3 = deepLink;
        String str4 = hexCharacter;
        String str5 = str2;
        MyDayBannersData.LLBundleBannerDetailsData bannerHeaderData = input.getBannerHeaderData();
        if (bannerHeaderData != null) {
            MyDayBannersData.TextWithAccessibility title3 = bannerHeaderData.getTitle();
            if (title3 == null || (text4 = title3.getText()) == null) {
                text4 = "";
            }
            MyDayBannersData.TextWithAccessibility title4 = bannerHeaderData.getTitle();
            if (title4 == null || (accessibility4 = title4.getAccessibility()) == null) {
                accessibility4 = "";
            }
            TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(text4, accessibility4);
            MyDayBannersData.TextWithAccessibility subtitle2 = bannerHeaderData.getSubtitle();
            if (subtitle2 != null) {
                String text5 = subtitle2.getText();
                String str6 = text5 == null ? "" : text5;
                String accessibility5 = subtitle2.getAccessibility();
                if (accessibility5 == null) {
                    accessibility5 = "";
                }
                textWithAccessibility = new TextWithAccessibility(str6, accessibility5);
            } else {
                textWithAccessibility = null;
            }
            RecommenderImageData image2 = bannerHeaderData.getImage();
            if (image2 == null || (url2 = image2.getUrl()) == null) {
                url2 = "";
            }
            bundleBannerHeaderContent = new RecommenderLLBundleBannerSectionContent.BundleBannerHeaderContent(textWithAccessibility6, textWithAccessibility, url2);
        } else {
            bundleBannerHeaderContent = null;
        }
        String bannerType = input.getBannerType();
        Enum[] enumArr = (Enum[]) RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.class.getEnumConstants();
        if (enumArr == null) {
            str = str5;
            r17 = null;
            break;
        }
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str = str5;
                r17 = null;
                break;
            }
            r17 = enumArr[i];
            str = str5;
            if (StringsKt.equals(r17.name(), bannerType, true)) {
                break;
            }
            i++;
            str5 = str;
        }
        RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState recommenderLLBannerDisplayState = (RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState) r17;
        if (recommenderLLBannerDisplayState != null) {
            return new RecommenderLLBundleBannerSectionContent(str, str3, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, str4, url, null, recommenderLLBannerDisplayState, peekMenuContent, productName, bundleBannerHeaderContent, input.getFacilities(), 128, null);
        }
        throw new RecommenderCMSException("", null, 2, null);
    }
}
