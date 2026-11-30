package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsCommonContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.TextDescriptionWithLink;
import com.disney.wdpro.ma.detail.domain.repositories.content.WhatsThisContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsAttractionInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsIconCtaWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsWhatsThisDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyListDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.DLRDestinationDetailsUIModel;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardDetailVariants;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.support.views.HyperionButton;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020!H\u0004JB\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u001e\u001a\u00020*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001aH\u0004J\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\b\u0010/\u001a\u0004\u0018\u00010(H\u0002J\"\u00100\u001a\u00020#2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u000205H\u0004J&\u00106\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u001a2\b\u00107\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u000105H\u0004J\u001c\u00109\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u001a2\b\u00104\u001a\u0004\u0018\u000105H\u0004Jf\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010'\u001a\u00020(2\u0018\u0010=\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0;0>2\u0006\u0010@\u001a\u00020*2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010;2\u001c\b\u0002\u0010C\u001a\u0016\u0012\u0004\u0012\u00020D\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0;\u0018\u00010>H\u0004J\u001c\u0010E\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u001a2\b\u00104\u001a\u0004\u0018\u00010FH\u0004J\u001e\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0;2\u0006\u0010K\u001a\u00020\u001aH\u0004J-\u0010L\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0;2\u0006\u0010K\u001a\u00020\u001a2\b\u0010M\u001a\u0004\u0018\u00010NH\u0004¢\u0006\u0002\u0010OJ\u0018\u0010P\u001a\u0002022\u0006\u00103\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020NH\u0004J\u001c\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WH\u0004J4\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\b\u0010[\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\\\u001a\u00020]2\b\b\u0002\u0010^\u001a\u00020%H\u0004J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020*H\u0004J*\u0010b\u001a\u00020c2\u0006\u0010Z\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\b\u0010[\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\\\u001a\u00020]H\u0002J \u0010d\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020N2\u0006\u0010f\u001a\u00020\u001a2\u0006\u0010g\u001a\u00020\u001aH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082D¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MABaseNonStandardPassDetailsViewTypesProvider;", "", "context", "Landroid/content/Context;", "guestsMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "accessibilityViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;", "timeViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;", "mapDirectionsCtaViewTypeProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;)V", "getContext", "()Landroid/content/Context;", "getGuestsMapper", "()Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "getAssetCache", "()Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "setAssetCache", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "detailsImageId", "", "getTypeDescription", "type", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "screenContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "getHorizontalLineViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getAttractionInfoViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewType;", "hasMultipleExperiences", "", "hasMultipleParks", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "parkFacility", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "passTypeDescription", "getExperienceImageAsset", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "showFacilityImage", "facility", "getAttractionInfoViewTypeForFacility", "getDateWithTimeViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "title", "date", "Ljava/time/LocalDateTime;", "getStartEndTimeDetailsViewType", "startDateTime", "endDateTime", "getTimeDetailsViewType", "getFacilityInformationViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "facilityFacets", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "commonScreenContent", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule;", "facilityScheduleByScheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "getDateDetailsViewType", "Ljava/time/LocalDate;", "getPartyListViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewType;", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "partyHeader", "getExperiencesRemainingViewType", "usesAllowed", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListDelegateAdapter$PassDetailsPartyListViewType;", "getForGuestDetails", "guestsSize", "getRedeemCtaViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dlrDestinationDetailsModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "getWhatsThisViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewType;", "isNonStandardInventory", "experienceName", "content", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/WhatsThisContent;", "isDisabilityAccessServiceWithMultipleExperiences", "getMapDirectionsCtaViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;", "commonContent", "getWhatsThisExperienceDescription", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "getQuantityString", "quantity", "description", "quantitySuffix", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMABaseNonStandardPassDetailsViewTypesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MABaseNonStandardPassDetailsViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MABaseNonStandardPassDetailsViewTypesProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1#2:311\n1596#3:312\n1629#3,4:313\n1596#3:317\n1629#3,4:318\n*S KotlinDebug\n*F\n+ 1 MABaseNonStandardPassDetailsViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MABaseNonStandardPassDetailsViewTypesProvider\n*L\n183#1:312\n183#1:313,4\n192#1:317\n192#1:318,4\n*E\n"})
public abstract class MABaseNonStandardPassDetailsViewTypesProvider {

    @NotNull
    private final MADetailsAccessibilitySectionViewTypesProvider accessibilityViewTypesProvider;

    @Inject
    public MAAssetCache<MADetailCMSDocument> assetCache;

    @NotNull
    private final Context context;

    @NotNull
    private final String detailsImageId;

    @NotNull
    private final EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper guestsMapper;

    @NotNull
    private final MADetailsMapDirectionsCtaViewTypeProvider mapDirectionsCtaViewTypeProvider;

