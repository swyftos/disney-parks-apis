package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB*\b\u0002\u0012\u001f\u0010\u0006\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/i0;", "Landroidx/compose/ui/layout/b0;", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "()V", "coordinate", "Lx2/r;", "sourceCoordinates", "targetCoordinates", "a", "(FLx2/r;Lx2/r;)F", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRuler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/VerticalRuler\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,164:1\n59#2:165\n90#3:166\n53#3,3:168\n60#3:172\n30#4:167\n65#5:171\n22#6:173\n*S KotlinDebug\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/VerticalRuler\n*L\n60#1:165\n60#1:166\n60#1:168,3\n61#1:172\n60#1:167\n61#1:171\n61#1:173\n*E\n"})
public final class i0 extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.compose.ui.layout.i0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\t\u0010\bJ;\u0010\u0012\u001a\u00020\u00052,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/layout/i0$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/i0;", "rulers", "b", "([Landroidx/compose/ui/layout/i0;)Landroidx/compose/ui/layout/i0;", "c", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ParameterName;", "name", "defaultValue", "Lkotlin/ExtensionFunctionType;", "calculation", "a", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/i0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.i0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "defaultValue", "a", "(Landroidx/compose/ui/layout/v$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0061a extends Lambda implements Function2<v.a, Float, Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ i0[] f5393l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0061a(i0[] i0VarArr) {
                super(2);
                this.f5393l = i0VarArr;
            }

            public final Float a(v.a aVar, float f6) {
                return Float.valueOf(c0.b(aVar, true, this.f5393l, f6));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((v.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.layout.i0$a$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "defaultValue", "a", "(Landroidx/compose/ui/layout/v$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function2<v.a, Float, Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ i0[] f5394l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(i0[] i0VarArr) {
                super(2);
                this.f5394l = i0VarArr;
            }

            public final Float a(v.a aVar, float f6) {
                return Float.valueOf(c0.b(aVar, false, this.f5394l, f6));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((v.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i0 a(@NotNull Function2<? super v.a, ? super Float, Float> calculation) {
            return new i0(calculation, null);
        }

        @NotNull
        public final i0 b(@NotNull i0... rulers) {
            return a(new C0061a(rulers));
        }

        @NotNull
        public final i0 c(@NotNull i0... rulers) {
            return a(new b(rulers));
        }

        private Companion() {
        }
    }

    public /* synthetic */ i0(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @Override // androidx.compose.ui.layout.b0
    public float a(float coordinate, @NotNull x2.r sourceCoordinates, @NotNull x2.r targetCoordinates) {
        return Float.intBitsToFloat((int) (targetCoordinates.b0(sourceCoordinates, h2.e.e((((long) Float.floatToRawIntBits(((int) (sourceCoordinates.a() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(coordinate) << 32))) >> 32));
    }

    private i0(Function2<? super v.a, ? super Float, Float> function2) {
        super(function2, null);
    }

    public i0() {
        this(null);
    }
}
