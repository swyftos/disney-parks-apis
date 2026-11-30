package tq0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\b\u0018\u00010\u0004R\u00020\u00052\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\b\u0018\u00010\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ltq0/a;", "", "<init>", "()V", "Lrq0/c$a;", "Lrq0/c;", "pos", "Lsq0/b;", "constraints", "", "a", "(Lrq0/c$a;Lsq0/b;)I", "eolsToSkip", "c", "(Lrq0/c$a;I)Lrq0/c$a;", "", "d", "(Lrq0/c$a;Lsq0/b;)Z", "", "s", "e", "(Ljava/lang/CharSequence;)Z", "b", "(Lsq0/b;Lrq0/c$a;)Lrq0/c$a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownParserUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownParserUtil.kt\norg/intellij/markdown/parser/markerblocks/MarkdownParserUtil\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,97:1\n106#2,3:98\n110#2:102\n106#3:101\n*S KotlinDebug\n*F\n+ 1 MarkdownParserUtil.kt\norg/intellij/markdown/parser/markerblocks/MarkdownParserUtil\n*L\n10#1:98,3\n10#1:102\n10#1:101\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: tq0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lrq0/c$a;", "Lrq0/c;", "pos", "", "a", "(Lrq0/c$a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0})
    static final class C0103a extends Lambda implements Function1<rq0.c.a, Boolean> {
        final /* synthetic */ sq0.b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0103a(sq0.b bVar) {
            super(1);
            this.l = bVar;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0036  */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(rq0.c.a aVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(aVar, "pos");
            sq0.b bVarB = this.l.b(aVar);
            int iF = sq0.c.f(bVarB, aVar.getCurrentLine());
            if (sq0.c.g(bVarB, this.l)) {
                z = true;
                if (iF < aVar.getCurrentLine().length()) {
                    rq0.c.a aVarM = aVar.m(iF + 1);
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

    public final int a(@NotNull rq0.c.a pos, @NotNull sq0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        qq0.a aVar = qq0.a.a;
        int i = 1;
        if (!(pos.getLocalPos() == -1)) {
            throw new gq0.d("");
        }
        C0103a c0103a = new C0103a(constraints);
        while (((Boolean) c0103a.invoke(pos)).booleanValue() && (pos = pos.l()) != null && (i = i + 1) <= 4) {
        }
        return i;
    }

    @Nullable
    public final rq0.c.a b(@NotNull sq0.b constraints, @NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(pos, "pos");
        do {
            sq0.b bVarA = sq0.c.a(constraints, pos);
            if (!sq0.c.g(bVarA, constraints) || !sq0.c.e(bVarA, constraints)) {
                break;
            }
            if (!a.e(sq0.c.c(bVarA, pos.getCurrentLine()))) {
                return pos;
            }
            pos = pos.l();
        } while (pos != null);
        return null;
    }

    @Nullable
    public final rq0.c.a c(@NotNull rq0.c.a pos, int eolsToSkip) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        int i = eolsToSkip - 1;
        rq0.c.a aVarL = pos;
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

    public final boolean d(@NotNull rq0.c.a pos, @NotNull sq0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        int iF = sq0.c.f(constraints, pos.getCurrentLine());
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

    public final boolean e(@NotNull CharSequence s) {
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
