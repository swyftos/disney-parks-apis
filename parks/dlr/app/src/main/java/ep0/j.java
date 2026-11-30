package ep0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005\u0012\u001c\u0010\u000b\u001a\u0018\u0012\b\u0012\u00060\bR\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n2\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\bR\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0010\u001a\u00060\bR\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR-\u0010\u000b\u001a\u0018\u0012\b\u0012\u00060\bR\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lep0/j;", "Ldp0/c;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "Lbp0/g$a;", "Lbp0/g;", "marker", "Lkotlin/Function2;", "Lbp0/c$a;", "Lbp0/c;", "", "interruptsParagraph", "<init>", "(Lcp0/b;Lbp0/g$a;Lkotlin/jvm/functions/Function2;)V", "f", "()Z", "pos", "d", "(Lbp0/c$a;)Z", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "", "g", "(Lbp0/c$a;)I", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "Lqo0/a;", "k", "()Lqo0/a;", "e", "Lkotlin/jvm/functions/Function2;", "getInterruptsParagraph", "()Lkotlin/jvm/functions/Function2;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphMarkerBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ParagraphMarkerBlock\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,63:1\n106#2,3:64\n110#2:68\n106#3:67\n*S KotlinDebug\n*F\n+ 1 ParagraphMarkerBlock.kt\norg/intellij/markdown/parser/markerblocks/impl/ParagraphMarkerBlock\n*L\n39#1:64,3\n39#1:68\n39#1:67\n*E\n"})
public final class j extends dp0.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function2<bp0.c.a, cp0.b, Boolean> interruptsParagraph;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(@NotNull cp0.b bVar, @NotNull bp0.g.a aVar, @NotNull Function2<? super bp0.c.a, ? super cp0.b, Boolean> function2) {
        super(bVar, aVar);
        Intrinsics.checkNotNullParameter(bVar, CryptoServicesPermission.CONSTRAINTS);
        Intrinsics.checkNotNullParameter(aVar, "marker");
        Intrinsics.checkNotNullParameter(function2, "interruptsParagraph");
        this.interruptsParagraph = function2;
    }

    @Override // dp0.b
    public boolean d(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return true;
    }

    @Override // dp0.b
    public boolean f() {
        return false;
    }

    @Override // dp0.c
    protected int g(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.g();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.c h(@NotNull bp0.c.a pos, @NotNull cp0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (pos.getLocalPos() != -1) {
            return dp0.b.c.INSTANCE.a();
        }
        ap0.a aVar = ap0.a.a;
        if (!(pos.getLocalPos() == -1)) {
            throw new qo0.d("");
        }
        if (dp0.a.a.a(pos, i()) >= 2) {
            return dp0.b.c.INSTANCE.b();
        }
        cp0.b bVarA = cp0.c.a(i(), pos);
        if (!cp0.c.g(bVarA, i())) {
            return dp0.b.c.INSTANCE.b();
        }
        bp0.c.a aVarM = pos.m(cp0.c.f(bVarA, pos.getCurrentLine()) + 1);
        return (aVarM == null || ((Boolean) this.interruptsParagraph.invoke(aVarM, bVarA)).booleanValue()) ? dp0.b.c.INSTANCE.b() : dp0.b.c.INSTANCE.a();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.a j() {
        return dp0.b.a.DONE;
    }

    @Override // dp0.c
    @NotNull
    /* JADX INFO: renamed from: k */
    public qo0.a getNodeType() {
        return qo0.c.PARAGRAPH;
    }
}
