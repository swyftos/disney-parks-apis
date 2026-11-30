package ep;

import android.content.Context;
import bp.l;
import bp.u;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import dp.g;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import js.f;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\rB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000f\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ/\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\n2\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000f\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001a"}, d2 = {"Lb30/q;", "", "Landroid/content/Context;", "context", "Ljs/f;", "dashboardRepository", "Lbp/l;", "glueTextUtil", "<init>", "(Landroid/content/Context;Ljs/f;Lbp/l;)V", "", "key", "", "a", "(I)Ljava/lang/String;", "", "formatArgs", "b", "(I[Ljava/lang/Object;)Ljava/lang/String;", "id", "c", "d", "Landroid/content/Context;", "Ljs/f;", "Lbp/l;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class q {
    private final Context context;
    private final f dashboardRepository;
    private final l glueTextUtil;
    public static final int $stable = 8;

    @Inject
    public q(Context context, f fVar, l lVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.context = context;
        this.dashboardRepository = fVar;
        this.glueTextUtil = lVar;
    }

    public final String a(int key) {
        String strB;
        DashboardConfiguration dashboardConfiguration;
        g gVarC = this.dashboardRepository.c();
        Map strings = (gVarC == null || (dashboardConfiguration = (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC)) == null) ? null : dashboardConfiguration.getStrings();
        String string = this.context.getString(key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return (strings == null || (strB = u.b(strings, string)) == null) ? "" : strB;
    }

    public final String b(int key, Object... formatArgs) {
        String strB;
        DashboardConfiguration dashboardConfiguration;
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        g gVarC = this.dashboardRepository.c();
        Map strings = (gVarC == null || (dashboardConfiguration = (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC)) == null) ? null : dashboardConfiguration.getStrings();
        String string = this.context.getString(key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (strings == null || (strB = u.b(strings, string)) == null) {
            strB = "";
        }
        if (formatArgs.length == 0) {
            return strB;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
        String str = String.format(strB, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String c(int id) {
        l lVar = this.glueTextUtil;
        String string = this.context.getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return lVar.c(string);
    }

    public final String d(int id, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        l lVar = this.glueTextUtil;
        String string = this.context.getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return lVar.g(string, new Object[]{formatArgs});
    }
}
