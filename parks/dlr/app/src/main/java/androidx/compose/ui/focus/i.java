package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR$\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR$\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR$\u0010 \u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR$\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rRF\u0010,\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+RF\u0010/\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "", "i", "()Z", "e", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/k;", "_", "getNext", "()Landroidx/compose/ui/focus/k;", "setNext", "(Landroidx/compose/ui/focus/k;)V", "next", "f", "setPrevious", "previous", "c", "setUp", "up", "d", "setDown", "down", "b", "setLeft", "left", "a", "setRight", "right", "getStart", "setStart", "start", "g", "setEnd", "end", "Lkotlin/Function1;", "Lg2/c;", "", "Lkotlin/ExtensionFunctionType;", "j", "()Lkotlin/jvm/functions/Function1;", "h", "(Lkotlin/jvm/functions/Function1;)V", "onEnter", "k", "l", "onExit", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface i {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/c;", "", "a", "(Lg2/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<g2.c, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f5003l = new a();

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
        public static final b f5004l = new b();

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

    @NotNull
    default k a() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k b() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k c() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k d() {
        return k.INSTANCE.b();
    }

    void e(boolean z5);

    @NotNull
    default k f() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k g() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k getNext() {
        return k.INSTANCE.b();
    }

    @NotNull
    default k getStart() {
        return k.INSTANCE.b();
    }

    default void h(@NotNull Function1<? super g2.c, Unit> function1) {
    }

    boolean i();

    @NotNull
    default Function1<g2.c, Unit> j() {
        return a.f5003l;
    }

    @NotNull
    default Function1<g2.c, Unit> k() {
        return b.f5004l;
    }

    default void l(@NotNull Function1<? super g2.c, Unit> function1) {
    }
}
