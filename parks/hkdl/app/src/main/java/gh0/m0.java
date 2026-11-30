package gh0;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import c0.w0;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.v2;
import g3.z2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.C0084r;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0081\u0001\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062&\b\u0002\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\b2&\b\u0002\u0010\f\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aW\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aW\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001aE\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", "Lg3/z2;", "style", "Ldh0/b;", "annotatorSettings", "Lkotlin/Function4;", "Lu3/h;", MMEConstants.EMPTY, "headerBlock", "rowBlock", "e", "(Ljava/lang/String;Loo0/a;Lg3/z2;Ldh0/b;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function6;Landroidx/compose/runtime/Composer;II)V", "header", "tableWidth", "Ly1/e$c;", "verticalAlignment", MMEConstants.EMPTY, "maxLines", "Lr3/v;", "overflow", "i", "(Ljava/lang/String;Loo0/a;FLg3/z2;Ly1/e$c;IILdh0/b;Landroidx/compose/runtime/Composer;II)V", "k", "cell", "g", "(Ljava/lang/String;Loo0/a;Lg3/z2;IILdh0/b;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,178:1\n75#2:179\n75#2:180\n75#2:181\n75#2:193\n75#2:194\n75#2:195\n75#2:286\n75#2:287\n75#2:378\n1247#3,3:182\n1250#3,3:189\n1788#4,4:185\n774#4:233\n865#4,2:234\n1869#4:236\n1761#4,3:274\n1870#4:281\n774#4:325\n865#4,2:326\n1869#4:328\n1761#4,3:366\n1870#4:373\n129#5:192\n99#6:196\n96#6,9:197\n106#6:285\n99#6:288\n96#6,9:289\n106#6:377\n79#7,6:206\n86#7,3:221\n89#7,2:230\n79#7,6:247\n86#7,3:262\n89#7,2:271\n93#7:279\n93#7:284\n79#7,6:298\n86#7,3:313\n89#7,2:322\n79#7,6:339\n86#7,3:354\n89#7,2:363\n93#7:371\n93#7:376\n347#8,9:212\n356#8:232\n347#8,9:253\n356#8:273\n357#8,2:277\n357#8,2:282\n347#8,9:304\n356#8:324\n347#8,9:345\n356#8:365\n357#8,2:369\n357#8,2:374\n4206#9,6:224\n4206#9,6:265\n4206#9,6:316\n4206#9,6:357\n87#10:237\n84#10,9:238\n94#10:280\n87#10:329\n84#10,9:330\n94#10:372\n*S KotlinDebug\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt\n*L\n58#1:179\n59#1:180\n60#1:181\n65#1:193\n99#1:194\n100#1:195\n136#1:286\n137#1:287\n173#1:378\n62#1:182,3\n62#1:189,3\n62#1:185,4\n104#1:233\n104#1:234,2\n104#1:236\n108#1:274,3\n104#1:281\n141#1:325\n141#1:326,2\n141#1:328\n145#1:366,3\n141#1:373\n63#1:192\n101#1:196\n101#1:197,9\n101#1:285\n138#1:288\n138#1:289,9\n138#1:377\n101#1:206,6\n101#1:221,3\n101#1:230,2\n105#1:247,6\n105#1:262,3\n105#1:271,2\n105#1:279\n101#1:284\n138#1:298,6\n138#1:313,3\n138#1:322,2\n142#1:339,6\n142#1:354,3\n142#1:363,2\n142#1:371\n138#1:376\n101#1:212,9\n101#1:232\n105#1:253,9\n105#1:273\n105#1:277,2\n101#1:282,2\n138#1:304,9\n138#1:324\n142#1:345,9\n142#1:365\n142#1:369,2\n138#1:374,2\n101#1:224,6\n105#1:265,6\n138#1:316,6\n142#1:357,6\n105#1:237\n105#1:238,9\n105#1:280\n142#1:329\n142#1:330,9\n142#1:372\n*E\n"})
public final class m0 {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> {
        final /* synthetic */ g3.b a;

        a(g3.b bVar) {
            this.a = bVar;
        }

        public final void a(String str, oo0.a aVar, float f, z2 z2Var, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "content");
            Intrinsics.checkNotNullParameter(aVar, "header");
            Intrinsics.checkNotNullParameter(z2Var, "style");
            if ((i & 6) == 0) {
                i2 = (composer.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composer.changed(aVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composer.x(f) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composer.changed(z2Var) ? 2048 : 1024;
            }
            if ((i2 & 9363) == 9362 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-11112877, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:47)");
            }
            m0.i(str, aVar, f, z2Var, null, 0, 0, this.a, composer, i2 & 8190, 112);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            a((String) obj, (oo0.a) obj2, ((u3.h) obj3).o(), (z2) obj4, (Composer) obj5, ((Number) obj6).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> {
        final /* synthetic */ g3.b a;

        b(g3.b bVar) {
            this.a = bVar;
        }

        public final void a(String str, oo0.a aVar, float f, z2 z2Var, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "content");
            Intrinsics.checkNotNullParameter(aVar, "header");
            Intrinsics.checkNotNullParameter(z2Var, "style");
            if ((i & 6) == 0) {
                i2 = (composer.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composer.changed(aVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composer.x(f) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composer.changed(z2Var) ? 2048 : 1024;
            }
            if ((i2 & 9363) == 9362 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1442034812, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:52)");
            }
            m0.k(str, aVar, f, z2Var, null, 0, 0, this.a, composer, i2 & 8190, 112);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            a((String) obj, (oo0.a) obj2, ((u3.h) obj3).o(), (z2) obj4, (Composer) obj5, ((Number) obj6).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt$MarkdownTable$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n87#2:179\n84#2,9:180\n94#2:221\n79#3,6:189\n86#3,3:204\n89#3,2:213\n93#3:220\n347#4,9:195\n356#4:215\n357#4,2:218\n4206#5,6:207\n1869#6,2:216\n*S KotlinDebug\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt$MarkdownTable$3\n*L\n72#1:179\n72#1:180,9\n72#1:221\n72#1:189,6\n72#1:204,3\n72#1:213,2\n72#1:220\n72#1:195,9\n72#1:215\n72#1:218,2\n72#1:207,6\n77#1:216,2\n*E\n"})
    static final class c implements Function3<androidx.compose.foundation.layout.z, Composer, Integer, Unit> {
        final /* synthetic */ float a;
        final /* synthetic */ oo0.a b;
        final /* synthetic */ Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> c;
        final /* synthetic */ String d;
        final /* synthetic */ z2 e;
        final /* synthetic */ Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        c(float f, oo0.a aVar, Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function6, String str, z2 z2Var, Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function7) {
            this.a = f;
            this.b = aVar;
            this.c = function6;
            this.d = str;
            this.e = z2Var;
            this.f = function7;
        }

        public final void a(androidx.compose.foundation.layout.z zVar, Composer composer, int i) {
            Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function6;
            Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function7;
            String str;
            z2 z2Var;
            Integer num;
            Composer composer2 = composer;
            Integer num2 = 0;
            Intrinsics.checkNotNullParameter(zVar, "$this$BoxWithConstraints");
            int i2 = (i & 6) == 0 ? i | (composer2.changed(zVar) ? 4 : 2) : i;
            if ((i2 & 19) == 18 && composer2.c()) {
                composer2.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1748881184, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:70)");
            }
            boolean z = u3.h.g(zVar.d(), this.a) <= 0;
            composer2.v(-1342602089);
            Modifier modifierQ = z ? g3.q(k2.c(Modifier.a, k2.d(0, composer2, 0, 1), false, (w0) null, false, 14, (Object) null), this.a) : g3.h(Modifier.a, 0.0f, 1, (Object) null);
            composer2.t();
            oo0.a aVar = this.b;
            Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function8 = this.c;
            String str2 = this.d;
            float f = this.a;
            String str3 = str2;
            z2 z2Var2 = this.e;
            Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function9 = this.f;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer2, 0);
            int iA = k1.g.a(composer2, 0);
            k1.c0 c0VarI = composer2.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer2, modifierQ);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer2.E() == null) {
                k1.g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A);
            } else {
                composer2.j();
            }
            Composer composerA = q3.a(composer2);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            composer2.v(-1525570245);
            for (oo0.a aVar3 : aVar.getChildren()) {
                no0.a type = aVar3.getType();
                if (Intrinsics.areEqual(type, so0.b.d)) {
                    composer2.v(-395680056);
                    Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function10 = function8;
                    String str4 = str3;
                    function10.invoke(str4, aVar3, u3.h.e(f), z2Var2, composer2, num2);
                    function6 = function10;
                    composer2.t();
                    function7 = function9;
                    str = str4;
                    z2Var = z2Var2;
                    num = num2;
                } else {
                    String str5 = str3;
                    function6 = function8;
                    if (Intrinsics.areEqual(type, so0.b.e)) {
                        composer2.v(-395677787);
                        Function6<String, oo0.a, u3.h, z2, Composer, Integer, Unit> function11 = function9;
                        function11.invoke(str5, aVar3, u3.h.e(f), z2Var2, composer2, num2);
                        function7 = function11;
                        str = str5;
                        z2Var = z2Var2;
                        num = num2;
                        composer2.t();
                    } else {
                        function7 = function9;
                        str = str5;
                        z2Var = z2Var2;
                        num = num2;
                        if (Intrinsics.areEqual(type, so0.e.c)) {
                            composer2.v(-395675250);
                            n.b(null, 0L, 0.0f, composer, 0, 7);
                            composer2 = composer;
                            composer2.t();
                        } else {
                            composer2.v(619003333);
                            composer2.t();
                        }
                    }
                }
                num2 = num;
                function8 = function6;
                str3 = str;
                z2Var2 = z2Var;
                function9 = function7;
            }
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.z) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0183  */
    /* JADX WARN: Code duplicated, block: B:103:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0193  */
    /* JADX WARN: Code duplicated, block: B:109:0x019f  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:123:0x0224  */
    /* JADX WARN: Code duplicated, block: B:127:0x022f  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x0124  */
    /* JADX WARN: Code duplicated, block: B:91:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x013f  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x017c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    public static final void e(final String str, final oo0.a aVar, final z2 z2Var, g3.b bVar, Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function6, Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function7, Composer composer, final int i, final int i2) {
        int i3;
        g3.b bVarB;
        Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function8;
        int i4;
        Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function9;
        int i5;
        int i6;
        Composer composer2;
        boolean z;
        Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function6E;
        Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function6E2;
        g3.b bVar2;
        Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function10;
        ?? r9;
        int i7;
        ?? r4;
        Object objO;
        oo0.a aVarA;
        List children;
        List list;
        Iterator it;
        final Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function11;
        Composer composer3;
        final Function6<? super String, ? super oo0.a, ? super u3.h, ? super z2, ? super Composer, ? super Integer, Unit> function12;
        final g3.b bVar3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(-1501365898);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.changed(z2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bVarB = bVar;
                int i8 = composerD.changed(bVarB) ? 2048 : 1024;
                i3 |= i8;
            } else {
                bVarB = bVar;
            }
            i3 |= i8;
        } else {
            bVarB = bVar;
        }
        int i9 = i2 & 16;
        if (i9 == 0) {
            if ((i & 24576) == 0) {
                function8 = function6;
                i3 |= composerD.R(function8) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    function9 = function7;
                    if (composerD.R(function9)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) == 74898 || !composerD.c()) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if ((i2 & 8) != 0) {
                            composer2 = composerD;
                            i3 &= -7169;
                            i6 = 54;
                            bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                            z = true;
                        } else {
                            i6 = 54;
                            composer2 = composerD;
                            z = true;
                        }
                        if (i9 != 0) {
                            function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                        } else {
                            function6E = function6;
                        }
                        if (i4 != 0) {
                            function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                        } else {
                            function6E2 = function7;
                        }
                        bVar2 = bVarB;
                        function10 = function6E;
                        r9 = z;
                    } else {
                        composerD.r();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        bVar2 = bVarB;
                        function10 = function8;
                        i6 = 54;
                        composer2 = composerD;
                        function6E2 = function9;
                        r9 = 1;
                    }
                    composer2.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                    }
                    float tableMaxWidth = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
                    float tableCellWidth = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
                    float tableCornerSize = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
                    composer2.v(5004770);
                    i7 = 0;
                    if ((i3 & 112) == 32) {
                        r4 = r9;
                    } else {
                        r4 = 0;
                    }
                    objO = composer2.O();
                    if (r4 == 0 || objO == Composer.a.a()) {
                        aVarA = oo0.d.a(aVar, so0.b.d);
                        if (aVarA != null && (children = aVarA.getChildren()) != null) {
                            list = children;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f) && (i7 = i7 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                        }
                        objO = Integer.valueOf(i7);
                        composer2.I(objO);
                    }
                    int iIntValue = ((Number) objO).intValue();
                    composer2.t();
                    function11 = function6E2;
                    Composer composer4 = composer2;
                    androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize)), 0.0f, tableMaxWidth, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue * tableCellWidth), aVar, function10, str, z2Var, function11), composer2, i6), composer4, 3072, 6);
                    composer3 = composer4;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function12 = function10;
                    bVar3 = bVar2;
                } else {
                    composerD.r();
                    bVar3 = bVarB;
                    function12 = function8;
                    function11 = function9;
                    composer3 = composerD;
                }
                d3VarF = composer3.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return m0.f(str, aVar, z2Var, bVar3, function12, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function9 = function7;
            if ((74899 & i3) == 74898) {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth2 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
                float tableCellWidth2 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
                float tableCornerSize2 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
                composer2.v(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objO = composer2.O();
                if (r4 == 0) {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                } else {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                }
                int iIntValue2 = ((Number) objO).intValue();
                composer2.t();
                function11 = function6E2;
                Composer composer5 = composer2;
                androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize2)), 0.0f, tableMaxWidth2, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue2 * tableCellWidth2), aVar, function10, str, z2Var, function11), composer2, i6), composer5, 3072, 6);
                composer3 = composer5;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            } else {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth3 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
                float tableCellWidth3 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
                float tableCornerSize3 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
                composer2.v(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objO = composer2.O();
                if (r4 == 0) {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                } else {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                }
                int iIntValue3 = ((Number) objO).intValue();
                composer2.t();
                function11 = function6E2;
                Composer composer6 = composer2;
                androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize3)), 0.0f, tableMaxWidth3, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue3 * tableCellWidth3), aVar, function10, str, z2Var, function11), composer2, i6), composer6, 3072, 6);
                composer3 = composer6;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            }
            d3VarF = composer3.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.f(str, aVar, z2Var, bVar3, function12, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function8 = function6;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                function9 = function7;
                if (composerD.R(function9)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) == 74898) {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth4 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
                float tableCellWidth4 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
                float tableCornerSize4 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
                composer2.v(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objO = composer2.O();
                if (r4 == 0) {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                } else {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                }
                int iIntValue4 = ((Number) objO).intValue();
                composer2.t();
                function11 = function6E2;
                Composer composer7 = composer2;
                androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize4)), 0.0f, tableMaxWidth4, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue4 * tableCellWidth4), aVar, function10, str, z2Var, function11), composer2, i6), composer7, 3072, 6);
                composer3 = composer7;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            } else {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        composer2 = composerD;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        composer2 = composerD;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth5 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
                float tableCellWidth5 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
                float tableCornerSize5 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
                composer2.v(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objO = composer2.O();
                if (r4 == 0) {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                } else {
                    aVarA = oo0.d.a(aVar, so0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                                }
                            }
                        }
                    }
                    objO = Integer.valueOf(i7);
                    composer2.I(objO);
                }
                int iIntValue5 = ((Number) objO).intValue();
                composer2.t();
                function11 = function6E2;
                Composer composer8 = composer2;
                androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize5)), 0.0f, tableMaxWidth5, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue5 * tableCellWidth5), aVar, function10, str, z2Var, function11), composer2, i6), composer8, 3072, 6);
                composer3 = composer8;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            }
            d3VarF = composer3.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.f(str, aVar, z2Var, bVar3, function12, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        function9 = function7;
        if ((74899 & i3) == 74898) {
            composerD.S();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    composer2 = composerD;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    composer2 = composerD;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            } else {
                if ((i2 & 8) != 0) {
                    composer2 = composerD;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    composer2 = composerD;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
            }
            float tableMaxWidth6 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
            float tableCellWidth6 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
            float tableCornerSize6 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
            composer2.v(5004770);
            i7 = 0;
            if ((i3 & 112) == 32) {
                r4 = r9;
            } else {
                r4 = 0;
            }
            objO = composer2.O();
            if (r4 == 0) {
                aVarA = oo0.d.a(aVar, so0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    }
                }
                objO = Integer.valueOf(i7);
                composer2.I(objO);
            } else {
                aVarA = oo0.d.a(aVar, so0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    }
                }
                objO = Integer.valueOf(i7);
                composer2.I(objO);
            }
            int iIntValue6 = ((Number) objO).intValue();
            composer2.t();
            function11 = function6E2;
            Composer composer9 = composer2;
            androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize6)), 0.0f, tableMaxWidth6, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue6 * tableCellWidth6), aVar, function10, str, z2Var, function11), composer2, i6), composer9, 3072, 6);
            composer3 = composer9;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function12 = function10;
            bVar3 = bVar2;
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    composer2 = composerD;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    composer2 = composerD;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            } else {
                if ((i2 & 8) != 0) {
                    composer2 = composerD;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = v2.b(null, null, null, null, null, null, composer2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    composer2 = composerD;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = s1.v.e(-11112877, z, new a(bVarB), composer2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = s1.v.e(-1442034812, z, new b(bVarB), composer2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
            }
            float tableMaxWidth7 = ((kotlin.v) composer2.p(g2.K())).getTableMaxWidth();
            float tableCellWidth7 = ((kotlin.v) composer2.p(g2.K())).getTableCellWidth();
            float tableCornerSize7 = ((kotlin.v) composer2.p(g2.K())).getTableCornerSize();
            composer2.v(5004770);
            i7 = 0;
            if ((i3 & 112) == 32) {
                r4 = r9;
            } else {
                r4 = 0;
            }
            objO = composer2.O();
            if (r4 == 0) {
                aVarA = oo0.d.a(aVar, so0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    }
                }
                objO = Integer.valueOf(i7);
                composer2.I(objO);
            } else {
                aVarA = oo0.d.a(aVar, so0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((oo0.a) it.next()).getType(), so0.e.f)) {
                            }
                        }
                    }
                }
                objO = Integer.valueOf(i7);
                composer2.I(objO);
            }
            int iIntValue7 = ((Number) objO).intValue();
            composer2.t();
            function11 = function6E2;
            Composer composer10 = composer2;
            androidx.compose.foundation.layout.y.c(g3.y(androidx.compose.foundation.h.c(Modifier.a, ((kotlin.u) composer2.p(g2.I())).getTableBackground(), n0.h.d(tableCornerSize7)), 0.0f, tableMaxWidth7, (int) r9, (Object) null), (y1.e) null, false, s1.v.e(-1748881184, (boolean) r9, new c(u3.h.h(iIntValue7 * tableCellWidth7), aVar, function10, str, z2Var, function11), composer2, i6), composer10, 3072, 6);
            composer3 = composer10;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function12 = function10;
            bVar3 = bVar2;
        }
        d3VarF = composer3.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.f(str, aVar, z2Var, bVar3, function12, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, oo0.a aVar, z2 z2Var, g3.b bVar, Function6 function6, Function6 function7, int i, int i2, Composer composer, int i3) {
        e(str, aVar, z2Var, bVar, function6, function7, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x011e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public static final void g(final String str, final oo0.a aVar, final z2 z2Var, int i, int i2, g3.b bVar, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        g3.b bVar2;
        int i10;
        int i11;
        int iB;
        g3.b bVarB;
        int i12;
        int i13;
        Composer composer2;
        final int i14;
        final int i15;
        final g3.b bVar3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "cell");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(2102856305);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerD.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerD.changed(z2Var) ? 256 : 128;
        }
        int i16 = i4 & 8;
        if (i16 == 0) {
            if ((i3 & 3072) == 0) {
                i6 = i;
                i5 |= composerD.z(i6) ? 2048 : 1024;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    i8 = i2;
                    if (composerD.z(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        bVar2 = bVar;
                        int i17 = composerD.changed(bVar2) ? 131072 : 65536;
                        i5 |= i17;
                    } else {
                        bVar2 = bVar;
                    }
                    i5 |= i17;
                } else {
                    bVar2 = bVar;
                }
                i10 = i5;
                if ((74899 & i10) == 74898 || !composerD.c()) {
                    composerD.S();
                    if ((i3 & 1) != 0 || composerD.s()) {
                        if (i16 != 0) {
                            i11 = 1;
                        } else {
                            i11 = i6;
                        }
                        if (i7 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i8;
                        }
                        if ((i4 & 32) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i10 &= -458753;
                        } else {
                            bVarB = bVar2;
                        }
                        i12 = i11;
                        i13 = iB;
                    } else {
                        composerD.r();
                        if ((i4 & 32) != 0) {
                            i10 &= -458753;
                        }
                        i12 = i6;
                        i13 = i8;
                        bVarB = bVar2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                    }
                    g3.b bVar4 = bVarB;
                    composer2 = composerD;
                    hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i14 = i13;
                    i15 = i12;
                    bVar3 = bVar4;
                } else {
                    composerD.r();
                    i15 = i6;
                    i14 = i8;
                    bVar3 = bVar2;
                    composer2 = composerD;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.l0
                        public final Object invoke(Object obj, Object obj2) {
                            return m0.h(str, aVar, z2Var, i15, i14, bVar3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i8 = i2;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    bVar2 = bVar;
                    if (composerD.changed(bVar2)) {
                    }
                    i5 |= i17;
                } else {
                    bVar2 = bVar;
                }
                i5 |= i17;
            } else {
                bVar2 = bVar;
            }
            i10 = i5;
            if ((74899 & i10) == 74898) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                g3.b bVar5 = bVarB;
                composer2 = composerD;
                hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar5;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                g3.b bVar6 = bVarB;
                composer2 = composerD;
                hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar6;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.h(str, aVar, z2Var, i15, i14, bVar3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i6 = i;
        i7 = i4 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                i8 = i2;
                if (composerD.z(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    bVar2 = bVar;
                    if (composerD.changed(bVar2)) {
                    }
                    i5 |= i17;
                } else {
                    bVar2 = bVar;
                }
                i5 |= i17;
            } else {
                bVar2 = bVar;
            }
            i10 = i5;
            if ((74899 & i10) == 74898) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                g3.b bVar7 = bVarB;
                composer2 = composerD;
                hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar7;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i16 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                g3.b bVar8 = bVarB;
                composer2 = composerD;
                hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar8;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.h(str, aVar, z2Var, i15, i14, bVar3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        i8 = i2;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                bVar2 = bVar;
                if (composerD.changed(bVar2)) {
                }
                i5 |= i17;
            } else {
                bVar2 = bVar;
            }
            i5 |= i17;
        } else {
            bVar2 = bVar;
        }
        i10 = i5;
        if ((74899 & i10) == 74898) {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            } else {
                if (i16 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
            }
            g3.b bVar9 = bVarB;
            composer2 = composerD;
            hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i14 = i13;
            i15 = i12;
            bVar3 = bVar9;
        } else {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i16 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            } else {
                if (i16 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
            }
            g3.b bVar10 = bVarB;
            composer2 = composerD;
            hh0.d.e(g3.a.d(str, aVar, z2Var, bVarB), z2Var, null, ((kotlin.u) composerD.p(g2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, composer2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i14 = i13;
            i15 = i12;
            bVar3 = bVar10;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.h(str, aVar, z2Var, i15, i14, bVar3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, oo0.a aVar, z2 z2Var, int i, int i2, g3.b bVar, int i3, int i4, Composer composer, int i5) {
        g(str, aVar, z2Var, i, i2, bVar, composer, k1.k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:113:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x016b  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x0206  */
    /* JADX WARN: Code duplicated, block: B:133:0x0238  */
    /* JADX WARN: Code duplicated, block: B:139:0x0259  */
    /* JADX WARN: Code duplicated, block: B:141:0x029c  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:150:0x02db  */
    /* JADX WARN: Code duplicated, block: B:153:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x030d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0317  */
    /* JADX WARN: Code duplicated, block: B:162:0x0359 A[LOOP:2: B:157:0x0311->B:162:0x0359, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:171:0x040b  */
    /* JADX WARN: Code duplicated, block: B:174:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    public static final void i(final String str, final oo0.a aVar, final float f, final z2 z2Var, y1.e.c cVar, int i, int i2, g3.b bVar, Composer composer, final int i3, final int i4) {
        int i5;
        y1.e.c cVarI;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        g3.b bVarB;
        int i12;
        int iB;
        int i13;
        int i14;
        g3.b bVar2;
        int i15;
        y1.e.c cVar2;
        float tableCellPadding;
        int i16;
        int iA;
        Function0 function0A;
        Composer composerA;
        fh0.e eVar;
        Function2 function2B;
        e3 e3Var;
        ArrayList<oo0.a> arrayList;
        final g3.b bVar3;
        final int i17;
        int iA2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        List children;
        Iterator it;
        fh0.e eVar2;
        int i18;
        y1.e.c cVar3;
        int i19;
        float f2;
        int i20;
        int i21;
        g3.b bVar4;
        d3 d3VarF;
        z2 z2Var2 = z2Var;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "header");
        Intrinsics.checkNotNullParameter(z2Var2, "style");
        Composer composerD = composer.D(-592188021);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerD.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerD.x(f) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerD.changed(z2Var2) ? 2048 : 1024;
        }
        int i22 = i4 & 16;
        if (i22 == 0) {
            if ((i3 & 24576) == 0) {
                cVarI = cVar;
                i5 |= composerD.changed(cVarI) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    i7 = i;
                    if (composerD.z(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    if ((1572864 & i3) == 0) {
                        i10 = i2;
                        if (composerD.z(i10)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            bVarB = bVar;
                            int i23 = composerD.changed(bVarB) ? 8388608 : 4194304;
                            i5 |= i23;
                        } else {
                            bVarB = bVar;
                        }
                        i5 |= i23;
                    } else {
                        bVarB = bVar;
                    }
                    if ((i5 & 4793491) == 4793490 || !composerD.c()) {
                        composerD.S();
                        if ((i3 & 1) != 0 || composerD.s()) {
                            if (i22 != 0) {
                                cVarI = y1.e.a.i();
                            }
                            if (i6 != 0) {
                                i12 = 1;
                            } else {
                                i12 = i7;
                            }
                            if (i9 != 0) {
                                iB = r3.v.a.b();
                            } else {
                                iB = i10;
                            }
                            if ((i4 & 128) != 0) {
                                bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                                i5 &= -29360129;
                            }
                            i13 = i12;
                            i14 = i5;
                            bVar2 = bVarB;
                            i15 = iB;
                        } else {
                            composerD.r();
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                            }
                            i14 = i5;
                            bVar2 = bVarB;
                            i13 = i7;
                            i15 = i10;
                        }
                        cVar2 = cVarI;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                        }
                        fh0.e eVar3 = (fh0.e) composerD.p(g2.J());
                        tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                        Modifier modifierA = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                        i16 = i14 >> 6;
                        u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        eVar = eVar3;
                        q3.b(composerA, d0VarB, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        e3Var = f3.a;
                        composerD.v(1548954047);
                        List children2 = aVar.getChildren();
                        arrayList = new ArrayList();
                        for (Object obj : children2) {
                            if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                                arrayList.add(obj);
                            }
                        }
                        for (oo0.a aVar3 : arrayList) {
                            Modifier modifierC = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                            e3 e3Var2 = e3Var;
                            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                            iA2 = k1.g.a(composerD, 0);
                            k1.c0 c0VarI2 = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
                            w2.g.a aVar4 = w2.g.y0;
                            function0A2 = aVar4.a();
                            if (composerD.E() == null) {
                                k1.g.d();
                            }
                            composerD.n();
                            if (composerD.C()) {
                                composerD.V(function0A2);
                            } else {
                                composerD.j();
                            }
                            composerA2 = q3.a(composerD);
                            q3.b(composerA2, d0VarA, aVar4.e());
                            q3.b(composerA2, c0VarI2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                                composerA2.I(Integer.valueOf(iA2));
                                composerA2.e(Integer.valueOf(iA2), function2B2);
                            }
                            q3.b(composerA2, modifierE2, aVar4.f());
                            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                            children = aVar3.getChildren();
                            if ((children instanceof Collection) || !children.isEmpty()) {
                                it = children.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        eVar2 = eVar;
                                        int i24 = i16;
                                        composerD.v(79493897);
                                        f2 = tableCellPadding;
                                        i19 = i14;
                                        cVar3 = cVar2;
                                        i18 = i24;
                                        Composer composer2 = composerD;
                                        i20 = i13;
                                        i21 = i15;
                                        g3.b bVar5 = bVar2;
                                        g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar5, composer2, (i19 & 14) | (i24 & 7168) | (57344 & i24) | (458752 & i24), 0);
                                        bVar4 = bVar5;
                                        composerD = composer2;
                                        composerD.t();
                                        Unit unit = Unit.INSTANCE;
                                    } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                        composerD.v(79338401);
                                        fh0.e eVar4 = eVar;
                                        C0084r.a(aVar3, eVar4, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                        eVar2 = eVar4;
                                        composerD.t();
                                        i18 = i16;
                                        cVar3 = cVar2;
                                        i19 = i14;
                                        f2 = tableCellPadding;
                                        i20 = i13;
                                        i21 = i15;
                                        bVar4 = bVar2;
                                    }
                                }
                            } else {
                                eVar2 = eVar;
                                int i25 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i25;
                                Composer composer3 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar6 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar6, composer3, (i19 & 14) | (i25 & 7168) | (57344 & i25) | (458752 & i25), 0);
                                bVar4 = bVar6;
                                composerD = composer3;
                                composerD.t();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            composerD.l();
                            bVar2 = bVar4;
                            i13 = i20;
                            i15 = i21;
                            i16 = i18;
                            e3Var = e3Var2;
                            eVar = eVar2;
                            i14 = i19;
                            cVar2 = cVar3;
                            tableCellPadding = f2;
                            z2Var2 = z2Var;
                        }
                        y1.e.c cVar4 = cVar2;
                        int i26 = i13;
                        int i27 = i15;
                        g3.b bVar7 = bVar2;
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        bVar3 = bVar7;
                        i7 = i26;
                        i17 = i27;
                        cVarI = cVar4;
                    } else {
                        composerD.r();
                        bVar3 = bVarB;
                        i17 = i10;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final y1.e.c cVar5 = cVarI;
                        final int i28 = i7;
                        d3VarF.a(new Function2() { // from class: gh0.j0
                            public final Object invoke(Object obj2, Object obj3) {
                                return m0.j(str, aVar, f, z2Var, cVar5, i28, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i5 |= 1572864;
                i10 = i2;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i23;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar5 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA2 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA2);
                    w2.g.a aVar5 = w2.g.y0;
                    function0A = aVar5.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar5;
                    q3.b(composerA, d0VarB2, aVar5.e());
                    q3.b(composerA, c0VarI3, aVar5.g());
                    function2B = aVar5.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar5.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children3 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC2 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var3 = e3Var;
                        u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC2);
                        w2.g.a aVar6 = w2.g.y0;
                        function0A2 = aVar6.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA2, aVar6.e());
                        q3.b(composerA2, c0VarI4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE4, aVar6.f());
                        androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i29 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i29;
                                    Composer composer4 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar8 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar8, composer4, (i19 & 14) | (i29 & 7168) | (57344 & i29) | (458752 & i29), 0);
                                    bVar4 = bVar8;
                                    composerD = composer4;
                                    composerD.t();
                                    Unit unit3 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar6 = eVar;
                                    C0084r.a(aVar3, eVar6, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar6;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i210 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i210;
                                    Composer composer5 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar9 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar9, composer5, (i19 & 14) | (i210 & 7168) | (57344 & i210) | (458752 & i210), 0);
                                    bVar4 = bVar9;
                                    composerD = composer5;
                                    composerD.t();
                                    Unit unit4 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar7 = eVar;
                                    C0084r.a(aVar3, eVar7, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar7;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var3;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar6 = cVar2;
                    int i211 = i13;
                    int i212 = i15;
                    g3.b bVar10 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar10;
                    i7 = i211;
                    i17 = i212;
                    cVarI = cVar6;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar8 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA3 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB3 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierA3);
                    w2.g.a aVar7 = w2.g.y0;
                    function0A = aVar7.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar8;
                    q3.b(composerA, d0VarB3, aVar7.e());
                    q3.b(composerA, c0VarI5, aVar7.g());
                    function2B = aVar7.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar7.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children4 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC3 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var4 = e3Var;
                        u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI6 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierC3);
                        w2.g.a aVar8 = w2.g.y0;
                        function0A2 = aVar8.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA3, aVar8.e());
                        q3.b(composerA2, c0VarI6, aVar8.g());
                        function2B2 = aVar8.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE6, aVar8.f());
                        androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i213 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i213;
                                    Composer composer6 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar11 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11, composer6, (i19 & 14) | (i213 & 7168) | (57344 & i213) | (458752 & i213), 0);
                                    bVar4 = bVar11;
                                    composerD = composer6;
                                    composerD.t();
                                    Unit unit5 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar9 = eVar;
                                    C0084r.a(aVar3, eVar9, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar9;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i214 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i214;
                                    Composer composer7 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar12 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar12, composer7, (i19 & 14) | (i214 & 7168) | (57344 & i214) | (458752 & i214), 0);
                                    bVar4 = bVar12;
                                    composerD = composer7;
                                    composerD.t();
                                    Unit unit6 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar10 = eVar;
                                    C0084r.a(aVar3, eVar10, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar10;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var4;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar7 = cVar2;
                    int i215 = i13;
                    int i216 = i15;
                    g3.b bVar13 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar13;
                    i7 = i215;
                    i17 = i216;
                    cVarI = cVar7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar8 = cVarI;
                    final int i217 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, z2Var, cVar8, i217, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            i7 = i;
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i23;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar11 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA4 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB4 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierA4);
                    w2.g.a aVar9 = w2.g.y0;
                    function0A = aVar9.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar11;
                    q3.b(composerA, d0VarB4, aVar9.e());
                    q3.b(composerA, c0VarI7, aVar9.g());
                    function2B = aVar9.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE7, aVar9.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children5 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC4 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var5 = e3Var;
                        u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI8 = composerD.i();
                        Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierC4);
                        w2.g.a aVar10 = w2.g.y0;
                        function0A2 = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA4, aVar10.e());
                        q3.b(composerA2, c0VarI8, aVar10.g());
                        function2B2 = aVar10.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE8, aVar10.f());
                        androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i218 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i218;
                                    Composer composer8 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar14 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar14, composer8, (i19 & 14) | (i218 & 7168) | (57344 & i218) | (458752 & i218), 0);
                                    bVar4 = bVar14;
                                    composerD = composer8;
                                    composerD.t();
                                    Unit unit7 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar12 = eVar;
                                    C0084r.a(aVar3, eVar12, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar12;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i219 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i219;
                                    Composer composer9 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar15 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar15, composer9, (i19 & 14) | (i219 & 7168) | (57344 & i219) | (458752 & i219), 0);
                                    bVar4 = bVar15;
                                    composerD = composer9;
                                    composerD.t();
                                    Unit unit8 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar13 = eVar;
                                    C0084r.a(aVar3, eVar13, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar13;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var5;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar9 = cVar2;
                    int i2110 = i13;
                    int i2111 = i15;
                    g3.b bVar16 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar16;
                    i7 = i2110;
                    i17 = i2111;
                    cVarI = cVar9;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar14 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA5 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB5 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI9 = composerD.i();
                    Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierA5);
                    w2.g.a aVar11 = w2.g.y0;
                    function0A = aVar11.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar14;
                    q3.b(composerA, d0VarB5, aVar11.e());
                    q3.b(composerA, c0VarI9, aVar11.g());
                    function2B = aVar11.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE9, aVar11.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children6 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC5 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var6 = e3Var;
                        u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI10 = composerD.i();
                        Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierC5);
                        w2.g.a aVar12 = w2.g.y0;
                        function0A2 = aVar12.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA5, aVar12.e());
                        q3.b(composerA2, c0VarI10, aVar12.g());
                        function2B2 = aVar12.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE10, aVar12.f());
                        androidx.compose.foundation.layout.f0 f0Var5 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2112 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i2112;
                                    Composer composer10 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar17 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar17, composer10, (i19 & 14) | (i2112 & 7168) | (57344 & i2112) | (458752 & i2112), 0);
                                    bVar4 = bVar17;
                                    composerD = composer10;
                                    composerD.t();
                                    Unit unit9 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar15 = eVar;
                                    C0084r.a(aVar3, eVar15, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar15;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2113 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i2113;
                                    Composer composer11 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar18 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar18, composer11, (i19 & 14) | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113), 0);
                                    bVar4 = bVar18;
                                    composerD = composer11;
                                    composerD.t();
                                    Unit unit10 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar16 = eVar;
                                    C0084r.a(aVar3, eVar16, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar16;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var6;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar10 = cVar2;
                    int i2114 = i13;
                    int i2115 = i15;
                    g3.b bVar19 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar19;
                    i7 = i2114;
                    i17 = i2115;
                    cVarI = cVar10;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar11 = cVarI;
                    final int i2116 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, z2Var, cVar11, i2116, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                i5 |= i23;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar17 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA6 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB6 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI11 = composerD.i();
                Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierA6);
                w2.g.a aVar13 = w2.g.y0;
                function0A = aVar13.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar17;
                q3.b(composerA, d0VarB6, aVar13.e());
                q3.b(composerA, c0VarI11, aVar13.g());
                function2B = aVar13.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE11, aVar13.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children7 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC6 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var7 = e3Var;
                    u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI12 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierC6);
                    w2.g.a aVar14 = w2.g.y0;
                    function0A2 = aVar14.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA6, aVar14.e());
                    q3.b(composerA2, c0VarI12, aVar14.g());
                    function2B2 = aVar14.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE12, aVar14.f());
                    androidx.compose.foundation.layout.f0 f0Var6 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2117 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2117;
                                Composer composer12 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar110 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar110, composer12, (i19 & 14) | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117), 0);
                                bVar4 = bVar110;
                                composerD = composer12;
                                composerD.t();
                                Unit unit11 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar18 = eVar;
                                C0084r.a(aVar3, eVar18, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar18;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2118 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2118;
                                Composer composer13 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar111 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar111, composer13, (i19 & 14) | (i2118 & 7168) | (57344 & i2118) | (458752 & i2118), 0);
                                bVar4 = bVar111;
                                composerD = composer13;
                                composerD.t();
                                Unit unit12 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar19 = eVar;
                                C0084r.a(aVar3, eVar19, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar19;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var7;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar12 = cVar2;
                int i2119 = i13;
                int i21110 = i15;
                g3.b bVar112 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar112;
                i7 = i2119;
                i17 = i21110;
                cVarI = cVar12;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar110 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA7 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB7 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI13 = composerD.i();
                Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierA7);
                w2.g.a aVar15 = w2.g.y0;
                function0A = aVar15.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar110;
                q3.b(composerA, d0VarB7, aVar15.e());
                q3.b(composerA, c0VarI13, aVar15.g());
                function2B = aVar15.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE13, aVar15.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children8 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC7 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var8 = e3Var;
                    u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI14 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierC7);
                    w2.g.a aVar16 = w2.g.y0;
                    function0A2 = aVar16.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA7, aVar16.e());
                    q3.b(composerA2, c0VarI14, aVar16.g());
                    function2B2 = aVar16.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE14, aVar16.f());
                    androidx.compose.foundation.layout.f0 f0Var7 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i21111;
                                Composer composer14 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar113 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar113, composer14, (i19 & 14) | (i21111 & 7168) | (57344 & i21111) | (458752 & i21111), 0);
                                bVar4 = bVar113;
                                composerD = composer14;
                                composerD.t();
                                Unit unit13 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar111 = eVar;
                                C0084r.a(aVar3, eVar111, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar111;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21112 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i21112;
                                Composer composer15 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar114 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar114, composer15, (i19 & 14) | (i21112 & 7168) | (57344 & i21112) | (458752 & i21112), 0);
                                bVar4 = bVar114;
                                composerD = composer15;
                                composerD.t();
                                Unit unit14 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar112 = eVar;
                                C0084r.a(aVar3, eVar112, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar112;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var8;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar13 = cVar2;
                int i21113 = i13;
                int i21114 = i15;
                g3.b bVar115 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar115;
                i7 = i21113;
                i17 = i21114;
                cVarI = cVar13;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar14 = cVarI;
                final int i21115 = i7;
                d3VarF.a(new Function2() { // from class: gh0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, z2Var, cVar14, i21115, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        cVarI = cVar;
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i3) == 0) {
                i7 = i;
                if (composerD.z(i7)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i23;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar113 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA8 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB8 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI15 = composerD.i();
                    Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierA8);
                    w2.g.a aVar17 = w2.g.y0;
                    function0A = aVar17.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar113;
                    q3.b(composerA, d0VarB8, aVar17.e());
                    q3.b(composerA, c0VarI15, aVar17.g());
                    function2B = aVar17.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE15, aVar17.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children9 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC8 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var9 = e3Var;
                        u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI16 = composerD.i();
                        Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierC8);
                        w2.g.a aVar18 = w2.g.y0;
                        function0A2 = aVar18.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA8, aVar18.e());
                        q3.b(composerA2, c0VarI16, aVar18.g());
                        function2B2 = aVar18.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE16, aVar18.f());
                        androidx.compose.foundation.layout.f0 f0Var8 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i21116 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i21116;
                                    Composer composer16 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar116 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar116, composer16, (i19 & 14) | (i21116 & 7168) | (57344 & i21116) | (458752 & i21116), 0);
                                    bVar4 = bVar116;
                                    composerD = composer16;
                                    composerD.t();
                                    Unit unit15 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar114 = eVar;
                                    C0084r.a(aVar3, eVar114, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar114;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i21117 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i21117;
                                    Composer composer17 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar117 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar117, composer17, (i19 & 14) | (i21117 & 7168) | (57344 & i21117) | (458752 & i21117), 0);
                                    bVar4 = bVar117;
                                    composerD = composer17;
                                    composerD.t();
                                    Unit unit16 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar115 = eVar;
                                    C0084r.a(aVar3, eVar115, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar115;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var9;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar15 = cVar2;
                    int i21118 = i13;
                    int i21119 = i15;
                    g3.b bVar118 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar118;
                    i7 = i21118;
                    i17 = i21119;
                    cVarI = cVar15;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    fh0.e eVar116 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierA9 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                    i16 = i14 >> 6;
                    u2.d0 d0VarB9 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI17 = composerD.i();
                    Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierA9);
                    w2.g.a aVar19 = w2.g.y0;
                    function0A = aVar19.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar116;
                    q3.b(composerA, d0VarB9, aVar19.e());
                    q3.b(composerA, c0VarI17, aVar19.g());
                    function2B = aVar19.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE17, aVar19.f());
                    e3Var = f3.a;
                    composerD.v(1548954047);
                    List children10 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        Modifier modifierC9 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        e3 e3Var10 = e3Var;
                        u2.d0 d0VarA9 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI18 = composerD.i();
                        Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierC9);
                        w2.g.a aVar110 = w2.g.y0;
                        function0A2 = aVar110.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarA9, aVar110.e());
                        q3.b(composerA2, c0VarI18, aVar110.g());
                        function2B2 = aVar110.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE18, aVar110.f());
                        androidx.compose.foundation.layout.f0 f0Var9 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211110 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i211110;
                                    Composer composer18 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar119 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar119, composer18, (i19 & 14) | (i211110 & 7168) | (57344 & i211110) | (458752 & i211110), 0);
                                    bVar4 = bVar119;
                                    composerD = composer18;
                                    composerD.t();
                                    Unit unit17 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar117 = eVar;
                                    C0084r.a(aVar3, eVar117, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar117;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211111 = i16;
                                    composerD.v(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i211111;
                                    Composer composer19 = composerD;
                                    i20 = i13;
                                    i21 = i15;
                                    g3.b bVar1110 = bVar2;
                                    g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1110, composer19, (i19 & 14) | (i211111 & 7168) | (57344 & i211111) | (458752 & i211111), 0);
                                    bVar4 = bVar1110;
                                    composerD = composer19;
                                    composerD.t();
                                    Unit unit18 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(79338401);
                                    fh0.e eVar118 = eVar;
                                    C0084r.a(aVar3, eVar118, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar118;
                                    composerD.t();
                                    i18 = i16;
                                    cVar3 = cVar2;
                                    i19 = i14;
                                    f2 = tableCellPadding;
                                    i20 = i13;
                                    i21 = i15;
                                    bVar4 = bVar2;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        e3Var = e3Var10;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        z2Var2 = z2Var;
                    }
                    y1.e.c cVar16 = cVar2;
                    int i211112 = i13;
                    int i211113 = i15;
                    g3.b bVar1111 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar1111;
                    i7 = i211112;
                    i17 = i211113;
                    cVarI = cVar16;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar17 = cVarI;
                    final int i211114 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, z2Var, cVar17, i211114, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                i5 |= i23;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar119 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA10 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB10 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI19 = composerD.i();
                Modifier modifierE19 = androidx.compose.ui.c.e(composerD, modifierA10);
                w2.g.a aVar111 = w2.g.y0;
                function0A = aVar111.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar119;
                q3.b(composerA, d0VarB10, aVar111.e());
                q3.b(composerA, c0VarI19, aVar111.g());
                function2B = aVar111.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE19, aVar111.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children11 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC10 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var11 = e3Var;
                    u2.d0 d0VarA10 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI110 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierC10);
                    w2.g.a aVar112 = w2.g.y0;
                    function0A2 = aVar112.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA10, aVar112.e());
                    q3.b(composerA2, c0VarI110, aVar112.g());
                    function2B2 = aVar112.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE110, aVar112.f());
                    androidx.compose.foundation.layout.f0 f0Var10 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211115 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211115;
                                Composer composer110 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1112 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1112, composer110, (i19 & 14) | (i211115 & 7168) | (57344 & i211115) | (458752 & i211115), 0);
                                bVar4 = bVar1112;
                                composerD = composer110;
                                composerD.t();
                                Unit unit19 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1110 = eVar;
                                C0084r.a(aVar3, eVar1110, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1110;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211116 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211116;
                                Composer composer111 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1113 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1113, composer111, (i19 & 14) | (i211116 & 7168) | (57344 & i211116) | (458752 & i211116), 0);
                                bVar4 = bVar1113;
                                composerD = composer111;
                                composerD.t();
                                Unit unit110 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1111 = eVar;
                                C0084r.a(aVar3, eVar1111, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1111;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var11;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar18 = cVar2;
                int i211117 = i13;
                int i211118 = i15;
                g3.b bVar1114 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar1114;
                i7 = i211117;
                i17 = i211118;
                cVarI = cVar18;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar1112 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA11 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB11 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI111 = composerD.i();
                Modifier modifierE111 = androidx.compose.ui.c.e(composerD, modifierA11);
                w2.g.a aVar113 = w2.g.y0;
                function0A = aVar113.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1112;
                q3.b(composerA, d0VarB11, aVar113.e());
                q3.b(composerA, c0VarI111, aVar113.g());
                function2B = aVar113.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111, aVar113.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children12 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC11 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var12 = e3Var;
                    u2.d0 d0VarA11 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI112 = composerD.i();
                    Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierC11);
                    w2.g.a aVar114 = w2.g.y0;
                    function0A2 = aVar114.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA11, aVar114.e());
                    q3.b(composerA2, c0VarI112, aVar114.g());
                    function2B2 = aVar114.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE112, aVar114.f());
                    androidx.compose.foundation.layout.f0 f0Var11 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211119 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211119;
                                Composer composer112 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1115 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1115, composer112, (i19 & 14) | (i211119 & 7168) | (57344 & i211119) | (458752 & i211119), 0);
                                bVar4 = bVar1115;
                                composerD = composer112;
                                composerD.t();
                                Unit unit111 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1113 = eVar;
                                C0084r.a(aVar3, eVar1113, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1113;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111110 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111110;
                                Composer composer113 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1116 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1116, composer113, (i19 & 14) | (i2111110 & 7168) | (57344 & i2111110) | (458752 & i2111110), 0);
                                bVar4 = bVar1116;
                                composerD = composer113;
                                composerD.t();
                                Unit unit112 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1114 = eVar;
                                C0084r.a(aVar3, eVar1114, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1114;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var12;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar19 = cVar2;
                int i2111111 = i13;
                int i2111112 = i15;
                g3.b bVar1117 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar1117;
                i7 = i2111111;
                i17 = i2111112;
                cVarI = cVar19;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar110 = cVarI;
                final int i2111113 = i7;
                d3VarF.a(new Function2() { // from class: gh0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, z2Var, cVar110, i2111113, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        i7 = i;
        i9 = i4 & 64;
        if (i9 != 0) {
            if ((1572864 & i3) == 0) {
                i10 = i2;
                if (composerD.z(i10)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i23;
                } else {
                    bVarB = bVar;
                }
                i5 |= i23;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar1115 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA12 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB12 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI113 = composerD.i();
                Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierA12);
                w2.g.a aVar115 = w2.g.y0;
                function0A = aVar115.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1115;
                q3.b(composerA, d0VarB12, aVar115.e());
                q3.b(composerA, c0VarI113, aVar115.g());
                function2B = aVar115.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE113, aVar115.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children13 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC12 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var13 = e3Var;
                    u2.d0 d0VarA12 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI114 = composerD.i();
                    Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierC12);
                    w2.g.a aVar116 = w2.g.y0;
                    function0A2 = aVar116.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA12, aVar116.e());
                    q3.b(composerA2, c0VarI114, aVar116.g());
                    function2B2 = aVar116.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE114, aVar116.f());
                    androidx.compose.foundation.layout.f0 f0Var12 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111114 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111114;
                                Composer composer114 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1118 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1118, composer114, (i19 & 14) | (i2111114 & 7168) | (57344 & i2111114) | (458752 & i2111114), 0);
                                bVar4 = bVar1118;
                                composerD = composer114;
                                composerD.t();
                                Unit unit113 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1116 = eVar;
                                C0084r.a(aVar3, eVar1116, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1116;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111115 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111115;
                                Composer composer115 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar1119 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar1119, composer115, (i19 & 14) | (i2111115 & 7168) | (57344 & i2111115) | (458752 & i2111115), 0);
                                bVar4 = bVar1119;
                                composerD = composer115;
                                composerD.t();
                                Unit unit114 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1117 = eVar;
                                C0084r.a(aVar3, eVar1117, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1117;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var13;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar111 = cVar2;
                int i2111116 = i13;
                int i2111117 = i15;
                g3.b bVar11110 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar11110;
                i7 = i2111116;
                i17 = i2111117;
                cVarI = cVar111;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                fh0.e eVar1118 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierA13 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
                i16 = i14 >> 6;
                u2.d0 d0VarB13 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI115 = composerD.i();
                Modifier modifierE115 = androidx.compose.ui.c.e(composerD, modifierA13);
                w2.g.a aVar117 = w2.g.y0;
                function0A = aVar117.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1118;
                q3.b(composerA, d0VarB13, aVar117.e());
                q3.b(composerA, c0VarI115, aVar117.g());
                function2B = aVar117.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE115, aVar117.f());
                e3Var = f3.a;
                composerD.v(1548954047);
                List children14 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    Modifier modifierC13 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    e3 e3Var14 = e3Var;
                    u2.d0 d0VarA13 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI116 = composerD.i();
                    Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierC13);
                    w2.g.a aVar118 = w2.g.y0;
                    function0A2 = aVar118.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarA13, aVar118.e());
                    q3.b(composerA2, c0VarI116, aVar118.g());
                    function2B2 = aVar118.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE116, aVar118.f());
                    androidx.compose.foundation.layout.f0 f0Var13 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111118 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111118;
                                Composer composer116 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar11111 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11111, composer116, (i19 & 14) | (i2111118 & 7168) | (57344 & i2111118) | (458752 & i2111118), 0);
                                bVar4 = bVar11111;
                                composerD = composer116;
                                composerD.t();
                                Unit unit115 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar1119 = eVar;
                                C0084r.a(aVar3, eVar1119, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1119;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111119 = i16;
                                composerD.v(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111119;
                                Composer composer117 = composerD;
                                i20 = i13;
                                i21 = i15;
                                g3.b bVar11112 = bVar2;
                                g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11112, composer117, (i19 & 14) | (i2111119 & 7168) | (57344 & i2111119) | (458752 & i2111119), 0);
                                bVar4 = bVar11112;
                                composerD = composer117;
                                composerD.t();
                                Unit unit116 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(79338401);
                                fh0.e eVar11110 = eVar;
                                C0084r.a(aVar3, eVar11110, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar11110;
                                composerD.t();
                                i18 = i16;
                                cVar3 = cVar2;
                                i19 = i14;
                                f2 = tableCellPadding;
                                i20 = i13;
                                i21 = i15;
                                bVar4 = bVar2;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    e3Var = e3Var14;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    z2Var2 = z2Var;
                }
                y1.e.c cVar112 = cVar2;
                int i21111110 = i13;
                int i21111111 = i15;
                g3.b bVar11113 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar11113;
                i7 = i21111110;
                i17 = i21111111;
                cVarI = cVar112;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar113 = cVarI;
                final int i21111112 = i7;
                d3VarF.a(new Function2() { // from class: gh0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, z2Var, cVar113, i21111112, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 1572864;
        i10 = i2;
        if ((i3 & 12582912) == 0) {
            if ((i4 & 128) == 0) {
                bVarB = bVar;
                if (composerD.changed(bVarB)) {
                }
                i5 |= i23;
            } else {
                bVarB = bVar;
            }
            i5 |= i23;
        } else {
            bVarB = bVar;
        }
        if ((i5 & 4793491) == 4793490) {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            } else {
                if (i22 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            }
            cVar2 = cVarI;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
            }
            fh0.e eVar11111 = (fh0.e) composerD.p(g2.J());
            tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
            Modifier modifierA14 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
            i16 = i14 >> 6;
            u2.d0 d0VarB14 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI117 = composerD.i();
            Modifier modifierE117 = androidx.compose.ui.c.e(composerD, modifierA14);
            w2.g.a aVar119 = w2.g.y0;
            function0A = aVar119.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            eVar = eVar11111;
            q3.b(composerA, d0VarB14, aVar119.e());
            q3.b(composerA, c0VarI117, aVar119.g());
            function2B = aVar119.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE117, aVar119.f());
            e3Var = f3.a;
            composerD.v(1548954047);
            List children15 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r46.hasNext()) {
                Modifier modifierC14 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                e3 e3Var15 = e3Var;
                u2.d0 d0VarA14 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA2 = k1.g.a(composerD, 0);
                k1.c0 c0VarI118 = composerD.i();
                Modifier modifierE118 = androidx.compose.ui.c.e(composerD, modifierC14);
                w2.g.a aVar1110 = w2.g.y0;
                function0A2 = aVar1110.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA14, aVar1110.e());
                q3.b(composerA2, c0VarI118, aVar1110.g());
                function2B2 = aVar1110.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE118, aVar1110.f());
                androidx.compose.foundation.layout.f0 f0Var14 = androidx.compose.foundation.layout.f0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111113 = i16;
                            composerD.v(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111113;
                            Composer composer118 = composerD;
                            i20 = i13;
                            i21 = i15;
                            g3.b bVar11114 = bVar2;
                            g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11114, composer118, (i19 & 14) | (i21111113 & 7168) | (57344 & i21111113) | (458752 & i21111113), 0);
                            bVar4 = bVar11114;
                            composerD = composer118;
                            composerD.t();
                            Unit unit117 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(79338401);
                            fh0.e eVar11112 = eVar;
                            C0084r.a(aVar3, eVar11112, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11112;
                            composerD.t();
                            i18 = i16;
                            cVar3 = cVar2;
                            i19 = i14;
                            f2 = tableCellPadding;
                            i20 = i13;
                            i21 = i15;
                            bVar4 = bVar2;
                        }
                    }
                } else {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111114 = i16;
                            composerD.v(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111114;
                            Composer composer119 = composerD;
                            i20 = i13;
                            i21 = i15;
                            g3.b bVar11115 = bVar2;
                            g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11115, composer119, (i19 & 14) | (i21111114 & 7168) | (57344 & i21111114) | (458752 & i21111114), 0);
                            bVar4 = bVar11115;
                            composerD = composer119;
                            composerD.t();
                            Unit unit118 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(79338401);
                            fh0.e eVar11113 = eVar;
                            C0084r.a(aVar3, eVar11113, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11113;
                            composerD.t();
                            i18 = i16;
                            cVar3 = cVar2;
                            i19 = i14;
                            f2 = tableCellPadding;
                            i20 = i13;
                            i21 = i15;
                            bVar4 = bVar2;
                        }
                    }
                }
                composerD.l();
                bVar2 = bVar4;
                i13 = i20;
                i15 = i21;
                i16 = i18;
                e3Var = e3Var15;
                eVar = eVar2;
                i14 = i19;
                cVar2 = cVar3;
                tableCellPadding = f2;
                z2Var2 = z2Var;
            }
            y1.e.c cVar114 = cVar2;
            int i21111115 = i13;
            int i21111116 = i15;
            g3.b bVar11116 = bVar2;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVar11116;
            i7 = i21111115;
            i17 = i21111116;
            cVarI = cVar114;
        } else {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            } else {
                if (i22 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            }
            cVar2 = cVarI;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
            }
            fh0.e eVar11114 = (fh0.e) composerD.p(g2.J());
            tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
            Modifier modifierA15 = t1.a(g3.y(Modifier.a, f, 0.0f, 2, (Object) null), v1.Max);
            i16 = i14 >> 6;
            u2.d0 d0VarB15 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i16 & 896) >> 3) & 112);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI119 = composerD.i();
            Modifier modifierE119 = androidx.compose.ui.c.e(composerD, modifierA15);
            w2.g.a aVar1111 = w2.g.y0;
            function0A = aVar1111.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            eVar = eVar11114;
            q3.b(composerA, d0VarB15, aVar1111.e());
            q3.b(composerA, c0VarI119, aVar1111.g());
            function2B = aVar1111.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE119, aVar1111.f());
            e3Var = f3.a;
            composerD.v(1548954047);
            List children16 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r46.hasNext()) {
                Modifier modifierC15 = e3.c(e3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                e3 e3Var16 = e3Var;
                u2.d0 d0VarA15 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA2 = k1.g.a(composerD, 0);
                k1.c0 c0VarI1110 = composerD.i();
                Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, modifierC15);
                w2.g.a aVar1112 = w2.g.y0;
                function0A2 = aVar1112.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA15, aVar1112.e());
                q3.b(composerA2, c0VarI1110, aVar1112.g());
                function2B2 = aVar1112.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE1110, aVar1112.f());
                androidx.compose.foundation.layout.f0 f0Var15 = androidx.compose.foundation.layout.f0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111117 = i16;
                            composerD.v(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111117;
                            Composer composer1110 = composerD;
                            i20 = i13;
                            i21 = i15;
                            g3.b bVar11117 = bVar2;
                            g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11117, composer1110, (i19 & 14) | (i21111117 & 7168) | (57344 & i21111117) | (458752 & i21111117), 0);
                            bVar4 = bVar11117;
                            composerD = composer1110;
                            composerD.t();
                            Unit unit119 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(79338401);
                            fh0.e eVar11115 = eVar;
                            C0084r.a(aVar3, eVar11115, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11115;
                            composerD.t();
                            i18 = i16;
                            cVar3 = cVar2;
                            i19 = i14;
                            f2 = tableCellPadding;
                            i20 = i13;
                            i21 = i15;
                            bVar4 = bVar2;
                        }
                    }
                } else {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111118 = i16;
                            composerD.v(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111118;
                            Composer composer1111 = composerD;
                            i20 = i13;
                            i21 = i15;
                            g3.b bVar11118 = bVar2;
                            g(str, aVar3, z2.c(z2Var2, 0L, 0L, k3.d0.b.b(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), i20, i21, bVar11118, composer1111, (i19 & 14) | (i21111118 & 7168) | (57344 & i21111118) | (458752 & i21111118), 0);
                            bVar4 = bVar11118;
                            composerD = composer1111;
                            composerD.t();
                            Unit unit1110 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(79338401);
                            fh0.e eVar11116 = eVar;
                            C0084r.a(aVar3, eVar11116, str, false, false, composerD, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11116;
                            composerD.t();
                            i18 = i16;
                            cVar3 = cVar2;
                            i19 = i14;
                            f2 = tableCellPadding;
                            i20 = i13;
                            i21 = i15;
                            bVar4 = bVar2;
                        }
                    }
                }
                composerD.l();
                bVar2 = bVar4;
                i13 = i20;
                i15 = i21;
                i16 = i18;
                e3Var = e3Var16;
                eVar = eVar2;
                i14 = i19;
                cVar2 = cVar3;
                tableCellPadding = f2;
                z2Var2 = z2Var;
            }
            y1.e.c cVar115 = cVar2;
            int i21111119 = i13;
            int i211111110 = i15;
            g3.b bVar11119 = bVar2;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVar11119;
            i7 = i21111119;
            i17 = i211111110;
            cVarI = cVar115;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final y1.e.c cVar116 = cVarI;
            final int i211111111 = i7;
            d3VarF.a(new Function2() { // from class: gh0.j0
                public final Object invoke(Object obj2, Object obj3) {
                    return m0.j(str, aVar, f, z2Var, cVar116, i211111111, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, oo0.a aVar, float f, z2 z2Var, y1.e.c cVar, int i, int i2, g3.b bVar, int i3, int i4, Composer composer, int i5) {
        i(str, aVar, f, z2Var, cVar, i, i2, bVar, composer, k1.k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x0132  */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:110:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:124:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x022e  */
    /* JADX WARN: Code duplicated, block: B:139:0x024f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0292  */
    /* JADX WARN: Code duplicated, block: B:144:0x029e  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0305  */
    /* JADX WARN: Code duplicated, block: B:159:0x030f  */
    /* JADX WARN: Code duplicated, block: B:162:0x034b A[LOOP:2: B:157:0x0309->B:162:0x034b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x039e  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:174:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    public static final void k(final String str, final oo0.a aVar, final float f, final z2 z2Var, y1.e.c cVar, int i, int i2, g3.b bVar, Composer composer, final int i3, final int i4) {
        int i5;
        y1.e.c cVarI;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        g3.b bVarB;
        int i12;
        int iB;
        int i13;
        int i14;
        g3.b bVar2;
        float tableCellPadding;
        int i15;
        int iA;
        int i16;
        Function0 function0A;
        Composer composerA;
        fh0.e eVar;
        Function2 function2B;
        f3 f3Var;
        ArrayList<oo0.a> arrayList;
        final g3.b bVar3;
        final int i17;
        int iA2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        List children;
        Iterator it;
        fh0.e eVar2;
        int i18;
        int i19;
        g3.b bVar4;
        int i20;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "header");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(-740311018);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerD.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerD.x(f) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerD.changed(z2Var) ? 2048 : 1024;
        }
        int i21 = i4 & 16;
        if (i21 == 0) {
            if ((i3 & 24576) == 0) {
                cVarI = cVar;
                i5 |= composerD.changed(cVarI) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    i7 = i;
                    if (composerD.z(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    if ((1572864 & i3) == 0) {
                        i10 = i2;
                        if (composerD.z(i10)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            bVarB = bVar;
                            int i22 = composerD.changed(bVarB) ? 8388608 : 4194304;
                            i5 |= i22;
                        } else {
                            bVarB = bVar;
                        }
                        i5 |= i22;
                    } else {
                        bVarB = bVar;
                    }
                    if ((i5 & 4793491) == 4793490 || !composerD.c()) {
                        composerD.S();
                        if ((i3 & 1) != 0 || composerD.s()) {
                            if (i21 != 0) {
                                cVarI = y1.e.a.i();
                            }
                            if (i6 != 0) {
                                i12 = 1;
                            } else {
                                i12 = i7;
                            }
                            if (i9 != 0) {
                                iB = r3.v.a.b();
                            } else {
                                iB = i10;
                            }
                            if ((i4 & 128) != 0) {
                                bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                                i5 &= -29360129;
                            }
                            i13 = i12;
                            i14 = i5;
                            bVar2 = bVarB;
                            i10 = iB;
                        } else {
                            composerD.r();
                            if ((i4 & 128) != 0) {
                                i5 &= -29360129;
                            }
                            i14 = i5;
                            bVar2 = bVarB;
                            i13 = i7;
                        }
                        y1.e.c cVar2 = cVarI;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                        }
                        fh0.e eVar3 = (fh0.e) composerD.p(g2.J());
                        tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                        Modifier modifierY = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                        i15 = i14 >> 6;
                        u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar2, composerD, ((i15 & 896) >> 3) & 112);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierY);
                        w2.g.a aVar2 = w2.g.y0;
                        i16 = i14;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        eVar = eVar3;
                        q3.b(composerA, d0VarB, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        f3Var = f3.a;
                        composerD.v(-103887751);
                        List children2 = aVar.getChildren();
                        arrayList = new ArrayList();
                        for (Object obj : children2) {
                            if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                                arrayList.add(obj);
                            }
                        }
                        for (oo0.a aVar3 : arrayList) {
                            Modifier modifierC = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                            iA2 = k1.g.a(composerD, 0);
                            k1.c0 c0VarI2 = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
                            w2.g.a aVar4 = w2.g.y0;
                            function0A2 = aVar4.a();
                            if (composerD.E() == null) {
                                k1.g.d();
                            }
                            composerD.n();
                            if (composerD.C()) {
                                composerD.V(function0A2);
                            } else {
                                composerD.j();
                            }
                            composerA2 = q3.a(composerD);
                            float f2 = tableCellPadding;
                            q3.b(composerA2, d0VarA, aVar4.e());
                            q3.b(composerA2, c0VarI2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                                composerA2.I(Integer.valueOf(iA2));
                                composerA2.e(Integer.valueOf(iA2), function2B2);
                            }
                            q3.b(composerA2, modifierE2, aVar4.f());
                            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                            children = aVar3.getChildren();
                            if ((children instanceof Collection) || !children.isEmpty()) {
                                it = children.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        eVar2 = eVar;
                                        int i23 = i15;
                                        composerD.v(976677877);
                                        Composer composer2 = composerD;
                                        i18 = i13;
                                        i19 = i10;
                                        g3.b bVar5 = bVar2;
                                        i20 = i23;
                                        g(str, aVar3, z2Var, i18, i19, bVar5, composer2, (i16 & 14) | ((i16 >> 3) & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23), 0);
                                        bVar4 = bVar5;
                                        composerD = composer2;
                                        composerD.t();
                                        Unit unit = Unit.INSTANCE;
                                    } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                        composerD.v(976528612);
                                        int i24 = i15;
                                        fh0.e eVar4 = eVar;
                                        C0084r.a(aVar3, eVar4, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                        eVar2 = eVar4;
                                        composerD.t();
                                        i18 = i13;
                                        i19 = i10;
                                        bVar4 = bVar2;
                                        i20 = i24;
                                    }
                                }
                            } else {
                                eVar2 = eVar;
                                int i25 = i15;
                                composerD.v(976677877);
                                Composer composer3 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar6 = bVar2;
                                i20 = i25;
                                g(str, aVar3, z2Var, i18, i19, bVar6, composer3, (i16 & 14) | ((i16 >> 3) & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25), 0);
                                bVar4 = bVar6;
                                composerD = composer3;
                                composerD.t();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            composerD.l();
                            bVar2 = bVar4;
                            i10 = i19;
                            i15 = i20;
                            tableCellPadding = f2;
                            eVar = eVar2;
                            i13 = i18;
                        }
                        int i26 = i13;
                        int i27 = i10;
                        g3.b bVar7 = bVar2;
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        bVar3 = bVar7;
                        i17 = i27;
                        cVarI = cVar2;
                        i7 = i26;
                    } else {
                        composerD.r();
                        bVar3 = bVarB;
                        i17 = i10;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        final y1.e.c cVar3 = cVarI;
                        final int i28 = i7;
                        d3VarF.a(new Function2() { // from class: gh0.k0
                            public final Object invoke(Object obj2, Object obj3) {
                                return m0.l(str, aVar, f, z2Var, cVar3, i28, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i5 |= 1572864;
                i10 = i2;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i22;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar4 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar5 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY2 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar4, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierY2);
                    w2.g.a aVar5 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar5.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar5;
                    q3.b(composerA, d0VarB2, aVar5.e());
                    q3.b(composerA, c0VarI3, aVar5.g());
                    function2B = aVar5.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar5.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children3 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC2 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC2);
                        w2.g.a aVar6 = w2.g.y0;
                        function0A2 = aVar6.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f3 = tableCellPadding;
                        q3.b(composerA2, d0VarA2, aVar6.e());
                        q3.b(composerA2, c0VarI4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE4, aVar6.f());
                        androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i29 = i15;
                                    composerD.v(976677877);
                                    Composer composer4 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar8 = bVar2;
                                    i20 = i29;
                                    g(str, aVar3, z2Var, i18, i19, bVar8, composer4, (i16 & 14) | ((i16 >> 3) & 896) | (i29 & 7168) | (57344 & i29) | (458752 & i29), 0);
                                    bVar4 = bVar8;
                                    composerD = composer4;
                                    composerD.t();
                                    Unit unit3 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i210 = i15;
                                    fh0.e eVar6 = eVar;
                                    C0084r.a(aVar3, eVar6, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar6;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i210;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211 = i15;
                                    composerD.v(976677877);
                                    Composer composer5 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar9 = bVar2;
                                    i20 = i211;
                                    g(str, aVar3, z2Var, i18, i19, bVar9, composer5, (i16 & 14) | ((i16 >> 3) & 896) | (i211 & 7168) | (57344 & i211) | (458752 & i211), 0);
                                    bVar4 = bVar9;
                                    composerD = composer5;
                                    composerD.t();
                                    Unit unit4 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i212 = i15;
                                    fh0.e eVar7 = eVar;
                                    C0084r.a(aVar3, eVar7, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar7;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i212;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f3;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i213 = i13;
                    int i214 = i10;
                    g3.b bVar10 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar10;
                    i17 = i214;
                    cVarI = cVar4;
                    i7 = i213;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar5 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar8 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY3 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB3 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar5, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierY3);
                    w2.g.a aVar7 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar7.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar8;
                    q3.b(composerA, d0VarB3, aVar7.e());
                    q3.b(composerA, c0VarI5, aVar7.g());
                    function2B = aVar7.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar7.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children4 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC3 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI6 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierC3);
                        w2.g.a aVar8 = w2.g.y0;
                        function0A2 = aVar8.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f4 = tableCellPadding;
                        q3.b(composerA2, d0VarA3, aVar8.e());
                        q3.b(composerA2, c0VarI6, aVar8.g());
                        function2B2 = aVar8.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE6, aVar8.f());
                        androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i215 = i15;
                                    composerD.v(976677877);
                                    Composer composer6 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar11 = bVar2;
                                    i20 = i215;
                                    g(str, aVar3, z2Var, i18, i19, bVar11, composer6, (i16 & 14) | ((i16 >> 3) & 896) | (i215 & 7168) | (57344 & i215) | (458752 & i215), 0);
                                    bVar4 = bVar11;
                                    composerD = composer6;
                                    composerD.t();
                                    Unit unit5 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i216 = i15;
                                    fh0.e eVar9 = eVar;
                                    C0084r.a(aVar3, eVar9, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar9;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i216;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i217 = i15;
                                    composerD.v(976677877);
                                    Composer composer7 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar12 = bVar2;
                                    i20 = i217;
                                    g(str, aVar3, z2Var, i18, i19, bVar12, composer7, (i16 & 14) | ((i16 >> 3) & 896) | (i217 & 7168) | (57344 & i217) | (458752 & i217), 0);
                                    bVar4 = bVar12;
                                    composerD = composer7;
                                    composerD.t();
                                    Unit unit6 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i218 = i15;
                                    fh0.e eVar10 = eVar;
                                    C0084r.a(aVar3, eVar10, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar10;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i218;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f4;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i219 = i13;
                    int i2110 = i10;
                    g3.b bVar13 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar13;
                    i17 = i2110;
                    cVarI = cVar5;
                    i7 = i219;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar6 = cVarI;
                    final int i220 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, z2Var, cVar6, i220, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 196608;
            i7 = i;
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i22;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar7 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar11 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY4 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB4 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar7, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierY4);
                    w2.g.a aVar9 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar9.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar11;
                    q3.b(composerA, d0VarB4, aVar9.e());
                    q3.b(composerA, c0VarI7, aVar9.g());
                    function2B = aVar9.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE7, aVar9.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children5 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC4 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI8 = composerD.i();
                        Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierC4);
                        w2.g.a aVar10 = w2.g.y0;
                        function0A2 = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f5 = tableCellPadding;
                        q3.b(composerA2, d0VarA4, aVar10.e());
                        q3.b(composerA2, c0VarI8, aVar10.g());
                        function2B2 = aVar10.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE8, aVar10.f());
                        androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2111 = i15;
                                    composerD.v(976677877);
                                    Composer composer8 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar14 = bVar2;
                                    i20 = i2111;
                                    g(str, aVar3, z2Var, i18, i19, bVar14, composer8, (i16 & 14) | ((i16 >> 3) & 896) | (i2111 & 7168) | (57344 & i2111) | (458752 & i2111), 0);
                                    bVar4 = bVar14;
                                    composerD = composer8;
                                    composerD.t();
                                    Unit unit7 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i2112 = i15;
                                    fh0.e eVar12 = eVar;
                                    C0084r.a(aVar3, eVar12, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar12;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2112;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2113 = i15;
                                    composerD.v(976677877);
                                    Composer composer9 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar15 = bVar2;
                                    i20 = i2113;
                                    g(str, aVar3, z2Var, i18, i19, bVar15, composer9, (i16 & 14) | ((i16 >> 3) & 896) | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113), 0);
                                    bVar4 = bVar15;
                                    composerD = composer9;
                                    composerD.t();
                                    Unit unit8 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i2114 = i15;
                                    fh0.e eVar13 = eVar;
                                    C0084r.a(aVar3, eVar13, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar13;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2114;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f5;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i2115 = i13;
                    int i2116 = i10;
                    g3.b bVar16 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar16;
                    i17 = i2116;
                    cVarI = cVar7;
                    i7 = i2115;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar8 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar14 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY5 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB5 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar8, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI9 = composerD.i();
                    Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierY5);
                    w2.g.a aVar11 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar11.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar14;
                    q3.b(composerA, d0VarB5, aVar11.e());
                    q3.b(composerA, c0VarI9, aVar11.g());
                    function2B = aVar11.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE9, aVar11.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children6 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC5 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI10 = composerD.i();
                        Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierC5);
                        w2.g.a aVar12 = w2.g.y0;
                        function0A2 = aVar12.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f6 = tableCellPadding;
                        q3.b(composerA2, d0VarA5, aVar12.e());
                        q3.b(composerA2, c0VarI10, aVar12.g());
                        function2B2 = aVar12.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE10, aVar12.f());
                        androidx.compose.foundation.layout.f0 f0Var5 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2117 = i15;
                                    composerD.v(976677877);
                                    Composer composer10 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar17 = bVar2;
                                    i20 = i2117;
                                    g(str, aVar3, z2Var, i18, i19, bVar17, composer10, (i16 & 14) | ((i16 >> 3) & 896) | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117), 0);
                                    bVar4 = bVar17;
                                    composerD = composer10;
                                    composerD.t();
                                    Unit unit9 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i2118 = i15;
                                    fh0.e eVar15 = eVar;
                                    C0084r.a(aVar3, eVar15, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar15;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2118;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2119 = i15;
                                    composerD.v(976677877);
                                    Composer composer11 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar18 = bVar2;
                                    i20 = i2119;
                                    g(str, aVar3, z2Var, i18, i19, bVar18, composer11, (i16 & 14) | ((i16 >> 3) & 896) | (i2119 & 7168) | (57344 & i2119) | (458752 & i2119), 0);
                                    bVar4 = bVar18;
                                    composerD = composer11;
                                    composerD.t();
                                    Unit unit10 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i21110 = i15;
                                    fh0.e eVar16 = eVar;
                                    C0084r.a(aVar3, eVar16, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar16;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i21110;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f6;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i21111 = i13;
                    int i21112 = i10;
                    g3.b bVar19 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar19;
                    i17 = i21112;
                    cVarI = cVar8;
                    i7 = i21111;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar9 = cVarI;
                    final int i221 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, z2Var, cVar9, i221, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                i5 |= i22;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar10 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar17 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY6 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB6 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar10, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI11 = composerD.i();
                Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierY6);
                w2.g.a aVar13 = w2.g.y0;
                i16 = i14;
                function0A = aVar13.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar17;
                q3.b(composerA, d0VarB6, aVar13.e());
                q3.b(composerA, c0VarI11, aVar13.g());
                function2B = aVar13.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE11, aVar13.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children7 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC6 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI12 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierC6);
                    w2.g.a aVar14 = w2.g.y0;
                    function0A2 = aVar14.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f7 = tableCellPadding;
                    q3.b(composerA2, d0VarA6, aVar14.e());
                    q3.b(composerA2, c0VarI12, aVar14.g());
                    function2B2 = aVar14.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE12, aVar14.f());
                    androidx.compose.foundation.layout.f0 f0Var6 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21113 = i15;
                                composerD.v(976677877);
                                Composer composer12 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar110 = bVar2;
                                i20 = i21113;
                                g(str, aVar3, z2Var, i18, i19, bVar110, composer12, (i16 & 14) | ((i16 >> 3) & 896) | (i21113 & 7168) | (57344 & i21113) | (458752 & i21113), 0);
                                bVar4 = bVar110;
                                composerD = composer12;
                                composerD.t();
                                Unit unit11 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i21114 = i15;
                                fh0.e eVar18 = eVar;
                                C0084r.a(aVar3, eVar18, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar18;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21114;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21115 = i15;
                                composerD.v(976677877);
                                Composer composer13 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar111 = bVar2;
                                i20 = i21115;
                                g(str, aVar3, z2Var, i18, i19, bVar111, composer13, (i16 & 14) | ((i16 >> 3) & 896) | (i21115 & 7168) | (57344 & i21115) | (458752 & i21115), 0);
                                bVar4 = bVar111;
                                composerD = composer13;
                                composerD.t();
                                Unit unit12 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i21116 = i15;
                                fh0.e eVar19 = eVar;
                                C0084r.a(aVar3, eVar19, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar19;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21116;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f7;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21117 = i13;
                int i21118 = i10;
                g3.b bVar112 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar112;
                i17 = i21118;
                cVarI = cVar10;
                i7 = i21117;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar11 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar110 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY7 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB7 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar11, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI13 = composerD.i();
                Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierY7);
                w2.g.a aVar15 = w2.g.y0;
                i16 = i14;
                function0A = aVar15.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar110;
                q3.b(composerA, d0VarB7, aVar15.e());
                q3.b(composerA, c0VarI13, aVar15.g());
                function2B = aVar15.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE13, aVar15.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children8 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC7 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI14 = composerD.i();
                    Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierC7);
                    w2.g.a aVar16 = w2.g.y0;
                    function0A2 = aVar16.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f8 = tableCellPadding;
                    q3.b(composerA2, d0VarA7, aVar16.e());
                    q3.b(composerA2, c0VarI14, aVar16.g());
                    function2B2 = aVar16.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE14, aVar16.f());
                    androidx.compose.foundation.layout.f0 f0Var7 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21119 = i15;
                                composerD.v(976677877);
                                Composer composer14 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar113 = bVar2;
                                i20 = i21119;
                                g(str, aVar3, z2Var, i18, i19, bVar113, composer14, (i16 & 14) | ((i16 >> 3) & 896) | (i21119 & 7168) | (57344 & i21119) | (458752 & i21119), 0);
                                bVar4 = bVar113;
                                composerD = composer14;
                                composerD.t();
                                Unit unit13 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211110 = i15;
                                fh0.e eVar111 = eVar;
                                C0084r.a(aVar3, eVar111, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar111;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211110;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211111 = i15;
                                composerD.v(976677877);
                                Composer composer15 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar114 = bVar2;
                                i20 = i211111;
                                g(str, aVar3, z2Var, i18, i19, bVar114, composer15, (i16 & 14) | ((i16 >> 3) & 896) | (i211111 & 7168) | (57344 & i211111) | (458752 & i211111), 0);
                                bVar4 = bVar114;
                                composerD = composer15;
                                composerD.t();
                                Unit unit14 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211112 = i15;
                                fh0.e eVar112 = eVar;
                                C0084r.a(aVar3, eVar112, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar112;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211112;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f8;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211113 = i13;
                int i211114 = i10;
                g3.b bVar115 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar115;
                i17 = i211114;
                cVarI = cVar11;
                i7 = i211113;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar12 = cVarI;
                final int i222 = i7;
                d3VarF.a(new Function2() { // from class: gh0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, z2Var, cVar12, i222, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        cVarI = cVar;
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i3) == 0) {
                i7 = i;
                if (composerD.z(i7)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (composerD.z(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        bVarB = bVar;
                        if (composerD.changed(bVarB)) {
                        }
                        i5 |= i22;
                    } else {
                        bVarB = bVar;
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar13 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar113 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY8 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB8 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar13, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI15 = composerD.i();
                    Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierY8);
                    w2.g.a aVar17 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar17.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar113;
                    q3.b(composerA, d0VarB8, aVar17.e());
                    q3.b(composerA, c0VarI15, aVar17.g());
                    function2B = aVar17.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE15, aVar17.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children9 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC8 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI16 = composerD.i();
                        Modifier modifierE16 = androidx.compose.ui.c.e(composerD, modifierC8);
                        w2.g.a aVar18 = w2.g.y0;
                        function0A2 = aVar18.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f9 = tableCellPadding;
                        q3.b(composerA2, d0VarA8, aVar18.e());
                        q3.b(composerA2, c0VarI16, aVar18.g());
                        function2B2 = aVar18.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE16, aVar18.f());
                        androidx.compose.foundation.layout.f0 f0Var8 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211115 = i15;
                                    composerD.v(976677877);
                                    Composer composer16 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar116 = bVar2;
                                    i20 = i211115;
                                    g(str, aVar3, z2Var, i18, i19, bVar116, composer16, (i16 & 14) | ((i16 >> 3) & 896) | (i211115 & 7168) | (57344 & i211115) | (458752 & i211115), 0);
                                    bVar4 = bVar116;
                                    composerD = composer16;
                                    composerD.t();
                                    Unit unit15 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i211116 = i15;
                                    fh0.e eVar114 = eVar;
                                    C0084r.a(aVar3, eVar114, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar114;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i211116;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211117 = i15;
                                    composerD.v(976677877);
                                    Composer composer17 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar117 = bVar2;
                                    i20 = i211117;
                                    g(str, aVar3, z2Var, i18, i19, bVar117, composer17, (i16 & 14) | ((i16 >> 3) & 896) | (i211117 & 7168) | (57344 & i211117) | (458752 & i211117), 0);
                                    bVar4 = bVar117;
                                    composerD = composer17;
                                    composerD.t();
                                    Unit unit16 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i211118 = i15;
                                    fh0.e eVar115 = eVar;
                                    C0084r.a(aVar3, eVar115, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar115;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i211118;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f9;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i211119 = i13;
                    int i2111110 = i10;
                    g3.b bVar118 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar118;
                    i17 = i2111110;
                    cVarI = cVar13;
                    i7 = i211119;
                } else {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = y1.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = r3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & 128) != 0) {
                            bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    y1.e.c cVar14 = cVarI;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    fh0.e eVar116 = (fh0.e) composerD.p(g2.J());
                    tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                    Modifier modifierY9 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    u2.d0 d0VarB9 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar14, composerD, ((i15 & 896) >> 3) & 112);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI17 = composerD.i();
                    Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierY9);
                    w2.g.a aVar19 = w2.g.y0;
                    i16 = i14;
                    function0A = aVar19.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    eVar = eVar116;
                    q3.b(composerA, d0VarB9, aVar19.e());
                    q3.b(composerA, c0VarI17, aVar19.g());
                    function2B = aVar19.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE17, aVar19.f());
                    f3Var = f3.a;
                    composerD.v(-103887751);
                    List children10 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        Modifier modifierC9 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        u2.d0 d0VarA9 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA2 = k1.g.a(composerD, 0);
                        k1.c0 c0VarI18 = composerD.i();
                        Modifier modifierE18 = androidx.compose.ui.c.e(composerD, modifierC9);
                        w2.g.a aVar110 = w2.g.y0;
                        function0A2 = aVar110.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        float f10 = tableCellPadding;
                        q3.b(composerA2, d0VarA9, aVar110.e());
                        q3.b(composerA2, c0VarI18, aVar110.g());
                        function2B2 = aVar110.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iA2));
                            composerA2.e(Integer.valueOf(iA2), function2B2);
                        }
                        q3.b(composerA2, modifierE18, aVar110.f());
                        androidx.compose.foundation.layout.f0 f0Var9 = androidx.compose.foundation.layout.f0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2111111 = i15;
                                    composerD.v(976677877);
                                    Composer composer18 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar119 = bVar2;
                                    i20 = i2111111;
                                    g(str, aVar3, z2Var, i18, i19, bVar119, composer18, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111 & 7168) | (57344 & i2111111) | (458752 & i2111111), 0);
                                    bVar4 = bVar119;
                                    composerD = composer18;
                                    composerD.t();
                                    Unit unit17 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i2111112 = i15;
                                    fh0.e eVar117 = eVar;
                                    C0084r.a(aVar3, eVar117, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar117;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2111112;
                                }
                            }
                        } else {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2111113 = i15;
                                    composerD.v(976677877);
                                    Composer composer19 = composerD;
                                    i18 = i13;
                                    i19 = i10;
                                    g3.b bVar1110 = bVar2;
                                    i20 = i2111113;
                                    g(str, aVar3, z2Var, i18, i19, bVar1110, composer19, (i16 & 14) | ((i16 >> 3) & 896) | (i2111113 & 7168) | (57344 & i2111113) | (458752 & i2111113), 0);
                                    bVar4 = bVar1110;
                                    composerD = composer19;
                                    composerD.t();
                                    Unit unit18 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                    composerD.v(976528612);
                                    int i2111114 = i15;
                                    fh0.e eVar118 = eVar;
                                    C0084r.a(aVar3, eVar118, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar118;
                                    composerD.t();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2111114;
                                }
                            }
                        }
                        composerD.l();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f10;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i2111115 = i13;
                    int i2111116 = i10;
                    g3.b bVar1111 = bVar2;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    bVar3 = bVar1111;
                    i17 = i2111116;
                    cVarI = cVar14;
                    i7 = i2111115;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final y1.e.c cVar15 = cVarI;
                    final int i223 = i7;
                    d3VarF.a(new Function2() { // from class: gh0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, z2Var, cVar15, i223, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                i5 |= i22;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar16 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar119 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY10 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB10 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar16, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI19 = composerD.i();
                Modifier modifierE19 = androidx.compose.ui.c.e(composerD, modifierY10);
                w2.g.a aVar111 = w2.g.y0;
                i16 = i14;
                function0A = aVar111.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar119;
                q3.b(composerA, d0VarB10, aVar111.e());
                q3.b(composerA, c0VarI19, aVar111.g());
                function2B = aVar111.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE19, aVar111.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children11 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC10 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA10 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI110 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierC10);
                    w2.g.a aVar112 = w2.g.y0;
                    function0A2 = aVar112.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f11 = tableCellPadding;
                    q3.b(composerA2, d0VarA10, aVar112.e());
                    q3.b(composerA2, c0VarI110, aVar112.g());
                    function2B2 = aVar112.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE110, aVar112.f());
                    androidx.compose.foundation.layout.f0 f0Var10 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111117 = i15;
                                composerD.v(976677877);
                                Composer composer110 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1112 = bVar2;
                                i20 = i2111117;
                                g(str, aVar3, z2Var, i18, i19, bVar1112, composer110, (i16 & 14) | ((i16 >> 3) & 896) | (i2111117 & 7168) | (57344 & i2111117) | (458752 & i2111117), 0);
                                bVar4 = bVar1112;
                                composerD = composer110;
                                composerD.t();
                                Unit unit19 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i2111118 = i15;
                                fh0.e eVar1110 = eVar;
                                C0084r.a(aVar3, eVar1110, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1110;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i2111118;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111119 = i15;
                                composerD.v(976677877);
                                Composer composer111 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1113 = bVar2;
                                i20 = i2111119;
                                g(str, aVar3, z2Var, i18, i19, bVar1113, composer111, (i16 & 14) | ((i16 >> 3) & 896) | (i2111119 & 7168) | (57344 & i2111119) | (458752 & i2111119), 0);
                                bVar4 = bVar1113;
                                composerD = composer111;
                                composerD.t();
                                Unit unit110 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i21111110 = i15;
                                fh0.e eVar1111 = eVar;
                                C0084r.a(aVar3, eVar1111, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1111;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21111110;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f11;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21111111 = i13;
                int i21111112 = i10;
                g3.b bVar1114 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar1114;
                i17 = i21111112;
                cVarI = cVar16;
                i7 = i21111111;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar17 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar1112 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY11 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB11 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar17, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI111 = composerD.i();
                Modifier modifierE111 = androidx.compose.ui.c.e(composerD, modifierY11);
                w2.g.a aVar113 = w2.g.y0;
                i16 = i14;
                function0A = aVar113.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1112;
                q3.b(composerA, d0VarB11, aVar113.e());
                q3.b(composerA, c0VarI111, aVar113.g());
                function2B = aVar113.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE111, aVar113.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children12 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC11 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA11 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI112 = composerD.i();
                    Modifier modifierE112 = androidx.compose.ui.c.e(composerD, modifierC11);
                    w2.g.a aVar114 = w2.g.y0;
                    function0A2 = aVar114.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f12 = tableCellPadding;
                    q3.b(composerA2, d0VarA11, aVar114.e());
                    q3.b(composerA2, c0VarI112, aVar114.g());
                    function2B2 = aVar114.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE112, aVar114.f());
                    androidx.compose.foundation.layout.f0 f0Var11 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111113 = i15;
                                composerD.v(976677877);
                                Composer composer112 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1115 = bVar2;
                                i20 = i21111113;
                                g(str, aVar3, z2Var, i18, i19, bVar1115, composer112, (i16 & 14) | ((i16 >> 3) & 896) | (i21111113 & 7168) | (57344 & i21111113) | (458752 & i21111113), 0);
                                bVar4 = bVar1115;
                                composerD = composer112;
                                composerD.t();
                                Unit unit111 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i21111114 = i15;
                                fh0.e eVar1113 = eVar;
                                C0084r.a(aVar3, eVar1113, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1113;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21111114;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111115 = i15;
                                composerD.v(976677877);
                                Composer composer113 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1116 = bVar2;
                                i20 = i21111115;
                                g(str, aVar3, z2Var, i18, i19, bVar1116, composer113, (i16 & 14) | ((i16 >> 3) & 896) | (i21111115 & 7168) | (57344 & i21111115) | (458752 & i21111115), 0);
                                bVar4 = bVar1116;
                                composerD = composer113;
                                composerD.t();
                                Unit unit112 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i21111116 = i15;
                                fh0.e eVar1114 = eVar;
                                C0084r.a(aVar3, eVar1114, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1114;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21111116;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f12;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21111117 = i13;
                int i21111118 = i10;
                g3.b bVar1117 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar1117;
                i17 = i21111118;
                cVarI = cVar17;
                i7 = i21111117;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar18 = cVarI;
                final int i224 = i7;
                d3VarF.a(new Function2() { // from class: gh0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, z2Var, cVar18, i224, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        i7 = i;
        i9 = i4 & 64;
        if (i9 != 0) {
            if ((1572864 & i3) == 0) {
                i10 = i2;
                if (composerD.z(i10)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    bVarB = bVar;
                    if (composerD.changed(bVarB)) {
                    }
                    i5 |= i22;
                } else {
                    bVarB = bVar;
                }
                i5 |= i22;
            } else {
                bVarB = bVar;
            }
            if ((i5 & 4793491) == 4793490) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar19 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar1115 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY12 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB12 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar19, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI113 = composerD.i();
                Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierY12);
                w2.g.a aVar115 = w2.g.y0;
                i16 = i14;
                function0A = aVar115.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1115;
                q3.b(composerA, d0VarB12, aVar115.e());
                q3.b(composerA, c0VarI113, aVar115.g());
                function2B = aVar115.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE113, aVar115.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children13 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC12 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA12 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI114 = composerD.i();
                    Modifier modifierE114 = androidx.compose.ui.c.e(composerD, modifierC12);
                    w2.g.a aVar116 = w2.g.y0;
                    function0A2 = aVar116.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f13 = tableCellPadding;
                    q3.b(composerA2, d0VarA12, aVar116.e());
                    q3.b(composerA2, c0VarI114, aVar116.g());
                    function2B2 = aVar116.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE114, aVar116.f());
                    androidx.compose.foundation.layout.f0 f0Var12 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111119 = i15;
                                composerD.v(976677877);
                                Composer composer114 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1118 = bVar2;
                                i20 = i21111119;
                                g(str, aVar3, z2Var, i18, i19, bVar1118, composer114, (i16 & 14) | ((i16 >> 3) & 896) | (i21111119 & 7168) | (57344 & i21111119) | (458752 & i21111119), 0);
                                bVar4 = bVar1118;
                                composerD = composer114;
                                composerD.t();
                                Unit unit113 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211111110 = i15;
                                fh0.e eVar1116 = eVar;
                                C0084r.a(aVar3, eVar1116, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1116;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111110;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211111111 = i15;
                                composerD.v(976677877);
                                Composer composer115 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar1119 = bVar2;
                                i20 = i211111111;
                                g(str, aVar3, z2Var, i18, i19, bVar1119, composer115, (i16 & 14) | ((i16 >> 3) & 896) | (i211111111 & 7168) | (57344 & i211111111) | (458752 & i211111111), 0);
                                bVar4 = bVar1119;
                                composerD = composer115;
                                composerD.t();
                                Unit unit114 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211111112 = i15;
                                fh0.e eVar1117 = eVar;
                                C0084r.a(aVar3, eVar1117, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1117;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111112;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f13;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211111113 = i13;
                int i211111114 = i10;
                g3.b bVar11110 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar11110;
                i17 = i211111114;
                cVarI = cVar19;
                i7 = i211111113;
            } else {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = y1.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = r3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & 128) != 0) {
                        bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                y1.e.c cVar110 = cVarI;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                fh0.e eVar1118 = (fh0.e) composerD.p(g2.J());
                tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
                Modifier modifierY13 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                u2.d0 d0VarB13 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar110, composerD, ((i15 & 896) >> 3) & 112);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI115 = composerD.i();
                Modifier modifierE115 = androidx.compose.ui.c.e(composerD, modifierY13);
                w2.g.a aVar117 = w2.g.y0;
                i16 = i14;
                function0A = aVar117.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                eVar = eVar1118;
                q3.b(composerA, d0VarB13, aVar117.e());
                q3.b(composerA, c0VarI115, aVar117.g());
                function2B = aVar117.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE115, aVar117.f());
                f3Var = f3.a;
                composerD.v(-103887751);
                List children14 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    Modifier modifierC13 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    u2.d0 d0VarA13 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA2 = k1.g.a(composerD, 0);
                    k1.c0 c0VarI116 = composerD.i();
                    Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierC13);
                    w2.g.a aVar118 = w2.g.y0;
                    function0A2 = aVar118.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    float f14 = tableCellPadding;
                    q3.b(composerA2, d0VarA13, aVar118.e());
                    q3.b(composerA2, c0VarI116, aVar118.g());
                    function2B2 = aVar118.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iA2));
                        composerA2.e(Integer.valueOf(iA2), function2B2);
                    }
                    q3.b(composerA2, modifierE116, aVar118.f());
                    androidx.compose.foundation.layout.f0 f0Var13 = androidx.compose.foundation.layout.f0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211111115 = i15;
                                composerD.v(976677877);
                                Composer composer116 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar11111 = bVar2;
                                i20 = i211111115;
                                g(str, aVar3, z2Var, i18, i19, bVar11111, composer116, (i16 & 14) | ((i16 >> 3) & 896) | (i211111115 & 7168) | (57344 & i211111115) | (458752 & i211111115), 0);
                                bVar4 = bVar11111;
                                composerD = composer116;
                                composerD.t();
                                Unit unit115 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211111116 = i15;
                                fh0.e eVar1119 = eVar;
                                C0084r.a(aVar3, eVar1119, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1119;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111116;
                            }
                        }
                    } else {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211111117 = i15;
                                composerD.v(976677877);
                                Composer composer117 = composerD;
                                i18 = i13;
                                i19 = i10;
                                g3.b bVar11112 = bVar2;
                                i20 = i211111117;
                                g(str, aVar3, z2Var, i18, i19, bVar11112, composer117, (i16 & 14) | ((i16 >> 3) & 896) | (i211111117 & 7168) | (57344 & i211111117) | (458752 & i211111117), 0);
                                bVar4 = bVar11112;
                                composerD = composer117;
                                composerD.t();
                                Unit unit116 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                                composerD.v(976528612);
                                int i211111118 = i15;
                                fh0.e eVar11110 = eVar;
                                C0084r.a(aVar3, eVar11110, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar11110;
                                composerD.t();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111118;
                            }
                        }
                    }
                    composerD.l();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f14;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211111119 = i13;
                int i2111111110 = i10;
                g3.b bVar11113 = bVar2;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar3 = bVar11113;
                i17 = i2111111110;
                cVarI = cVar110;
                i7 = i211111119;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final y1.e.c cVar111 = cVarI;
                final int i225 = i7;
                d3VarF.a(new Function2() { // from class: gh0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, z2Var, cVar111, i225, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 1572864;
        i10 = i2;
        if ((i3 & 12582912) == 0) {
            if ((i4 & 128) == 0) {
                bVarB = bVar;
                if (composerD.changed(bVarB)) {
                }
                i5 |= i22;
            } else {
                bVarB = bVar;
            }
            i5 |= i22;
        } else {
            bVarB = bVar;
        }
        if ((i5 & 4793491) == 4793490) {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            } else {
                if (i21 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            }
            y1.e.c cVar112 = cVarI;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
            }
            fh0.e eVar11111 = (fh0.e) composerD.p(g2.J());
            tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
            Modifier modifierY14 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
            i15 = i14 >> 6;
            u2.d0 d0VarB14 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar112, composerD, ((i15 & 896) >> 3) & 112);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI117 = composerD.i();
            Modifier modifierE117 = androidx.compose.ui.c.e(composerD, modifierY14);
            w2.g.a aVar119 = w2.g.y0;
            i16 = i14;
            function0A = aVar119.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            eVar = eVar11111;
            q3.b(composerA, d0VarB14, aVar119.e());
            q3.b(composerA, c0VarI117, aVar119.g());
            function2B = aVar119.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE117, aVar119.f());
            f3Var = f3.a;
            composerD.v(-103887751);
            List children15 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r17.hasNext()) {
                Modifier modifierC14 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                u2.d0 d0VarA14 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA2 = k1.g.a(composerD, 0);
                k1.c0 c0VarI118 = composerD.i();
                Modifier modifierE118 = androidx.compose.ui.c.e(composerD, modifierC14);
                w2.g.a aVar1110 = w2.g.y0;
                function0A2 = aVar1110.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                float f15 = tableCellPadding;
                q3.b(composerA2, d0VarA14, aVar1110.e());
                q3.b(composerA2, c0VarI118, aVar1110.g());
                function2B2 = aVar1110.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE118, aVar1110.f());
                androidx.compose.foundation.layout.f0 f0Var14 = androidx.compose.foundation.layout.f0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111111 = i15;
                            composerD.v(976677877);
                            Composer composer118 = composerD;
                            i18 = i13;
                            i19 = i10;
                            g3.b bVar11114 = bVar2;
                            i20 = i2111111111;
                            g(str, aVar3, z2Var, i18, i19, bVar11114, composer118, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111111 & 7168) | (57344 & i2111111111) | (458752 & i2111111111), 0);
                            bVar4 = bVar11114;
                            composerD = composer118;
                            composerD.t();
                            Unit unit117 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(976528612);
                            int i2111111112 = i15;
                            fh0.e eVar11112 = eVar;
                            C0084r.a(aVar3, eVar11112, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11112;
                            composerD.t();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i2111111112;
                        }
                    }
                } else {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111113 = i15;
                            composerD.v(976677877);
                            Composer composer119 = composerD;
                            i18 = i13;
                            i19 = i10;
                            g3.b bVar11115 = bVar2;
                            i20 = i2111111113;
                            g(str, aVar3, z2Var, i18, i19, bVar11115, composer119, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111113 & 7168) | (57344 & i2111111113) | (458752 & i2111111113), 0);
                            bVar4 = bVar11115;
                            composerD = composer119;
                            composerD.t();
                            Unit unit118 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(976528612);
                            int i2111111114 = i15;
                            fh0.e eVar11113 = eVar;
                            C0084r.a(aVar3, eVar11113, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11113;
                            composerD.t();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i2111111114;
                        }
                    }
                }
                composerD.l();
                bVar2 = bVar4;
                i10 = i19;
                i15 = i20;
                tableCellPadding = f15;
                eVar = eVar2;
                i13 = i18;
            }
            int i2111111115 = i13;
            int i2111111116 = i10;
            g3.b bVar11116 = bVar2;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVar11116;
            i17 = i2111111116;
            cVarI = cVar112;
            i7 = i2111111115;
        } else {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            } else {
                if (i21 != 0) {
                    cVarI = y1.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = r3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & 128) != 0) {
                    bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            }
            y1.e.c cVar113 = cVarI;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
            }
            fh0.e eVar11114 = (fh0.e) composerD.p(g2.J());
            tableCellPadding = ((kotlin.v) composerD.p(g2.K())).getTableCellPadding();
            Modifier modifierY15 = g3.y(Modifier.a, f, 0.0f, 2, (Object) null);
            i15 = i14 >> 6;
            u2.d0 d0VarB15 = b3.b(androidx.compose.foundation.layout.i.a.j(), cVar113, composerD, ((i15 & 896) >> 3) & 112);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI119 = composerD.i();
            Modifier modifierE119 = androidx.compose.ui.c.e(composerD, modifierY15);
            w2.g.a aVar1111 = w2.g.y0;
            i16 = i14;
            function0A = aVar1111.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            eVar = eVar11114;
            q3.b(composerA, d0VarB15, aVar1111.e());
            q3.b(composerA, c0VarI119, aVar1111.g());
            function2B = aVar1111.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE119, aVar1111.f());
            f3Var = f3.a;
            composerD.v(-103887751);
            List children16 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((oo0.a) obj).getType(), so0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r17.hasNext()) {
                Modifier modifierC15 = e3.c(f3Var, o2.n(Modifier.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                u2.d0 d0VarA15 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA2 = k1.g.a(composerD, 0);
                k1.c0 c0VarI1110 = composerD.i();
                Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, modifierC15);
                w2.g.a aVar1112 = w2.g.y0;
                function0A2 = aVar1112.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                float f16 = tableCellPadding;
                q3.b(composerA2, d0VarA15, aVar1112.e());
                q3.b(composerA2, c0VarI1110, aVar1112.g());
                function2B2 = aVar1112.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE1110, aVar1112.f());
                androidx.compose.foundation.layout.f0 f0Var15 = androidx.compose.foundation.layout.f0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111117 = i15;
                            composerD.v(976677877);
                            Composer composer1110 = composerD;
                            i18 = i13;
                            i19 = i10;
                            g3.b bVar11117 = bVar2;
                            i20 = i2111111117;
                            g(str, aVar3, z2Var, i18, i19, bVar11117, composer1110, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111117 & 7168) | (57344 & i2111111117) | (458752 & i2111111117), 0);
                            bVar4 = bVar11117;
                            composerD = composer1110;
                            composerD.t();
                            Unit unit119 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(976528612);
                            int i2111111118 = i15;
                            fh0.e eVar11115 = eVar;
                            C0084r.a(aVar3, eVar11115, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11115;
                            composerD.t();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i2111111118;
                        }
                    }
                } else {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111119 = i15;
                            composerD.v(976677877);
                            Composer composer1111 = composerD;
                            i18 = i13;
                            i19 = i10;
                            g3.b bVar11118 = bVar2;
                            i20 = i2111111119;
                            g(str, aVar3, z2Var, i18, i19, bVar11118, composer1111, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111119 & 7168) | (57344 & i2111111119) | (458752 & i2111111119), 0);
                            bVar4 = bVar11118;
                            composerD = composer1111;
                            composerD.t();
                            Unit unit1110 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((oo0.a) it.next()).getType(), no0.c.v)) {
                            composerD.v(976528612);
                            int i21111111110 = i15;
                            fh0.e eVar11116 = eVar;
                            C0084r.a(aVar3, eVar11116, str, false, false, composerD, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11116;
                            composerD.t();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i21111111110;
                        }
                    }
                }
                composerD.l();
                bVar2 = bVar4;
                i10 = i19;
                i15 = i20;
                tableCellPadding = f16;
                eVar = eVar2;
                i13 = i18;
            }
            int i21111111111 = i13;
            int i21111111112 = i10;
            g3.b bVar11119 = bVar2;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar3 = bVar11119;
            i17 = i21111111112;
            cVarI = cVar113;
            i7 = i21111111111;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final y1.e.c cVar114 = cVarI;
            final int i226 = i7;
            d3VarF.a(new Function2() { // from class: gh0.k0
                public final Object invoke(Object obj2, Object obj3) {
                    return m0.l(str, aVar, f, z2Var, cVar114, i226, i17, bVar3, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, oo0.a aVar, float f, z2 z2Var, y1.e.c cVar, int i, int i2, g3.b bVar, int i3, int i4, Composer composer, int i5) {
        k(str, aVar, f, z2Var, cVar, i, i2, bVar, composer, k1.k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
