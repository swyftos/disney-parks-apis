package v30;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.facility.flex.TypeDTO;
import com.disney.wdpro.facility.flex.WaitTimeDTO;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.hubcampaign.AuxiliaryHubCampaignData;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.HubCarousel;
import com.disney.wdpro.support.dashboard.HubFacilityCardItem;
import com.disney.wdpro.support.dashboard.HubFeaturedCardItem;
import com.disney.wdpro.support.dashboard.HubMainCopyCardItem;
import com.disney.wdpro.support.dashboard.HubMenuCardItem;
import com.disney.wdpro.support.dashboard.HubMenuItem;
import com.disney.wdpro.support.dashboard.HubMultiCardItem;
import com.disney.wdpro.support.dashboard.HubNavigation;
import com.disney.wdpro.support.dashboard.HubSectionHeaderCardItem;
import com.disney.wdpro.support.dashboard.HubShowcaseCardItem;
import com.disney.wdpro.support.dashboard.ImageCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.flex.Icon;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.util.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 ;2\u00020\u0001:\u0001)B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J!\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0010J+\u0010!\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b&\u0010\u001cJ'\u0010)\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lv30/e;", "Lv30/g;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubCampaignUserPreferencesManager", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;Lcom/disney/wdpro/commons/utils/a;)V", "", "index", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "module", "Lcom/disney/wdpro/support/dashboard/CardItem;", "k", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;)Lcom/disney/wdpro/support/dashboard/CardItem;", "l", "p", "", "facilityId", "Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "hubFacilityCardItem", "j", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;)Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "x", "shadowColor", "u", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CardItem;", "v", "o", "m", "q", "g", "", "aspectRatio", "h", "(F)I", "z", "", "isLargeFacility", "a", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;Z)Lcom/disney/wdpro/support/dashboard/CardItem;", "t", "(Lcom/disney/wdpro/facility/flex/ModuleDTO;)Lcom/disney/wdpro/support/dashboard/CardItem;", "i", "(ILcom/disney/wdpro/facility/flex/ModuleDTO;)Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/hubcampaign/a;", "auxiliaryHubCampaignData", "Lcom/disney/wdpro/park/hubcampaign/a;", "getAuxiliaryHubCampaignData", "()Lcom/disney/wdpro/park/hubcampaign/a;", "y", "(Lcom/disney/wdpro/park/hubcampaign/a;)V", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexModuleMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexModuleMapper.kt\ncom/disney/wdpro/park/flex/FlexModuleMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n1#2:373\n1869#3,2:374\n1563#3:376\n1634#3,3:377\n*S KotlinDebug\n*F\n+ 1 FlexModuleMapper.kt\ncom/disney/wdpro/park/flex/FlexModuleMapper\n*L\n211#1:374,2\n337#1:376\n337#1:377,3\n*E\n"})
public class e implements g {
    public static final long CONSTANT_TIMESTAMP = 0;

    @NotNull
    public static final String DEFAULT_WAIT_TIME = "— -";

    @NotNull
    public static final String ENTITY_DESIGN_TYPE = "line";
    public static final float HEADER_ASPECT_RATIO = 1.7777778f;
    public static final float MAP_ASPECT_RATIO = 2.4038463f;

    @NotNull
    public static final String MAP_BUTTON = "MapButton";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private AuxiliaryHubCampaignData auxiliaryHubCampaignData;

    @NotNull
    private final Context context;

    @NotNull
    private final HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager;
    public static final int $stable = 8;

    @Inject
    public e(@NotNull Context context, @NotNull HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubCampaignUserPreferencesManager");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.context = context;
        this.hubCampaignUserPreferencesManager = hubCampaignUserPreferencesManager;
        this.appVersionUtils = aVar;
        this.auxiliaryHubCampaignData = new AuxiliaryHubCampaignData(MapsKt.emptyMap(), MapsKt.emptyMap(), null, 4, null);
    }

