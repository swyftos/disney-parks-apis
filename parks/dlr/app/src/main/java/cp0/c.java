package cp0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qo0.d;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\n\u0010\r\u001a\u00060\u000bR\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0002*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcp0/b;", "other", "", "d", "(Lcp0/b;Lcp0/b;)Z", "e", "g", "", "s", "c", "(Lcp0/b;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lbp0/c$a;", "Lbp0/c;", "pos", "a", "(Lcp0/b;Lbp0/c$a;)Lcp0/b;", "", "f", "(Lcp0/b;Ljava/lang/CharSequence;)I", "b", "(Lcp0/b;)Z", "markdown"}, k = 2, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/MarkdownConstraintsKt\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,84:1\n106#2,3:85\n110#2:89\n106#3:88\n*S KotlinDebug\n*F\n+ 1 MarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/MarkdownConstraintsKt\n*L\n63#1:85,3\n63#1:89\n63#1:88\n*E\n"})
public final class c {
    @NotNull
    public static final b a(@NotNull b bVar, @NotNull bp0.c.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "pos");
        ap0.a aVar2 = ap0.a.a;
        if (!(aVar.getLocalPos() == -1)) {
            throw new d("");
        }
        b bVarE = bVar.e(aVar);
        String currentLine = aVar.getCurrentLine();
        while (true) {
            b bVarH = bVarE.h(aVar.m(f(bVarE, currentLine) + 1));
            if (bVarH == null) {
                return bVarE;
            }
            bVarE = bVarH;
        }
    }

    private static final boolean b(b bVar) {
        return bVar.d(bVar.b().length);
    }

    @NotNull
    public static final CharSequence c(@NotNull b bVar, @NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "s");
        return charSequence.length() < bVar.f() ? "" : charSequence.subSequence(bVar.f(), charSequence.length());
    }

    public static final boolean d(@NotNull b bVar, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(bVar2, "other");
        if (bVar2.b().length != 0) {
            return bVar.c(bVar2) && !bVar.d(bVar2.b().length - 1);
        }
        throw new IllegalArgumentException("List constraints should contain at least one item");
    }

    public static final boolean e(@NotNull b bVar, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(bVar2, "other");
        return bVar.c(bVar2) && !bVar.d(bVar2.b().length);
    }

    public static final int f(@NotNull b bVar, @NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "s");
        return Math.min(bVar.f(), charSequence.length());
    }

    public static final boolean g(@NotNull b bVar, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(bVar2, "other");
        return bVar2.c(bVar) && !b(bVar);
    }
}
