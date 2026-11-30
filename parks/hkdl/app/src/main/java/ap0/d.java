package ap0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yo0.e;
import yo0.e.a;
import yo0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\fJ1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lap0/d;", "Lyo0/e$a;", "T", "", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lyo0/g;", "productionHolder", "stateInfo", "", "Lap0/b;", "a", "(Lyo0/c$a;Lyo0/g;Lyo0/e$a;)Ljava/util/List;", "Lzo0/b;", "constraints", "", "b", "(Lyo0/c$a;Lzo0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public interface d<T extends e.a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: ap0.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lap0/d$a;", "", "<init>", "()V", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lzo0/b;", "constraints", "", "a", "(Lyo0/c$a;Lzo0/b;)Z", "", "text", "", "startOffset", "b", "(Ljava/lang/CharSequence;I)I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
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

        public final boolean a(yo0.c.a pos, zo0.b constraints) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            return pos.getLocalPos() == zo0.c.f(constraints, pos.getCurrentLine());
        }

        public final int b(CharSequence text, int startOffset) {
            Intrinsics.checkNotNullParameter(text, "text");
            for (int i = 0; i < 3; i++) {
                if (startOffset < text.length() && text.charAt(startOffset) == ' ') {
                    startOffset++;
                }
            }
            return startOffset;
        }
    }

    List<b> a(yo0.c.a pos, g productionHolder, T stateInfo);

    boolean b(yo0.c.a pos, zo0.b constraints);
}
