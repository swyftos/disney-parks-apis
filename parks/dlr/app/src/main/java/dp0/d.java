package dp0;

import bp0.e;
import bp0.e.a;
import bp0.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u0011*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0011J1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ldp0/d;", "Lbp0/e$a;", "T", "", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public interface d<T extends e.a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: dp0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ldp0/d$a;", "", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "", TextBundle.TEXT_ENTRY, "", "startOffset", "b", "(Ljava/lang/CharSequence;I)I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }

        public static /* synthetic */ int c(Companion companion, CharSequence charSequence, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.b(charSequence, i);
        }

        public final boolean a(@NotNull bp0.c.a pos, @NotNull cp0.b constraints) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
            return pos.getLocalPos() == cp0.c.f(constraints, pos.getCurrentLine());
        }

        public final int b(@NotNull CharSequence text, int startOffset) {
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            for (int i = 0; i < 3; i++) {
                if (startOffset < text.length() && text.charAt(startOffset) == ' ') {
                    startOffset++;
                }
            }
            return startOffset;
        }
    }

    boolean a(@NotNull bp0.c.a pos, @NotNull cp0.b constraints);

    @NotNull
    List<b> b(@NotNull bp0.c.a pos, @NotNull g productionHolder, @NotNull T stateInfo);
}
