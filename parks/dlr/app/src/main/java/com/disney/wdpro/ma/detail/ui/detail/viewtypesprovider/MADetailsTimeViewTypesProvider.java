package com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0014J\u0016\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0018\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00182\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;", "", "context", "Landroid/content/Context;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getStartEndTimeDetailsViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "title", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "getDateWithTimeViewType", "date", "getDateAsMonthDayYearViewType", "Ljava/time/LocalDate;", "getDateAsDayMonthDateYearViewType", "getTimeViewType", "getDisplayTitle", "Landroid/text/SpannableStringBuilder;", "kotlin.jvm.PlatformType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsTimeViewTypesProvider {

    @NotNull
    private final Context context;

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public MADetailsTimeViewTypesProvider(@NotNull Context context, @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.context = context;
        this.dynamicData = magicAccessDynamicData;
    }

    private final SpannableStringBuilder getDisplayTitle(String title) {
        return new SpannableStringBuilder().append(title, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_C2_D), 0);
    }

    @Nullable
    public final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getDateAsDayMonthDateYearViewType(@NotNull String title, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (date == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(date.format(DateTimeFormatterPatterns.INSTANCE.getLongDatePattern()), new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        SpannableStringBuilder displayTitle = getDisplayTitle(title);
        Intrinsics.checkNotNullExpressionValue(displayTitle, "getDisplayTitle(...)");
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(displayTitle, 8388611, spannableStringBuilderAppend, null, null, 24, null);
    }

    @Nullable
    public final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getDateAsMonthDayYearViewType(@NotNull String title, @Nullable LocalDate date) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (date == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(date.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearPattern()), new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        SpannableStringBuilder displayTitle = getDisplayTitle(title);
        Intrinsics.checkNotNullExpressionValue(displayTitle, "getDisplayTitle(...)");
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(displayTitle, 8388611, spannableStringBuilderAppend, null, null, 24, null);
    }

    @NotNull
    public final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getDateWithTimeViewType(@NotNull String title, @NotNull LocalDateTime date) {
        String timeSeparatorAt;
        MADetailCMSCommon common;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(date, "date");
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = date.format(dateTimeFormatterPatterns.getMonthDayYearPattern());
        String str2 = date.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        if (mADetailCMSDocument == null || (common = mADetailCMSDocument.getCommon()) == null || (timeSeparatorAt = common.getTimeSeparatorAt()) == null) {
            timeSeparatorAt = "at";
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(str + " " + timeSeparatorAt + " " + str2, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder displayTitle = getDisplayTitle(title);
        Intrinsics.checkNotNullExpressionValue(displayTitle, "getDisplayTitle(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(displayTitle, 8388611, spannableStringBuilderAppend, null, null, 24, null);
    }

    @Nullable
    public final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getStartEndTimeDetailsViewType(@NotNull String title, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        String timeSeparatorTo;
        MADetailCMSCommon common;
        Intrinsics.checkNotNullParameter(title, "title");
        if (startDateTime == null || endDateTime == null) {
            return null;
        }
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = startDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        String str2 = endDateTime.format(dateTimeFormatterPatterns.getHourMinsAMPMPattern());
        Intrinsics.checkNotNull(str);
        String strTakeLast = StringsKt.takeLast(str, 2);
        String strSubstringBefore$default = StringsKt.substringBefore$default(str, strTakeLast, (String) null, 2, (Object) null);
        Intrinsics.checkNotNull(str2);
        String strTakeLast2 = StringsKt.takeLast(str2, 2);
        String strSubstringBefore$default2 = StringsKt.substringBefore$default(str2, strTakeLast2, (String) null, 2, (Object) null);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(strSubstringBefore$default, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0).append(strTakeLast, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_B2_D), 0).append(" - ", new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0).append(strSubstringBefore$default2, new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0).append(strTakeLast2, new TextAppearanceSpan(this.context, R.style.TWDCFont_Light_B2_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        if (mADetailCMSDocument == null || (common = mADetailCMSDocument.getCommon()) == null || (timeSeparatorTo = common.getTimeSeparatorTo()) == null) {
            timeSeparatorTo = "to";
        }
        String str3 = title + " " + strSubstringBefore$default + " " + strTakeLast + " " + timeSeparatorTo + " " + strSubstringBefore$default2 + " " + strTakeLast2;
        SpannableStringBuilder displayTitle = getDisplayTitle(title);
        Intrinsics.checkNotNullExpressionValue(displayTitle, "getDisplayTitle(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(displayTitle, 8388611, spannableStringBuilderAppend, null, str3, 8, null);
    }

    @NotNull
    public final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getTimeViewType(@NotNull String title, @NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(date, "date");
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(date.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern()), new TextAppearanceSpan(this.context, R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder displayTitle = getDisplayTitle(title);
        Intrinsics.checkNotNullExpressionValue(displayTitle, "getDisplayTitle(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(displayTitle, 8388611, spannableStringBuilderAppend, null, null, 24, null);
    }
}
