package p000;

import com.assaabloy.mobilekeys.api.tsm.Environment;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖϖχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0007\b\u0016¢\u0006\u0002\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/http/SeosTsmHttpClient;", "Lcom/assaabloy/mobilekeys/api/internal/http/HttpClientImpl;", "pinning", "Lcom/assaabloy/mobilekeys/api/tsm/Environment;", "(Lcom/assaabloy/mobilekeys/api/tsm/Environment;)V", "()V", "connectTimeout", "", "readTimeout", "writeTimeout", "(III)V", "logger", "Lorg/slf4j/Logger;", "Companion", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0600 extends C0586 {

    /* JADX INFO: renamed from: п043Fпп043F043F043F, reason: contains not printable characters */
    public static final String f2713043F043F043F043F = C0441.m1557040F040F040F040F("uke7;=7\u0004]Z[Q9\tI\nAT\u000f`\rgkn\tN\u0010vMO\u000b\u0003pdo\u0011h\u0015o\u0017s\u001b|y\u0014\u0005\u0013%\u0005\u0005q", (char) (C0420.m1522046D046D() ^ 831682838), (char) (C0420.m1522046D046D() ^ 831682836), (char) (C0420.m1522046D046D() ^ 831682820));

    /* JADX INFO: renamed from: пп043Fп043F043F043F, reason: contains not printable characters */
    public static final C0601 f2714043F043F043F043F = new C0601(null);

    /* JADX INFO: renamed from: п043F043Fп043F043F043F, reason: contains not printable characters */
    private final Logger f2715043F043F043F043F043F;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖϖχχχ$ϖχϖϖχχχ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/http/SeosTsmHttpClient$Companion;", "", "()V", "SEOS_TSM_PUBLIC_KEY", "", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public static final class C0601 {
        private C0601() {
        }

        public /* synthetic */ C0601(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C0600() {
        super(C0102.f445041204120412, 0, 0, 0, false, 30, null);
        Logger logger = LoggerFactory.getLogger((Class<?>) C0600.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2715043F043F043F043F043F = logger;
    }

    public C0600(int i, int i2, int i3) {
        super(C0102.f445041204120412, i, i2, i3, false);
        Logger logger = LoggerFactory.getLogger((Class<?>) C0600.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2715043F043F043F043F043F = logger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0600(Environment environment) {
        super(CollectionsKt.listOf(environment), 0, 0, 0, false, 30, null);
        Intrinsics.checkParameterIsNotNull(environment, C0441.m1559040F040F040F("\u000f\t\u000b\f\u0004\n\u007f", (char) (C0420.m1522046D046D() ^ 831682913), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        Logger logger = LoggerFactory.getLogger((Class<?>) C0600.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2715043F043F043F043F043F = logger;
        new Object[]{environment.displayName(), environment.url(), environment.publicKey()};
    }
}
