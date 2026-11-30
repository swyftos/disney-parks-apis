package hh0;

import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lhh0/c2;", "Lnet/zetetic/database/sqlcipher/SupportOpenHelperFactory;", "", "password", "", "minDestructiveVersion", "<init>", "([BI)V", "Lr9/d$b;", "b", "(Lr9/d$b;)Lr9/d$b;", "configuration", "Lr9/d;", "a", "(Lr9/d$b;)Lr9/d;", "e", "I", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "f", "Ljava/util/logging/Logger;", "logger", "g", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c2 extends SupportOpenHelperFactory {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int minDestructiveVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(@NotNull byte[] bArr, int i) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "password");
        this.minDestructiveVersion = i;
        this.logger = Logger.getLogger("FallbackSupportOpenHelperFactory");
    }

    private final r9.d.b b(r9.d.b bVar) {
        return r9.d.b.f.a(bVar.a).d(bVar.b).e(bVar.d).a(bVar.e).c(new a2(bVar.b, this.minDestructiveVersion, bVar.c)).b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public r9.d a(@NotNull r9.d.b configuration) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.logger.log(Level.INFO, "create " + configuration.b + ", destructive: " + this.minDestructiveVersion);
        boolean z = this.minDestructiveVersion == -1;
        if (!z) {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            configuration = b(configuration);
        }
        r9.d dVarA = super.a(configuration);
        Intrinsics.checkNotNullExpressionValue(dVarA, "create(...)");
        return dVarA;
    }
}
