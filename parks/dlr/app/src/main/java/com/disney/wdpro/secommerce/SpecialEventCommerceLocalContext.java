package com.disney.wdpro.secommerce;

import android.content.Context;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicket;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventsResponse;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesConsts;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Instrumented
public class SpecialEventCommerceLocalContext {
    private Context context;
    DscribeResponse dscribeResponse;
    private Gson gson;
    private SpecialEventTicket specialEventTicket;
    private SpecialEventsResponse specialEventsResponse;

    public SpecialEventCommerceLocalContext(Context context, Gson gson) {
        this.context = context;
        this.gson = gson;
    }

    private void convertResponse(Object obj) {
        if (obj instanceof SpecialEventsResponse) {
            this.specialEventsResponse = (SpecialEventsResponse) obj;
        } else if (obj instanceof SpecialEventTicket) {
            this.specialEventTicket = (SpecialEventTicket) obj;
        } else if (obj instanceof DscribeResponse) {
            this.dscribeResponse = (DscribeResponse) obj;
        }
    }

    private Reader readFile(Context context, int i) {
        return new InputStreamReader(context.getResources().openRawResource(i), Charset.forName(TicketSalesConsts.UTF_8));
    }

    public Context getContext() {
        return this.context;
    }

    public DscribeResponse getDscribeResponse() {
        return this.dscribeResponse;
    }

    public SpecialEventTicket getSpecialEventTicket() {
        return this.specialEventTicket;
    }

    public SpecialEventsResponse getSpecialEventsResponse() {
        return this.specialEventsResponse;
    }

    public void loadMockData(int i, Class cls) {
        Gson gson = this.gson;
        Reader file = readFile(this.context, i);
        convertResponse(gson == null ? gson.fromJson(file, cls) : GsonInstrumentation.fromJson(gson, file, cls));
    }
}
