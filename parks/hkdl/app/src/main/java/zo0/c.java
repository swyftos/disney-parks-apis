package zo0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import no0.d;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\n\u0010\r\u001a\u00060\u000bR\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0002*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lzo0/b;", "other", "", "d", "(Lzo0/b;Lzo0/b;)Z", "e", "g", "", "s", "c", "(Lzo0/b;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lyo0/c$a;", "Lyo0/c;", "pos", "a", "(Lzo0/b;Lyo0/c$a;)Lzo0/b;", "", "f", "(Lzo0/b;Ljava/lang/CharSequence;)I", "b", "(Lzo0/b;)Z", "markdown"}, k = 2, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/MarkdownConstraintsKt\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,84:1\n106#2,3:85\n110#2:89\n106#3:88\n*S KotlinDebug\n*F\n+ 1 MarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/MarkdownConstraintsKt\n*L\n63#1:85,3\n63#1:89\n63#1:88\n*E\n"})
public final class c {
    public static final b a(b bVar, yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(pos, "pos");
        xo0.a aVar = xo0.a.a;
        if (!(pos.getLocalPos() == -1)) {
            throw new d("");
        }
        b bVarD = bVar.d(pos);
        String currentLine = pos.getCurrentLine();
        while (true) {
            b bVarF = bVarD.f(pos.m(f(bVarD, currentLine) + 1));
            if (bVarF == null) {
                return bVarD;
            }
            bVarD = bVarF;
        }
    }

    private static final boolean b(b bVar) {
        return bVar.e(bVar.a().length);
    }

    public static final CharSequence c(b bVar, CharSequence s) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        return s.length() < bVar.g() ? "" : s.subSequence(bVar.g(), s.length());
    }

    public static final boolean d(b bVar, b other) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.a().length != 0) {
            return bVar.c(other) && !bVar.e(other.a().length - 1);
        }
        throw new IllegalArgumentException("List constraints should contain at least one item");
    }

    public static final boolean e(b bVar, b other) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return bVar.c(other) && !bVar.e(other.a().length);
    }

    public static final int f(b bVar, CharSequence s) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        return Math.min(bVar.g(), s.length());
    }

    public static final boolean g(b bVar, b other) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return other.c(bVar) && !b(bVar);
    }
}
