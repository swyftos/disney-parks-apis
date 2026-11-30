package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.util.g;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsCommonContent;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsExtendedShowScheduleDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsFacilityDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsShowtimesDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info.MADetailsAccessibilityOtherInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MAFacilityFacetInfoProvider;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010 \u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\u0019H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010$J3\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\u0019H\u0002¢\u0006\u0004\b'\u0010\u001dJI\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\u0019H\u0002¢\u0006\u0004\b.\u0010/Ji\u00109\u001a\b\u0012\u0004\u0012\u0002080\f2\u0006\u00101\u001a\u0002002\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\f0\u00192\u0006\u00104\u001a\u0002032\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u001a\u00107\u001a\u0016\u0012\u0004\u0012\u000206\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u0019¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082D¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider;", "facilityFacetsInfoProvider", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider;Lcom/disney/wdpro/commons/x;)V", "", "title", "", "Lcom/disney/wdpro/facility/model/Schedule;", "schedules", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "getOperatingHours", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "mapShowtimesFromExtendedSchedule", "(Ljava/util/List;)Ljava/lang/String;", "nextShowtimeTitle", "showtimesTitle", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$PassDetailsShowtimesViewType;", "getShowtimes", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsShowtimesDelegateAdapter$PassDetailsShowtimesViewType;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facilityMap", "getThrilltype", "(Ljava/lang/String;Ljava/util/Map;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "anyHeightTitle", "mustBeHeightTitle", "getGuestsHeightView", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "description", "getGuestsAnyHeightView", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "heightDescription", "getGuestsMustBeHeightView", "getAges", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "accessibilityOtherInfoHeader", "accessibilityHeader", "warningHeader", "warningMessage", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewType;", "getAccessibilityInfo", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/accessibility_info/MADetailsAccessibilityOtherInfoDelegateAdapter$MADetailsAccessibilityOtherInfoViewType;", "Lcom/disney/wdpro/facility/model/Facility;", "experienceFacility", "facilityFacets", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "commonScreenContent", "facilitySchedule", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "facilityScheduleByScheduleType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getViewTypes", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MAFacilityFacetInfoProvider;", "Lcom/disney/wdpro/commons/x;", "", "MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES", "I", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMADetailsAccessibilitySectionViewTypesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADetailsAccessibilitySectionViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n1915#2,2:304\n1586#2:306\n1661#2,3:307\n*S KotlinDebug\n*F\n+ 1 MADetailsAccessibilitySectionViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider\n*L\n135#1:304,2\n165#1:306\n165#1:307,3\n*E\n"})
public final class MADetailsAccessibilitySectionViewTypesProvider {
    private final int MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES;

    @NotNull
    private final Context context;

    @NotNull
    private final MAFacilityFacetInfoProvider facilityFacetsInfoProvider;

    @NotNull
    private final x time;

    @Inject
    public MADetailsAccessibilitySectionViewTypesProvider(@NotNull Context context, @NotNull MAFacilityFacetInfoProvider mAFacilityFacetInfoProvider, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAFacilityFacetInfoProvider, "facilityFacetsInfoProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.context = context;
        this.facilityFacetsInfoProvider = mAFacilityFacetInfoProvider;
        this.time = xVar;
        this.MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES = 2;
    }

