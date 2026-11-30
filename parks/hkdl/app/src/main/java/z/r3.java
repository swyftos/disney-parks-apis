package z;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lz/s;", "V", "Lz/q3;", "", "playTimeMillis", "start", "end", "startVelocity", "g", "(Lz/q3;JLz/s;Lz/s;Lz/s;)Lz/s;", "Lz/t3;", "playTime", "e", "(Lz/t3;J)J", "visibilityThreshold", "", "dampingRatio", "stiffness", "Lz/u;", "f", "(Lz/s;FF)Lz/u;", "", "a", "[I", "EmptyIntArray", "", "b", "[F", "EmptyFloatArray", "Lz/w;", "c", "Lz/w;", "EmptyArcSpline", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1038:1\n119#2,10:1039\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt\n*L\n187#1:1039,10\n*E\n"})
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f24388a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f24389b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w f24390c = new w(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"z/r3$a", "Lz/u;", "", "index", "Lz/l0;", "a", "(I)Lz/l0;", "", "[Lz/l0;", "anims", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l0[] anims;

        /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
        a(s sVar, float f6, float f7) {
            int size = sVar.getSize();
            l0[] l0VarArr = new l0[size];
            for (int i6 = 0; i6 < size; i6++) {
                l0VarArr[i6] = new l0(f6, f7, sVar.a(i6));
            }
            this.anims = l0VarArr;
        }

        @Override // z.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 get(int index) {
            return this.anims[index];
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"z/r3$b", "Lz/u;", "", "index", "Lz/l0;", "a", "(I)Lz/l0;", "Lz/l0;", "anim", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final l0 anim;

        b(float f6, float f7) {
            this.anim = new l0(f6, f7, 0.0f, 4, null);
        }

        @Override // z.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 get(int index) {
            return this.anim;
        }
    }

    public static final long e(t3<?> t3Var, long j6) {
        long delayMillis = j6 - ((long) t3Var.getDelayMillis());
        long jC = t3Var.getDurationMillis();
        if (delayMillis < 0) {
            delayMillis = 0;
        }
        return delayMillis > jC ? jC : delayMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <V extends s> u f(V v6, float f6, float f7) {
        return v6 != null ? new a(v6, f6, f7) : new b(f6, f7);
    }

    public static final <V extends s> V g(q3<V> q3Var, long j6, V v6, V v7, V v8) {
        return (V) q3Var.e(j6 * 1000000, v6, v7, v8);
    }
}
