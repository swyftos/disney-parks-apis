package kl;

import com.couchbase.lite.internal.core.C4Constants;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {C4Constants.LogDomain.DEFAULT, "targetZone", "Ljava/util/Date;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class d {
    public static final Date a(String str, String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "targetZone");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Date.from(ZonedDateTime.parse(str, DateTimeFormatter.ISO_ZONED_DATE_TIME).withZoneSameInstant(ZoneId.of(str2)).toInstant()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Date) obj;
    }

    public static /* synthetic */ Date b(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "Asia/Hong_Kong";
        }
        return a(str, str2);
    }
}
