package com.disney.hkdlreservation.models;

import android.content.Intent;
import android.provider.CalendarContract;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCreateIntent", "Landroid/content/Intent;", "Lcom/disney/hkdlreservation/models/CreateCalendarModel;", "hkdl-reservation-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreateCalendarModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateCalendarModel.kt\ncom/disney/hkdlreservation/models/CreateCalendarModelKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,31:1\n216#2,2:32\n*S KotlinDebug\n*F\n+ 1 CreateCalendarModel.kt\ncom/disney/hkdlreservation/models/CreateCalendarModelKt\n*L\n27#1:32,2\n*E\n"})
public final class CreateCalendarModelKt {
    public static final Intent toCreateIntent(CreateCalendarModel createCalendarModel) {
        Intrinsics.checkNotNullParameter(createCalendarModel, "<this>");
        Intent data = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI);
        Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
        for (Map.Entry entry : MapsKt.mapOf(new Pair[]{TuplesKt.to("title", createCalendarModel.getTitle()), TuplesKt.to(ResortConfigurationModel.MB_DESC_KEY, createCalendarModel.getDescription()), TuplesKt.to("eventLocation", createCalendarModel.getLocation()), TuplesKt.to("beginTime", createCalendarModel.getStartDateInMills()), TuplesKt.to("endTime", createCalendarModel.getEndDateInMills())}).entrySet()) {
            data.putExtra((String) entry.getKey(), (Serializable) entry.getValue());
        }
        return data;
    }
}
