package com.disney.wdpro.ma.das.ui.detail.factory;

import com.disney.wdpro.ma.das.cms.dynamicdata.detail.DasDetailScreenContent;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetail;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityFacet;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasScheduleWindow;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\f\u0010\u0010\u001a\u00020\u000e*\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/factory/DasFacetRowsFactory;", _UrlKt.FRAGMENT_ENCODE_SET, "dateTimeFormatter", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "<init>", "(Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem$LabelValue;", "facilityDetail", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityDetail;", "content", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContent;", "formatHeight", _UrlKt.FRAGMENT_ENCODE_SET, "rawHeight", "formatTime", "Ljava/time/LocalDateTime;", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasFacetRowsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasFacetRowsFactory.kt\ncom/disney/wdpro/ma/das/ui/detail/factory/DasFacetRowsFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class DasFacetRowsFactory {

    @Deprecated
    @NotNull
    public static final String AGE = "age";

    @Deprecated
    @NotNull
    public static final String HEIGHT = "height";

    @Deprecated
    @NotNull
    public static final String THRILL_FACTOR = "thrillFactor";

    @NotNull
    private final DasDisplayDateTimeFormatter dateTimeFormatter;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Regex HEIGHT_UNIT_REGEX = new Regex("\\bin\\b");

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/factory/DasFacetRowsFactory$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "THRILL_FACTOR", _UrlKt.FRAGMENT_ENCODE_SET, "HEIGHT", "AGE", "HEIGHT_UNIT_REGEX", "Lkotlin/text/Regex;", "getHEIGHT_UNIT_REGEX", "()Lkotlin/text/Regex;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Regex getHEIGHT_UNIT_REGEX() {
            return DasFacetRowsFactory.HEIGHT_UNIT_REGEX;
        }

        private Companion() {
        }
    }

    @Inject
    public DasFacetRowsFactory(@NotNull DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        Intrinsics.checkNotNullParameter(dasDisplayDateTimeFormatter, "dateTimeFormatter");
        this.dateTimeFormatter = dasDisplayDateTimeFormatter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$1(DasFacetRowsFactory dasFacetRowsFactory, DasScheduleWindow dasScheduleWindow) {
        Intrinsics.checkNotNullParameter(dasScheduleWindow, "it");
        return dasFacetRowsFactory.formatTime(dasScheduleWindow.getStart()) + " - " + dasFacetRowsFactory.formatTime(dasScheduleWindow.getEnd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$3$0(DasFacilityFacet dasFacilityFacet) {
        Intrinsics.checkNotNullParameter(dasFacilityFacet, "it");
        return dasFacilityFacet.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence build$lambda$6$0(DasFacilityFacet dasFacilityFacet) {
        Intrinsics.checkNotNullParameter(dasFacilityFacet, "it");
        return dasFacilityFacet.getValue();
    }

    private final String formatHeight(String rawHeight) {
        int iIndexOf$default = StringsKt.indexOf$default(rawHeight, "(", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return StringsKt.trim(rawHeight).toString();
        }
        String strSubstring = rawHeight.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim(HEIGHT_UNIT_REGEX.replace(strSubstring, "\"")).toString();
        String strSubstring2 = rawHeight.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return string + " " + StringsKt.trim(strSubstring2).toString();
    }

    private final String formatTime(LocalDateTime localDateTime) {
        return this.dateTimeFormatter.formatTime(localDateTime);
    }

    @NotNull
    public final List<DasDetailItem.LabelValue> build(@NotNull DasFacilityDetail facilityDetail, @NotNull DasDetailScreenContent content) {
        DasFacilityFacet dasFacilityFacet;
        Intrinsics.checkNotNullParameter(facilityDetail, "facilityDetail");
        Intrinsics.checkNotNullParameter(content, "content");
        ArrayList arrayList = new ArrayList();
        List operatingHours = facilityDetail.getOperatingHours();
        if (operatingHours.isEmpty()) {
            operatingHours = null;
        }
        String strJoinToString$default = operatingHours != null ? CollectionsKt.joinToString$default(operatingHours, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.das.ui.detail.factory.a
            public final Object invoke(Object obj) {
                return DasFacetRowsFactory.build$lambda$1(this.a, (DasScheduleWindow) obj);
            }
        }, 30, (Object) null) : null;
        if (strJoinToString$default != null && !StringsKt.isBlank(content.getOperatingHoursTitle())) {
            arrayList.add(new DasDetailItem.LabelValue(content.getOperatingHoursTitle(), strJoinToString$default, null, false, 12, null));
        }
        List list = (List) facilityDetail.getFacets().get(THRILL_FACTOR);
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null && !StringsKt.isBlank(content.getThrillTypeTitle())) {
                arrayList.add(new DasDetailItem.LabelValue(content.getThrillTypeTitle(), CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.das.ui.detail.factory.b
                    public final Object invoke(Object obj) {
                        return DasFacetRowsFactory.build$lambda$3$0((DasFacilityFacet) obj);
                    }
                }, 31, (Object) null), DasDetailItem.LabelValue.ValueStyle.COMPACT, true));
            }
        }
        List list2 = (List) facilityDetail.getFacets().get(HEIGHT);
        if (list2 != null && (dasFacilityFacet = (DasFacilityFacet) CollectionsKt.firstOrNull(list2)) != null && !StringsKt.isBlank(content.getHeightTitle())) {
            arrayList.add(new DasDetailItem.LabelValue(content.getHeightTitle(), formatHeight(dasFacilityFacet.getValue()), null, false, 12, null));
        }
        List list3 = (List) facilityDetail.getFacets().get(AGE);
        if (list3 != null) {
            List list4 = list3.isEmpty() ? null : list3;
            if (list4 != null && !StringsKt.isBlank(content.getAgesTitle())) {
                arrayList.add(new DasDetailItem.LabelValue(content.getAgesTitle(), CollectionsKt.joinToString$default(list4, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.das.ui.detail.factory.c
                    public final Object invoke(Object obj) {
                        return DasFacetRowsFactory.build$lambda$6$0((DasFacilityFacet) obj);
                    }
                }, 31, (Object) null), null, false, 12, null));
            }
        }
        return arrayList;
    }
}
