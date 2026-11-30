package mg0;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.ui.graphics.v1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import d0.w0;
import j3.c3;
import j3.g3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.C0103r;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0081\u0001\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062&\b\u0002\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\b2&\b\u0002\u0010\f\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aW\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aW\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001aE\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "content", "Lro0/a;", "node", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "Ljg0/b;", "annotatorSettings", "Lkotlin/Function4;", "Lx3/h;", "", "headerBlock", "rowBlock", "e", "(Ljava/lang/String;Lro0/a;Lj3/g3;Ljg0/b;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function6;Ln1/m;II)V", "header", "tableWidth", "Lb2/e$c;", "verticalAlignment", "", "maxLines", "Lu3/v;", "overflow", "i", "(Ljava/lang/String;Lro0/a;FLj3/g3;Lb2/e$c;IILjg0/b;Ln1/m;II)V", "k", "cell", "g", "(Ljava/lang/String;Lro0/a;Lj3/g3;IILjg0/b;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,178:1\n75#2:179\n75#2:180\n75#2:181\n75#2:193\n75#2:194\n75#2:195\n75#2:286\n75#2:287\n75#2:378\n1247#3,3:182\n1250#3,3:189\n1788#4,4:185\n774#4:233\n865#4,2:234\n1869#4:236\n1761#4,3:274\n1870#4:281\n774#4:325\n865#4,2:326\n1869#4:328\n1761#4,3:366\n1870#4:373\n129#5:192\n99#6:196\n96#6,9:197\n106#6:285\n99#6:288\n96#6,9:289\n106#6:377\n79#7,6:206\n86#7,3:221\n89#7,2:230\n79#7,6:247\n86#7,3:262\n89#7,2:271\n93#7:279\n93#7:284\n79#7,6:298\n86#7,3:313\n89#7,2:322\n79#7,6:339\n86#7,3:354\n89#7,2:363\n93#7:371\n93#7:376\n347#8,9:212\n356#8:232\n347#8,9:253\n356#8:273\n357#8,2:277\n357#8,2:282\n347#8,9:304\n356#8:324\n347#8,9:345\n356#8:365\n357#8,2:369\n357#8,2:374\n4206#9,6:224\n4206#9,6:265\n4206#9,6:316\n4206#9,6:357\n87#10:237\n84#10,9:238\n94#10:280\n87#10:329\n84#10,9:330\n94#10:372\n*S KotlinDebug\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt\n*L\n58#1:179\n59#1:180\n60#1:181\n65#1:193\n99#1:194\n100#1:195\n136#1:286\n137#1:287\n173#1:378\n62#1:182,3\n62#1:189,3\n62#1:185,4\n104#1:233\n104#1:234,2\n104#1:236\n108#1:274,3\n104#1:281\n141#1:325\n141#1:326,2\n141#1:328\n145#1:366,3\n141#1:373\n63#1:192\n101#1:196\n101#1:197,9\n101#1:285\n138#1:288\n138#1:289,9\n138#1:377\n101#1:206,6\n101#1:221,3\n101#1:230,2\n105#1:247,6\n105#1:262,3\n105#1:271,2\n105#1:279\n101#1:284\n138#1:298,6\n138#1:313,3\n138#1:322,2\n142#1:339,6\n142#1:354,3\n142#1:363,2\n142#1:371\n138#1:376\n101#1:212,9\n101#1:232\n105#1:253,9\n105#1:273\n105#1:277,2\n101#1:282,2\n138#1:304,9\n138#1:324\n142#1:345,9\n142#1:365\n142#1:369,2\n138#1:374,2\n101#1:224,6\n105#1:265,6\n138#1:316,6\n142#1:357,6\n105#1:237\n105#1:238,9\n105#1:280\n142#1:329\n142#1:330,9\n142#1:372\n*E\n"})
public final class m0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> {
        final /* synthetic */ j3.b a;

        a(j3.b bVar) {
            this.a = bVar;
        }

