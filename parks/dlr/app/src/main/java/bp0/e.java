package bp0;

import bp0.e.a;
import ep0.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001/B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0!H$¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\u00182\n\u0010\f\u001a\u00060\nR\u00020\u000bH$¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\u00182\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140!2\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\b\u0018\u00010\nR\u00020\u000b2\n\u0010\f\u001a\u00060\nR\u00020\u000b¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0018¢\u0006\u0004\b1\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u00105R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010$R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u0014098\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u00106\u001a\u0004\b:\u0010$R\"\u0010?\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@R*\u0010D\u001a\u0018\u0012\b\u0012\u00060\nR\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010CR\u0014\u0010G\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lbp0/e;", "Lbp0/e$a;", "T", "", "Lbp0/g;", "productionHolder", "Lcp0/b;", "startConstraints", "<init>", "(Lbp0/g;Lcp0/b;)V", "Lbp0/c$a;", "Lbp0/c;", "pos", "", "c", "(Lbp0/c$a;)I", "", "n", "(Lbp0/c$a;)Z", "index", "Ldp0/b;", "markerBlock", "Ldp0/b$c;", "processingResult", "", "b", "(ILdp0/b;Ldp0/b$c;)V", "Ldp0/b$a;", "childrenAction", "d", "(ILdp0/b$a;)V", "p", "()V", "", "Ldp0/d;", "g", "()Ljava/util/List;", "q", "(Lbp0/c$a;)V", CryptoServicesPermission.CONSTRAINTS, "m", "(Lbp0/c$a;Lcp0/b;Lbp0/g;)V", "e", "(Lbp0/c$a;Lbp0/g;)Ljava/util/List;", "o", "(Lbp0/c$a;)Lbp0/c$a;", "newMarkerBlock", "a", "(Ldp0/b;)V", "f", "Lbp0/g;", "Lcp0/b;", "j", "()Lcp0/b;", "Ljava/util/List;", "i", "NO_BLOCKS", "", "h", "markersStack", "l", "setTopBlockConstraints", "(Lcp0/b;)V", "topBlockConstraints", "I", "nextInterestingPosForExistingMarkers", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "interruptsParagraph", "k", "()Lbp0/e$a;", "stateInfo", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,200:1\n106#2,3:201\n110#2:205\n107#2,4:206\n106#3:204\n*S KotlinDebug\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor\n*L\n44#1:201,3\n44#1:205\n159#1:206,4\n44#1:204\n*E\n"})
public abstract class e<T extends a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g productionHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final cp0.b startConstraints;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<dp0.b> NO_BLOCKS;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<dp0.b> markersStack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private cp0.b topBlockConstraints;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int nextInterestingPosForExistingMarkers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Function2<c.a, cp0.b, Boolean> interruptsParagraph;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, d2 = {"Lbp0/e$a;", "", "Lcp0/b;", "currentConstraints", "nextConstraints", "", "Ldp0/b;", "markersStack", "<init>", "(Lcp0/b;Lcp0/b;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lcp0/b;", "()Lcp0/b;", "b", "c", "Ljava/util/List;", "Lep0/j;", "d", "()Lep0/j;", "paragraphBlock", "()Ldp0/b;", "lastBlock", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor$StateInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n295#2,2:201\n*S KotlinDebug\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor$StateInfo\n*L\n180#1:201,2\n*E\n"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final cp0.b currentConstraints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final cp0.b nextConstraints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final List<dp0.b> markersStack;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull cp0.b bVar, @NotNull cp0.b bVar2, @NotNull List<? extends dp0.b> list) {
            Intrinsics.checkNotNullParameter(bVar, "currentConstraints");
            Intrinsics.checkNotNullParameter(bVar2, "nextConstraints");
            Intrinsics.checkNotNullParameter(list, "markersStack");
            this.currentConstraints = bVar;
            this.nextConstraints = bVar2;
            this.markersStack = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final cp0.b getCurrentConstraints() {
            return this.currentConstraints;
        }

