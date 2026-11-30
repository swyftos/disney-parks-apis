package com.disney.wdpro.ma.das.ui.booking.review_confirm;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmViewTypeFactory_Factory implements e<DasReviewConfirmViewTypeFactory> {
    private final j<Context> contextProvider;
    private final j<DasDisplayDateTimeFormatter> dateTimeFormatterProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;
    private final j<x> timeProvider;

    private DasReviewConfirmViewTypeFactory_Factory(j<Context> jVar, j<x> jVar2, j<DasDisplayDateTimeFormatter> jVar3, j<MagicAccessDynamicData<DasCMSDocument>> jVar4) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.dateTimeFormatterProvider = jVar3;
        this.dynamicDataProvider = jVar4;
    }

    public static DasReviewConfirmViewTypeFactory_Factory create(j<Context> jVar, j<x> jVar2, j<DasDisplayDateTimeFormatter> jVar3, j<MagicAccessDynamicData<DasCMSDocument>> jVar4) {
        return new DasReviewConfirmViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasReviewConfirmViewTypeFactory newInstance(Context context, x xVar, DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter, MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return new DasReviewConfirmViewTypeFactory(context, xVar, dasDisplayDateTimeFormatter, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasReviewConfirmViewTypeFactory m119get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get(), (DasDisplayDateTimeFormatter) this.dateTimeFormatterProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
