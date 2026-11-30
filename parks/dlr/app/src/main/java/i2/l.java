package i2;

import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000  2\u00020\u0001:\u0002\u0016\u0011B;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Li2/l;", "", "Li2/c;", "source", "destination", "transformSource", "transformDestination", "Li2/r;", "renderIntent", "", "transform", "<init>", "(Li2/c;Li2/c;Li2/c;Li2/c;I[FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "intent", "(Li2/c;Li2/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/i0;", "color", "a", "(J)J", "Li2/c;", "getSource", "()Li2/c;", "b", "getDestination", "c", "d", "e", "I", "getRenderIntent-uksYyKA", "()I", "f", "[F", "g", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,328:1\n219#2,7:329\n60#3:336\n70#3:338\n22#4:337\n22#4:339\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n*L\n147#1:329,7\n149#1:336\n150#1:338\n149#1:337\n150#1:339\n*E\n"})
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c destination;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c transformSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c transformDestination;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int renderIntent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final float[] transform;

    /* JADX INFO: renamed from: i2.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Li2/l$a;", "", "<init>", "()V", "Li2/c;", "source", "destination", "Li2/r;", "intent", "", "b", "(Li2/c;Li2/c;I)[F", "Li2/l;", "c", "(Li2/c;)Li2/l;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: i2.l$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i2/l$a$a", "Li2/l;", "Landroidx/compose/ui/graphics/i0;", "color", "a", "(J)J", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0197a extends l {
            C0197a(c cVar, int i6) {
                super(cVar, cVar, i6, null);
            }

            @Override // i2.l
            public long a(long color) {
                return color;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b(c source, c destination, int intent) {
            if (!r.e(intent, r.INSTANCE.a())) {
                return null;
            }
            long model = source.getModel();
            i2.b.Companion companion = i2.b.INSTANCE;
            boolean zE = i2.b.e(model, companion.b());
            boolean zE2 = i2.b.e(destination.getModel(), companion.b());
            if (zE && zE2) {
                return null;
            }
            if (!zE && !zE2) {
                return null;
            }
            if (!zE) {
                source = destination;
            }
            Intrinsics.checkNotNull(source, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            f0 f0Var = (f0) source;
            float[] fArrC = zE ? f0Var.getWhitePoint().c() : o.f16087a.c();
            float[] fArrC2 = zE2 ? f0Var.getWhitePoint().c() : o.f16087a.c();
            return new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]};
        }

        @NotNull
        public final l c(@NotNull c source) {
            return new C0197a(source, r.INSTANCE.c());
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Li2/l$b;", "Li2/l;", "Li2/f0;", "mSource", "mDestination", "Li2/r;", "intent", "<init>", "(Li2/f0;Li2/f0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "source", "destination", "", "b", "(Li2/f0;Li2/f0;I)[F", "Landroidx/compose/ui/graphics/i0;", "color", "a", "(J)J", "h", "Li2/f0;", "i", "j", "[F", "mTransform", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n1#1,328:1\n219#2,7:329\n638#3:336\n653#3:337\n668#3:338\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n*L\n185#1:329,7\n189#1:336\n190#1:337\n191#1:338\n*E\n"})
    public static final class b extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final f0 mSource;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final f0 mDestination;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final float[] mTransform;

        public /* synthetic */ b(f0 f0Var, f0 f0Var2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(f0Var, f0Var2, i6);
        }

        private final float[] b(f0 source, f0 destination, int intent) {
            if (d.f(source.getWhitePoint(), destination.getWhitePoint())) {
                return d.l(destination.getInverseTransform(), source.getTransform());
            }
            float[] transform = source.getTransform();
            float[] inverseTransform = destination.getInverseTransform();
            float[] fArrC = source.getWhitePoint().c();
            float[] fArrC2 = destination.getWhitePoint().c();
            WhitePoint whitePoint = source.getWhitePoint();
            o oVar = o.f16087a;
            if (!d.f(whitePoint, oVar.b())) {
                transform = d.l(d.e(a.INSTANCE.a().getTransform(), fArrC, oVar.f()), source.getTransform());
            }
            if (!d.f(destination.getWhitePoint(), oVar.b())) {
                inverseTransform = d.k(d.l(d.e(a.INSTANCE.a().getTransform(), fArrC2, oVar.f()), destination.getTransform()));
            }
            if (r.e(intent, r.INSTANCE.a())) {
                transform = d.m(new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]}, transform);
            }
            return d.l(inverseTransform, transform);
        }

        @Override // i2.l
        public long a(long color) {
            float fX = androidx.compose.ui.graphics.i0.x(color);
            float fW = androidx.compose.ui.graphics.i0.w(color);
            float fU = androidx.compose.ui.graphics.i0.u(color);
            float fT = androidx.compose.ui.graphics.i0.t(color);
            float fA = (float) this.mSource.getEotfFunc().a(fX);
            float fA2 = (float) this.mSource.getEotfFunc().a(fW);
            float fA3 = (float) this.mSource.getEotfFunc().a(fU);
            float[] fArr = this.mTransform;
            return k0.a((float) this.mDestination.getOetfFunc().a((fArr[0] * fA) + (fArr[3] * fA2) + (fArr[6] * fA3)), (float) this.mDestination.getOetfFunc().a((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3)), (float) this.mDestination.getOetfFunc().a((fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3)), fT, this.mDestination);
        }

        private b(f0 f0Var, f0 f0Var2, int i6) {
            super(f0Var, f0Var2, f0Var, f0Var2, i6, null, null);
            this.mSource = f0Var;
            this.mDestination = f0Var2;
            this.mTransform = b(f0Var, f0Var2, i6);
        }
    }

    public /* synthetic */ l(c cVar, c cVar2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, i6);
    }

    public long a(long color) {
        float fX = androidx.compose.ui.graphics.i0.x(color);
        float fW = androidx.compose.ui.graphics.i0.w(color);
        float fU = androidx.compose.ui.graphics.i0.u(color);
        float fT = androidx.compose.ui.graphics.i0.t(color);
        long j6 = this.transformSource.j(fX, fW, fU);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        float fM = this.transformSource.m(fX, fW, fU);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fM *= fArr[2];
        }
        float f6 = fIntBitsToFloat;
        return this.transformDestination.n(f6, fIntBitsToFloat2, fM, fT, this.destination);
    }

    public /* synthetic */ l(c cVar, c cVar2, c cVar3, c cVar4, int i6, float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, cVar3, cVar4, i6, fArr);
    }

    private l(c cVar, c cVar2, c cVar3, c cVar4, int i6, float[] fArr) {
        this.source = cVar;
        this.destination = cVar2;
        this.transformSource = cVar3;
        this.transformDestination = cVar4;
        this.renderIntent = i6;
        this.transform = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private l(c cVar, c cVar2, int i6) {
        long model = cVar.getModel();
        i2.b.Companion companion = i2.b.INSTANCE;
        this(cVar, cVar2, i2.b.e(model, companion.b()) ? d.d(cVar, o.f16087a.b(), null, 2, null) : cVar, i2.b.e(cVar2.getModel(), companion.b()) ? d.d(cVar2, o.f16087a.b(), null, 2, null) : cVar2, i6, INSTANCE.b(cVar, cVar2, i6), null);
    }
}
