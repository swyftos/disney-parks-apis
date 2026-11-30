package com.disney.wdpro.ma.detail.ui.detail.standard;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.detail.domain.repositories.content.ParkPassTypeContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsCommonContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetailModelsKt;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsAttractionInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsFacilityDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsIconCtaWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyListDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJn\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016J\u001e\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u001c\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory;", "", "context", "Landroid/content/Context;", "guestsMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "timeViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;)V", "getContext", "()Landroid/content/Context;", "getGuestsMapper", "()Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "getViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "guests", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "experienceFacility", "Lcom/disney/wdpro/facility/model/Facility;", "displayTimes", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "returnStartDate", "Ljava/time/LocalDate;", "showStartTime", "showEndTime", "screenContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "isStandard", "getValidOnDateForNonStandard", "getParkPassAttractionInfoViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsAttractionInfoDelegateAdapter$PassDetailsAttractionInfoViewType;", "parkPass", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/ParkPassTypeContent;", "getArriveBetweenViewTypeWithOpenClose", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "title", "", "openCloseDescription", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAParkPassDetailsViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAParkPassDetailsViewTypeFactory.kt\ncom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1596#2:136\n1629#2,4:137\n1#3:141\n*S KotlinDebug\n*F\n+ 1 MAParkPassDetailsViewTypeFactory.kt\ncom/disney/wdpro/ma/detail/ui/detail/standard/MAParkPassDetailsViewTypeFactory\n*L\n58#1:136\n58#1:137,4\n*E\n"})
public final class MAParkPassDetailsViewTypeFactory {

    @NotNull
    private final Context context;

    @NotNull
    private final EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper guestsMapper;

    @NotNull
    private final MADetailsTimeViewTypesProvider timeViewTypesProvider;

    @Inject
    public MAParkPassDetailsViewTypeFactory(@NotNull Context context, @NotNull EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, @NotNull MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(mADetailsTimeViewTypesProvider, "timeViewTypesProvider");
        this.context = context;
        this.guestsMapper = entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
        this.timeViewTypesProvider = mADetailsTimeViewTypesProvider;
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getArriveBetweenViewTypeWithOpenClose(String title, String openCloseDescription) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_D), 0);
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(openCloseDescription, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        Intrinsics.checkNotNull(spannableStringBuilderAppend2);
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 8388611, spannableStringBuilderAppend2, null, null, 24, null);
    }

    private final MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType getParkPassAttractionInfoViewType(Facility experienceFacility, ParkPassTypeContent parkPass) {
        if (experienceFacility == null || experienceFacility.getDetailImageUrl() == null) {
            return null;
        }
        String detailImageUrl = experienceFacility.getDetailImageUrl();
        Intrinsics.checkNotNullExpressionValue(detailImageUrl, "getDetailImageUrl(...)");
        MAImageAssetType.MAImageUrl mAImageUrl = new MAImageAssetType.MAImageUrl(detailImageUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        String text = parkPass.getParkPassHeading().getText();
        String ancestorThemePark = experienceFacility.getAncestorThemePark();
        Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
        return new MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType(mAImageUrl, text, ancestorThemePark, null, null);
    }

    private final LocalDate getValidOnDateForNonStandard(LocalDateTime startDateTime, LocalDate returnStartDate) {
        return startDateTime != null ? startDateTime.toLocalDate() : returnStartDate;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper getGuestsMapper() {
        return this.guestsMapper;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull List<EntitlementGuestDetails> guests, @Nullable Facility experienceFacility, boolean displayTimes, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable LocalDate returnStartDate, @Nullable LocalDateTime showStartTime, @Nullable LocalDateTime showEndTime, @NotNull PassDetailsScreenContent screenContent, boolean isStandard) {
        String description;
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        ArrayList arrayList = new ArrayList();
        PassDetailsCommonContent common = screenContent.getCommon();
        ParkPassTypeContent parkPass = screenContent.getParkPass();
        int size = guests.size();
        List<EntitlementGuestDetails> list = guests;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper.invoke$default(this.guestsMapper, (EntitlementGuestDetails) obj, i2, size, null, 8, null));
            i = i2;
        }
        MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType parkPassAttractionInfoViewType = getParkPassAttractionInfoViewType(experienceFacility, parkPass);
        if (parkPassAttractionInfoViewType != null) {
            arrayList.add(parkPassAttractionInfoViewType);
        }
        MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType arriveBetweenViewTypeWithOpenClose = getArriveBetweenViewTypeWithOpenClose(common.getArriveBetween().getText(), parkPass.getParkOpenClose().getText());
        if (displayTimes && startDateTime != null && endDateTime != null) {
            arriveBetweenViewTypeWithOpenClose = this.timeViewTypesProvider.getStartEndTimeDetailsViewType(common.getArriveBetween().getText(), startDateTime, endDateTime);
        }
        if (arriveBetweenViewTypeWithOpenClose != null) {
            arrayList.add(arriveBetweenViewTypeWithOpenClose);
        }
        MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType startEndTimeDetailsViewType = this.timeViewTypesProvider.getStartEndTimeDetailsViewType(common.getShowTime().getText(), showStartTime, showEndTime);
        if (startEndTimeDetailsViewType != null) {
            arrayList.add(startEndTimeDetailsViewType);
        }
        if (isStandard) {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateAsDayMonthDateYearViewType = this.timeViewTypesProvider.getDateAsDayMonthDateYearViewType(parkPass.getValidOn().getText(), startDateTime != null ? startDateTime.toLocalDate() : null);
            if (dateAsDayMonthDateYearViewType != null) {
                arrayList.add(dateAsDayMonthDateYearViewType);
            }
        } else {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateAsMonthDayYearViewType = this.timeViewTypesProvider.getDateAsMonthDayYearViewType(parkPass.getValidOn().getText(), getValidOnDateForNonStandard(startDateTime, returnStartDate));
            if (dateAsMonthDayYearViewType != null) {
                arrayList.add(dateAsMonthDayYearViewType);
            }
        }
        if (EntitlementDetailModelsKt.canCancel(guests)) {
            arrayList.add(new MADetailsIconCtaWithDescriptionDelegateAdapter.PassDetailsCtaWithDescriptionViewType(R.string.icon_close_button, common.getCancel()));
        }
        arrayList.add(new MADetailsPartyListDelegateAdapter.PassDetailsPartyListViewType(arrayList2, parkPass.getPartyHeader().getText() + " (" + arrayList2.size() + ")", true));
        if (experienceFacility != null && (description = experienceFacility.getDescription()) != null) {
            arrayList.add(new MADetailsFacilityDescriptionDelegateAdapter.PassDetailsFacilityDescriptionViewType(description));
        }
        MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
        int i3 = R.dimen.zero_dimen;
        return CollectionsKt.toList(ListExtensionsKt.intersperse(arrayList, new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i3, i3, i3, i3), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null)));
    }
}