        public final void a(String str, ro0.a aVar, float f, g3 g3Var, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "content");
            Intrinsics.checkNotNullParameter(aVar, "header");
            Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
            if ((i & 6) == 0) {
                i2 = (mVar.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(aVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.u(f) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                i2 |= mVar.changed(g3Var) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            if ((i2 & 9363) == 9362 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-11112877, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:47)");
            }
            m0.i(str, aVar, f, g3Var, null, 0, 0, this.a, mVar, i2 & 8190, 112);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            a((String) obj, (ro0.a) obj2, ((x3.h) obj3).o(), (g3) obj4, (n1.m) obj5, ((Number) obj6).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> {
        final /* synthetic */ j3.b a;

        b(j3.b bVar) {
            this.a = bVar;
        }

        public final void a(String str, ro0.a aVar, float f, g3 g3Var, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "content");
            Intrinsics.checkNotNullParameter(aVar, "header");
            Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
            if ((i & 6) == 0) {
                i2 = (mVar.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= mVar.changed(aVar) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= mVar.u(f) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                i2 |= mVar.changed(g3Var) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            if ((i2 & 9363) == 9362 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-1442034812, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:52)");
            }
            m0.k(str, aVar, f, g3Var, null, 0, 0, this.a, mVar, i2 & 8190, 112);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            a((String) obj, (ro0.a) obj2, ((x3.h) obj3).o(), (g3) obj4, (n1.m) obj5, ((Number) obj6).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt$MarkdownTable$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n87#2:179\n84#2,9:180\n94#2:221\n79#3,6:189\n86#3,3:204\n89#3,2:213\n93#3:220\n347#4,9:195\n356#4:215\n357#4,2:218\n4206#5,6:207\n1869#6,2:216\n*S KotlinDebug\n*F\n+ 1 MarkdownTable.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTableKt$MarkdownTable$3\n*L\n72#1:179\n72#1:180,9\n72#1:221\n72#1:189,6\n72#1:204,3\n72#1:213,2\n72#1:220\n72#1:195,9\n72#1:215\n72#1:218,2\n72#1:207,6\n77#1:216,2\n*E\n"})
    static final class c implements Function3<androidx.compose.foundation.layout.a0, n1.m, Integer, Unit> {
        final /* synthetic */ float a;
        final /* synthetic */ ro0.a b;
        final /* synthetic */ Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> c;
        final /* synthetic */ String d;
        final /* synthetic */ g3 e;
        final /* synthetic */ Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        c(float f, ro0.a aVar, Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function6, String str, g3 g3Var, Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function7) {
            this.a = f;
            this.b = aVar;
            this.c = function6;
            this.d = str;
            this.e = g3Var;
            this.f = function7;
        }

        public final void a(androidx.compose.foundation.layout.a0 a0Var, n1.m mVar, int i) {
            Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function6;
            Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function7;
            String str;
            g3 g3Var;
            Integer num;
            n1.m mVar2 = mVar;
            Integer num2 = 0;
            Intrinsics.checkNotNullParameter(a0Var, "$this$BoxWithConstraints");
            int i2 = (i & 6) == 0 ? i | (mVar2.changed(a0Var) ? 4 : 2) : i;
            if ((i2 & 19) == 18 && mVar2.b()) {
                mVar2.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-1748881184, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable.<anonymous> (MarkdownTable.kt:70)");
            }
            boolean z = x3.h.g(a0Var.e(), this.a) <= 0;
            mVar2.s(-1342602089);
            androidx.compose.ui.e eVarQ = z ? i3.q(l2.c(androidx.compose.ui.e.a, l2.d(0, mVar2, 0, 1), false, (w0) null, false, 14, (Object) null), this.a) : i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            mVar2.q();
            ro0.a aVar = this.b;
            Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function8 = this.c;
            String str2 = this.d;
            float f = this.a;
            String str3 = str2;
            g3 g3Var2 = this.e;
            Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function9 = this.f;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
            int iA = n1.h.a(mVar2, 0);
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarQ);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar2.s(-1525570245);
            for (ro0.a aVar3 : aVar.getChildren()) {
                qo0.a type = aVar3.getType();
                if (Intrinsics.areEqual(type, vo0.b.d)) {
                    mVar2.s(-395680056);
                    Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function10 = function8;
                    String str4 = str3;
                    function10.invoke(str4, aVar3, x3.h.e(f), g3Var2, mVar2, num2);
                    function6 = function10;
                    mVar2.q();
                    function7 = function9;
                    str = str4;
                    g3Var = g3Var2;
                    num = num2;
                } else {
                    String str5 = str3;
                    function6 = function8;
                    if (Intrinsics.areEqual(type, vo0.b.e)) {
                        mVar2.s(-395677787);
                        Function6<String, ro0.a, x3.h, g3, n1.m, Integer, Unit> function11 = function9;
                        function11.invoke(str5, aVar3, x3.h.e(f), g3Var2, mVar2, num2);
                        function7 = function11;
                        str = str5;
                        g3Var = g3Var2;
                        num = num2;
                        mVar2.q();
                    } else {
                        function7 = function9;
                        str = str5;
                        g3Var = g3Var2;
                        num = num2;
                        if (Intrinsics.areEqual(type, vo0.e.c)) {
                            mVar2.s(-395675250);
                            n.b(null, 0L, 0.0f, mVar, 0, 7);
                            mVar2 = mVar;
                            mVar2.q();
                        } else {
                            mVar2.s(619003333);
                            mVar2.q();
                        }
                    }
                }
                num2 = num;
                function8 = function6;
                str3 = str;
                g3Var2 = g3Var;
                function9 = function7;
            }
            mVar2.q();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.a0) obj, (n1.m) obj2, ((Number) obj3).intValue());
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
    public static final void e(@NotNull final String str, @NotNull final ro0.a aVar, @NotNull final g3 g3Var, @Nullable j3.b bVar, @Nullable Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function6, @Nullable Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function7, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        j3.b bVarB;
        Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function8;
        int i4;
        Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function9;
        int i5;
        int i6;
        n1.m mVar2;
        boolean z;
        Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function6E;
        Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function6E2;
        j3.b bVar2;
        Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function10;
        ?? r9;
        int i7;
        ?? r4;
        Object objN;
        ro0.a aVarA;
        List children;
        List list;
        Iterator it;
        final Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function11;
        n1.m mVar3;
        final Function6<? super String, ? super ro0.a, ? super x3.h, ? super g3, ? super n1.m, ? super Integer, Unit> function12;
        final j3.b bVar3;
        w3 w3VarC;
        int i8;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar.A(-1501365898);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bVarB = bVar;
                if (mVarA.changed(bVarB)) {
                    i8 = 2048;
                }
                i3 |= i8;
            } else {
                bVarB = bVar;
            }
            i8 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i8;
        } else {
            bVarB = bVar;
        }
        int i9 = i2 & 16;
        if (i9 == 0) {
            if ((i & 24576) == 0) {
                function8 = function6;
                i3 |= mVarA.P(function8) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    function9 = function7;
                    if (mVarA.P(function9)) {
                        i5 = 131072;
                    } else {
                        i5 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) == 74898 || !mVarA.b()) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if ((i2 & 8) != 0) {
                            mVar2 = mVarA;
                            i3 &= -7169;
                            i6 = 54;
                            bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                            z = true;
                        } else {
                            i6 = 54;
                            mVar2 = mVarA;
                            z = true;
                        }
                        if (i9 != 0) {
                            function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                        } else {
                            function6E = function6;
                        }
                        if (i4 != 0) {
                            function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                        } else {
                            function6E2 = function7;
                        }
                        bVar2 = bVarB;
                        function10 = function6E;
                        r9 = z;
                    } else {
                        mVarA.n();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        bVar2 = bVarB;
                        function10 = function8;
                        i6 = 54;
                        mVar2 = mVarA;
                        function6E2 = function9;
                        r9 = 1;
                    }
                    mVar2.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                    }
                    float tableMaxWidth = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
                    float tableCellWidth = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
                    float tableCornerSize = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
                    mVar2.s(5004770);
                    i7 = 0;
                    if ((i3 & 112) == 32) {
                        r4 = r9;
                    } else {
                        r4 = 0;
                    }
                    objN = mVar2.N();
                    if (r4 == 0 || objN == n1.m.a.a()) {
                        aVarA = ro0.d.a(aVar, vo0.b.d);
                        if (aVarA != null && (children = aVarA.getChildren()) != null) {
                            list = children;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f) && (i7 = i7 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                        }
                        objN = Integer.valueOf(i7);
                        mVar2.G(objN);
                    }
                    int iIntValue = ((Number) objN).intValue();
                    mVar2.q();
                    function11 = function6E2;
                    n1.m mVar4 = mVar2;
                    androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize)), 0.0f, tableMaxWidth, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue * tableCellWidth), aVar, function10, str, g3Var, function11), mVar2, i6), mVar4, 3072, 6);
                    mVar3 = mVar4;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function12 = function10;
                    bVar3 = bVar2;
                } else {
                    mVarA.n();
                    bVar3 = bVarB;
                    function12 = function8;
                    function11 = function9;
                    mVar3 = mVarA;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.i0
                        public final Object invoke(Object obj, Object obj2) {
                            return m0.f(str, aVar, g3Var, bVar3, function12, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function9 = function7;
            if ((74899 & i3) == 74898) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                mVar2.H();
                if (n1.w.P()) {
                    n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth2 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
                float tableCellWidth2 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
                float tableCornerSize2 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
                mVar2.s(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objN = mVar2.N();
                if (r4 == 0) {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                } else {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                }
                int iIntValue2 = ((Number) objN).intValue();
                mVar2.q();
                function11 = function6E2;
                n1.m mVar5 = mVar2;
                androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize2)), 0.0f, tableMaxWidth2, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue2 * tableCellWidth2), aVar, function10, str, g3Var, function11), mVar2, i6), mVar5, 3072, 6);
                mVar3 = mVar5;
                if (n1.w.P()) {
                    n1.w.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            } else {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                mVar2.H();
                if (n1.w.P()) {
                    n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth3 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
                float tableCellWidth3 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
                float tableCornerSize3 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
                mVar2.s(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objN = mVar2.N();
                if (r4 == 0) {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                } else {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                }
                int iIntValue3 = ((Number) objN).intValue();
                mVar2.q();
                function11 = function6E2;
                n1.m mVar6 = mVar2;
                androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize3)), 0.0f, tableMaxWidth3, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue3 * tableCellWidth3), aVar, function10, str, g3Var, function11), mVar2, i6), mVar6, 3072, 6);
                mVar3 = mVar6;
                if (n1.w.P()) {
                    n1.w.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.f(str, aVar, g3Var, bVar3, function12, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function9)) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i5;
            }
            if ((74899 & i3) == 74898) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                mVar2.H();
                if (n1.w.P()) {
                    n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth4 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
                float tableCellWidth4 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
                float tableCornerSize4 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
                mVar2.s(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objN = mVar2.N();
                if (r4 == 0) {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                } else {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                }
                int iIntValue4 = ((Number) objN).intValue();
                mVar2.q();
                function11 = function6E2;
                n1.m mVar7 = mVar2;
                androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize4)), 0.0f, tableMaxWidth4, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue4 * tableCellWidth4), aVar, function10, str, g3Var, function11), mVar2, i6), mVar7, 3072, 6);
                mVar3 = mVar7;
                if (n1.w.P()) {
                    n1.w.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            } else {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                } else {
                    if ((i2 & 8) != 0) {
                        mVar2 = mVarA;
                        i3 &= -7169;
                        i6 = 54;
                        bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                        z = true;
                    } else {
                        i6 = 54;
                        mVar2 = mVarA;
                        z = true;
                    }
                    if (i9 != 0) {
                        function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                    } else {
                        function6E = function6;
                    }
                    if (i4 != 0) {
                        function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                    } else {
                        function6E2 = function7;
                    }
                    bVar2 = bVarB;
                    function10 = function6E;
                    r9 = z;
                }
                mVar2.H();
                if (n1.w.P()) {
                    n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
                }
                float tableMaxWidth5 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
                float tableCellWidth5 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
                float tableCornerSize5 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
                mVar2.s(5004770);
                i7 = 0;
                if ((i3 & 112) == 32) {
                    r4 = r9;
                } else {
                    r4 = 0;
                }
                objN = mVar2.N();
                if (r4 == 0) {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                } else {
                    aVarA = ro0.d.a(aVar, vo0.b.d);
                    if (aVarA != null) {
                        list = children;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                                }
                            }
                        }
                    }
                    objN = Integer.valueOf(i7);
                    mVar2.G(objN);
                }
                int iIntValue5 = ((Number) objN).intValue();
                mVar2.q();
                function11 = function6E2;
                n1.m mVar8 = mVar2;
                androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize5)), 0.0f, tableMaxWidth5, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue5 * tableCellWidth5), aVar, function10, str, g3Var, function11), mVar2, i6), mVar8, 3072, 6);
                mVar3 = mVar8;
                if (n1.w.P()) {
                    n1.w.X();
                }
                function12 = function10;
                bVar3 = bVar2;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.i0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.f(str, aVar, g3Var, bVar3, function12, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        function9 = function7;
        if ((74899 & i3) == 74898) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    mVar2 = mVarA;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    mVar2 = mVarA;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            } else {
                if ((i2 & 8) != 0) {
                    mVar2 = mVarA;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    mVar2 = mVarA;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            }
            mVar2.H();
            if (n1.w.P()) {
                n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
            }
            float tableMaxWidth6 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
            float tableCellWidth6 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
            float tableCornerSize6 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
            mVar2.s(5004770);
            i7 = 0;
            if ((i3 & 112) == 32) {
                r4 = r9;
            } else {
                r4 = 0;
            }
            objN = mVar2.N();
            if (r4 == 0) {
                aVarA = ro0.d.a(aVar, vo0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    }
                }
                objN = Integer.valueOf(i7);
                mVar2.G(objN);
            } else {
                aVarA = ro0.d.a(aVar, vo0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    }
                }
                objN = Integer.valueOf(i7);
                mVar2.G(objN);
            }
            int iIntValue6 = ((Number) objN).intValue();
            mVar2.q();
            function11 = function6E2;
            n1.m mVar9 = mVar2;
            androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize6)), 0.0f, tableMaxWidth6, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue6 * tableCellWidth6), aVar, function10, str, g3Var, function11), mVar2, i6), mVar9, 3072, 6);
            mVar3 = mVar9;
            if (n1.w.P()) {
                n1.w.X();
            }
            function12 = function10;
            bVar3 = bVar2;
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    mVar2 = mVarA;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    mVar2 = mVarA;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            } else {
                if ((i2 & 8) != 0) {
                    mVar2 = mVarA;
                    i3 &= -7169;
                    i6 = 54;
                    bVarB = c3.b(null, null, null, null, null, null, mVar2, 0, 63);
                    z = true;
                } else {
                    i6 = 54;
                    mVar2 = mVarA;
                    z = true;
                }
                if (i9 != 0) {
                    function6E = v1.v.e(-11112877, z, new a(bVarB), mVar2, i6);
                } else {
                    function6E = function6;
                }
                if (i4 != 0) {
                    function6E2 = v1.v.e(-1442034812, z, new b(bVarB), mVar2, i6);
                } else {
                    function6E2 = function7;
                }
                bVar2 = bVarB;
                function10 = function6E;
                r9 = z;
            }
            mVar2.H();
            if (n1.w.P()) {
                n1.w.Y(-1501365898, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownTable (MarkdownTable.kt:56)");
            }
            float tableMaxWidth7 = ((p001qg0.v) mVar2.l(w2.K())).getTableMaxWidth();
            float tableCellWidth7 = ((p001qg0.v) mVar2.l(w2.K())).getTableCellWidth();
            float tableCornerSize7 = ((p001qg0.v) mVar2.l(w2.K())).getTableCornerSize();
            mVar2.s(5004770);
            i7 = 0;
            if ((i3 & 112) == 32) {
                r4 = r9;
            } else {
                r4 = 0;
            }
            objN = mVar2.N();
            if (r4 == 0) {
                aVarA = ro0.d.a(aVar, vo0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    }
                }
                objN = Integer.valueOf(i7);
                mVar2.G(objN);
            } else {
                aVarA = ro0.d.a(aVar, vo0.b.d);
                if (aVarA != null) {
                    list = children;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((ro0.a) it.next()).getType(), vo0.e.f)) {
                            }
                        }
                    }
                }
                objN = Integer.valueOf(i7);
                mVar2.G(objN);
            }
            int iIntValue7 = ((Number) objN).intValue();
            mVar2.q();
            function11 = function6E2;
            n1.m mVar10 = mVar2;
            androidx.compose.foundation.layout.z.c(i3.y(androidx.compose.foundation.h.c(androidx.compose.ui.e.a, ((p001qg0.u) mVar2.l(w2.I())).getTableBackground(), o0.h.d(tableCornerSize7)), 0.0f, tableMaxWidth7, (int) r9, (Object) null), (b2.e) null, false, v1.v.e(-1748881184, (boolean) r9, new c(x3.h.h(iIntValue7 * tableCellWidth7), aVar, function10, str, g3Var, function11), mVar2, i6), mVar10, 3072, 6);
            mVar3 = mVar10;
            if (n1.w.P()) {
                n1.w.X();
            }
            function12 = function10;
            bVar3 = bVar2;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.f(str, aVar, g3Var, bVar3, function12, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, ro0.a aVar, g3 g3Var, j3.b bVar, Function6 function6, Function6 function7, int i, int i2, n1.m mVar, int i3) {
        e(str, aVar, g3Var, bVar, function6, function7, mVar, b3.a(i | 1), i2);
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
    public static final void g(@NotNull final String str, @NotNull final ro0.a aVar, @NotNull final g3 g3Var, int i, int i2, @Nullable j3.b bVar, @Nullable n1.m mVar, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        j3.b bVar2;
        int i10;
        int i11;
        int iB;
        j3.b bVarB;
        int i12;
        int i13;
        n1.m mVar2;
        final int i14;
        final int i15;
        final j3.b bVar3;
        w3 w3VarC;
        int i16;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "cell");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar.A(2102856305);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (mVarA.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= mVarA.changed(g3Var) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i17 = i4 & 8;
        if (i17 == 0) {
            if ((i3 & 3072) == 0) {
                i6 = i;
                i5 |= mVarA.w(i6) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    i8 = i2;
                    if (mVarA.w(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        bVar2 = bVar;
                        if (mVarA.changed(bVar2)) {
                            i16 = 131072;
                        }
                        i5 |= i16;
                    } else {
                        bVar2 = bVar;
                    }
                    i16 = Streams.DEFAULT_BUFFER_SIZE;
                    i5 |= i16;
                } else {
                    bVar2 = bVar;
                }
                i10 = i5;
                if ((74899 & i10) == 74898 || !mVarA.b()) {
                    mVarA.Q();
                    if ((i3 & 1) != 0 || mVarA.p()) {
                        if (i17 != 0) {
                            i11 = 1;
                        } else {
                            i11 = i6;
                        }
                        if (i7 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i8;
                        }
                        if ((i4 & 32) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                            i10 &= -458753;
                        } else {
                            bVarB = bVar2;
                        }
                        i12 = i11;
                        i13 = iB;
                    } else {
                        mVarA.n();
                        if ((i4 & 32) != 0) {
                            i10 &= -458753;
                        }
                        i12 = i6;
                        i13 = i8;
                        bVarB = bVar2;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                    }
                    j3.b bVar4 = bVarB;
                    mVar2 = mVarA;
                    ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i14 = i13;
                    i15 = i12;
                    bVar3 = bVar4;
                } else {
                    mVarA.n();
                    i15 = i6;
                    i14 = i8;
                    bVar3 = bVar2;
                    mVar2 = mVarA;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.l0
                        public final Object invoke(Object obj, Object obj2) {
                            return m0.h(str, aVar, g3Var, i15, i14, bVar3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i8 = i2;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    bVar2 = bVar;
                    if (mVarA.changed(bVar2)) {
                        i16 = 131072;
                    }
                    i5 |= i16;
                } else {
                    bVar2 = bVar;
                }
                i16 = Streams.DEFAULT_BUFFER_SIZE;
                i5 |= i16;
            } else {
                bVar2 = bVar;
            }
            i10 = i5;
            if ((74899 & i10) == 74898) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                j3.b bVar5 = bVarB;
                mVar2 = mVarA;
                ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar5;
            } else {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                j3.b bVar6 = bVarB;
                mVar2 = mVarA;
                ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar6;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.h(str, aVar, g3Var, i15, i14, bVar3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.w(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    bVar2 = bVar;
                    if (mVarA.changed(bVar2)) {
                        i16 = 131072;
                    }
                    i5 |= i16;
                } else {
                    bVar2 = bVar;
                }
                i16 = Streams.DEFAULT_BUFFER_SIZE;
                i5 |= i16;
            } else {
                bVar2 = bVar;
            }
            i10 = i5;
            if ((74899 & i10) == 74898) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                j3.b bVar7 = bVarB;
                mVar2 = mVarA;
                ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar7;
            } else {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                } else {
                    if (i17 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i6;
                    }
                    if (i7 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i8;
                    }
                    if ((i4 & 32) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        i10 &= -458753;
                    } else {
                        bVarB = bVar2;
                    }
                    i12 = i11;
                    i13 = iB;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
                }
                j3.b bVar8 = bVarB;
                mVar2 = mVarA;
                ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
                if (n1.w.P()) {
                    n1.w.X();
                }
                i14 = i13;
                i15 = i12;
                bVar3 = bVar8;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return m0.h(str, aVar, g3Var, i15, i14, bVar3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        i8 = i2;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                bVar2 = bVar;
                if (mVarA.changed(bVar2)) {
                    i16 = 131072;
                }
                i5 |= i16;
            } else {
                bVar2 = bVar;
            }
            i16 = Streams.DEFAULT_BUFFER_SIZE;
            i5 |= i16;
        } else {
            bVar2 = bVar;
        }
        i10 = i5;
        if ((74899 & i10) == 74898) {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            } else {
                if (i17 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
            }
            j3.b bVar9 = bVarB;
            mVar2 = mVarA;
            ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
            if (n1.w.P()) {
                n1.w.X();
            }
            i14 = i13;
            i15 = i12;
            bVar3 = bVar9;
        } else {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            } else {
                if (i17 != 0) {
                    i11 = 1;
                } else {
                    i11 = i6;
                }
                if (i7 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i8;
                }
                if ((i4 & 32) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    i10 &= -458753;
                } else {
                    bVarB = bVar2;
                }
                i12 = i11;
                i13 = iB;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(2102856305, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableBasicText (MarkdownTable.kt:163)");
            }
            j3.b bVar10 = bVarB;
            mVar2 = mVarA;
            ng0.d.e(j3.a.d(str, aVar, g3Var, bVarB), g3Var, null, ((p001qg0.u) mVarA.l(w2.I())).getTableText(), 0L, null, null, null, 0L, null, 0, 0L, i13, false, i12, 0, null, null, mVar2, (i10 >> 3) & 112, ((i10 >> 6) & 896) | (57344 & (i10 << 3)), 241652);
            if (n1.w.P()) {
                n1.w.X();
            }
            i14 = i13;
            i15 = i12;
            bVar3 = bVar10;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.l0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.h(str, aVar, g3Var, i15, i14, bVar3, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, ro0.a aVar, g3 g3Var, int i, int i2, j3.b bVar, int i3, int i4, n1.m mVar, int i5) {
        g(str, aVar, g3Var, i, i2, bVar, mVar, b3.a(i3 | 1), i4);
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
    public static final void i(@NotNull final String str, @NotNull final ro0.a aVar, final float f, @NotNull final g3 g3Var, @Nullable b2.e.c cVar, int i, int i2, @Nullable j3.b bVar, @Nullable n1.m mVar, final int i3, final int i4) {
        int i5;
        b2.e.c cVarI;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        j3.b bVarB;
        int i12;
        int iB;
        int i13;
        int i14;
        j3.b bVar2;
        int i15;
        b2.e.c cVar2;
        float tableCellPadding;
        int i16;
        int iA;
        Function0 function0A;
        n1.m mVarA;
        lg0.e eVar;
        Function2 function2B;
        f3 f3Var;
        ArrayList<ro0.a> arrayList;
        final j3.b bVar3;
        final int i17;
        int iA2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        List children;
        Iterator it;
        lg0.e eVar2;
        int i18;
        b2.e.c cVar3;
        int i19;
        float f2;
        int i20;
        int i21;
        j3.b bVar4;
        w3 w3VarC;
        g3 g3Var2 = g3Var;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "header");
        Intrinsics.checkNotNullParameter(g3Var2, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA3 = mVar.A(-592188021);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (mVarA3.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= mVarA3.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= mVarA3.u(f) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= mVarA3.changed(g3Var2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        int i22 = i4 & 16;
        if (i22 == 0) {
            if ((i3 & 24576) == 0) {
                cVarI = cVar;
                i5 |= mVarA3.changed(cVarI) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    i7 = i;
                    if (mVarA3.w(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    if ((1572864 & i3) == 0) {
                        i10 = i2;
                        if (mVarA3.w(i10)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                            bVarB = bVar;
                            int i23 = mVarA3.changed(bVarB) ? 8388608 : 4194304;
                            i5 |= i23;
                        } else {
                            bVarB = bVar;
                        }
                        i5 |= i23;
                    } else {
                        bVarB = bVar;
                    }
                    if ((i5 & 4793491) == 4793490 || !mVarA3.b()) {
                        mVarA3.Q();
                        if ((i3 & 1) != 0 || mVarA3.p()) {
                            if (i22 != 0) {
                                cVarI = b2.e.a.i();
                            }
                            if (i6 != 0) {
                                i12 = 1;
                            } else {
                                i12 = i7;
                            }
                            if (i9 != 0) {
                                iB = u3.v.a.b();
                            } else {
                                iB = i10;
                            }
                            if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                                bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                                i5 &= -29360129;
                            }
                            i13 = i12;
                            i14 = i5;
                            bVar2 = bVarB;
                            i15 = iB;
                        } else {
                            mVarA3.n();
                            if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                                i5 &= -29360129;
                            }
                            i14 = i5;
                            bVar2 = bVarB;
                            i13 = i7;
                            i15 = i10;
                        }
                        cVar2 = cVarI;
                        mVarA3.H();
                        if (n1.w.P()) {
                            n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                        }
                        lg0.e eVar3 = (lg0.e) mVarA3.l(w2.J());
                        tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                        androidx.compose.ui.e eVarA = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                        i16 = i14 >> 6;
                        x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                        iA = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF = mVarA3.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarA);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        eVar = eVar3;
                        z4.b(mVarA, d0VarB, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        f3Var = androidx.compose.foundation.layout.g3.a;
                        mVarA3.s(1548954047);
                        List children2 = aVar.getChildren();
                        arrayList = new ArrayList();
                        for (Object obj : children2) {
                            if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                                arrayList.add(obj);
                            }
                        }
                        for (ro0.a aVar3 : arrayList) {
                            androidx.compose.ui.e eVarD = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                            f3 f3Var2 = f3Var;
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                            iA2 = n1.h.a(mVarA3, 0);
                            n1.i0 i0VarF2 = mVarA3.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarD);
                            z2.g.a aVar4 = z2.g.k0;
                            function0A2 = aVar4.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A2);
                            } else {
                                mVarA3.g();
                            }
                            mVarA2 = z4.a(mVarA3);
                            z4.b(mVarA2, d0VarA, aVar4.e());
                            z4.b(mVarA2, i0VarF2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                                mVarA2.G(Integer.valueOf(iA2));
                                mVarA2.c(Integer.valueOf(iA2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar4.f());
                            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                            children = aVar3.getChildren();
                            if ((children instanceof Collection) || !children.isEmpty()) {
                                it = children.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        eVar2 = eVar;
                                        int i24 = i16;
                                        mVarA3.s(79493897);
                                        f2 = tableCellPadding;
                                        i19 = i14;
                                        cVar3 = cVar2;
                                        i18 = i24;
                                        n1.m mVar2 = mVarA3;
                                        i20 = i13;
                                        i21 = i15;
                                        j3.b bVar5 = bVar2;
                                        g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar5, mVar2, (i19 & 14) | (i24 & 7168) | (57344 & i24) | (458752 & i24), 0);
                                        bVar4 = bVar5;
                                        mVarA3 = mVar2;
                                        mVarA3.q();
                                        Unit unit = Unit.INSTANCE;
                                    } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                        mVarA3.s(79338401);
                                        lg0.e eVar4 = eVar;
                                        C0103r.a(aVar3, eVar4, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                        eVar2 = eVar4;
                                        mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i25;
                                n1.m mVar3 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar6 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar6, mVar3, (i19 & 14) | (i25 & 7168) | (57344 & i25) | (458752 & i25), 0);
                                bVar4 = bVar6;
                                mVarA3 = mVar3;
                                mVarA3.q();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            mVarA3.i();
                            bVar2 = bVar4;
                            i13 = i20;
                            i15 = i21;
                            i16 = i18;
                            f3Var = f3Var2;
                            eVar = eVar2;
                            i14 = i19;
                            cVar2 = cVar3;
                            tableCellPadding = f2;
                            g3Var2 = g3Var;
                        }
                        b2.e.c cVar4 = cVar2;
                        int i26 = i13;
                        int i27 = i15;
                        j3.b bVar7 = bVar2;
                        mVarA3.q();
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        bVar3 = bVar7;
                        i7 = i26;
                        i17 = i27;
                        cVarI = cVar4;
                    } else {
                        mVarA3.n();
                        bVar3 = bVarB;
                        i17 = i10;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        final b2.e.c cVar5 = cVarI;
                        final int i28 = i7;
                        w3VarC.a(new Function2() { // from class: mg0.j0
                            public final Object invoke(Object obj2, Object obj3) {
                                return m0.j(str, aVar, f, g3Var, cVar5, i28, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i5 |= 1572864;
                i10 = i2;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar5 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA2 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF3 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarA2);
                    z2.g.a aVar5 = z2.g.k0;
                    function0A = aVar5.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar5;
                    z4.b(mVarA, d0VarB2, aVar5.e());
                    z4.b(mVarA, i0VarF3, aVar5.g());
                    function2B = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar5.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children3 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD2 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var3 = f3Var;
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF4 = mVarA3.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarD2);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A2 = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA2, aVar6.e());
                        z4.b(mVarA2, i0VarF4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE4, aVar6.f());
                        androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i29 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i29;
                                    n1.m mVar4 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar8 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar8, mVar4, (i19 & 14) | (i29 & 7168) | (57344 & i29) | (458752 & i29), 0);
                                    bVar4 = bVar8;
                                    mVarA3 = mVar4;
                                    mVarA3.q();
                                    Unit unit3 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar6 = eVar;
                                    C0103r.a(aVar3, eVar6, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar6;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i210;
                                    n1.m mVar5 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar9 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar9, mVar5, (i19 & 14) | (i210 & 7168) | (57344 & i210) | (458752 & i210), 0);
                                    bVar4 = bVar9;
                                    mVarA3 = mVar5;
                                    mVarA3.q();
                                    Unit unit4 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar7 = eVar;
                                    C0103r.a(aVar3, eVar7, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar7;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var3;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar6 = cVar2;
                    int i211 = i13;
                    int i212 = i15;
                    j3.b bVar10 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar10;
                    i7 = i211;
                    i17 = i212;
                    cVarI = cVar6;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar8 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA3 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF5 = mVarA3.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarA3);
                    z2.g.a aVar7 = z2.g.k0;
                    function0A = aVar7.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar8;
                    z4.b(mVarA, d0VarB3, aVar7.e());
                    z4.b(mVarA, i0VarF5, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar7.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children4 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD3 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var4 = f3Var;
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF6 = mVarA3.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarD3);
                        z2.g.a aVar8 = z2.g.k0;
                        function0A2 = aVar8.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA3, aVar8.e());
                        z4.b(mVarA2, i0VarF6, aVar8.g());
                        function2B2 = aVar8.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar8.f());
                        androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i213 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i213;
                                    n1.m mVar6 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar11 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11, mVar6, (i19 & 14) | (i213 & 7168) | (57344 & i213) | (458752 & i213), 0);
                                    bVar4 = bVar11;
                                    mVarA3 = mVar6;
                                    mVarA3.q();
                                    Unit unit5 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar9 = eVar;
                                    C0103r.a(aVar3, eVar9, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar9;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i214;
                                    n1.m mVar7 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar12 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar12, mVar7, (i19 & 14) | (i214 & 7168) | (57344 & i214) | (458752 & i214), 0);
                                    bVar4 = bVar12;
                                    mVarA3 = mVar7;
                                    mVarA3.q();
                                    Unit unit6 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar10 = eVar;
                                    C0103r.a(aVar3, eVar10, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar10;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var4;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar7 = cVar2;
                    int i215 = i13;
                    int i216 = i15;
                    j3.b bVar13 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar13;
                    i7 = i215;
                    i17 = i216;
                    cVarI = cVar7;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar8 = cVarI;
                    final int i217 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, g3Var, cVar8, i217, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA3.w(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar11 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA4 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF7 = mVarA3.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarA4);
                    z2.g.a aVar9 = z2.g.k0;
                    function0A = aVar9.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar11;
                    z4.b(mVarA, d0VarB4, aVar9.e());
                    z4.b(mVarA, i0VarF7, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar9.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children5 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD4 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var5 = f3Var;
                        x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF8 = mVarA3.f();
                        androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarD4);
                        z2.g.a aVar10 = z2.g.k0;
                        function0A2 = aVar10.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA4, aVar10.e());
                        z4.b(mVarA2, i0VarF8, aVar10.g());
                        function2B2 = aVar10.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE8, aVar10.f());
                        androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i218 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i218;
                                    n1.m mVar8 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar14 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar14, mVar8, (i19 & 14) | (i218 & 7168) | (57344 & i218) | (458752 & i218), 0);
                                    bVar4 = bVar14;
                                    mVarA3 = mVar8;
                                    mVarA3.q();
                                    Unit unit7 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar12 = eVar;
                                    C0103r.a(aVar3, eVar12, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar12;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i219;
                                    n1.m mVar9 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar15 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar15, mVar9, (i19 & 14) | (i219 & 7168) | (57344 & i219) | (458752 & i219), 0);
                                    bVar4 = bVar15;
                                    mVarA3 = mVar9;
                                    mVarA3.q();
                                    Unit unit8 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar13 = eVar;
                                    C0103r.a(aVar3, eVar13, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar13;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var5;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar9 = cVar2;
                    int i2110 = i13;
                    int i2111 = i15;
                    j3.b bVar16 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar16;
                    i7 = i2110;
                    i17 = i2111;
                    cVarI = cVar9;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar14 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA5 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF9 = mVarA3.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarA5);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar14;
                    z4.b(mVarA, d0VarB5, aVar11.e());
                    z4.b(mVarA, i0VarF9, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE9, aVar11.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children6 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD5 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var6 = f3Var;
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF10 = mVarA3.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarD5);
                        z2.g.a aVar12 = z2.g.k0;
                        function0A2 = aVar12.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA5, aVar12.e());
                        z4.b(mVarA2, i0VarF10, aVar12.g());
                        function2B2 = aVar12.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE10, aVar12.f());
                        androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2112 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i2112;
                                    n1.m mVar10 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar17 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar17, mVar10, (i19 & 14) | (i2112 & 7168) | (57344 & i2112) | (458752 & i2112), 0);
                                    bVar4 = bVar17;
                                    mVarA3 = mVar10;
                                    mVarA3.q();
                                    Unit unit9 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar15 = eVar;
                                    C0103r.a(aVar3, eVar15, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar15;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i2113;
                                    n1.m mVar11 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar18 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar18, mVar11, (i19 & 14) | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113), 0);
                                    bVar4 = bVar18;
                                    mVarA3 = mVar11;
                                    mVarA3.q();
                                    Unit unit10 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar16 = eVar;
                                    C0103r.a(aVar3, eVar16, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar16;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var6;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar10 = cVar2;
                    int i2114 = i13;
                    int i2115 = i15;
                    j3.b bVar19 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar19;
                    i7 = i2114;
                    i17 = i2115;
                    cVarI = cVar10;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar11 = cVarI;
                    final int i2116 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, g3Var, cVar11, i2116, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar17 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA6 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF11 = mVarA3.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarA6);
                z2.g.a aVar13 = z2.g.k0;
                function0A = aVar13.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar17;
                z4.b(mVarA, d0VarB6, aVar13.e());
                z4.b(mVarA, i0VarF11, aVar13.g());
                function2B = aVar13.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE11, aVar13.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children7 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD6 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var7 = f3Var;
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF12 = mVarA3.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarD6);
                    z2.g.a aVar14 = z2.g.k0;
                    function0A2 = aVar14.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA6, aVar14.e());
                    z4.b(mVarA2, i0VarF12, aVar14.g());
                    function2B2 = aVar14.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar14.f());
                    androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2117 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2117;
                                n1.m mVar12 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar110 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar110, mVar12, (i19 & 14) | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117), 0);
                                bVar4 = bVar110;
                                mVarA3 = mVar12;
                                mVarA3.q();
                                Unit unit11 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar18 = eVar;
                                C0103r.a(aVar3, eVar18, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar18;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2118;
                                n1.m mVar13 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar111 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar111, mVar13, (i19 & 14) | (i2118 & 7168) | (57344 & i2118) | (458752 & i2118), 0);
                                bVar4 = bVar111;
                                mVarA3 = mVar13;
                                mVarA3.q();
                                Unit unit12 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar19 = eVar;
                                C0103r.a(aVar3, eVar19, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar19;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var7;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar12 = cVar2;
                int i2119 = i13;
                int i21110 = i15;
                j3.b bVar112 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar112;
                i7 = i2119;
                i17 = i21110;
                cVarI = cVar12;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar110 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA7 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF13 = mVarA3.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarA7);
                z2.g.a aVar15 = z2.g.k0;
                function0A = aVar15.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar110;
                z4.b(mVarA, d0VarB7, aVar15.e());
                z4.b(mVarA, i0VarF13, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE13, aVar15.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children8 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD7 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var8 = f3Var;
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF14 = mVarA3.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA3, eVarD7);
                    z2.g.a aVar16 = z2.g.k0;
                    function0A2 = aVar16.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA7, aVar16.e());
                    z4.b(mVarA2, i0VarF14, aVar16.g());
                    function2B2 = aVar16.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar16.f());
                    androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i21111;
                                n1.m mVar14 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar113 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar113, mVar14, (i19 & 14) | (i21111 & 7168) | (57344 & i21111) | (458752 & i21111), 0);
                                bVar4 = bVar113;
                                mVarA3 = mVar14;
                                mVarA3.q();
                                Unit unit13 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar111 = eVar;
                                C0103r.a(aVar3, eVar111, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar111;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i21112;
                                n1.m mVar15 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar114 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar114, mVar15, (i19 & 14) | (i21112 & 7168) | (57344 & i21112) | (458752 & i21112), 0);
                                bVar4 = bVar114;
                                mVarA3 = mVar15;
                                mVarA3.q();
                                Unit unit14 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar112 = eVar;
                                C0103r.a(aVar3, eVar112, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar112;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var8;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar13 = cVar2;
                int i21113 = i13;
                int i21114 = i15;
                j3.b bVar115 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar115;
                i7 = i21113;
                i17 = i21114;
                cVarI = cVar13;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar14 = cVarI;
                final int i21115 = i7;
                w3VarC.a(new Function2() { // from class: mg0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, g3Var, cVar14, i21115, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA3.w(i7)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i8;
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (mVarA3.w(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar113 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA8 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF15 = mVarA3.f();
                    androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarA8);
                    z2.g.a aVar17 = z2.g.k0;
                    function0A = aVar17.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar113;
                    z4.b(mVarA, d0VarB8, aVar17.e());
                    z4.b(mVarA, i0VarF15, aVar17.g());
                    function2B = aVar17.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE15, aVar17.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children9 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD8 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var9 = f3Var;
                        x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF16 = mVarA3.f();
                        androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarD8);
                        z2.g.a aVar18 = z2.g.k0;
                        function0A2 = aVar18.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA8, aVar18.e());
                        z4.b(mVarA2, i0VarF16, aVar18.g());
                        function2B2 = aVar18.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE16, aVar18.f());
                        androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i21116 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i21116;
                                    n1.m mVar16 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar116 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar116, mVar16, (i19 & 14) | (i21116 & 7168) | (57344 & i21116) | (458752 & i21116), 0);
                                    bVar4 = bVar116;
                                    mVarA3 = mVar16;
                                    mVarA3.q();
                                    Unit unit15 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar114 = eVar;
                                    C0103r.a(aVar3, eVar114, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar114;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i21117;
                                    n1.m mVar17 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar117 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar117, mVar17, (i19 & 14) | (i21117 & 7168) | (57344 & i21117) | (458752 & i21117), 0);
                                    bVar4 = bVar117;
                                    mVarA3 = mVar17;
                                    mVarA3.q();
                                    Unit unit16 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar115 = eVar;
                                    C0103r.a(aVar3, eVar115, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar115;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var9;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar15 = cVar2;
                    int i21118 = i13;
                    int i21119 = i15;
                    j3.b bVar118 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar118;
                    i7 = i21118;
                    i17 = i21119;
                    cVarI = cVar15;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    } else {
                        if (i22 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i15 = iB;
                    }
                    cVar2 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                    }
                    lg0.e eVar116 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarA9 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                    i16 = i14 >> 6;
                    x2.d0 d0VarB9 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF17 = mVarA3.f();
                    androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA3, eVarA9);
                    z2.g.a aVar19 = z2.g.k0;
                    function0A = aVar19.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar116;
                    z4.b(mVarA, d0VarB9, aVar19.e());
                    z4.b(mVarA, i0VarF17, aVar19.g());
                    function2B = aVar19.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE17, aVar19.f());
                    f3Var = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(1548954047);
                    List children10 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r46.hasNext()) {
                        androidx.compose.ui.e eVarD9 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        f3 f3Var10 = f3Var;
                        x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF18 = mVarA3.f();
                        androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA3, eVarD9);
                        z2.g.a aVar110 = z2.g.k0;
                        function0A2 = aVar110.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA9, aVar110.e());
                        z4.b(mVarA2, i0VarF18, aVar110.g());
                        function2B2 = aVar110.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE18, aVar110.f());
                        androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211110 = i16;
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i211110;
                                    n1.m mVar18 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar119 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar119, mVar18, (i19 & 14) | (i211110 & 7168) | (57344 & i211110) | (458752 & i211110), 0);
                                    bVar4 = bVar119;
                                    mVarA3 = mVar18;
                                    mVarA3.q();
                                    Unit unit17 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar117 = eVar;
                                    C0103r.a(aVar3, eVar117, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar117;
                                    mVarA3.q();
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
                                    mVarA3.s(79493897);
                                    f2 = tableCellPadding;
                                    i19 = i14;
                                    cVar3 = cVar2;
                                    i18 = i211111;
                                    n1.m mVar19 = mVarA3;
                                    i20 = i13;
                                    i21 = i15;
                                    j3.b bVar1110 = bVar2;
                                    g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1110, mVar19, (i19 & 14) | (i211111 & 7168) | (57344 & i211111) | (458752 & i211111), 0);
                                    bVar4 = bVar1110;
                                    mVarA3 = mVar19;
                                    mVarA3.q();
                                    Unit unit18 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(79338401);
                                    lg0.e eVar118 = eVar;
                                    C0103r.a(aVar3, eVar118, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar118;
                                    mVarA3.q();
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
                        mVarA3.i();
                        bVar2 = bVar4;
                        i13 = i20;
                        i15 = i21;
                        i16 = i18;
                        f3Var = f3Var10;
                        eVar = eVar2;
                        i14 = i19;
                        cVar2 = cVar3;
                        tableCellPadding = f2;
                        g3Var2 = g3Var;
                    }
                    b2.e.c cVar16 = cVar2;
                    int i211112 = i13;
                    int i211113 = i15;
                    j3.b bVar1111 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar1111;
                    i7 = i211112;
                    i17 = i211113;
                    cVarI = cVar16;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar17 = cVarI;
                    final int i211114 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.j(str, aVar, f, g3Var, cVar17, i211114, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar119 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA10 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB10 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF19 = mVarA3.f();
                androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA3, eVarA10);
                z2.g.a aVar111 = z2.g.k0;
                function0A = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar119;
                z4.b(mVarA, d0VarB10, aVar111.e());
                z4.b(mVarA, i0VarF19, aVar111.g());
                function2B = aVar111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE19, aVar111.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children11 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD10 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var11 = f3Var;
                    x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF110 = mVarA3.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA3, eVarD10);
                    z2.g.a aVar112 = z2.g.k0;
                    function0A2 = aVar112.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA10, aVar112.e());
                    z4.b(mVarA2, i0VarF110, aVar112.g());
                    function2B2 = aVar112.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE110, aVar112.f());
                    androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211115 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211115;
                                n1.m mVar110 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1112 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1112, mVar110, (i19 & 14) | (i211115 & 7168) | (57344 & i211115) | (458752 & i211115), 0);
                                bVar4 = bVar1112;
                                mVarA3 = mVar110;
                                mVarA3.q();
                                Unit unit19 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1110 = eVar;
                                C0103r.a(aVar3, eVar1110, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1110;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211116;
                                n1.m mVar111 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1113 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1113, mVar111, (i19 & 14) | (i211116 & 7168) | (57344 & i211116) | (458752 & i211116), 0);
                                bVar4 = bVar1113;
                                mVarA3 = mVar111;
                                mVarA3.q();
                                Unit unit110 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1111 = eVar;
                                C0103r.a(aVar3, eVar1111, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1111;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var11;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar18 = cVar2;
                int i211117 = i13;
                int i211118 = i15;
                j3.b bVar1114 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar1114;
                i7 = i211117;
                i17 = i211118;
                cVarI = cVar18;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar1112 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA11 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB11 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF111 = mVarA3.f();
                androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA3, eVarA11);
                z2.g.a aVar113 = z2.g.k0;
                function0A = aVar113.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1112;
                z4.b(mVarA, d0VarB11, aVar113.e());
                z4.b(mVarA, i0VarF111, aVar113.g());
                function2B = aVar113.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111, aVar113.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children12 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD11 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var12 = f3Var;
                    x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF112 = mVarA3.f();
                    androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA3, eVarD11);
                    z2.g.a aVar114 = z2.g.k0;
                    function0A2 = aVar114.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA11, aVar114.e());
                    z4.b(mVarA2, i0VarF112, aVar114.g());
                    function2B2 = aVar114.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE112, aVar114.f());
                    androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211119 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i211119;
                                n1.m mVar112 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1115 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1115, mVar112, (i19 & 14) | (i211119 & 7168) | (57344 & i211119) | (458752 & i211119), 0);
                                bVar4 = bVar1115;
                                mVarA3 = mVar112;
                                mVarA3.q();
                                Unit unit111 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1113 = eVar;
                                C0103r.a(aVar3, eVar1113, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1113;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111110;
                                n1.m mVar113 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1116 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1116, mVar113, (i19 & 14) | (i2111110 & 7168) | (57344 & i2111110) | (458752 & i2111110), 0);
                                bVar4 = bVar1116;
                                mVarA3 = mVar113;
                                mVarA3.q();
                                Unit unit112 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1114 = eVar;
                                C0103r.a(aVar3, eVar1114, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1114;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var12;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar19 = cVar2;
                int i2111111 = i13;
                int i2111112 = i15;
                j3.b bVar1117 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar1117;
                i7 = i2111111;
                i17 = i2111112;
                cVarI = cVar19;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar110 = cVarI;
                final int i2111113 = i7;
                w3VarC.a(new Function2() { // from class: mg0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, g3Var, cVar110, i2111113, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA3.w(i10)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar1115 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA12 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB12 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF113 = mVarA3.f();
                androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA3, eVarA12);
                z2.g.a aVar115 = z2.g.k0;
                function0A = aVar115.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1115;
                z4.b(mVarA, d0VarB12, aVar115.e());
                z4.b(mVarA, i0VarF113, aVar115.g());
                function2B = aVar115.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE113, aVar115.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children13 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD12 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var13 = f3Var;
                    x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF114 = mVarA3.f();
                    androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA3, eVarD12);
                    z2.g.a aVar116 = z2.g.k0;
                    function0A2 = aVar116.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA12, aVar116.e());
                    z4.b(mVarA2, i0VarF114, aVar116.g());
                    function2B2 = aVar116.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE114, aVar116.f());
                    androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111114 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111114;
                                n1.m mVar114 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1118 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1118, mVar114, (i19 & 14) | (i2111114 & 7168) | (57344 & i2111114) | (458752 & i2111114), 0);
                                bVar4 = bVar1118;
                                mVarA3 = mVar114;
                                mVarA3.q();
                                Unit unit113 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1116 = eVar;
                                C0103r.a(aVar3, eVar1116, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1116;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111115;
                                n1.m mVar115 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar1119 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar1119, mVar115, (i19 & 14) | (i2111115 & 7168) | (57344 & i2111115) | (458752 & i2111115), 0);
                                bVar4 = bVar1119;
                                mVarA3 = mVar115;
                                mVarA3.q();
                                Unit unit114 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1117 = eVar;
                                C0103r.a(aVar3, eVar1117, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1117;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var13;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar111 = cVar2;
                int i2111116 = i13;
                int i2111117 = i15;
                j3.b bVar11110 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar11110;
                i7 = i2111116;
                i17 = i2111117;
                cVarI = cVar111;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                } else {
                    if (i22 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i15 = iB;
                }
                cVar2 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
                }
                lg0.e eVar1118 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarA13 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
                i16 = i14 >> 6;
                x2.d0 d0VarB13 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF115 = mVarA3.f();
                androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA3, eVarA13);
                z2.g.a aVar117 = z2.g.k0;
                function0A = aVar117.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1118;
                z4.b(mVarA, d0VarB13, aVar117.e());
                z4.b(mVarA, i0VarF115, aVar117.g());
                function2B = aVar117.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE115, aVar117.f());
                f3Var = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(1548954047);
                List children14 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r46.hasNext()) {
                    androidx.compose.ui.e eVarD13 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    f3 f3Var14 = f3Var;
                    x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF116 = mVarA3.f();
                    androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA3, eVarD13);
                    z2.g.a aVar118 = z2.g.k0;
                    function0A2 = aVar118.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA13, aVar118.e());
                    z4.b(mVarA2, i0VarF116, aVar118.g());
                    function2B2 = aVar118.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE116, aVar118.f());
                    androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111118 = i16;
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111118;
                                n1.m mVar116 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar11111 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11111, mVar116, (i19 & 14) | (i2111118 & 7168) | (57344 & i2111118) | (458752 & i2111118), 0);
                                bVar4 = bVar11111;
                                mVarA3 = mVar116;
                                mVarA3.q();
                                Unit unit115 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar1119 = eVar;
                                C0103r.a(aVar3, eVar1119, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1119;
                                mVarA3.q();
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
                                mVarA3.s(79493897);
                                f2 = tableCellPadding;
                                i19 = i14;
                                cVar3 = cVar2;
                                i18 = i2111119;
                                n1.m mVar117 = mVarA3;
                                i20 = i13;
                                i21 = i15;
                                j3.b bVar11112 = bVar2;
                                g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11112, mVar117, (i19 & 14) | (i2111119 & 7168) | (57344 & i2111119) | (458752 & i2111119), 0);
                                bVar4 = bVar11112;
                                mVarA3 = mVar117;
                                mVarA3.q();
                                Unit unit116 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(79338401);
                                lg0.e eVar11110 = eVar;
                                C0103r.a(aVar3, eVar11110, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                                eVar2 = eVar11110;
                                mVarA3.q();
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
                    mVarA3.i();
                    bVar2 = bVar4;
                    i13 = i20;
                    i15 = i21;
                    i16 = i18;
                    f3Var = f3Var14;
                    eVar = eVar2;
                    i14 = i19;
                    cVar2 = cVar3;
                    tableCellPadding = f2;
                    g3Var2 = g3Var;
                }
                b2.e.c cVar112 = cVar2;
                int i21111110 = i13;
                int i21111111 = i15;
                j3.b bVar11113 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar11113;
                i7 = i21111110;
                i17 = i21111111;
                cVarI = cVar112;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar113 = cVarI;
                final int i21111112 = i7;
                w3VarC.a(new Function2() { // from class: mg0.j0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.j(str, aVar, f, g3Var, cVar113, i21111112, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 1572864;
        i10 = i2;
        if ((i3 & 12582912) == 0) {
            if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                bVarB = bVar;
                if (mVarA3.changed(bVarB)) {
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
            mVarA3.Q();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            } else {
                if (i22 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            }
            cVar2 = cVarI;
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
            }
            lg0.e eVar11111 = (lg0.e) mVarA3.l(w2.J());
            tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
            androidx.compose.ui.e eVarA14 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
            i16 = i14 >> 6;
            x2.d0 d0VarB14 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
            iA = n1.h.a(mVarA3, 0);
            n1.i0 i0VarF117 = mVarA3.f();
            androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA3, eVarA14);
            z2.g.a aVar119 = z2.g.k0;
            function0A = aVar119.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            eVar = eVar11111;
            z4.b(mVarA, d0VarB14, aVar119.e());
            z4.b(mVarA, i0VarF117, aVar119.g());
            function2B = aVar119.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE117, aVar119.f());
            f3Var = androidx.compose.foundation.layout.g3.a;
            mVarA3.s(1548954047);
            List children15 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r46.hasNext()) {
                androidx.compose.ui.e eVarD14 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                f3 f3Var15 = f3Var;
                x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                iA2 = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF118 = mVarA3.f();
                androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA3, eVarD14);
                z2.g.a aVar1110 = z2.g.k0;
                function0A2 = aVar1110.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA14, aVar1110.e());
                z4.b(mVarA2, i0VarF118, aVar1110.g());
                function2B2 = aVar1110.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE118, aVar1110.f());
                androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111113 = i16;
                            mVarA3.s(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111113;
                            n1.m mVar118 = mVarA3;
                            i20 = i13;
                            i21 = i15;
                            j3.b bVar11114 = bVar2;
                            g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11114, mVar118, (i19 & 14) | (i21111113 & 7168) | (57344 & i21111113) | (458752 & i21111113), 0);
                            bVar4 = bVar11114;
                            mVarA3 = mVar118;
                            mVarA3.q();
                            Unit unit117 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(79338401);
                            lg0.e eVar11112 = eVar;
                            C0103r.a(aVar3, eVar11112, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11112;
                            mVarA3.q();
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
                            mVarA3.s(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111114;
                            n1.m mVar119 = mVarA3;
                            i20 = i13;
                            i21 = i15;
                            j3.b bVar11115 = bVar2;
                            g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11115, mVar119, (i19 & 14) | (i21111114 & 7168) | (57344 & i21111114) | (458752 & i21111114), 0);
                            bVar4 = bVar11115;
                            mVarA3 = mVar119;
                            mVarA3.q();
                            Unit unit118 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(79338401);
                            lg0.e eVar11113 = eVar;
                            C0103r.a(aVar3, eVar11113, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11113;
                            mVarA3.q();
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
                mVarA3.i();
                bVar2 = bVar4;
                i13 = i20;
                i15 = i21;
                i16 = i18;
                f3Var = f3Var15;
                eVar = eVar2;
                i14 = i19;
                cVar2 = cVar3;
                tableCellPadding = f2;
                g3Var2 = g3Var;
            }
            b2.e.c cVar114 = cVar2;
            int i21111115 = i13;
            int i21111116 = i15;
            j3.b bVar11116 = bVar2;
            mVarA3.q();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVar11116;
            i7 = i21111115;
            i17 = i21111116;
            cVarI = cVar114;
        } else {
            mVarA3.Q();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            } else {
                if (i22 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i15 = iB;
            }
            cVar2 = cVarI;
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(-592188021, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableHeader (MarkdownTable.kt:97)");
            }
            lg0.e eVar11114 = (lg0.e) mVarA3.l(w2.J());
            tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
            androidx.compose.ui.e eVarA15 = u1.a(i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null), w1.Max);
            i16 = i14 >> 6;
            x2.d0 d0VarB15 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i16 & 896) >> 3) & 112);
            iA = n1.h.a(mVarA3, 0);
            n1.i0 i0VarF119 = mVarA3.f();
            androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA3, eVarA15);
            z2.g.a aVar1111 = z2.g.k0;
            function0A = aVar1111.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            eVar = eVar11114;
            z4.b(mVarA, d0VarB15, aVar1111.e());
            z4.b(mVarA, i0VarF119, aVar1111.g());
            function2B = aVar1111.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE119, aVar1111.f());
            f3Var = androidx.compose.foundation.layout.g3.a;
            mVarA3.s(1548954047);
            List children16 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r46.hasNext()) {
                androidx.compose.ui.e eVarD15 = f3.d(f3Var, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                f3 f3Var16 = f3Var;
                x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                iA2 = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF1110 = mVarA3.f();
                androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA3, eVarD15);
                z2.g.a aVar1112 = z2.g.k0;
                function0A2 = aVar1112.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA15, aVar1112.e());
                z4.b(mVarA2, i0VarF1110, aVar1112.g());
                function2B2 = aVar1112.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE1110, aVar1112.f());
                androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i21111117 = i16;
                            mVarA3.s(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111117;
                            n1.m mVar1110 = mVarA3;
                            i20 = i13;
                            i21 = i15;
                            j3.b bVar11117 = bVar2;
                            g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11117, mVar1110, (i19 & 14) | (i21111117 & 7168) | (57344 & i21111117) | (458752 & i21111117), 0);
                            bVar4 = bVar11117;
                            mVarA3 = mVar1110;
                            mVarA3.q();
                            Unit unit119 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(79338401);
                            lg0.e eVar11115 = eVar;
                            C0103r.a(aVar3, eVar11115, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11115;
                            mVarA3.q();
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
                            mVarA3.s(79493897);
                            f2 = tableCellPadding;
                            i19 = i14;
                            cVar3 = cVar2;
                            i18 = i21111118;
                            n1.m mVar1111 = mVarA3;
                            i20 = i13;
                            i21 = i15;
                            j3.b bVar11118 = bVar2;
                            g(str, aVar3, g3.c(g3Var2, 0L, 0L, n3.e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i20, i21, bVar11118, mVar1111, (i19 & 14) | (i21111118 & 7168) | (57344 & i21111118) | (458752 & i21111118), 0);
                            bVar4 = bVar11118;
                            mVarA3 = mVar1111;
                            mVarA3.q();
                            Unit unit1110 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(79338401);
                            lg0.e eVar11116 = eVar;
                            C0103r.a(aVar3, eVar11116, str, false, false, mVarA3, ((i14 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11116;
                            mVarA3.q();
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
                mVarA3.i();
                bVar2 = bVar4;
                i13 = i20;
                i15 = i21;
                i16 = i18;
                f3Var = f3Var16;
                eVar = eVar2;
                i14 = i19;
                cVar2 = cVar3;
                tableCellPadding = f2;
                g3Var2 = g3Var;
            }
            b2.e.c cVar115 = cVar2;
            int i21111119 = i13;
            int i211111110 = i15;
            j3.b bVar11119 = bVar2;
            mVarA3.q();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVar11119;
            i7 = i21111119;
            i17 = i211111110;
            cVarI = cVar115;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            final b2.e.c cVar116 = cVarI;
            final int i211111111 = i7;
            w3VarC.a(new Function2() { // from class: mg0.j0
                public final Object invoke(Object obj2, Object obj3) {
                    return m0.j(str, aVar, f, g3Var, cVar116, i211111111, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, ro0.a aVar, float f, g3 g3Var, b2.e.c cVar, int i, int i2, j3.b bVar, int i3, int i4, n1.m mVar, int i5) {
        i(str, aVar, f, g3Var, cVar, i, i2, bVar, mVar, b3.a(i3 | 1), i4);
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
    public static final void k(@NotNull final String str, @NotNull final ro0.a aVar, final float f, @NotNull final g3 g3Var, @Nullable b2.e.c cVar, int i, int i2, @Nullable j3.b bVar, @Nullable n1.m mVar, final int i3, final int i4) {
        int i5;
        b2.e.c cVarI;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        j3.b bVarB;
        int i12;
        int iB;
        int i13;
        int i14;
        j3.b bVar2;
        float tableCellPadding;
        int i15;
        int iA;
        int i16;
        Function0 function0A;
        n1.m mVarA;
        lg0.e eVar;
        Function2 function2B;
        androidx.compose.foundation.layout.g3 g3Var2;
        ArrayList<ro0.a> arrayList;
        final j3.b bVar3;
        final int i17;
        int iA2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        List children;
        Iterator it;
        lg0.e eVar2;
        int i18;
        int i19;
        j3.b bVar4;
        int i20;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "header");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA3 = mVar.A(-740311018);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (mVarA3.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= mVarA3.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= mVarA3.u(f) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= mVarA3.changed(g3Var) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        int i21 = i4 & 16;
        if (i21 == 0) {
            if ((i3 & 24576) == 0) {
                cVarI = cVar;
                i5 |= mVarA3.changed(cVarI) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i3) == 0) {
                    i7 = i;
                    if (mVarA3.w(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    if ((1572864 & i3) == 0) {
                        i10 = i2;
                        if (mVarA3.w(i10)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                            bVarB = bVar;
                            int i22 = mVarA3.changed(bVarB) ? 8388608 : 4194304;
                            i5 |= i22;
                        } else {
                            bVarB = bVar;
                        }
                        i5 |= i22;
                    } else {
                        bVarB = bVar;
                    }
                    if ((i5 & 4793491) == 4793490 || !mVarA3.b()) {
                        mVarA3.Q();
                        if ((i3 & 1) != 0 || mVarA3.p()) {
                            if (i21 != 0) {
                                cVarI = b2.e.a.i();
                            }
                            if (i6 != 0) {
                                i12 = 1;
                            } else {
                                i12 = i7;
                            }
                            if (i9 != 0) {
                                iB = u3.v.a.b();
                            } else {
                                iB = i10;
                            }
                            if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                                bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                                i5 &= -29360129;
                            }
                            i13 = i12;
                            i14 = i5;
                            bVar2 = bVarB;
                            i10 = iB;
                        } else {
                            mVarA3.n();
                            if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                                i5 &= -29360129;
                            }
                            i14 = i5;
                            bVar2 = bVarB;
                            i13 = i7;
                        }
                        b2.e.c cVar2 = cVarI;
                        mVarA3.H();
                        if (n1.w.P()) {
                            n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                        }
                        lg0.e eVar3 = (lg0.e) mVarA3.l(w2.J());
                        tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                        androidx.compose.ui.e eVarY = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                        i15 = i14 >> 6;
                        x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar2, mVarA3, ((i15 & 896) >> 3) & 112);
                        iA = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF = mVarA3.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarY);
                        z2.g.a aVar2 = z2.g.k0;
                        i16 = i14;
                        function0A = aVar2.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        eVar = eVar3;
                        z4.b(mVarA, d0VarB, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        g3Var2 = androidx.compose.foundation.layout.g3.a;
                        mVarA3.s(-103887751);
                        List children2 = aVar.getChildren();
                        arrayList = new ArrayList();
                        for (Object obj : children2) {
                            if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                                arrayList.add(obj);
                            }
                        }
                        for (ro0.a aVar3 : arrayList) {
                            androidx.compose.ui.e eVarD = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                            iA2 = n1.h.a(mVarA3, 0);
                            n1.i0 i0VarF2 = mVarA3.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarD);
                            z2.g.a aVar4 = z2.g.k0;
                            function0A2 = aVar4.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A2);
                            } else {
                                mVarA3.g();
                            }
                            mVarA2 = z4.a(mVarA3);
                            float f2 = tableCellPadding;
                            z4.b(mVarA2, d0VarA, aVar4.e());
                            z4.b(mVarA2, i0VarF2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                                mVarA2.G(Integer.valueOf(iA2));
                                mVarA2.c(Integer.valueOf(iA2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar4.f());
                            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                            children = aVar3.getChildren();
                            if ((children instanceof Collection) || !children.isEmpty()) {
                                it = children.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        eVar2 = eVar;
                                        int i23 = i15;
                                        mVarA3.s(976677877);
                                        n1.m mVar2 = mVarA3;
                                        i18 = i13;
                                        i19 = i10;
                                        j3.b bVar5 = bVar2;
                                        i20 = i23;
                                        g(str, aVar3, g3Var, i18, i19, bVar5, mVar2, (i16 & 14) | ((i16 >> 3) & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23), 0);
                                        bVar4 = bVar5;
                                        mVarA3 = mVar2;
                                        mVarA3.q();
                                        Unit unit = Unit.INSTANCE;
                                    } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                        mVarA3.s(976528612);
                                        int i24 = i15;
                                        lg0.e eVar4 = eVar;
                                        C0103r.a(aVar3, eVar4, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                        eVar2 = eVar4;
                                        mVarA3.q();
                                        i18 = i13;
                                        i19 = i10;
                                        bVar4 = bVar2;
                                        i20 = i24;
                                    }
                                }
                            } else {
                                eVar2 = eVar;
                                int i25 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar3 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar6 = bVar2;
                                i20 = i25;
                                g(str, aVar3, g3Var, i18, i19, bVar6, mVar3, (i16 & 14) | ((i16 >> 3) & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25), 0);
                                bVar4 = bVar6;
                                mVarA3 = mVar3;
                                mVarA3.q();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            mVarA3.i();
                            bVar2 = bVar4;
                            i10 = i19;
                            i15 = i20;
                            tableCellPadding = f2;
                            eVar = eVar2;
                            i13 = i18;
                        }
                        int i26 = i13;
                        int i27 = i10;
                        j3.b bVar7 = bVar2;
                        mVarA3.q();
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        bVar3 = bVar7;
                        i17 = i27;
                        cVarI = cVar2;
                        i7 = i26;
                    } else {
                        mVarA3.n();
                        bVar3 = bVarB;
                        i17 = i10;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        final b2.e.c cVar3 = cVarI;
                        final int i28 = i7;
                        w3VarC.a(new Function2() { // from class: mg0.k0
                            public final Object invoke(Object obj2, Object obj3) {
                                return m0.l(str, aVar, f, g3Var, cVar3, i28, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i5 |= 1572864;
                i10 = i2;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar4 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar5 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY2 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar4, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF3 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarY2);
                    z2.g.a aVar5 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar5.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar5;
                    z4.b(mVarA, d0VarB2, aVar5.e());
                    z4.b(mVarA, i0VarF3, aVar5.g());
                    function2B = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar5.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children3 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD2 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF4 = mVarA3.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarD2);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A2 = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f3 = tableCellPadding;
                        z4.b(mVarA2, d0VarA2, aVar6.e());
                        z4.b(mVarA2, i0VarF4, aVar6.g());
                        function2B2 = aVar6.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE4, aVar6.f());
                        androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i29 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar4 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar8 = bVar2;
                                    i20 = i29;
                                    g(str, aVar3, g3Var, i18, i19, bVar8, mVar4, (i16 & 14) | ((i16 >> 3) & 896) | (i29 & 7168) | (57344 & i29) | (458752 & i29), 0);
                                    bVar4 = bVar8;
                                    mVarA3 = mVar4;
                                    mVarA3.q();
                                    Unit unit3 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i210 = i15;
                                    lg0.e eVar6 = eVar;
                                    C0103r.a(aVar3, eVar6, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar6;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar5 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar9 = bVar2;
                                    i20 = i211;
                                    g(str, aVar3, g3Var, i18, i19, bVar9, mVar5, (i16 & 14) | ((i16 >> 3) & 896) | (i211 & 7168) | (57344 & i211) | (458752 & i211), 0);
                                    bVar4 = bVar9;
                                    mVarA3 = mVar5;
                                    mVarA3.q();
                                    Unit unit4 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i212 = i15;
                                    lg0.e eVar7 = eVar;
                                    C0103r.a(aVar3, eVar7, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar7;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i212;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f3;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i213 = i13;
                    int i214 = i10;
                    j3.b bVar10 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar10;
                    i17 = i214;
                    cVarI = cVar4;
                    i7 = i213;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar5 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar8 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY3 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar5, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF5 = mVarA3.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarY3);
                    z2.g.a aVar7 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar7.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar8;
                    z4.b(mVarA, d0VarB3, aVar7.e());
                    z4.b(mVarA, i0VarF5, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar7.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children4 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD3 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF6 = mVarA3.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarD3);
                        z2.g.a aVar8 = z2.g.k0;
                        function0A2 = aVar8.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f4 = tableCellPadding;
                        z4.b(mVarA2, d0VarA3, aVar8.e());
                        z4.b(mVarA2, i0VarF6, aVar8.g());
                        function2B2 = aVar8.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar8.f());
                        androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i215 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar6 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar11 = bVar2;
                                    i20 = i215;
                                    g(str, aVar3, g3Var, i18, i19, bVar11, mVar6, (i16 & 14) | ((i16 >> 3) & 896) | (i215 & 7168) | (57344 & i215) | (458752 & i215), 0);
                                    bVar4 = bVar11;
                                    mVarA3 = mVar6;
                                    mVarA3.q();
                                    Unit unit5 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i216 = i15;
                                    lg0.e eVar9 = eVar;
                                    C0103r.a(aVar3, eVar9, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar9;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar7 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar12 = bVar2;
                                    i20 = i217;
                                    g(str, aVar3, g3Var, i18, i19, bVar12, mVar7, (i16 & 14) | ((i16 >> 3) & 896) | (i217 & 7168) | (57344 & i217) | (458752 & i217), 0);
                                    bVar4 = bVar12;
                                    mVarA3 = mVar7;
                                    mVarA3.q();
                                    Unit unit6 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i218 = i15;
                                    lg0.e eVar10 = eVar;
                                    C0103r.a(aVar3, eVar10, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar10;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i218;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f4;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i219 = i13;
                    int i2110 = i10;
                    j3.b bVar13 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar13;
                    i17 = i2110;
                    cVarI = cVar5;
                    i7 = i219;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar6 = cVarI;
                    final int i220 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, g3Var, cVar6, i220, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA3.w(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar7 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar11 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY4 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar7, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF7 = mVarA3.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarY4);
                    z2.g.a aVar9 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar9.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar11;
                    z4.b(mVarA, d0VarB4, aVar9.e());
                    z4.b(mVarA, i0VarF7, aVar9.g());
                    function2B = aVar9.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar9.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children5 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD4 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF8 = mVarA3.f();
                        androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarD4);
                        z2.g.a aVar10 = z2.g.k0;
                        function0A2 = aVar10.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f5 = tableCellPadding;
                        z4.b(mVarA2, d0VarA4, aVar10.e());
                        z4.b(mVarA2, i0VarF8, aVar10.g());
                        function2B2 = aVar10.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE8, aVar10.f());
                        androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2111 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar8 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar14 = bVar2;
                                    i20 = i2111;
                                    g(str, aVar3, g3Var, i18, i19, bVar14, mVar8, (i16 & 14) | ((i16 >> 3) & 896) | (i2111 & 7168) | (57344 & i2111) | (458752 & i2111), 0);
                                    bVar4 = bVar14;
                                    mVarA3 = mVar8;
                                    mVarA3.q();
                                    Unit unit7 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i2112 = i15;
                                    lg0.e eVar12 = eVar;
                                    C0103r.a(aVar3, eVar12, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar12;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar9 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar15 = bVar2;
                                    i20 = i2113;
                                    g(str, aVar3, g3Var, i18, i19, bVar15, mVar9, (i16 & 14) | ((i16 >> 3) & 896) | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113), 0);
                                    bVar4 = bVar15;
                                    mVarA3 = mVar9;
                                    mVarA3.q();
                                    Unit unit8 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i2114 = i15;
                                    lg0.e eVar13 = eVar;
                                    C0103r.a(aVar3, eVar13, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar13;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2114;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f5;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i2115 = i13;
                    int i2116 = i10;
                    j3.b bVar16 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar16;
                    i17 = i2116;
                    cVarI = cVar7;
                    i7 = i2115;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar8 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar14 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY5 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar8, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF9 = mVarA3.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarY5);
                    z2.g.a aVar11 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar11.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar14;
                    z4.b(mVarA, d0VarB5, aVar11.e());
                    z4.b(mVarA, i0VarF9, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE9, aVar11.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children6 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD5 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF10 = mVarA3.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarD5);
                        z2.g.a aVar12 = z2.g.k0;
                        function0A2 = aVar12.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f6 = tableCellPadding;
                        z4.b(mVarA2, d0VarA5, aVar12.e());
                        z4.b(mVarA2, i0VarF10, aVar12.g());
                        function2B2 = aVar12.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE10, aVar12.f());
                        androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2117 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar10 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar17 = bVar2;
                                    i20 = i2117;
                                    g(str, aVar3, g3Var, i18, i19, bVar17, mVar10, (i16 & 14) | ((i16 >> 3) & 896) | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117), 0);
                                    bVar4 = bVar17;
                                    mVarA3 = mVar10;
                                    mVarA3.q();
                                    Unit unit9 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i2118 = i15;
                                    lg0.e eVar15 = eVar;
                                    C0103r.a(aVar3, eVar15, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar15;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar11 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar18 = bVar2;
                                    i20 = i2119;
                                    g(str, aVar3, g3Var, i18, i19, bVar18, mVar11, (i16 & 14) | ((i16 >> 3) & 896) | (i2119 & 7168) | (57344 & i2119) | (458752 & i2119), 0);
                                    bVar4 = bVar18;
                                    mVarA3 = mVar11;
                                    mVarA3.q();
                                    Unit unit10 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i21110 = i15;
                                    lg0.e eVar16 = eVar;
                                    C0103r.a(aVar3, eVar16, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar16;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i21110;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f6;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i21111 = i13;
                    int i21112 = i10;
                    j3.b bVar19 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar19;
                    i17 = i21112;
                    cVarI = cVar8;
                    i7 = i21111;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar9 = cVarI;
                    final int i221 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, g3Var, cVar9, i221, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar10 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar17 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY6 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar10, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF11 = mVarA3.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarY6);
                z2.g.a aVar13 = z2.g.k0;
                i16 = i14;
                function0A = aVar13.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar17;
                z4.b(mVarA, d0VarB6, aVar13.e());
                z4.b(mVarA, i0VarF11, aVar13.g());
                function2B = aVar13.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE11, aVar13.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children7 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD6 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF12 = mVarA3.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarD6);
                    z2.g.a aVar14 = z2.g.k0;
                    function0A2 = aVar14.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f7 = tableCellPadding;
                    z4.b(mVarA2, d0VarA6, aVar14.e());
                    z4.b(mVarA2, i0VarF12, aVar14.g());
                    function2B2 = aVar14.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar14.f());
                    androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21113 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar12 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar110 = bVar2;
                                i20 = i21113;
                                g(str, aVar3, g3Var, i18, i19, bVar110, mVar12, (i16 & 14) | ((i16 >> 3) & 896) | (i21113 & 7168) | (57344 & i21113) | (458752 & i21113), 0);
                                bVar4 = bVar110;
                                mVarA3 = mVar12;
                                mVarA3.q();
                                Unit unit11 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i21114 = i15;
                                lg0.e eVar18 = eVar;
                                C0103r.a(aVar3, eVar18, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar18;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar13 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar111 = bVar2;
                                i20 = i21115;
                                g(str, aVar3, g3Var, i18, i19, bVar111, mVar13, (i16 & 14) | ((i16 >> 3) & 896) | (i21115 & 7168) | (57344 & i21115) | (458752 & i21115), 0);
                                bVar4 = bVar111;
                                mVarA3 = mVar13;
                                mVarA3.q();
                                Unit unit12 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i21116 = i15;
                                lg0.e eVar19 = eVar;
                                C0103r.a(aVar3, eVar19, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar19;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21116;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f7;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21117 = i13;
                int i21118 = i10;
                j3.b bVar112 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar112;
                i17 = i21118;
                cVarI = cVar10;
                i7 = i21117;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar11 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar110 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY7 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar11, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF13 = mVarA3.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarY7);
                z2.g.a aVar15 = z2.g.k0;
                i16 = i14;
                function0A = aVar15.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar110;
                z4.b(mVarA, d0VarB7, aVar15.e());
                z4.b(mVarA, i0VarF13, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE13, aVar15.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children8 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD7 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF14 = mVarA3.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA3, eVarD7);
                    z2.g.a aVar16 = z2.g.k0;
                    function0A2 = aVar16.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f8 = tableCellPadding;
                    z4.b(mVarA2, d0VarA7, aVar16.e());
                    z4.b(mVarA2, i0VarF14, aVar16.g());
                    function2B2 = aVar16.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar16.f());
                    androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21119 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar14 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar113 = bVar2;
                                i20 = i21119;
                                g(str, aVar3, g3Var, i18, i19, bVar113, mVar14, (i16 & 14) | ((i16 >> 3) & 896) | (i21119 & 7168) | (57344 & i21119) | (458752 & i21119), 0);
                                bVar4 = bVar113;
                                mVarA3 = mVar14;
                                mVarA3.q();
                                Unit unit13 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211110 = i15;
                                lg0.e eVar111 = eVar;
                                C0103r.a(aVar3, eVar111, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar111;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar15 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar114 = bVar2;
                                i20 = i211111;
                                g(str, aVar3, g3Var, i18, i19, bVar114, mVar15, (i16 & 14) | ((i16 >> 3) & 896) | (i211111 & 7168) | (57344 & i211111) | (458752 & i211111), 0);
                                bVar4 = bVar114;
                                mVarA3 = mVar15;
                                mVarA3.q();
                                Unit unit14 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211112 = i15;
                                lg0.e eVar112 = eVar;
                                C0103r.a(aVar3, eVar112, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar112;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211112;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f8;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211113 = i13;
                int i211114 = i10;
                j3.b bVar115 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar115;
                i17 = i211114;
                cVarI = cVar11;
                i7 = i211113;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar12 = cVarI;
                final int i222 = i7;
                w3VarC.a(new Function2() { // from class: mg0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, g3Var, cVar12, i222, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA3.w(i7)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i8;
            }
            i9 = i4 & 64;
            if (i9 != 0) {
                if ((1572864 & i3) == 0) {
                    i10 = i2;
                    if (mVarA3.w(i10)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                        bVarB = bVar;
                        if (mVarA3.changed(bVarB)) {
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
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar13 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar113 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY8 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar13, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF15 = mVarA3.f();
                    androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarY8);
                    z2.g.a aVar17 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar17.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar113;
                    z4.b(mVarA, d0VarB8, aVar17.e());
                    z4.b(mVarA, i0VarF15, aVar17.g());
                    function2B = aVar17.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE15, aVar17.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children9 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD8 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF16 = mVarA3.f();
                        androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarD8);
                        z2.g.a aVar18 = z2.g.k0;
                        function0A2 = aVar18.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f9 = tableCellPadding;
                        z4.b(mVarA2, d0VarA8, aVar18.e());
                        z4.b(mVarA2, i0VarF16, aVar18.g());
                        function2B2 = aVar18.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE16, aVar18.f());
                        androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i211115 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar16 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar116 = bVar2;
                                    i20 = i211115;
                                    g(str, aVar3, g3Var, i18, i19, bVar116, mVar16, (i16 & 14) | ((i16 >> 3) & 896) | (i211115 & 7168) | (57344 & i211115) | (458752 & i211115), 0);
                                    bVar4 = bVar116;
                                    mVarA3 = mVar16;
                                    mVarA3.q();
                                    Unit unit15 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i211116 = i15;
                                    lg0.e eVar114 = eVar;
                                    C0103r.a(aVar3, eVar114, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar114;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar17 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar117 = bVar2;
                                    i20 = i211117;
                                    g(str, aVar3, g3Var, i18, i19, bVar117, mVar17, (i16 & 14) | ((i16 >> 3) & 896) | (i211117 & 7168) | (57344 & i211117) | (458752 & i211117), 0);
                                    bVar4 = bVar117;
                                    mVarA3 = mVar17;
                                    mVarA3.q();
                                    Unit unit16 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i211118 = i15;
                                    lg0.e eVar115 = eVar;
                                    C0103r.a(aVar3, eVar115, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar115;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i211118;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f9;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i211119 = i13;
                    int i2111110 = i10;
                    j3.b bVar118 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar118;
                    i17 = i2111110;
                    cVarI = cVar13;
                    i7 = i211119;
                } else {
                    mVarA3.Q();
                    if ((i3 & 1) != 0) {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    } else {
                        if (i21 != 0) {
                            cVarI = b2.e.a.i();
                        }
                        if (i6 != 0) {
                            i12 = 1;
                        } else {
                            i12 = i7;
                        }
                        if (i9 != 0) {
                            iB = u3.v.a.b();
                        } else {
                            iB = i10;
                        }
                        if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                            bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                            i5 &= -29360129;
                        }
                        i13 = i12;
                        i14 = i5;
                        bVar2 = bVarB;
                        i10 = iB;
                    }
                    b2.e.c cVar14 = cVarI;
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                    }
                    lg0.e eVar116 = (lg0.e) mVarA3.l(w2.J());
                    tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                    androidx.compose.ui.e eVarY9 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                    i15 = i14 >> 6;
                    x2.d0 d0VarB9 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar14, mVarA3, ((i15 & 896) >> 3) & 112);
                    iA = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF17 = mVarA3.f();
                    androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA3, eVarY9);
                    z2.g.a aVar19 = z2.g.k0;
                    i16 = i14;
                    function0A = aVar19.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    eVar = eVar116;
                    z4.b(mVarA, d0VarB9, aVar19.e());
                    z4.b(mVarA, i0VarF17, aVar19.g());
                    function2B = aVar19.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE17, aVar19.f());
                    g3Var2 = androidx.compose.foundation.layout.g3.a;
                    mVarA3.s(-103887751);
                    List children10 = aVar.getChildren();
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                            arrayList.add(obj);
                        }
                    }
                    while (r17.hasNext()) {
                        androidx.compose.ui.e eVarD9 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                        x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                        iA2 = n1.h.a(mVarA3, 0);
                        n1.i0 i0VarF18 = mVarA3.f();
                        androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA3, eVarD9);
                        z2.g.a aVar110 = z2.g.k0;
                        function0A2 = aVar110.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        float f10 = tableCellPadding;
                        z4.b(mVarA2, d0VarA9, aVar110.e());
                        z4.b(mVarA2, i0VarF18, aVar110.g());
                        function2B2 = aVar110.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iA2));
                            mVarA2.c(Integer.valueOf(iA2), function2B2);
                        }
                        z4.b(mVarA2, eVarE18, aVar110.f());
                        androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                        children = aVar3.getChildren();
                        if (children instanceof Collection) {
                            it = children.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    eVar2 = eVar;
                                    int i2111111 = i15;
                                    mVarA3.s(976677877);
                                    n1.m mVar18 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar119 = bVar2;
                                    i20 = i2111111;
                                    g(str, aVar3, g3Var, i18, i19, bVar119, mVar18, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111 & 7168) | (57344 & i2111111) | (458752 & i2111111), 0);
                                    bVar4 = bVar119;
                                    mVarA3 = mVar18;
                                    mVarA3.q();
                                    Unit unit17 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i2111112 = i15;
                                    lg0.e eVar117 = eVar;
                                    C0103r.a(aVar3, eVar117, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar117;
                                    mVarA3.q();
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
                                    mVarA3.s(976677877);
                                    n1.m mVar19 = mVarA3;
                                    i18 = i13;
                                    i19 = i10;
                                    j3.b bVar1110 = bVar2;
                                    i20 = i2111113;
                                    g(str, aVar3, g3Var, i18, i19, bVar1110, mVar19, (i16 & 14) | ((i16 >> 3) & 896) | (i2111113 & 7168) | (57344 & i2111113) | (458752 & i2111113), 0);
                                    bVar4 = bVar1110;
                                    mVarA3 = mVar19;
                                    mVarA3.q();
                                    Unit unit18 = Unit.INSTANCE;
                                } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                    mVarA3.s(976528612);
                                    int i2111114 = i15;
                                    lg0.e eVar118 = eVar;
                                    C0103r.a(aVar3, eVar118, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                    eVar2 = eVar118;
                                    mVarA3.q();
                                    i18 = i13;
                                    i19 = i10;
                                    bVar4 = bVar2;
                                    i20 = i2111114;
                                }
                            }
                        }
                        mVarA3.i();
                        bVar2 = bVar4;
                        i10 = i19;
                        i15 = i20;
                        tableCellPadding = f10;
                        eVar = eVar2;
                        i13 = i18;
                    }
                    int i2111115 = i13;
                    int i2111116 = i10;
                    j3.b bVar1111 = bVar2;
                    mVarA3.q();
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    bVar3 = bVar1111;
                    i17 = i2111116;
                    cVarI = cVar14;
                    i7 = i2111115;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    final b2.e.c cVar15 = cVarI;
                    final int i223 = i7;
                    w3VarC.a(new Function2() { // from class: mg0.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return m0.l(str, aVar, f, g3Var, cVar15, i223, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i5 |= 1572864;
            i10 = i2;
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar16 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar119 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY10 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB10 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar16, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF19 = mVarA3.f();
                androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA3, eVarY10);
                z2.g.a aVar111 = z2.g.k0;
                i16 = i14;
                function0A = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar119;
                z4.b(mVarA, d0VarB10, aVar111.e());
                z4.b(mVarA, i0VarF19, aVar111.g());
                function2B = aVar111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE19, aVar111.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children11 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD10 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF110 = mVarA3.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA3, eVarD10);
                    z2.g.a aVar112 = z2.g.k0;
                    function0A2 = aVar112.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f11 = tableCellPadding;
                    z4.b(mVarA2, d0VarA10, aVar112.e());
                    z4.b(mVarA2, i0VarF110, aVar112.g());
                    function2B2 = aVar112.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE110, aVar112.f());
                    androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i2111117 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar110 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1112 = bVar2;
                                i20 = i2111117;
                                g(str, aVar3, g3Var, i18, i19, bVar1112, mVar110, (i16 & 14) | ((i16 >> 3) & 896) | (i2111117 & 7168) | (57344 & i2111117) | (458752 & i2111117), 0);
                                bVar4 = bVar1112;
                                mVarA3 = mVar110;
                                mVarA3.q();
                                Unit unit19 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i2111118 = i15;
                                lg0.e eVar1110 = eVar;
                                C0103r.a(aVar3, eVar1110, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1110;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar111 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1113 = bVar2;
                                i20 = i2111119;
                                g(str, aVar3, g3Var, i18, i19, bVar1113, mVar111, (i16 & 14) | ((i16 >> 3) & 896) | (i2111119 & 7168) | (57344 & i2111119) | (458752 & i2111119), 0);
                                bVar4 = bVar1113;
                                mVarA3 = mVar111;
                                mVarA3.q();
                                Unit unit110 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i21111110 = i15;
                                lg0.e eVar1111 = eVar;
                                C0103r.a(aVar3, eVar1111, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1111;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21111110;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f11;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21111111 = i13;
                int i21111112 = i10;
                j3.b bVar1114 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar1114;
                i17 = i21111112;
                cVarI = cVar16;
                i7 = i21111111;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar17 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar1112 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY11 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB11 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar17, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF111 = mVarA3.f();
                androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA3, eVarY11);
                z2.g.a aVar113 = z2.g.k0;
                i16 = i14;
                function0A = aVar113.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1112;
                z4.b(mVarA, d0VarB11, aVar113.e());
                z4.b(mVarA, i0VarF111, aVar113.g());
                function2B = aVar113.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE111, aVar113.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children12 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD11 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF112 = mVarA3.f();
                    androidx.compose.ui.e eVarE112 = androidx.compose.ui.c.e(mVarA3, eVarD11);
                    z2.g.a aVar114 = z2.g.k0;
                    function0A2 = aVar114.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f12 = tableCellPadding;
                    z4.b(mVarA2, d0VarA11, aVar114.e());
                    z4.b(mVarA2, i0VarF112, aVar114.g());
                    function2B2 = aVar114.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE112, aVar114.f());
                    androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111113 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar112 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1115 = bVar2;
                                i20 = i21111113;
                                g(str, aVar3, g3Var, i18, i19, bVar1115, mVar112, (i16 & 14) | ((i16 >> 3) & 896) | (i21111113 & 7168) | (57344 & i21111113) | (458752 & i21111113), 0);
                                bVar4 = bVar1115;
                                mVarA3 = mVar112;
                                mVarA3.q();
                                Unit unit111 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i21111114 = i15;
                                lg0.e eVar1113 = eVar;
                                C0103r.a(aVar3, eVar1113, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1113;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar113 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1116 = bVar2;
                                i20 = i21111115;
                                g(str, aVar3, g3Var, i18, i19, bVar1116, mVar113, (i16 & 14) | ((i16 >> 3) & 896) | (i21111115 & 7168) | (57344 & i21111115) | (458752 & i21111115), 0);
                                bVar4 = bVar1116;
                                mVarA3 = mVar113;
                                mVarA3.q();
                                Unit unit112 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i21111116 = i15;
                                lg0.e eVar1114 = eVar;
                                C0103r.a(aVar3, eVar1114, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1114;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i21111116;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f12;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i21111117 = i13;
                int i21111118 = i10;
                j3.b bVar1117 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar1117;
                i17 = i21111118;
                cVarI = cVar17;
                i7 = i21111117;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar18 = cVarI;
                final int i224 = i7;
                w3VarC.a(new Function2() { // from class: mg0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, g3Var, cVar18, i224, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA3.w(i10)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            if ((i3 & 12582912) == 0) {
                if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                    bVarB = bVar;
                    if (mVarA3.changed(bVarB)) {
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
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar19 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar1115 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY12 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB12 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar19, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF113 = mVarA3.f();
                androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA3, eVarY12);
                z2.g.a aVar115 = z2.g.k0;
                i16 = i14;
                function0A = aVar115.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1115;
                z4.b(mVarA, d0VarB12, aVar115.e());
                z4.b(mVarA, i0VarF113, aVar115.g());
                function2B = aVar115.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE113, aVar115.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children13 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD12 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF114 = mVarA3.f();
                    androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA3, eVarD12);
                    z2.g.a aVar116 = z2.g.k0;
                    function0A2 = aVar116.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f13 = tableCellPadding;
                    z4.b(mVarA2, d0VarA12, aVar116.e());
                    z4.b(mVarA2, i0VarF114, aVar116.g());
                    function2B2 = aVar116.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE114, aVar116.f());
                    androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i21111119 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar114 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1118 = bVar2;
                                i20 = i21111119;
                                g(str, aVar3, g3Var, i18, i19, bVar1118, mVar114, (i16 & 14) | ((i16 >> 3) & 896) | (i21111119 & 7168) | (57344 & i21111119) | (458752 & i21111119), 0);
                                bVar4 = bVar1118;
                                mVarA3 = mVar114;
                                mVarA3.q();
                                Unit unit113 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211111110 = i15;
                                lg0.e eVar1116 = eVar;
                                C0103r.a(aVar3, eVar1116, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1116;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar115 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar1119 = bVar2;
                                i20 = i211111111;
                                g(str, aVar3, g3Var, i18, i19, bVar1119, mVar115, (i16 & 14) | ((i16 >> 3) & 896) | (i211111111 & 7168) | (57344 & i211111111) | (458752 & i211111111), 0);
                                bVar4 = bVar1119;
                                mVarA3 = mVar115;
                                mVarA3.q();
                                Unit unit114 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211111112 = i15;
                                lg0.e eVar1117 = eVar;
                                C0103r.a(aVar3, eVar1117, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1117;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111112;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f13;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211111113 = i13;
                int i211111114 = i10;
                j3.b bVar11110 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar11110;
                i17 = i211111114;
                cVarI = cVar19;
                i7 = i211111113;
            } else {
                mVarA3.Q();
                if ((i3 & 1) != 0) {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                } else {
                    if (i21 != 0) {
                        cVarI = b2.e.a.i();
                    }
                    if (i6 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i9 != 0) {
                        iB = u3.v.a.b();
                    } else {
                        iB = i10;
                    }
                    if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                        bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                        i5 &= -29360129;
                    }
                    i13 = i12;
                    i14 = i5;
                    bVar2 = bVarB;
                    i10 = iB;
                }
                b2.e.c cVar110 = cVarI;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
                }
                lg0.e eVar1118 = (lg0.e) mVarA3.l(w2.J());
                tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
                androidx.compose.ui.e eVarY13 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
                i15 = i14 >> 6;
                x2.d0 d0VarB13 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar110, mVarA3, ((i15 & 896) >> 3) & 112);
                iA = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF115 = mVarA3.f();
                androidx.compose.ui.e eVarE115 = androidx.compose.ui.c.e(mVarA3, eVarY13);
                z2.g.a aVar117 = z2.g.k0;
                i16 = i14;
                function0A = aVar117.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                eVar = eVar1118;
                z4.b(mVarA, d0VarB13, aVar117.e());
                z4.b(mVarA, i0VarF115, aVar117.g());
                function2B = aVar117.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE115, aVar117.f());
                g3Var2 = androidx.compose.foundation.layout.g3.a;
                mVarA3.s(-103887751);
                List children14 = aVar.getChildren();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                        arrayList.add(obj);
                    }
                }
                while (r17.hasNext()) {
                    androidx.compose.ui.e eVarD13 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iA2 = n1.h.a(mVarA3, 0);
                    n1.i0 i0VarF116 = mVarA3.f();
                    androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA3, eVarD13);
                    z2.g.a aVar118 = z2.g.k0;
                    function0A2 = aVar118.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    float f14 = tableCellPadding;
                    z4.b(mVarA2, d0VarA13, aVar118.e());
                    z4.b(mVarA2, i0VarF116, aVar118.g());
                    function2B2 = aVar118.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE116, aVar118.f());
                    androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                    children = aVar3.getChildren();
                    if (children instanceof Collection) {
                        it = children.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                eVar2 = eVar;
                                int i211111115 = i15;
                                mVarA3.s(976677877);
                                n1.m mVar116 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar11111 = bVar2;
                                i20 = i211111115;
                                g(str, aVar3, g3Var, i18, i19, bVar11111, mVar116, (i16 & 14) | ((i16 >> 3) & 896) | (i211111115 & 7168) | (57344 & i211111115) | (458752 & i211111115), 0);
                                bVar4 = bVar11111;
                                mVarA3 = mVar116;
                                mVarA3.q();
                                Unit unit115 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211111116 = i15;
                                lg0.e eVar1119 = eVar;
                                C0103r.a(aVar3, eVar1119, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar1119;
                                mVarA3.q();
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
                                mVarA3.s(976677877);
                                n1.m mVar117 = mVarA3;
                                i18 = i13;
                                i19 = i10;
                                j3.b bVar11112 = bVar2;
                                i20 = i211111117;
                                g(str, aVar3, g3Var, i18, i19, bVar11112, mVar117, (i16 & 14) | ((i16 >> 3) & 896) | (i211111117 & 7168) | (57344 & i211111117) | (458752 & i211111117), 0);
                                bVar4 = bVar11112;
                                mVarA3 = mVar117;
                                mVarA3.q();
                                Unit unit116 = Unit.INSTANCE;
                            } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                                mVarA3.s(976528612);
                                int i211111118 = i15;
                                lg0.e eVar11110 = eVar;
                                C0103r.a(aVar3, eVar11110, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                                eVar2 = eVar11110;
                                mVarA3.q();
                                i18 = i13;
                                i19 = i10;
                                bVar4 = bVar2;
                                i20 = i211111118;
                            }
                        }
                    }
                    mVarA3.i();
                    bVar2 = bVar4;
                    i10 = i19;
                    i15 = i20;
                    tableCellPadding = f14;
                    eVar = eVar2;
                    i13 = i18;
                }
                int i211111119 = i13;
                int i2111111110 = i10;
                j3.b bVar11113 = bVar2;
                mVarA3.q();
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar3 = bVar11113;
                i17 = i2111111110;
                cVarI = cVar110;
                i7 = i211111119;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                final b2.e.c cVar111 = cVarI;
                final int i225 = i7;
                w3VarC.a(new Function2() { // from class: mg0.k0
                    public final Object invoke(Object obj2, Object obj3) {
                        return m0.l(str, aVar, f, g3Var, cVar111, i225, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 1572864;
        i10 = i2;
        if ((i3 & 12582912) == 0) {
            if ((i4 & Gestures.TYPE_LONG_PRESS) == 0) {
                bVarB = bVar;
                if (mVarA3.changed(bVarB)) {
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
            mVarA3.Q();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            } else {
                if (i21 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            }
            b2.e.c cVar112 = cVarI;
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
            }
            lg0.e eVar11111 = (lg0.e) mVarA3.l(w2.J());
            tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
            androidx.compose.ui.e eVarY14 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
            i15 = i14 >> 6;
            x2.d0 d0VarB14 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar112, mVarA3, ((i15 & 896) >> 3) & 112);
            iA = n1.h.a(mVarA3, 0);
            n1.i0 i0VarF117 = mVarA3.f();
            androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA3, eVarY14);
            z2.g.a aVar119 = z2.g.k0;
            i16 = i14;
            function0A = aVar119.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            eVar = eVar11111;
            z4.b(mVarA, d0VarB14, aVar119.e());
            z4.b(mVarA, i0VarF117, aVar119.g());
            function2B = aVar119.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE117, aVar119.f());
            g3Var2 = androidx.compose.foundation.layout.g3.a;
            mVarA3.s(-103887751);
            List children15 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r17.hasNext()) {
                androidx.compose.ui.e eVarD14 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                iA2 = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF118 = mVarA3.f();
                androidx.compose.ui.e eVarE118 = androidx.compose.ui.c.e(mVarA3, eVarD14);
                z2.g.a aVar1110 = z2.g.k0;
                function0A2 = aVar1110.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                float f15 = tableCellPadding;
                z4.b(mVarA2, d0VarA14, aVar1110.e());
                z4.b(mVarA2, i0VarF118, aVar1110.g());
                function2B2 = aVar1110.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE118, aVar1110.f());
                androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111111 = i15;
                            mVarA3.s(976677877);
                            n1.m mVar118 = mVarA3;
                            i18 = i13;
                            i19 = i10;
                            j3.b bVar11114 = bVar2;
                            i20 = i2111111111;
                            g(str, aVar3, g3Var, i18, i19, bVar11114, mVar118, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111111 & 7168) | (57344 & i2111111111) | (458752 & i2111111111), 0);
                            bVar4 = bVar11114;
                            mVarA3 = mVar118;
                            mVarA3.q();
                            Unit unit117 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(976528612);
                            int i2111111112 = i15;
                            lg0.e eVar11112 = eVar;
                            C0103r.a(aVar3, eVar11112, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11112;
                            mVarA3.q();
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
                            mVarA3.s(976677877);
                            n1.m mVar119 = mVarA3;
                            i18 = i13;
                            i19 = i10;
                            j3.b bVar11115 = bVar2;
                            i20 = i2111111113;
                            g(str, aVar3, g3Var, i18, i19, bVar11115, mVar119, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111113 & 7168) | (57344 & i2111111113) | (458752 & i2111111113), 0);
                            bVar4 = bVar11115;
                            mVarA3 = mVar119;
                            mVarA3.q();
                            Unit unit118 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(976528612);
                            int i2111111114 = i15;
                            lg0.e eVar11113 = eVar;
                            C0103r.a(aVar3, eVar11113, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11113;
                            mVarA3.q();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i2111111114;
                        }
                    }
                }
                mVarA3.i();
                bVar2 = bVar4;
                i10 = i19;
                i15 = i20;
                tableCellPadding = f15;
                eVar = eVar2;
                i13 = i18;
            }
            int i2111111115 = i13;
            int i2111111116 = i10;
            j3.b bVar11116 = bVar2;
            mVarA3.q();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVar11116;
            i17 = i2111111116;
            cVarI = cVar112;
            i7 = i2111111115;
        } else {
            mVarA3.Q();
            if ((i3 & 1) != 0) {
                if (i21 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            } else {
                if (i21 != 0) {
                    cVarI = b2.e.a.i();
                }
                if (i6 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i9 != 0) {
                    iB = u3.v.a.b();
                } else {
                    iB = i10;
                }
                if ((i4 & Gestures.TYPE_LONG_PRESS) != 0) {
                    bVarB = c3.b(null, null, null, null, null, null, mVarA3, 0, 63);
                    i5 &= -29360129;
                }
                i13 = i12;
                i14 = i5;
                bVar2 = bVarB;
                i10 = iB;
            }
            b2.e.c cVar113 = cVarI;
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(-740311018, i14, -1, "com.mikepenz.markdown.compose.elements.MarkdownTableRow (MarkdownTable.kt:134)");
            }
            lg0.e eVar11114 = (lg0.e) mVarA3.l(w2.J());
            tableCellPadding = ((p001qg0.v) mVarA3.l(w2.K())).getTableCellPadding();
            androidx.compose.ui.e eVarY15 = i3.y(androidx.compose.ui.e.a, f, 0.0f, 2, (Object) null);
            i15 = i14 >> 6;
            x2.d0 d0VarB15 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), cVar113, mVarA3, ((i15 & 896) >> 3) & 112);
            iA = n1.h.a(mVarA3, 0);
            n1.i0 i0VarF119 = mVarA3.f();
            androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA3, eVarY15);
            z2.g.a aVar1111 = z2.g.k0;
            i16 = i14;
            function0A = aVar1111.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            eVar = eVar11114;
            z4.b(mVarA, d0VarB15, aVar1111.e());
            z4.b(mVarA, i0VarF119, aVar1111.g());
            function2B = aVar1111.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE119, aVar1111.f());
            g3Var2 = androidx.compose.foundation.layout.g3.a;
            mVarA3.s(-103887751);
            List children16 = aVar.getChildren();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (Intrinsics.areEqual(((ro0.a) obj).getType(), vo0.e.f)) {
                    arrayList.add(obj);
                }
            }
            while (r17.hasNext()) {
                androidx.compose.ui.e eVarD15 = f3.d(g3Var2, p2.n(androidx.compose.ui.e.a, tableCellPadding), 1.0f, false, 2, (Object) null);
                x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                iA2 = n1.h.a(mVarA3, 0);
                n1.i0 i0VarF1110 = mVarA3.f();
                androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA3, eVarD15);
                z2.g.a aVar1112 = z2.g.k0;
                function0A2 = aVar1112.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                float f16 = tableCellPadding;
                z4.b(mVarA2, d0VarA15, aVar1112.e());
                z4.b(mVarA2, i0VarF1110, aVar1112.g());
                function2B2 = aVar1112.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE1110, aVar1112.f());
                androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
                children = aVar3.getChildren();
                if (children instanceof Collection) {
                    it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            eVar2 = eVar;
                            int i2111111117 = i15;
                            mVarA3.s(976677877);
                            n1.m mVar1110 = mVarA3;
                            i18 = i13;
                            i19 = i10;
                            j3.b bVar11117 = bVar2;
                            i20 = i2111111117;
                            g(str, aVar3, g3Var, i18, i19, bVar11117, mVar1110, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111117 & 7168) | (57344 & i2111111117) | (458752 & i2111111117), 0);
                            bVar4 = bVar11117;
                            mVarA3 = mVar1110;
                            mVarA3.q();
                            Unit unit119 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(976528612);
                            int i2111111118 = i15;
                            lg0.e eVar11115 = eVar;
                            C0103r.a(aVar3, eVar11115, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11115;
                            mVarA3.q();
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
                            mVarA3.s(976677877);
                            n1.m mVar1111 = mVarA3;
                            i18 = i13;
                            i19 = i10;
                            j3.b bVar11118 = bVar2;
                            i20 = i2111111119;
                            g(str, aVar3, g3Var, i18, i19, bVar11118, mVar1111, (i16 & 14) | ((i16 >> 3) & 896) | (i2111111119 & 7168) | (57344 & i2111111119) | (458752 & i2111111119), 0);
                            bVar4 = bVar11118;
                            mVarA3 = mVar1111;
                            mVarA3.q();
                            Unit unit1110 = Unit.INSTANCE;
                        } else if (Intrinsics.areEqual(((ro0.a) it.next()).getType(), qo0.c.v)) {
                            mVarA3.s(976528612);
                            int i21111111110 = i15;
                            lg0.e eVar11116 = eVar;
                            C0103r.a(aVar3, eVar11116, str, false, false, mVarA3, ((i16 << 6) & 896) | 3072, 16);
                            eVar2 = eVar11116;
                            mVarA3.q();
                            i18 = i13;
                            i19 = i10;
                            bVar4 = bVar2;
                            i20 = i21111111110;
                        }
                    }
                }
                mVarA3.i();
                bVar2 = bVar4;
                i10 = i19;
                i15 = i20;
                tableCellPadding = f16;
                eVar = eVar2;
                i13 = i18;
            }
            int i21111111111 = i13;
            int i21111111112 = i10;
            j3.b bVar11119 = bVar2;
            mVarA3.q();
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar3 = bVar11119;
            i17 = i21111111112;
            cVarI = cVar113;
            i7 = i21111111111;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            final b2.e.c cVar114 = cVarI;
            final int i226 = i7;
            w3VarC.a(new Function2() { // from class: mg0.k0
                public final Object invoke(Object obj2, Object obj3) {
                    return m0.l(str, aVar, f, g3Var, cVar114, i226, i17, bVar3, i3, i4, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, ro0.a aVar, float f, g3 g3Var, b2.e.c cVar, int i, int i2, j3.b bVar, int i3, int i4, n1.m mVar, int i5) {
        k(str, aVar, f, g3Var, cVar, i, i2, bVar, mVar, b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