    private final MADetailsAccessibilityOtherInfoDelegateAdapter.MADetailsAccessibilityOtherInfoViewType getAccessibilityInfo(TextWithAccessibility accessibilityOtherInfoHeader, TextWithAccessibility accessibilityHeader, TextWithAccessibility warningHeader, TextWithAccessibility warningMessage, Map<String, ? extends List<FacilityFacet>> facilityMap) {
        return new MADetailsAccessibilityOtherInfoDelegateAdapter.MADetailsAccessibilityOtherInfoViewType(accessibilityOtherInfoHeader, accessibilityHeader, this.facilityFacetsInfoProvider.getAccessibilityInfo(facilityMap), this.facilityFacetsInfoProvider.hasHealthConcerns(facilityMap), warningHeader, warningMessage);
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getAges(String title, Map<String, ? extends List<FacilityFacet>> facilityMap) {
        String ageInfo = this.facilityFacetsInfoProvider.getAgeInfo(facilityMap);
        if (ageInfo == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(ageInfo, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_H3_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 17, spannableStringBuilderAppend2, null, null, 24, null);
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getGuestsAnyHeightView(String title, String description) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_G), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(description, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_H3_D), 0).append((CharSequence) "\n");
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 17, spannableStringBuilderAppend2, null, null, 24, null);
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getGuestsHeightView(String anyHeightTitle, String mustBeHeightTitle, Map<String, ? extends List<FacilityFacet>> facilityMap) {
        String heightInfo = this.facilityFacetsInfoProvider.getHeightInfo(facilityMap);
        if (heightInfo != null) {
            return Intrinsics.areEqual(heightInfo, MAFacilityFacetInfoProvider.ANY_HEIGHT) ? getGuestsAnyHeightView(anyHeightTitle, heightInfo) : getGuestsMustBeHeightView(mustBeHeightTitle, heightInfo);
        }
        return null;
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getGuestsMustBeHeightView(String title, String heightDescription) {
        int iIndexOf$default = StringsKt.indexOf$default(heightDescription, "(", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return null;
        }
        String strSubstring = heightDescription.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strReplace$default = StringsKt.replace$default(strSubstring, "in", "''", false, 4, (Object) null);
        String strSubstring2 = heightDescription.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_G), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(strReplace$default, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_H3_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 17, spannableStringBuilderAppend2, new SpannableStringBuilder().append(strSubstring2, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_C1_D), 0), null, 16, null);
    }

    /* JADX WARN: Type inference failed for: r13v7, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.time.LocalDateTime] */
    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getOperatingHours(String title, List<Schedule> schedules) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_G), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (Schedule schedule : schedules) {
            if (schedule != null) {
                DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
                String str = Instant.ofEpochMilli(schedule.getStartDate()).atZone(this.time.F().toZoneId()).toLocalDateTime().format(hourMinsAMPMPattern);
                String str2 = Instant.ofEpochMilli(schedule.getEndDate()).atZone(this.time.F().toZoneId()).toLocalDateTime().format(hourMinsAMPMPattern);
                spannableStringBuilder.append(spannableStringBuilder.length() > 0 ? "\n" + str + " - " + str2 : str + " - " + str2, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_H3_D), 0);
            }
        }
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 17, spannableStringBuilder, null, null, 24, null);
    }

    private final MADetailsShowtimesDelegateAdapter.PassDetailsShowtimesViewType getShowtimes(String nextShowtimeTitle, String showtimesTitle, List<Schedule> schedules) {
        String str;
        long time = x.v().getTime();
        ArrayList arrayList = new ArrayList();
        Schedule schedule = null;
        String str2 = null;
        for (Schedule schedule2 : schedules) {
            long startDate = schedule2.getStartDate();
            long endDate = schedule2.getEndDate();
            String strC = g.c(this.context, this.time, startDate);
            if (startDate == endDate) {
                arrayList.add(strC);
                str = "";
            } else {
                String strC2 = g.c(this.context, this.time, endDate);
                str = strC + g.g(this.context) + strC2;
                arrayList.add(str);
            }
            if (time < endDate && (schedule == null || startDate < schedule.getStartDate())) {
                str2 = startDate == endDate ? strC : str;
                schedule = schedule2;
            }
            time = time;
        }
        return new MADetailsShowtimesDelegateAdapter.PassDetailsShowtimesViewType(showtimesTitle, CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), nextShowtimeTitle, arrayList.size() < this.MIN_SIZE_TO_DISPLAY_NEXTSHOWTIMES ? null : str2);
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getThrilltype(String title, Map<String, ? extends List<FacilityFacet>> facilityMap) {
        String thrillInfo = this.facilityFacetsInfoProvider.getThrillInfo(facilityMap);
        if (thrillInfo == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_G), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(thrillInfo, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_H3_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 17, spannableStringBuilderAppend2, null, null, 24, null);
    }

    private final String mapShowtimesFromExtendedSchedule(List<Schedule> schedules) {
        if (schedules == null) {
            return "";
        }
        List<Schedule> list = schedules;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Schedule schedule : list) {
            long startDate = schedule.getStartDate();
            long endDate = schedule.getEndDate();
            String strC = g.c(this.context, this.time, startDate);
            if (startDate != endDate) {
                String strC2 = g.c(this.context, this.time, endDate);
                strC = strC + g.g(this.context) + strC2;
            }
            arrayList.add(strC);
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull Facility experienceFacility, @NotNull Map<String, ? extends List<FacilityFacet>> facilityFacets, @NotNull PassDetailsCommonContent commonScreenContent, @Nullable List<Schedule> facilitySchedule, @Nullable Map<Schedule.ScheduleType, ? extends List<Schedule>> facilityScheduleByScheduleType) {
        List<Schedule> list;
        Intrinsics.checkNotNullParameter(experienceFacility, "experienceFacility");
        Intrinsics.checkNotNullParameter(facilityFacets, "facilityFacets");
        Intrinsics.checkNotNullParameter(commonScreenContent, "commonScreenContent");
        ArrayList arrayList = new ArrayList();
        String text = "";
        if (facilitySchedule != null && !facilitySchedule.isEmpty()) {
            arrayList.add(getOperatingHours(commonScreenContent.getOperatingHours().getText(), facilitySchedule));
            text = commonScreenContent.getExtendedHoursLabel().getText();
        }
        if (facilityScheduleByScheduleType != null && (list = facilityScheduleByScheduleType.get(Schedule.ScheduleType.PERFORMANCE_TIME)) != null && !list.isEmpty()) {
            arrayList.add(getShowtimes(commonScreenContent.getNextShowTime().getText(), commonScreenContent.getShowtimes().getText(), list));
            text = commonScreenContent.getExtendedShowtimesLabel().getText();
        }
        String str = text;
        String strMapShowtimesFromExtendedSchedule = mapShowtimesFromExtendedSchedule(facilityScheduleByScheduleType != null ? facilityScheduleByScheduleType.get(Schedule.ScheduleType.EARLY_ENTRY) : null);
        String strMapShowtimesFromExtendedSchedule2 = mapShowtimesFromExtendedSchedule(facilityScheduleByScheduleType != null ? facilityScheduleByScheduleType.get(Schedule.ScheduleType.EVENING_ENTRY) : null);
        String strMapShowtimesFromExtendedSchedule3 = mapShowtimesFromExtendedSchedule(facilityScheduleByScheduleType != null ? facilityScheduleByScheduleType.get(Schedule.ScheduleType.SPECIAL_TICKETING_EVENT) : null);
        if (str.length() > 0 && (strMapShowtimesFromExtendedSchedule.length() > 0 || strMapShowtimesFromExtendedSchedule2.length() > 0 || strMapShowtimesFromExtendedSchedule3.length() > 0)) {
            arrayList.add(new MADetailsExtendedShowScheduleDelegateAdapter.PassDetailsExtendedShowScheduleViewType(str, commonScreenContent.getEarlyEntryLabel().getText(), strMapShowtimesFromExtendedSchedule, commonScreenContent.getExtendedEveningLabel().getText(), strMapShowtimesFromExtendedSchedule2, commonScreenContent.getSpecialTicketedEventLabel().getText(), strMapShowtimesFromExtendedSchedule3));
        }
        MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType thrilltype = getThrilltype(commonScreenContent.getThrillType().getText(), facilityFacets);
        if (thrilltype != null) {
            arrayList.add(thrilltype);
        }
        MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType guestsHeightView = getGuestsHeightView(commonScreenContent.getGuestsCanBe().getText(), commonScreenContent.getGuestsMustBe().getText(), facilityFacets);
        if (guestsHeightView != null) {
            arrayList.add(guestsHeightView);
        }
        MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType ages = getAges(commonScreenContent.getAges().getText(), facilityFacets);
        if (ages != null) {
            arrayList.add(ages);
        }
        arrayList.add(getAccessibilityInfo(commonScreenContent.getAccessibilityAndOtherInfoHeader(), commonScreenContent.getAccessibilityHeader(), commonScreenContent.getHealthWarningHeader(), commonScreenContent.getHealthWarningMessage(), facilityFacets));
        String description = experienceFacility.getDescription();
        if (description != null) {
            arrayList.add(new MADetailsFacilityDescriptionDelegateAdapter.PassDetailsFacilityDescriptionViewType(description));
        }
        return CollectionsKt.toList(arrayList);
    }
}
