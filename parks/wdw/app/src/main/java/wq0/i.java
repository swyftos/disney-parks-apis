package wq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qq0.TokenInfo;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0002\r\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\n\u0010\u0003R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lwq0/i;", "", "<init>", "()V", "", "index", "", "e", "(I)C", "", "f", "", "Lqq0/e;", "a", "()Ljava/util/List;", "cachedTokens", "b", "filteredTokens", "", "c", "()Ljava/lang/CharSequence;", "originalText", "Lkotlin/ranges/IntRange;", "d", "()Lkotlin/ranges/IntRange;", "originalTextRange", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTokensCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TokensCache.kt\norg/intellij/markdown/parser/sequentialparsers/TokensCache\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,146:1\n106#2,3:147\n110#2:151\n106#2,3:152\n110#2:156\n106#3:150\n106#3:155\n*S KotlinDebug\n*F\n+ 1 TokensCache.kt\norg/intellij/markdown/parser/sequentialparsers/TokensCache\n*L\n21#1:147,3\n21#1:151\n24#1:152,3\n24#1:156\n21#1:150\n24#1:155\n*E\n"})
public abstract class i {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00060\u0000R\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010!\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001bR\u0011\u0010%\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\u001bR\u0011\u0010'\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b&\u0010\u001b¨\u0006("}, d2 = {"Lwq0/i$a;", "", "", "index", "<init>", "(Lwq0/i;I)V", "rawSteps", "Lqq0/e;", "i", "(I)Lqq0/e;", "Lwq0/i;", "a", "()Lwq0/i$a;", "steps", "Lgq0/a;", "j", "(I)Lgq0/a;", "k", "(I)I", "", "b", "(I)C", "", "toString", "()Ljava/lang/String;", "I", "e", "()I", "h", "()Lgq0/a;", EADetailsManagerImpl.TYPE, "d", "()C", "firstChar", "f", "length", "g", "start", "c", "end", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int index;

        public a(int i) {
            this.index = i;
        }

        private final TokenInfo i(int rawSteps) {
            int i = this.index;
            if (i < 0) {
                return new TokenInfo(null, i.this.d().getFirst(), i.this.d().getFirst(), 0, 0);
            }
            if (i > i.this.b().size()) {
                return new TokenInfo(null, i.this.d().getLast() + 1, i.this.d().getLast() + 1, 0, 0);
            }
            int rawIndex = (this.index < i.this.b().size() ? i.this.b().get(this.index).getRawIndex() : i.this.a().size()) + rawSteps;
            if (rawIndex < 0) {
                return new TokenInfo(null, i.this.d().getFirst(), i.this.d().getFirst(), 0, 0);
            }
            return rawIndex >= i.this.a().size() ? new TokenInfo(null, i.this.d().getLast() + 1, i.this.d().getLast() + 1, 0, 0) : i.this.a().get(rawIndex);
        }

        @NotNull
        public a a() {
            return i.this.new a(this.index + 1);
        }

        public char b(int steps) {
            if (steps == 0) {
                return i.this.e(g());
            }
            if (steps == -1) {
                return i.this.e(g() - 1);
            }
            if (steps != 1) {
                return i.this.e(steps > 0 ? k(steps) : k(steps + 1) - 1);
            }
            return i.this.e(c());
        }

        public final int c() {
            return i(0).getTokenEnd();
        }

        public final char d() {
            return i.this.e(i(0).getTokenStart());
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final int f() {
            return i(0).getTokenEnd() - i(0).getTokenStart();
        }

        public final int g() {
            return i(0).getTokenStart();
        }

        @Nullable
        public final gq0.a h() {
            return i(0).getType();
        }

        @Nullable
        public gq0.a j(int steps) {
            return i(steps).getType();
        }

        public final int k(int steps) {
            return i(steps).getTokenStart();
        }

        @NotNull
        public String toString() {
            return "Iterator: " + this.index + ": " + h();
        }
    }

    @NotNull
    public abstract List<TokenInfo> a();

    @NotNull
    public abstract List<TokenInfo> b();

    @NotNull
    public abstract CharSequence c();

    @NotNull
    public abstract IntRange d();

    public final char e(int index) {
        if (index >= d().getFirst() && index <= d().getLast()) {
            return c().charAt(index);
        }
        return (char) 0;
    }

    protected final void f() {
        int size = a().size();
        int i = 0;
        while (true) {
            if (i >= size) {
                int size2 = b().size();
                int i2 = 0;
                while (i2 < size2) {
                    qq0.a aVar = qq0.a.a;
                    if (!(b().get(i2).getNormIndex() == i2)) {
                        throw new gq0.d("");
                    }
                    i2++;
                }
                return;
            }
            qq0.a aVar2 = qq0.a.a;
            if (!(a().get(i).getRawIndex() == i)) {
                throw new gq0.d("");
            }
            i++;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B'\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\u000bJ\u0013\u0010\f\u001a\u00060\u0000R\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lwq0/i$b;", "Lwq0/i$a;", "Lwq0/i;", "", "Lkotlin/ranges/IntRange;", "ranges", "", "listIndex", "value", "<init>", "(Lwq0/i;Ljava/util/List;II)V", "(Lwq0/i;Ljava/util/List;)V", "l", "()Lwq0/i$b;", "steps", "Lgq0/a;", "j", "(I)Lgq0/a;", "c", "Ljava/util/List;", "d", "I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public final class b extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final List<IntRange> ranges;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int listIndex;

        private b(List<IntRange> list, int i, int i2) {
            super(i2);
            this.ranges = list;
            this.listIndex = i;
        }

        @Override // wq0.i.a
        @Nullable
        public gq0.a j(int steps) {
            IntRange intRange = (IntRange) CollectionsKt.getOrNull(this.ranges, this.listIndex);
            if (intRange == null) {
                return null;
            }
            int first = intRange.getFirst();
            int last = intRange.getLast();
            int index = getIndex() + steps;
            if (first > index || index > last) {
                return null;
            }
            return super.j(steps);
        }

        @Override // wq0.i.a
        @NotNull
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b a() {
            if (this.listIndex >= this.ranges.size()) {
                return this;
            }
            if (getIndex() != this.ranges.get(this.listIndex).getLast()) {
                return i.this.new b(this.ranges, this.listIndex, getIndex() + 1);
            }
            i iVar = i.this;
            List<IntRange> list = this.ranges;
            int i = this.listIndex;
            int i2 = i + 1;
            IntRange intRange = (IntRange) CollectionsKt.getOrNull(list, i + 1);
            return iVar.new b(list, i2, intRange != null ? intRange.getStart().intValue() : i.this.b().size());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(@NotNull i iVar, List<IntRange> list) {
            Intrinsics.checkNotNullParameter(list, "ranges");
            IntRange intRange = (IntRange) CollectionsKt.firstOrNull(list);
            this(list, 0, intRange != null ? intRange.getStart().intValue() : -1);
        }
    }
}
