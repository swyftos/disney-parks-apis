package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BË\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jó\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010+R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "", "backgroundColor", "", "componentName", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "accessibility", "title", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;", "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "name", "disclaimer", "note", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;", "icon", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/IconContainer;", "primaryCta", "secondaryCta", "lottie", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/AssetContainer;", "image", "items", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ListContainerItem;", "dayOfCta", "preArrivalCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/IconContainer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/AssetContainer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/AssetContainer;Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;)V", "getBackgroundColor", "()Ljava/lang/String;", "getComponentName", "getContentType", "getAccessibility", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/BannerTextWithAccessibility;", "getSubtitle", "getDescription", "getName", "getDisclaimer", "getNote", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Cta;", "getIcon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/IconContainer;", "getPrimaryCta", "getSecondaryCta", "getLottie", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/AssetContainer;", "getImage", "getItems", "()Ljava/util/List;", "getDayOfCta", "getPreArrivalCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Container {

    @Nullable
    private final String accessibility;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final Cta cta;

    @Nullable
    private final Cta dayOfCta;

    @Nullable
    private final BannerTextWithAccessibility description;

    @Nullable
    private final BannerTextWithAccessibility disclaimer;

    @Nullable
    private final IconContainer icon;

    @Nullable
    private final AssetContainer image;

    @Nullable
    private final List<ListContainerItem> items;

    @Nullable
    private final AssetContainer lottie;

    @Nullable
    private final BannerTextWithAccessibility name;

    @Nullable
    private final BannerTextWithAccessibility note;

    @Nullable
    private final Cta preArrivalCta;

    @Nullable
    private final Cta primaryCta;

    @Nullable
    private final Cta secondaryCta;

    @Nullable
    private final BannerTextWithAccessibility subtitle;

    @Nullable
    private final BannerTextWithAccessibility title;

    public Container(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility2, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility3, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility4, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility5, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility6, @Nullable Cta cta, @Nullable IconContainer iconContainer, @Nullable Cta cta2, @Nullable Cta cta3, @Nullable AssetContainer assetContainer, @Nullable AssetContainer assetContainer2, @Nullable List<ListContainerItem> list, @Nullable Cta cta4, @Nullable Cta cta5) {
        this.backgroundColor = str;
        this.componentName = str2;
        this.contentType = str3;
        this.accessibility = str4;
        this.title = bannerTextWithAccessibility;
        this.subtitle = bannerTextWithAccessibility2;
        this.description = bannerTextWithAccessibility3;
        this.name = bannerTextWithAccessibility4;
        this.disclaimer = bannerTextWithAccessibility5;
        this.note = bannerTextWithAccessibility6;
        this.cta = cta;
        this.icon = iconContainer;
        this.primaryCta = cta2;
        this.secondaryCta = cta3;
        this.lottie = assetContainer;
        this.image = assetContainer2;
        this.items = list;
        this.dayOfCta = cta4;
        this.preArrivalCta = cta5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Container copy$default(Container container, String str, String str2, String str3, String str4, BannerTextWithAccessibility bannerTextWithAccessibility, BannerTextWithAccessibility bannerTextWithAccessibility2, BannerTextWithAccessibility bannerTextWithAccessibility3, BannerTextWithAccessibility bannerTextWithAccessibility4, BannerTextWithAccessibility bannerTextWithAccessibility5, BannerTextWithAccessibility bannerTextWithAccessibility6, Cta cta, IconContainer iconContainer, Cta cta2, Cta cta3, AssetContainer assetContainer, AssetContainer assetContainer2, List list, Cta cta4, Cta cta5, int i, Object obj) {
        Cta cta6;
        Cta cta7;
        String str5 = (i & 1) != 0 ? container.backgroundColor : str;
        String str6 = (i & 2) != 0 ? container.componentName : str2;
        String str7 = (i & 4) != 0 ? container.contentType : str3;
        String str8 = (i & 8) != 0 ? container.accessibility : str4;
        BannerTextWithAccessibility bannerTextWithAccessibility7 = (i & 16) != 0 ? container.title : bannerTextWithAccessibility;
        BannerTextWithAccessibility bannerTextWithAccessibility8 = (i & 32) != 0 ? container.subtitle : bannerTextWithAccessibility2;
        BannerTextWithAccessibility bannerTextWithAccessibility9 = (i & 64) != 0 ? container.description : bannerTextWithAccessibility3;
        BannerTextWithAccessibility bannerTextWithAccessibility10 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? container.name : bannerTextWithAccessibility4;
        BannerTextWithAccessibility bannerTextWithAccessibility11 = (i & 256) != 0 ? container.disclaimer : bannerTextWithAccessibility5;
        BannerTextWithAccessibility bannerTextWithAccessibility12 = (i & 512) != 0 ? container.note : bannerTextWithAccessibility6;
        Cta cta8 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? container.cta : cta;
        IconContainer iconContainer2 = (i & 2048) != 0 ? container.icon : iconContainer;
        Cta cta9 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? container.primaryCta : cta2;
        Cta cta10 = (i & 8192) != 0 ? container.secondaryCta : cta3;
        String str9 = str5;
        AssetContainer assetContainer3 = (i & 16384) != 0 ? container.lottie : assetContainer;
        AssetContainer assetContainer4 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? container.image : assetContainer2;
        List list2 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? container.items : list;
        Cta cta11 = (i & 131072) != 0 ? container.dayOfCta : cta4;
        if ((i & 262144) != 0) {
            cta7 = cta11;
            cta6 = container.preArrivalCta;
        } else {
            cta6 = cta5;
            cta7 = cta11;
        }
        return container.copy(str9, str6, str7, str8, bannerTextWithAccessibility7, bannerTextWithAccessibility8, bannerTextWithAccessibility9, bannerTextWithAccessibility10, bannerTextWithAccessibility11, bannerTextWithAccessibility12, cta8, iconContainer2, cta9, cta10, assetContainer3, assetContainer4, list2, cta7, cta6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final BannerTextWithAccessibility getNote() {
        return this.note;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final IconContainer getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Cta getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Cta getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final AssetContainer getLottie() {
        return this.lottie;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final AssetContainer getImage() {
        return this.image;
    }

    @Nullable
    public final List<ListContainerItem> component17() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Cta getDayOfCta() {
        return this.dayOfCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Cta getPreArrivalCta() {
        return this.preArrivalCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BannerTextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BannerTextWithAccessibility getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BannerTextWithAccessibility getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final Container copy(@Nullable String backgroundColor, @Nullable String componentName, @Nullable String contentType, @Nullable String accessibility, @Nullable BannerTextWithAccessibility title, @Nullable BannerTextWithAccessibility subtitle, @Nullable BannerTextWithAccessibility description, @Nullable BannerTextWithAccessibility name, @Nullable BannerTextWithAccessibility disclaimer, @Nullable BannerTextWithAccessibility note, @Nullable Cta cta, @Nullable IconContainer icon, @Nullable Cta primaryCta, @Nullable Cta secondaryCta, @Nullable AssetContainer lottie, @Nullable AssetContainer image, @Nullable List<ListContainerItem> items, @Nullable Cta dayOfCta, @Nullable Cta preArrivalCta) {
        return new Container(backgroundColor, componentName, contentType, accessibility, title, subtitle, description, name, disclaimer, note, cta, icon, primaryCta, secondaryCta, lottie, image, items, dayOfCta, preArrivalCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Container)) {
            return false;
        }
        Container container = (Container) other;
        return Intrinsics.areEqual(this.backgroundColor, container.backgroundColor) && Intrinsics.areEqual(this.componentName, container.componentName) && Intrinsics.areEqual(this.contentType, container.contentType) && Intrinsics.areEqual(this.accessibility, container.accessibility) && Intrinsics.areEqual(this.title, container.title) && Intrinsics.areEqual(this.subtitle, container.subtitle) && Intrinsics.areEqual(this.description, container.description) && Intrinsics.areEqual(this.name, container.name) && Intrinsics.areEqual(this.disclaimer, container.disclaimer) && Intrinsics.areEqual(this.note, container.note) && Intrinsics.areEqual(this.cta, container.cta) && Intrinsics.areEqual(this.icon, container.icon) && Intrinsics.areEqual(this.primaryCta, container.primaryCta) && Intrinsics.areEqual(this.secondaryCta, container.secondaryCta) && Intrinsics.areEqual(this.lottie, container.lottie) && Intrinsics.areEqual(this.image, container.image) && Intrinsics.areEqual(this.items, container.items) && Intrinsics.areEqual(this.dayOfCta, container.dayOfCta) && Intrinsics.areEqual(this.preArrivalCta, container.preArrivalCta);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final Cta getCta() {
        return this.cta;
    }

    @Nullable
    public final Cta getDayOfCta() {
        return this.dayOfCta;
    }

    @Nullable
    public final BannerTextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    public final BannerTextWithAccessibility getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public final IconContainer getIcon() {
        return this.icon;
    }

    @Nullable
    public final AssetContainer getImage() {
        return this.image;
    }

    @Nullable
    public final List<ListContainerItem> getItems() {
        return this.items;
    }

    @Nullable
    public final AssetContainer getLottie() {
        return this.lottie;
    }

    @Nullable
    public final BannerTextWithAccessibility getName() {
        return this.name;
    }

    @Nullable
    public final BannerTextWithAccessibility getNote() {
        return this.note;
    }

    @Nullable
    public final Cta getPreArrivalCta() {
        return this.preArrivalCta;
    }

    @Nullable
    public final Cta getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final Cta getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility = this.title;
        int iHashCode5 = (iHashCode4 + (bannerTextWithAccessibility == null ? 0 : bannerTextWithAccessibility.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility2 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (bannerTextWithAccessibility2 == null ? 0 : bannerTextWithAccessibility2.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility3 = this.description;
        int iHashCode7 = (iHashCode6 + (bannerTextWithAccessibility3 == null ? 0 : bannerTextWithAccessibility3.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility4 = this.name;
        int iHashCode8 = (iHashCode7 + (bannerTextWithAccessibility4 == null ? 0 : bannerTextWithAccessibility4.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility5 = this.disclaimer;
        int iHashCode9 = (iHashCode8 + (bannerTextWithAccessibility5 == null ? 0 : bannerTextWithAccessibility5.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility6 = this.note;
        int iHashCode10 = (iHashCode9 + (bannerTextWithAccessibility6 == null ? 0 : bannerTextWithAccessibility6.hashCode())) * 31;
        Cta cta = this.cta;
        int iHashCode11 = (iHashCode10 + (cta == null ? 0 : cta.hashCode())) * 31;
        IconContainer iconContainer = this.icon;
        int iHashCode12 = (iHashCode11 + (iconContainer == null ? 0 : iconContainer.hashCode())) * 31;
        Cta cta2 = this.primaryCta;
        int iHashCode13 = (iHashCode12 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        Cta cta3 = this.secondaryCta;
        int iHashCode14 = (iHashCode13 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        AssetContainer assetContainer = this.lottie;
        int iHashCode15 = (iHashCode14 + (assetContainer == null ? 0 : assetContainer.hashCode())) * 31;
        AssetContainer assetContainer2 = this.image;
        int iHashCode16 = (iHashCode15 + (assetContainer2 == null ? 0 : assetContainer2.hashCode())) * 31;
        List<ListContainerItem> list = this.items;
        int iHashCode17 = (iHashCode16 + (list == null ? 0 : list.hashCode())) * 31;
        Cta cta4 = this.dayOfCta;
        int iHashCode18 = (iHashCode17 + (cta4 == null ? 0 : cta4.hashCode())) * 31;
        Cta cta5 = this.preArrivalCta;
        return iHashCode18 + (cta5 != null ? cta5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Container(backgroundColor=" + this.backgroundColor + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", accessibility=" + this.accessibility + ", title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", name=" + this.name + ", disclaimer=" + this.disclaimer + ", note=" + this.note + ", cta=" + this.cta + ", icon=" + this.icon + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", lottie=" + this.lottie + ", image=" + this.image + ", items=" + this.items + ", dayOfCta=" + this.dayOfCta + ", preArrivalCta=" + this.preArrivalCta + ")";
    }
}
