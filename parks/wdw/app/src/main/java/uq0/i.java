package uq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u000eR\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\u000eR\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\u000eR\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Luq0/i;", "Ltq0/c;", "Lsq0/b;", "myConstraints", "Lrq0/g$a;", "Lrq0/g;", "marker", "", "listType", "<init>", "(Lsq0/b;Lrq0/g$a;C)V", "", "f", "()Z", "Lrq0/c$a;", "Lrq0/c;", "pos", "b", "(Lrq0/c$a;)Z", "Ltq0/b$a;", "j", "()Ltq0/b$a;", "", "g", "(Lrq0/c$a;)I", "currentConstraints", "Ltq0/b$c;", "h", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "Lgq0/a;", "k", "()Lgq0/a;", "e", "C", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ListMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,57:1\n106#2,3:58\n110#2:62\n106#3:61\n*S KotlinDebug\n*F\n+ 1 ListMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ListMarkerBlock\n*L\n33#1:58,3\n33#1:62\n33#1:61\n*E\n"})
public final class i extends tq0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final char listType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull sq0.b bVar, @NotNull rq0.g.a aVar, char c) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(aVar, "marker");
        this.listType = c;
    }

    @Override // tq0.b
    public boolean b(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.getLocalPos() == -1;
    }

    @Override // tq0.b
    public boolean f() {
        return true;
    }

    @Override // tq0.c
    protected int g(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Integer numF = pos.f();
        if (numF != null) {
            return numF.intValue();
        }
        return -1;
    }

    @Override // tq0.c
    @NotNull
    protected tq0.b.c h(@NotNull rq0.c.a pos, @NotNull sq0.b currentConstraints) {
        rq0.c.a aVarC;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        qq0.a aVar = qq0.a.a;
        if (!(pos.getLocalPos() == -1)) {
            throw new gq0.d("");
        }
        tq0.a aVar2 = tq0.a.a;
        int iA = aVar2.a(pos, i());
        if (iA < 3 && (aVarC = aVar2.c(pos, iA)) != null && sq0.c.d(sq0.c.a(i(), aVarC), i())) {
            return tq0.b.c.INSTANCE.c();
        }
        return tq0.b.c.INSTANCE.b();
    }

    @Override // tq0.c
    @NotNull
    protected tq0.b.a j() {
        return tq0.b.a.DONE;
    }

    @Override // tq0.c
    @NotNull
    /* JADX INFO: renamed from: k */
    public gq0.a getNodeType() {
        char c = this.listType;
        return (c == '-' || c == '*' || c == '+') ? gq0.c.UNORDERED_LIST : gq0.c.ORDERED_LIST;
    }
}
