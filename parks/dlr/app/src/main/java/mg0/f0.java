package mg0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import j3.g3;
import java.util.Iterator;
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
import lg0.MarkdownComponentModel;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002rg0.C0106c;
import ro0.C0103r;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a®\u0001\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2M\u0010\u0013\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aØ\u0001\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2M\u0010\u0013\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001f\u0010 \u001ai\u0010#\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b#\u0010$\u001ai\u0010%\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b%\u0010$\"\u0015\u0010)\u001a\u00020\u0004*\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "content", "Lro0/a;", "node", "", "depth", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Landroidx/compose/ui/e;", "Lkotlin/ExtensionFunctionType;", "markerModifier", "listModifier", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "listNumber", "child", "", "bullet", "r", "(Ljava/lang/String;Lro0/a;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Ln1/m;II)V", "Llg0/e;", "markdownComponents", "Lqg0/i0;", "markdownTypography", "Lqg0/e0;", "padding", "p", "(Ljava/lang/String;Lro0/a;Lro0/a;IIILlg0/e;Lqg0/i0;Lqg0/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Ln1/m;II)V", "nestedChild", "v", "(Lro0/a;Ljava/lang/String;ILlg0/e;Lqg0/i0;Ln1/m;I)V", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "(Ljava/lang/String;Lro0/a;Lj3/g3;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "l", "Llg0/d;", "B", "(Llg0/d;)I", "listDepth", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownList.kt\ncom/mikepenz/markdown/compose/elements/MarkdownListKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,245:1\n1247#2,6:246\n1247#2,6:252\n1247#2,6:437\n1247#2,6:443\n1247#2,6:451\n1247#2,6:457\n75#3:258\n75#3:259\n75#3:260\n75#3:436\n75#3:449\n75#3:450\n75#3:463\n75#3:464\n68#4:261\n87#5:262\n84#5,9:263\n94#5:309\n87#5:389\n84#5,9:390\n94#5:431\n79#6,6:272\n86#6,3:287\n89#6,2:296\n93#6:308\n79#6,6:321\n86#6,3:336\n89#6,2:345\n79#6,6:358\n86#6,3:373\n89#6,2:382\n93#6:387\n79#6,6:399\n86#6,3:414\n89#6,2:423\n93#6:430\n93#6:434\n347#7,9:278\n356#7:298\n357#7,2:306\n347#7,9:327\n356#7:347\n347#7,9:364\n356#7,3:384\n347#7,9:405\n356#7:425\n357#7,2:428\n357#7,2:432\n4206#8,6:290\n4206#8,6:339\n4206#8,6:376\n4206#8,6:417\n648#9,5:299\n1869#10,2:304\n1869#10,2:426\n1#11:310\n99#12:311\n96#12,9:312\n106#12:435\n70#13:348\n67#13,9:349\n77#13:388\n*S KotlinDebug\n*F\n+ 1 MarkdownList.kt\ncom/mikepenz/markdown/compose/elements/MarkdownListKt\n*L\n42#1:246,6\n43#1:252,6\n197#1:437,6\n198#1:443,6\n221#1:451,6\n222#1:457,6\n46#1:258\n47#1:259\n48#1:260\n195#1:436\n200#1:449\n219#1:450\n224#1:463\n225#1:464\n52#1:261\n50#1:262\n50#1:263,9\n50#1:309\n134#1:389\n134#1:390,9\n134#1:431\n50#1:272,6\n50#1:287,3\n50#1:296,2\n50#1:308\n113#1:321,6\n113#1:336,3\n113#1:345,2\n119#1:358,6\n119#1:373,3\n119#1:382,2\n119#1:387\n134#1:399,6\n134#1:414,3\n134#1:423,2\n134#1:430\n113#1:434\n50#1:278,9\n50#1:298\n50#1:306,2\n113#1:327,9\n113#1:347\n119#1:364,9\n119#1:384,3\n134#1:405,9\n134#1:425\n134#1:428,2\n113#1:432,2\n50#1:290,6\n113#1:339,6\n119#1:376,6\n134#1:417,6\n61#1:299,5\n66#1:304,2\n135#1:426,2\n113#1:311\n113#1:312,9\n113#1:435\n119#1:348\n119#1:349,9\n119#1:388\n*E\n"})
public final class f0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function5<Integer, Integer, ro0.a, n1.m, Integer, Unit> {
        final /* synthetic */ p001qg0.a a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ g3 d;
        final /* synthetic */ float e;

        a(p001qg0.a aVar, String str, int i, g3 g3Var, float f) {
            this.a = aVar;
            this.b = str;
            this.c = i;
            this.d = g3Var;
            this.e = f;
        }

