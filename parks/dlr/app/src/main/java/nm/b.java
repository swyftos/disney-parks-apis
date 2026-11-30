package nm;

import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lnm/b;", "", "<init>", "()V", "", "syncGatewayUrl", "", "a", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "b", "(Lcom/disney/wdpro/dash/dash_secure/e;)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseUtils.kt\ncom/disney/wdpro/dash/couchbase/utils/DatabaseUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    private b() {
    }

    @JvmStatic
    public static final void a(@Nullable String syncGatewayUrl) {
        if (syncGatewayUrl == null) {
            throw new IllegalArgumentException("DASH - The syncGatewayUrl should not be null");
        }
    }

    @JvmStatic
    public static final void b(@NotNull DashSecureConfig dashSecureConfig) {
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        if (!dashSecureConfig.getPrivateDatabaseEnabled()) {
            throw new IllegalArgumentException("DASH - Private database usage is disabled. Check DashSecureConfig");
        }
    }
}