        @Nullable
        public final dp0.b b() {
            return (dp0.b) CollectionsKt.lastOrNull(this.markersStack);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final cp0.b getNextConstraints() {
            return this.nextConstraints;
        }

        @Nullable
        public final j d() {
            Object next;
            Iterator<T> it = this.markersStack.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((dp0.b) next) instanceof j) {
                    return (j) next;
                }
            }
            next = null;
            return (j) next;
        }

        public boolean equals(@Nullable Object other) {
            a aVar = other instanceof a ? (a) other : null;
            return aVar != null && Intrinsics.areEqual(this.currentConstraints, aVar.currentConstraints) && Intrinsics.areEqual(this.nextConstraints, aVar.nextConstraints) && Intrinsics.areEqual(this.markersStack, aVar.markersStack);
        }

        public int hashCode() {
            return (((this.currentConstraints.hashCode() * 37) + this.nextConstraints.hashCode()) * 37) + this.markersStack.hashCode();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbp0/e$a;", "T", "Lbp0/c$a;", "Lbp0/c;", "position", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0})
    static final class b extends Lambda implements Function2<c.a, cp0.b, Boolean> {
        final /* synthetic */ e<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e<T> eVar) {
            super(2);
            this.l = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(c.a aVar, cp0.b bVar) {
            boolean z;
            Intrinsics.checkNotNullParameter(aVar, "position");
            Intrinsics.checkNotNullParameter(bVar, CryptoServicesPermission.CONSTRAINTS);
            Iterator<dp0.d<T>> it = this.l.g().iterator();
            while (it.hasNext()) {
                if (it.next().a(aVar, bVar)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    public e(@NotNull g gVar, @NotNull cp0.b bVar) {
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        Intrinsics.checkNotNullParameter(bVar, "startConstraints");
        this.productionHolder = gVar;
        this.startConstraints = bVar;
        this.NO_BLOCKS = CollectionsKt.emptyList();
        this.markersStack = new ArrayList();
        this.topBlockConstraints = bVar;
        this.nextInterestingPosForExistingMarkers = -1;
        this.interruptsParagraph = new b(this);
    }

    private final void b(int index, dp0.b markerBlock, dp0.b.c processingResult) {
        d(index, processingResult.getChildrenAction());
        if (markerBlock.c(processingResult.getSelfAction())) {
            this.markersStack.remove(index);
            p();
        }
    }

    private final int c(c.a pos) {
        dp0.b bVar = (dp0.b) CollectionsKt.lastOrNull(this.markersStack);
        int iA = bVar != null ? bVar.a(pos) : pos.g();
        if (iA == -1) {
            return Integer.MAX_VALUE;
        }
        return iA;
    }

    private final void d(int index, dp0.b.a childrenAction) {
        if (childrenAction != dp0.b.a.NOTHING) {
            for (int size = this.markersStack.size() - 1; size > index; size--) {
                boolean zC = this.markersStack.get(size).c(childrenAction);
                ap0.a aVar = ap0.a.a;
                if (!zC) {
                    throw new qo0.d("If closing action is not NOTHING, marker should be gone");
                }
                this.markersStack.remove(size);
            }
            p();
        }
    }

    private final boolean n(c.a pos) {
        int size = this.markersStack.size();
        while (size > 0) {
            size--;
            if (size < this.markersStack.size()) {
                dp0.b bVar = this.markersStack.get(size);
                dp0.b.c cVarE = bVar.e(pos, k().getCurrentConstraints());
                if (Intrinsics.areEqual(cVarE, dp0.b.c.INSTANCE.c())) {
                    continue;
                } else {
                    b(size, bVar, cVarE);
                    if (cVarE.getEventAction() == dp0.b.EnumC0041b.CANCEL) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void p() {
        this.topBlockConstraints = this.markersStack.isEmpty() ? this.startConstraints : ((dp0.b) CollectionsKt.last(this.markersStack)).getOrg.bouncycastle.crypto.CryptoServicesPermission.CONSTRAINTS java.lang.String();
    }

    public final void a(@NotNull dp0.b newMarkerBlock) {
        Intrinsics.checkNotNullParameter(newMarkerBlock, "newMarkerBlock");
        this.markersStack.add(newMarkerBlock);
        p();
    }

    @NotNull
    public List<dp0.b> e(@NotNull c.a pos, @NotNull g productionHolder) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        ap0.a aVar = ap0.a.a;
        if (!dp0.d.INSTANCE.a(pos, k().getCurrentConstraints())) {
            throw new qo0.d("");
        }
        Iterator<dp0.d<T>> it = g().iterator();
        while (it.hasNext()) {
            List<dp0.b> listB = it.next().b(pos, productionHolder, k());
            if (!listB.isEmpty()) {
                return listB;
            }
        }
        return (pos.getLocalPos() < cp0.c.f(k().getNextConstraints(), pos.getCurrentLine()) || pos.a() == null) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new j(k().getCurrentConstraints(), productionHolder.e(), this.interruptsParagraph));
    }

    public final void f() {
        d(-1, dp0.b.a.DEFAULT);
    }

    @NotNull
    protected abstract List<dp0.d<T>> g();

    @NotNull
    protected final List<dp0.b> h() {
        return this.markersStack;
    }

    @NotNull
    protected final List<dp0.b> i() {
        return this.NO_BLOCKS;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    protected final cp0.b getStartConstraints() {
        return this.startConstraints;
    }

    @NotNull
    protected abstract T k();

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    protected final cp0.b getTopBlockConstraints() {
        return this.topBlockConstraints;
    }

    protected abstract void m(@NotNull c.a pos, @NotNull cp0.b constraints, @NotNull g productionHolder);

    @Nullable
    public final c.a o(@NotNull c.a pos) {
        boolean z;
        int iF;
        dp0.b bVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        q(pos);
        if (pos.getGlobalPos() >= this.nextInterestingPosForExistingMarkers) {
            n(pos);
            z = true;
        } else {
            z = false;
        }
        if (dp0.d.INSTANCE.a(pos, k().getCurrentConstraints()) && ((bVar = (dp0.b) CollectionsKt.lastOrNull(this.markersStack)) == null || bVar.f())) {
            Iterator<dp0.b> it = e(pos, this.productionHolder).iterator();
            while (it.hasNext()) {
                a(it.next());
                z = true;
            }
        }
        if (z) {
            this.nextInterestingPosForExistingMarkers = c(pos);
        }
        if ((pos.getLocalPos() != -1 && !dp0.d.INSTANCE.a(pos, k().getCurrentConstraints())) || (iF = cp0.c.f(k().getNextConstraints(), pos.getCurrentLine()) - pos.getLocalPos()) <= 0) {
            return pos.m(this.nextInterestingPosForExistingMarkers - pos.getGlobalPos());
        }
        if (pos.getLocalPos() != -1 && k().getNextConstraints().g() <= this.topBlockConstraints.g()) {
            m(pos, k().getNextConstraints(), this.productionHolder);
        }
        return pos.m(iF);
    }

    protected abstract void q(@NotNull c.a pos);
}
