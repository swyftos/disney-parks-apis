package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/DataSourceUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "parseDate", "Ljava/util/Date;", "dateStr", C4Constants.LogDomain.DEFAULT, "formatDateAsServerStandard", MethodChannelParams.DATE, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DataSourceUtils {
    public static final int $stable = 0;

    @Inject
    public DataSourceUtils() {
    }

    public final String formatDateAsServerStandard(Date date) {
        Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS+00:00").format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Date parseDate(String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX").parse(dateStr);
        } catch (Exception unused) {
            return null;
        }
    }
}
