package yo0;

import bp0.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import yo0.e.a;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001/B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\f\u001a\u00060\nR\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0!H$¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\u00182\n\u0010\f\u001a\u00060\nR\u00020\u000bH$¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\u00182\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140!2\n\u0010\f\u001a\u00060\nR\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\b\u0018\u00010\nR\u00020\u000b2\n\u0010\f\u001a\u00060\nR\u00020\u000b¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0018¢\u0006\u0004\b1\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u00105R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010$R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u0014098\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u00106\u001a\u0004\b:\u0010$R\"\u0010?\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u00103\u001a\u0004\b<\u00105\"\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@R*\u0010D\u001a\u0018\u0012\b\u0012\u00060\nR\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010CR\u0014\u0010G\u001a\u00028\u00008$X¤\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lyo0/e;", "Lyo0/e$a;", "T", "", "Lyo0/g;", "productionHolder", "Lzo0/b;", "startConstraints", "<init>", "(Lyo0/g;Lzo0/b;)V", "Lyo0/c$a;", "Lyo0/c;", "pos", "", "c", "(Lyo0/c$a;)I", "", "n", "(Lyo0/c$a;)Z", "index", "Lap0/b;", "markerBlock", "Lap0/b$c;", "processingResult", "", "b", "(ILap0/b;Lap0/b$c;)V", "Lap0/b$a;", "childrenAction", "d", "(ILap0/b$a;)V", "p", "()V", "", "Lap0/d;", "g", "()Ljava/util/List;", "q", "(Lyo0/c$a;)V", "constraints", "m", "(Lyo0/c$a;Lzo0/b;Lyo0/g;)V", "e", "(Lyo0/c$a;Lyo0/g;)Ljava/util/List;", "o", "(Lyo0/c$a;)Lyo0/c$a;", "newMarkerBlock", "a", "(Lap0/b;)V", "f", "Lyo0/g;", "Lzo0/b;", "j", "()Lzo0/b;", "Ljava/util/List;", "i", "NO_BLOCKS", "", "h", "markersStack", "l", "setTopBlockConstraints", "(Lzo0/b;)V", "topBlockConstraints", "I", "nextInterestingPosForExistingMarkers", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "interruptsParagraph", "k", "()Lyo0/e$a;", "stateInfo", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat$assert$1\n*L\n1#1,200:1\n106#2,3:201\n110#2:205\n107#2,4:206\n106#3:204\n*S KotlinDebug\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor\n*L\n44#1:201,3\n44#1:205\n159#1:206,4\n44#1:204\n*E\n"})
public abstract class e<T extends a> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final g productionHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final zo0.b startConstraints;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<ap0.b> NO_BLOCKS;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<ap0.b> markersStack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private zo0.b topBlockConstraints;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int nextInterestingPosForExistingMarkers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function2<c.a, zo0.b, Boolean> interruptsParagraph;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, d2 = {"Lyo0/e$a;", "", "Lzo0/b;", "currentConstraints", "nextConstraints", "", "Lap0/b;", "markersStack", "<init>", "(Lzo0/b;Lzo0/b;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lzo0/b;", "()Lzo0/b;", "b", "c", "Ljava/util/List;", "Lbp0/j;", "d", "()Lbp0/j;", "paragraphBlock", "()Lap0/b;", "lastBlock", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor$StateInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n295#2,2:201\n*S KotlinDebug\n*F\n+ 1 MarkerProcessor.kt\norg/intellij/markdown/parser/MarkerProcessor$StateInfo\n*L\n180#1:201,2\n*E\n"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final zo0.b currentConstraints;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final zo0.b nextConstraints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List<ap0.b> markersStack;

        /* JADX WARN: Multi-variable type inference failed */
        public a(zo0.b currentConstraints, zo0.b nextConstraints, List<? extends ap0.b> markersStack) {
            Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
            Intrinsics.checkNotNullParameter(nextConstraints, "nextConstraints");
            Intrinsics.checkNotNullParameter(markersStack, "markersStack");
            this.currentConstraints = currentConstraints;
            this.nextConstraints = nextConstraints;
            this.markersStack = markersStack;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final zo0.b getCurrentConstraints() {
            return this.currentConstraints;
        }

        public final ap0.b b() {
            return (ap0.b) CollectionsKt.lastOrNull((List) this.markersStack);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final zo0.b getNextConstraints() {
            return this.nextConstraints;
        }

        public final j d() {
            Object next;
            Iterator<T> it = this.markersStack.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((ap0.b) next) instanceof j) {
                    return (j) next;
                }
            }
            next = null;
            return (j) next;
        }

        public boolean equals(Object other) {
            a aVar = other instanceof a ? (a) other : null;
            return aVar != null && Intrinsics.areEqual(this.currentConstraints, aVar.currentConstraints) && Intrinsics.areEqual(this.nextConstraints, aVar.nextConstraints) && Intrinsics.areEqual(this.markersStack, aVar.markersStack);
        }

