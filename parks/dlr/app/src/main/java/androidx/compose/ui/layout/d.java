package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB*\b\u0002\u0012\u001f\u0010\u0006\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/d;", "Landroidx/compose/ui/layout/b0;", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/v$a;", "", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "()V", "coordinate", "Lx2/r;", "sourceCoordinates", "targetCoordinates", "a", "(FLx2/r;Lx2/r;)F", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRuler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/HorizontalRuler\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,164:1\n54#2:165\n85#3:166\n53#3,3:168\n70#3:172\n30#4:167\n69#5:171\n22#6:173\n*S KotlinDebug\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/HorizontalRuler\n*L\n115#1:165\n115#1:166\n115#1:168,3\n116#1:172\n115#1:167\n116#1:171\n116#1:173\n*E\n"})
public final class d extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.compose.ui.layout.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/layout/d$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/d;", "rulers", "a", "([Landroidx/compose/ui/layout/d;)Landroidx/compose/ui/layout/d;", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "defaultValue", "a", "(Landroidx/compose/ui/layout/v$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class C0060a extends Lambda implements Function2<v.a, Float, Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ d[] f5336l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0060a(d[] dVarArr) {
                super(2);
                this.f5336l = dVarArr;
            }

            public final Float a(v.a aVar, float f6) {
                return Float.valueOf(c0.b(aVar, true, this.f5336l, f6));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((v.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.layout.d$a$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "defaultValue", "a", "(Landroidx/compose/ui/layout/v$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function2<v.a, Float, Float> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ d[] f5337l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d[] dVarArr) {
                super(2);
                this.f5337l = dVarArr;
            }

            public final Float a(v.a aVar, float f6) {
                return Float.valueOf(c0.b(aVar, false, this.f5337l, f6));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a((v.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@NotNull d... rulers) {
            return new d(new C0060a(rulers), null);
        }

        @NotNull
        public final d b(@NotNull d... rulers) {
            return new d(new b(rulers), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ d(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @Override // androidx.compose.ui.layout.b0
    public float a(float coordinate, @NotNull x2.r sourceCoordinates, @NotNull x2.r targetCoordinates) {
        return Float.intBitsToFloat((int) (targetCoordinates.b0(sourceCoordinates, h2.e.e((((long) Float.floatToRawIntBits(((int) (sourceCoordinates.a() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(coordinate)) & 4294967295L))) & 4294967295L));
    }

    private d(Function2<? super v.a, ? super Float, Float> function2) {
        super(function2, null);
    }

    public d() {
        this(null);
    }
}
