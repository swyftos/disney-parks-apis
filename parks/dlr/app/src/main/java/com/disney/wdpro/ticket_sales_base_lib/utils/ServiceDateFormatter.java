package com.disney.wdpro.ticket_sales_base_lib.utils;

import com.disney.wdpro.commons.x;
import com.google.common.base.s;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ServiceDateFormatter {
    private final x serviceTime;

    public ServiceDateFormatter(x xVar) {
        this.serviceTime = (x) s.t(xVar, "serviceTime == null");
    }

    public String getServiceDateStringForServiceRequest(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormatY = this.serviceTime.y();
        simpleDateFormatY.setTimeZone(calendar.getTimeZone());
        return simpleDateFormatY.format(calendar.getTime());
    }

    public String getZuluDateStringForServiceRequest(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormatG = this.serviceTime.G();
        simpleDateFormatG.setTimeZone(calendar.getTimeZone());
        return simpleDateFormatG.format(calendar.getTime());
    }
}
