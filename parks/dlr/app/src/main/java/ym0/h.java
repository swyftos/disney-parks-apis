package ym0;

import com.disney.wdpro.dash.dao.f0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g2;
import kotlinx.coroutines.l2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010!\u001a\u00020\u00032#\u0010 \u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u001dH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096A¢\u0006\u0004\b%\u0010$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0096\u0003¢\u0006\u0004\b)\u0010*R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010-R\u0014\u00102\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00028\u0000038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00105¨\u00069"}, d2 = {"Lym0/h;", "E", "Lkotlinx/coroutines/a;", "", "Lym0/g;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lym0/g;ZZ)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "cancel", "(Ljava/util/concurrent/CancellationException;)V", "", "J", "(Ljava/lang/Throwable;)V", "element", "p", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lym0/k;", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "o", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "handler", "d", "(Lkotlin/jvm/functions/Function1;)V", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "g", "()Ljava/lang/Object;", "Lym0/i;", "iterator", "()Lym0/i;", "Lym0/g;", "V0", "()Lym0/g;", "U0", "channel", "i", "()Z", "isClosedForSend", "Lfn0/g;", "k", "()Lfn0/g;", "onReceive", "f", "onReceiveCatching", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,39:1\n732#2,3:40\n732#2,3:43\n732#2,3:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n17#1:40,3\n23#1:43,3\n30#1:46,3\n*E\n"})
public class h<E> extends kotlinx.coroutines.a<Unit> implements g<E> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final g<E> _channel;

    public h(@NotNull CoroutineContext coroutineContext, @NotNull g<E> gVar, boolean z, boolean z2) {
        super(coroutineContext, z, z2);
        this._channel = gVar;
    }

    @Override // kotlinx.coroutines.l2
    public void J(@NotNull Throwable cause) {
        CancellationException cancellationExceptionJ0 = l2.J0(this, cause, null, 1, null);
        this._channel.cancel(cancellationExceptionJ0);
        G(cancellationExceptionJ0);
    }

    @NotNull
    public final g<E> U0() {
        return this;
    }

    @NotNull
    protected final g<E> V0() {
        return this._channel;
    }

    @Override // kotlinx.coroutines.l2, kotlinx.coroutines.f2
    public final void cancel(@Nullable CancellationException cause) {
        if (isCancelled()) {
            return;
        }
        if (cause == null) {
            cause = new g2(N(), null, this);
        }
        J(cause);
    }

    @Override // ym0.y
    public void d(@NotNull Function1<? super Throwable, Unit> handler) {
        this._channel.d(handler);
    }

    @Override // ym0.y
    @NotNull
    public Object e(E element) {
        return this._channel.e(element);
    }

    @Override // ym0.x
    @NotNull
    public fn0.g<k<E>> f() {
        return this._channel.f();
    }

    @Override // ym0.x
    @NotNull
    public Object g() {
        return this._channel.g();
    }

    @Override // ym0.x
    @Nullable
    public Object h(@NotNull Continuation<? super k<? extends E>> continuation) {
        Object objH = this._channel.h(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objH;
    }

    @Override // ym0.y
    public boolean i() {
        return this._channel.i();
    }

    @Override // ym0.x
    @NotNull
    public i<E> iterator() {
        return this._channel.iterator();
    }

    @Override // ym0.x
    @NotNull
    public fn0.g<E> k() {
        return this._channel.k();
    }

    @Override // ym0.x
    @Nullable
    public Object l(@NotNull Continuation<? super E> continuation) {
        return this._channel.l(continuation);
    }

    @Override // ym0.y
    public boolean o(@Nullable Throwable cause) {
        return this._channel.o(cause);
    }

    @Override // ym0.y
    @Nullable
    public Object p(E e, @NotNull Continuation<? super Unit> continuation) {
        return this._channel.p(e, continuation);
    }
}
