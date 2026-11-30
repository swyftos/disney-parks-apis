package uq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00142\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u000e\u001a\u00060\fR\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Luq0/h;", "Ltq0/c;", "Lsq0/b;", "myConstraints", "Lrq0/g$a;", "Lrq0/g;", "marker", "<init>", "(Lsq0/b;Lrq0/g$a;)V", "", "f", "()Z", "Lrq0/c$a;", "Lrq0/c;", "pos", "b", "(Lrq0/c$a;)Z", "Ltq0/b$a;", "j", "()Ltq0/b$a;", "", "g", "(Lrq0/c$a;)I", "currentConstraints", "Ltq0/b$c;", "h", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "Lgq0/a;", "k", "()Lgq0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItemMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItemMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ListItemMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,51:1\n106#2,3:52\n110#2:56\n106#3:55\n*S KotlinDebug\n*F\n+ 1 ListItemMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ListItemMarkerBlock\n*L\n30#1:52,3\n30#1:56\n30#1:55\n*E\n"})
public final class h extends tq0.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull sq0.b bVar, @NotNull rq0.g.a aVar) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, "myConstraints");
        Intrinsics.checkNotNullParameter(aVar, "marker");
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
        if (iA < 3 && (aVarC = aVar2.c(pos, iA)) != null && sq0.c.e(sq0.c.a(i(), aVarC), i())) {
            return tq0.b.c.INSTANCE.a();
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
        return gq0.c.LIST_ITEM;
    }
}
