package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.MyDayBannersData;
import com.disney.wdpro.recommender.cms.database.dto.model.PremierCommonData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderCTAData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderIconData;
import com.disney.wdpro.recommender.cms.database.dto.model.common.RecommenderImageData;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J<\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper$InputPremierPassBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "<init>", "()V", "map", "input", "getPeekMenuContent", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContent;", "cta", "", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$CTAData;", "premierCTA", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$LLBundleBannerDetailsData;", "heading", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData$Heading;", "InputPremierPassBanner", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPremierBannerContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPremierBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,134:1\n1#2:135\n216#3,2:136\n216#3,2:138\n*S KotlinDebug\n*F\n+ 1 RecommenderPremierBannerContentMapper.kt\ncom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper\n*L\n102#1:136,2\n115#1:138,2\n*E\n"})
public final class RecommenderPremierBannerContentMapper implements ModelMapper<InputPremierPassBanner, RecommenderPremierBannerSectionContent> {

    @NotNull
    private static final String PRODUCT_NAME = "{productName}";

    @NotNull
    private static final String PURCHASED = "PURCHASED";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper$InputPremierPassBanner;", "", "myDayBannersData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;", "isDayOf", "", "productContentId", "", "premierCommonContent", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;ZLjava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData;)V", "getMyDayBannersData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MyDayBannersData;", "()Z", "getProductContentId", "()Ljava/lang/String;", "getPremierCommonContent", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InputPremierPassBanner {
        private final boolean isDayOf;

        @NotNull
        private final MyDayBannersData myDayBannersData;

        @NotNull
        private final PremierCommonData premierCommonContent;

        @NotNull
        private final String productContentId;

        public InputPremierPassBanner(@NotNull MyDayBannersData myDayBannersData, boolean z, @NotNull String str, @NotNull PremierCommonData premierCommonData) {
            Intrinsics.checkNotNullParameter(myDayBannersData, "myDayBannersData");
            Intrinsics.checkNotNullParameter(str, "productContentId");
            Intrinsics.checkNotNullParameter(premierCommonData, "premierCommonContent");
            this.myDayBannersData = myDayBannersData;
            this.isDayOf = z;
            this.productContentId = str;
            this.premierCommonContent = premierCommonData;
        }

        public static /* synthetic */ InputPremierPassBanner copy$default(InputPremierPassBanner inputPremierPassBanner, MyDayBannersData myDayBannersData, boolean z, String str, PremierCommonData premierCommonData, int i, Object obj) {
            if ((i & 1) != 0) {
                myDayBannersData = inputPremierPassBanner.myDayBannersData;
            }
            if ((i & 2) != 0) {
                z = inputPremierPassBanner.isDayOf;
            }
            if ((i & 4) != 0) {
                str = inputPremierPassBanner.productContentId;
            }
            if ((i & 8) != 0) {
                premierCommonData = inputPremierPassBanner.premierCommonContent;
            }
            return inputPremierPassBanner.copy(myDayBannersData, z, str, premierCommonData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MyDayBannersData getMyDayBannersData() {
            return this.myDayBannersData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsDayOf() {
            return this.isDayOf;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PremierCommonData getPremierCommonContent() {
            return this.premierCommonContent;
        }

        @NotNull
        public final InputPremierPassBanner copy(@NotNull MyDayBannersData myDayBannersData, boolean isDayOf, @NotNull String productContentId, @NotNull PremierCommonData premierCommonContent) {
            Intrinsics.checkNotNullParameter(myDayBannersData, "myDayBannersData");
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(premierCommonContent, "premierCommonContent");
            return new InputPremierPassBanner(myDayBannersData, isDayOf, productContentId, premierCommonContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputPremierPassBanner)) {
                return false;
            }
            InputPremierPassBanner inputPremierPassBanner = (InputPremierPassBanner) other;
            return Intrinsics.areEqual(this.myDayBannersData, inputPremierPassBanner.myDayBannersData) && this.isDayOf == inputPremierPassBanner.isDayOf && Intrinsics.areEqual(this.productContentId, inputPremierPassBanner.productContentId) && Intrinsics.areEqual(this.premierCommonContent, inputPremierPassBanner.premierCommonContent);
        }

        @NotNull
        public final MyDayBannersData getMyDayBannersData() {
            return this.myDayBannersData;
        }

        @NotNull
        public final PremierCommonData getPremierCommonContent() {
            return this.premierCommonContent;
        }

        @NotNull
        public final String getProductContentId() {
            return this.productContentId;
        }

        public int hashCode() {
            return (((((this.myDayBannersData.hashCode() * 31) + Boolean.hashCode(this.isDayOf)) * 31) + this.productContentId.hashCode()) * 31) + this.premierCommonContent.hashCode();
        }

        public final boolean isDayOf() {
            return this.isDayOf;
        }

        @NotNull
        public String toString() {
            return "InputPremierPassBanner(myDayBannersData=" + this.myDayBannersData + ", isDayOf=" + this.isDayOf + ", productContentId=" + this.productContentId + ", premierCommonContent=" + this.premierCommonContent + ")";
        }
    }

    @Inject
    public RecommenderPremierBannerContentMapper() {
    }

    private final RecommenderPremierBannerSectionContent.PeekMenuContent getPeekMenuContent(Map<String, MyDayBannersData.CTAData> cta, Map<String, MyDayBannersData.LLBundleBannerDetailsData> premierCTA, MyDayBannersData.Heading heading) {
        String text;
        String accessibility;
        String deepLink;
        String hexCharacter;
        String text2;
        String accessibility2;
        String deepLink2;
        String hexCharacter2;
        String text3;
        String accessibility3;
        MyDayBannersData.TextWithAccessibility name = heading != null ? heading.getName() : null;
        if (name == null || (text = name.getText()) == null) {
            text = "";
        }
        if (name == null || (accessibility = name.getAccessibility()) == null) {
            accessibility = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text, accessibility);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, MyDayBannersData.CTAData> entry : cta.entrySet()) {
            MyDayBannersData.CTAData value = entry.getValue();
            String key = entry.getKey();
            MyDayBannersData.CTADetailsData cta2 = value.getCta();
            if (cta2 == null || (deepLink2 = cta2.getDeepLink()) == null) {
                deepLink2 = "";
            }
            MyDayBannersData.IconData icon = value.getIcon();
            if (icon == null || (hexCharacter2 = icon.getHexCharacter()) == null) {
                hexCharacter2 = "";
            }
            MyDayBannersData.TextWithAccessibility title = value.getTitle();
            if (title == null || (text3 = title.getText()) == null) {
                text3 = "";
            }
            if (title == null || (accessibility3 = title.getAccessibility()) == null) {
                accessibility3 = "";
            }
            linkedHashMap.put(key, new RecommenderPremierBannerSectionContent.PeekMenuContentCTA(deepLink2, hexCharacter2, new TextWithAccessibility(text3, accessibility3)));
        }
        if (premierCTA != null) {
            for (Map.Entry<String, MyDayBannersData.LLBundleBannerDetailsData> entry2 : premierCTA.entrySet()) {
                MyDayBannersData.LLBundleBannerDetailsData value2 = entry2.getValue();
                String key2 = entry2.getKey();
                RecommenderCTAData cta3 = value2.getCta();
                if (cta3 == null || (deepLink = cta3.getDeepLink()) == null) {
                    deepLink = "";
                }
                RecommenderIconData icon2 = value2.getIcon();
                if (icon2 == null || (hexCharacter = icon2.getHexCharacter()) == null) {
                    hexCharacter = "";
                }
                MyDayBannersData.TextWithAccessibility title2 = value2.getTitle();
                if (title2 == null || (text2 = title2.getText()) == null) {
                    text2 = "";
                }
                if (title2 == null || (accessibility2 = title2.getAccessibility()) == null) {
                    accessibility2 = "";
                }
                linkedHashMap.put(key2, new RecommenderPremierBannerSectionContent.PeekMenuContentCTA(deepLink, hexCharacter, new TextWithAccessibility(text2, accessibility2)));
            }
        }
        return new RecommenderPremierBannerSectionContent.PeekMenuContent(textWithAccessibility, linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0129 A[PHI: r3 r5 r6
  0x0129: PHI (r3v19 java.lang.String) = 
  (r3v15 java.lang.String)
  (r3v15 java.lang.String)
  (r3v15 java.lang.String)
  (r3v24 java.lang.String)
  (r3v24 java.lang.String)
  (r3v24 java.lang.String)
 binds: [B:127:0x016d, B:129:0x0173, B:131:0x0179, B:96:0x0116, B:98:0x011c, B:100:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r5v12 java.lang.String) = 
  (r5v8 java.lang.String)
  (r5v8 java.lang.String)
  (r5v8 java.lang.String)
  (r5v23 java.lang.String)
  (r5v23 java.lang.String)
  (r5v23 java.lang.String)
 binds: [B:127:0x016d, B:129:0x0173, B:131:0x0179, B:96:0x0116, B:98:0x011c, B:100:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0129: PHI (r6v5 java.lang.String) = 
  (r6v1 java.lang.String)
  (r6v1 java.lang.String)
  (r6v1 java.lang.String)
  (r6v10 java.lang.String)
  (r6v10 java.lang.String)
  (r6v10 java.lang.String)
 binds: [B:127:0x016d, B:129:0x0173, B:131:0x0179, B:96:0x0116, B:98:0x011c, B:100:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public RecommenderPremierBannerSectionContent map(@NotNull InputPremierPassBanner input) {
        String text;
        String accessibility;
        String text2;
        String accessibility2;
        String title;
        String deepLink;
        String title2;
        MyDayBannersData.PremierPassCTA preArrivalCta;
        MyDayBannersData.PremierPassCTADetails secondaryCta;
        String deepLink2;
        MyDayBannersData.PremierPassCTA preArrivalCta2;
        MyDayBannersData.PremierPassCTADetails secondaryCta2;
        MyDayBannersData.PremierPassCTA preArrivalCta3;
        MyDayBannersData.PremierPassCTADetails primaryCta;
        MyDayBannersData.PremierPassCTA preArrivalCta4;
        MyDayBannersData.PremierPassCTADetails primaryCta2;
        MyDayBannersData.BackgroundPremierPass backgroundImage;
        String url;
        MyDayBannersData.PremierPassCTA dayOfCta;
        MyDayBannersData.PremierPassCTADetails secondaryCta3;
        MyDayBannersData.PremierPassCTA dayOfCta2;
        MyDayBannersData.PremierPassCTADetails secondaryCta4;
        MyDayBannersData.PremierPassCTA dayOfCta3;
        MyDayBannersData.PremierPassCTADetails primaryCta3;
        MyDayBannersData.PremierPassCTA dayOfCta4;
        MyDayBannersData.PremierPassCTADetails primaryCta4;
        RecommenderImageData image;
        String url2;
        RecommenderIconData icon;
        String hexCharacter;
        String text3;
        PremierCommonData.TextWithAccessibility title3;
        Map<String, MyDayBannersData.PremierPassBannerDetailsData> banner;
        Intrinsics.checkNotNullParameter(input, "input");
        MyDayBannersData.PremierPass premier = input.getMyDayBannersData().getPremier();
        MyDayBannersData.PremierPassBannerDetailsData premierPassBannerDetailsData = (premier == null || (banner = premier.getBanner()) == null) ? null : banner.get(PURCHASED);
        MyDayBannersData.TextWithAccessibility title4 = premierPassBannerDetailsData != null ? premierPassBannerDetailsData.getTitle() : null;
        PremierCommonData.ProductTitle productTitle = input.getPremierCommonContent().getProductTitle().get(input.getProductContentId());
        String strReplace$default = (title4 == null || (text3 = title4.getText()) == null) ? null : StringsKt.replace$default(text3, PRODUCT_NAME, String.valueOf((productTitle == null || (title3 = productTitle.getTitle()) == null) ? null : title3.getText()), false, 4, (Object) null);
        String str = strReplace$default == null ? "" : strReplace$default;
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(str, strReplace$default);
        MyDayBannersData.TextWithAccessibility note = premierPassBannerDetailsData != null ? premierPassBannerDetailsData.getNote() : null;
        if (note == null || (text = note.getText()) == null) {
            text = "";
        }
        if (note == null || (accessibility = note.getAccessibility()) == null) {
            accessibility = "";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(text, accessibility);
        MyDayBannersData.TextWithAccessibility subtitle = premierPassBannerDetailsData != null ? premierPassBannerDetailsData.getSubtitle() : null;
        if (subtitle == null || (text2 = subtitle.getText()) == null) {
            text2 = "";
        }
        if (subtitle == null || (accessibility2 = subtitle.getAccessibility()) == null) {
            accessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(text2, accessibility2);
        String str2 = (premierPassBannerDetailsData == null || (icon = premierPassBannerDetailsData.getIcon()) == null || (hexCharacter = icon.getHexCharacter()) == null) ? "" : hexCharacter;
        String str3 = (premierPassBannerDetailsData == null || (image = premierPassBannerDetailsData.getImage()) == null || (url2 = image.getUrl()) == null) ? "" : url2;
        if (input.isDayOf()) {
            if (premierPassBannerDetailsData == null || (dayOfCta4 = premierPassBannerDetailsData.getDayOfCta()) == null || (primaryCta4 = dayOfCta4.getPrimaryCta()) == null || (title = primaryCta4.getTitle()) == null) {
                title = "";
            }
            if (premierPassBannerDetailsData == null || (dayOfCta3 = premierPassBannerDetailsData.getDayOfCta()) == null || (primaryCta3 = dayOfCta3.getPrimaryCta()) == null || (deepLink = primaryCta3.getDeepLink()) == null) {
                deepLink = "";
            }
            title2 = (premierPassBannerDetailsData == null || (dayOfCta2 = premierPassBannerDetailsData.getDayOfCta()) == null || (secondaryCta4 = dayOfCta2.getSecondaryCta()) == null) ? null : secondaryCta4.getTitle();
            if (premierPassBannerDetailsData == null || (dayOfCta = premierPassBannerDetailsData.getDayOfCta()) == null || (secondaryCta3 = dayOfCta.getSecondaryCta()) == null) {
                deepLink2 = null;
            } else {
                deepLink2 = secondaryCta3.getDeepLink();
            }
        } else {
            if (premierPassBannerDetailsData == null || (preArrivalCta4 = premierPassBannerDetailsData.getPreArrivalCta()) == null || (primaryCta2 = preArrivalCta4.getPrimaryCta()) == null || (title = primaryCta2.getTitle()) == null) {
                title = "";
            }
            if (premierPassBannerDetailsData == null || (preArrivalCta3 = premierPassBannerDetailsData.getPreArrivalCta()) == null || (primaryCta = preArrivalCta3.getPrimaryCta()) == null || (deepLink = primaryCta.getDeepLink()) == null) {
                deepLink = "";
            }
            title2 = (premierPassBannerDetailsData == null || (preArrivalCta2 = premierPassBannerDetailsData.getPreArrivalCta()) == null || (secondaryCta2 = preArrivalCta2.getSecondaryCta()) == null) ? null : secondaryCta2.getTitle();
            if (premierPassBannerDetailsData == null || (preArrivalCta = premierPassBannerDetailsData.getPreArrivalCta()) == null || (secondaryCta = preArrivalCta.getSecondaryCta()) == null) {
                deepLink2 = null;
            } else {
                deepLink2 = secondaryCta.getDeepLink();
            }
        }
        String str4 = deepLink;
        String str5 = title2;
        String str6 = deepLink2;
        String str7 = title;
        Map<String, MyDayBannersData.CTAData> cta = input.getMyDayBannersData().getCta();
        MyDayBannersData.PremierPass premier2 = input.getMyDayBannersData().getPremier();
        Map<String, MyDayBannersData.LLBundleBannerDetailsData> cta2 = premier2 != null ? premier2.getCta() : null;
        MyDayBannersData.PremierPass premier3 = input.getMyDayBannersData().getPremier();
        return new RecommenderPremierBannerSectionContent((premierPassBannerDetailsData == null || (backgroundImage = premierPassBannerDetailsData.getBackgroundImage()) == null || (url = backgroundImage.getUrl()) == null) ? "" : url, premierPassBannerDetailsData != null ? premierPassBannerDetailsData.getGradientColor() : null, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, str2, str3, str7, str4, str5, str6, getPeekMenuContent(cta, cta2, premier3 != null ? premier3.getHeading() : null));
    }
}
