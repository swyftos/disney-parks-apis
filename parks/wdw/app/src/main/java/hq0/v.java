package hq0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.q;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import java.util.Iterator;
import kotlin.C0270w;
import kotlin.Function0;
import kotlin.Function1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.c0;
import kotlin.coroutines.CoroutineContext;
import kotlin.d0;
import kotlin.e0;
import kotlin.g0;
import kotlin.h;
import kotlin.i0;
import kotlin.j0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.n;
import kotlin.n0;
import kotlin.t;
import kotlin.u;
import kotlin.x;
import n1.b3;
import n1.h0;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.x2;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import th0.f;
import z2.g;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009a\u0002\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u00182M\b\u0002\u0010 \u001aG\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u001d2#\b\u0002\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u0018H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u009a\u0002\u0010%\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u00182M\b\u0002\u0010 \u001aG\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u001d2#\b\u0002\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u0018H\u0007¢\u0006\u0004\b%\u0010&\u001a)\u0010'\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)²\u0006\f\u0010\u001f\u001a\u00020$8\nX\u008a\u0084\u0002"}, d2 = {"Lyh0/g0;", "markdownState", "Lyh0/u;", "colors", "Lyh0/i0;", "typography", "Landroidx/compose/ui/e;", "modifier", "Lyh0/e0;", "padding", "Lyh0/v;", "dimens", "Lyh0/l;", "imageTransformer", "Lyh0/q;", "annotator", "Lyh0/x;", "extendedSpans", "Lyh0/c0;", "inlineContent", "Lth0/e;", "components", "Lyh0/n;", "animations", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", ResortConfigurationModel.LOADING_KEY, "Lkotlin/Function3;", "Lyh0/n0$c;", "state", ResortConfigurationModel.SUCCESS_KEY, ResortConfigurationModel.ERROR_KEY, "d", "(Lyh0/g0;Lyh0/u;Lyh0/i0;Landroidx/compose/ui/e;Lyh0/e0;Lyh0/v;Lyh0/l;Lyh0/q;Lyh0/x;Lyh0/c0;Lth0/e;Lyh0/n;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "Lyh0/n0;", "e", "(Lyh0/n0;Lyh0/u;Lyh0/i0;Landroidx/compose/ui/e;Lyh0/e0;Lyh0/v;Lyh0/l;Lyh0/q;Lyh0/x;Lyh0/c0;Lth0/e;Lyh0/n;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "i", "(Lyh0/n0$c;Lth0/e;Landroidx/compose/ui/e;Ln1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdown.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Markdown.kt\ncom/mikepenz/markdown/compose/MarkdownKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,248:1\n87#2:249\n84#2,9:250\n94#2:291\n79#3,6:259\n86#3,3:274\n89#3,2:283\n93#3:290\n347#4,9:265\n356#4:285\n357#4,2:288\n4206#5,6:277\n1869#6,2:286\n85#7:292\n*S KotlinDebug\n*F\n+ 1 Markdown.kt\ncom/mikepenz/markdown/compose/MarkdownKt\n*L\n243#1:249\n243#1:250,9\n243#1:291\n243#1:259,6\n243#1:274,3\n243#1:283,2\n243#1:290\n243#1:265,9\n243#1:285\n243#1:288,2\n243#1:277,6\n244#1:286,2\n149#1:292\n*E\n"})
public final class v {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<androidx.compose.ui.e, m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e a;

        a(androidx.compose.ui.e eVar) {
            this.a = eVar;
        }

