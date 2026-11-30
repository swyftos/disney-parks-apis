package sa;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p003qa.NetworkState;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lsa/n;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "Lwa/b;", "taskExecutor", "Lsa/h;", ResidentOffersDataFactory.EMPTY_STRING, "batteryChargingTracker", "Lsa/c;", "batteryNotLowTracker", "Lqa/e;", "networkStateTracker", "storageNotLowTracker", "<init>", "(Landroid/content/Context;Lwa/b;Lsa/h;Lsa/c;Lsa/h;Lsa/h;)V", "a", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Lsa/h;", "()Lsa/h;", "Lsa/c;", "()Lsa/c;", "d", "e", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final h<Boolean> batteryChargingTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c batteryNotLowTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final h<NetworkState> networkStateTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final h<Boolean> storageNotLowTracker;

    @JvmOverloads
    public n(@NotNull Context context, @NotNull wa.b bVar, @NotNull h<Boolean> hVar, @NotNull c cVar, @NotNull h<NetworkState> hVar2, @NotNull h<Boolean> hVar3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "taskExecutor");
        Intrinsics.checkNotNullParameter(hVar, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(cVar, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(hVar2, "networkStateTracker");
        Intrinsics.checkNotNullParameter(hVar3, "storageNotLowTracker");
        this.context = context;
        this.batteryChargingTracker = hVar;
        this.batteryNotLowTracker = cVar;
        this.networkStateTracker = hVar2;
        this.storageNotLowTracker = hVar3;
    }

    @NotNull
    public final h<Boolean> a() {
        return this.batteryChargingTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getBatteryNotLowTracker() {
        return this.batteryNotLowTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final h<NetworkState> d() {
        return this.networkStateTracker;
    }

    @NotNull
    public final h<Boolean> e() {
        return this.storageNotLowTracker;
    }

    public /* synthetic */ n(Context context, wa.b bVar, h hVar, c cVar, h hVar2, h hVar3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        h aVar;
        c cVar2;
        h hVarA;
        h lVar;
        if ((i & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            aVar = new a(applicationContext, bVar);
        } else {
            aVar = hVar;
        }
        if ((i & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            cVar2 = new c(applicationContext2, bVar);
        } else {
            cVar2 = cVar;
        }
        if ((i & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "context.applicationContext");
            hVarA = k.a(applicationContext3, bVar);
        } else {
            hVarA = hVar2;
        }
        if ((i & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "context.applicationContext");
            lVar = new l(applicationContext4, bVar);
        } else {
            lVar = hVar3;
        }
        this(context, bVar, aVar, cVar2, hVarA, lVar);
    }
}