        public int hashCode() {
            return (((this.currentConstraints.hashCode() * 37) + this.nextConstraints.hashCode()) * 37) + this.markersStack.hashCode();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lyo0/e$a;", "T", "Lyo0/c$a;", "Lyo0/c;", "position", "Lzo0/b;", "constraints", "", "a", "(Lyo0/c$a;Lzo0/b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0})
    static final class b extends Lambda implements Function2<c.a, zo0.b, Boolean> {
        final /* synthetic */ e<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e<T> eVar) {
            super(2);
            this.a = eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(c.a position, zo0.b constraints) {
            boolean z;
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            Iterator<ap0.d<T>> it = this.a.g().iterator();
            while (it.hasNext()) {
                if (it.next().b(position, constraints)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    public e(g productionHolder, zo0.b startConstraints) {
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(startConstraints, "startConstraints");
        this.productionHolder = productionHolder;
        this.startConstraints = startConstraints;
        this.NO_BLOCKS = CollectionsKt.emptyList();
        this.markersStack = new ArrayList();
        this.topBlockConstraints = startConstraints;
        this.nextInterestingPosForExistingMarkers = -1;
        this.interruptsParagraph = new b(this);
    }

    private final void b(int index, ap0.b markerBlock, ap0.b.c processingResult) {
        d(index, processingResult.getChildrenAction());
        if (markerBlock.a(processingResult.getSelfAction())) {
            this.markersStack.remove(index);
            p();
        }
    }

    private final int c(c.a pos) {
        ap0.b bVar = (ap0.b) CollectionsKt.lastOrNull((List) this.markersStack);
        int iD = bVar != null ? bVar.d(pos) : pos.g();
        return iD == -1 ? IntCompanionObject.MAX_VALUE : iD;
    }

    private final void d(int index, ap0.b.a childrenAction) {
        if (childrenAction != ap0.b.a.NOTHING) {
            for (int size = this.markersStack.size() - 1; size > index; size--) {
                boolean zA = this.markersStack.get(size).a(childrenAction);
                xo0.a aVar = xo0.a.a;
                if (!zA) {
                    throw new no0.d("If closing action is not NOTHING, marker should be gone");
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
                ap0.b bVar = this.markersStack.get(size);
                ap0.b.c cVarE = bVar.e(pos, k().getCurrentConstraints());
                if (Intrinsics.areEqual(cVarE, ap0.b.c.INSTANCE.c())) {
                    continue;
                } else {
                    b(size, bVar, cVarE);
                    if (cVarE.getEventAction() == ap0.b.EnumC0007b.CANCEL) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void p() {
        this.topBlockConstraints = this.markersStack.isEmpty() ? this.startConstraints : ((ap0.b) CollectionsKt.last((List) this.markersStack)).getConstraints();
    }

    public final void a(ap0.b newMarkerBlock) {
        Intrinsics.checkNotNullParameter(newMarkerBlock, "newMarkerBlock");
        this.markersStack.add(newMarkerBlock);
        p();
    }

    public List<ap0.b> e(c.a pos, g productionHolder) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        xo0.a aVar = xo0.a.a;
        if (!ap0.d.INSTANCE.a(pos, k().getCurrentConstraints())) {
            throw new no0.d("");
        }
        Iterator<ap0.d<T>> it = g().iterator();
        while (it.hasNext()) {
            List<ap0.b> listA = it.next().a(pos, productionHolder, k());
            if (!listA.isEmpty()) {
                return listA;
            }
        }
        return (pos.getLocalPos() < zo0.c.f(k().getNextConstraints(), pos.getCurrentLine()) || pos.a() == null) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new j(k().getCurrentConstraints(), productionHolder.e(), this.interruptsParagraph));
    }

    public final void f() {
        d(-1, ap0.b.a.DEFAULT);
    }

    protected abstract List<ap0.d<T>> g();

    protected final List<ap0.b> h() {
        return this.markersStack;
    }

    protected final List<ap0.b> i() {
        return this.NO_BLOCKS;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    protected final zo0.b getStartConstraints() {
        return this.startConstraints;
    }

    protected abstract T k();

    /* JADX INFO: renamed from: l, reason: from getter */
    protected final zo0.b getTopBlockConstraints() {
        return this.topBlockConstraints;
    }

    protected abstract void m(c.a pos, zo0.b constraints, g productionHolder);

    public final c.a o(c.a pos) {
        boolean z;
        int iF;
        ap0.b bVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        q(pos);
        if (pos.getGlobalPos() >= this.nextInterestingPosForExistingMarkers) {
            n(pos);
            z = true;
        } else {
            z = false;
        }
        if (ap0.d.INSTANCE.a(pos, k().getCurrentConstraints()) && ((bVar = (ap0.b) CollectionsKt.lastOrNull((List) this.markersStack)) == null || bVar.f())) {
            Iterator<ap0.b> it = e(pos, this.productionHolder).iterator();
            while (it.hasNext()) {
                a(it.next());
                z = true;
            }
        }
        if (z) {
            this.nextInterestingPosForExistingMarkers = c(pos);
        }
        if ((pos.getLocalPos() != -1 && !ap0.d.INSTANCE.a(pos, k().getCurrentConstraints())) || (iF = zo0.c.f(k().getNextConstraints(), pos.getCurrentLine()) - pos.getLocalPos()) <= 0) {
            return pos.m(this.nextInterestingPosForExistingMarkers - pos.getGlobalPos());
        }
        if (pos.getLocalPos() != -1 && k().getNextConstraints().h() <= this.topBlockConstraints.h()) {
            m(pos, k().getNextConstraints(), this.productionHolder);
        }
        return pos.m(iF);
    }

    protected abstract void q(c.a pos);
}
