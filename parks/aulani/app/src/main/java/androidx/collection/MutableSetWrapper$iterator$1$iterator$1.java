package androidx.collection;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: compiled from: ScatterSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1188}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
final class MutableSetWrapper$iterator$1$iterator$1<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MutableSetWrapper<E> this$0;
    final /* synthetic */ MutableSetWrapper.AnonymousClass1 this$1;

    MutableSetWrapper$iterator$1$iterator$1(MutableSetWrapper<E> r1, MutableSetWrapper.AnonymousClass1 r2, Continuation<? super MutableSetWrapper$iterator$1$iterator$1> r3) {
        this.this$0 = r1;
        this.this$1 = r2;
        super(2, r3);
    }

    public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
        Continuation<Unit> r0 = new MutableSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, r4);
        r0.L$0 = r3;
        return r0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((SequenceScope) r1, (Continuation) r2);
    }

    public final Object invoke(SequenceScope<? super E> r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0060 -> B:23:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0062 -> B:14:0x0076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007f -> B:20:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:20:0x00aa). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object r22) {
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = this.label;
        if (r2 == 0) goto L8;
        if (r2 != 1) goto L7;
        int r3 = this.I$3;
        int r6 = this.I$2;
        long r7 = this.J$0;
        int r9 = this.I$1;
        int r10 = this.I$0;
        long[] r11 = (long[]) this.L$3;
        MutableSetWrapper<E> r12 = (MutableSetWrapper) this.L$2;
        MutableSetWrapper.AnonymousClass1 r13 = (MutableSetWrapper.AnonymousClass1) this.L$1;
        SequenceScope r14 = (SequenceScope) this.L$0;
        ResultKt.throwOnFailure(r22);
    L20:
        r7 = r7 >> 8;
        r3 = r3 + 1;
    L14:
        if (r3 < r6) goto L16;
        if (r6 != 8) goto L26;
        int r4 = r10;
        int r15 = r9;
        int r16 = r4;
        long[] r8 = r11;
        MutableSetWrapper<E> r17 = r12;
        MutableSetWrapper.AnonymousClass1 r18 = r13;
        SequenceScope r5 = r14;
    L23:
        if (r15 == r16) goto L26;
        r15 = r15 + 1;
    L11:
        long r19 = r8[r15];
        if (((((~r19) << 7) & r19) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r110 = 8 - ((~(r15 - r16)) >>> 31);
        int r111 = r15;
        r10 = r16;
        r9 = r111;
        r14 = r5;
        r3 = 0;
        r11 = r8;
        r12 = r17;
        r6 = r110;
        r13 = r18;
        r7 = r19;
    L26:
        return Unit.INSTANCE;
    L16:
        if ((255 & r7) >= 128) goto L20;
        int r112 = (r9 << 3) + r3;
        r13.setCurrent(r112);
        Object r20 = MutableSetWrapper.access$getParent$p(r12).elements[r112];
        this.L$0 = r14;
        this.L$1 = r13;
        this.L$2 = r12;
        this.L$3 = r11;
        this.I$0 = r10;
        this.I$1 = r9;
        this.J$0 = r7;
        this.I$2 = r6;
        this.I$3 = r3;
        this.label = 1;
        if (r14.yield(r20, this) != r1) goto L20;
        return r1;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.throwOnFailure(r22);
        r5 = (SequenceScope) this.L$0;
        MutableScatterSet r21 = MutableSetWrapper.access$getParent$p(this.this$0);
        r18 = this.this$1;
        r17 = this.this$0;
        r8 = r21.metadata;
        r16 = r8.length - 2;
        if (r16 < 0) goto L26;
        r15 = 0;
        goto L11
    }
}