        public final void a(int i, int i2, ro0.a aVar, n1.m mVar, int i3) {
            int i4;
            if ((i3 & 6) == 0) {
                i4 = (mVar.w(i) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & 48) == 0) {
                i4 |= mVar.w(i2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i4 |= mVar.changed(aVar) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i4 & 1171) == 1170 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(2129160445, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList.<anonymous> (MarkdownList.kt:226)");
            }
            ng0.d.d(this.a.a(qo0.e.A, aVar != null ? C0106c.c(aVar, this.b) : null, i, i2, this.c), this.d, p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, this.e, 7, (Object) null), 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, mVar, 0, 0, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), (ro0.a) obj3, (n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function5<Integer, Integer, ro0.a, n1.m, Integer, Unit> {
        final /* synthetic */ p001qg0.a a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ g3 d;

        b(p001qg0.a aVar, String str, int i, g3 g3Var) {
            this.a = aVar;
            this.b = str;
            this.c = i;
            this.d = g3Var;
        }

        public final void a(int i, int i2, ro0.a aVar, n1.m mVar, int i3) {
            int i4;
            if ((i3 & 6) == 0) {
                i4 = (mVar.w(i) ? 4 : 2) | i3;
            } else {
                i4 = i3;
            }
            if ((i3 & 48) == 0) {
                i4 |= mVar.w(i2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i4 |= mVar.changed(aVar) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i4 & 1171) == 1170 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(-1726535652, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList.<anonymous> (MarkdownList.kt:201)");
            }
            ng0.d.d(this.a.a(qo0.e.D, aVar != null ? C0106c.c(aVar, this.b) : null, i, i2, this.c), this.d, null, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, null, mVar, 0, 0, 131068);
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), (ro0.a) obj3, (n1.m) obj4, ((Number) obj5).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String str, ro0.a aVar, g3 g3Var, int i, Function1 function1, Function1 function2, int i2, int i3, n1.m mVar, int i4) {
        x(str, aVar, g3Var, i, function1, function2, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final int B(@NotNull MarkdownComponentModel markdownComponentModel) {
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
    public static final void l(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable g3 g3Var, int i, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function1, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function2, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        final g3 bullet;
        int i5;
        int i6;
        Function1<? super f3, ? extends androidx.compose.ui.e> function3;
        int i7;
        int i8;
        Function1<? super f3, ? extends androidx.compose.ui.e> function4;
        int i9;
        int i10;
        Function1<? super f3, ? extends androidx.compose.ui.e> function5;
        g3 g3Var2;
        Object objN;
        Object objN2;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function6;
        n1.m mVar2;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function7;
        final int i11;
        w3 w3VarC;
        int i12;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(-616095724);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                bullet = g3Var;
                if (mVarA.changed(bullet)) {
                    i12 = 256;
                }
                i4 |= i12;
            } else {
                bullet = g3Var;
            }
            i12 = Gestures.TYPE_LONG_PRESS;
            i4 |= i12;
        } else {
            bullet = g3Var;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= mVarA.w(i5) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i2 & 24576) == 0) {
                    function3 = function1;
                    if (mVarA.P(function3)) {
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
                        if (mVarA.P(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i9;
                    }
                    if ((74899 & i4) == 74898 || !mVarA.b()) {
                        mVarA.Q();
                        if ((i2 & 1) != 0 || mVarA.p()) {
                            if ((i3 & 4) != 0) {
                                bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                                i4 &= -897;
                            }
                            if (i13 != 0) {
                                i10 = 0;
                            } else {
                                i10 = i5;
                            }
                            if (i6 != 0) {
                                mVarA.s(1849434622);
                                objN2 = mVarA.N();
                                if (objN2 == n1.m.a.a()) {
                                    objN2 = new Function1() { // from class: mg0.y
                                        public final Object invoke(Object obj) {
                                            return f0.m((f3) obj);
                                        }
                                    };
                                    mVarA.G(objN2);
                                }
                                function5 = (Function1) objN2;
                                mVarA.q();
                            } else {
                                function5 = function3;
                            }
                            if (i8 != 0) {
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: mg0.z
                                        public final Object invoke(Object obj) {
                                            return f0.n((f3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                function4 = (Function1) objN;
                            }
                            g3Var2 = bullet;
                        } else {
                            mVarA.n();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            g3Var2 = bullet;
                            function5 = function3;
                            i4 = i4;
                            i10 = i5;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                        }
                        int i14 = i10;
                        g3 g3Var3 = g3Var2;
                        v1.b bVarE = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i14, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                        int i15 = i4 >> 3;
                        Function1<? super f3, ? extends androidx.compose.ui.e> function8 = function5;
                        Function1<? super f3, ? extends androidx.compose.ui.e> function9 = function4;
                        r(str, aVar, i14, function8, function9, bVarE, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i15 & 896) | (i15 & 7168) | (i15 & 57344), 0);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function6 = function8;
                        mVar2 = mVarA;
                        bullet = g3Var3;
                        function7 = function9;
                        i11 = i14;
                    } else {
                        mVarA.n();
                        i11 = i5;
                        mVar2 = mVarA;
                        function6 = function3;
                        function7 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: mg0.a0
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                function4 = function2;
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i16 = i10;
                    g3 g3Var4 = g3Var2;
                    v1.b bVarE2 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i16, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i17 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function10 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function11 = function4;
                    r(str, aVar, i16, function10, function11, bVarE2, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i17 & 896) | (i17 & 7168) | (i17 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function10;
                    mVar2 = mVarA;
                    bullet = g3Var4;
                    function7 = function11;
                    i11 = i16;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i18 = i10;
                    g3 g3Var5 = g3Var2;
                    v1.b bVarE3 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i18, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i19 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function12 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function13 = function4;
                    r(str, aVar, i18, function12, function13, bVarE3, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i19 & 896) | (i19 & 7168) | (i19 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function12;
                    mVar2 = mVarA;
                    bullet = g3Var5;
                    function7 = function13;
                    i11 = i18;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i110 = i10;
                    g3 g3Var6 = g3Var2;
                    v1.b bVarE4 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i110, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i111 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function14 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function15 = function4;
                    r(str, aVar, i110, function14, function15, bVarE4, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i111 & 896) | (i111 & 7168) | (i111 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function14;
                    mVar2 = mVarA;
                    bullet = g3Var6;
                    function7 = function15;
                    i11 = i110;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i112 = i10;
                    g3 g3Var7 = g3Var2;
                    v1.b bVarE5 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i112, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i113 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function16 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function17 = function4;
                    r(str, aVar, i112, function16, function17, bVarE5, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i113 & 896) | (i113 & 7168) | (i113 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function16;
                    mVar2 = mVarA;
                    bullet = g3Var7;
                    function7 = function17;
                    i11 = i112;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i114 = i10;
                g3 g3Var8 = g3Var2;
                v1.b bVarE6 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i114, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i115 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function18 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function19 = function4;
                r(str, aVar, i114, function18, function19, bVarE6, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i115 & 896) | (i115 & 7168) | (i115 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function18;
                mVar2 = mVarA;
                bullet = g3Var8;
                function7 = function19;
                i11 = i114;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i116 = i10;
                g3 g3Var9 = g3Var2;
                v1.b bVarE7 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i116, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i117 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function110 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function111 = function4;
                r(str, aVar, i116, function110, function111, bVarE7, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i117 & 896) | (i117 & 7168) | (i117 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function110;
                mVar2 = mVarA;
                bullet = g3Var9;
                function7 = function111;
                i11 = i116;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function3)) {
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
                    if (mVarA.P(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i118 = i10;
                    g3 g3Var10 = g3Var2;
                    v1.b bVarE8 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i118, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i119 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function112 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function113 = function4;
                    r(str, aVar, i118, function112, function113, bVarE8, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i119 & 896) | (i119 & 7168) | (i119 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function112;
                    mVar2 = mVarA;
                    bullet = g3Var10;
                    function7 = function113;
                    i11 = i118;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    } else {
                        if ((i3 & 4) != 0) {
                            bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i5;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.y
                                    public final Object invoke(Object obj) {
                                        return f0.m((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.z
                                    public final Object invoke(Object obj) {
                                        return f0.n((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            function4 = (Function1) objN;
                        }
                        g3Var2 = bullet;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                    }
                    int i1110 = i10;
                    g3 g3Var11 = g3Var2;
                    v1.b bVarE9 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i1110, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                    int i1111 = i4 >> 3;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function114 = function5;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function115 = function4;
                    r(str, aVar, i1110, function114, function115, bVarE9, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i1111 & 896) | (i1111 & 7168) | (i1111 & 57344), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function114;
                    mVar2 = mVarA;
                    bullet = g3Var11;
                    function7 = function115;
                    i11 = i1110;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.a0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1112 = i10;
                g3 g3Var12 = g3Var2;
                v1.b bVarE10 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i1112, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i1113 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function116 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function117 = function4;
                r(str, aVar, i1112, function116, function117, bVarE10, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i1113 & 896) | (i1113 & 7168) | (i1113 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function116;
                mVar2 = mVarA;
                bullet = g3Var12;
                function7 = function117;
                i11 = i1112;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1114 = i10;
                g3 g3Var13 = g3Var2;
                v1.b bVarE11 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i1114, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i1115 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function118 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function119 = function4;
                r(str, aVar, i1114, function118, function119, bVarE11, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i1115 & 896) | (i1115 & 7168) | (i1115 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function118;
                mVar2 = mVarA;
                bullet = g3Var13;
                function7 = function119;
                i11 = i1114;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function4)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i9;
            }
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1116 = i10;
                g3 g3Var14 = g3Var2;
                v1.b bVarE12 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i1116, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i1117 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1110 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1111 = function4;
                r(str, aVar, i1116, function1110, function1111, bVarE12, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i1117 & 896) | (i1117 & 7168) | (i1117 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function1110;
                mVar2 = mVarA;
                bullet = g3Var14;
                function7 = function1111;
                i11 = i1116;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                } else {
                    if ((i3 & 4) != 0) {
                        bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i5;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.y
                                public final Object invoke(Object obj) {
                                    return f0.m((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.z
                                public final Object invoke(Object obj) {
                                    return f0.n((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        function4 = (Function1) objN;
                    }
                    g3Var2 = bullet;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
                }
                int i1118 = i10;
                g3 g3Var15 = g3Var2;
                v1.b bVarE13 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i1118, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
                int i1119 = i4 >> 3;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1112 = function5;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1113 = function4;
                r(str, aVar, i1118, function1112, function1113, bVarE13, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i1119 & 896) | (i1119 & 7168) | (i1119 & 57344), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function1112;
                mVar2 = mVarA;
                bullet = g3Var15;
                function7 = function1113;
                i11 = i1118;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.a0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        function4 = function2;
        if ((74899 & i4) == 74898) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.y
                            public final Object invoke(Object obj) {
                                return f0.m((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.z
                            public final Object invoke(Object obj) {
                                return f0.n((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function4 = (Function1) objN;
                }
                g3Var2 = bullet;
            } else {
                if ((i3 & 4) != 0) {
                    bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.y
                            public final Object invoke(Object obj) {
                                return f0.m((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.z
                            public final Object invoke(Object obj) {
                                return f0.n((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function4 = (Function1) objN;
                }
                g3Var2 = bullet;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
            }
            int i11110 = i10;
            g3 g3Var16 = g3Var2;
            v1.b bVarE14 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i11110, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
            int i11111 = i4 >> 3;
            Function1<? super f3, ? extends androidx.compose.ui.e> function1114 = function5;
            Function1<? super f3, ? extends androidx.compose.ui.e> function1115 = function4;
            r(str, aVar, i11110, function1114, function1115, bVarE14, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i11111 & 896) | (i11111 & 7168) | (i11111 & 57344), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function1114;
            mVar2 = mVarA;
            bullet = g3Var16;
            function7 = function1115;
            i11 = i11110;
        } else {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.y
                            public final Object invoke(Object obj) {
                                return f0.m((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.z
                            public final Object invoke(Object obj) {
                                return f0.n((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function4 = (Function1) objN;
                }
                g3Var2 = bullet;
            } else {
                if ((i3 & 4) != 0) {
                    bullet = ((p001qg0.i0) mVarA.l(w2.O())).getBullet();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i10 = 0;
                } else {
                    i10 = i5;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.y
                            public final Object invoke(Object obj) {
                                return f0.m((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.z
                            public final Object invoke(Object obj) {
                                return f0.n((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    function4 = (Function1) objN;
                }
                g3Var2 = bullet;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-616095724, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownBulletList (MarkdownList.kt:222)");
            }
            int i11112 = i10;
            g3 g3Var17 = g3Var2;
            v1.b bVarE15 = v1.v.e(2129160445, true, new a((p001qg0.a) mVarA.l(w2.E()), str, i11112, g3Var2, ((p001qg0.e0) mVarA.l(w2.N())).getListItemBottom()), mVarA, 54);
            int i11113 = i4 >> 3;
            Function1<? super f3, ? extends androidx.compose.ui.e> function1116 = function5;
            Function1<? super f3, ? extends androidx.compose.ui.e> function1117 = function4;
            r(str, aVar, i11112, function1116, function1117, bVarE15, mVarA, (i4 & 14) | 196608 | (i4 & 112) | (i11113 & 896) | (i11113 & 7168) | (i11113 & 57344), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function1116;
            mVar2 = mVarA;
            bullet = g3Var17;
            function7 = function1117;
            i11 = i11112;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.o(str, aVar, bullet, i11, function6, function7, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a m(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a n(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, ro0.a aVar, g3 g3Var, int i, Function1 function1, Function1 function2, int i2, int i3, n1.m mVar, int i4) {
        l(str, aVar, g3Var, i, function1, function2, mVar, b3.a(i2 | 1), i3);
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
    private static final void p(final String str, final ro0.a aVar, ro0.a aVar2, final int i, final int i2, final int i3, final lg0.e eVar, final p001qg0.i0 i0Var, final p001qg0.e0 e0Var, final Function1<? super f3, ? extends androidx.compose.ui.e> function1, final Function1<? super f3, ? extends androidx.compose.ui.e> function2, final Function5<? super Integer, ? super Integer, ? super ro0.a, ? super n1.m, ? super Integer, Unit> function5, n1.m mVar, final int i4, final int i5) {
        int i6;
        ro0.a aVar3;
        int i7;
        ro0.a aVar4;
        ro0.a aVarA;
        int iA;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iA2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        int iA3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        Iterator it;
        String str2 = str;
        p001qg0.i0 i0Var2 = i0Var;
        n1.m mVarA4 = mVar.A(-1187627634);
        if ((i4 & 6) == 0) {
            i6 = (mVarA4.changed(str2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= mVarA4.changed(aVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            aVar3 = aVar2;
            i6 |= mVarA4.changed(aVar3) ? 256 : Gestures.TYPE_LONG_PRESS;
        } else {
            aVar3 = aVar2;
        }
        if ((i4 & 3072) == 0) {
            i6 |= mVarA4.w(i) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i4 & 24576) == 0) {
            i6 |= mVarA4.w(i2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= mVarA4.w(i3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= mVarA4.changed(eVar) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= (i4 & 16777216) == 0 ? mVarA4.changed(i0Var2) : mVarA4.P(i0Var2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= (i4 & 134217728) == 0 ? mVarA4.changed(e0Var) : mVarA4.P(e0Var) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= mVarA4.P(function1) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (mVarA4.P(function2) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= mVarA4.P(function5) ? 32 : 16;
        }
        int i8 = i7;
        if ((i6 & 306783379) == 306783378 && (i8 & 19) == 18 && mVarA4.b()) {
            mVarA4.n();
        } else {
            if (n1.w.P()) {
                n1.w.Y(-1187627634, i6, i8, "com.mikepenz.markdown.compose.elements.MarkdownListItem (MarkdownList.kt:104)");
            }
            ro0.a aVar5 = (ro0.a) CollectionsKt.getOrNull(aVar.getChildren(), 1);
            ro0.a aVar6 = (aVar5 == null || !Intrinsics.areEqual(aVar5.getType(), vo0.e.e)) ? null : aVar5;
            qo0.a type = aVar3.getType();
            int i9 = i6;
            if (Intrinsics.areEqual(type, qo0.c.d)) {
                aVarA = ro0.d.a(aVar, qo0.e.D);
            } else {
                if (Intrinsics.areEqual(type, qo0.c.c)) {
                    aVarA = ro0.d.a(aVar, qo0.e.A);
                } else {
                    aVar4 = null;
                }
                androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, e0Var.getListItemTop(), 0.0f, e0Var.getListItemBottom(), 5, (Object) null);
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
                b2.e.a aVar7 = b2.e.a;
                x2.d0 d0VarB = c3.b(eVarJ, aVar7.l(), mVarA4, 0);
                iA = n1.h.a(mVarA4, 0);
                n1.i0 i0VarF = mVarA4.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVarR);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarB, aVar8.e());
                z4.b(mVarA, i0VarF, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, aVar8.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVar2 = (androidx.compose.ui.e) function1.invoke(g3Var);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar7.o(), false);
                iA2 = n1.h.a(mVarA4, 0);
                n1.i0 i0VarF2 = mVarA4.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, eVar2);
                function0A2 = aVar8.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarI, aVar8.e());
                z4.b(mVarA2, i0VarF2, aVar8.g());
                function2B2 = aVar8.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar8.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                if (aVar6 != null) {
                    mVarA4.s(-1636008968);
                    eVar.q().invoke(new MarkdownComponentModel(str2, aVar6, i0Var2, um0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i3 + 1))})), mVarA4, 0);
                    mVarA4.q();
                } else {
                    mVarA4.s(-1635656746);
                    function5.invoke(Integer.valueOf(i), Integer.valueOf(i2), aVar4, mVarA4, Integer.valueOf(((i8 << 6) & 7168) | ((i9 >> 9) & 126)));
                    mVarA4.q();
                }
                mVarA4.i();
                androidx.compose.ui.e eVar3 = (androidx.compose.ui.e) function2.invoke(g3Var);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar7.k(), mVarA4, 0);
                iA3 = n1.h.a(mVarA4, 0);
                n1.i0 i0VarF3 = mVarA4.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, eVar3);
                function0A3 = aVar8.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarA, aVar8.e());
                z4.b(mVarA3, i0VarF3, aVar8.g());
                function2B3 = aVar8.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA3))) {
                    mVarA3.G(Integer.valueOf(iA3));
                    mVarA3.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA3, eVarE3, aVar8.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                mVarA4.s(1146309990);
                it = aVar.getChildren().iterator();
                while (it.hasNext()) {
                    int i10 = i9 >> 9;
                    v((ro0.a) it.next(), str2, i3, eVar, i0Var2, mVarA4, ((i9 << 3) & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344));
                    str2 = str;
                    i0Var2 = i0Var;
                }
                mVarA4.q();
                mVarA4.i();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            aVar4 = aVarA;
            androidx.compose.ui.e eVarR2 = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, e0Var.getListItemTop(), 0.0f, e0Var.getListItemBottom(), 5, (Object) null);
            androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ2 = jVar2.j();
            b2.e.a aVar9 = b2.e.a;
            x2.d0 d0VarB2 = c3.b(eVarJ2, aVar9.l(), mVarA4, 0);
            iA = n1.h.a(mVarA4, 0);
            n1.i0 i0VarF4 = mVarA4.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVarR2);
            z2.g.a aVar10 = z2.g.k0;
            function0A = aVar10.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarB2, aVar10.e());
            z4.b(mVarA, i0VarF4, aVar10.g());
            function2B = aVar10.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE4, aVar10.f());
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            androidx.compose.ui.e eVar4 = (androidx.compose.ui.e) function1.invoke(g3Var2);
            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar9.o(), false);
            iA2 = n1.h.a(mVarA4, 0);
            n1.i0 i0VarF5 = mVarA4.f();
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVar4);
            function0A2 = aVar10.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarI2, aVar10.e());
            z4.b(mVarA2, i0VarF5, aVar10.g());
            function2B2 = aVar10.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE5, aVar10.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            if (aVar6 != null) {
                mVarA4.s(-1636008968);
                eVar.q().invoke(new MarkdownComponentModel(str2, aVar6, i0Var2, um0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i3 + 1))})), mVarA4, 0);
                mVarA4.q();
            } else {
                mVarA4.s(-1635656746);
                function5.invoke(Integer.valueOf(i), Integer.valueOf(i2), aVar4, mVarA4, Integer.valueOf(((i8 << 6) & 7168) | ((i9 >> 9) & 126)));
                mVarA4.q();
            }
            mVarA4.i();
            androidx.compose.ui.e eVar5 = (androidx.compose.ui.e) function2.invoke(g3Var2);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar2.k(), aVar9.k(), mVarA4, 0);
            iA3 = n1.h.a(mVarA4, 0);
            n1.i0 i0VarF6 = mVarA4.f();
            androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA4, eVar5);
            function0A3 = aVar10.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarA2, aVar10.e());
            z4.b(mVarA3, i0VarF6, aVar10.g());
            function2B3 = aVar10.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iA3));
                mVarA3.c(Integer.valueOf(iA3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iA3));
                mVarA3.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA3, eVarE6, aVar10.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            mVarA4.s(1146309990);
            it = aVar.getChildren().iterator();
            while (it.hasNext()) {
                int i11 = i9 >> 9;
                v((ro0.a) it.next(), str2, i3, eVar, i0Var2, mVarA4, ((i9 << 3) & 112) | (i11 & 896) | (i11 & 7168) | (i11 & 57344));
                str2 = str;
                i0Var2 = i0Var;
            }
            mVarA4.q();
            mVarA4.i();
            mVarA4.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC = mVarA4.C();
        if (w3VarC != null) {
            final ro0.a aVar11 = aVar3;
            w3VarC.a(new Function2() { // from class: mg0.e0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.q(str, aVar, aVar11, i, i2, i3, eVar, i0Var, e0Var, function1, function2, function5, i4, i5, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, ro0.a aVar, ro0.a aVar2, int i, int i2, int i3, lg0.e eVar, p001qg0.i0 i0Var, p001qg0.e0 e0Var, Function1 function1, Function1 function2, Function5 function5, int i4, int i5, n1.m mVar, int i6) {
        p(str, aVar, aVar2, i, i2, i3, eVar, i0Var, e0Var, function1, function2, function5, mVar, b3.a(i4 | 1), b3.a(i5));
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
    public static final void r(@NotNull final String str, @NotNull final ro0.a aVar, int i, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function1, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function2, @NotNull final Function5<? super Integer, ? super Integer, ? super ro0.a, ? super n1.m, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Function1<? super f3, ? extends androidx.compose.ui.e> function3;
        int i7;
        int i8;
        Function1<? super f3, ? extends androidx.compose.ui.e> function4;
        int i9;
        int i10;
        p001qg0.e0 e0Var;
        lg0.e eVar;
        int iA;
        p001qg0.i0 i0Var;
        Function0 function0A;
        n1.m mVarA;
        int i11;
        Function2 function2B;
        ro0.a aVarA;
        int i12;
        int iIntValue;
        int i13;
        int i14;
        final int i15;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function6;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function7;
        Function1<? super f3, ? extends androidx.compose.ui.e> function8;
        Function1<? super f3, ? extends androidx.compose.ui.e> function9;
        p001qg0.i0 i0Var2;
        String strC;
        Integer intOrNull;
        Object objN;
        Object objN2;
        w3 w3VarC;
        String str2 = str;
        ro0.a aVar2 = aVar;
        Function5<? super Integer, ? super Integer, ? super ro0.a, ? super n1.m, ? super Integer, Unit> function10 = function5;
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(aVar2, "node");
        Intrinsics.checkNotNullParameter(function10, "bullet");
        n1.m mVarA2 = mVar.A(-782284046);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (mVarA2.changed(str2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= mVarA2.changed(aVar2) ? 32 : 16;
        }
        int i16 = i3 & 4;
        if (i16 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= mVarA2.w(i5) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    function3 = function1;
                    if (mVarA2.P(function3)) {
                        i7 = 2048;
                    } else {
                        i7 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        function4 = function2;
                        if (mVarA2.P(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 32) != 0) {
                        i4 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (mVarA2.P(function10)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i10;
                    }
                    if ((74899 & i4) == 74898 || !mVarA2.b()) {
                        if (i16 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA2.s(1849434622);
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.b0
                                    public final Object invoke(Object obj) {
                                        return f0.s((f3) obj);
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            mVarA2.q();
                            function3 = (Function1) objN2;
                        }
                        if (i8 != 0) {
                            mVarA2.s(1849434622);
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.c0
                                    public final Object invoke(Object obj) {
                                        return f0.t((f3) obj);
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            mVarA2.q();
                            function4 = (Function1) objN;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                        }
                        e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                        eVar = (lg0.e) mVarA2.l(w2.J());
                        p001qg0.i0 i0Var3 = (p001qg0.i0) mVarA2.l(w2.O());
                        androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iA = n1.h.a(mVarA2, 0);
                        n1.i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarR);
                        z2.g.a aVar3 = z2.g.k0;
                        i0Var = i0Var3;
                        function0A = aVar3.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        i11 = i4;
                        z4.b(mVarA, d0VarA, aVar3.e());
                        z4.b(mVarA, i0VarF, aVar3.g());
                        function2B = aVar3.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar3.f());
                        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                        aVarA = ro0.d.a(aVar2, qo0.c.e);
                        if (aVarA != null || (strC = C0106c.c(aVarA, str2)) == null) {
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
                            mVarA2.s(1054034894);
                            i14 = i12;
                            for (ro0.a aVar4 : aVar2.getChildren()) {
                                mVarA2.s(1054035845);
                                if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                                    function8 = function4;
                                    function9 = function3;
                                    i0Var2 = i0Var;
                                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                                    i14++;
                                } else {
                                    function8 = function4;
                                    function9 = function3;
                                    i0Var2 = i0Var;
                                }
                                mVarA2.q();
                                str2 = str;
                                aVar2 = aVar;
                                function10 = function5;
                                i0Var = i0Var2;
                                function3 = function9;
                                function4 = function8;
                            }
                            Function1<? super f3, ? extends androidx.compose.ui.e> function11 = function4;
                            Function1<? super f3, ? extends androidx.compose.ui.e> function12 = function3;
                            mVarA2.q();
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            i15 = i5;
                            function6 = function12;
                            function7 = function11;
                        }
                        iIntValue = 1;
                        i13 = iIntValue;
                        mVarA2.s(1054034894);
                        i14 = i12;
                        while (r16.hasNext()) {
                            mVarA2.s(1054035845);
                            if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                                function8 = function4;
                                function9 = function3;
                                i0Var2 = i0Var;
                                p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                                i14++;
                            } else {
                                function8 = function4;
                                function9 = function3;
                                i0Var2 = i0Var;
                            }
                            mVarA2.q();
                            str2 = str;
                            aVar2 = aVar;
                            function10 = function5;
                            i0Var = i0Var2;
                            function3 = function9;
                            function4 = function8;
                        }
                        Function1<? super f3, ? extends androidx.compose.ui.e> function13 = function4;
                        Function1<? super f3, ? extends androidx.compose.ui.e> function14 = function3;
                        mVarA2.q();
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        i15 = i5;
                        function6 = function14;
                        function7 = function13;
                    } else {
                        mVarA2.n();
                        i15 = i5;
                        function6 = function3;
                        function7 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: mg0.d0
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                function4 = function2;
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA2.P(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var4 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR2 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarR2);
                    z2.g.a aVar5 = z2.g.k0;
                    i0Var = i0Var4;
                    function0A = aVar5.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA2, aVar5.e());
                    z4.b(mVarA, i0VarF2, aVar5.g());
                    function2B = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar5.f());
                    androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function15 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function16 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function16;
                    function7 = function15;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var5 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR3 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarR3);
                    z2.g.a aVar6 = z2.g.k0;
                    i0Var = i0Var5;
                    function0A = aVar6.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA3, aVar6.e());
                    z4.b(mVarA, i0VarF3, aVar6.g());
                    function2B = aVar6.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar6.f());
                    androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function17 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function18 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function18;
                    function7 = function17;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA2.P(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA2.P(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var6 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR4 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarR4);
                    z2.g.a aVar7 = z2.g.k0;
                    i0Var = i0Var6;
                    function0A = aVar7.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA4, aVar7.e());
                    z4.b(mVarA, i0VarF4, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar7.f());
                    androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function19 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function110 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function110;
                    function7 = function19;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var7 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR5 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarR5);
                    z2.g.a aVar8 = z2.g.k0;
                    i0Var = i0Var7;
                    function0A = aVar8.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA5, aVar8.e());
                    z4.b(mVarA, i0VarF5, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar8.f());
                    androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function111 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function112 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function112;
                    function7 = function111;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function4 = function2;
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA2.P(function10)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var8 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR6 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarR6);
                z2.g.a aVar9 = z2.g.k0;
                i0Var = i0Var8;
                function0A = aVar9.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA6, aVar9.e());
                z4.b(mVarA, i0VarF6, aVar9.g());
                function2B = aVar9.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE6, aVar9.f());
                androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function113 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function114 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function114;
                function7 = function113;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var9 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR7 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarR7);
                z2.g.a aVar10 = z2.g.k0;
                i0Var = i0Var9;
                function0A = aVar10.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA7, aVar10.e());
                z4.b(mVarA, i0VarF7, aVar10.g());
                function2B = aVar10.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE7, aVar10.f());
                androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function115 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function116 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function116;
                function7 = function115;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA2.P(function3)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    function4 = function2;
                    if (mVarA2.P(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i3 & 32) != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (mVarA2.P(function10)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                if ((74899 & i4) == 74898) {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var10 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR8 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF8 = mVarA2.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarR8);
                    z2.g.a aVar11 = z2.g.k0;
                    i0Var = i0Var10;
                    function0A = aVar11.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA8, aVar11.e());
                    z4.b(mVarA, i0VarF8, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE8, aVar11.f());
                    androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function117 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function118 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function118;
                    function7 = function117;
                } else {
                    if (i16 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA2.s(1849434622);
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.b0
                                public final Object invoke(Object obj) {
                                    return f0.s((f3) obj);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        mVarA2.q();
                        function3 = (Function1) objN2;
                    }
                    if (i8 != 0) {
                        mVarA2.s(1849434622);
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.c0
                                public final Object invoke(Object obj) {
                                    return f0.t((f3) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        mVarA2.q();
                        function4 = (Function1) objN;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                    }
                    e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                    eVar = (lg0.e) mVarA2.l(w2.J());
                    p001qg0.i0 i0Var11 = (p001qg0.i0) mVarA2.l(w2.O());
                    androidx.compose.ui.e eVarR9 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                    x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iA = n1.h.a(mVarA2, 0);
                    n1.i0 i0VarF9 = mVarA2.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarR9);
                    z2.g.a aVar12 = z2.g.k0;
                    i0Var = i0Var11;
                    function0A = aVar12.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    i11 = i4;
                    z4.b(mVarA, d0VarA9, aVar12.e());
                    z4.b(mVarA, i0VarF9, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE9, aVar12.f());
                    androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                    aVarA = ro0.d.a(aVar2, qo0.c.e);
                    if (aVarA != null) {
                        i12 = 0;
                        iIntValue = 1;
                    } else {
                        i12 = 0;
                        iIntValue = 1;
                    }
                    i13 = iIntValue;
                    mVarA2.s(1054034894);
                    i14 = i12;
                    while (r16.hasNext()) {
                        mVarA2.s(1054035845);
                        if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                            p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                            i14++;
                        } else {
                            function8 = function4;
                            function9 = function3;
                            i0Var2 = i0Var;
                        }
                        mVarA2.q();
                        str2 = str;
                        aVar2 = aVar;
                        function10 = function5;
                        i0Var = i0Var2;
                        function3 = function9;
                        function4 = function8;
                    }
                    Function1<? super f3, ? extends androidx.compose.ui.e> function119 = function4;
                    Function1<? super f3, ? extends androidx.compose.ui.e> function1110 = function3;
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    i15 = i5;
                    function6 = function1110;
                    function7 = function119;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.d0
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function4 = function2;
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA2.P(function10)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var12 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR10 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF10 = mVarA2.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarR10);
                z2.g.a aVar13 = z2.g.k0;
                i0Var = i0Var12;
                function0A = aVar13.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA10, aVar13.e());
                z4.b(mVarA, i0VarF10, aVar13.g());
                function2B = aVar13.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE10, aVar13.f());
                androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function1111 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1112 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function1112;
                function7 = function1111;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var13 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR11 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF11 = mVarA2.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarR11);
                z2.g.a aVar14 = z2.g.k0;
                i0Var = i0Var13;
                function0A = aVar14.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA11, aVar14.e());
                z4.b(mVarA, i0VarF11, aVar14.g());
                function2B = aVar14.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE11, aVar14.f());
                androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function1113 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1114 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function1114;
                function7 = function1113;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA2.P(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (mVarA2.P(function10)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            if ((74899 & i4) == 74898) {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var14 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR12 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarR12);
                z2.g.a aVar15 = z2.g.k0;
                i0Var = i0Var14;
                function0A = aVar15.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA12, aVar15.e());
                z4.b(mVarA, i0VarF12, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE12, aVar15.f());
                androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function1115 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1116 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function1116;
                function7 = function1115;
            } else {
                if (i16 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA2.s(1849434622);
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.b0
                            public final Object invoke(Object obj) {
                                return f0.s((f3) obj);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    mVarA2.q();
                    function3 = (Function1) objN2;
                }
                if (i8 != 0) {
                    mVarA2.s(1849434622);
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.c0
                            public final Object invoke(Object obj) {
                                return f0.t((f3) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    mVarA2.q();
                    function4 = (Function1) objN;
                }
                if (n1.w.P()) {
                    n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
                }
                e0Var = (p001qg0.e0) mVarA2.l(w2.N());
                eVar = (lg0.e) mVarA2.l(w2.J());
                p001qg0.i0 i0Var15 = (p001qg0.i0) mVarA2.l(w2.O());
                androidx.compose.ui.e eVarR13 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
                x2.d0 d0VarA13 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iA = n1.h.a(mVarA2, 0);
                n1.i0 i0VarF13 = mVarA2.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarR13);
                z2.g.a aVar16 = z2.g.k0;
                i0Var = i0Var15;
                function0A = aVar16.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                i11 = i4;
                z4.b(mVarA, d0VarA13, aVar16.e());
                z4.b(mVarA, i0VarF13, aVar16.g());
                function2B = aVar16.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE13, aVar16.f());
                androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                aVarA = ro0.d.a(aVar2, qo0.c.e);
                if (aVarA != null) {
                    i12 = 0;
                    iIntValue = 1;
                } else {
                    i12 = 0;
                    iIntValue = 1;
                }
                i13 = iIntValue;
                mVarA2.s(1054034894);
                i14 = i12;
                while (r16.hasNext()) {
                    mVarA2.s(1054035845);
                    if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                        p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                        i14++;
                    } else {
                        function8 = function4;
                        function9 = function3;
                        i0Var2 = i0Var;
                    }
                    mVarA2.q();
                    str2 = str;
                    aVar2 = aVar;
                    function10 = function5;
                    i0Var = i0Var2;
                    function3 = function9;
                    function4 = function8;
                }
                Function1<? super f3, ? extends androidx.compose.ui.e> function1117 = function4;
                Function1<? super f3, ? extends androidx.compose.ui.e> function1118 = function3;
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                i15 = i5;
                function6 = function1118;
                function7 = function1117;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function4 = function2;
        if ((i3 & 32) != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (mVarA2.P(function10)) {
                i10 = 131072;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i10;
        }
        if ((74899 & i4) == 74898) {
            if (i16 != 0) {
                i5 = 0;
            }
            if (i6 != 0) {
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: mg0.b0
                        public final Object invoke(Object obj) {
                            return f0.s((f3) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                function3 = (Function1) objN2;
            }
            if (i8 != 0) {
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: mg0.c0
                        public final Object invoke(Object obj) {
                            return f0.t((f3) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                function4 = (Function1) objN;
            }
            if (n1.w.P()) {
                n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
            }
            e0Var = (p001qg0.e0) mVarA2.l(w2.N());
            eVar = (lg0.e) mVarA2.l(w2.J());
            p001qg0.i0 i0Var16 = (p001qg0.i0) mVarA2.l(w2.O());
            androidx.compose.ui.e eVarR14 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
            x2.d0 d0VarA14 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF14 = mVarA2.f();
            androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarR14);
            z2.g.a aVar17 = z2.g.k0;
            i0Var = i0Var16;
            function0A = aVar17.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            i11 = i4;
            z4.b(mVarA, d0VarA14, aVar17.e());
            z4.b(mVarA, i0VarF14, aVar17.g());
            function2B = aVar17.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE14, aVar17.f());
            androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
            aVarA = ro0.d.a(aVar2, qo0.c.e);
            if (aVarA != null) {
                i12 = 0;
                iIntValue = 1;
            } else {
                i12 = 0;
                iIntValue = 1;
            }
            i13 = iIntValue;
            mVarA2.s(1054034894);
            i14 = i12;
            while (r16.hasNext()) {
                mVarA2.s(1054035845);
                if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                    i14++;
                } else {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                }
                mVarA2.q();
                str2 = str;
                aVar2 = aVar;
                function10 = function5;
                i0Var = i0Var2;
                function3 = function9;
                function4 = function8;
            }
            Function1<? super f3, ? extends androidx.compose.ui.e> function1119 = function4;
            Function1<? super f3, ? extends androidx.compose.ui.e> function11110 = function3;
            mVarA2.q();
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            i15 = i5;
            function6 = function11110;
            function7 = function1119;
        } else {
            if (i16 != 0) {
                i5 = 0;
            }
            if (i6 != 0) {
                mVarA2.s(1849434622);
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: mg0.b0
                        public final Object invoke(Object obj) {
                            return f0.s((f3) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                mVarA2.q();
                function3 = (Function1) objN2;
            }
            if (i8 != 0) {
                mVarA2.s(1849434622);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: mg0.c0
                        public final Object invoke(Object obj) {
                            return f0.t((f3) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVarA2.q();
                function4 = (Function1) objN;
            }
            if (n1.w.P()) {
                n1.w.Y(-782284046, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownListItems (MarkdownList.kt:44)");
            }
            e0Var = (p001qg0.e0) mVarA2.l(w2.N());
            eVar = (lg0.e) mVarA2.l(w2.J());
            p001qg0.i0 i0Var17 = (p001qg0.i0) mVarA2.l(w2.O());
            androidx.compose.ui.e eVarR15 = p2.r(androidx.compose.ui.e.a, x3.h.h(e0Var.getListIndent() * i5), e0Var.getList(), 0.0f, e0Var.getList(), 4, (Object) null);
            x2.d0 d0VarA15 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iA = n1.h.a(mVarA2, 0);
            n1.i0 i0VarF15 = mVarA2.f();
            androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarR15);
            z2.g.a aVar18 = z2.g.k0;
            i0Var = i0Var17;
            function0A = aVar18.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            i11 = i4;
            z4.b(mVarA, d0VarA15, aVar18.e());
            z4.b(mVarA, i0VarF15, aVar18.g());
            function2B = aVar18.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE15, aVar18.f());
            androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
            aVarA = ro0.d.a(aVar2, qo0.c.e);
            if (aVarA != null) {
                i12 = 0;
                iIntValue = 1;
            } else {
                i12 = 0;
                iIntValue = 1;
            }
            i13 = iIntValue;
            mVarA2.s(1054034894);
            i14 = i12;
            while (r16.hasNext()) {
                mVarA2.s(1054035845);
                if (Intrinsics.areEqual(aVar4.getType(), qo0.c.e)) {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                    p(str2, aVar4, aVar2, i14, i13, i5, eVar, i0Var2, e0Var, function9, function8, function10, mVarA2, ((i11 << 18) & 1879048192) | (i11 & 14) | ((i11 << 3) & 896) | ((i11 << 9) & 458752), (i11 >> 12) & 126);
                    i14++;
                } else {
                    function8 = function4;
                    function9 = function3;
                    i0Var2 = i0Var;
                }
                mVarA2.q();
                str2 = str;
                aVar2 = aVar;
                function10 = function5;
                i0Var = i0Var2;
                function3 = function9;
                function4 = function8;
            }
            Function1<? super f3, ? extends androidx.compose.ui.e> function11111 = function4;
            Function1<? super f3, ? extends androidx.compose.ui.e> function11112 = function3;
            mVarA2.q();
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            i15 = i5;
            function6 = function11112;
            function7 = function11111;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.d0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.u(str, aVar, i15, function6, function7, function5, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a s(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a t(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, ro0.a aVar, int i, Function1 function1, Function1 function2, Function5 function5, int i2, int i3, n1.m mVar, int i4) {
        r(str, aVar, i, function1, function2, function5, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final void v(final ro0.a aVar, final String str, final int i, final lg0.e eVar, final p001qg0.i0 i0Var, n1.m mVar, final int i2) {
        int i3;
        n1.m mVarA = mVar.A(-878038875);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.changed(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= mVarA.w(i) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i2 & 3072) == 0) {
            i3 |= mVarA.changed(eVar) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? mVarA.changed(i0Var) : mVarA.P(i0Var) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && mVarA.b()) {
            mVarA.n();
        } else {
            if (n1.w.P()) {
                n1.w.Y(-878038875, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownNestedListItem (MarkdownList.kt:157)");
            }
            qo0.a type = aVar.getType();
            if (Intrinsics.areEqual(type, qo0.c.d)) {
                mVarA.s(-1305027371);
                eVar.o().invoke(new MarkdownComponentModel(str, aVar, i0Var, um0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i + 1))})), mVarA, 0);
                mVarA.q();
            } else if (Intrinsics.areEqual(type, qo0.c.c)) {
                mVarA.s(-1304674157);
                eVar.r().invoke(new MarkdownComponentModel(str, aVar, i0Var, um0.a.b(new Pair[]{TuplesKt.to("markdown_list_depth", Integer.valueOf(i + 1))})), mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1304332599);
                C0103r.a(aVar, eVar, str, false, false, mVarA, (i3 & 14) | 3072 | ((i3 >> 6) & 112) | ((i3 << 3) & 896), 16);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.v
                public final Object invoke(Object obj, Object obj2) {
                    return f0.w(aVar, str, i, eVar, i0Var, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(ro0.a aVar, String str, int i, lg0.e eVar, p001qg0.i0 i0Var, int i2, n1.m mVar, int i3) {
        v(aVar, str, i, eVar, i0Var, mVar, b3.a(i2 | 1));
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
    public static final void x(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable g3 g3Var, int i, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function1, @Nullable Function1<? super f3, ? extends androidx.compose.ui.e> function2, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        g3 ordered;
        int i5;
        int i6;
        Function1<? super f3, ? extends androidx.compose.ui.e> function3;
        int i7;
        int i8;
        Function1<? super f3, ? extends androidx.compose.ui.e> function4;
        int i9;
        Function1<? super f3, ? extends androidx.compose.ui.e> function5;
        int i10;
        g3 g3Var2;
        Function1<? super f3, ? extends androidx.compose.ui.e> function6;
        Object objN;
        Function1<? super f3, ? extends androidx.compose.ui.e> function7;
        Object objN2;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function8;
        final g3 g3Var3;
        final Function1<? super f3, ? extends androidx.compose.ui.e> function9;
        final int i11;
        w3 w3VarC;
        int i12;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(-930130971);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                ordered = g3Var;
                if (mVarA.changed(ordered)) {
                    i12 = 256;
                }
                i4 |= i12;
            } else {
                ordered = g3Var;
            }
            i12 = Gestures.TYPE_LONG_PRESS;
            i4 |= i12;
        } else {
            ordered = g3Var;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= mVarA.w(i5) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i2 & 24576) == 0) {
                    function3 = function1;
                    if (mVarA.P(function3)) {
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
                        if (mVarA.P(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i9;
                    }
                    if ((74899 & i4) == 74898 || !mVarA.b()) {
                        mVarA.Q();
                        if ((i2 & 1) != 0 || mVarA.p()) {
                            if ((i3 & 4) != 0) {
                                ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                                i4 &= -897;
                            }
                            if (i13 != 0) {
                                i5 = 0;
                            }
                            if (i6 != 0) {
                                mVarA.s(1849434622);
                                objN2 = mVarA.N();
                                if (objN2 == n1.m.a.a()) {
                                    objN2 = new Function1() { // from class: mg0.u
                                        public final Object invoke(Object obj) {
                                            return f0.y((f3) obj);
                                        }
                                    };
                                    mVarA.G(objN2);
                                }
                                function5 = (Function1) objN2;
                                mVarA.q();
                            } else {
                                function5 = function3;
                            }
                            if (i8 != 0) {
                                mVarA.s(1849434622);
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: mg0.w
                                        public final Object invoke(Object obj) {
                                            return f0.z((f3) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                mVarA.q();
                                g3Var2 = ordered;
                                function7 = (Function1) objN;
                                i10 = i4;
                                function6 = function5;
                            } else {
                                i10 = i4;
                                g3Var2 = ordered;
                                function6 = function5;
                            }
                            mVarA.H();
                            if (n1.w.P()) {
                                n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                            }
                            int i14 = (i10 & 14) | 196608 | (i10 & 112);
                            int i15 = i10 >> 3;
                            int i16 = i5;
                            r(str, aVar, i16, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i15 & 57344) | i14 | (i15 & 896) | (i15 & 7168), 0);
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function8 = function6;
                            g3Var3 = g3Var2;
                            function9 = function7;
                            i11 = i16;
                        } else {
                            mVarA.n();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            i10 = i4;
                            function6 = function3;
                            g3Var2 = ordered;
                        }
                        function7 = function4;
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                        }
                        int i17 = (i10 & 14) | 196608 | (i10 & 112);
                        int i18 = i10 >> 3;
                        int i19 = i5;
                        r(str, aVar, i19, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i18 & 57344) | i17 | (i18 & 896) | (i18 & 7168), 0);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function6;
                        g3Var3 = g3Var2;
                        function9 = function7;
                        i11 = i19;
                    } else {
                        mVarA.n();
                        g3Var3 = ordered;
                        i11 = i5;
                        function8 = function3;
                        function9 = function4;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: mg0.x
                            public final Object invoke(Object obj, Object obj2) {
                                return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 196608;
                function4 = function2;
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i110 = (i10 & 14) | 196608 | (i10 & 112);
                    int i111 = i10 >> 3;
                    int i112 = i5;
                    r(str, aVar, i112, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i111 & 57344) | i110 | (i111 & 896) | (i111 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i112;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i113 = (i10 & 14) | 196608 | (i10 & 112);
                    int i114 = i10 >> 3;
                    int i115 = i5;
                    r(str, aVar, i115, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i114 & 57344) | i113 | (i114 & 896) | (i114 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i115;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i116 = (i10 & 14) | 196608 | (i10 & 112);
                    int i117 = i10 >> 3;
                    int i118 = i5;
                    r(str, aVar, i118, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i117 & 57344) | i116 | (i117 & 896) | (i117 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i118;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i119 = (i10 & 14) | 196608 | (i10 & 112);
                    int i1110 = i10 >> 3;
                    int i1111 = i5;
                    r(str, aVar, i1111, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i1110 & 57344) | i119 | (i1110 & 896) | (i1110 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i1111;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i1112 = (i10 & 14) | 196608 | (i10 & 112);
                int i1113 = i10 >> 3;
                int i1114 = i5;
                r(str, aVar, i1114, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i1113 & 57344) | i1112 | (i1113 & 896) | (i1113 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i1114;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i1115 = (i10 & 14) | 196608 | (i10 & 112);
                int i1116 = i10 >> 3;
                int i1117 = i5;
                r(str, aVar, i1117, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i1116 & 57344) | i1115 | (i1116 & 896) | (i1116 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i1117;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function3)) {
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
                    if (mVarA.P(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i9;
                }
                if ((74899 & i4) == 74898) {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i1118 = (i10 & 14) | 196608 | (i10 & 112);
                    int i1119 = i10 >> 3;
                    int i11110 = i5;
                    r(str, aVar, i11110, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i1119 & 57344) | i1118 | (i1119 & 896) | (i1119 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i11110;
                } else {
                    mVarA.Q();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    } else {
                        if ((i3 & 4) != 0) {
                            ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                            i4 &= -897;
                        }
                        if (i13 != 0) {
                            i5 = 0;
                        }
                        if (i6 != 0) {
                            mVarA.s(1849434622);
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function1() { // from class: mg0.u
                                    public final Object invoke(Object obj) {
                                        return f0.y((f3) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function5 = (Function1) objN2;
                            mVarA.q();
                        } else {
                            function5 = function3;
                        }
                        if (i8 != 0) {
                            mVarA.s(1849434622);
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: mg0.w
                                    public final Object invoke(Object obj) {
                                        return f0.z((f3) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            mVarA.q();
                            g3Var2 = ordered;
                            function7 = (Function1) objN;
                            i10 = i4;
                            function6 = function5;
                        } else {
                            i10 = i4;
                            g3Var2 = ordered;
                            function6 = function5;
                            function7 = function4;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                    }
                    int i11111 = (i10 & 14) | 196608 | (i10 & 112);
                    int i11112 = i10 >> 3;
                    int i11113 = i5;
                    r(str, aVar, i11113, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i11112 & 57344) | i11111 | (i11112 & 896) | (i11112 & 7168), 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function6;
                    g3Var3 = g3Var2;
                    function9 = function7;
                    i11 = i11113;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.x
                        public final Object invoke(Object obj, Object obj2) {
                            return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 196608;
            function4 = function2;
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i11114 = (i10 & 14) | 196608 | (i10 & 112);
                int i11115 = i10 >> 3;
                int i11116 = i5;
                r(str, aVar, i11116, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i11115 & 57344) | i11114 | (i11115 & 896) | (i11115 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i11116;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i11117 = (i10 & 14) | 196608 | (i10 & 112);
                int i11118 = i10 >> 3;
                int i11119 = i5;
                r(str, aVar, i11119, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i11118 & 57344) | i11117 | (i11118 & 896) | (i11118 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i11119;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function4)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i9;
            }
            if ((74899 & i4) == 74898) {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i111110 = (i10 & 14) | 196608 | (i10 & 112);
                int i111111 = i10 >> 3;
                int i111112 = i5;
                r(str, aVar, i111112, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i111111 & 57344) | i111110 | (i111111 & 896) | (i111111 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i111112;
            } else {
                mVarA.Q();
                if ((i2 & 1) != 0) {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                        i4 &= -897;
                    }
                    if (i13 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        mVarA.s(1849434622);
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: mg0.u
                                public final Object invoke(Object obj) {
                                    return f0.y((f3) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function5 = (Function1) objN2;
                        mVarA.q();
                    } else {
                        function5 = function3;
                    }
                    if (i8 != 0) {
                        mVarA.s(1849434622);
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: mg0.w
                                public final Object invoke(Object obj) {
                                    return f0.z((f3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        mVarA.q();
                        g3Var2 = ordered;
                        function7 = (Function1) objN;
                        i10 = i4;
                        function6 = function5;
                    } else {
                        i10 = i4;
                        g3Var2 = ordered;
                        function6 = function5;
                        function7 = function4;
                    }
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
                }
                int i111113 = (i10 & 14) | 196608 | (i10 & 112);
                int i111114 = i10 >> 3;
                int i111115 = i5;
                r(str, aVar, i111115, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i111114 & 57344) | i111113 | (i111114 & 896) | (i111114 & 7168), 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function6;
                g3Var3 = g3Var2;
                function9 = function7;
                i11 = i111115;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 196608;
        function4 = function2;
        if ((74899 & i4) == 74898) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.u
                            public final Object invoke(Object obj) {
                                return f0.y((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.w
                            public final Object invoke(Object obj) {
                                return f0.z((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    g3Var2 = ordered;
                    function7 = (Function1) objN;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    g3Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            } else {
                if ((i3 & 4) != 0) {
                    ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.u
                            public final Object invoke(Object obj) {
                                return f0.y((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.w
                            public final Object invoke(Object obj) {
                                return f0.z((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    g3Var2 = ordered;
                    function7 = (Function1) objN;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    g3Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
            }
            int i111116 = (i10 & 14) | 196608 | (i10 & 112);
            int i111117 = i10 >> 3;
            int i111118 = i5;
            r(str, aVar, i111118, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i111117 & 57344) | i111116 | (i111117 & 896) | (i111117 & 7168), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            function8 = function6;
            g3Var3 = g3Var2;
            function9 = function7;
            i11 = i111118;
        } else {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.u
                            public final Object invoke(Object obj) {
                                return f0.y((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.w
                            public final Object invoke(Object obj) {
                                return f0.z((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    g3Var2 = ordered;
                    function7 = (Function1) objN;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    g3Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            } else {
                if ((i3 & 4) != 0) {
                    ordered = ((p001qg0.i0) mVarA.l(w2.O())).getOrdered();
                    i4 &= -897;
                }
                if (i13 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    mVarA.s(1849434622);
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: mg0.u
                            public final Object invoke(Object obj) {
                                return f0.y((f3) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function5 = (Function1) objN2;
                    mVarA.q();
                } else {
                    function5 = function3;
                }
                if (i8 != 0) {
                    mVarA.s(1849434622);
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: mg0.w
                            public final Object invoke(Object obj) {
                                return f0.z((f3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    mVarA.q();
                    g3Var2 = ordered;
                    function7 = (Function1) objN;
                    i10 = i4;
                    function6 = function5;
                } else {
                    i10 = i4;
                    g3Var2 = ordered;
                    function6 = function5;
                    function7 = function4;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-930130971, i10, -1, "com.mikepenz.markdown.compose.elements.MarkdownOrderedList (MarkdownList.kt:198)");
            }
            int i111119 = (i10 & 14) | 196608 | (i10 & 112);
            int i1111110 = i10 >> 3;
            int i1111111 = i5;
            r(str, aVar, i1111111, function6, function7, v1.v.e(-1726535652, true, new b((p001qg0.a) mVarA.l(w2.P()), str, i5, g3Var2), mVarA, 54), mVarA, (i1111110 & 57344) | i111119 | (i1111110 & 896) | (i1111110 & 7168), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            function8 = function6;
            g3Var3 = g3Var2;
            function9 = function7;
            i11 = i1111111;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.x
                public final Object invoke(Object obj, Object obj2) {
                    return f0.A(str, aVar, g3Var3, i11, function8, function9, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a y(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e.a z(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        return androidx.compose.ui.e.a;
    }
}
