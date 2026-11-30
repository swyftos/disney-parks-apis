package p009o0;

import androidx.collection.q0;
import e0.d;
import e0.e;
import e0.g;
import e0.h;
import e0.k;
import e0.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.j;
import p008k1.h3;
import p008k1.m1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lo0/t2;", "", "Le0/k;", "interactionSource", "<init>", "(Le0/k;)V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Le0/k;", "", "b", "I", "Focused", "c", "Hovered", "d", "Pressed", "Lk1/m1;", "Lk1/m1;", "interactionState", "", "f", "()Z", "isFocused", "g", "isHovered", "h", "isPressed", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n*L\n1#1,70:1\n1516#2:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver\n*L\n36#1:71\n*E\n"})
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k interactionSource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int Focused = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int Hovered = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int Pressed = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m1 interactionState = h3.a(0);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,70:1\n287#2,6:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n*L\n50#1:71,6\n*E\n"})
    static final class a<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0<e0.j> f20458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t2 f20459b;

        a(q0<e0.j> q0Var, t2 t2Var) {
            this.f20458a = q0Var;
            this.f20459b = t2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(e0.j jVar, Continuation<? super Unit> continuation) {
            int i6;
            if ((jVar instanceof g) || (jVar instanceof d) || (jVar instanceof o.b)) {
                this.f20458a.n(jVar);
            } else if (jVar instanceof h) {
                this.f20458a.z(((h) jVar).getEnter());
            } else if (jVar instanceof e) {
                this.f20458a.z(((e) jVar).getFocus());
            } else if (jVar instanceof o.c) {
                this.f20458a.z(((o.c) jVar).getPress());
            } else if (jVar instanceof o.a) {
                this.f20458a.z(((o.a) jVar).getPress());
            }
            q0<e0.j> q0Var = this.f20458a;
            t2 t2Var = this.f20459b;
            Object[] objArr = q0Var.content;
            int i7 = q0Var._size;
            int i8 = 0;
            for (int i9 = 0; i9 < i7; i9++) {
                e0.j jVar2 = (e0.j) objArr[i9];
                if (jVar2 instanceof g) {
                    i6 = t2Var.Hovered;
                } else if (jVar2 instanceof d) {
                    i6 = t2Var.Focused;
                } else {
                    if (jVar2 instanceof o.b) {
                        i6 = t2Var.Pressed;
                    }
                }
                i8 |= i6;
            }
            this.f20459b.interactionState.g(i8);
            return Unit.INSTANCE;
        }
    }

    public t2(k kVar) {
        this.interactionSource = kVar;
    }

    public final Object e(Continuation<? super Unit> continuation) {
        Object objCollect = this.interactionSource.c().collect(new a(new q0(0, 1, null), this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final boolean f() {
        return (this.Focused & this.interactionState.c()) != 0;
    }

    public final boolean g() {
        return (this.Hovered & this.interactionState.c()) != 0;
    }

    public final boolean h() {
        return (this.Pressed & this.interactionState.c()) != 0;
    }
}
