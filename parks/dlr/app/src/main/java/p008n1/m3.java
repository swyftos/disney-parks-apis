package p008n1;

import androidx.collection.i0;
import androidx.collection.q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.d0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000  *\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J:\u0010\u001e\u001a\u00020\u00072\u001f\u0010\u001c\u001a\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\nJ#\u0010$\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\"\u00101\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/\"\u0004\b0\u0010\u0005¨\u00062"}, d2 = {"Ln1/m3;", "N", "Ln1/d;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "j", "k", "()V", "", "index", "count", "b", "(II)V", "from", "to", "f", "(III)V", "clear", "instance", "i", "(ILjava/lang/Object;)V", "h", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "value", "g", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "d", "applier", "Lv1/d0;", "rememberManager", "l", "(Ln1/d;Lv1/d0;)V", "Landroidx/collection/i0;", "a", "Landroidx/collection/i0;", "operations", "Landroidx/collection/q0;", "Landroidx/collection/q0;", "instances", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setCurrent", "current", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,567:1\n905#2:568\n1516#3:569\n1516#3:571\n65#4:570\n4788#5,4:572\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n*L\n345#1:568\n346#1:569\n404#1:571\n402#1:570\n459#1:572,4\n*E\n"})
public final class m3<N> implements d<N> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f19691e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i0 operations = new i0(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<Object> instances = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private N current;

    public m3(N n6) {
        this.current = n6;
    }

    @Override // p008n1.d
    public N a() {
        return this.current;
    }

    @Override // p008n1.d
    public void b(int index, int count) {
        this.operations.k(2);
        this.operations.k(index);
        this.operations.k(count);
    }

    @Override // p008n1.d
    public void clear() {
        this.operations.k(4);
    }

    @Override // p008n1.d
    public void d() {
        this.operations.k(8);
    }

    @Override // p008n1.d
    public void f(int from, int to, int count) {
        this.operations.k(3);
        this.operations.k(from);
        this.operations.k(to);
        this.operations.k(count);
    }

    @Override // p008n1.d
    public void g(@NotNull Function2<? super N, Object, Unit> block, @Nullable Object value) {
        this.operations.k(7);
        this.instances.n(block);
        this.instances.n(value);
    }

    @Override // p008n1.d
    public void h(int index, N instance) {
        this.operations.k(6);
        this.operations.k(index);
        this.instances.n(instance);
    }

    @Override // p008n1.d
    public void i(int index, N instance) {
        this.operations.k(5);
        this.operations.k(index);
        this.instances.n(instance);
    }

    @Override // p008n1.d
    public void j(N node) {
        this.operations.k(1);
        this.instances.n(node);
    }

    @Override // p008n1.d
    public void k() {
        this.operations.k(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(@NotNull d<N> applier, @NotNull d0 rememberManager) {
        Exception exc;
        int i6;
        int i7;
        i0 i0Var = this.operations;
        int i8 = i0Var._size;
        q0<Object> q0Var = this.instances;
        q0 q0Var2 = new q0(0, 1, null);
        applier.e();
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            int i11 = i9 + 1;
            try {
                try {
                    switch (i0Var.e(i9)) {
                        case 0:
                            applier.k();
                            i9 = i11;
                            break;
                        case 1:
                            int i12 = i10 + 1;
                            applier.j(q0Var.d(i10));
                            i10 = i12;
                            i9 = i11;
                            break;
                        case 2:
                            int i13 = i9 + 2;
                            i9 += 3;
                            applier.b(i0Var.e(i11), i0Var.e(i13));
                            break;
                        case 3:
                            int i14 = i9 + 2;
                            try {
                                int i15 = i9 + 3;
                                try {
                                    i9 += 4;
                                    applier.f(i0Var.e(i11), i0Var.e(i14), i0Var.e(i15));
                                } catch (Exception e6) {
                                    exc = e6;
                                    i6 = i15;
                                    throw new j(q0Var, q0Var2, i0Var, i6, exc);
                                }
                            } catch (Exception e7) {
                                exc = e7;
                                i6 = i14;
                            }
                            break;
                        case 4:
                            applier.clear();
                            i9 = i11;
                            break;
                        case 5:
                            i9 += 2;
                            i7 = i10 + 1;
                            applier.i(i0Var.e(i11), q0Var.d(i10));
                            i10 = i7;
                            break;
                        case 6:
                            i9 += 2;
                            try {
                                i7 = i10 + 1;
                                applier.h(i0Var.e(i11), q0Var.d(i10));
                                i10 = i7;
                            } catch (Exception e8) {
                                i6 = i9;
                                exc = e8;
                                throw new j(q0Var, q0Var2, i0Var, i6, exc);
                            }
                            break;
                        case 7:
                            int i16 = i10 + 1;
                            Object objD = q0Var.d(i10);
                            Intrinsics.checkNotNull(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            i10 += 2;
                            applier.g((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objD, 2), q0Var.d(i16));
                            i9 = i11;
                            break;
                        case 8:
                            Object objA = applier.a();
                            if (objA instanceof i) {
                                rememberManager.k((i) objA);
                            }
                            q0Var2.n(objA);
                            applier.d();
                            i9 = i11;
                            break;
                        default:
                            i9 = i11;
                            break;
                    }
                } catch (Exception e9) {
                    exc = e9;
                    i6 = i11;
                }
            } catch (Throwable th) {
                applier.c();
                throw th;
            }
        }
        if (!(i10 == q0Var.get_size())) {
            w.v("Applier operation size mismatch");
        }
        q0Var.u();
        i0Var.m();
        applier.c();
    }
}