        public final void a(androidx.compose.ui.e eVar, m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-166159701, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:142)");
            }
            q.b(this.a, mVar, 0);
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
    static final class b implements Function3<androidx.compose.ui.e, m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e a;

        b(androidx.compose.ui.e eVar) {
            this.a = eVar;
        }

        public final void a(androidx.compose.ui.e eVar, m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1557401975, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:146)");
            }
            q.b(this.a, mVar, 0);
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
    static final class c implements Function3<androidx.compose.ui.e, m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e a;

        c(androidx.compose.ui.e eVar) {
            this.a = eVar;
        }

        public final void a(androidx.compose.ui.e eVar, m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1499195748, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:202)");
            }
            q.b(this.a, mVar, 0);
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
    static final class d implements Function3<androidx.compose.ui.e, m, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.e a;

        d(androidx.compose.ui.e eVar) {
            this.a = eVar;
        }

        public final void a(androidx.compose.ui.e eVar, m mVar, int i) {
            Intrinsics.checkNotNullParameter(eVar, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-2097604248, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:206)");
            }
            q.b(this.a, mVar, 0);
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
        final /* synthetic */ n0 a;
        final /* synthetic */ Function3<androidx.compose.ui.e, m, Integer, Unit> b;
        final /* synthetic */ androidx.compose.ui.e c;
        final /* synthetic */ Function3<androidx.compose.ui.e, m, Integer, Unit> d;
        final /* synthetic */ Function5<n0.Success, th0.e, androidx.compose.ui.e, m, Integer, Unit> e;
        final /* synthetic */ th0.e f;

        /* JADX WARN: Multi-variable type inference failed */
        e(n0 n0Var, Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3, androidx.compose.ui.e eVar, Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function4, Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function5, th0.e eVar2) {
            this.a = n0Var;
            this.b = function3;
            this.c = eVar;
            this.d = function4;
            this.e = function5;
            this.f = eVar2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(m mVar, int i) throws NoWhenBranchMatchedException {
            if ((i & 3) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-312968381, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:221)");
            }
            n0 n0Var = this.a;
            if (n0Var instanceof n0.Error) {
                mVar.s(-114901166);
                this.b.invoke(this.c, mVar, 0);
                mVar.q();
            } else if (n0Var instanceof n0.Loading) {
                mVar.s(-114899628);
                this.d.invoke(this.c, mVar, 0);
                mVar.q();
            } else {
                if (!(n0Var instanceof n0.Success)) {
                    mVar.s(-114902894);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-114898006);
                this.e.invoke(n0Var, this.f, this.c, mVar, 0);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0139  */
    /* JADX WARN: Code duplicated, block: B:102:0x013e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x0147  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:121:0x016e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:134:0x018e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0192  */
    /* JADX WARN: Code duplicated, block: B:137:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0200  */
    /* JADX WARN: Code duplicated, block: B:172:0x0209  */
    /* JADX WARN: Code duplicated, block: B:181:0x023b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0249  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:214:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:217:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:218:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:221:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:222:0x031b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0321  */
    /* JADX WARN: Code duplicated, block: B:228:0x032f  */
    /* JADX WARN: Code duplicated, block: B:231:0x033d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0348  */
    /* JADX WARN: Code duplicated, block: B:235:0x034d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0359  */
    /* JADX WARN: Code duplicated, block: B:239:0x035f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0397  */
    /* JADX WARN: Code duplicated, block: B:243:0x039f  */
    /* JADX WARN: Code duplicated, block: B:245:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:246:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:248:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:251:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:252:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:255:0x040c  */
    /* JADX WARN: Code duplicated, block: B:258:0x044a  */
    /* JADX WARN: Code duplicated, block: B:262:0x0460  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:87:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x011a  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void d(@NotNull final g0 g0Var, @NotNull final u uVar, @NotNull final i0 i0Var, @Nullable androidx.compose.ui.e eVar, @Nullable e0 e0Var, @Nullable kotlin.v vVar, @Nullable l lVar, @Nullable kotlin.q qVar, @Nullable x xVar, @Nullable c0 c0Var, @Nullable th0.e eVar2, @Nullable n nVar, @Nullable Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3, @Nullable Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function5, @Nullable Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function4, @Nullable m mVar, final int i, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.e eVarF;
        int i18;
        int i19;
        int i20;
        int i21;
        e0 e0VarA;
        m mVar2;
        int i22;
        c0 c0VarA;
        th0.e eVarD;
        int i23;
        Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3E;
        Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function5A;
        kotlin.q qVar2;
        x xVar2;
        n nVar2;
        c0 c0Var2;
        e0 e0Var2;
        int i24;
        Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function6;
        kotlin.v vVar2;
        l lVar2;
        int i25;
        androidx.compose.ui.e eVar4;
        Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3E2;
        final androidx.compose.ui.e eVar5;
        final e0 e0Var3;
        final kotlin.v vVar3;
        final l lVar3;
        final kotlin.q qVar3;
        final x xVar3;
        final c0 c0Var3;
        final th0.e eVar6;
        final n nVar3;
        final Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function7;
        final Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function8;
        final Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function9;
        w3 w3VarC;
        boolean zP;
        int i26;
        boolean zP2;
        int i27;
        boolean zP3;
        int i28;
        boolean zP4;
        int i29;
        boolean zP5;
        int i30;
        boolean zP6;
        kotlin.v vVarA = vVar;
        l j0Var = lVar;
        kotlin.q qVarB = qVar;
        x xVarA = xVar;
        n nVarB = nVar;
        Intrinsics.checkNotNullParameter(g0Var, "markdownState");
        Intrinsics.checkNotNullParameter(uVar, "colors");
        Intrinsics.checkNotNullParameter(i0Var, "typography");
        m mVarA = mVar.A(-1544006766);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (mVarA.changed(g0Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i31 = 16;
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= mVarA.changed(uVar) ? 32 : 16;
        }
        int i32 = i3 & 4;
        int i33 = Gestures.TYPE_LONG_PRESS;
        if (i32 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? mVarA.changed(i0Var) : mVarA.P(i0Var) ? 256 : 128;
        }
        int i34 = i3 & 8;
        if (i34 == 0) {
            if ((i & 3072) == 0) {
                eVar3 = eVar;
                i4 |= mVarA.changed(eVar3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i3 & 16) != 0) {
                    i30 = 8192;
                } else {
                    if ((32768 & i) == 0) {
                        zP6 = mVarA.changed(e0Var);
                    } else {
                        zP6 = mVarA.P(e0Var);
                    }
                    if (zP6) {
                        i30 = 16384;
                    } else {
                        i30 = 8192;
                    }
                }
                i4 |= i30;
            }
            if ((196608 & i) == 0) {
                if ((i3 & 32) != 0) {
                    i29 = 65536;
                } else {
                    if ((262144 & i) == 0) {
                        zP5 = mVarA.changed(vVarA);
                    } else {
                        zP5 = mVarA.P(vVarA);
                    }
                    if (zP5) {
                        i29 = 131072;
                    } else {
                        i29 = 65536;
                    }
                }
                i4 |= i29;
            }
            if ((1572864 & i) == 0) {
                if ((i3 & 64) != 0) {
                    i28 = 524288;
                } else {
                    if ((2097152 & i) == 0) {
                        zP4 = mVarA.changed(j0Var);
                    } else {
                        zP4 = mVarA.P(j0Var);
                    }
                    if (zP4) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                }
                i4 |= i28;
            }
            if ((12582912 & i) == 0) {
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    i27 = 4194304;
                } else {
                    if ((16777216 & i) == 0) {
                        zP3 = mVarA.changed(qVarB);
                    } else {
                        zP3 = mVarA.P(qVarB);
                    }
                    if (zP3) {
                        i27 = 8388608;
                    } else {
                        i27 = 4194304;
                    }
                }
                i4 |= i27;
            }
            if ((100663296 & i) == 0) {
                if ((i3 & 256) != 0) {
                    i26 = 33554432;
                } else {
                    if ((134217728 & i) == 0) {
                        zP2 = mVarA.changed(xVarA);
                    } else {
                        zP2 = mVarA.P(xVarA);
                    }
                    if (zP2) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                }
                i4 |= i26;
            }
            if ((805306368 & i) != 0) {
                i4 |= ((i3 & 512) == 0 || !mVarA.changed(c0Var)) ? 268435456 : 536870912;
            }
            i5 = i4;
            if ((i2 & 6) == 0) {
                i6 = i2 | (((i3 & 1024) == 0 || !mVarA.changed(eVar2)) ? 2 : 4);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                if ((i3 & 2048) == 0) {
                    if ((i2 & 64) == 0) {
                        zP = mVarA.changed(nVarB);
                    } else {
                        zP = mVarA.P(nVarB);
                    }
                    if (zP) {
                        i31 = 32;
                    }
                }
                i6 |= i31;
            }
            i7 = i6;
            i8 = i3 & 4096;
            if (i8 != 0) {
                i10 = i7 | 384;
            } else {
                i9 = i7;
                if ((i2 & 384) != 0) {
                    if (mVarA.P(function3)) {
                        i33 = 256;
                    }
                    i9 |= i33;
                }
                i10 = i9;
            }
            i11 = i3 & 8192;
            if (i11 != 0) {
                i13 = i10 | 3072;
            } else {
                i12 = i10;
                if ((i2 & 3072) == 0) {
                    i13 = i12 | (mVarA.P(function5) ? 2048 : 1024);
                } else {
                    i13 = i12;
                }
            }
            i14 = i3 & 16384;
            if (i14 != 0) {
                i16 = i13 | 24576;
            } else {
                i15 = i13;
                if ((i2 & 24576) != 0) {
                    i15 |= mVarA.P(function4) ? 16384 : 8192;
                }
                i16 = i15;
            }
            if ((i5 & 306783379) != 306783378 && (i16 & 9363) == 9362 && mVarA.b()) {
                mVarA.n();
                vVar3 = vVarA;
                eVar5 = eVar3;
                nVar3 = nVarB;
                qVar3 = qVarB;
                c0Var3 = c0Var;
                eVar6 = eVar2;
                function7 = function3;
                function8 = function5;
                function9 = function4;
                xVar3 = xVarA;
                lVar3 = j0Var;
                e0Var3 = e0Var;
            } else {
                mVarA.Q();
                i17 = i16;
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i34 != 0) {
                        eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    } else {
                        eVarF = eVar3;
                    }
                    if ((i3 & 16) != 0) {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i21 = i17;
                        i5 &= -57345;
                        e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                    } else {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i21 = i17;
                        e0VarA = e0Var;
                    }
                    if ((i3 & 32) != 0) {
                        vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                        mVar2 = mVarA;
                        i5 &= -458753;
                    } else {
                        mVar2 = mVarA;
                    }
                    if ((i3 & 64) != 0) {
                        j0Var = new j0();
                        i5 &= -3670017;
                    }
                    if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                        qVarB = t.b(null, null, 3, null);
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        i22 = 0;
                        xVarA = Function0.a(null, mVar2, 0, 1);
                        i5 &= -234881025;
                    } else {
                        i22 = 0;
                    }
                    if ((i3 & 512) != 0) {
                        c0VarA = d0.a(null, mVar2, i22, r13);
                        i5 &= -1879048193;
                    } else {
                        c0VarA = c0Var;
                    }
                    if ((i3 & 1024) != 0) {
                        eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                        i23 = i21 & (-15);
                    } else {
                        eVarD = eVar2;
                        i23 = i21;
                    }
                    if ((i3 & 2048) != 0) {
                        nVarB = Function1.b(null, mVar2, 0, r13);
                        i23 &= -113;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-166159701, (boolean) r13, new a(eVarF), mVar2, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i20 != 0) {
                        function5A = hq0.a.a.a();
                    } else {
                        function5A = function5;
                    }
                    if (i18 != 0) {
                        androidx.compose.ui.e eVar7 = eVarF;
                        function3E = function3E;
                        qVar2 = qVarB;
                        xVar2 = xVarA;
                        c0Var2 = c0VarA;
                        e0Var2 = e0VarA;
                        i24 = i5;
                        function6 = function5A;
                        vVar2 = vVarA;
                        i25 = i23;
                        function3E2 = v1.v.e(1557401975, (boolean) r13, new b(eVarF), mVar2, 54);
                        nVar2 = nVarB;
                        lVar2 = j0Var;
                        eVar4 = eVar7;
                    } else {
                        androidx.compose.ui.e eVar8 = eVarF;
                        qVar2 = qVarB;
                        xVar2 = xVarA;
                        nVar2 = nVarB;
                        c0Var2 = c0VarA;
                        e0Var2 = e0VarA;
                        i24 = i5;
                        function6 = function5A;
                        vVar2 = vVarA;
                        lVar2 = j0Var;
                        i25 = i23;
                        eVar4 = eVar8;
                        function3E2 = function4;
                    }
                } else {
                    mVarA.n();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        i5 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        i5 &= -1879048193;
                    }
                    int i35 = (i3 & 1024) != 0 ? i17 & (-15) : i17;
                    if ((i3 & 2048) != 0) {
                        i35 &= -113;
                    }
                    c0Var2 = c0Var;
                    eVarD = eVar2;
                    function3E = function3;
                    function6 = function5;
                    function3E2 = function4;
                    i25 = i35;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    i24 = i5;
                    e0Var2 = e0Var;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    eVar4 = eVar3;
                    mVar2 = mVarA;
                }
                mVar2.H();
                if (w.P()) {
                    w.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
                }
                n nVar4 = nVar2;
                Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function10 = function3E;
                m mVar3 = mVar2;
                th0.e eVar9 = eVarD;
                e(f(j4.a(g0Var.a(), (CoroutineContext) null, mVar2, 0, 1)), uVar, i0Var, eVar4, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar9, nVar4, function10, function6, function3E2, mVar3, i24 & 2147483632, i25 & 65534, 0);
                mVarA = mVar3;
                if (w.P()) {
                    w.X();
                }
                eVar5 = eVar4;
                e0Var3 = e0Var2;
                vVar3 = vVar2;
                lVar3 = lVar2;
                qVar3 = qVar2;
                xVar3 = xVar2;
                c0Var3 = c0Var2;
                eVar6 = eVar9;
                nVar3 = nVar4;
                function7 = function10;
                function8 = function6;
                function9 = function3E2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: sh0.s
                    public final Object invoke(Object obj, Object obj2) {
                        return v.g(g0Var, uVar, i0Var, eVar5, e0Var3, vVar3, lVar3, qVar3, xVar3, c0Var3, eVar6, nVar3, function7, function8, function9, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        eVar3 = eVar;
        if ((i & 24576) == 0) {
            if ((i3 & 16) != 0) {
                i30 = 8192;
            } else {
                if ((32768 & i) == 0) {
                    zP6 = mVarA.changed(e0Var);
                } else {
                    zP6 = mVarA.P(e0Var);
                }
                if (zP6) {
                    i30 = 16384;
                } else {
                    i30 = 8192;
                }
            }
            i4 |= i30;
        }
        if ((196608 & i) == 0) {
            if ((i3 & 32) != 0) {
                i29 = 65536;
            } else {
                if ((262144 & i) == 0) {
                    zP5 = mVarA.changed(vVarA);
                } else {
                    zP5 = mVarA.P(vVarA);
                }
                if (zP5) {
                    i29 = 131072;
                } else {
                    i29 = 65536;
                }
            }
            i4 |= i29;
        }
        if ((1572864 & i) == 0) {
            if ((i3 & 64) != 0) {
                i28 = 524288;
            } else {
                if ((2097152 & i) == 0) {
                    zP4 = mVarA.changed(j0Var);
                } else {
                    zP4 = mVarA.P(j0Var);
                }
                if (zP4) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
            }
            i4 |= i28;
        }
        if ((12582912 & i) == 0) {
            if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                i27 = 4194304;
            } else {
                if ((16777216 & i) == 0) {
                    zP3 = mVarA.changed(qVarB);
                } else {
                    zP3 = mVarA.P(qVarB);
                }
                if (zP3) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
            }
            i4 |= i27;
        }
        if ((100663296 & i) == 0) {
            if ((i3 & 256) != 0) {
                i26 = 33554432;
            } else {
                if ((134217728 & i) == 0) {
                    zP2 = mVarA.changed(xVarA);
                } else {
                    zP2 = mVarA.P(xVarA);
                }
                if (zP2) {
                    i26 = 67108864;
                } else {
                    i26 = 33554432;
                }
            }
            i4 |= i26;
        }
        if ((805306368 & i) != 0) {
            i4 |= ((i3 & 512) == 0 || !mVarA.changed(c0Var)) ? 268435456 : 536870912;
        }
        i5 = i4;
        if ((i2 & 6) == 0) {
            i6 = i2 | (((i3 & 1024) == 0 || !mVarA.changed(eVar2)) ? 2 : 4);
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2048) == 0) {
                if ((i2 & 64) == 0) {
                    zP = mVarA.changed(nVarB);
                } else {
                    zP = mVarA.P(nVarB);
                }
                if (zP) {
                    i31 = 32;
                }
            }
            i6 |= i31;
        }
        i7 = i6;
        i8 = i3 & 4096;
        if (i8 != 0) {
            i10 = i7 | 384;
        } else {
            i9 = i7;
            if ((i2 & 384) != 0) {
                if (mVarA.P(function3)) {
                    i33 = 256;
                }
                i9 |= i33;
            }
            i10 = i9;
        }
        i11 = i3 & 8192;
        if (i11 != 0) {
            i13 = i10 | 3072;
        } else {
            i12 = i10;
            if ((i2 & 3072) == 0) {
                i13 = i12 | (mVarA.P(function5) ? 2048 : 1024);
            } else {
                i13 = i12;
            }
        }
        i14 = i3 & 16384;
        if (i14 != 0) {
            i16 = i13 | 24576;
        } else {
            i15 = i13;
            if ((i2 & 24576) != 0) {
                i15 |= mVarA.P(function4) ? 16384 : 8192;
            }
            i16 = i15;
        }
        if ((i5 & 306783379) != 306783378) {
            mVarA.Q();
            i17 = i16;
            if ((i & 1) != 0) {
                if (i34 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                } else {
                    eVarF = eVar3;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar2;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-166159701, (boolean) r13, new a(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = hq0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    androidx.compose.ui.e eVar10 = eVarF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = v1.v.e(1557401975, (boolean) r13, new b(eVarF), mVar2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    eVar4 = eVar10;
                } else {
                    androidx.compose.ui.e eVar11 = eVarF;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    i25 = i23;
                    eVar4 = eVar11;
                    function3E2 = function4;
                }
            } else {
                if (i34 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                } else {
                    eVarF = eVar3;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar2;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-166159701, (boolean) r13, new a(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = hq0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    androidx.compose.ui.e eVar12 = eVarF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = v1.v.e(1557401975, (boolean) r13, new b(eVarF), mVar2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    eVar4 = eVar12;
                } else {
                    androidx.compose.ui.e eVar13 = eVarF;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    i25 = i23;
                    eVar4 = eVar13;
                    function3E2 = function4;
                }
            }
            mVar2.H();
            if (w.P()) {
                w.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
            }
            n nVar5 = nVar2;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function11 = function3E;
            m mVar4 = mVar2;
            th0.e eVar14 = eVarD;
            e(f(j4.a(g0Var.a(), (CoroutineContext) null, mVar2, 0, 1)), uVar, i0Var, eVar4, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar14, nVar5, function11, function6, function3E2, mVar4, i24 & 2147483632, i25 & 65534, 0);
            mVarA = mVar4;
            if (w.P()) {
                w.X();
            }
            eVar5 = eVar4;
            e0Var3 = e0Var2;
            vVar3 = vVar2;
            lVar3 = lVar2;
            qVar3 = qVar2;
            xVar3 = xVar2;
            c0Var3 = c0Var2;
            eVar6 = eVar14;
            nVar3 = nVar5;
            function7 = function11;
            function8 = function6;
            function9 = function3E2;
        } else {
            mVarA.Q();
            i17 = i16;
            if ((i & 1) != 0) {
                if (i34 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                } else {
                    eVarF = eVar3;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar2;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-166159701, (boolean) r13, new a(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = hq0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    androidx.compose.ui.e eVar15 = eVarF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = v1.v.e(1557401975, (boolean) r13, new b(eVarF), mVar2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    eVar4 = eVar15;
                } else {
                    androidx.compose.ui.e eVar16 = eVarF;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    i25 = i23;
                    eVar4 = eVar16;
                    function3E2 = function4;
                }
            } else {
                if (i34 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                } else {
                    eVarF = eVar3;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar2;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-166159701, (boolean) r13, new a(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = hq0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    androidx.compose.ui.e eVar17 = eVarF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = v1.v.e(1557401975, (boolean) r13, new b(eVarF), mVar2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    eVar4 = eVar17;
                } else {
                    androidx.compose.ui.e eVar18 = eVarF;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    i25 = i23;
                    eVar4 = eVar18;
                    function3E2 = function4;
                }
            }
            mVar2.H();
            if (w.P()) {
                w.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
            }
            n nVar6 = nVar2;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function12 = function3E;
            m mVar5 = mVar2;
            th0.e eVar19 = eVarD;
            e(f(j4.a(g0Var.a(), (CoroutineContext) null, mVar2, 0, 1)), uVar, i0Var, eVar4, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar19, nVar6, function12, function6, function3E2, mVar5, i24 & 2147483632, i25 & 65534, 0);
            mVarA = mVar5;
            if (w.P()) {
                w.X();
            }
            eVar5 = eVar4;
            e0Var3 = e0Var2;
            vVar3 = vVar2;
            lVar3 = lVar2;
            qVar3 = qVar2;
            xVar3 = xVar2;
            c0Var3 = c0Var2;
            eVar6 = eVar19;
            nVar3 = nVar6;
            function7 = function12;
            function8 = function6;
            function9 = function3E2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sh0.s
                public final Object invoke(Object obj, Object obj2) {
                    return v.g(g0Var, uVar, i0Var, eVar5, e0Var3, vVar3, lVar3, qVar3, xVar3, c0Var3, eVar6, nVar3, function7, function8, function9, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0139  */
    /* JADX WARN: Code duplicated, block: B:102:0x013e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x0147  */
    /* JADX WARN: Code duplicated, block: B:109:0x014f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:121:0x016e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:134:0x018e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0192  */
    /* JADX WARN: Code duplicated, block: B:137:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0200  */
    /* JADX WARN: Code duplicated, block: B:172:0x0209  */
    /* JADX WARN: Code duplicated, block: B:181:0x023b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0243  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:217:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:221:0x0310  */
    /* JADX WARN: Code duplicated, block: B:224:0x0316  */
    /* JADX WARN: Code duplicated, block: B:227:0x0324  */
    /* JADX WARN: Code duplicated, block: B:230:0x0333  */
    /* JADX WARN: Code duplicated, block: B:233:0x0340  */
    /* JADX WARN: Code duplicated, block: B:234:0x034c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0352  */
    /* JADX WARN: Code duplicated, block: B:238:0x038c  */
    /* JADX WARN: Code duplicated, block: B:241:0x0394  */
    /* JADX WARN: Code duplicated, block: B:242:0x039e  */
    /* JADX WARN: Code duplicated, block: B:244:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:245:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:247:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:248:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:252:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:255:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:262:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:87:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x011a  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void e(@NotNull final n0 n0Var, @NotNull final u uVar, @NotNull final i0 i0Var, @Nullable androidx.compose.ui.e eVar, @Nullable e0 e0Var, @Nullable kotlin.v vVar, @Nullable l lVar, @Nullable kotlin.q qVar, @Nullable x xVar, @Nullable c0 c0Var, @Nullable th0.e eVar2, @Nullable n nVar, @Nullable Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3, @Nullable Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function5, @Nullable Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function4, @Nullable m mVar, final int i, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVarF;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        e0 e0VarA;
        m mVar2;
        c0 c0VarA;
        th0.e eVarD;
        n nVarB;
        Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3E;
        Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function5B;
        Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function6;
        Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function3E2;
        e0 e0Var2;
        int i21;
        int i22;
        Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function7;
        th0.e eVar3;
        final th0.e eVar4;
        final Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function8;
        final kotlin.q qVar2;
        final kotlin.v vVar2;
        final androidx.compose.ui.e eVar5;
        final n nVar2;
        final Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function9;
        final c0 c0Var2;
        final Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function10;
        final x xVar2;
        final l lVar2;
        final e0 e0Var3;
        w3 w3VarC;
        boolean zP;
        int i23;
        boolean zP2;
        int i24;
        boolean zP3;
        int i25;
        boolean zP4;
        int i26;
        boolean zP5;
        int i27;
        boolean zP6;
        kotlin.v vVarA = vVar;
        l j0Var = lVar;
        kotlin.q qVarB = qVar;
        x xVarA = xVar;
        Intrinsics.checkNotNullParameter(n0Var, "state");
        Intrinsics.checkNotNullParameter(uVar, "colors");
        Intrinsics.checkNotNullParameter(i0Var, "typography");
        m mVarA = mVar.A(1321379459);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (mVarA.changed(n0Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i28 = 16;
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= mVarA.changed(uVar) ? 32 : 16;
        }
        int i29 = i3 & 4;
        int i30 = Gestures.TYPE_LONG_PRESS;
        if (i29 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? mVarA.changed(i0Var) : mVarA.P(i0Var) ? 256 : 128;
        }
        int i31 = i3 & 8;
        if (i31 == 0) {
            if ((i & 3072) == 0) {
                eVarF = eVar;
                i4 |= mVarA.changed(eVarF) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i3 & 16) != 0) {
                    i27 = 8192;
                } else {
                    if ((32768 & i) == 0) {
                        zP6 = mVarA.changed(e0Var);
                    } else {
                        zP6 = mVarA.P(e0Var);
                    }
                    if (zP6) {
                        i27 = 16384;
                    } else {
                        i27 = 8192;
                    }
                }
                i4 |= i27;
            }
            if ((196608 & i) == 0) {
                if ((i3 & 32) != 0) {
                    i26 = 65536;
                } else {
                    if ((262144 & i) == 0) {
                        zP5 = mVarA.changed(vVarA);
                    } else {
                        zP5 = mVarA.P(vVarA);
                    }
                    if (zP5) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                }
                i4 |= i26;
            }
            if ((1572864 & i) == 0) {
                if ((i3 & 64) != 0) {
                    i25 = 524288;
                } else {
                    if ((2097152 & i) == 0) {
                        zP4 = mVarA.changed(j0Var);
                    } else {
                        zP4 = mVarA.P(j0Var);
                    }
                    if (zP4) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                }
                i4 |= i25;
            }
            if ((12582912 & i) == 0) {
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    i24 = 4194304;
                } else {
                    if ((16777216 & i) == 0) {
                        zP3 = mVarA.changed(qVarB);
                    } else {
                        zP3 = mVarA.P(qVarB);
                    }
                    if (zP3) {
                        i24 = 8388608;
                    } else {
                        i24 = 4194304;
                    }
                }
                i4 |= i24;
            }
            if ((100663296 & i) == 0) {
                if ((i3 & 256) != 0) {
                    i23 = 33554432;
                } else {
                    if ((134217728 & i) == 0) {
                        zP2 = mVarA.changed(xVarA);
                    } else {
                        zP2 = mVarA.P(xVarA);
                    }
                    if (zP2) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                }
                i4 |= i23;
            }
            if ((805306368 & i) != 0) {
                i4 |= ((i3 & 512) == 0 || !mVarA.changed(c0Var)) ? 268435456 : 536870912;
            }
            i5 = i4;
            if ((i2 & 6) == 0) {
                i6 = i2 | (((i3 & 1024) == 0 || !mVarA.changed(eVar2)) ? 2 : 4);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                if ((i3 & 2048) == 0) {
                    if ((i2 & 64) == 0) {
                        zP = mVarA.changed(nVar);
                    } else {
                        zP = mVarA.P(nVar);
                    }
                    if (zP) {
                        i28 = 32;
                    }
                }
                i6 |= i28;
            }
            i7 = i6;
            i8 = i3 & 4096;
            if (i8 != 0) {
                i10 = i7 | 384;
            } else {
                i9 = i7;
                if ((i2 & 384) != 0) {
                    if (mVarA.P(function3)) {
                        i30 = 256;
                    }
                    i9 |= i30;
                }
                i10 = i9;
            }
            i11 = i3 & 8192;
            if (i11 != 0) {
                i13 = i10 | 3072;
            } else {
                i12 = i10;
                if ((i2 & 3072) == 0) {
                    i13 = i12 | (mVarA.P(function5) ? 2048 : 1024);
                } else {
                    i13 = i12;
                }
            }
            i14 = i3 & 16384;
            if (i14 != 0) {
                i16 = i13 | 24576;
            } else {
                i15 = i13;
                if ((i2 & 24576) != 0) {
                    i15 |= mVarA.P(function4) ? 16384 : 8192;
                }
                i16 = i15;
            }
            if ((i5 & 306783379) != 306783378 && (i16 & 9363) == 9362 && mVarA.b()) {
                mVarA.n();
                vVar2 = vVarA;
                eVar5 = eVarF;
                nVar2 = nVar;
                qVar2 = qVarB;
                c0Var2 = c0Var;
                eVar4 = eVar2;
                function8 = function3;
                function10 = function5;
                function9 = function4;
                xVar2 = xVarA;
                lVar2 = j0Var;
                e0Var3 = e0Var;
            } else {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i31 != 0) {
                        eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                    }
                    if ((i3 & 16) != 0) {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i17 = i16;
                        i5 &= -57345;
                        e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                    } else {
                        i17 = i16;
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        e0VarA = e0Var;
                    }
                    if ((i3 & 32) != 0) {
                        vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                        mVar2 = mVarA;
                        i5 &= -458753;
                    } else {
                        mVar2 = mVarA;
                    }
                    if ((i3 & 64) != 0) {
                        j0Var = new j0();
                        i5 &= -3670017;
                    }
                    if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                        qVarB = t.b(null, null, 3, null);
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        xVarA = Function0.a(null, mVar2, 0, 1);
                        i5 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        c0VarA = d0.a(null, mVar2, 0, 1);
                        i5 &= -1879048193;
                    } else {
                        c0VarA = c0Var;
                    }
                    if ((i3 & 1024) != 0) {
                        eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                        i17 &= -15;
                    } else {
                        eVarD = eVar2;
                    }
                    th0.e eVar6 = eVarD;
                    if ((i3 & 2048) != 0) {
                        nVarB = Function1.b(null, mVar2, 0, 1);
                        i17 &= -113;
                    } else {
                        nVarB = nVar;
                    }
                    if (i19 != 0) {
                        function3E = v1.v.e(-1499195748, true, new c(eVarF), mVar2, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i20 != 0) {
                        function5B = hq0.a.a.b();
                    } else {
                        function5B = function5;
                    }
                    if (i18 != 0) {
                        function6 = function5B;
                        function3E2 = v1.v.e(-2097604248, true, new d(eVarF), mVar2, 54);
                        vVarA = vVarA;
                    } else {
                        function6 = function5B;
                        function3E2 = function4;
                    }
                    e0Var2 = e0VarA;
                    i21 = i5;
                    i22 = i17;
                    function7 = function3E;
                    eVar3 = eVar6;
                } else {
                    mVarA.n();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        i5 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        i5 &= -1879048193;
                    }
                    if ((i3 & 1024) != 0) {
                        i16 &= -15;
                    }
                    if ((i3 & 2048) != 0) {
                        i16 &= -113;
                    }
                    e0Var2 = e0Var;
                    c0VarA = c0Var;
                    function7 = function3;
                    function6 = function5;
                    function3E2 = function4;
                    nVarB = nVar;
                    i22 = i16;
                    mVar2 = mVarA;
                    i21 = i5;
                    eVar3 = eVar2;
                }
                mVar2.H();
                if (w.P()) {
                    w.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
                }
                e0 e0Var4 = e0Var2;
                th0.e eVar7 = eVar3;
                Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function11 = function7;
                Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function12 = function6;
                Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function13 = function3E2;
                h0.d(new x2[]{w2.Q().d(n0Var.getReferenceLinkHandler()), w2.N().d(e0Var2), w2.K().d(vVarA), w2.I().d(uVar), w2.O().d(i0Var), w2.F().d(j0Var), w2.H().d(qVarB), w2.L().d(xVarA), w2.M().d(c0VarA), w2.J().d(eVar3), w2.G().d(nVarB)}, v1.v.e(-312968381, true, new e(n0Var, function13, eVarF, function11, function12, eVar7), mVar2, 54), mVar2, x2.i | 48);
                if (w.P()) {
                    w.X();
                }
                eVar4 = eVar7;
                mVarA = mVar2;
                function8 = function11;
                qVar2 = qVarB;
                vVar2 = vVarA;
                eVar5 = eVarF;
                nVar2 = nVarB;
                function9 = function13;
                c0Var2 = c0VarA;
                function10 = function12;
                xVar2 = xVarA;
                lVar2 = j0Var;
                e0Var3 = e0Var4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: sh0.t
                    public final Object invoke(Object obj, Object obj2) {
                        return v.h(n0Var, uVar, i0Var, eVar5, e0Var3, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar4, nVar2, function8, function10, function9, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        eVarF = eVar;
        if ((i & 24576) == 0) {
            if ((i3 & 16) != 0) {
                i27 = 8192;
            } else {
                if ((32768 & i) == 0) {
                    zP6 = mVarA.changed(e0Var);
                } else {
                    zP6 = mVarA.P(e0Var);
                }
                if (zP6) {
                    i27 = 16384;
                } else {
                    i27 = 8192;
                }
            }
            i4 |= i27;
        }
        if ((196608 & i) == 0) {
            if ((i3 & 32) != 0) {
                i26 = 65536;
            } else {
                if ((262144 & i) == 0) {
                    zP5 = mVarA.changed(vVarA);
                } else {
                    zP5 = mVarA.P(vVarA);
                }
                if (zP5) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
            }
            i4 |= i26;
        }
        if ((1572864 & i) == 0) {
            if ((i3 & 64) != 0) {
                i25 = 524288;
            } else {
                if ((2097152 & i) == 0) {
                    zP4 = mVarA.changed(j0Var);
                } else {
                    zP4 = mVarA.P(j0Var);
                }
                if (zP4) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
            }
            i4 |= i25;
        }
        if ((12582912 & i) == 0) {
            if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                i24 = 4194304;
            } else {
                if ((16777216 & i) == 0) {
                    zP3 = mVarA.changed(qVarB);
                } else {
                    zP3 = mVarA.P(qVarB);
                }
                if (zP3) {
                    i24 = 8388608;
                } else {
                    i24 = 4194304;
                }
            }
            i4 |= i24;
        }
        if ((100663296 & i) == 0) {
            if ((i3 & 256) != 0) {
                i23 = 33554432;
            } else {
                if ((134217728 & i) == 0) {
                    zP2 = mVarA.changed(xVarA);
                } else {
                    zP2 = mVarA.P(xVarA);
                }
                if (zP2) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
            }
            i4 |= i23;
        }
        if ((805306368 & i) != 0) {
            i4 |= ((i3 & 512) == 0 || !mVarA.changed(c0Var)) ? 268435456 : 536870912;
        }
        i5 = i4;
        if ((i2 & 6) == 0) {
            i6 = i2 | (((i3 & 1024) == 0 || !mVarA.changed(eVar2)) ? 2 : 4);
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2048) == 0) {
                if ((i2 & 64) == 0) {
                    zP = mVarA.changed(nVar);
                } else {
                    zP = mVarA.P(nVar);
                }
                if (zP) {
                    i28 = 32;
                }
            }
            i6 |= i28;
        }
        i7 = i6;
        i8 = i3 & 4096;
        if (i8 != 0) {
            i10 = i7 | 384;
        } else {
            i9 = i7;
            if ((i2 & 384) != 0) {
                if (mVarA.P(function3)) {
                    i30 = 256;
                }
                i9 |= i30;
            }
            i10 = i9;
        }
        i11 = i3 & 8192;
        if (i11 != 0) {
            i13 = i10 | 3072;
        } else {
            i12 = i10;
            if ((i2 & 3072) == 0) {
                i13 = i12 | (mVarA.P(function5) ? 2048 : 1024);
            } else {
                i13 = i12;
            }
        }
        i14 = i3 & 16384;
        if (i14 != 0) {
            i16 = i13 | 24576;
        } else {
            i15 = i13;
            if ((i2 & 24576) != 0) {
                i15 |= mVarA.P(function4) ? 16384 : 8192;
            }
            i16 = i15;
        }
        if ((i5 & 306783379) != 306783378) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i31 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar2;
                }
                th0.e eVar8 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1499195748, true, new c(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = hq0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = v1.v.e(-2097604248, true, new d(eVarF), mVar2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar3 = eVar8;
            } else {
                if (i31 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar2;
                }
                th0.e eVar9 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1499195748, true, new c(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = hq0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = v1.v.e(-2097604248, true, new d(eVarF), mVar2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar3 = eVar9;
            }
            mVar2.H();
            if (w.P()) {
                w.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
            }
            e0 e0Var5 = e0Var2;
            th0.e eVar10 = eVar3;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function14 = function7;
            Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function15 = function6;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function16 = function3E2;
            h0.d(new x2[]{w2.Q().d(n0Var.getReferenceLinkHandler()), w2.N().d(e0Var2), w2.K().d(vVarA), w2.I().d(uVar), w2.O().d(i0Var), w2.F().d(j0Var), w2.H().d(qVarB), w2.L().d(xVarA), w2.M().d(c0VarA), w2.J().d(eVar3), w2.G().d(nVarB)}, v1.v.e(-312968381, true, new e(n0Var, function16, eVarF, function14, function15, eVar10), mVar2, 54), mVar2, x2.i | 48);
            if (w.P()) {
                w.X();
            }
            eVar4 = eVar10;
            mVarA = mVar2;
            function8 = function14;
            qVar2 = qVarB;
            vVar2 = vVarA;
            eVar5 = eVarF;
            nVar2 = nVarB;
            function9 = function16;
            c0Var2 = c0VarA;
            function10 = function15;
            xVar2 = xVarA;
            lVar2 = j0Var;
            e0Var3 = e0Var5;
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i31 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar2;
                }
                th0.e eVar11 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1499195748, true, new c(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = hq0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = v1.v.e(-2097604248, true, new d(eVarF), mVar2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar3 = eVar11;
            } else {
                if (i31 != 0) {
                    eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, mVarA, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0270w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 0, 127);
                    mVar2 = mVarA;
                    i5 &= -458753;
                } else {
                    mVar2 = mVarA;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & Gestures.TYPE_LONG_PRESS) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, mVar2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, mVar2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar2;
                }
                th0.e eVar12 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, mVar2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = v1.v.e(-1499195748, true, new c(eVarF), mVar2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = hq0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = v1.v.e(-2097604248, true, new d(eVarF), mVar2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar3 = eVar12;
            }
            mVar2.H();
            if (w.P()) {
                w.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
            }
            e0 e0Var6 = e0Var2;
            th0.e eVar13 = eVar3;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function17 = function7;
            Function5<? super n0.Success, ? super th0.e, ? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function18 = function6;
            Function3<? super androidx.compose.ui.e, ? super m, ? super Integer, Unit> function19 = function3E2;
            h0.d(new x2[]{w2.Q().d(n0Var.getReferenceLinkHandler()), w2.N().d(e0Var2), w2.K().d(vVarA), w2.I().d(uVar), w2.O().d(i0Var), w2.F().d(j0Var), w2.H().d(qVarB), w2.L().d(xVarA), w2.M().d(c0VarA), w2.J().d(eVar3), w2.G().d(nVarB)}, v1.v.e(-312968381, true, new e(n0Var, function19, eVarF, function17, function18, eVar13), mVar2, 54), mVar2, x2.i | 48);
            if (w.P()) {
                w.X();
            }
            eVar4 = eVar13;
            mVarA = mVar2;
            function8 = function17;
            qVar2 = qVarB;
            vVar2 = vVarA;
            eVar5 = eVarF;
            nVar2 = nVarB;
            function9 = function19;
            c0Var2 = c0VarA;
            function10 = function18;
            xVar2 = xVarA;
            lVar2 = j0Var;
            e0Var3 = e0Var6;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sh0.t
                public final Object invoke(Object obj, Object obj2) {
                    return v.h(n0Var, uVar, i0Var, eVar5, e0Var3, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar4, nVar2, function8, function10, function9, i, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final n0 f(v4<? extends n0> v4Var) {
        return (n0) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g0 g0Var, u uVar, i0 i0Var, androidx.compose.ui.e eVar, e0 e0Var, kotlin.v vVar, l lVar, kotlin.q qVar, x xVar, c0 c0Var, th0.e eVar2, n nVar, Function3 function3, Function5 function5, Function3 function4, int i, int i2, int i3, m mVar, int i4) {
        d(g0Var, uVar, i0Var, eVar, e0Var, vVar, lVar, qVar, xVar, c0Var, eVar2, nVar, function3, function5, function4, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(n0 n0Var, u uVar, i0 i0Var, androidx.compose.ui.e eVar, e0 e0Var, kotlin.v vVar, l lVar, kotlin.q qVar, x xVar, c0 c0Var, th0.e eVar2, n nVar, Function3 function3, Function5 function5, Function3 function4, int i, int i2, int i3, m mVar, int i4) {
        e(n0Var, uVar, i0Var, eVar, e0Var, vVar, lVar, qVar, xVar, c0Var, eVar2, nVar, function3, function5, function4, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void i(@NotNull final n0.Success success, @NotNull final th0.e eVar, @Nullable androidx.compose.ui.e eVar2, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(success, "state");
        Intrinsics.checkNotNullParameter(eVar, "components");
        m mVarA = mVar.A(-38298049);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(success) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i3 & 147) == 146 && mVarA.b()) {
            mVarA.n();
        } else {
            if (i4 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (w.P()) {
                w.Y(-38298049, i3, -1, "com.mikepenz.markdown.compose.MarkdownSuccess (Markdown.kt:241)");
            }
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iA = n1.h.a(mVarA, 0);
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar2);
            g.a aVar = g.k0;
            kotlin.jvm.functions.Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(-978381257);
            Iterator it = success.getNode().getChildren().iterator();
            while (it.hasNext()) {
                C0268r.a((hq0.a) it.next(), eVar, success.getContent(), false, success.getLinksLookedUp(), mVarA, i3 & 112, 8);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        }
        final androidx.compose.ui.e eVar3 = eVar2;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sh0.u
                public final Object invoke(Object obj, Object obj2) {
                    return v.j(success, eVar, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n0.Success success, th0.e eVar, androidx.compose.ui.e eVar2, int i, int i2, m mVar, int i3) {
        i(success, eVar, eVar2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
