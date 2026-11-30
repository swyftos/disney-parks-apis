package a0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0012\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"La0/x0;", "T", "La0/d0;", "La0/x0$b;", "config", "<init>", "(La0/x0$b;)V", "La0/s;", "V", "La0/w2;", "converter", "La0/a4;", "f", "(La0/w2;)La0/a4;", "a", "La0/x0$b;", "getConfig", "()La0/x0$b;", "b", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1072:1\n382#2,4:1073\n354#2,6:1077\n364#2,3:1084\n367#2,9:1088\n386#2:1097\n425#2:1098\n425#2:1099\n1399#3:1083\n1270#3:1087\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n*L\n644#1:1073,4\n644#1:1077,6\n644#1:1084,3\n644#1:1088,9\n644#1:1097\n654#1:1098\n657#1:1099\n644#1:1083\n644#1:1087\n*E\n"})
public final class x0<T> implements d0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b<T> config;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"La0/x0$a;", "T", "La0/w0;", "value", "La0/e0;", "easing", "La0/v;", "arcMode", "<init>", "(Ljava/lang/Object;La0/e0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "I", "d", "setArcMode-Rur9ykg$animation_core", "(I)V", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<T> extends w0<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int arcMode;

        public /* synthetic */ a(Object obj, e0 e0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, e0Var, i6);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getArcMode() {
            return this.arcMode;
        }

        public boolean equals(@Nullable Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(aVar.b(), b()) && Intrinsics.areEqual(aVar.getEasing(), getEasing()) && v.c(aVar.arcMode, this.arcMode);
        }

        public int hashCode() {
            T tB = b();
            return ((((tB != null ? tB.hashCode() : 0) * 31) + v.d(this.arcMode)) * 31) + getEasing().hashCode();
        }

        public /* synthetic */ a(Object obj, e0 e0Var, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i7 & 2) != 0 ? g0.e() : e0Var, (i7 & 4) != 0 ? v.INSTANCE.a() : i6, null);
        }

        private a(T t5, e0 e0Var, int i6) {
            super(t5, e0Var, null);
            this.arcMode = i6;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0096\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"La0/x0$b;", "T", "La0/y0;", "La0/x0$a;", "<init>", "()V", "", "timeStamp", "f", "(Ljava/lang/Object;I)La0/x0$a;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1072:1\n1#2:1073\n26#3:1074\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n*L\n594#1:1074\n*E\n"})
    public static final class b<T> extends y0<T, a<T>> {
        public b() {
            super(null);
        }

        @NotNull
        public a<T> f(T t5, int i6) {
            a<T> aVar = new a<>(t5, null, 0, 6, null);
            c().r(i6, aVar);
            return aVar;
        }
    }

    public x0(@NotNull b<T> bVar) {
        this.config = bVar;
    }

    @Override // a0.h0, a0.k
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public <V extends s> a4<V> a(@NotNull w2<T, V> converter) {
        long[] jArr;
        int[] iArr;
        androidx.collection.i0 i0Var = new androidx.collection.i0(this.config.c().get_size() + 2);
        androidx.collection.j0 j0Var = new androidx.collection.j0(this.config.c().get_size());
        androidx.collection.j0<a<T>> j0VarC = this.config.c();
        int[] iArr2 = j0VarC.keys;
        Object[] objArr = j0VarC.values;
        long[] jArr2 = j0VarC.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j6 = jArr2[i6];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((255 & j6) < 128) {
                            int i10 = (i6 << 3) + i9;
                            int i11 = iArr2[i10];
                            a aVar = (a) objArr[i10];
                            i0Var.k(i11);
                            j0Var.r(i11, new VectorizedKeyframeSpecElementInfo((s) converter.a().invoke(aVar.b()), aVar.getEasing(), aVar.getArcMode(), null));
                        }
                        j6 >>= i7;
                        i9++;
                        i7 = i7;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        }
        if (!this.config.c().a(0)) {
            i0Var.j(0, 0);
        }
        if (!this.config.c().a(this.config.getDurationMillis())) {
            i0Var.k(this.config.getDurationMillis());
        }
        i0Var.s();
        return new a4<>(i0Var, j0Var, this.config.getDurationMillis(), this.config.getDelayMillis(), g0.e(), v.INSTANCE.a(), null);
    }
}
