package fj;

import android.content.Context;
import android.telephony.TelephonyDisplayInfo;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001a"}, d2 = {"Lfj/a;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Lgj/e;", "buildInstantiable", "<init>", "(Landroid/content/Context;Lgj/e;)V", ResidentOffersDataFactory.EMPTY_STRING, "permission", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Landroid/content/Context;Ljava/lang/String;)Z", "Landroid/telephony/TelephonyDisplayInfo;", "telephonyDisplayInfo", "Lfj/d;", "b", "(Landroid/telephony/TelephonyDisplayInfo;)Lfj/d;", ResidentOffersDataFactory.EMPTY_STRING, "networkSubtype", "a", "(I)Lfj/d;", "d", "()Z", "Landroid/content/Context;", "Lgj/e;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final gj.e buildInstantiable;

    public a(Context context, gj.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "buildInstantiable");
        this.context = context;
        this.buildInstantiable = eVar;
    }

    private final boolean c(Context context, String str) {
        return context.getApplicationContext().checkCallingOrSelfPermission(str) == 0;
    }

    @NotNull
    public final d a(int networkSubtype) {
        if (networkSubtype == 20) {
            return d.MOBILE_5G;
        }
        switch (networkSubtype) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
                return d.MOBILE_2G;
            case 3:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
                return d.MOBILE_3G;
            case 13:
            case 15:
                return d.MOBILE_4G;
            default:
                return d.CONNECTIVITY_ERROR;
        }
    }

    @NotNull
    public final d b(TelephonyDisplayInfo telephonyDisplayInfo) {
        Intrinsics.checkNotNullParameter(telephonyDisplayInfo, "telephonyDisplayInfo");
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType != 1) {
            return (overrideNetworkType == 2 || overrideNetworkType == 3 || overrideNetworkType == 5) ? d.MOBILE_5G : a(telephonyDisplayInfo.getNetworkType());
        }
        return d.MOBILE_4G;
    }

    public final boolean d() {
        if (this.buildInstantiable.e(33)) {
            return c(this.context, "android.permission.READ_PHONE_STATE") || c(this.context, "android.permission.READ_BASIC_PHONE_STATE");
        }
        return this.buildInstantiable.e(24) ? c(this.context, "android.permission.READ_PHONE_STATE") : c(this.context, "android.permission.ACCESS_NETWORK_STATE");
    }

    public /* synthetic */ a(Context context, gj.e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new gj.e() : eVar);
    }
}
