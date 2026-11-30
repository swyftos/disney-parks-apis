package oo0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Loo0/b;", "", "", "text", "Lyo0/a;", "cancellationToken", "<init>", "(Ljava/lang/CharSequence;Lyo0/a;)V", "(Ljava/lang/CharSequence;)V", "Lno0/a;", "type", "", "startOffset", "endOffset", "", "Loo0/a;", "b", "(Lno0/a;II)Ljava/util/List;", "children", "Loo0/e;", "a", "(Lno0/a;Ljava/util/List;)Loo0/e;", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "Lyo0/a;", "getCancellationToken", "()Lyo0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CharSequence text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final yo0.a cancellationToken;

    /* JADX INFO: renamed from: oo0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Loo0/b$a;", "", "<init>", "()V", "", "s", "", "from", "to", "", "c", "a", "(Ljava/lang/CharSequence;IIC)I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(CharSequence s, int from, int to, char c) {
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

    public b(CharSequence text, yo0.a cancellationToken) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cancellationToken, "cancellationToken");
        this.text = text;
        this.cancellationToken = cancellationToken;
    }

    public e a(no0.a type, List<? extends a> children) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(children, "children");
        this.cancellationToken.a();
        if (Intrinsics.areEqual(type, no0.c.UNORDERED_LIST) ? true : Intrinsics.areEqual(type, no0.c.ORDERED_LIST)) {
            return new po0.a(type, children);
        }
        return Intrinsics.areEqual(type, no0.c.LIST_ITEM) ? new po0.b(children) : new e(type, children);
    }

    public List<a> b(no0.a type, int startOffset, int endOffset) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type, no0.e.N)) {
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
                arrayList.add(new f(no0.e.N, startOffset, iA));
            }
            int i = iA + 1;
            arrayList.add(new f(no0.e.q, iA, i));
            startOffset = i;
        }
        if (endOffset > startOffset) {
            arrayList.add(new f(no0.e.N, startOffset, endOffset));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    protected final CharSequence getText() {
        return this.text;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(CharSequence text) {
        this(text, yo0.a.C0179a.a);
        Intrinsics.checkNotNullParameter(text, "text");
    }
}
