package m2;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R/\u00106\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107R+\u0010>\u001a\u0002092\u0006\u0010/\u001a\u0002098@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010BR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010BR%\u0010H\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060E¢\u0006\u0002\bF8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010K\u001a\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010J¨\u0006L"}, d2 = {"Lm2/m;", "Lm2/l;", "Lm2/c;", "root", "<init>", "(Lm2/c;)V", "", "h", "()V", "Lj2/f;", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "i", "(Lj2/f;FLandroidx/compose/ui/graphics/j0;)V", "a", "(Lj2/f;)V", "", "toString", "()Ljava/lang/String;", "b", "Lm2/c;", "l", "()Lm2/c;", "c", "Ljava/lang/String;", "getName", "p", "(Ljava/lang/String;)V", "name", "", "d", "Z", "isDirty", "Lm2/a;", "e", "Lm2/a;", "cacheDrawScope", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getInvalidateCallback$ui_release", "()Lkotlin/jvm/functions/Function0;", "o", "(Lkotlin/jvm/functions/Function0;)V", "invalidateCallback", "<set-?>", "g", "Ln1/b2;", "k", "()Landroidx/compose/ui/graphics/j0;", "n", "(Landroidx/compose/ui/graphics/j0;)V", "intrinsicColorFilter", "Landroidx/compose/ui/graphics/j0;", "tintFilter", "Lh2/k;", "m", "()J", "q", "(J)V", "viewportSize", "j", "J", "previousDrawSize", "F", "rootScaleX", "rootScaleY", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawVectorBlock", "Landroidx/compose/ui/graphics/a1;", "()I", "cacheBitmapConfig", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,645:1\n85#2:646\n117#2,2:647\n85#2:649\n117#2,2:650\n635#3:652\n57#4:653\n61#4:656\n57#4:659\n61#4:662\n57#4:666\n61#4:669\n60#5:654\n70#5:657\n60#5:660\n70#5:663\n80#5:665\n60#5:667\n70#5:670\n22#6:655\n22#6:658\n22#6:661\n22#6:668\n22#6:671\n30#7:664\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent\n*L\n121#1:646\n121#1:647,2\n127#1:649\n127#1:650,2\n142#1:652\n161#1:653\n162#1:656\n165#1:659\n165#1:662\n192#1:666\n193#1:669\n161#1:654\n162#1:657\n165#1:660\n165#1:663\n165#1:665\n192#1:667\n193#1:670\n161#1:655\n162#1:658\n165#1:661\n192#1:668\n193#1:671\n165#1:664\n*E\n"})
public final class m extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m2.c root;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m2.a cacheDrawScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> invalidateCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 intrinsicColorFilter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j0 tintFilter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 viewportSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long previousDrawSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float rootScaleX;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rootScaleY;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j2.f, Unit> drawVectorBlock;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lm2/l;", "it", "", "a", "(Lm2/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<l, Unit> {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            m.this.h();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,645:1\n1#2:646\n172#3:647\n249#3,14:648\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/VectorComponent$drawVectorBlock$1\n*L\n136#1:647\n136#1:648,14\n*E\n"})
    static final class b extends Lambda implements Function1<j2.f, Unit> {
        b() {
            super(1);
        }

        public final void a(j2.f fVar) {
            m2.c root = m.this.getRoot();
            m mVar = m.this;
            float f6 = mVar.rootScaleX;
            float f7 = mVar.rootScaleY;
            long jC = h2.e.INSTANCE.c();
            j2.d drawContext = fVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.d().u();
            try {
                drawContext.getTransform().f(f6, f7, jC);
                root.a(fVar);
            } finally {
                drawContext.d().o();
                drawContext.e(jB);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f19284l = new c();

        c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m68invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m68invoke() {
        }
    }

    public m(@NotNull m2.c cVar) {
        super(null);
        this.root = cVar;
        cVar.d(new a());
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new m2.a();
        this.invalidateCallback = c.f19284l;
        this.intrinsicColorFilter = q4.d(null, null, 2, null);
        h2.k.Companion companion = h2.k.INSTANCE;
        this.viewportSize = q4.d(h2.k.c(companion.b()), null, 2, null);
        this.previousDrawSize = companion.a();
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.isDirty = true;
        this.invalidateCallback.invoke();
    }

    @Override // m2.l
    public void a(@NotNull j2.f fVar) {
        i(fVar, 1.0f, null);
    }

    public final void i(@NotNull j2.f fVar, float f6, @Nullable j0 j0Var) {
        j2.f fVar2;
        int iA = (this.root.getIsTintable() && this.root.getTintColor() != 16 && o.f(k()) && o.f(j0Var)) ? a1.INSTANCE.a() : a1.INSTANCE.b();
        if (!this.isDirty && h2.k.h(this.previousDrawSize, fVar.b()) && a1.i(iA, j())) {
            fVar2 = fVar;
        } else {
            this.tintFilter = a1.i(iA, a1.INSTANCE.a()) ? j0.Companion.b(j0.INSTANCE, o.g(this.root.getTintColor()), 0, 2, null) : null;
            this.rootScaleX = Float.intBitsToFloat((int) (fVar.b() >> 32)) / Float.intBitsToFloat((int) (m() >> 32));
            this.rootScaleY = Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) / Float.intBitsToFloat((int) (m() & 4294967295L));
            fVar2 = fVar;
            this.cacheDrawScope.b(iA, x3.r.c((((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.b() & 4294967295L))))) & 4294967295L) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.b() >> 32))))) << 32)), fVar2, fVar.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = fVar2.b();
        }
        if (j0Var == null) {
            j0Var = k() != null ? k() : this.tintFilter;
        }
        this.cacheDrawScope.c(fVar2, f6, j0Var);
    }

    public final int j() {
        z0 mCachedImage = this.cacheDrawScope.getMCachedImage();
        return mCachedImage != null ? mCachedImage.b() : a1.INSTANCE.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final j0 k() {
        return (j0) this.intrinsicColorFilter.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final m2.c getRoot() {
        return this.root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long m() {
        return ((h2.k) this.viewportSize.getValue()).getPackedValue();
    }

    public final void n(@Nullable j0 j0Var) {
        this.intrinsicColorFilter.setValue(j0Var);
    }

    public final void o(@NotNull Function0<Unit> function0) {
        this.invalidateCallback = function0;
    }

    public final void p(@NotNull String str) {
        this.name = str;
    }

    public final void q(long j6) {
        this.viewportSize.setValue(h2.k.c(j6));
    }

    @NotNull
    public String toString() {
        String str = "Params: \tname: " + this.name + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (m() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (m() & 4294967295L)) + "\n";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