    private final CardItem g(int index, ModuleDTO module, String shadowColor) {
        List listEmptyList;
        Map mapO;
        List items = module.getItems();
        if (items != null) {
            List<ItemDTO> list = items;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ItemDTO itemDTO : list) {
                ColorUI colorUIJ = k.j(itemDTO.getBackgroundColor());
                String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
                Text textS = k.s(itemDTO.getTitle(), (String) null, 1, (Object) null);
                Text text = textS == null ? new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : textS;
                Text textS2 = k.s(itemDTO.getSubtitle(), (String) null, 1, (Object) null);
                ImageDTO image = itemDTO.getImage();
                ImageDefinition imageDefinitionA = k.a(image != null ? k.n(image, this.context, 0, 2, (Object) null) : null);
                Text text2 = new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                CtaDTO deeplinkCta = itemDTO.getDeeplinkCta();
                Action.DeepLink deepLinkD = k.d(deeplinkCta != null ? deeplinkCta.getDeepLink() : null);
                DynamicAnalyticsDTO analytics = itemDTO.getAnalytics();
                CTA cta = new CTA(text2, deepLinkD, analytics != null ? k.p(k.e(analytics), i(index, module), (String) null, 2, (Object) null) : null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
                DynamicAnalyticsDTO analytics2 = itemDTO.getAnalytics();
                if (analytics2 != null) {
                    com.disney.wdpro.facility.flex.DynamicAnalytics dynamicAnalyticsE = k.e(analytics2);
                    mapO = k.o(dynamicAnalyticsE, i(index, module), dynamicAnalyticsE != null ? dynamicAnalyticsE.getSwipeAction() : null);
                } else {
                    mapO = null;
                }
                listEmptyList.add(new ShowcaseItem((CTA) null, (CTA) null, cta, (String) null, imageDefinitionA, text, textS2, false, mapO, strColor$default, 139, (DefaultConstructorMarker) null));
            }
        } else {
            listEmptyList = null;
        }
        CardItem.Module module2 = CardItem.Module.HUB_CAROUSEL_ITEMS;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        ColorUI colorUIJ2 = k.j(module.getBackgroundColor());
        String strColor$default2 = colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null;
        ColorUI colorUIJ3 = k.j(shadowColor);
        return new HubCarousel(module2, (String) null, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, list2, strColor$default2, colorUIJ3 != null ? ColorUI.color$default(colorUIJ3, (String) null, 1, (Object) null) : null, 0L, (CardItem.Feature) null, 12798, (DefaultConstructorMarker) null);
    }

