package cp0;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u0004\u0018\u00010\u00002\f\u0010\f\u001a\b\u0018\u00010\nR\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00002\f\u0010\f\u001a\b\u0018\u00010\nR\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcp0/b;", "", "other", "", "c", "(Lcp0/b;)Z", "", "upToIndex", "d", "(I)Z", "Lbp0/c$a;", "Lbp0/c;", "pos", "h", "(Lbp0/c$a;)Lcp0/b;", "e", "g", "()I", "indent", "", "b", "()[C", "types", "", "a", "()[Z", "isExplicit", "f", "charsEaten", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public interface b {
    @NotNull
    boolean[] a();

    @NotNull
    char[] b();

    boolean c(@NotNull b other);

    boolean d(int upToIndex);

    @NotNull
    b e(@Nullable bp0.c.a pos);

    int f();

    int g();

    @Nullable
    b h(@Nullable bp0.c.a pos);
}
