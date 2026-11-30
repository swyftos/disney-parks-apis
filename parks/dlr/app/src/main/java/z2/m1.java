package z2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lz2/m1;", "Lz2/s1;", "Lz2/k1;", "observerNode", "<init>", "(Lz2/k1;)V", "a", "Lz2/k1;", "b", "()Lz2/k1;", "", "p0", "()Z", "isValidOwnerScope", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m1 implements s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f23406c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Function1<m1, Unit> f23407d = a.f23409l;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k1 observerNode;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/m1;", "it", "", "a", "(Lz2/m1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<m1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f23409l = new a();

        a() {
            super(1);
        }

        public final void a(m1 m1Var) {
            if (m1Var.p0()) {
                m1Var.getObserverNode().p1();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((m1) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: z2.m1$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lz2/m1$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Lz2/m1;", "", "OnObserveReadsChanged", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Function1<m1, Unit> a() {
            return m1.f23407d;
        }

        private Companion() {
        }
    }

    public m1(@NotNull k1 k1Var) {
        this.observerNode = k1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final k1 getObserverNode() {
        return this.observerNode;
    }

    @Override // z2.s1
    public boolean p0() {
        return this.observerNode.getNode().getIsAttached();
    }
}
