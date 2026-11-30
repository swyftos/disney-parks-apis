package gh0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import fh0.MarkdownComponentModel;
import g3.z2;
import java.util.Iterator;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import oo0.C0084r;
import oo0.g2;
import p001lh0.C0087c;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a®\u0001\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2M\u0010\u0013\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aØ\u0001\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2M\u0010\u0013\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001f\u0010 \u001ai\u0010#\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b%\u0010$\"\u0015\u0010)\u001a\u00020\u0004*\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", MMEConstants.EMPTY, "depth", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Landroidx/compose/ui/Modifier;", "Lkotlin/ExtensionFunctionType;", "markerModifier", "listModifier", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "listNumber", "child", MMEConstants.EMPTY, "bullet", "r", "(Ljava/lang/String;Loo0/a;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "Lfh0/e;", "markdownComponents", "Lkh0/i0;", "markdownTypography", "Lkh0/e0;", "padding", "p", "(Ljava/lang/String;Loo0/a;Loo0/a;IIILfh0/e;Lkh0/i0;Lkh0/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;II)V", "nestedChild", "v", "(Loo0/a;Ljava/lang/String;ILfh0/e;Lkh0/i0;Landroidx/compose/runtime/Composer;I)V", "Lg3/z2;", "style", "x", "(Ljava/lang/String;Loo0/a;Lg3/z2;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "l", "Lfh0/d;", "B", "(Lfh0/d;)I", "listDepth", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownList.kt\ncom/mikepenz/markdown/compose/elements/MarkdownListKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,245:1\n1247#2,6:246\n1247#2,6:252\n1247#2,6:437\n1247#2,6:443\n1247#2,6:451\n1247#2,6:457\n75#3:258\n75#3:259\n75#3:260\n75#3:436\n75#3:449\n75#3:450\n75#3:463\n75#3:464\n68#4:261\n87#5:262\n84#5,9:263\n94#5:309\n87#5:389\n84#5,9:390\n94#5:431\n79#6,6:272\n86#6,3:287\n89#6,2:296\n93#6:308\n79#6,6:321\n86#6,3:336\n89#6,2:345\n79#6,6:358\n86#6,3:373\n89#6,2:382\n93#6:387\n79#6,6:399\n86#6,3:414\n89#6,2:423\n93#6:430\n93#6:434\n347#7,9:278\n356#7:298\n357#7,2:306\n347#7,9:327\n356#7:347\n347#7,9:364\n356#7,3:384\n347#7,9:405\n356#7:425\n357#7,2:428\n357#7,2:432\n4206#8,6:290\n4206#8,6:339\n4206#8,6:376\n4206#8,6:417\n648#9,5:299\n1869#10,2:304\n1869#10,2:426\n1#11:310\n99#12:311\n96#12,9:312\n106#12:435\n70#13:348\n67#13,9:349\n77#13:388\n*S KotlinDebug\n*F\n+ 1 MarkdownList.kt\ncom/mikepenz/markdown/compose/elements/MarkdownListKt\n*L\n42#1:246,6\n43#1:252,6\n197#1:437,6\n198#1:443,6\n221#1:451,6\n222#1:457,6\n46#1:258\n47#1:259\n48#1:260\n195#1:436\n200#1:449\n219#1:450\n224#1:463\n225#1:464\n52#1:261\n50#1:262\n50#1:263,9\n50#1:309\n134#1:389\n134#1:390,9\n134#1:431\n50#1:272,6\n50#1:287,3\n50#1:296,2\n50#1:308\n113#1:321,6\n113#1:336,3\n113#1:345,2\n119#1:358,6\n119#1:373,3\n119#1:382,2\n119#1:387\n134#1:399,6\n134#1:414,3\n134#1:423,2\n134#1:430\n113#1:434\n50#1:278,9\n50#1:298\n50#1:306,2\n113#1:327,9\n113#1:347\n119#1:364,9\n119#1:384,3\n134#1:405,9\n134#1:425\n134#1:428,2\n113#1:432,2\n50#1:290,6\n113#1:339,6\n119#1:376,6\n134#1:417,6\n61#1:299,5\n66#1:304,2\n135#1:426,2\n113#1:311\n113#1:312,9\n113#1:435\n119#1:348\n119#1:349,9\n119#1:388\n*E\n"})
public final class f0 {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements Function5<Integer, Integer, oo0.a, Composer, Integer, Unit> {
        final /* synthetic */ kotlin.a a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ z2 d;
        final /* synthetic */ float e;

        a(kotlin.a aVar, String str, int i, z2 z2Var, float f) {
            this.a = aVar;
            this.b = str;
            this.c = i;
            this.d = z2Var;
            this.e = f;
        }

