package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001a\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0019\u0010\u0012R\"\u0010\u001c\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\"\u0010\u001e\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\"\u0010!\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b \u0010\u0012R\"\u0010%\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u000e\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\"\u0010'\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b&\u0010\u0012R3\u00100\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(¢\u0006\u0002\b+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b\"\u0010/R3\u00103\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(¢\u0006\u0002\b+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b1\u0010.\"\u0004\b2\u0010/¨\u00064"}, d2 = {"Landroidx/compose/ui/focus/j;", "Landroidx/compose/ui/focus/i;", "<init>", "()V", "", "a", "Z", "i", "()Z", "e", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/k;", "b", "Landroidx/compose/ui/focus/k;", "getNext", "()Landroidx/compose/ui/focus/k;", "setNext", "(Landroidx/compose/ui/focus/k;)V", "next", "c", "f", "setPrevious", "previous", "d", "setUp", "up", "setDown", "down", "setLeft", "left", "g", "setRight", "right", "h", "getStart", "setStart", "start", "setEnd", "end", "Lkotlin/Function1;", "Lg2/c;", "", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "onEnter", "k", "l", "onExit", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean canFocus = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k next;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k previous;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k up;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k down;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k left;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k right;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k start;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k end;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super g2.c, Unit> onEnter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super g2.c, Unit> onExit;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/c;", "", "a", "(Lg2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<g2.c, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5016l = new a();

        a() {
            super(1);
        }

        public final void a(g2.c cVar) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g2.c) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/c;", "", "a", "(Lg2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<g2.c, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f5017l = new b();

        b() {
            super(1);
        }

        public final void a(g2.c cVar) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g2.c) obj);
            return Unit.INSTANCE;
        }
    }

    public j() {
        k.Companion companion = k.INSTANCE;
        this.next = companion.b();
        this.previous = companion.b();
        this.up = companion.b();
        this.down = companion.b();
        this.left = companion.b();
        this.right = companion.b();
        this.start = companion.b();
        this.end = companion.b();
        this.onEnter = a.f5016l;
        this.onExit = b.f5017l;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public k getRight() {
        return this.right;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public k getLeft() {
        return this.left;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public k getUp() {
        return this.up;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public k getDown() {
        return this.down;
    }

    @Override // androidx.compose.ui.focus.i
    public void e(boolean z5) {
        this.canFocus = z5;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public k getPrevious() {
        return this.previous;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public k getEnd() {
        return this.end;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    public k getNext() {
        return this.next;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    public k getStart() {
        return this.start;
    }

    @Override // androidx.compose.ui.focus.i
    public void h(@NotNull Function1<? super g2.c, Unit> function1) {
        this.onEnter = function1;
    }

    @Override // androidx.compose.ui.focus.i
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getCanFocus() {
        return this.canFocus;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    public Function1<g2.c, Unit> j() {
        return this.onEnter;
    }

    @Override // androidx.compose.ui.focus.i
    @NotNull
    public Function1<g2.c, Unit> k() {
        return this.onExit;
    }

    @Override // androidx.compose.ui.focus.i
    public void l(@NotNull Function1<? super g2.c, Unit> function1) {
        this.onExit = function1;
    }
}
