package p001d0;

import g0.e;
import h2.g;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ld0/r;", "", "<init>", "()V", "Ld0/v$a;", "request", "", "d", "(Ld0/v$a;)Z", "", "f", "", "cause", "c", "(Ljava/lang/Throwable;)V", "Lp1/c;", "a", "Lp1/c;", "requests", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewRequestPriorityQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,137:1\n1107#2:138\n1085#2,2:139\n516#3:141\n48#3:142\n472#3:143\n472#3:144\n448#3,8:145\n48#3:153\n472#3:154\n519#3:155\n44#3:156\n588#3:157\n472#3:158\n516#3:161\n13409#4,2:159\n51#5,4:162\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n*L\n43#1:138\n43#1:139,2\n48#1:141\n72#1:142\n73#1:143\n92#1:144\n108#1:145,8\n112#1:153\n113#1:154\n120#1:155\n122#1:156\n133#1:157\n133#1:158\n134#1:161\n133#1:159,2\n134#1:162,4\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10921b = c.f21058d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c<v.a> requests = new c<>(new v.a[16], 0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(r rVar, v.a aVar, Throwable th) {
        rVar.requests.s(aVar);
        return Unit.INSTANCE;
    }

    public final void c(@Nullable Throwable cause) {
        c<v.a> cVar = this.requests;
        int size = cVar.getSize();
        n[] nVarArr = new n[size];
        for (int i6 = 0; i6 < size; i6++) {
            nVarArr[i6] = cVar.content[i6].a();
        }
        for (int i7 = 0; i7 < size; i7++) {
            nVarArr[i7].cancel(cause);
        }
        if (this.requests.getSize() == 0) {
            return;
        }
        e.c("uncancelled requests present");
    }

    public final boolean d(@NotNull final v.a request) {
        g gVar = (g) request.b().invoke();
        if (gVar == null) {
            n<Unit> nVarA = request.a();
            Result.Companion companion = Result.Companion;
            nVarA.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            return false;
        }
        request.a().v(new Function1() { // from class: d0.q
            public final Object invoke(Object obj) {
                return r.e(this.f10919a, request, (Throwable) obj);
            }
        });
        IntRange intRangeUntil = RangesKt.until(0, this.requests.getSize());
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first <= last) {
            while (true) {
                g gVar2 = (g) this.requests.content[last].b().invoke();
                if (gVar2 != null) {
                    g gVarP = gVar.p(gVar2);
                    if (!Intrinsics.areEqual(gVarP, gVar)) {
                        if (!Intrinsics.areEqual(gVarP, gVar2)) {
                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                            int size = this.requests.getSize() - 1;
                            if (size <= last) {
                                while (true) {
                                    this.requests.content[last].a().cancel(cancellationException);
                                    if (size == last) {
                                        break;
                                    }
                                    size++;
                                }
                            }
                        }
                    } else {
                        this.requests.a(last + 1, request);
                        return true;
                    }
                }
                if (last != first) {
                    last--;
                }
            }
        }
        this.requests.a(0, request);
        return true;
    }

    public final void f() {
        IntRange intRangeUntil = RangesKt.until(0, this.requests.getSize());
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first <= last) {
            while (true) {
                this.requests.content[first].a().resumeWith(Result.constructor-impl(Unit.INSTANCE));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.requests.j();
    }
}