        public final void a(int i, int i2, oo0.a aVar, Composer composer, int i3) {
            int i4;
            if ((i3 & 6) == 0) {
                i4 = (composer.z(i) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & 48) == 0) {
                i4 |= composer.z(i2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i4 |= composer.changed(aVar) ? 256 : 128;
            }
            if ((i4 & 1171) == 1170 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2129160445, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList.<anonymous> (MarkdownList.kt:226)");
            }
            hh0.d.d(this.a.a(no0.e.A, aVar != null ? C0087c.c(aVar, this.b) : null, i, i2, this.c), this.d, o2.r(Modifier.a, 0.0f, 0.0f, 0.0f, this.e, 7, (Object) null), 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, composer, 0, 0, 131064);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), (oo0.a) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements Function5<Integer, Integer, oo0.a, Composer, Integer, Unit> {
        final /* synthetic */ kotlin.a a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ z2 d;

        b(kotlin.a aVar, String str, int i, z2 z2Var) {
            this.a = aVar;
            this.b = str;
            this.c = i;
            this.d = z2Var;
        }

        public final void a(int i, int i2, oo0.a aVar, Composer composer, int i3) {
            int i4;
            if ((i3 & 6) == 0) {
                i4 = (composer.z(i) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & 48) == 0) {
                i4 |= composer.z(i2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i4 |= composer.changed(aVar) ? 256 : 128;
            }
            if ((i4 & 1171) == 1170 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1726535652, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList.<anonymous> (MarkdownList.kt:201)");
            }
            hh0.d.d(this.a.a(no0.e.D, aVar != null ? C0087c.c(aVar, this.b) : null, i, i2, this.c), this.d, null, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, composer, 0, 0, 131068);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), (oo0.a) obj3, (Composer) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String str, oo0.a aVar, z2 z2Var, int i, Function1 function1, Function1 function2, int i2, int i3, Composer composer, int i4) {
        x(str, aVar, z2Var, i, function1, function2, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final int B(MarkdownComponentModel markdownComponentModel) {
        Intrinsics.checkNotNullParameter(markdownComponentModel, "<this>");
        Object obj = markdownComponentModel.b().get("markdown_list_depth");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0155  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x0137  */
    public static final void l(final String str, final oo0.a aVar, z2 z2Var, int i, Function1<? super e3, ? extends Modifier> function1, Function1<? super e3, ? extends Modifier> function2, Composer composer, final int i2, final int i3) {
        int i4;
        final z2 bullet;
        int i5;
        int i6;
        Function1<? super e3, ? extends Modifier> function3;
        int i7;
        int i8;
        Function1<? super e3, ? extends Modifier> function4;
        int i9;
        int i10;
        Function1<? super e3, ? extends Modifier> function5;
        z2 z2Var2;
        Object objO;
        Object objO2;
        final Function1<? super e3, ? extends Modifier> function6;
        Composer composer2;
        final Function1<? super e3, ? extends Modifier> function7;
        final int i11;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(-616095724);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerD.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                bullet = z2Var;
                int i12 = composerD.changed(bullet) ? 256 : 128;
                i4 |= i12;
            } else {
                bullet = z2Var;
            }
            i4 |= i12;
        } else {
            bullet = z2Var;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= composerD.z(i5) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i2 & 24576) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    if ((i2 & 196608) == 0) {
                        function4 = function2;
                        if (composerD.R(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                    if ((74899 & i4) == 74898 || !composerD.c()) {
                        composerD.S();
                        if ((i2 & 1) != 0 || composerD.s()) {
                            if ((i3 & 4) != 0) {
                                bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                                i4 &= -897;
                            }
                            if (i13 != 0) {
                                i10 = 0;
                            } else {
                                i10 = i5;
                            }
                            if (i6 != 0) {
                                composerD.v(1849434622);
                                objO2 = composerD.O();
                                if (objO2 == Composer.a.a()) {
                                    objO2 = new Function1() { // from class: gh0.y
                                        public final Object invoke(Object obj) {
                                            return f0.m((e3) obj);
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function1) objO2;
                                composerD.t();
                            } else {
                                function5 = function3;
                            }
                            if (i8 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: gh0.z
                                        public final Object invoke(Object obj) {
                                            return f0.n((e3) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                function4 = (Function1) objO;
                            }
                            z2Var2 = bullet;
                        } else {
                            composerD.r();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            z2Var2 = bullet;
                            function5 = function3;
                            i4 = i4;
                            i10 = i5;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                        }
                        int i14 = i10;
                        z2 z2Var3 = z2Var2;
                        s1.b bVarE = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i14, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                        int i15 = i4 >> 3;
                        Function1<? super e3, ? extends Modifier> function8 = function5;
                        Function1<? super e3, ? extends Modifier> function9 = function4;
                        r(str, aVar, i14, function8, function9, bVarE, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i15 & 896) | (i15 & 7168) | (i15 & 57344), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function8;
                        composer2 = composerD;
                        bullet = z2Var3;
                        function7 = function9;
                        i11 = i14;
                    } else {
                        composerD.r();
                        i11 = i5;
                        composer2 = composerD;
                        function6 = function3;
                        function7 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: gh0.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                function4 = function2;
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i16 = i10;
                    z2 z2Var4 = z2Var2;
                    s1.b bVarE2 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i16, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i17 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function10 = function5;
                    Function1<? super e3, ? extends Modifier> function11 = function4;
                    r(str, aVar, i16, function10, function11, bVarE2, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i17 & 896) | (i17 & 7168) | (i17 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function10;
                    composer2 = composerD;
                    bullet = z2Var4;
                    function7 = function11;
                    i11 = i16;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i18 = i10;
                    z2 z2Var5 = z2Var2;
                    s1.b bVarE3 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i18, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i19 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function12 = function5;
                    Function1<? super e3, ? extends Modifier> function13 = function4;
                    r(str, aVar, i18, function12, function13, bVarE3, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i19 & 896) | (i19 & 7168) | (i19 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function12;
                    composer2 = composerD;
                    bullet = z2Var5;
                    function7 = function13;
                    i11 = i18;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function3 = function1;
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((i2 & 196608) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i110 = i10;
                    z2 z2Var6 = z2Var2;
                    s1.b bVarE4 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i110, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i111 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function14 = function5;
                    Function1<? super e3, ? extends Modifier> function15 = function4;
                    r(str, aVar, i110, function14, function15, bVarE4, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i111 & 896) | (i111 & 7168) | (i111 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function14;
                    composer2 = composerD;
                    bullet = z2Var6;
                    function7 = function15;
                    i11 = i110;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i112 = i10;
                    z2 z2Var7 = z2Var2;
                    s1.b bVarE5 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i112, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i113 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function16 = function5;
                    Function1<? super e3, ? extends Modifier> function17 = function4;
                    r(str, aVar, i112, function16, function17, bVarE5, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i113 & 896) | (i113 & 7168) | (i113 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function16;
                    composer2 = composerD;
                    bullet = z2Var7;
                    function7 = function17;
                    i11 = i112;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i114 = i10;
                z2 z2Var8 = z2Var2;
                s1.b bVarE6 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i114, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i115 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function18 = function5;
                Function1<? super e3, ? extends Modifier> function19 = function4;
                r(str, aVar, i114, function18, function19, bVarE6, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i115 & 896) | (i115 & 7168) | (i115 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function18;
                composer2 = composerD;
                bullet = z2Var8;
                function7 = function19;
                i11 = i114;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i116 = i10;
                z2 z2Var9 = z2Var2;
                s1.b bVarE7 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i116, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i117 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function110 = function5;
                Function1<? super e3, ? extends Modifier> function111 = function4;
                r(str, aVar, i116, function110, function111, bVarE7, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i117 & 896) | (i117 & 7168) | (i117 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function110;
                composer2 = composerD;
                bullet = z2Var9;
                function7 = function111;
                i11 = i116;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i5 = i;
        i6 = i3 & 16;
        if (i6 != 0) {
            if ((i2 & 24576) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((i2 & 196608) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i118 = i10;
                    z2 z2Var10 = z2Var2;
                    s1.b bVarE8 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i118, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i119 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function112 = function5;
                    Function1<? super e3, ? extends Modifier> function113 = function4;
                    r(str, aVar, i118, function112, function113, bVarE8, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i119 & 896) | (i119 & 7168) | (i119 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function112;
                    composer2 = composerD;
                    bullet = z2Var10;
                    function7 = function113;
                    i11 = i118;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        z2Var2 = bullet;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i1110 = i10;
                    z2 z2Var11 = z2Var2;
                    s1.b bVarE9 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i1110, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                    int i1111 = i4 >> 3;
                    Function1<? super e3, ? extends Modifier> function114 = function5;
                    Function1<? super e3, ? extends Modifier> function115 = function4;
                    r(str, aVar, i1110, function114, function115, bVarE9, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i1111 & 896) | (i1111 & 7168) | (i1111 & 57344), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function114;
                    composer2 = composerD;
                    bullet = z2Var11;
                    function7 = function115;
                    i11 = i1110;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1112 = i10;
                z2 z2Var12 = z2Var2;
                s1.b bVarE10 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i1112, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i1113 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function116 = function5;
                Function1<? super e3, ? extends Modifier> function117 = function4;
                r(str, aVar, i1112, function116, function117, bVarE10, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i1113 & 896) | (i1113 & 7168) | (i1113 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function116;
                composer2 = composerD;
                bullet = z2Var12;
                function7 = function117;
                i11 = i1112;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1114 = i10;
                z2 z2Var13 = z2Var2;
                s1.b bVarE11 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i1114, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i1115 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function118 = function5;
                Function1<? super e3, ? extends Modifier> function119 = function4;
                r(str, aVar, i1114, function118, function119, bVarE11, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i1115 & 896) | (i1115 & 7168) | (i1115 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function118;
                composer2 = composerD;
                bullet = z2Var13;
                function7 = function119;
                i11 = i1114;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function3 = function1;
        i8 = i3 & 32;
        if (i8 != 0) {
            if ((i2 & 196608) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1116 = i10;
                z2 z2Var14 = z2Var2;
                s1.b bVarE12 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i1116, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i1117 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function1110 = function5;
                Function1<? super e3, ? extends Modifier> function1111 = function4;
                r(str, aVar, i1116, function1110, function1111, bVarE12, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i1117 & 896) | (i1117 & 7168) | (i1117 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function1110;
                composer2 = composerD;
                bullet = z2Var14;
                function7 = function1111;
                i11 = i1116;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    z2Var2 = bullet;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1118 = i10;
                z2 z2Var15 = z2Var2;
                s1.b bVarE13 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i1118, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
                int i1119 = i4 >> 3;
                Function1<? super e3, ? extends Modifier> function1112 = function5;
                Function1<? super e3, ? extends Modifier> function1113 = function4;
                r(str, aVar, i1118, function1112, function1113, bVarE13, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i1119 & 896) | (i1119 & 7168) | (i1119 & 57344), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function1112;
                composer2 = composerD;
                bullet = z2Var15;
                function7 = function1113;
                i11 = i1118;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        function4 = function2;
        if ((74899 & i4) == 74898) {
            composerD.S();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.y
                            public final Object invoke(Object obj) {
                                return f0.m((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.z
                            public final Object invoke(Object obj) {
                                return f0.n((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                z2Var2 = bullet;
            } else {
                if ((i3 & 4) != 0) {
                    bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.y
                            public final Object invoke(Object obj) {
                                return f0.m((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.z
                            public final Object invoke(Object obj) {
                                return f0.n((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                z2Var2 = bullet;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
            }
            int i11110 = i10;
            z2 z2Var16 = z2Var2;
            s1.b bVarE14 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i11110, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
            int i11111 = i4 >> 3;
            Function1<? super e3, ? extends Modifier> function1114 = function5;
            Function1<? super e3, ? extends Modifier> function1115 = function4;
            r(str, aVar, i11110, function1114, function1115, bVarE14, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i11111 & 896) | (i11111 & 7168) | (i11111 & 57344), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function1114;
            composer2 = composerD;
            bullet = z2Var16;
            function7 = function1115;
            i11 = i11110;
        } else {
            composerD.S();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.y
                            public final Object invoke(Object obj) {
                                return f0.m((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.z
                            public final Object invoke(Object obj) {
                                return f0.n((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                z2Var2 = bullet;
            } else {
                if ((i3 & 4) != 0) {
                    bullet = ((kotlin.i0) composerD.p(g2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.y
                            public final Object invoke(Object obj) {
                                return f0.m((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.z
                            public final Object invoke(Object obj) {
                                return f0.n((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                z2Var2 = bullet;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
            }
            int i11112 = i10;
            z2 z2Var17 = z2Var2;
            s1.b bVarE15 = s1.v.e(2129160445, true, new a((kotlin.a) composerD.p(g2.E()), str, i11112, z2Var2, ((kotlin.e0) composerD.p(g2.N())).getListItemBottom()), composerD, 54);
            int i11113 = i4 >> 3;
            Function1<? super e3, ? extends Modifier> function1116 = function5;
            Function1<? super e3, ? extends Modifier> function1117 = function4;
            r(str, aVar, i11112, function1116, function1117, bVarE15, composerD, (i4 & 14) | 196608 | (i4 & 112) | (i11113 & 896) | (i11113 & 7168) | (i11113 & 57344), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function1116;
            composer2 = composerD;
            bullet = z2Var17;
            function7 = function1117;
            i11 = i11112;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a m(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a n(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, oo0.a aVar, z2 z2Var, int i, Function1 function1, Function1 function2, int i2, int i3, Composer composer, int i4) {
        l(str, aVar, z2Var, i, function1, function2, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x0214  */
    /* JADX WARN: Code duplicated, block: B:136:0x0252  */
    /* JADX WARN: Code duplicated, block: B:139:0x025e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0262  */
    /* JADX WARN: Code duplicated, block: B:145:0x028f  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:152:0x032b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0337  */
    /* JADX WARN: Code duplicated, block: B:156:0x033b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0368  */
    /* JADX WARN: Code duplicated, block: B:165:0x0395 A[LOOP:0: B:163:0x038f->B:165:0x0395, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x03c8  */
    private static final void p(final String str, final oo0.a aVar, oo0.a aVar2, final int i, final int i2, final int i3, final fh0.e eVar, final kotlin.i0 i0Var, final kotlin.e0 e0Var, final Function1<? super e3, ? extends Modifier> function1, final Function1<? super e3, ? extends Modifier> function2, final Function5<? super Integer, ? super Integer, ? super oo0.a, ? super Composer, ? super Integer, Unit> function5, Composer composer, final int i4, final int i5) {
        int i6;
        oo0.a aVar3;
        int i7;
        oo0.a aVar4;
        oo0.a aVarA;
        int iA;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iA2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iA3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        Iterator it;
        String str2 = str;
        kotlin.i0 i0Var2 = i0Var;
        Composer composerD = composer.D(-1187627634);
        if ((i4 & 6) == 0) {
            i6 = (composerD.changed(str2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            aVar3 = aVar2;
            i6 |= composerD.changed(aVar3) ? 256 : 128;
        } else {
            aVar3 = aVar2;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerD.z(i) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerD.z(i2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= composerD.z(i3) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= composerD.changed(eVar) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= (i4 & 16777216) == 0 ? composerD.changed(i0Var2) : composerD.R(i0Var2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= (i4 & 134217728) == 0 ? composerD.changed(e0Var) : composerD.R(e0Var) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= composerD.R(function1) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (composerD.R(function2) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerD.R(function5) ? 32 : 16;
        }
        int i8 = i7;
        if ((i6 & 306783379) == 306783378 && (i8 & 19) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1187627634, i6, i8, "com.mikepenz.markdown.compose.elements.MarkdownListItem (MarkdownList.kt:104)");
            }
            oo0.a aVar5 = (oo0.a) CollectionsKt.getOrNull(aVar.getChildren(), 1);
            oo0.a aVar6 = (aVar5 == null || !Intrinsics.areEqual(aVar5.getType(), so0.e.e)) ? null : aVar5;
            no0.a type = aVar3.getType();
            int i9 = i6;
            if (Intrinsics.areEqual(type, no0.c.d)) {
                aVarA = oo0.d.a(aVar, no0.e.D);
            } else {
                if (Intrinsics.areEqual(type, no0.c.c)) {
                    aVarA = oo0.d.a(aVar, no0.e.A);
                } else {
                    aVar4 = null;
                }
                Modifier modifierR = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, e0Var.getListItemTop(), 0.0f, e0Var.getListItemBottom(), 5, (Object) null);
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.e eVarJ = iVar.j();
                y1.e.a aVar7 = y1.e.a;
                u2.d0 d0VarB = b3.b(eVarJ, aVar7.l(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                w2.g.a aVar8 = w2.g.y0;
                function0A = aVar8.a();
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
                q3.b(composerA, d0VarB, aVar8.e());
                q3.b(composerA, c0VarI, aVar8.g());
                function2B = aVar8.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, aVar8.f());
                f3 f3Var = f3.a;
                Modifier modifier = (Modifier) function1.invoke(f3Var);
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar7.o(), false);
                iA2 = k1.g.a(composerD, 0);
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier);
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
                q3.b(composerA2, d0VarI, aVar8.e());
                q3.b(composerA2, c0VarI2, aVar8.g());
                function2B2 = aVar8.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar8.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                if (aVar6 != null) {
                    composerD.v(-1636008968);
                    eVar.q().invoke(new MarkdownComponentModel(str2, aVar6, i0Var2, gn0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i3 + 1))})), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1635656746);
                    function5.invoke(Integer.valueOf(i), Integer.valueOf(i2), aVar4, composerD, Integer.valueOf(((i8 << 6) & 7168) | ((i9 >> 9) & 126)));
                    composerD.t();
                }
                composerD.l();
                Modifier modifier2 = (Modifier) function2.invoke(f3Var);
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar7.k(), composerD, 0);
                iA3 = k1.g.a(composerD, 0);
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier2);
                function0A3 = aVar8.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarA, aVar8.e());
                q3.b(composerA3, c0VarI3, aVar8.g());
                function2B3 = aVar8.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                    composerA3.I(Integer.valueOf(iA3));
                    composerA3.e(Integer.valueOf(iA3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar8.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                composerD.v(1146309990);
                it = aVar.getChildren().iterator();
                while (it.hasNext()) {
                    int i10 = i9 >> 9;
                    v((oo0.a) it.next(), str2, i3, eVar, i0Var2, composerD, ((i9 << 3) & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344));
                    str2 = str;
                    i0Var2 = i0Var;
                }
                composerD.t();
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            aVar4 = aVarA;
            Modifier modifierR2 = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, e0Var.getListItemTop(), 0.0f, e0Var.getListItemBottom(), 5, (Object) null);
            androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.e eVarJ2 = iVar2.j();
            y1.e.a aVar9 = y1.e.a;
            u2.d0 d0VarB2 = b3.b(eVarJ2, aVar9.l(), composerD, 0);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierR2);
            w2.g.a aVar10 = w2.g.y0;
            function0A = aVar10.a();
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
            q3.b(composerA, d0VarB2, aVar10.e());
            q3.b(composerA, c0VarI4, aVar10.g());
            function2B = aVar10.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE4, aVar10.f());
            f3 f3Var2 = f3.a;
            Modifier modifier3 = (Modifier) function1.invoke(f3Var2);
            u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar9.o(), false);
            iA2 = k1.g.a(composerD, 0);
            k1.c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier3);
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
            q3.b(composerA2, d0VarI2, aVar10.e());
            q3.b(composerA2, c0VarI5, aVar10.g());
            function2B2 = aVar10.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE5, aVar10.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            if (aVar6 != null) {
                composerD.v(-1636008968);
                eVar.q().invoke(new MarkdownComponentModel(str2, aVar6, i0Var2, gn0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i3 + 1))})), composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1635656746);
                function5.invoke(Integer.valueOf(i), Integer.valueOf(i2), aVar4, composerD, Integer.valueOf(((i8 << 6) & 7168) | ((i9 >> 9) & 126)));
                composerD.t();
            }
            composerD.l();
            Modifier modifier4 = (Modifier) function2.invoke(f3Var2);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar2.k(), aVar9.k(), composerD, 0);
            iA3 = k1.g.a(composerD, 0);
            k1.c0 c0VarI6 = composerD.i();
            Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifier4);
            function0A3 = aVar10.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA2, aVar10.e());
            q3.b(composerA3, c0VarI6, aVar10.g());
            function2B3 = aVar10.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            }
            q3.b(composerA3, modifierE6, aVar10.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            composerD.v(1146309990);
            it = aVar.getChildren().iterator();
            while (it.hasNext()) {
                int i11 = i9 >> 9;
                v((oo0.a) it.next(), str2, i3, eVar, i0Var2, composerD, ((i9 << 3) & 112) | (i11 & 896) | (i11 & 7168) | (i11 & 57344));
                str2 = str;
                i0Var2 = i0Var;
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final oo0.a aVar11 = aVar3;
            d3VarF.a(new Function2() { // from class: gh0.e0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.q(str, aVar, aVar11, i, i2, i3, eVar, i0Var, e0Var, function1, function2, function5, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, oo0.a aVar, oo0.a aVar2, int i, int i2, int i3, fh0.e eVar, kotlin.i0 i0Var, kotlin.e0 e0Var, Function1 function1, Function1 function2, Function5 function5, int i4, int i5, Composer composer, int i6) {
        p(str, aVar, aVar2, i, i2, i3, eVar, i0Var, e0Var, function1, function2, function5, composer, k2.a(i4 | 1), k2.a(i5));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:117:0x021b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0235  */
    /* JADX WARN: Code duplicated, block: B:124:0x024d  */
    /* JADX WARN: Code duplicated, block: B:125:0x026e  */
    /* JADX WARN: Code duplicated, block: B:129:0x028e  */
    /* JADX WARN: Code duplicated, block: B:133:0x029a  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b9  */
    public static final void r(final String str, final oo0.a aVar, int i, Function1<? super e3, ? extends Modifier> function1, Function1<? super e3, ? extends Modifier> function2, final Function5<? super Integer, ? super Integer, ? super oo0.a, ? super Composer, ? super Integer, Unit> function5, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Function1<? super e3, ? extends Modifier> function3;
        int i7;
        int i8;
        Function1<? super e3, ? extends Modifier> function4;
        int i9;
        int i10;
        kotlin.e0 e0Var;
        fh0.e eVar;
        int iA;
        kotlin.i0 i0Var;
        Function0 function0A;
        Composer composerA;
        int i11;
        Function2 function2B;
        oo0.a aVarA;
        int i12;
        int iIntValue;
        int i13;
        int i14;
        final int i15;
        final Function1<? super e3, ? extends Modifier> function6;
        final Function1<? super e3, ? extends Modifier> function7;
        Function1<? super e3, ? extends Modifier> function8;
        Function1<? super e3, ? extends Modifier> function9;
        kotlin.i0 i0Var2;
        String strC;
        Integer intOrNull;
        Object objO;
        Object objO2;
        d3 d3VarF;
        String str2 = str;
        oo0.a aVar2 = aVar;
        Function5<? super Integer, ? super Integer, ? super oo0.a, ? super Composer, ? super Integer, Unit> function10 = function5;
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(aVar2, "node");
        Intrinsics.checkNotNullParameter(function10, "bullet");
        Composer composerD = composer.D(-782284046);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerD.changed(str2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerD.changed(aVar2) ? 32 : 16;
        }
        int i16 = i3 & 4;
        if (i16 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= composerD.z(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        function4 = function2;
                        if (composerD.R(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (composerD.R(function10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((74899 & i4) == 74898 || !composerD.c()) {
                        if (i16 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.b0
                                    public final Object invoke(Object obj) {
                                        return f0.s((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            composerD.t();
                            function3 = (Function1) objO2;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.c0
                                    public final Object invoke(Object obj) {
                                        return f0.t((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            function4 = (Function1) objO;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                        }
                        e0Var = (kotlin.e0) composerD.p(g2.N());
                        eVar = (fh0.e) composerD.p(g2.J());
                        kotlin.i0 i0Var3 = (kotlin.i0) composerD.p(g2.O());
                        Modifier modifierR = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                        u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iA = k1.g.a(composerD, 0);
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                        w2.g.a aVar3 = w2.g.y0;
                        i0Var = i0Var3;
                        function0A = aVar3.a();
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
                        i11 = i4;
                        q3.b(composerA, d0VarA, aVar3.e());
                        q3.b(composerA, c0VarI, aVar3.g());
                        function2B = aVar3.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE, aVar3.f());
                        androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                        aVarA = oo0.d.a(aVar2, no0.c.e);
                        if (aVarA != null || (strC = C0087c.c(aVarA, str2)) == null) {
                            i12 = 0;
                        } else {
                            int length = strC.length();
                            int i17 = 0;
                            while (true) {
                                if (i17 >= length) {
                                    i12 = 0;
                                    break;
                                } else {
                                    if (!Character.isDigit(strC.charAt(i17))) {
                                        i12 = 0;
                                        strC = strC.substring(0, i17);
                                        Intrinsics.checkNotNullExpressionValue(strC, "substring(...)");
                                        break;
                                    }
                                    i17++;
                                }
                            }
                            if (strC != null && (intOrNull = StringsKt.toIntOrNull(strC)) != null) {
                                iIntValue = intOrNull.intValue();
                            }
                            i13 = iIntValue;
                            composerD.v(1054034894);
                            i14 = i12;
                            for (oo0.a aVar4 : aVar2.getChildren()) {
                                composerD.v(1054035845);
                                if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                                    function8 = function4;
                                    function9 = function3;
                                    i0Var2 = i0Var;
                                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                                    i14++;
                                } else {
                                    function8 = function4;
                                    function9 = function3;
                                    i0Var2 = i0Var;
                                }
                                composerD.t();
                                str2 = str;
                                aVar2 = aVar;
                                function10 = function5;
                                i0Var = i0Var2;
                                function3 = function9;
                                function4 = function8;
                            }
                            Function1<? super e3, ? extends Modifier> function11 = function4;
                            Function1<? super e3, ? extends Modifier> function12 = function3;
                            composerD.t();
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            i15 = i5;
                            function6 = function12;
                            function7 = function11;
                        }
                        iIntValue = 1;
                        i13 = iIntValue;
                        composerD.v(1054034894);
                        i14 = i12;
                        while (r16.hasNext()) {
                            composerD.v(1054035845);
                            if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                                function8 = function4;
                                function9 = function3;
                                i0Var2 = i0Var;
                                p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                                i14++;
                            } else {
                                function8 = function4;
                                function9 = function3;
                                i0Var2 = i0Var;
                            }
                            composerD.t();
                            str2 = str;
                            aVar2 = aVar;
                            function10 = function5;
                            i0Var = i0Var2;
                            function3 = function9;
                            function4 = function8;
                        }
                        Function1<? super e3, ? extends Modifier> function13 = function4;
                        Function1<? super e3, ? extends Modifier> function14 = function3;
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        i15 = i5;
                        function6 = function14;
                        function7 = function13;
                    } else {
                        composerD.r();
                        i15 = i5;
                        function6 = function3;
                        function7 = function4;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: gh0.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                function4 = function2;
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerD.R(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var4 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR2 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR2);
                    w2.g.a aVar5 = w2.g.y0;
                    i0Var = i0Var4;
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
                    i11 = i4;
                    q3.b(composerA, d0VarA2, aVar5.e());
                    q3.b(composerA, c0VarI2, aVar5.g());
                    function2B = aVar5.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar5.f());
                    androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function15 = function4;
                    Function1<? super e3, ? extends Modifier> function16 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function16;
                    function7 = function15;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var5 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR3 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierR3);
                    w2.g.a aVar6 = w2.g.y0;
                    i0Var = i0Var5;
                    function0A = aVar6.a();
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
                    i11 = i4;
                    q3.b(composerA, d0VarA3, aVar6.e());
                    q3.b(composerA, c0VarI3, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar6.f());
                    androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function17 = function4;
                    Function1<? super e3, ? extends Modifier> function18 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function18;
                    function7 = function17;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            function3 = function1;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerD.R(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var6 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR4 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierR4);
                    w2.g.a aVar7 = w2.g.y0;
                    i0Var = i0Var6;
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
                    i11 = i4;
                    q3.b(composerA, d0VarA4, aVar7.e());
                    q3.b(composerA, c0VarI4, aVar7.g());
                    function2B = aVar7.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE4, aVar7.f());
                    androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function19 = function4;
                    Function1<? super e3, ? extends Modifier> function110 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function110;
                    function7 = function19;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var7 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR5 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierR5);
                    w2.g.a aVar8 = w2.g.y0;
                    i0Var = i0Var7;
                    function0A = aVar8.a();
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
                    i11 = i4;
                    q3.b(composerA, d0VarA5, aVar8.e());
                    q3.b(composerA, c0VarI5, aVar8.g());
                    function2B = aVar8.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar8.f());
                    androidx.compose.foundation.layout.f0 f0Var5 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function111 = function4;
                    Function1<? super e3, ? extends Modifier> function112 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function112;
                    function7 = function111;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function4 = function2;
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerD.R(function10)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var8 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR6 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierR6);
                w2.g.a aVar9 = w2.g.y0;
                i0Var = i0Var8;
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
                i11 = i4;
                q3.b(composerA, d0VarA6, aVar9.e());
                q3.b(composerA, c0VarI6, aVar9.g());
                function2B = aVar9.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE6, aVar9.f());
                androidx.compose.foundation.layout.f0 f0Var6 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function113 = function4;
                Function1<? super e3, ? extends Modifier> function114 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function114;
                function7 = function113;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var9 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR7 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierR7);
                w2.g.a aVar10 = w2.g.y0;
                i0Var = i0Var9;
                function0A = aVar10.a();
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
                i11 = i4;
                q3.b(composerA, d0VarA7, aVar10.e());
                q3.b(composerA, c0VarI7, aVar10.g());
                function2B = aVar10.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE7, aVar10.f());
                androidx.compose.foundation.layout.f0 f0Var7 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function115 = function4;
                Function1<? super e3, ? extends Modifier> function116 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function116;
                function7 = function115;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (composerD.R(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var10 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR8 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI8 = composerD.i();
                    Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierR8);
                    w2.g.a aVar11 = w2.g.y0;
                    i0Var = i0Var10;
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
                    i11 = i4;
                    q3.b(composerA, d0VarA8, aVar11.e());
                    q3.b(composerA, c0VarI8, aVar11.g());
                    function2B = aVar11.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE8, aVar11.f());
                    androidx.compose.foundation.layout.f0 f0Var8 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function117 = function4;
                    Function1<? super e3, ? extends Modifier> function118 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function118;
                    function7 = function117;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        composerD.t();
                        function3 = (Function1) objO2;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        function4 = (Function1) objO;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (kotlin.e0) composerD.p(g2.N());
                    eVar = (fh0.e) composerD.p(g2.J());
                    kotlin.i0 i0Var11 = (kotlin.i0) composerD.p(g2.O());
                    Modifier modifierR9 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    u2.d0 d0VarA9 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iA = k1.g.a(composerD, 0);
                    k1.c0 c0VarI9 = composerD.i();
                    Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierR9);
                    w2.g.a aVar12 = w2.g.y0;
                    i0Var = i0Var11;
                    function0A = aVar12.a();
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
                    i11 = i4;
                    q3.b(composerA, d0VarA9, aVar12.e());
                    q3.b(composerA, c0VarI9, aVar12.g());
                    function2B = aVar12.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE9, aVar12.f());
                    androidx.compose.foundation.layout.f0 f0Var9 = androidx.compose.foundation.layout.f0.a;
                    aVarA = oo0.d.a(aVar2, no0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    composerD.v(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        composerD.v(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        composerD.t();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super e3, ? extends Modifier> function119 = function4;
                    Function1<? super e3, ? extends Modifier> function1110 = function3;
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    i15 = i5;
                    function6 = function1110;
                    function7 = function119;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function4 = function2;
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerD.R(function10)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var12 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR10 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA10 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI10 = composerD.i();
                Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierR10);
                w2.g.a aVar13 = w2.g.y0;
                i0Var = i0Var12;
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
                i11 = i4;
                q3.b(composerA, d0VarA10, aVar13.e());
                q3.b(composerA, c0VarI10, aVar13.g());
                function2B = aVar13.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE10, aVar13.f());
                androidx.compose.foundation.layout.f0 f0Var10 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function1111 = function4;
                Function1<? super e3, ? extends Modifier> function1112 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function1112;
                function7 = function1111;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var13 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR11 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA11 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI11 = composerD.i();
                Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierR11);
                w2.g.a aVar14 = w2.g.y0;
                i0Var = i0Var13;
                function0A = aVar14.a();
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
                i11 = i4;
                q3.b(composerA, d0VarA11, aVar14.e());
                q3.b(composerA, c0VarI11, aVar14.g());
                function2B = aVar14.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE11, aVar14.f());
                androidx.compose.foundation.layout.f0 f0Var11 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function1113 = function4;
                Function1<? super e3, ? extends Modifier> function1114 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function1114;
                function7 = function1113;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        function3 = function1;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (composerD.R(function10)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var14 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR12 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA12 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI12 = composerD.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierR12);
                w2.g.a aVar15 = w2.g.y0;
                i0Var = i0Var14;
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
                i11 = i4;
                q3.b(composerA, d0VarA12, aVar15.e());
                q3.b(composerA, c0VarI12, aVar15.g());
                function2B = aVar15.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE12, aVar15.f());
                androidx.compose.foundation.layout.f0 f0Var12 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function1115 = function4;
                Function1<? super e3, ? extends Modifier> function1116 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function1116;
                function7 = function1115;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    composerD.t();
                    function3 = (Function1) objO2;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    function4 = (Function1) objO;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (kotlin.e0) composerD.p(g2.N());
                eVar = (fh0.e) composerD.p(g2.J());
                kotlin.i0 i0Var15 = (kotlin.i0) composerD.p(g2.O());
                Modifier modifierR13 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                u2.d0 d0VarA13 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iA = k1.g.a(composerD, 0);
                k1.c0 c0VarI13 = composerD.i();
                Modifier modifierE13 = androidx.compose.ui.c.e(composerD, modifierR13);
                w2.g.a aVar16 = w2.g.y0;
                i0Var = i0Var15;
                function0A = aVar16.a();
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
                i11 = i4;
                q3.b(composerA, d0VarA13, aVar16.e());
                q3.b(composerA, c0VarI13, aVar16.g());
                function2B = aVar16.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE13, aVar16.f());
                androidx.compose.foundation.layout.f0 f0Var13 = androidx.compose.foundation.layout.f0.a;
                aVarA = oo0.d.a(aVar2, no0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                composerD.v(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    composerD.v(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    composerD.t();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super e3, ? extends Modifier> function1117 = function4;
                Function1<? super e3, ? extends Modifier> function1118 = function3;
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                i15 = i5;
                function6 = function1118;
                function7 = function1117;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function4 = function2;
        if ((i3 & 32) != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (composerD.R(function10)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i4 |= i10;
        }
        if ((74899 & i4) == 74898) {
            if (i16 != 0) {
                i5 = 0;
            }
            if (i6 != 0) {
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: gh0.b0
                        public final Object invoke(Object obj) {
                            return f0.s((e3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                composerD.t();
                function3 = (Function1) objO2;
            }
            if (i8 != 0) {
                composerD.v(1849434622);
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: gh0.c0
                        public final Object invoke(Object obj) {
                            return f0.t((e3) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                function4 = (Function1) objO;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
            }
            e0Var = (kotlin.e0) composerD.p(g2.N());
            eVar = (fh0.e) composerD.p(g2.J());
            kotlin.i0 i0Var16 = (kotlin.i0) composerD.p(g2.O());
            Modifier modifierR14 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
            u2.d0 d0VarA14 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI14 = composerD.i();
            Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierR14);
            w2.g.a aVar17 = w2.g.y0;
            i0Var = i0Var16;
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
            i11 = i4;
            q3.b(composerA, d0VarA14, aVar17.e());
            q3.b(composerA, c0VarI14, aVar17.g());
            function2B = aVar17.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE14, aVar17.f());
            androidx.compose.foundation.layout.f0 f0Var14 = androidx.compose.foundation.layout.f0.a;
            aVarA = oo0.d.a(aVar2, no0.c.e);
            if (aVarA != null) {
                i12 = 0;
                iIntValue = 1;
            } else {
                i12 = 0;
                iIntValue = 1;
            }
            i13 = iIntValue;
            composerD.v(1054034894);
            i14 = i12;
            while (r16.hasNext()) {
                composerD.v(1054035845);
                if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                    i14++;
                } else {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                }
                composerD.t();
                str2 = str;
                aVar2 = aVar;
                function10 = function5;
                i0Var = i0Var2;
                function3 = function9;
                function4 = function8;
            }
            Function1<? super e3, ? extends Modifier> function1119 = function4;
            Function1<? super e3, ? extends Modifier> function11110 = function3;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i15 = i5;
            function6 = function11110;
            function7 = function1119;
        } else {
            if (i16 != 0) {
                i5 = 0;
            }
            if (i6 != 0) {
                composerD.v(1849434622);
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: gh0.b0
                        public final Object invoke(Object obj) {
                            return f0.s((e3) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                composerD.t();
                function3 = (Function1) objO2;
            }
            if (i8 != 0) {
                composerD.v(1849434622);
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: gh0.c0
                        public final Object invoke(Object obj) {
                            return f0.t((e3) obj);
                        }
                    };
                    composerD.I(objO);
                }
                composerD.t();
                function4 = (Function1) objO;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
            }
            e0Var = (kotlin.e0) composerD.p(g2.N());
            eVar = (fh0.e) composerD.p(g2.J());
            kotlin.i0 i0Var17 = (kotlin.i0) composerD.p(g2.O());
            Modifier modifierR15 = o2.r(Modifier.a, u3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
            u2.d0 d0VarA15 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iA = k1.g.a(composerD, 0);
            k1.c0 c0VarI15 = composerD.i();
            Modifier modifierE15 = androidx.compose.ui.c.e(composerD, modifierR15);
            w2.g.a aVar18 = w2.g.y0;
            i0Var = i0Var17;
            function0A = aVar18.a();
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
            i11 = i4;
            q3.b(composerA, d0VarA15, aVar18.e());
            q3.b(composerA, c0VarI15, aVar18.g());
            function2B = aVar18.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE15, aVar18.f());
            androidx.compose.foundation.layout.f0 f0Var15 = androidx.compose.foundation.layout.f0.a;
            aVarA = oo0.d.a(aVar2, no0.c.e);
            if (aVarA != null) {
                i12 = 0;
                iIntValue = 1;
            } else {
                i12 = 0;
                iIntValue = 1;
            }
            i13 = iIntValue;
            composerD.v(1054034894);
            i14 = i12;
            while (r16.hasNext()) {
                composerD.v(1054035845);
                if (Intrinsics.areEqual(aVar4.getType(), no0.c.e)) {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, composerD, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                    i14++;
                } else {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                }
                composerD.t();
                str2 = str;
                aVar2 = aVar;
                function10 = function5;
                i0Var = i0Var2;
                function3 = function9;
                function4 = function8;
            }
            Function1<? super e3, ? extends Modifier> function11111 = function4;
            Function1<? super e3, ? extends Modifier> function11112 = function3;
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            i15 = i5;
            function6 = function11112;
            function7 = function11111;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.d0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a s(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a t(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, oo0.a aVar, int i, Function1 function1, Function1 function2, Function5 function5, int i2, int i3, Composer composer, int i4) {
        r(str, aVar, i, function1, function2, function5, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final void v(final oo0.a aVar, final String str, final int i, final fh0.e eVar, final kotlin.i0 i0Var, Composer composer, final int i2) {
        int i3;
        Composer composerD = composer.D(-878038875);
        if ((i2 & 6) == 0) {
            i3 = (composerD.changed(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.z(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerD.changed(eVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? composerD.changed(i0Var) : composerD.R(i0Var) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-878038875, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownNestedListItem (MarkdownList.kt:157)");
            }
            no0.a type = aVar.getType();
            if (Intrinsics.areEqual(type, no0.c.d)) {
                composerD.v(-1305027371);
                eVar.o().invoke(new MarkdownComponentModel(str, aVar, i0Var, gn0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i + 1))})), composerD, 0);
                composerD.t();
            } else if (Intrinsics.areEqual(type, no0.c.c)) {
                composerD.v(-1304674157);
                eVar.r().invoke(new MarkdownComponentModel(str, aVar, i0Var, gn0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i + 1))})), composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1304332599);
                C0084r.a(aVar, eVar, str, false, false, composerD, (i3 & 14) | 3072 | ((i3 >> 6) & 112) | ((i3 << 3) & 896), 16);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.v
                public final Object invoke(Object obj, Object obj2) {
                    return f0.w(aVar, str, i, eVar, i0Var, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(oo0.a aVar, String str, int i, fh0.e eVar, kotlin.i0 i0Var, int i2, Composer composer, int i3) {
        v(aVar, str, i, eVar, i0Var, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x0156  */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x0137  */
    public static final void x(final String str, final oo0.a aVar, z2 z2Var, int i, Function1<? super e3, ? extends Modifier> function1, Function1<? super e3, ? extends Modifier> function2, Composer composer, final int i2, final int i3) {
        int i4;
        z2 ordered;
        int i5;
        int i6;
        Function1<? super e3, ? extends Modifier> function3;
        int i7;
        int i8;
        Function1<? super e3, ? extends Modifier> function4;
        int i9;
        Function1<? super e3, ? extends Modifier> function5;
        int i10;
        z2 z2Var2;
        Function1<? super e3, ? extends Modifier> function6;
        Object objO;
        Function1<? super e3, ? extends Modifier> function7;
        Object objO2;
        final Function1<? super e3, ? extends Modifier> function8;
        final z2 z2Var3;
        final Function1<? super e3, ? extends Modifier> function9;
        final int i11;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(-930130971);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerD.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                ordered = z2Var;
                int i12 = composerD.changed(ordered) ? 256 : 128;
                i4 |= i12;
            } else {
                ordered = z2Var;
            }
            i4 |= i12;
        } else {
            ordered = z2Var;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= composerD.z(i5) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i2 & 24576) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    if ((i2 & 196608) == 0) {
                        function4 = function2;
                        if (composerD.R(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                    if ((74899 & i4) == 74898 || !composerD.c()) {
                        composerD.S();
                        if ((i2 & 1) != 0 || composerD.s()) {
                            if ((i3 & 4) != 0) {
                                ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                                i4 &= -897;
                            }
                            if (i13 != 0) {
                                i5 = 0;
                            }
                            if (i6 != 0) {
                                composerD.v(1849434622);
                                objO2 = composerD.O();
                                if (objO2 == Composer.a.a()) {
                                    objO2 = new Function1() { // from class: gh0.u
                                        public final Object invoke(Object obj) {
                                            return f0.y((e3) obj);
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function5 = (Function1) objO2;
                                composerD.t();
                            } else {
                                function5 = function3;
                            }
                            if (i8 != 0) {
                                composerD.v(1849434622);
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: gh0.w
                                        public final Object invoke(Object obj) {
                                            return f0.z((e3) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                composerD.t();
                                z2Var2 = ordered;
                                function7 = (Function1) objO;
                                i10 = i4;
                                function6 = function5;
                            } else {
                                i10 = i4;
                                z2Var2 = ordered;
                                function6 = function5;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                            }
                            int i14 = (i10 & 14) | 196608 | (i10 & 112);
                            int i15 = i10 >> 3;
                            int i16 = i5;
                            r(str, aVar, i16, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i15 & 57344) | i14 | (i15 & 896) | (i15 & 7168), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function8 = function6;
                            z2Var3 = z2Var2;
                            function9 = function7;
                            i11 = i16;
                        } else {
                            composerD.r();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            i10 = i4;
                            function6 = function3;
                            z2Var2 = ordered;
                        }
                        function7 = function4;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                        }
                        int i17 = (i10 & 14) | 196608 | (i10 & 112);
                        int i18 = i10 >> 3;
                        int i19 = i5;
                        r(str, aVar, i19, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i18 & 57344) | i17 | (i18 & 896) | (i18 & 7168), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function8 = function6;
                        z2Var3 = z2Var2;
                        function9 = function7;
                        i11 = i19;
                    } else {
                        composerD.r();
                        z2Var3 = ordered;
                        i11 = i5;
                        function8 = function3;
                        function9 = function4;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: gh0.x
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                function4 = function2;
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i110 = (i10 & 14) | 196608 | (i10 & 112);
                    int i111 = i10 >> 3;
                    int i112 = i5;
                    r(str, aVar, i112, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i111 & 57344) | i110 | (i111 & 896) | (i111 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i112;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i113 = (i10 & 14) | 196608 | (i10 & 112);
                    int i114 = i10 >> 3;
                    int i115 = i5;
                    r(str, aVar, i115, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i114 & 57344) | i113 | (i114 & 896) | (i114 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i115;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function3 = function1;
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((i2 & 196608) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i116 = (i10 & 14) | 196608 | (i10 & 112);
                    int i117 = i10 >> 3;
                    int i118 = i5;
                    r(str, aVar, i118, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i117 & 57344) | i116 | (i117 & 896) | (i117 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i118;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i119 = (i10 & 14) | 196608 | (i10 & 112);
                    int i1110 = i10 >> 3;
                    int i1111 = i5;
                    r(str, aVar, i1111, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i1110 & 57344) | i119 | (i1110 & 896) | (i1110 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i1111;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i1112 = (i10 & 14) | 196608 | (i10 & 112);
                int i1113 = i10 >> 3;
                int i1114 = i5;
                r(str, aVar, i1114, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i1113 & 57344) | i1112 | (i1113 & 896) | (i1113 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i1114;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i1115 = (i10 & 14) | 196608 | (i10 & 112);
                int i1116 = i10 >> 3;
                int i1117 = i5;
                r(str, aVar, i1117, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i1116 & 57344) | i1115 | (i1116 & 896) | (i1116 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i1117;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i5 = i;
        i6 = i3 & 16;
        if (i6 != 0) {
            if ((i2 & 24576) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((i2 & 196608) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i1118 = (i10 & 14) | 196608 | (i10 & 112);
                    int i1119 = i10 >> 3;
                    int i11110 = i5;
                    r(str, aVar, i11110, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i1119 & 57344) | i1118 | (i1119 & 896) | (i1119 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i11110;
                } else {
                    composerD.S();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            composerD.v(1849434622);
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: gh0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((e3) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                            composerD.t();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            composerD.v(1849434622);
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: gh0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((e3) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            composerD.t();
                            z2Var2 = ordered;
                            function7 = (Function1) objO;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            z2Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i11111 = (i10 & 14) | 196608 | (i10 & 112);
                    int i11112 = i10 >> 3;
                    int i11113 = i5;
                    r(str, aVar, i11113, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i11112 & 57344) | i11111 | (i11112 & 896) | (i11112 & 7168), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function6;
                    z2Var3 = z2Var2;
                    function9 = function7;
                    i11 = i11113;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i11114 = (i10 & 14) | 196608 | (i10 & 112);
                int i11115 = i10 >> 3;
                int i11116 = i5;
                r(str, aVar, i11116, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i11115 & 57344) | i11114 | (i11115 & 896) | (i11115 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i11116;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i11117 = (i10 & 14) | 196608 | (i10 & 112);
                int i11118 = i10 >> 3;
                int i11119 = i5;
                r(str, aVar, i11119, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i11118 & 57344) | i11117 | (i11118 & 896) | (i11118 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i11119;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function3 = function1;
        i8 = i3 & 32;
        if (i8 != 0) {
            if ((i2 & 196608) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((74899 & i4) == 74898) {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i111110 = (i10 & 14) | 196608 | (i10 & 112);
                int i111111 = i10 >> 3;
                int i111112 = i5;
                r(str, aVar, i111112, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i111111 & 57344) | i111110 | (i111111 & 896) | (i111111 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i111112;
            } else {
                composerD.S();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        composerD.v(1849434622);
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: gh0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((e3) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                        composerD.t();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        composerD.v(1849434622);
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: gh0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((e3) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        composerD.t();
                        z2Var2 = ordered;
                        function7 = (Function1) objO;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        z2Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i111113 = (i10 & 14) | 196608 | (i10 & 112);
                int i111114 = i10 >> 3;
                int i111115 = i5;
                r(str, aVar, i111115, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i111114 & 57344) | i111113 | (i111114 & 896) | (i111114 & 7168), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function6;
                z2Var3 = z2Var2;
                function9 = function7;
                i11 = i111115;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        function4 = function2;
        if ((74899 & i4) == 74898) {
            composerD.S();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.u
                            public final Object invoke(Object obj) {
                                return f0.y((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.w
                            public final Object invoke(Object obj) {
                                return f0.z((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    z2Var2 = ordered;
                    function7 = (Function1) objO;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    z2Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            } else {
                if ((i3 & 4) != 0) {
                    ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.u
                            public final Object invoke(Object obj) {
                                return f0.y((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.w
                            public final Object invoke(Object obj) {
                                return f0.z((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    z2Var2 = ordered;
                    function7 = (Function1) objO;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    z2Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
            }
            int i111116 = (i10 & 14) | 196608 | (i10 & 112);
            int i111117 = i10 >> 3;
            int i111118 = i5;
            r(str, aVar, i111118, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i111117 & 57344) | i111116 | (i111117 & 896) | (i111117 & 7168), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function8 = function6;
            z2Var3 = z2Var2;
            function9 = function7;
            i11 = i111118;
        } else {
            composerD.S();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.u
                            public final Object invoke(Object obj) {
                                return f0.y((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.w
                            public final Object invoke(Object obj) {
                                return f0.z((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    z2Var2 = ordered;
                    function7 = (Function1) objO;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    z2Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            } else {
                if ((i3 & 4) != 0) {
                    ordered = ((kotlin.i0) composerD.p(g2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    composerD.v(1849434622);
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: gh0.u
                            public final Object invoke(Object obj) {
                                return f0.y((e3) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                    composerD.t();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    composerD.v(1849434622);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: gh0.w
                            public final Object invoke(Object obj) {
                                return f0.z((e3) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    composerD.t();
                    z2Var2 = ordered;
                    function7 = (Function1) objO;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    z2Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
            }
            int i111119 = (i10 & 14) | 196608 | (i10 & 112);
            int i1111110 = i10 >> 3;
            int i1111111 = i5;
            r(str, aVar, i1111111, function6, function7, s1.v.e(-1726535652, true, new b((kotlin.a) composerD.p(g2.P()), str, i5, z2Var2), composerD, 54), composerD, (i1111110 & 57344) | i111119 | (i1111110 & 896) | (i1111110 & 7168), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function8 = function6;
            z2Var3 = z2Var2;
            function9 = function7;
            i11 = i1111111;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.x
                public final Object invoke(Object obj, Object obj2) {
                    return f0.A(str, aVar, z2Var3, i11, function8, function9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a y(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.a z(e3 e3Var) {
        Intrinsics.checkNotNullParameter(e3Var, "<this>");
        return Modifier.a;
    }
}
