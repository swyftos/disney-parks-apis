package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.R;
import java.text.SimpleDateFormat;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Singleton
public class OppTimeFormatterImpl implements OppTimeFormatter {
    private final Context context;
    private final x time;

    @Inject
    public OppTimeFormatterImpl(Context context, x xVar) {
        this.context = context;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public String formatDate(Long l, String str) {
        x xVar = this.time;
        return xVar.h(xVar.j(l.longValue()), str);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public long getDestinationTimeInMillis() {
        return this.time.i().getTime().getTime();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public x getDestinationTimeObj() {
        return this.time;
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public SimpleDateFormat getEnglishFullDateFormatterForDestination() {
        return OppTimeUtils.getEnglishFullDateFormatterForDestination(this.time);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public SimpleDateFormat getFullDateTimeFormatterForDestination() {
        return this.time.b("yyyy-MM-dd'T'HH:mm:ssZZZZZ");
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public SimpleDateFormat getShortTimeFormatterBasedOnSystemSettingsDestination() {
        return OppTimeUtils.getShortTimeFormatterBasedOnSystemSettingsDestination(this.context, this.time);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public SimpleDateFormat getShortTwentyFourHoursTimeFormatterForDestination() {
        return OppTimeUtils.getShortTwentyFourHoursTimeFormatterForDestination(this.time);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public String getTextNow() {
        return this.context.getString(R.string.opp_dine_text_now);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public SimpleDateFormat getUsShortTimeFormatterBasedOnSystemSettingsDestination() {
        return OppTimeUtils.getUsShortTimeFormatterBasedOnSystemSettingsDestination(this.context, this.time);
    }

    @Override // com.disney.wdpro.opp.dine.common.OppTimeFormatter
    public String formatDate(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        return x.g(str, simpleDateFormat, simpleDateFormat2);
    }
}
