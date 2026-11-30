package com.disney.hkdlreservation.plugin;

import com.disney.hkdlreservation.models.CreateCalendarModel;
import com.disney.hkdlreservation.models.CreateCalendarModelKt;
import com.disney.wdpro.support.activities.d;
import com.squareup.moshi.kotlin.reflect.a;
import com.squareup.moshi.q;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"registerCreateCalendarCommand", "", "Lcom/disney/hkdlreservation/plugin/ReservationHybridPlugin;", "hkdl-reservation-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ReservationHybridPluginExtensionKt {
    public static final void registerCreateCalendarCommand(final ReservationHybridPlugin reservationHybridPlugin) {
        Intrinsics.checkNotNullParameter(reservationHybridPlugin, "<this>");
        Map<String, CallbackHandler> webMessageHandlers = reservationHybridPlugin.getWebMessageHandlers();
        Intrinsics.checkNotNullExpressionValue(webMessageHandlers, "getWebMessageHandlers(...)");
        webMessageHandlers.put("createCalendarEvent", new CallbackHandler<String>() { // from class: com.disney.hkdlreservation.plugin.ReservationHybridPluginExtensionKt.registerCreateCalendarCommand.1
            public void onMessage(String commandName, String data) {
                d dVar;
                if (data != null) {
                    try {
                        CreateCalendarModel createCalendarModel = (CreateCalendarModel) new q.b().a(new a()).e().c(CreateCalendarModel.class).fromJson(data);
                        if (createCalendarModel == null || (dVar = reservationHybridPlugin.myActivity) == null) {
                            return;
                        }
                        dVar.startActivity(CreateCalendarModelKt.toCreateIntent(createCalendarModel));
                    } catch (Throwable th) {
                        System.out.println((Object) ("Error create an calendar event " + th));
                    }
                }
            }
        });
    }
}
