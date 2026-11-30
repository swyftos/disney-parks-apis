package v00;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.mmdp.manage.ptr.MmdpManagePullToRefresh;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/commons/x;", "Ljava/text/SimpleDateFormat;", "b", "(Lcom/disney/wdpro/commons/x;)Ljava/text/SimpleDateFormat;", "", "a", "(Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final String a(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b("yyyy-MM-dd'T'HH:mm:ss'GMT'Z");
        if (simpleDateFormatB != null) {
            return simpleDateFormatB.format(xVar.h().getTime());
        }
        return null;
    }

    public static final SimpleDateFormat b(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        SimpleDateFormat simpleDateFormatB = xVar.b(MmdpManagePullToRefresh.PULL_TO_REFRESH_FORMAT);
        Intrinsics.checkNotNullExpressionValue(simpleDateFormatB, "createFormatter(...)");
        return simpleDateFormatB;
    }
}
