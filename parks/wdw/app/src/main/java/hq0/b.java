package hq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lhq0/b;", "", "", "text", "Lrq0/a;", "cancellationToken", "<init>", "(Ljava/lang/CharSequence;Lrq0/a;)V", "(Ljava/lang/CharSequence;)V", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "startOffset", "endOffset", "", "Lhq0/a;", "b", "(Lgq0/a;II)Ljava/util/List;", "children", "Lhq0/e;", "a", "(Lgq0/a;Ljava/util/List;)Lhq0/e;", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "Lrq0/a;", "getCancellationToken", "()Lrq0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final CharSequence text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final rq0.a cancellationToken;

    /* JADX INFO: renamed from: hq0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lhq0/b$a;", "", "<init>", "()V", "", "s", "", "from", "to", "", "c", "a", "(Ljava/lang/CharSequence;IIC)I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(@NotNull CharSequence s, int from, int to, char c) {
            Intrinsics.checkNotNullParameter(s, "s");
            int i = to - 1;
            if (from > i) {
                return -1;
            }
            while (s.charAt(from) != c) {
                if (from == i) {
                    return -1;
                }
                from++;
            }
            return from;
        }

        private Companion() {
        }
    }

    public b(@NotNull CharSequence charSequence, @NotNull rq0.a aVar) {
        Intrinsics.checkNotNullParameter(charSequence, "text");
        Intrinsics.checkNotNullParameter(aVar, "cancellationToken");
        this.text = charSequence;
        this.cancellationToken = aVar;
    }

    @NotNull
    public e a(@NotNull gq0.a type, @NotNull List<? extends a> children) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(children, "children");
        this.cancellationToken.a();
        if (Intrinsics.areEqual(type, gq0.c.UNORDERED_LIST) ? true : Intrinsics.areEqual(type, gq0.c.ORDERED_LIST)) {
            return new iq0.a(type, children);
        }
        return Intrinsics.areEqual(type, gq0.c.LIST_ITEM) ? new iq0.b(children) : new e(type, children);
    }

    @NotNull
    public List<a> b(@NotNull gq0.a type, int startOffset, int endOffset) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        if (!Intrinsics.areEqual(type, gq0.e.N)) {
            return CollectionsKt.listOf(new f(type, startOffset, endOffset));
        }
        ArrayList arrayList = new ArrayList();
        while (startOffset < endOffset) {
            this.cancellationToken.a();
            int iA = INSTANCE.a(this.text, startOffset, endOffset, '\n');
            if (iA == -1) {
                break;
            }
            if (iA > startOffset) {
                arrayList.add(new f(gq0.e.N, startOffset, iA));
            }
            int i = iA + 1;
            arrayList.add(new f(gq0.e.q, iA, i));
            startOffset = i;
        }
        if (endOffset > startOffset) {
            arrayList.add(new f(gq0.e.N, startOffset, endOffset));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    protected final CharSequence getText() {
        return this.text;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull CharSequence charSequence) {
        this(charSequence, rq0.a.C0034a.a);
        Intrinsics.checkNotNullParameter(charSequence, "text");
    }
}
