package aj0;

import android.content.Context;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 \u00102\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0013\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0015\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0014\u0010\u0016\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\fR\u0014\u0010\u0018\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\f¨\u0006\u0019"}, d2 = {"Laj0/e;", "Laj0/d;", "Laj0/g;", "Laj0/h;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "c", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "appName", "getDeviceId", "deviceId", "d", "osName", "e", "osVersion", "a", "deviceType", "clientVersion", "getCapabilitiesVersion", Auth.CAPABILITIES_KEY, "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements d, g, h {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final /* synthetic */ a a;
    private final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String appName;

    /* JADX INFO: renamed from: aj0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Laj0/e$a;", "Lqh0/h;", "Laj0/e;", "Landroid/content/Context;", "<init>", "()V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends kn0.h<e, Context> {

        /* JADX INFO: renamed from: aj0.e$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0002a extends FunctionReferenceImpl implements Function1<Context, e> {
            public static final C0002a a = new C0002a();

            C0002a() {
                super(1, e.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final e invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "p0");
                return new e(context);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C0002a.a, null, null, 6, null);
        }
    }

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = a.INSTANCE.h(context);
        this.b = f.a;
        this.appName = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    @Override // aj0.c
    public String a() {
        return this.a.a();
    }

    @Override // aj0.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getAppName() {
        return this.appName;
    }

    @Override // aj0.g
    public String c() {
        return this.b.c();
    }

    @Override // aj0.c
    public String d() {
        return this.a.d();
    }

    @Override // aj0.c
    public String e() {
        return this.a.e();
    }

    @Override // aj0.g
    public String getCapabilitiesVersion() {
        return this.b.getCapabilitiesVersion();
    }

    @Override // aj0.d
    public String getDeviceId() {
        return this.a.getDeviceId();
    }
}