    private final int h(float aspectRatio) {
        return e0.c(this.context, aspectRatio);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    private final HubFacilityCardItem j(String facilityId, HubFacilityCardItem hubFacilityCardItem) {
        Text defaultMinWait;
        Pair<String, String> pair = this.auxiliaryHubCampaignData.a().get(facilityId);
        if (pair != null) {
            String str = (String) pair.getFirst();
            if (StringsKt.toIntOrNull(str) == null) {
                defaultMinWait = hubFacilityCardItem.getDefaultMinWait();
            } else {
                Text waitTime = hubFacilityCardItem.getWaitTime();
                defaultMinWait = waitTime != null ? Text.copy$default(waitTime, str, str, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (Object) null) : null;
                if (defaultMinWait == null) {
                    defaultMinWait = hubFacilityCardItem.getDefaultMinWait();
                }
            }
            Text text = defaultMinWait;
            String str2 = (String) pair.getSecond();
            Text statusBarText = hubFacilityCardItem.getStatusBarText();
            HubFacilityCardItem hubFacilityCardItemCopy$default = HubFacilityCardItem.copy$default(hubFacilityCardItem, (CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, (Text) null, (String) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, (CTA) null, (String) null, (String) null, (String) null, (String) null, statusBarText != null ? Text.copy$default(statusBarText, str2, str2, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (Object) null) : null, (String) null, (ImageDefinition) null, (ImageDefinition) null, (ImageDefinition) null, (Text) null, text, (Text) null, (String) null, (String) null, (String) null, (String) null, (CardItem.Feature) null, (CardItem.Template) null, -17039361, (Object) null);
            if (hubFacilityCardItemCopy$default != null) {
                return hubFacilityCardItemCopy$default;
            }
        }
        return hubFacilityCardItem;
    }

    private final CardItem k(int index, ModuleDTO module) {
        String analyticsListValue = module.getAnalyticsListValue();
        Text textS = k.s(module.getTitle(), (String) null, 1, (Object) null);
        Text textS2 = k.s(module.getSubtitle(), (String) null, 1, (Object) null);
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        CtaDTO primaryCta = module.getPrimaryCta();
        CTA ctaH = primaryCta != null ? k.h(primaryCta, k.p(k.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO secondaryCta = module.getSecondaryCta();
        return new HubMainCopyCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, analyticsListValue, textS, textS2, strColor$default, ctaH, secondaryCta != null ? k.h(secondaryCta, k.p(k.e(secondaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null, 47, (DefaultConstructorMarker) null);
    }

    private final CardItem l(int index, ModuleDTO module) {
        Text textS = k.s(module.getTitle(), (String) null, 1, (Object) null);
        Text textS2 = k.s(module.getSubtitle(), (String) null, 1, (Object) null);
        Text textS3 = k.s(module.getDescription(), (String) null, 1, (Object) null);
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        ImageDTO image = module.getImage();
        String src = image != null ? image.getSrc() : null;
        CtaDTO primaryCta = module.getPrimaryCta();
        CTA ctaH = primaryCta != null ? k.h(primaryCta, k.p(k.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        Text textS4 = k.s(module.getNote(), (String) null, 1, (Object) null);
        TextDTO note = module.getNote();
        ColorUI colorUIJ2 = k.j(note != null ? note.getBackgroundColor() : null);
        return new HubFeaturedCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, textS, textS2, (String) null, (String) null, (String) null, src, textS3, ctaH, textS4, colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null, colorUIJ, (CardItem.Feature) null, 132911, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final CardItem m(int index, ModuleDTO module) throws NoWhenBranchMatchedException {
        ItemDTO optIn;
        ColorUI backgroundColor;
        final String strH = this.hubCampaignUserPreferencesManager.h(module);
        String strColor$default = null;
        if (strH == null) {
            return null;
        }
        Object obj = this.auxiliaryHubCampaignData.c().get(strH);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (zBooleanValue) {
            optIn = module.getOptOut();
        } else {
            if (zBooleanValue) {
                throw new NoWhenBranchMatchedException();
            }
            optIn = module.getOptIn();
        }
        if (optIn == null) {
            return null;
        }
        Text textS = k.s(optIn.getTitle(), (String) null, 1, (Object) null);
        Text textS2 = k.s(optIn.getSubtitle(), (String) null, 1, (Object) null);
        Text textS3 = k.s(optIn.getDescription(), (String) null, 1, (Object) null);
        ColorUI colorUIJ = k.j(optIn.getBackgroundColor());
        ImageDTO image = optIn.getImage();
        String src = image != null ? image.getSrc() : null;
        CtaDTO primaryCta = optIn.getPrimaryCta();
        CTA ctaG = primaryCta != null ? k.g(primaryCta, k.p(k.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), new Action.MethodCall(new Function0() { // from class: v30.a
            public final Object invoke() {
                return e.n(this.a, strH);
            }
        })) : null;
        Text textS4 = k.s(optIn.getDescription(), (String) null, 1, (Object) null);
        if (textS4 != null && (backgroundColor = textS4.getBackgroundColor()) != null) {
            strColor$default = ColorUI.color$default(backgroundColor, (String) null, 1, (Object) null);
        }
        return new HubFeaturedCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, textS, textS2, (String) null, (String) null, (String) null, src, textS3, ctaG, (Text) null, strColor$default, colorUIJ, (CardItem.Feature) null, 132911, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(e eVar, String str) throws Throwable {
        eVar.hubCampaignUserPreferencesManager.j(str);
        return Unit.INSTANCE;
    }

    private final CardItem o(int index, ModuleDTO module) {
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        Text textS = k.s(module.getTitle(), (String) null, 1, (Object) null);
        Text textS2 = k.s(module.getSubtitle(), (String) null, 1, (Object) null);
        ImageDefinition imageDefinitionM = k.m(module.getImage(), this.context, a7.icon_mdx);
        CtaDTO moduleCta = module.getModuleCta();
        CTA cta = moduleCta != null ? new CTA(new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), k.d(moduleCta.getDeepLink()), k.p(k.e(moduleCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null) : null;
        CtaDTO primaryCta = module.getPrimaryCta();
        CTA ctaH = primaryCta != null ? k.h(primaryCta, k.p(k.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO secondaryCta = module.getSecondaryCta();
        CTA ctaH2 = secondaryCta != null ? k.h(secondaryCta, k.p(k.e(secondaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        Boolean showPlay = module.getShowPlay();
        return new HubShowcaseCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, ctaH, ctaH2, cta, imageDefinitionM, textS, textS2, (ImageOrientation) null, strColor$default, showPlay != null ? showPlay.booleanValue() : false, 0L, (CardItem.Feature) null, 17423, (DefaultConstructorMarker) null);
    }

    private final CardItem p(int index, ModuleDTO module) {
        ItemDTO placeholder;
        CardItem.Module module2 = CardItem.Module.HUB_MAP;
        ImageDefinition imageDefinitionN = k.n(module.getImage(), this.context, 0, 2, (Object) null);
        int iH = h(2.4038463f);
        ImageDTO image = module.getImage();
        ColorUI colorUIJ = k.j((image == null || (placeholder = image.getPlaceholder()) == null) ? null : placeholder.getBackgroundColor());
        String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        CardItem.Feature feature = CardItem.Feature.HUB;
        Text text = new Text(MAP_BUTTON, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        CtaDTO cta = module.getCta();
        Action.DeepLink deepLinkD = k.d(cta != null ? cta.getDeepLink() : null);
        CtaDTO cta2 = module.getCta();
        return new ImageCardItem(module2, (String) null, (String) null, (Text) null, 0L, feature, (String) null, imageDefinitionN, (Integer) null, strColor$default, Integer.valueOf(iH), new CTA(text, deepLinkD, k.p(k.e(cta2 != null ? cta2.getAnalytics() : null), i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), 334, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    private final CardItem q(final int index, ModuleDTO module) {
        final ModuleDTO moduleDTO;
        List listEmptyList;
        ColorUI colorUIJ;
        String str;
        String strColor;
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        List links = module.getLinks();
        if (links != null && (sequenceAsSequence = CollectionsKt.asSequence(links)) != null && (sequenceFilter = SequencesKt.filter(sequenceAsSequence, new Function1() { // from class: v30.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.r(this.a, (ItemDTO) obj));
            }
        })) != null) {
            moduleDTO = module;
            Sequence map = SequencesKt.map(sequenceFilter, new Function1() { // from class: v30.d
                public final Object invoke(Object obj) {
                    return e.s(this.a, index, moduleDTO, (ItemDTO) obj);
                }
            });
            if (map != null) {
                listEmptyList = SequencesKt.toList(map);
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            ColorUI colorUIJ2 = k.j(moduleDTO.getBackgroundColor());
            String strColor$default = colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null;
            colorUIJ = k.j(moduleDTO.getDividerColor());
            if (colorUIJ != null || (strColor = colorUIJ.color("000000")) == null) {
                str = "000000";
            } else {
                str = strColor;
            }
            return new HubMenuCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, strColor$default, str, list, (CardItem.Feature) null, 559, (DefaultConstructorMarker) null);
        }
        moduleDTO = module;
        listEmptyList = null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        ColorUI colorUIJ3 = k.j(moduleDTO.getBackgroundColor());
        String strColor$default2 = colorUIJ3 != null ? ColorUI.color$default(colorUIJ3, (String) null, 1, (Object) null) : null;
        colorUIJ = k.j(moduleDTO.getDividerColor());
        if (colorUIJ != null) {
            str = "000000";
        } else {
            str = "000000";
        }
        return new HubMenuCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, strColor$default2, str, list2, (CardItem.Feature) null, 559, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(e eVar, ItemDTO itemDTO) {
        Intrinsics.checkNotNullParameter(itemDTO, "it");
        return eVar.appVersionUtils.b(itemDTO.getMinAppVersion(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HubMenuItem s(e eVar, int i, ModuleDTO moduleDTO, ItemDTO itemDTO) {
        ColorUI iconColor;
        String strColor;
        Intrinsics.checkNotNullParameter(itemDTO, "it");
        Icon iconL = k.l(itemDTO.getIcon());
        String strQ = k.q(iconL != null ? iconL.getHexCharacter() : null, eVar.context, a7.icon_app_card_info);
        ImageType imageType = ImageType.PEPTASIA;
        String str = "000000";
        if (iconL != null && (iconColor = iconL.getIconColor()) != null && (strColor = iconColor.color("000000")) != null) {
            str = strColor;
        }
        ImageDefinition imageDefinition = new ImageDefinition(strQ, imageType, (String) null, (Integer) null, str, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4076, (DefaultConstructorMarker) null);
        Text textS = k.s(itemDTO.getTitle(), (String) null, 1, (Object) null);
        Text text = textS == null ? new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : textS;
        CtaDTO deeplinkCta = itemDTO.getDeeplinkCta();
        Action.DeepLink deepLinkD = k.d(deeplinkCta != null ? deeplinkCta.getDeepLink() : null);
        DynamicAnalyticsDTO analytics = itemDTO.getAnalytics();
        return new HubMenuItem(imageDefinition, new CTA(text, deepLinkD, analytics != null ? k.p(k.e(analytics), eVar.i(i, moduleDTO), (String) null, 2, (Object) null) : null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null));
    }

    private final CardItem u(int index, ModuleDTO module, String shadowColor) {
        Map mapO;
        ArrayList arrayList = new ArrayList();
        List<ItemDTO> videos = module.getVideos();
        if (videos != null) {
            for (ItemDTO itemDTO : videos) {
                Text text = new Text("", itemDTO.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
                ImageDTO gif = itemDTO.getGif();
                String src = gif != null ? gif.getSrc() : null;
                ImageDTO image = itemDTO.getImage();
                ImageDefinition imageDefinition = new ImageDefinition(src, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, image != null ? image.getSrc() : null, 0, (Bitmap) null, (String) null, 3838, (DefaultConstructorMarker) null);
                Text text2 = new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                CtaDTO deeplinkCta = itemDTO.getDeeplinkCta();
                Action.DeepLink deepLinkD = k.d(deeplinkCta != null ? deeplinkCta.getDeepLink() : null);
                DynamicAnalyticsDTO analytics = itemDTO.getAnalytics();
                CTA cta = new CTA(text2, deepLinkD, k.p(analytics != null ? k.e(analytics) : null, i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
                DynamicAnalyticsDTO analytics2 = itemDTO.getAnalytics();
                if (analytics2 != null) {
                    com.disney.wdpro.facility.flex.DynamicAnalytics dynamicAnalyticsE = k.e(analytics2);
                    mapO = k.o(dynamicAnalyticsE, i(index, module), dynamicAnalyticsE != null ? dynamicAnalyticsE.getSwipeAction() : null);
                } else {
                    mapO = null;
                }
                Boolean showPlay = itemDTO.getShowPlay();
                arrayList.add(new ShowcaseItem((CTA) null, (CTA) null, cta, (String) null, imageDefinition, text, (Text) null, showPlay != null ? showPlay.booleanValue() : false, mapO, (String) null, 587, (DefaultConstructorMarker) null));
            }
        }
        CardItem.Module module2 = CardItem.Module.HUB_MULTI_VIDEOS;
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        ColorUI colorUIJ2 = k.j(shadowColor);
        return new HubMultiCardItem(module2, (String) null, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, arrayList, strColor$default, colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null, 0L, (CardItem.Feature) null, 8702, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    private final CardItem v(final int index, ModuleDTO module) {
        final ModuleDTO moduleDTO;
        List list;
        Sequence sequenceAsSequence;
        Sequence sequenceTake;
        List items = module.getItems();
        if (items != null && (sequenceAsSequence = CollectionsKt.asSequence(items)) != null && (sequenceTake = SequencesKt.take(sequenceAsSequence, 4)) != null) {
            moduleDTO = module;
            Sequence map = SequencesKt.map(sequenceTake, new Function1() { // from class: v30.b
                public final Object invoke(Object obj) {
                    return e.w(this.a, index, moduleDTO, (ItemDTO) obj);
                }
            });
            list = map != null ? SequencesKt.toList(map) : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            return new HubNavigation(CardItem.Module.HUB_NAVIGATION_ITEMS, (String) null, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, list, moduleDTO.getBackgroundColor(), (String) null, 0L, (CardItem.Feature) null, 14846, (DefaultConstructorMarker) null);
        }
        moduleDTO = module;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return new HubNavigation(CardItem.Module.HUB_NAVIGATION_ITEMS, (String) null, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, list, moduleDTO.getBackgroundColor(), (String) null, 0L, (CardItem.Feature) null, 14846, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowcaseItem w(e eVar, int i, ModuleDTO moduleDTO, ItemDTO itemDTO) {
        Intrinsics.checkNotNullParameter(itemDTO, "it");
        Text text = new Text("", itemDTO.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        ImageDTO image = itemDTO.getImage();
        ImageDefinition imageDefinitionA = k.a(image != null ? k.n(image, eVar.context, 0, 2, (Object) null) : null);
        Text text2 = new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        CtaDTO deeplinkCta = itemDTO.getDeeplinkCta();
        Action.DeepLink deepLinkD = k.d(deeplinkCta != null ? deeplinkCta.getDeepLink() : null);
        DynamicAnalyticsDTO analytics = itemDTO.getAnalytics();
        return new ShowcaseItem((CTA) null, (CTA) null, new CTA(text2, deepLinkD, analytics != null ? k.p(k.e(analytics), eVar.i(i, moduleDTO), (String) null, 2, (Object) null) : null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), (String) null, imageDefinitionA, text, (Text) null, false, (Map) null, (String) null, 971, (DefaultConstructorMarker) null);
    }

    private final CardItem x(int index, ModuleDTO module) {
        CTA cta;
        ColorUI iconColor;
        String strColor;
        String hexCharacter;
        Icon iconL = k.l(module.getIcon());
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        String strColor$default = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        String strQ = (iconL == null || (hexCharacter = iconL.getHexCharacter()) == null) ? null : k.q(hexCharacter, this.context, a7.icon_app_card_info);
        String str = (iconL == null || (iconColor = iconL.getIconColor()) == null || (strColor = iconColor.color("000000")) == null) ? "000000" : strColor;
        TextDTO title = module.getTitle();
        Text textS = title != null ? k.s(title, (String) null, 1, (Object) null) : null;
        String text = textS != null ? textS.getText() : null;
        Text text2 = (text == null || StringsKt.isBlank(text)) ? null : textS;
        if (text2 != null) {
            CtaDTO cta2 = module.getCta();
            Action.DeepLink deepLinkD = k.d(cta2 != null ? cta2.getDeepLink() : null);
            CtaDTO cta3 = module.getCta();
            cta = new CTA(text2, deepLinkD, k.p(k.e(cta3 != null ? cta3.getAnalytics() : null), i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
        } else {
            cta = null;
        }
        return new HubSectionHeaderCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, strColor$default, strQ, str, cta, (CardItem.Feature) null, (CardItem.Template) null, 3119, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
    @Override // v30.g
    @NotNull
    public CardItem a(int index, @NotNull ModuleDTO module, boolean isLargeFacility) {
        Text text;
        String strColor$default;
        HubFacilityCardItem hubFacilityCardItemJ;
        String strColor$default2;
        TextDTO minWait;
        ColorUI iconColor;
        String strColor;
        Intrinsics.checkNotNullParameter(module, "module");
        TypeDTO entityType = module.getEntityType();
        Icon iconL = k.l(entityType != null ? entityType.getIcon() : null);
        TextDTO status = module.getStatus();
        ColorUI colorUIB = k.b(k.j(status != null ? status.getTextColor() : null));
        WaitTimeDTO waitTime = module.getWaitTime();
        Text textS = k.s(waitTime != null ? waitTime.getWaitNumber() : null, (String) null, 1, (Object) null);
        if (textS != null) {
            Text textCopy$default = textS.getText().length() == 0 ? null : textS;
            if (textCopy$default == null) {
                textCopy$default = Text.copy$default(textS, DEFAULT_WAIT_TIME, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (Object) null);
            }
            text = textCopy$default;
        } else {
            text = null;
        }
        CardItem.Template template = isLargeFacility ? CardItem.Template.HUB_FACILITY_LARGE : CardItem.Template.HUB_FACILITY;
        ColorUI colorUIJ = k.j(module.getBackgroundColor());
        String strColor$default3 = colorUIJ != null ? ColorUI.color$default(colorUIJ, (String) null, 1, (Object) null) : null;
        TypeDTO entityType2 = module.getEntityType();
        Text textR = k.r(entityType2 != null ? entityType2.getTitle() : null, "000000");
        String strQ = k.q(iconL != null ? iconL.getHexCharacter() : null, this.context, a7.icon_guest_services);
        String str = (iconL == null || (iconColor = iconL.getIconColor()) == null || (strColor = iconColor.color("000000")) == null) ? "000000" : strColor;
        Text textS2 = k.s(module.getTitle(), (String) null, 1, (Object) null);
        Text textS3 = k.s(module.getSubtitle(), (String) null, 1, (Object) null);
        CtaDTO primaryCta = module.getPrimaryCta();
        CTA ctaH = primaryCta != null ? k.h(primaryCta, k.p(k.e(primaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO secondaryCta = module.getSecondaryCta();
        CTA ctaH2 = secondaryCta != null ? k.h(secondaryCta, k.p(k.e(secondaryCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (Action) null, 2, (Object) null) : null;
        CtaDTO moduleCta = module.getModuleCta();
        CTA cta = moduleCta != null ? new CTA(new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), k.d(moduleCta.getDeepLink()), k.p(k.e(moduleCta.getAnalytics()), i(index, module), (String) null, 2, (Object) null), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null) : null;
        ColorUI colorUIJ2 = k.j(module.getDividerColor());
        String strColor$default4 = colorUIJ2 != null ? ColorUI.color$default(colorUIJ2, (String) null, 1, (Object) null) : null;
        ImageDefinition imageDefinitionN = k.n(module.getFull(), this.context, 0, 2, (Object) null);
        ImageDefinition imageDefinitionN2 = k.n(module.getTop(), this.context, 0, 2, (Object) null);
        ImageDefinition imageDefinitionN3 = k.n(module.getBottom(), this.context, 0, 2, (Object) null);
        WaitTimeDTO waitTime2 = module.getWaitTime();
        Text textS4 = (waitTime2 == null || (minWait = waitTime2.getMinWait()) == null) ? null : k.s(minWait, (String) null, 1, (Object) null);
        if (isLargeFacility) {
            strColor$default = null;
        } else {
            WaitTimeDTO waitTime3 = module.getWaitTime();
            ColorUI colorUIJ3 = k.j(waitTime3 != null ? waitTime3.getBackgroundColor() : null);
            if (colorUIJ3 != null) {
                strColor$default = ColorUI.color$default(colorUIJ3, (String) null, 1, (Object) null);
            } else {
                strColor$default = null;
            }
        }
        TextDTO status2 = module.getStatus();
        ColorUI colorUIJ4 = k.j(status2 != null ? status2.getBackgroundColor() : null);
        HubFacilityCardItem hubFacilityCardItem = new HubFacilityCardItem((CardItem.Module) null, (String) null, (String) null, (Text) null, 0L, (String) null, textR, strQ, str, textS2, textS3, ctaH, ctaH2, cta, ENTITY_DESIGN_TYPE, (String) null, (String) null, strColor$default4, new Text("", "", (TextStyle) null, ColorUI.color$default(colorUIB, (String) null, 1, (Object) null), (ColorUI) null, colorUIB, 20, (DefaultConstructorMarker) null), (colorUIJ4 == null || (strColor$default2 = ColorUI.color$default(colorUIJ4, (String) null, 1, (Object) null)) == null) ? "000000" : strColor$default2, imageDefinitionN2, imageDefinitionN3, imageDefinitionN, text, text, textS4, strColor$default, (String) null, module.getFacilityId(), strColor$default3, (CardItem.Feature) null, template, 1073840175, (DefaultConstructorMarker) null);
        String facilityId = module.getFacilityId();
        return (facilityId == null || (hubFacilityCardItemJ = j(facilityId, hubFacilityCardItem)) == null) ? hubFacilityCardItem : hubFacilityCardItemJ;
    }

    @NotNull
    public final String i(int index, @NotNull ModuleDTO module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return index + ":" + module.getAnalyticsListValue();
    }

    @NotNull
    public final CardItem t(@NotNull ModuleDTO module) {
        Intrinsics.checkNotNullParameter(module, "module");
        String accessibility = module.getAccessibility();
        String analyticsListValue = module.getAnalyticsListValue();
        return new AnimatedImageCardItem(CardItem.Module.HUB_IMAGE, (String) null, (String) null, (Text) null, 0L, CardItem.Feature.HUB, accessibility, analyticsListValue, k.n(module.getImage(), this.context, 0, 2, (Object) null), Integer.valueOf(h(1.7777778f)), 14, (DefaultConstructorMarker) null);
    }

    public final void y(@NotNull AuxiliaryHubCampaignData auxiliaryHubCampaignData) {
        Intrinsics.checkNotNullParameter(auxiliaryHubCampaignData, "<set-?>");
        this.auxiliaryHubCampaignData = auxiliaryHubCampaignData;
    }

    @Nullable
    public final CardItem z(int index, @NotNull ModuleDTO module, @Nullable String shadowColor) {
        Intrinsics.checkNotNullParameter(module, "module");
        String templateId = module.getTemplateId();
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_COPY.getId())) {
            return k(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_IMAGE.getId())) {
            return t(module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_MAP.getId())) {
            return p(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_FACILITY.getId())) {
            return g.b(this, index, module, false, 4, null);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_FACILITY_LARGE.getId())) {
            return a(index, module, true);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_FEATURED.getId())) {
            return l(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_SECTION_HEADER.getId())) {
            return x(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_SHOWCASE.getId())) {
            return o(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_CAROUSEL_ITEMS.getId())) {
            return g(index, module, shadowColor);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_MENU.getId())) {
            return q(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_MULTI_VIDEOS.getId())) {
            return u(index, module, shadowColor);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_PREFERENCE.getId())) {
            return m(index, module);
        }
        if (Intrinsics.areEqual(templateId, CardItem.Template.HUB_NAVIGATION_ITEMS.getId())) {
            return v(index, module);
        }
        return null;
    }
}
