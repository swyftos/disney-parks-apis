package dk0;

import android.content.Context;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \u00192\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u000bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\fR\u0014\u0010\u0012\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0014\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0016\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u0018\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\f¨\u0006\u001a"}, d2 = {"Ldk0/f;", "Ldk0/d;", "Ldk0/h;", "Ldk0/i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "c", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "appName", "getDeviceId", "deviceId", "osName", "getOsVersion", "osVersion", "getDeviceType", "deviceType", "b", "clientVersion", "getCapabilitiesVersion", Auth.CAPABILITIES_KEY, "d", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f implements d, h, i {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final /* synthetic */ a a;
    private final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String appName;

    /* JADX INFO: renamed from: dk0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ldk0/f$a;", "Lsi0/h;", "Ldk0/f;", "Landroid/content/Context;", "<init>", "()V", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends oo0.h<f, Context> {

        /* JADX INFO: renamed from: dk0.f$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0028a extends FunctionReferenceImpl implements Function1<Context, f> {
            public static final C0028a l = new C0028a();

            C0028a() {
                super(1, f.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final f invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "p0");
                return new f(context);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C0028a.l, null, null, 6, null);
        }
    }

    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = a.INSTANCE.j(context);
        this.b = g.a;
        this.appName = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    @Override // dk0.i
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getAppName() {
        return this.appName;
    }

    @Override // dk0.h
    @NotNull
    public String b() {
        return this.b.b();
    }

    @Override // dk0.c
    @NotNull
    public String c() {
        return this.a.c();
    }

    @Override // dk0.h
    @NotNull
    public String getCapabilitiesVersion() {
        return this.b.getCapabilitiesVersion();
    }

    @Override // dk0.d
    @NotNull
    public String getDeviceId() {
        return this.a.getDeviceId();
    }

    @Override // dk0.c
    @NotNull
    public String getDeviceType() {
        return this.a.getDeviceType();
    }

    @Override // dk0.c
    @NotNull
    public String getOsVersion() {
        return this.a.getOsVersion();
    }
}
