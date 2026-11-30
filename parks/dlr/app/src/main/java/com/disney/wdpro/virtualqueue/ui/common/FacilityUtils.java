package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u00020\n*\u00020\n¢\u0006\u0004\b'\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\"\u0010+\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lyn/l;", "facilityRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lyn/l;)V", "", "dateString", "Ljava/text/SimpleDateFormat;", "dateStringFormat", "formatTimeForDisplay", "(Ljava/lang/String;Ljava/text/SimpleDateFormat;)Ljava/lang/String;", "", "facilityIdsList", "Lcom/disney/wdpro/facility/model/Facility;", "getFacilities", "(Ljava/util/List;)Ljava/util/List;", "facilityId", "getFacility", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "facilities", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityType", "getFacilitiesByFacilityType", "(Ljava/util/List;Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/util/List;", "time", "formatDisplayableTime", "(Ljava/lang/String;)Ljava/lang/String;", "", "dateLong", "convertDateLongToScheduleTime", "(J)Ljava/lang/String;", "Ljava/util/TimeZone;", "getTimezone", "()Ljava/util/TimeZone;", "toCamelCase", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "Lyn/l;", "displayTimeFormat", "Ljava/text/SimpleDateFormat;", "getDisplayTimeFormat", "()Ljava/text/SimpleDateFormat;", "setDisplayTimeFormat", "(Ljava/text/SimpleDateFormat;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityUtils.kt\ncom/disney/wdpro/virtualqueue/ui/common/FacilityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n774#2:78\n865#2,2:79\n1#3:81\n*S KotlinDebug\n*F\n+ 1 FacilityUtils.kt\ncom/disney/wdpro/virtualqueue/ui/common/FacilityUtils\n*L\n37#1:78\n37#1:79,2\n*E\n"})
public class FacilityUtils {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private SimpleDateFormat displayTimeFormat;

    @NotNull
    private final yn.l facilityRepository;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public FacilityUtils(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar, @NotNull yn.l lVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.context = context;
        this.parkAppConfiguration = nVar;
        this.facilityRepository = lVar;
        this.displayTimeFormat = new SimpleDateFormat(context.getResources().getString(R.string.format_12_hours));
    }

    private final String formatTimeForDisplay(String dateString, SimpleDateFormat dateStringFormat) {
        this.displayTimeFormat.setTimeZone(getTimezone());
        dateStringFormat.setTimeZone(getTimezone());
        String strG = x.g(dateString, dateStringFormat, this.displayTimeFormat);
        if (Intrinsics.areEqual(strG, dateString)) {
            return "";
        }
        Intrinsics.checkNotNull(strG);
        return StringsKt.replace$default(strG, " ", TicketsAndPassesAccessibilityUtil.STRING_SPACE, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toCamelCase$lambda$0(String str) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(str, "it");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @NotNull
    public final String convertDateLongToScheduleTime(long dateLong) {
        Date date = new Date(dateLong);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.context.getResources().getString(R.string.format_date_string), Locale.getDefault());
        simpleDateFormat.setTimeZone(getTimezone());
        String string = date.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return formatTimeForDisplay(string, simpleDateFormat);
    }

    @NotNull
    public final String formatDisplayableTime(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String timeForDisplay = formatTimeForDisplay(time, new SimpleDateFormat(this.context.getResources().getString(R.string.format_join_window_queue_time), Locale.getDefault()));
        return StringsKt.isBlank(timeForDisplay) ? time : timeForDisplay;
    }

    @NotNull
    public final SimpleDateFormat getDisplayTimeFormat() {
        return this.displayTimeFormat;
    }

    @NotNull
    public final List<Facility> getFacilities(@NotNull List<String> facilityIdsList) {
        Intrinsics.checkNotNullParameter(facilityIdsList, "facilityIdsList");
        if (facilityIdsList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Facility> listM = this.facilityRepository.m(CollectionsKt.filterNotNull(facilityIdsList));
        Intrinsics.checkNotNull(listM);
        return listM;
    }

    @NotNull
    public final List<Facility> getFacilitiesByFacilityType(@NotNull List<? extends Facility> facilities, @NotNull Facility.FacilityDataType facilityType) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        ArrayList arrayList = new ArrayList();
        for (Object obj : facilities) {
            if (((Facility) obj).getType() == facilityType) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final Facility getFacility(@Nullable String facilityId) {
        if (facilityId == null || StringsKt.isBlank(facilityId)) {
            return null;
        }
        return this.facilityRepository.findWithId(facilityId);
    }

    @NotNull
    public final TimeZone getTimezone() {
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.WDW)) {
            TimeZone timeZone = TimeZone.getTimeZone("America/New_York");
            Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
            return timeZone;
        }
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            TimeZone timeZone2 = TimeZone.getTimeZone("America/Los_Angeles");
            Intrinsics.checkNotNullExpressionValue(timeZone2, "getTimeZone(...)");
            return timeZone2;
        }
        TimeZone timeZone3 = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(timeZone3, "getDefault(...)");
        return timeZone3;
    }

    public final void setDisplayTimeFormat(@NotNull SimpleDateFormat simpleDateFormat) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "<set-?>");
        this.displayTimeFormat = simpleDateFormat;
    }

    @NotNull
    public final String toCamelCase(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trimEnd(CollectionsKt.joinToString$default(StringsKt.split$default(lowerCase, new String[]{" "}, false, 0, 6, (Object) null), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.virtualqueue.ui.common.e
            public final Object invoke(Object obj) {
                return FacilityUtils.toCamelCase$lambda$0((String) obj);
            }
        }, 30, (Object) null)).toString();
    }
}
