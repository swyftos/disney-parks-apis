package p009p0;

import h2.g;
import j3.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d\"\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lp0/z4;", "", "Lj3/b3;", "value", "Lx2/r;", "innerTextFieldCoordinates", "decorationBoxCoordinates", "<init>", "(Lj3/b3;Lx2/r;Lx2/r;)V", "Lh2/e;", "a", "(J)J", "position", "", "coerceInVisibleBounds", "", "d", "(JZ)I", "offset", "g", "(J)Z", "j", "k", "Lj3/b3;", "f", "()Lj3/b3;", "b", "Lx2/r;", "c", "()Lx2/r;", "i", "(Lx2/r;)V", "h", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayoutResultProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n30#2:134\n53#3,3:135\n70#3:139\n70#3:142\n60#3:145\n60#3:148\n69#4:138\n69#4:141\n65#4:144\n65#4:147\n22#5:140\n22#5:143\n22#5:146\n22#5:149\n1#6:150\n*S KotlinDebug\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n*L\n60#1:134\n60#1:135,3\n61#1:139\n75#1:142\n76#1:145\n77#1:148\n61#1:138\n75#1:141\n76#1:144\n77#1:147\n61#1:140\n75#1:143\n76#1:146\n77#1:149\n*E\n"})
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextLayoutResult value;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r innerTextFieldCoordinates;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r decorationBoxCoordinates;

    public z4(@NotNull TextLayoutResult textLayoutResult, @Nullable r rVar, @Nullable r rVar2) {
        this.value = textLayoutResult;
        this.innerTextFieldCoordinates = rVar;
        this.decorationBoxCoordinates = rVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    private final long a(long j6) {
        g gVarA;
        r rVar = this.innerTextFieldCoordinates;
        if (rVar == null) {
            gVarA = g.INSTANCE.a();
        } else {
            if (rVar.t()) {
                r rVar2 = this.decorationBoxCoordinates;
                gVarA = null;
                if (rVar2 != null) {
                    gVarA = r.L(rVar2, rVar, false, 2, null);
                }
            } else {
                gVarA = g.INSTANCE.a();
            }
            if (gVarA == null) {
                gVarA = g.INSTANCE.a();
            }
        }
        return a5.b(j6, gVarA);
    }

    public static /* synthetic */ int e(z4 z4Var, long j6, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        return z4Var.d(j6, z5);
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final r getDecorationBoxCoordinates() {
        return this.decorationBoxCoordinates;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final r getInnerTextFieldCoordinates() {
        return this.innerTextFieldCoordinates;
    }

    public final int d(long position, boolean coerceInVisibleBounds) {
        if (coerceInVisibleBounds) {
            position = a(position);
        }
        return this.value.x(j(position));
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextLayoutResult getValue() {
        return this.value;
    }

    public final boolean g(long offset) {
        long j6 = j(a(offset));
        int iR = this.value.r(Float.intBitsToFloat((int) (4294967295L & j6)));
        int i6 = (int) (j6 >> 32);
        return Float.intBitsToFloat(i6) >= this.value.s(iR) && Float.intBitsToFloat(i6) <= this.value.t(iR);
    }

    public final void h(@Nullable r rVar) {
        this.decorationBoxCoordinates = rVar;
    }

    public final void i(@Nullable r rVar) {
        this.innerTextFieldCoordinates = rVar;
    }

    public final long j(long offset) {
        r rVar;
        r rVar2 = this.innerTextFieldCoordinates;
        if (rVar2 != null) {
            if (!rVar2.t()) {
                rVar2 = null;
            }
            if (rVar2 != null && (rVar = this.decorationBoxCoordinates) != null) {
                r rVar3 = rVar.t() ? rVar : null;
                if (rVar3 != null) {
                    return rVar2.b0(rVar3, offset);
                }
            }
        }
        return offset;
    }

    public final long k(long offset) {
        r rVar;
        r rVar2 = this.innerTextFieldCoordinates;
        if (rVar2 != null) {
            if (!rVar2.t()) {
                rVar2 = null;
            }
            if (rVar2 != null && (rVar = this.decorationBoxCoordinates) != null) {
                r rVar3 = rVar.t() ? rVar : null;
                if (rVar3 != null) {
                    return rVar3.b0(rVar2, offset);
                }
            }
        }
        return offset;
    }

    public /* synthetic */ z4(TextLayoutResult textLayoutResult, r rVar, r rVar2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutResult, (i6 & 2) != 0 ? null : rVar, (i6 & 4) != 0 ? null : rVar2);
    }
}