    @NotNull
    private final MADetailsTimeViewTypesProvider timeViewTypesProvider;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.values().length];
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.ADVANCED_ACCESSIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.LOCATION_RETURN_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.RIDER_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.RESORT_HOTEL_BENEFIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MABaseNonStandardPassDetailsViewTypesProvider(@NotNull Context context, @NotNull EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, @NotNull MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, @NotNull MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, @NotNull MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(mADetailsAccessibilitySectionViewTypesProvider, "accessibilityViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsTimeViewTypesProvider, "timeViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsMapDirectionsCtaViewTypeProvider, "mapDirectionsCtaViewTypeProvider");
        this.context = context;
        this.guestsMapper = entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
        this.accessibilityViewTypesProvider = mADetailsAccessibilitySectionViewTypesProvider;
        this.timeViewTypesProvider = mADetailsTimeViewTypesProvider;
        this.mapDirectionsCtaViewTypeProvider = mADetailsMapDirectionsCtaViewTypeProvider;
        this.detailsImageId = "details";
    }

    public static /* synthetic */ MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType getAttractionInfoViewType$default(MABaseNonStandardPassDetailsViewTypesProvider mABaseNonStandardPassDetailsViewTypesProvider, boolean z, boolean z2, Facility facility, Facility facility2, PassDetailsCommonContent passDetailsCommonContent, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAttractionInfoViewType");
        }
        if ((i & 32) != 0) {
            str = null;
        }
        return mABaseNonStandardPassDetailsViewTypesProvider.getAttractionInfoViewType(z, z2, facility, facility2, passDetailsCommonContent, str);
    }

    private final MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType getAttractionInfoViewTypeForFacility(boolean showFacilityImage, Facility facility, String passTypeDescription) {
        MAImageAssetType experienceImageAsset = getExperienceImageAsset(showFacilityImage, facility);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String ancestorThemePark = facility.getAncestorThemePark();
        Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
        return new MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType(experienceImageAsset, name, ancestorThemePark, facility.getAncestorLand(), passTypeDescription);
    }

    private final MAImageAssetType getExperienceImageAsset(boolean showFacilityImage, Facility facility) {
        String listImageUrl;
        MAImageAssetType.MAResourceImage mAResourceImage = new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null);
        if (showFacilityImage && facility != null && (listImageUrl = facility.getListImageUrl()) != null && listImageUrl.length() != 0) {
            String listImageUrl2 = facility.getListImageUrl();
            Intrinsics.checkNotNullExpressionValue(listImageUrl2, "getListImageUrl(...)");
            return new MAImageAssetType.MAImageUrl(listImageUrl2, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        }
        MAAssetType.MAImageAsset mAImageAsset = getAssetCache().get(this.detailsImageId);
        if (mAImageAsset != null && (mAImageAsset instanceof MAAssetType.MAImageAsset)) {
            MAImageAssetType.MAImageUrl imageType = mAImageAsset.getImageType();
            if (imageType instanceof MAImageAssetType.MAImageUrl) {
                return new MAImageAssetType.MAImageUrl(imageType.getUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null);
            }
        }
        return mAResourceImage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getFacilityInformationViewTypes$default(MABaseNonStandardPassDetailsViewTypesProvider mABaseNonStandardPassDetailsViewTypesProvider, Facility facility, Map map, PassDetailsCommonContent passDetailsCommonContent, List list, Map map2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFacilityInformationViewTypes");
        }
        if ((i & 16) != 0) {
            map2 = null;
        }
        return mABaseNonStandardPassDetailsViewTypesProvider.getFacilityInformationViewTypes(facility, map, passDetailsCommonContent, list, map2);
    }

    private final String getQuantityString(int quantity, String description, String quantitySuffix) {
        if (quantity <= 1) {
            return quantity + " " + description;
        }
        return quantity + " " + description + quantitySuffix;
    }

    private final TextDescriptionWithLink getWhatsThisExperienceDescription(boolean isNonStandardInventory, boolean hasMultipleExperiences, String experienceName, WhatsThisContent content) {
        TextDescriptionWithLink singleExperienceDescription = content.getSingleExperienceDescription();
        if (experienceName != null) {
            return hasMultipleExperiences ? new TextDescriptionWithLink(new TextWithAccessibility(StringsKt.replace$default(content.getMultipleExperienceUpdateDescription().getDescription().getText(), WhatsThisContent.NAME_TEMPLATE, experienceName, false, 4, (Object) null), content.getMultipleExperienceUpdateDescription().getDescription().getAccessibilityText()), content.getMultipleExperienceUpdateDescription().getLink()) : new TextDescriptionWithLink(new TextWithAccessibility(StringsKt.replace$default(content.getSingleExperienceUpdateDescription().getDescription().getText(), WhatsThisContent.NAME_TEMPLATE, experienceName, false, 4, (Object) null), content.getSingleExperienceUpdateDescription().getDescription().getAccessibilityText()), content.getSingleExperienceUpdateDescription().getLink());
        }
        return (!hasMultipleExperiences || isNonStandardInventory) ? singleExperienceDescription : content.getMultipleExperiencesDescription();
    }

    public static /* synthetic */ MADetailsWhatsThisDelegateAdapter.PassDetailsWhatsThisViewType getWhatsThisViewType$default(MABaseNonStandardPassDetailsViewTypesProvider mABaseNonStandardPassDetailsViewTypesProvider, boolean z, boolean z2, String str, WhatsThisContent whatsThisContent, boolean z3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWhatsThisViewType");
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        return mABaseNonStandardPassDetailsViewTypesProvider.getWhatsThisViewType(z, z2, str, whatsThisContent, z3);
    }

    @NotNull
    public final MAAssetCache<MADetailCMSDocument> getAssetCache() {
        MAAssetCache<MADetailCMSDocument> mAAssetCache = this.assetCache;
        if (mAAssetCache != null) {
            return mAAssetCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetCache");
        return null;
    }

    @Nullable
    protected final MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType getAttractionInfoViewType(boolean hasMultipleExperiences, boolean hasMultipleParks, @Nullable Facility experienceFacility, @Nullable Facility parkFacility, @NotNull PassDetailsCommonContent screenContent, @Nullable String passTypeDescription) {
        String name;
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        if (!hasMultipleExperiences) {
            if (experienceFacility != null) {
                return getAttractionInfoViewTypeForFacility(true, experienceFacility, passTypeDescription);
            }
            return null;
        }
        MAImageAssetType experienceImageAsset = getExperienceImageAsset(false, experienceFacility);
        String text = screenContent.getMultipleExperiences().getText();
        if (hasMultipleParks) {
            name = screenContent.getMultipleParks().getText();
        } else if (parkFacility == null || (name = parkFacility.getName()) == null) {
            name = "";
        }
        return new MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType(experienceImageAsset, text, name, null, passTypeDescription);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    protected final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getDateDetailsViewType(@NotNull String title, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(title, "title");
        return this.timeViewTypesProvider.getDateAsMonthDayYearViewType(title, date);
    }

    @NotNull
    protected final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getDateWithTimeViewType(@NotNull String title, @NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(date, "date");
        return this.timeViewTypesProvider.getDateWithTimeViewType(title, date);
    }

    @NotNull
    protected final MADetailsPartyListDelegateAdapter.PassDetailsPartyListViewType getExperiencesRemainingViewType(@NotNull List<EntitlementGuestDetails> guests, @NotNull String partyHeader, @Nullable Integer usesAllowed) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        int size = guests.size();
        List<EntitlementGuestDetails> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(this.guestsMapper.invoke((EntitlementGuestDetails) obj, i2, size, usesAllowed));
            i = i2;
        }
        return new MADetailsPartyListDelegateAdapter.PassDetailsPartyListViewType(arrayList, partyHeader, false);
    }

    @NotNull
    protected final List<MADiffUtilAdapterItem> getFacilityInformationViewTypes(@NotNull Facility experienceFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @NotNull PassDetailsCommonContent commonScreenContent, @Nullable List<Schedule> facilitySchedule, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> facilityScheduleByScheduleType) {
        Intrinsics.checkNotNullParameter(experienceFacility, "experienceFacility");
        Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
        Intrinsics.checkNotNullParameter(commonScreenContent, "commonScreenContent");
        return this.accessibilityViewTypesProvider.getViewTypes(experienceFacility, facilityFacets, commonScreenContent, facilitySchedule, facilityScheduleByScheduleType);
    }

    @NotNull
    protected final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getForGuestDetails(@NotNull String title, int guestsSize) {
        Intrinsics.checkNotNullParameter(title, "title");
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(getQuantityString(guestsSize, "Guest", "s"), new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 8388611, spannableStringBuilderAppend2, null, null, 24, null);
    }

    @NotNull
    public final EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper getGuestsMapper() {
        return this.guestsMapper;
    }

    @NotNull
    protected final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLineViewType() {
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i = R.dimen.zero_dimen;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, i, i, i), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    protected final MADetailsIconCtaWithDescriptionDelegateAdapter.PassDetailsCtaWithDescriptionViewType getMapDirectionsCtaViewType(@NotNull PassDetailsCommonContent commonContent) {
        Intrinsics.checkNotNullParameter(commonContent, "commonContent");
        return this.mapDirectionsCtaViewTypeProvider.getMapDirectionsCtaViewType(commonContent.getFindOnMap(), commonContent.getGetDirections());
    }

    @NotNull
    protected final MADetailsPartyListDelegateAdapter.PassDetailsPartyListViewType getPartyListViewType(@NotNull List<EntitlementGuestDetails> guests, @NotNull String partyHeader) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(partyHeader, "partyHeader");
        int size = guests.size();
        List<EntitlementGuestDetails> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(this.guestsMapper.invoke((EntitlementGuestDetails) obj, i2, size, null));
            i = i2;
        }
        return new MADetailsPartyListDelegateAdapter.PassDetailsPartyListViewType(arrayList, partyHeader + " (" + arrayList.size() + ")", true);
    }

    @Nullable
    protected final MAHyperionButtonDelegateAdapter.Model getRedeemCtaViewType(@NotNull TextWithAccessibility ctaText, @Nullable DLRDestinationDetailsUIModel dlrDestinationDetailsModel) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        if (dlrDestinationDetailsModel == null || !dlrDestinationDetailsModel.isRedeemable()) {
            return null;
        }
        int i = R.dimen.redeem_cta_height;
        Function0<Unit> redeemCtaListener = dlrDestinationDetailsModel.getRedeemCtaListener();
        if (redeemCtaListener == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int i2 = R.dimen.margin_normal;
        return new MAHyperionButtonDelegateAdapter.Model(ctaText, i, redeemCtaListener, (HyperionButton.b) null, new ViewMargins(i2, i2, i2, i2), false, 40, (DefaultConstructorMarker) null);
    }

    @Nullable
    protected final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getStartEndTimeDetailsViewType(@NotNull String title, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        Intrinsics.checkNotNullParameter(title, "title");
        return this.timeViewTypesProvider.getStartEndTimeDetailsViewType(title, startDateTime, endDateTime);
    }

    @Nullable
    protected final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getTimeDetailsViewType(@NotNull String title, @Nullable LocalDateTime date) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (date != null) {
            return this.timeViewTypesProvider.getTimeViewType(title, date);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final String getTypeDescription(@NotNull MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType type, @NotNull PassDetailsScreenContent screenContent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                String text = screenContent.getDas().getTypeDescription().getText();
                if (text.length() > 0) {
                    return text;
                }
                return null;
            case 2:
                String text2 = screenContent.getFds().getTypeDescription().getText();
                if (text2.length() > 0) {
                    return text2;
                }
                return null;
            case 3:
                String text3 = screenContent.getLrt().getTypeDescription().getText();
                if (text3.length() > 0) {
                    return text3;
                }
                return null;
            case 4:
                String text4 = screenContent.getRds().getTypeDescription().getText();
                if (text4.length() > 0) {
                    return text4;
                }
                return null;
            case 5:
                String text5 = screenContent.getRhb().getTypeDescription().getText();
                if (text5.length() > 0) {
                    return text5;
                }
                return null;
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    protected final MADetailsWhatsThisDelegateAdapter.PassDetailsWhatsThisViewType getWhatsThisViewType(boolean isNonStandardInventory, boolean hasMultipleExperiences, @Nullable String experienceName, @NotNull WhatsThisContent content, boolean isDisabilityAccessServiceWithMultipleExperiences) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        TextWithAccessibility ctaText = hasMultipleExperiences ? content.getCtaText() : null;
        String string = this.context.getString(R.string.icon_learn_more);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon(string, 20.0f, new MAColorType.MAResourceColor(R.color.text_dark_blue));
        int i = R.color.transparent;
        String text = content.getHeading().getText();
        if (experienceName != null) {
            String string2 = this.context.getString(R.string.icon_alert);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon(string2, 20.0f, new MAColorType.MAResourceColor(R.color.ma_details_peptasia_warning_alert_color));
            i = R.color.hyperion_violet_200;
            text = StringsKt.replace$default(content.getUpdate().getText(), WhatsThisContent.NAME_TEMPLATE, experienceName, false, 4, (Object) null);
            z = true;
        } else {
            z = false;
        }
        int i2 = i;
        boolean z2 = z;
        String str = text;
        if (!hasMultipleExperiences || isNonStandardInventory) {
            content.getSingleExperienceDescription();
        } else {
            content.getMultipleExperiencesDescription();
        }
        return new MADetailsWhatsThisDelegateAdapter.PassDetailsWhatsThisViewType(str, getWhatsThisExperienceDescription(isNonStandardInventory, hasMultipleExperiences, experienceName, content), new MAAssetType.MAImageAsset(mAPeptasiaIcon, (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), R.color.hyperion_violet_900, i2, ctaText, isDisabilityAccessServiceWithMultipleExperiences, z2);
    }

    public final void setAssetCache(@NotNull MAAssetCache<MADetailCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "<set-?>");
        this.assetCache = mAAssetCache;
    }
}
