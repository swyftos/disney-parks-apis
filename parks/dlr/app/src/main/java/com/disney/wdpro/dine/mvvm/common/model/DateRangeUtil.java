package com.disney.wdpro.dine.mvvm.common.model;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n70.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Ljava/util/Date;", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "", "Ln70/e;", "toDateRange", "(Ljava/util/Collection;Lcom/disney/wdpro/commons/x;)Ljava/util/List;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "DateRangeUtil")
@SourceDebugExtension({"SMAP\nDateListExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateListExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DateRangeUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1924#2,3:47\n*S KotlinDebug\n*F\n+ 1 DateListExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DateRangeUtil\n*L\n23#1:47,3\n*E\n"})
public final class DateRangeUtil {
    @NotNull
    public static final List<e> toDateRange(@NotNull Collection<? extends Date> collection, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        if (collection.isEmpty()) {
            return new ArrayList();
        }
        List listSorted = CollectionsKt.sorted(collection);
        int lastIndex = CollectionsKt.getLastIndex(listSorted);
        ArrayList arrayList = new ArrayList();
        Calendar calendarConvertToCalendar = null;
        int i = 0;
        Calendar calendar = null;
        for (Object obj : listSorted) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Date date = (Date) obj;
            boolean z = i == lastIndex;
            if (i == 0) {
                calendarConvertToCalendar = TimeExtensionsUtil.convertToCalendar(xVar, date);
                if (z) {
                    arrayList.add(new e(calendarConvertToCalendar, calendarConvertToCalendar));
                }
                calendar = calendarConvertToCalendar;
            } else {
                Calendar calendarConvertToCalendar2 = TimeExtensionsUtil.convertToCalendar(xVar, date);
                if (!TimeExtensionsUtil.areContiguous(xVar, calendarConvertToCalendar, calendarConvertToCalendar2)) {
                    arrayList.add(new e(calendar, calendarConvertToCalendar));
                    if (z) {
                        arrayList.add(new e(calendarConvertToCalendar2, calendarConvertToCalendar2));
                    }
                    calendar = calendarConvertToCalendar2;
                } else if (z) {
                    arrayList.add(new e(calendar, calendarConvertToCalendar2));
                }
                calendarConvertToCalendar = calendarConvertToCalendar2;
            }
            i = i2;
        }
        return arrayList;
    }
}
