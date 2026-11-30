package p001fp0;

import bp0.c;
import bp0.g;
import cp0.b;
import dp0.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lfp0/e;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "c", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class e implements d<bp0.e.a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fp0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lfp0/e$a;", "", "<init>", "()V", "", "line", "", "offset", "", "a", "(Ljava/lang/CharSequence;I)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull CharSequence line, int offset) {
            Intrinsics.checkNotNullParameter(line, "line");
            int length = line.length();
            Character chValueOf = null;
            int i = 0;
            int i2 = 1;
            while (offset < length) {
                char cCharAt = line.charAt(offset);
                if (chValueOf == null) {
                    if (cCharAt == '*' || cCharAt == '-' || cCharAt == '_') {
                        chValueOf = Character.valueOf(cCharAt);
                    } else {
                        if (i >= 3 || cCharAt != ' ') {
                            return false;
                        }
                        i++;
                    }
                } else if (cCharAt == chValueOf.charValue()) {
                    i2++;
                } else if (cCharAt != ' ' && cCharAt != '\t') {
                    return false;
                }
                offset++;
            }
            return i2 >= 3;
        }

        private Companion() {
        }
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        return c(pos, constraints);
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull g productionHolder, @NotNull bp0.e.a stateInfo) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        return c(pos, stateInfo.getCurrentConstraints()) ? CollectionsKt.listOf(new ep0.e(stateInfo.getCurrentConstraints(), productionHolder.e())) : CollectionsKt.emptyList();
    }

    public final boolean c(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        if (d.INSTANCE.a(pos, constraints)) {
            return INSTANCE.a(pos.getCurrentLine(), pos.getLocalPos());
        }
        return false;
    }
}
