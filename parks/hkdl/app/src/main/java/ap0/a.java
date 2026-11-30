package ap0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\b\u0018\u00010\u0004R\u00020\u00052\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\b\u0018\u00010\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lap0/a;", "", "<init>", "()V", "Lyo0/c$a;", "Lyo0/c;", "pos", "Lzo0/b;", "constraints", "", "a", "(Lyo0/c$a;Lzo0/b;)I", "eolsToSkip", "c", "(Lyo0/c$a;I)Lyo0/c$a;", "", "d", "(Lyo0/c$a;Lzo0/b;)Z", "", "s", "e", "(Ljava/lang/CharSequence;)Z", "b", "(Lzo0/b;Lyo0/c$a;)Lyo0/c$a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownParserUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownParserUtil.kt\norg/intellij/markdown/parser/markerblocks/MarkdownParserUtil\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,97:1\n106#2,3:98\n110#2:102\n106#3:101\n*S KotlinDebug\n*F\n+ 1 MarkdownParserUtil.kt\norg/intellij/markdown/parser/markerblocks/MarkdownParserUtil\n*L\n10#1:98,3\n10#1:102\n10#1:101\n*E\n"})
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: ap0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lyo0/c$a;", "Lyo0/c;", "pos", "", "a", "(Lyo0/c$a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0})
    static final class C0004a extends Lambda implements Function1<yo0.c.a, Boolean> {
        final /* synthetic */ zo0.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0004a(zo0.b bVar) {
            super(1);
            this.a = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0036  */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(yo0.c.a pos) {
            boolean z;
            Intrinsics.checkNotNullParameter(pos, "pos");
            zo0.b bVarD = this.a.d(pos);
            int iF = zo0.c.f(bVarD, pos.getCurrentLine());
            if (zo0.c.g(bVarD, this.a)) {
                z = true;
                if (iF < pos.getCurrentLine().length()) {
                    yo0.c.a aVarM = pos.m(iF + 1);
                    if ((aVarM != null ? aVarM.a() : null) != null) {
                        z = false;
                    }
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    private a() {
    }

    public final int a(yo0.c.a pos, zo0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        xo0.a aVar = xo0.a.a;
        int i = 1;
        if (!(pos.getLocalPos() == -1)) {
            throw new no0.d("");
        }
        C0004a c0004a = new C0004a(constraints);
        while (c0004a.invoke(pos).booleanValue() && (pos = pos.l()) != null && (i = i + 1) <= 4) {
        }
        return i;
    }

    public final yo0.c.a b(zo0.b constraints, yo0.c.a pos) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(pos, "pos");
        do {
            zo0.b bVarA = zo0.c.a(constraints, pos);
            if (!zo0.c.g(bVarA, constraints) || !zo0.c.e(bVarA, constraints)) {
                break;
            }
            if (!a.e(zo0.c.c(bVarA, pos.getCurrentLine()))) {
                return pos;
            }
            pos = pos.l();
        } while (pos != null);
        return null;
    }

    public final yo0.c.a c(yo0.c.a pos, int eolsToSkip) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        int i = eolsToSkip - 1;
        yo0.c.a aVarL = pos;
        for (int i2 = 0; i2 < i; i2++) {
            aVarL = pos.l();
            if (aVarL == null) {
                return null;
            }
        }
        while (aVarL.a() == null) {
            aVarL = aVarL.l();
            if (aVarL == null) {
                return null;
            }
        }
        return aVarL;
    }

    public final boolean d(yo0.c.a pos, zo0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        int iF = zo0.c.f(constraints, pos.getCurrentLine());
        if (pos.getLocalPos() >= iF + 4) {
            return true;
        }
        int localPos = pos.getLocalPos();
        if (iF > localPos) {
            return false;
        }
        while (pos.getCurrentLine().charAt(iF) != '\t') {
            if (iF == localPos) {
                return false;
            }
            iF++;
        }
        return true;
    }

    public final boolean e(CharSequence s) {
        Intrinsics.checkNotNullParameter(s, "s");
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return false;
            }
        }
        return true;
    }
}
