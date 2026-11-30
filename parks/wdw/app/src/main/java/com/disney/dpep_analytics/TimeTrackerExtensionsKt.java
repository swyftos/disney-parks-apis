package com.disney.dpep_analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/analytics/t$c;", "toTeamName", "(Ljava/lang/String;)Lcom/disney/wdpro/analytics/t$c;", "Lcom/disney/wdpro/analytics/t$b;", "toSpinnerType", "(Ljava/lang/String;)Lcom/disney/wdpro/analytics/t$b;", "dpep_analytics_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TimeTrackerExtensionsKt {
    @NotNull
    public static final t.b toSpinnerType(@NotNull String str) {
        Enum r3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Enum[] enumArrValues = t.b.values();
        int length = enumArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r3 = null;
                break;
            }
            r3 = enumArrValues[i];
            if (StringsKt.equals(r3.name(), str, true)) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            return r3;
        }
        DpepAnalyticUtils.INSTANCE.getTaggedLog("Unknown spinner type: " + str + ", using PARTIAL");
        return t.b.PARTIAL;
    }

    @NotNull
    public static final t.c toTeamName(@NotNull String str) {
        Enum r3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Enum[] enumArrValues = t.c.values();
        int length = enumArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r3 = null;
                break;
            }
            r3 = enumArrValues[i];
            if (StringsKt.equals(r3.name(), str, true)) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            return r3;
        }
        DpepAnalyticUtils.INSTANCE.getTaggedLog("Unknown team name: " + str + ", using OTHER");
        return t.c.OTHER;
    }
}
