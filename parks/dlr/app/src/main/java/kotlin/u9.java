package kotlin;

import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import f0.f;
import f0.k;
import j3.TextStyle;
import j3.e;
import j3.h3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.TransformedText;
import o3.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b2;
import p008n1.b3;
import p008n1.h0;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.d0;
import x2.n;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a½\u0001\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010#\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b#\u0010$\u001a#\u0010'\u001a\u00020%*\u00020%2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0002H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b.\u0010-\"\u001a\u00104\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u001a\u00107\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103\"\u001a\u0010<\u001a\u0004\u0018\u000109*\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lc1/fa;", "type", "", "value", "Lkotlin/Function0;", "", "innerTextField", "Lo3/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "", "singleLine", "enabled", "isError", "Lf0/k;", "interactionSource", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Landroidx/compose/ui/graphics/x1;", "shape", "Lc1/l9;", "colors", "border", "d", "(Lc1/fa;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lo3/e1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLf0/k;Landroidx/compose/foundation/layout/s2;Landroidx/compose/ui/graphics/x1;Lc1/l9;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "contentColor", "Lj3/g3;", "typography", "", "contentAlpha", "content", "f", "(JLj3/g3;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/e;", "defaultErrorMessage", "h", "(Landroidx/compose/ui/e;ZLjava/lang/String;)Landroidx/compose/ui/e;", "Landroidx/compose/ui/layout/v;", "placeable", "", "n", "(Landroidx/compose/ui/layout/v;)I", "m", "Lx3/h;", "a", "F", "l", "()F", "TextFieldPadding", "b", "j", "HorizontalIconPadding", "Lx2/n;", "", "k", "(Lx2/n;)Ljava/lang/Object;", "layoutId", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,381:1\n1282#2,6:382\n646#3:388\n635#3:389\n646#3:390\n635#3:391\n113#4:392\n113#4:393\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt\n*L\n81#1:382,6\n118#1:388\n118#1:389\n123#1:390\n123#1:391\n379#1:392\n380#1:393\n*E\n"})
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9930a = h.h(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9931b = h.h(12);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,381:1\n1282#2,6:382\n1282#2,6:388\n57#3:394\n61#3:397\n57#3:400\n61#3:403\n60#4:395\n70#4:398\n60#4:401\n70#4:404\n53#4,3:407\n22#5:396\n22#5:399\n22#5:402\n22#5:405\n33#6:406\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3\n*L\n192#1:382,6\n210#1:388,6\n211#1:394\n212#1:397\n214#1:400\n215#1:403\n211#1:395\n212#1:398\n214#1:401\n215#1:404\n217#1:407,3\n211#1:396\n212#1:399\n214#1:402\n215#1:405\n217#1:406\n*E\n"})
    static final class a implements Function6<Float, i0, i0, Float, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l9 f9935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f9936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f9937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ k f9938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9939h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9940i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ x1 f9941j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ fa f9942k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9943l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f9944m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ s2 f9945n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f9946o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9947p;

        /* JADX INFO: renamed from: c1.u9$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class C0129a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f9948a;

            static {
                int[] iArr = new int[fa.values().length];
                try {
                    iArr[fa.Filled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[fa.Outlined.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f9948a = iArr;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f9949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f9950b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9951c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f9952d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f9953e;

            /* JADX WARN: Multi-variable type inference failed */
            b(float f6, long j6, Function2<? super m, ? super Integer, Unit> function2, boolean z5, long j7) {
                this.f9949a = f6;
                this.f9950b = j6;
                this.f9951c = function2;
                this.f9952d = z5;
                this.f9953e = j7;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(723429411, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:131)");
                }
                z3 z3Var = z3.f10204a;
                TextStyle textStyleC = h3.c(z3Var.c(mVar, 6).getSubtitle1(), z3Var.c(mVar, 6).getCaption(), this.f9949a);
                boolean z5 = this.f9952d;
                long j6 = this.f9953e;
                if (z5) {
                    textStyleC = TextStyle.c(textStyleC, j6, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                }
                u9.f(this.f9950b, textStyleC, null, this.f9951c, mVar, 384, 0);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class c implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f9954a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9955b;

            /* JADX WARN: Multi-variable type inference failed */
            c(long j6, Function2<? super m, ? super Integer, Unit> function2) {
                this.f9954a = j6;
                this.f9955b = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-317090443, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:164)");
                }
                u9.f(this.f9954a, null, null, this.f9955b, mVar, 0, 6);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,381:1\n70#2:382\n67#2,9:383\n77#2:422\n79#3,6:392\n86#3,3:407\n89#3,2:416\n93#3:421\n347#4,9:398\n356#4,3:418\n4206#5,6:410\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n*L\n152#1:382\n152#1:383,9\n152#1:422\n152#1:392,6\n152#1:407,3\n152#1:416,2\n152#1:421\n152#1:398,9\n152#1:418,3\n152#1:410,6\n*E\n"})
        static final class d implements Function3<androidx.compose.ui.e, m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f9956a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l9 f9957b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f9958c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9959d;

            /* JADX WARN: Multi-variable type inference failed */
            d(float f6, l9 l9Var, boolean z5, Function2<? super m, ? super Integer, Unit> function2) {
                this.f9956a = f6;
                this.f9957b = l9Var;
                this.f9958c = z5;
                this.f9959d = function2;
            }

            public final void a(androidx.compose.ui.e eVar, m mVar, int i6) {
                if ((i6 & 6) == 0) {
                    i6 |= mVar.changed(eVar) ? 4 : 2;
                }
                if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-426706263, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:151)");
                }
                androidx.compose.ui.e eVarA = f2.a.a(eVar, this.f9956a);
                l9 l9Var = this.f9957b;
                boolean z5 = this.f9958c;
                Function2<m, Integer, Unit> function2 = this.f9959d;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                p008n1.i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    p008n1.h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                u9.f(l9Var.b(z5, mVar, 0).getValue().getValue(), z3.f10204a.c(mVar, 6).getSubtitle1(), null, function2, mVar, 0, 4);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((androidx.compose.ui.e) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class e implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f9960a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9961b;

            /* JADX WARN: Multi-variable type inference failed */
            e(long j6, Function2<? super m, ? super Integer, Unit> function2) {
                this.f9960a = j6;
                this.f9961b = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(262889693, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:170)");
                }
                u9.f(this.f9960a, null, null, this.f9961b, mVar, 0, 6);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3$drawBorder$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,381:1\n70#2:382\n67#2,9:383\n77#2:422\n79#3,6:392\n86#3,3:407\n89#3,2:416\n93#3:421\n347#4,9:398\n356#4,3:418\n4206#5,6:410\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldImplKt$CommonDecorationBox$3$drawBorder$1\n*L\n194#1:382\n194#1:383,9\n194#1:422\n194#1:392,6\n194#1:407,3\n194#1:416,2\n194#1:421\n194#1:398,9\n194#1:418,3\n194#1:410,6\n*E\n"})
        static final class f implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b2<h2.k> f9962a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s2 f9963b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9964c;

            /* JADX WARN: Multi-variable type inference failed */
            f(b2<h2.k> b2Var, s2 s2Var, Function2<? super m, ? super Integer, Unit> function2) {
                this.f9962a = b2Var;
                this.f9963b = s2Var;
                this.f9964c = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1107746014, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:193)");
                }
                androidx.compose.ui.e eVarO = o5.o(i.b(androidx.compose.ui.e.INSTANCE, "border"), this.f9962a.getValue().getPackedValue(), this.f9963b);
                Function2<m, Integer, Unit> function2 = this.f9964c;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), true);
                int iA = p008n1.h.a(mVar, 0);
                p008n1.i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarO);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    p008n1.h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                if (function2 == null) {
                    mVar.s(-1295979683);
                } else {
                    mVar.s(235288868);
                    function2.invoke(mVar, 0);
                }
                mVar.q();
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, String str, l9 l9Var, boolean z5, boolean z6, k kVar, Function2<? super m, ? super Integer, Unit> function4, Function2<? super m, ? super Integer, Unit> function5, x1 x1Var, fa faVar, Function2<? super m, ? super Integer, Unit> function6, boolean z7, s2 s2Var, boolean z8, Function2<? super m, ? super Integer, Unit> function7) {
            this.f9932a = function2;
            this.f9933b = function3;
            this.f9934c = str;
            this.f9935d = l9Var;
            this.f9936e = z5;
            this.f9937f = z6;
            this.f9938g = kVar;
            this.f9939h = function4;
            this.f9940i = function5;
            this.f9941j = x1Var;
            this.f9942k = faVar;
            this.f9943l = function6;
            this.f9944m = z7;
            this.f9945n = s2Var;
            this.f9946o = z8;
            this.f9947p = function7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(float f6, b2 b2Var, h2.k kVar) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)) * f6;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)) * f6;
            if (Float.intBitsToFloat((int) (((h2.k) b2Var.getValue()).getPackedValue() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((h2.k) b2Var.getValue()).getPackedValue() & 4294967295L)) != fIntBitsToFloat2) {
                b2Var.setValue(h2.k.c(h2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L))));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void b(float f6, long j6, long j7, float f7, m mVar, int i6) throws NoWhenBranchMatchedException {
            int i7;
            long j8;
            int i8;
            v1.b bVar;
            v1.b bVar2;
            v1.b bVar3;
            final float f8 = f6;
            if ((i6 & 6) == 0) {
                i7 = (mVar.u(f8) ? 4 : 2) | i6;
            } else {
                i7 = i6;
            }
            if ((i6 & 48) == 0) {
                j8 = j6;
                i7 |= mVar.x(j8) ? 32 : 16;
            } else {
                j8 = j6;
            }
            if ((i6 & 384) == 0) {
                i7 |= mVar.x(j7) ? 256 : 128;
            }
            if ((i6 & 3072) == 0) {
                i7 |= mVar.u(f7) ? 2048 : 1024;
            }
            int i9 = i7;
            if (!mVar.e((i9 & 9363) != 9362, i9 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(33336375, i9, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:128)");
            }
            Function2<m, Integer, Unit> function2 = this.f9932a;
            v1.b bVarE = null;
            if (function2 == null) {
                mVar.s(986681709);
                mVar.q();
                i8 = 54;
            } else {
                mVar.s(986681710);
                i8 = 54;
                b bVar4 = new b(f8, j7, function2, this.f9946o, j8);
                f8 = f8;
                bVarE = v.e(723429411, true, bVar4, mVar, 54);
                mVar.q();
            }
            v1.b bVar5 = bVarE;
            if (this.f9933b == null || this.f9934c.length() != 0 || f7 <= 0.0f) {
                mVar.s(988093542);
                mVar.q();
                bVar = null;
            } else {
                mVar.s(987666549);
                v1.b bVarE2 = v.e(-426706263, true, new d(f7, this.f9935d, this.f9936e, this.f9933b), mVar, i8);
                mVar.q();
                bVar = bVarE2;
            }
            long value = this.f9935d.a(this.f9936e, this.f9937f, this.f9938g, mVar, 0).getValue().getValue();
            Function2<m, Integer, Unit> function3 = this.f9939h;
            if (function3 == null) {
                mVar.s(988282301);
                mVar.q();
                bVar2 = null;
            } else {
                mVar.s(988282302);
                v1.b bVarE3 = v.e(-317090443, true, new c(value, function3), mVar, i8);
                mVar.q();
                bVar2 = bVarE3;
            }
            long value2 = this.f9935d.f(this.f9936e, this.f9937f, this.f9938g, mVar, 0).getValue().getValue();
            Function2<m, Integer, Unit> function4 = this.f9940i;
            if (function4 == null) {
                mVar.s(988575964);
                mVar.q();
                bVar3 = null;
            } else {
                mVar.s(988575965);
                v1.b bVarE4 = v.e(262889693, true, new e(value2, function4), mVar, i8);
                mVar.q();
                bVar3 = bVarE4;
            }
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(androidx.compose.ui.e.INSTANCE, this.f9935d.backgroundColor(this.f9936e, mVar, 0).getValue().getValue(), this.f9941j);
            int i10 = C0129a.f9948a[this.f9942k.ordinal()];
            if (i10 == 1) {
                mVar.s(988856360);
                w9.b(eVarC, this.f9943l, bVar5, bVar, bVar2, bVar3, this.f9944m, f6, this.f9945n, mVar, (i9 << 21) & 29360128);
                mVar.q();
            } else {
                if (i10 != 2) {
                    mVar.s(1971561250);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(989436742);
                Object objN = mVar.N();
                m.Companion companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(h2.k.c(h2.k.INSTANCE.b()), null, 2, null);
                    mVar.G(objN);
                }
                final b2 b2Var = (b2) objN;
                v1.b bVarE5 = v.e(-1107746014, true, new f(b2Var, this.f9945n, this.f9947p), mVar, i8);
                Function2<m, Integer, Unit> function5 = this.f9943l;
                boolean z5 = this.f9944m;
                boolean z6 = (i9 & 14) == 4;
                Object objN2 = mVar.N();
                if (z6 || objN2 == companion.a()) {
                    objN2 = new Function1() { // from class: c1.t9
                        public final Object invoke(Object obj) {
                            return u9.a.c(f8, b2Var, (h2.k) obj);
                        }
                    };
                    mVar.G(objN2);
                }
                o5.h(eVarC, function5, bVar, bVar5, bVar2, bVar3, z5, f8, (Function1) objN2, bVarE5, this.f9945n, mVar, ((i9 << 21) & 29360128) | 805306368, 0);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) throws NoWhenBranchMatchedException {
            b(((Number) obj).floatValue(), ((i0) obj2).getValue(), ((i0) obj3).getValue(), ((Number) obj4).floatValue(), (m) obj5, ((Number) obj6).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<u3, m, Integer, i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9 f9965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f9968d;

        b(l9 l9Var, boolean z5, boolean z6, k kVar) {
            this.f9965a = l9Var;
            this.f9966b = z5;
            this.f9967c = z6;
            this.f9968d = kVar;
        }

        public final long a(u3 u3Var, m mVar, int i6) {
            mVar.s(1423138213);
            if (w.P()) {
                w.Y(1423138213, i6, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:95)");
            }
            long value = this.f9965a.i(this.f9966b, u3Var == u3.UnfocusedEmpty ? false : this.f9967c, this.f9968d, mVar, 0).getValue().getValue();
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return value;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return i0.m(a((u3) obj, (m) obj2, ((Number) obj3).intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f9969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Float f9970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f9971c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Float f9972a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f9973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f9974c;

            /* JADX WARN: Multi-variable type inference failed */
            a(Float f6, Function2<? super m, ? super Integer, Unit> function2, long j6) {
                this.f9972a = f6;
                this.f9973b = function2;
                this.f9974c = j6;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1624601445, i6, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:240)");
                }
                if (this.f9972a != null) {
                    mVar.s(1484860324);
                    h0.c(u0.c().d(this.f9972a), this.f9973b, mVar, x2.f19849i);
                    mVar.q();
                } else {
                    mVar.s(1485059902);
                    h0.c(u0.c().d(Float.valueOf(i0.t(this.f9974c))), this.f9973b, mVar, x2.f19849i);
                    mVar.q();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(long j6, Float f6, Function2<? super m, ? super Integer, Unit> function2) {
            this.f9969a = j6;
            this.f9970b = f6;
            this.f9971c = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-650790565, i6, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:239)");
            }
            h0.c(v0.a().d(i0.m(this.f9969a)), v.e(-1624601445, true, new a(this.f9970b, this.f9971c, this.f9969a), mVar, 54), mVar, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void d(@NotNull final fa faVar, @NotNull final String str, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @NotNull final e1 e1Var, @Nullable final Function2<? super m, ? super Integer, Unit> function3, @Nullable final Function2<? super m, ? super Integer, Unit> function4, @Nullable final Function2<? super m, ? super Integer, Unit> function5, @Nullable final Function2<? super m, ? super Integer, Unit> function6, final boolean z5, final boolean z6, final boolean z7, @NotNull final k kVar, @NotNull final s2 s2Var, @NotNull final x1 x1Var, @NotNull final l9 l9Var, @Nullable final Function2<? super m, ? super Integer, Unit> function7, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        Function2<? super m, ? super Integer, Unit> function8;
        Function2<? super m, ? super Integer, Unit> function9;
        int i9;
        m mVar2;
        u3 u3Var;
        Integer num;
        m mVarA = mVar.A(418608794);
        if ((i6 & 6) == 0) {
            i8 = (mVarA.w(faVar.ordinal()) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            function8 = function2;
            i8 |= mVarA.P(function8) ? 256 : 128;
        } else {
            function8 = function2;
        }
        if ((i6 & 3072) == 0) {
            i8 |= mVarA.changed(e1Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= mVarA.P(function3) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            function9 = function4;
            i8 |= mVarA.P(function9) ? 131072 : 65536;
        } else {
            function9 = function4;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= mVarA.P(function6) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= mVarA.t(z5) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= mVarA.t(z6) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (mVarA.t(z7) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= mVarA.changed(kVar) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= mVarA.changed(s2Var) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= mVarA.changed(x1Var) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= mVarA.changed(l9Var) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i9 |= mVarA.P(function7) ? 131072 : 65536;
        }
        int i10 = i9;
        if (mVarA.e(((i8 & 306783379) == 306783378 && (74899 & i10) == 74898) ? false : true, i8 & 1)) {
            if (w.P()) {
                w.Y(418608794, i8, i10, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:78)");
            }
            boolean z8 = ((i8 & 112) == 32) | ((i8 & 7168) == 2048);
            Object objN = mVarA.N();
            if (z8 || objN == m.INSTANCE.a()) {
                objN = e1Var.filter(new e(str, null, 2, null));
                mVarA.G(objN);
            }
            String text = ((TransformedText) objN).getText().getText();
            if (f.a(kVar, mVarA, (i10 >> 3) & 14).getValue().booleanValue()) {
                u3Var = u3.Focused;
            } else {
                u3Var = text.length() == 0 ? u3.UnfocusedEmpty : u3.UnfocusedNotEmpty;
            }
            b bVar = new b(l9Var, z6, z7, kVar);
            z3 z3Var = z3.f10204a;
            Typography typographyC = z3Var.c(mVarA, 6);
            TextStyle subtitle1 = typographyC.getSubtitle1();
            TextStyle caption = typographyC.getCaption();
            long jH = subtitle1.h();
            i0.Companion companion = i0.INSTANCE;
            boolean z9 = (i0.s(jH, companion.j()) && !i0.s(caption.h(), companion.j())) || (!i0.s(subtitle1.h(), companion.j()) && i0.s(caption.h(), companion.j()));
            ea eaVar = ea.f8936a;
            mVarA.s(-1443811635);
            long jH2 = z3Var.c(mVarA, 6).getCaption().h();
            if (z9) {
                mVarA.s(-887928539);
                if (jH2 != 16) {
                    num = 0;
                } else {
                    num = 0;
                    jH2 = ((i0) bVar.invoke(u3Var, mVarA, (Object) null)).getValue();
                }
                mVarA.q();
            } else {
                num = 0;
                mVarA.s(1218284988);
                mVarA.q();
            }
            long j6 = jH2;
            mVarA.q();
            mVarA.s(-1443804369);
            long jH3 = z3Var.c(mVarA, 6).getSubtitle1().h();
            if (z9 != 0) {
                mVarA.s(-1026713946);
                if (jH3 == 16) {
                    jH3 = ((i0) bVar.invoke(u3Var, mVarA, num)).getValue();
                }
                mVarA.q();
            } else {
                mVarA.s(798166043);
                mVarA.q();
            }
            long j7 = jH3;
            mVarA.q();
            u3 u3Var2 = u3Var;
            mVar2 = mVarA;
            eaVar.b(u3Var2, j6, j7, bVar, function3 != null, v.e(33336375, true, new a(function3, function9, text, l9Var, z6, z7, kVar, function5, function6, x1Var, faVar, function8, z5, s2Var, z9, function7), mVar2, 54), mVar2, 1769472);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.r9
                public final Object invoke(Object obj, Object obj2) {
                    return u9.e(faVar, str, function2, e1Var, function3, function4, function5, function6, z5, z6, z7, kVar, s2Var, x1Var, l9Var, function7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(fa faVar, String str, Function2 function2, e1 e1Var, Function2 function3, Function2 function4, Function2 function5, Function2 function6, boolean z5, boolean z6, boolean z7, k kVar, s2 s2Var, x1 x1Var, l9 l9Var, Function2 function7, int i6, int i7, m mVar, int i8) {
        d(faVar, str, function2, e1Var, function3, function4, function5, function6, z5, z6, z7, kVar, s2Var, x1Var, l9Var, function7, mVar, b3.a(i6 | 1), b3.a(i7));
        return Unit.INSTANCE;
    }

    public static final void f(final long j6, @Nullable TextStyle textStyle, @Nullable Float f6, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        final TextStyle textStyle2;
        final Float f7;
        m mVarA = mVar.A(2064632657);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.x(j6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(textStyle) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(f6) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            i8 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            TextStyle textStyle3 = i9 != 0 ? null : textStyle;
            Float f8 = i10 != 0 ? null : f6;
            if (w.P()) {
                w.Y(2064632657, i8, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:236)");
            }
            v1.b bVarE = v.e(-650790565, true, new c(j6, f8, function2), mVarA, 54);
            if (textStyle3 != null) {
                mVarA.s(-162878945);
                oa.j(textStyle3, bVarE, mVarA, ((i8 >> 3) & 14) | 48);
            } else {
                mVarA.s(-162877309);
                bVarE.invoke(mVarA, 6);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
            textStyle2 = textStyle3;
            f7 = f8;
        } else {
            mVarA.n();
            textStyle2 = textStyle;
            f7 = f6;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.s9
                public final Object invoke(Object obj, Object obj2) {
                    return u9.g(j6, textStyle2, f7, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(long j6, TextStyle textStyle, Float f6, Function2 function2, int i6, int i7, m mVar, int i8) {
        f(j6, textStyle, f6, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, boolean z5, @NotNull final String str) {
        return z5 ? u.f(eVar, false, new Function1() { // from class: c1.q9
            public final Object invoke(Object obj) {
                return u9.i(str, (g0) obj);
            }
        }, 1, null) : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, g0 g0Var) {
        p002g3.d0.n(g0Var, str);
        return Unit.INSTANCE;
    }

    public static final float j() {
        return f9931b;
    }

    @Nullable
    public static final Object k(@NotNull n nVar) {
        Object parentData = nVar.getParentData();
        x2.u uVar = parentData instanceof x2.u ? (x2.u) parentData : null;
        if (uVar != null) {
            return uVar.getLayoutId();
        }
        return null;
    }

    public static final float l() {
        return f9930a;
    }

    public static final int m(@Nullable androidx.compose.ui.layout.v vVar) {
        if (vVar != null) {
            return vVar.getHeight();
        }
        return 0;
    }

    public static final int n(@Nullable androidx.compose.ui.layout.v vVar) {
        if (vVar != null) {
            return vVar.getWidth();
        }
        return 0;
    }
}
