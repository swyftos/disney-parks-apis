package a30;

import android.content.Context;
import bp.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"La30/o;", "", "Landroid/content/Context;", "context", "Lb20/b;", "finderConfig", "<init>", "(Landroid/content/Context;Lb20/b;)V", "La30/n;", "a", "()La30/n;", "", "b", "()Z", "Landroid/content/Context;", "Lb20/b;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class o {
    private final Context context;
    private final b20.b finderConfig;
    public static final int $stable = 8;

    @Inject
    public o(Context context, b20.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "finderConfig");
        this.context = context;
        this.finderConfig = bVar;
    }

    public final n a() {
        int iH = x.h(this.context, "lastVersionInstalled", -1);
        if (iH == -1) {
            return n.INSTALL;
        }
        return iH < this.finderConfig.e() ? n.UPGRADE : n.NONE;
    }

    public final boolean b() {
        return (this.finderConfig.f() || a() == n.NONE) ? false : true;
    }
}
