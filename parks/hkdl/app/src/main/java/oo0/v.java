package oo0;

import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import fh0.f;
import java.util.Iterator;
import k1.b0;
import k1.d3;
import k1.g;
import k1.h2;
import k1.k2;
import k1.n3;
import k1.q3;
import kotlin.C0086w;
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
import kotlin.q;
import kotlin.t;
import kotlin.u;
import kotlin.x;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009a\u0002\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u00182M\b\u0002\u0010 \u001aG\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u001d2#\b\u0002\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u0018H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u009a\u0002\u0010%\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u00182M\b\u0002\u0010 \u001aG\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u001d2#\b\u0002\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u001b0\u0018H\u0007¢\u0006\u0004\b%\u0010&\u001a)\u0010'\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)²\u0006\f\u0010\u001f\u001a\u00020$8\nX\u008a\u0084\u0002"}, d2 = {"Lkh0/g0;", "markdownState", "Lkh0/u;", "colors", "Lkh0/i0;", "typography", "Landroidx/compose/ui/Modifier;", "modifier", "Lkh0/e0;", "padding", "Lkh0/v;", "dimens", "Lkh0/l;", "imageTransformer", "Lkh0/q;", "annotator", "Lkh0/x;", "extendedSpans", "Lkh0/c0;", "inlineContent", "Lfh0/e;", "components", "Lkh0/n;", "animations", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", MMEConstants.EMPTY, "loading", "Lkotlin/Function3;", "Lkh0/n0$c;", "state", "success", "error", "d", "(Lkh0/g0;Lkh0/u;Lkh0/i0;Landroidx/compose/ui/Modifier;Lkh0/e0;Lkh0/v;Lkh0/l;Lkh0/q;Lkh0/x;Lkh0/c0;Lfh0/e;Lkh0/n;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Lkh0/n0;", "e", "(Lkh0/n0;Lkh0/u;Lkh0/i0;Landroidx/compose/ui/Modifier;Lkh0/e0;Lkh0/v;Lkh0/l;Lkh0/q;Lkh0/x;Lkh0/c0;Lfh0/e;Lkh0/n;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "i", "(Lkh0/n0$c;Lfh0/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdown.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Markdown.kt\ncom/mikepenz/markdown/compose/MarkdownKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,248:1\n87#2:249\n84#2,9:250\n94#2:291\n79#3,6:259\n86#3,3:274\n89#3,2:283\n93#3:290\n347#4,9:265\n356#4:285\n357#4,2:288\n4206#5,6:277\n1869#6,2:286\n85#7:292\n*S KotlinDebug\n*F\n+ 1 Markdown.kt\ncom/mikepenz/markdown/compose/MarkdownKt\n*L\n243#1:249\n243#1:250,9\n243#1:291\n243#1:259,6\n243#1:274,3\n243#1:283,2\n243#1:290\n243#1:265,9\n243#1:285\n243#1:288,2\n243#1:277,6\n244#1:286,2\n149#1:292\n*E\n"})
public final class v {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements Function3<Modifier, Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;

        a(Modifier modifier) {
            this.a = modifier;
        }

        public final void a(Modifier modifier, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(modifier, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-166159701, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:142)");
            }
            p.b(this.a, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements Function3<Modifier, Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;

        b(Modifier modifier) {
            this.a = modifier;
        }

        public final void a(Modifier modifier, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(modifier, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1557401975, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:146)");
            }
            p.b(this.a, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class c implements Function3<Modifier, Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;

        c(Modifier modifier) {
            this.a = modifier;
        }

        public final void a(Modifier modifier, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(modifier, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1499195748, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:202)");
            }
            p.b(this.a, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class d implements Function3<Modifier, Composer, Integer, Unit> {
        final /* synthetic */ Modifier a;

        d(Modifier modifier) {
            this.a = modifier;
        }

        public final void a(Modifier modifier, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(modifier, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2097604248, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:206)");
            }
            p.b(this.a, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class e implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ n0 a;
        final /* synthetic */ Function3<Modifier, Composer, Integer, Unit> b;
        final /* synthetic */ Modifier c;
        final /* synthetic */ Function3<Modifier, Composer, Integer, Unit> d;
        final /* synthetic */ Function5<n0.Success, fh0.e, Modifier, Composer, Integer, Unit> e;
        final /* synthetic */ fh0.e f;

        /* JADX WARN: Multi-variable type inference failed */
        e(n0 n0Var, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function4, Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function5, fh0.e eVar) {
            this.a = n0Var;
            this.b = function3;
            this.c = modifier;
            this.d = function4;
            this.e = function5;
            this.f = eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(Composer composer, int i) throws NoWhenBranchMatchedException {
            if ((i & 3) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-312968381, i, -1, "com.mikepenz.markdown.compose.Markdown.<anonymous> (Markdown.kt:221)");
            }
            n0 n0Var = this.a;
            if (n0Var instanceof n0.Error) {
                composer.v(-114901166);
                this.b.invoke(this.c, composer, 0);
                composer.t();
            } else if (n0Var instanceof n0.Loading) {
                composer.v(-114899628);
                this.d.invoke(this.c, composer, 0);
                composer.t();
            } else {
                if (!(n0Var instanceof n0.Success)) {
                    composer.v(-114902894);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(-114898006);
                this.e.invoke(n0Var, this.f, this.c, composer, 0);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x0189  */
    /* JADX WARN: Code duplicated, block: B:134:0x018d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0191  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01af  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01be  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01df  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:169:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:172:0x0208  */
    /* JADX WARN: Code duplicated, block: B:181:0x023a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0248  */
    /* JADX WARN: Code duplicated, block: B:212:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:214:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:217:0x02be  */
    /* JADX WARN: Code duplicated, block: B:218:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:221:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:222:0x031a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0320  */
    /* JADX WARN: Code duplicated, block: B:228:0x032e  */
    /* JADX WARN: Code duplicated, block: B:231:0x033c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0347  */
    /* JADX WARN: Code duplicated, block: B:235:0x034c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0358  */
    /* JADX WARN: Code duplicated, block: B:239:0x035e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0396  */
    /* JADX WARN: Code duplicated, block: B:243:0x039e  */
    /* JADX WARN: Code duplicated, block: B:245:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:246:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:248:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:251:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:255:0x040b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0449  */
    /* JADX WARN: Code duplicated, block: B:262:0x045f  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:81:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x012f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0133  */
    public static final void d(final g0 g0Var, final u uVar, final i0 i0Var, Modifier modifier, e0 e0Var, kotlin.v vVar, l lVar, q qVar, x xVar, c0 c0Var, fh0.e eVar, n nVar, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function5, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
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
        Modifier modifierF;
        int i18;
        int i19;
        int i20;
        int i21;
        e0 e0VarA;
        Composer composer2;
        int i22;
        c0 c0VarA;
        fh0.e eVarD;
        int i23;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3E;
        Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function5A;
        q qVar2;
        x xVar2;
        n nVar2;
        c0 c0Var2;
        e0 e0Var2;
        int i24;
        Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function6;
        kotlin.v vVar2;
        l lVar2;
        int i25;
        Modifier modifier3;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3E2;
        final Modifier modifier4;
        final e0 e0Var3;
        final kotlin.v vVar3;
        final l lVar3;
        final q qVar3;
        final x xVar3;
        final c0 c0Var3;
        final fh0.e eVar2;
        final n nVar3;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function7;
        final Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function8;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function9;
        d3 d3VarF;
        boolean zR;
        int i26;
        boolean zR2;
        int i27;
        boolean zR3;
        int i28;
        boolean zR4;
        int i29;
        boolean zR5;
        int i30;
        boolean zR6;
        kotlin.v vVarA = vVar;
        l j0Var = lVar;
        q qVarB = qVar;
        x xVarA = xVar;
        n nVarB = nVar;
        Intrinsics.checkNotNullParameter(g0Var, "markdownState");
        Intrinsics.checkNotNullParameter(uVar, "colors");
        Intrinsics.checkNotNullParameter(i0Var, "typography");
        Composer composerD = composer.D(-1544006766);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerD.changed(g0Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i31 = 16;
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerD.changed(uVar) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? composerD.changed(i0Var) : composerD.R(i0Var) ? 256 : 128;
        }
        int i32 = i3 & 8;
        if (i32 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i4 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i3 & 16) != 0) {
                    i30 = 8192;
                } else {
                    if ((32768 & i) == 0) {
                        zR6 = composerD.changed(e0Var);
                    } else {
                        zR6 = composerD.R(e0Var);
                    }
                    if (zR6) {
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
                        zR5 = composerD.changed(vVarA);
                    } else {
                        zR5 = composerD.R(vVarA);
                    }
                    if (zR5) {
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
                        zR4 = composerD.changed(j0Var);
                    } else {
                        zR4 = composerD.R(j0Var);
                    }
                    if (zR4) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                }
                i4 |= i28;
            }
            if ((12582912 & i) == 0) {
                if ((i3 & 128) != 0) {
                    i27 = 4194304;
                } else {
                    if ((16777216 & i) == 0) {
                        zR3 = composerD.changed(qVarB);
                    } else {
                        zR3 = composerD.R(qVarB);
                    }
                    if (zR3) {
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
                        zR2 = composerD.changed(xVarA);
                    } else {
                        zR2 = composerD.R(xVarA);
                    }
                    if (zR2) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                }
                i4 |= i26;
            }
            if ((805306368 & i) != 0) {
                i4 |= ((i3 & 512) == 0 || !composerD.changed(c0Var)) ? 268435456 : 536870912;
            }
            i5 = i4;
            if ((i2 & 6) == 0) {
                i6 = i2 | (((i3 & 1024) == 0 || !composerD.changed(eVar)) ? 2 : 4);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                if ((i3 & 2048) == 0) {
                    if ((i2 & 64) == 0) {
                        zR = composerD.changed(nVarB);
                    } else {
                        zR = composerD.R(nVarB);
                    }
                    if (zR) {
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
                    i9 |= composerD.R(function3) ? 256 : 128;
                }
                i10 = i9;
            }
            i11 = i3 & 8192;
            if (i11 != 0) {
                i13 = i10 | 3072;
            } else {
                i12 = i10;
                if ((i2 & 3072) == 0) {
                    i13 = i12 | (composerD.R(function5) ? 2048 : 1024);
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
                    i15 |= composerD.R(function4) ? 16384 : 8192;
                }
                i16 = i15;
            }
            if ((i5 & 306783379) != 306783378 && (i16 & 9363) == 9362 && composerD.c()) {
                composerD.r();
                vVar3 = vVarA;
                modifier4 = modifier2;
                nVar3 = nVarB;
                qVar3 = qVarB;
                c0Var3 = c0Var;
                eVar2 = eVar;
                function7 = function3;
                function8 = function5;
                function9 = function4;
                xVar3 = xVarA;
                lVar3 = j0Var;
                e0Var3 = e0Var;
            } else {
                composerD.S();
                i17 = i16;
                if ((i & 1) != 0 || composerD.s()) {
                    if (i32 != 0) {
                        modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                    } else {
                        modifierF = modifier2;
                    }
                    if ((i3 & 16) != 0) {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i21 = i17;
                        i5 &= -57345;
                        e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                    } else {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i21 = i17;
                        e0VarA = e0Var;
                    }
                    if ((i3 & 32) != 0) {
                        vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                        composer2 = composerD;
                        i5 &= -458753;
                    } else {
                        composer2 = composerD;
                    }
                    if ((i3 & 64) != 0) {
                        j0Var = new j0();
                        i5 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        qVarB = t.b(null, null, 3, null);
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        i22 = 0;
                        xVarA = Function0.a(null, composer2, 0, 1);
                        i5 &= -234881025;
                    } else {
                        i22 = 0;
                    }
                    if ((i3 & 512) != 0) {
                        c0VarA = d0.a(null, composer2, i22, r13);
                        i5 &= -1879048193;
                    } else {
                        c0VarA = c0Var;
                    }
                    if ((i3 & 1024) != 0) {
                        eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                        i23 = i21 & (-15);
                    } else {
                        eVarD = eVar;
                        i23 = i21;
                    }
                    if ((i3 & 2048) != 0) {
                        nVarB = Function1.b(null, composer2, 0, r13);
                        i23 &= -113;
                    }
                    if (i19 != 0) {
                        function3E = s1.v.e(-166159701, (boolean) r13, new a(modifierF), composer2, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i20 != 0) {
                        function5A = oo0.a.a.a();
                    } else {
                        function5A = function5;
                    }
                    if (i18 != 0) {
                        Modifier modifier5 = modifierF;
                        function3E = function3E;
                        qVar2 = qVarB;
                        xVar2 = xVarA;
                        c0Var2 = c0VarA;
                        e0Var2 = e0VarA;
                        i24 = i5;
                        function6 = function5A;
                        vVar2 = vVarA;
                        i25 = i23;
                        function3E2 = s1.v.e(1557401975, (boolean) r13, new b(modifierF), composer2, 54);
                        nVar2 = nVarB;
                        lVar2 = j0Var;
                        modifier3 = modifier5;
                    } else {
                        Modifier modifier6 = modifierF;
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
                        modifier3 = modifier6;
                        function3E2 = function4;
                    }
                } else {
                    composerD.r();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        i5 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        i5 &= -1879048193;
                    }
                    int i33 = (i3 & 1024) != 0 ? i17 & (-15) : i17;
                    if ((i3 & 2048) != 0) {
                        i33 &= -113;
                    }
                    c0Var2 = c0Var;
                    eVarD = eVar;
                    function3E = function3;
                    function6 = function5;
                    function3E2 = function4;
                    i25 = i33;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    nVar2 = nVarB;
                    i24 = i5;
                    e0Var2 = e0Var;
                    vVar2 = vVarA;
                    lVar2 = j0Var;
                    modifier3 = modifier2;
                    composer2 = composerD;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
                }
                n nVar4 = nVar2;
                Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function10 = function3E;
                Composer composer3 = composer2;
                fh0.e eVar3 = eVarD;
                e(f(androidx.compose.runtime.d0.a(g0Var.a(), (CoroutineContext) null, composer2, 0, 1)), uVar, i0Var, modifier3, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar3, nVar4, function10, function6, function3E2, composer3, i24 & 2147483632, i25 & 65534, 0);
                composerD = composer3;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier4 = modifier3;
                e0Var3 = e0Var2;
                vVar3 = vVar2;
                lVar3 = lVar2;
                qVar3 = qVar2;
                xVar3 = xVar2;
                c0Var3 = c0Var2;
                eVar2 = eVar3;
                nVar3 = nVar4;
                function7 = function10;
                function8 = function6;
                function9 = function3E2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: eh0.s
                    public final Object invoke(Object obj, Object obj2) {
                        return v.g(g0Var, uVar, i0Var, modifier4, e0Var3, vVar3, lVar3, qVar3, xVar3, c0Var3, eVar2, nVar3, function7, function8, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        modifier2 = modifier;
        if ((i & 24576) == 0) {
            if ((i3 & 16) != 0) {
                i30 = 8192;
            } else {
                if ((32768 & i) == 0) {
                    zR6 = composerD.changed(e0Var);
                } else {
                    zR6 = composerD.R(e0Var);
                }
                if (zR6) {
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
                    zR5 = composerD.changed(vVarA);
                } else {
                    zR5 = composerD.R(vVarA);
                }
                if (zR5) {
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
                    zR4 = composerD.changed(j0Var);
                } else {
                    zR4 = composerD.R(j0Var);
                }
                if (zR4) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
            }
            i4 |= i28;
        }
        if ((12582912 & i) == 0) {
            if ((i3 & 128) != 0) {
                i27 = 4194304;
            } else {
                if ((16777216 & i) == 0) {
                    zR3 = composerD.changed(qVarB);
                } else {
                    zR3 = composerD.R(qVarB);
                }
                if (zR3) {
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
                    zR2 = composerD.changed(xVarA);
                } else {
                    zR2 = composerD.R(xVarA);
                }
                if (zR2) {
                    i26 = 67108864;
                } else {
                    i26 = 33554432;
                }
            }
            i4 |= i26;
        }
        if ((805306368 & i) != 0) {
            i4 |= ((i3 & 512) == 0 || !composerD.changed(c0Var)) ? 268435456 : 536870912;
        }
        i5 = i4;
        if ((i2 & 6) == 0) {
            i6 = i2 | (((i3 & 1024) == 0 || !composerD.changed(eVar)) ? 2 : 4);
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2048) == 0) {
                if ((i2 & 64) == 0) {
                    zR = composerD.changed(nVarB);
                } else {
                    zR = composerD.R(nVarB);
                }
                if (zR) {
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
                i9 |= composerD.R(function3) ? 256 : 128;
            }
            i10 = i9;
        }
        i11 = i3 & 8192;
        if (i11 != 0) {
            i13 = i10 | 3072;
        } else {
            i12 = i10;
            if ((i2 & 3072) == 0) {
                i13 = i12 | (composerD.R(function5) ? 2048 : 1024);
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
                i15 |= composerD.R(function4) ? 16384 : 8192;
            }
            i16 = i15;
        }
        if ((i5 & 306783379) != 306783378) {
            composerD.S();
            i17 = i16;
            if ((i & 1) != 0) {
                if (i32 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                } else {
                    modifierF = modifier2;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-166159701, (boolean) r13, new a(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = oo0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    Modifier modifier7 = modifierF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = s1.v.e(1557401975, (boolean) r13, new b(modifierF), composer2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    modifier3 = modifier7;
                } else {
                    Modifier modifier8 = modifierF;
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
                    modifier3 = modifier8;
                    function3E2 = function4;
                }
            } else {
                if (i32 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                } else {
                    modifierF = modifier2;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-166159701, (boolean) r13, new a(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = oo0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    Modifier modifier9 = modifierF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = s1.v.e(1557401975, (boolean) r13, new b(modifierF), composer2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    modifier3 = modifier9;
                } else {
                    Modifier modifier10 = modifierF;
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
                    modifier3 = modifier10;
                    function3E2 = function4;
                }
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
            }
            n nVar5 = nVar2;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function11 = function3E;
            Composer composer4 = composer2;
            fh0.e eVar4 = eVarD;
            e(f(androidx.compose.runtime.d0.a(g0Var.a(), (CoroutineContext) null, composer2, 0, 1)), uVar, i0Var, modifier3, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar4, nVar5, function11, function6, function3E2, composer4, i24 & 2147483632, i25 & 65534, 0);
            composerD = composer4;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier4 = modifier3;
            e0Var3 = e0Var2;
            vVar3 = vVar2;
            lVar3 = lVar2;
            qVar3 = qVar2;
            xVar3 = xVar2;
            c0Var3 = c0Var2;
            eVar2 = eVar4;
            nVar3 = nVar5;
            function7 = function11;
            function8 = function6;
            function9 = function3E2;
        } else {
            composerD.S();
            i17 = i16;
            if ((i & 1) != 0) {
                if (i32 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                } else {
                    modifierF = modifier2;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-166159701, (boolean) r13, new a(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = oo0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    Modifier modifier11 = modifierF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = s1.v.e(1557401975, (boolean) r13, new b(modifierF), composer2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    modifier3 = modifier11;
                } else {
                    Modifier modifier12 = modifierF;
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
                    modifier3 = modifier12;
                    function3E2 = function4;
                }
            } else {
                if (i32 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                } else {
                    modifierF = modifier2;
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i21 = i17;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    i22 = 0;
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                } else {
                    i22 = 0;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, i22, r13);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i23 = i21 & (-15);
                } else {
                    eVarD = eVar;
                    i23 = i21;
                }
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, r13);
                    i23 &= -113;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-166159701, (boolean) r13, new a(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5A = oo0.a.a.a();
                } else {
                    function5A = function5;
                }
                if (i18 != 0) {
                    Modifier modifier13 = modifierF;
                    function3E = function3E;
                    qVar2 = qVarB;
                    xVar2 = xVarA;
                    c0Var2 = c0VarA;
                    e0Var2 = e0VarA;
                    i24 = i5;
                    function6 = function5A;
                    vVar2 = vVarA;
                    i25 = i23;
                    function3E2 = s1.v.e(1557401975, (boolean) r13, new b(modifierF), composer2, 54);
                    nVar2 = nVarB;
                    lVar2 = j0Var;
                    modifier3 = modifier13;
                } else {
                    Modifier modifier14 = modifierF;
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
                    modifier3 = modifier14;
                    function3E2 = function4;
                }
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1544006766, i24, i25, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:147)");
            }
            n nVar6 = nVar2;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function12 = function3E;
            Composer composer5 = composer2;
            fh0.e eVar5 = eVarD;
            e(f(androidx.compose.runtime.d0.a(g0Var.a(), (CoroutineContext) null, composer2, 0, 1)), uVar, i0Var, modifier3, e0Var2, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar5, nVar6, function12, function6, function3E2, composer5, i24 & 2147483632, i25 & 65534, 0);
            composerD = composer5;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier4 = modifier3;
            e0Var3 = e0Var2;
            vVar3 = vVar2;
            lVar3 = lVar2;
            qVar3 = qVar2;
            xVar3 = xVar2;
            c0Var3 = c0Var2;
            eVar2 = eVar5;
            nVar3 = nVar6;
            function7 = function12;
            function8 = function6;
            function9 = function3E2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: eh0.s
                public final Object invoke(Object obj, Object obj2) {
                    return v.g(g0Var, uVar, i0Var, modifier4, e0Var3, vVar3, lVar3, qVar3, xVar3, c0Var3, eVar2, nVar3, function7, function8, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x0189  */
    /* JADX WARN: Code duplicated, block: B:134:0x018d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0191  */
    /* JADX WARN: Code duplicated, block: B:137:0x0196  */
    /* JADX WARN: Code duplicated, block: B:139:0x019c  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01af  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01be  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01df  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:169:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:172:0x0208  */
    /* JADX WARN: Code duplicated, block: B:181:0x023a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0242  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:217:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:221:0x030f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0315  */
    /* JADX WARN: Code duplicated, block: B:227:0x0323  */
    /* JADX WARN: Code duplicated, block: B:230:0x0332  */
    /* JADX WARN: Code duplicated, block: B:233:0x033f  */
    /* JADX WARN: Code duplicated, block: B:234:0x034b  */
    /* JADX WARN: Code duplicated, block: B:237:0x0351  */
    /* JADX WARN: Code duplicated, block: B:238:0x038b  */
    /* JADX WARN: Code duplicated, block: B:241:0x0393  */
    /* JADX WARN: Code duplicated, block: B:242:0x039d  */
    /* JADX WARN: Code duplicated, block: B:244:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:245:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:247:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:248:0x03be  */
    /* JADX WARN: Code duplicated, block: B:250:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:252:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:255:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:262:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:81:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x012f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0133  */
    public static final void e(final n0 n0Var, final u uVar, final i0 i0Var, Modifier modifier, e0 e0Var, kotlin.v vVar, l lVar, q qVar, x xVar, c0 c0Var, fh0.e eVar, n nVar, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function5, Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifierF;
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
        Composer composer2;
        c0 c0VarA;
        fh0.e eVarD;
        n nVarB;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3E;
        Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function5B;
        Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function6;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3E2;
        e0 e0Var2;
        int i21;
        int i22;
        Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function7;
        fh0.e eVar2;
        final fh0.e eVar3;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function8;
        final q qVar2;
        final kotlin.v vVar2;
        final Modifier modifier2;
        final n nVar2;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function9;
        final c0 c0Var2;
        final Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function10;
        final x xVar2;
        final l lVar2;
        final e0 e0Var3;
        d3 d3VarF;
        boolean zR;
        int i23;
        boolean zR2;
        int i24;
        boolean zR3;
        int i25;
        boolean zR4;
        int i26;
        boolean zR5;
        int i27;
        boolean zR6;
        kotlin.v vVarA = vVar;
        l j0Var = lVar;
        q qVarB = qVar;
        x xVarA = xVar;
        Intrinsics.checkNotNullParameter(n0Var, "state");
        Intrinsics.checkNotNullParameter(uVar, "colors");
        Intrinsics.checkNotNullParameter(i0Var, "typography");
        Composer composerD = composer.D(1321379459);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerD.changed(n0Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i28 = 16;
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerD.changed(uVar) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? composerD.changed(i0Var) : composerD.R(i0Var) ? 256 : 128;
        }
        int i29 = i3 & 8;
        if (i29 == 0) {
            if ((i & 3072) == 0) {
                modifierF = modifier;
                i4 |= composerD.changed(modifierF) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i3 & 16) != 0) {
                    i27 = 8192;
                } else {
                    if ((32768 & i) == 0) {
                        zR6 = composerD.changed(e0Var);
                    } else {
                        zR6 = composerD.R(e0Var);
                    }
                    if (zR6) {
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
                        zR5 = composerD.changed(vVarA);
                    } else {
                        zR5 = composerD.R(vVarA);
                    }
                    if (zR5) {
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
                        zR4 = composerD.changed(j0Var);
                    } else {
                        zR4 = composerD.R(j0Var);
                    }
                    if (zR4) {
                        i25 = 1048576;
                    } else {
                        i25 = 524288;
                    }
                }
                i4 |= i25;
            }
            if ((12582912 & i) == 0) {
                if ((i3 & 128) != 0) {
                    i24 = 4194304;
                } else {
                    if ((16777216 & i) == 0) {
                        zR3 = composerD.changed(qVarB);
                    } else {
                        zR3 = composerD.R(qVarB);
                    }
                    if (zR3) {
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
                        zR2 = composerD.changed(xVarA);
                    } else {
                        zR2 = composerD.R(xVarA);
                    }
                    if (zR2) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                }
                i4 |= i23;
            }
            if ((805306368 & i) != 0) {
                i4 |= ((i3 & 512) == 0 || !composerD.changed(c0Var)) ? 268435456 : 536870912;
            }
            i5 = i4;
            if ((i2 & 6) == 0) {
                i6 = i2 | (((i3 & 1024) == 0 || !composerD.changed(eVar)) ? 2 : 4);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                if ((i3 & 2048) == 0) {
                    if ((i2 & 64) == 0) {
                        zR = composerD.changed(nVar);
                    } else {
                        zR = composerD.R(nVar);
                    }
                    if (zR) {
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
                    i9 |= composerD.R(function3) ? 256 : 128;
                }
                i10 = i9;
            }
            i11 = i3 & 8192;
            if (i11 != 0) {
                i13 = i10 | 3072;
            } else {
                i12 = i10;
                if ((i2 & 3072) == 0) {
                    i13 = i12 | (composerD.R(function5) ? 2048 : 1024);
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
                    i15 |= composerD.R(function4) ? 16384 : 8192;
                }
                i16 = i15;
            }
            if ((i5 & 306783379) != 306783378 && (i16 & 9363) == 9362 && composerD.c()) {
                composerD.r();
                vVar2 = vVarA;
                modifier2 = modifierF;
                nVar2 = nVar;
                qVar2 = qVarB;
                c0Var2 = c0Var;
                eVar3 = eVar;
                function8 = function3;
                function10 = function5;
                function9 = function4;
                xVar2 = xVarA;
                lVar2 = j0Var;
                e0Var3 = e0Var;
            } else {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i29 != 0) {
                        modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                    }
                    if ((i3 & 16) != 0) {
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        i17 = i16;
                        i5 &= -57345;
                        e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                    } else {
                        i17 = i16;
                        i18 = i14;
                        i19 = i8;
                        i20 = i11;
                        e0VarA = e0Var;
                    }
                    if ((i3 & 32) != 0) {
                        vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                        composer2 = composerD;
                        i5 &= -458753;
                    } else {
                        composer2 = composerD;
                    }
                    if ((i3 & 64) != 0) {
                        j0Var = new j0();
                        i5 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        qVarB = t.b(null, null, 3, null);
                        i5 &= -29360129;
                    }
                    if ((i3 & 256) != 0) {
                        xVarA = Function0.a(null, composer2, 0, 1);
                        i5 &= -234881025;
                    }
                    if ((i3 & 512) != 0) {
                        c0VarA = d0.a(null, composer2, 0, 1);
                        i5 &= -1879048193;
                    } else {
                        c0VarA = c0Var;
                    }
                    if ((i3 & 1024) != 0) {
                        eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                        i17 &= -15;
                    } else {
                        eVarD = eVar;
                    }
                    fh0.e eVar4 = eVarD;
                    if ((i3 & 2048) != 0) {
                        nVarB = Function1.b(null, composer2, 0, 1);
                        i17 &= -113;
                    } else {
                        nVarB = nVar;
                    }
                    if (i19 != 0) {
                        function3E = s1.v.e(-1499195748, true, new c(modifierF), composer2, 54);
                    } else {
                        function3E = function3;
                    }
                    if (i20 != 0) {
                        function5B = oo0.a.a.b();
                    } else {
                        function5B = function5;
                    }
                    if (i18 != 0) {
                        function6 = function5B;
                        function3E2 = s1.v.e(-2097604248, true, new d(modifierF), composer2, 54);
                        vVarA = vVarA;
                    } else {
                        function6 = function5B;
                        function3E2 = function4;
                    }
                    e0Var2 = e0VarA;
                    i21 = i5;
                    i22 = i17;
                    function7 = function3E;
                    eVar2 = eVar4;
                } else {
                    composerD.r();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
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
                    composer2 = composerD;
                    i21 = i5;
                    eVar2 = eVar;
                }
                composer2.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
                }
                e0 e0Var4 = e0Var2;
                fh0.e eVar5 = eVar2;
                Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function11 = function7;
                Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function12 = function6;
                Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function13 = function3E2;
                b0.d(new h2[]{g2.Q().d(n0Var.getReferenceLinkHandler()), g2.N().d(e0Var2), g2.K().d(vVarA), g2.I().d(uVar), g2.O().d(i0Var), g2.F().d(j0Var), g2.H().d(qVarB), g2.L().d(xVarA), g2.M().d(c0VarA), g2.J().d(eVar2), g2.G().d(nVarB)}, s1.v.e(-312968381, true, new e(n0Var, function13, modifierF, function11, function12, eVar5), composer2, 54), composer2, h2.i | 48);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                eVar3 = eVar5;
                composerD = composer2;
                function8 = function11;
                qVar2 = qVarB;
                vVar2 = vVarA;
                modifier2 = modifierF;
                nVar2 = nVarB;
                function9 = function13;
                c0Var2 = c0VarA;
                function10 = function12;
                xVar2 = xVarA;
                lVar2 = j0Var;
                e0Var3 = e0Var4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: eh0.t
                    public final Object invoke(Object obj, Object obj2) {
                        return v.h(n0Var, uVar, i0Var, modifier2, e0Var3, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar3, nVar2, function8, function10, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        modifierF = modifier;
        if ((i & 24576) == 0) {
            if ((i3 & 16) != 0) {
                i27 = 8192;
            } else {
                if ((32768 & i) == 0) {
                    zR6 = composerD.changed(e0Var);
                } else {
                    zR6 = composerD.R(e0Var);
                }
                if (zR6) {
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
                    zR5 = composerD.changed(vVarA);
                } else {
                    zR5 = composerD.R(vVarA);
                }
                if (zR5) {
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
                    zR4 = composerD.changed(j0Var);
                } else {
                    zR4 = composerD.R(j0Var);
                }
                if (zR4) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
            }
            i4 |= i25;
        }
        if ((12582912 & i) == 0) {
            if ((i3 & 128) != 0) {
                i24 = 4194304;
            } else {
                if ((16777216 & i) == 0) {
                    zR3 = composerD.changed(qVarB);
                } else {
                    zR3 = composerD.R(qVarB);
                }
                if (zR3) {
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
                    zR2 = composerD.changed(xVarA);
                } else {
                    zR2 = composerD.R(xVarA);
                }
                if (zR2) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
            }
            i4 |= i23;
        }
        if ((805306368 & i) != 0) {
            i4 |= ((i3 & 512) == 0 || !composerD.changed(c0Var)) ? 268435456 : 536870912;
        }
        i5 = i4;
        if ((i2 & 6) == 0) {
            i6 = i2 | (((i3 & 1024) == 0 || !composerD.changed(eVar)) ? 2 : 4);
        } else {
            i6 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2048) == 0) {
                if ((i2 & 64) == 0) {
                    zR = composerD.changed(nVar);
                } else {
                    zR = composerD.R(nVar);
                }
                if (zR) {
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
                i9 |= composerD.R(function3) ? 256 : 128;
            }
            i10 = i9;
        }
        i11 = i3 & 8192;
        if (i11 != 0) {
            i13 = i10 | 3072;
        } else {
            i12 = i10;
            if ((i2 & 3072) == 0) {
                i13 = i12 | (composerD.R(function5) ? 2048 : 1024);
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
                i15 |= composerD.R(function4) ? 16384 : 8192;
            }
            i16 = i15;
        }
        if ((i5 & 306783379) != 306783378) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i29 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar;
                }
                fh0.e eVar6 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-1499195748, true, new c(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = oo0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = s1.v.e(-2097604248, true, new d(modifierF), composer2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar2 = eVar6;
            } else {
                if (i29 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar;
                }
                fh0.e eVar7 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-1499195748, true, new c(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = oo0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = s1.v.e(-2097604248, true, new d(modifierF), composer2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar2 = eVar7;
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
            }
            e0 e0Var5 = e0Var2;
            fh0.e eVar8 = eVar2;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function14 = function7;
            Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function15 = function6;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function16 = function3E2;
            b0.d(new h2[]{g2.Q().d(n0Var.getReferenceLinkHandler()), g2.N().d(e0Var2), g2.K().d(vVarA), g2.I().d(uVar), g2.O().d(i0Var), g2.F().d(j0Var), g2.H().d(qVarB), g2.L().d(xVarA), g2.M().d(c0VarA), g2.J().d(eVar2), g2.G().d(nVarB)}, s1.v.e(-312968381, true, new e(n0Var, function16, modifierF, function14, function15, eVar8), composer2, 54), composer2, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            eVar3 = eVar8;
            composerD = composer2;
            function8 = function14;
            qVar2 = qVarB;
            vVar2 = vVarA;
            modifier2 = modifierF;
            nVar2 = nVarB;
            function9 = function16;
            c0Var2 = c0VarA;
            function10 = function15;
            xVar2 = xVarA;
            lVar2 = j0Var;
            e0Var3 = e0Var5;
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if (i29 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar;
                }
                fh0.e eVar9 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-1499195748, true, new c(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = oo0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = s1.v.e(-2097604248, true, new d(modifierF), composer2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar2 = eVar9;
            } else {
                if (i29 != 0) {
                    modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
                }
                if ((i3 & 16) != 0) {
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    i17 = i16;
                    i5 &= -57345;
                    e0VarA = h.a(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, null, null, null, null, composerD, 0, 1023);
                } else {
                    i17 = i16;
                    i18 = i14;
                    i19 = i8;
                    i20 = i11;
                    e0VarA = e0Var;
                }
                if ((i3 & 32) != 0) {
                    vVarA = C0086w.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 0, 127);
                    composer2 = composerD;
                    i5 &= -458753;
                } else {
                    composer2 = composerD;
                }
                if ((i3 & 64) != 0) {
                    j0Var = new j0();
                    i5 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    qVarB = t.b(null, null, 3, null);
                    i5 &= -29360129;
                }
                if ((i3 & 256) != 0) {
                    xVarA = Function0.a(null, composer2, 0, 1);
                    i5 &= -234881025;
                }
                if ((i3 & 512) != 0) {
                    c0VarA = d0.a(null, composer2, 0, 1);
                    i5 &= -1879048193;
                } else {
                    c0VarA = c0Var;
                }
                if ((i3 & 1024) != 0) {
                    eVarD = f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
                    i17 &= -15;
                } else {
                    eVarD = eVar;
                }
                fh0.e eVar10 = eVarD;
                if ((i3 & 2048) != 0) {
                    nVarB = Function1.b(null, composer2, 0, 1);
                    i17 &= -113;
                } else {
                    nVarB = nVar;
                }
                if (i19 != 0) {
                    function3E = s1.v.e(-1499195748, true, new c(modifierF), composer2, 54);
                } else {
                    function3E = function3;
                }
                if (i20 != 0) {
                    function5B = oo0.a.a.b();
                } else {
                    function5B = function5;
                }
                if (i18 != 0) {
                    function6 = function5B;
                    function3E2 = s1.v.e(-2097604248, true, new d(modifierF), composer2, 54);
                    vVarA = vVarA;
                } else {
                    function6 = function5B;
                    function3E2 = function4;
                }
                e0Var2 = e0VarA;
                i21 = i5;
                i22 = i17;
                function7 = function3E;
                eVar2 = eVar10;
            }
            composer2.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1321379459, i21, i22, "com.mikepenz.markdown.compose.Markdown (Markdown.kt:207)");
            }
            e0 e0Var6 = e0Var2;
            fh0.e eVar11 = eVar2;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function17 = function7;
            Function5<? super n0.Success, ? super fh0.e, ? super Modifier, ? super Composer, ? super Integer, Unit> function18 = function6;
            Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function19 = function3E2;
            b0.d(new h2[]{g2.Q().d(n0Var.getReferenceLinkHandler()), g2.N().d(e0Var2), g2.K().d(vVarA), g2.I().d(uVar), g2.O().d(i0Var), g2.F().d(j0Var), g2.H().d(qVarB), g2.L().d(xVarA), g2.M().d(c0VarA), g2.J().d(eVar2), g2.G().d(nVarB)}, s1.v.e(-312968381, true, new e(n0Var, function19, modifierF, function17, function18, eVar11), composer2, 54), composer2, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            eVar3 = eVar11;
            composerD = composer2;
            function8 = function17;
            qVar2 = qVarB;
            vVar2 = vVarA;
            modifier2 = modifierF;
            nVar2 = nVarB;
            function9 = function19;
            c0Var2 = c0VarA;
            function10 = function18;
            xVar2 = xVarA;
            lVar2 = j0Var;
            e0Var3 = e0Var6;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: eh0.t
                public final Object invoke(Object obj, Object obj2) {
                    return v.h(n0Var, uVar, i0Var, modifier2, e0Var3, vVar2, lVar2, qVar2, xVar2, c0Var2, eVar3, nVar2, function8, function10, function9, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final n0 f(n3<? extends n0> n3Var) {
        return (n0) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g0 g0Var, u uVar, i0 i0Var, Modifier modifier, e0 e0Var, kotlin.v vVar, l lVar, q qVar, x xVar, c0 c0Var, fh0.e eVar, n nVar, Function3 function3, Function5 function5, Function3 function4, int i, int i2, int i3, Composer composer, int i4) {
        d(g0Var, uVar, i0Var, modifier, e0Var, vVar, lVar, qVar, xVar, c0Var, eVar, nVar, function3, function5, function4, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(n0 n0Var, u uVar, i0 i0Var, Modifier modifier, e0 e0Var, kotlin.v vVar, l lVar, q qVar, x xVar, c0 c0Var, fh0.e eVar, n nVar, Function3 function3, Function5 function5, Function3 function4, int i, int i2, int i3, Composer composer, int i4) {
        e(n0Var, uVar, i0Var, modifier, e0Var, vVar, lVar, qVar, xVar, c0Var, eVar, nVar, function3, function5, function4, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    public static final void i(final n0.Success success, final fh0.e eVar, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(success, "state");
        Intrinsics.checkNotNullParameter(eVar, "components");
        Composer composerD = composer.D(-38298049);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(success) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(eVar) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerD.c()) {
            composerD.r();
        } else {
            if (i4 != 0) {
                modifier = Modifier.a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-38298049, i3, -1, "com.mikepenz.markdown.compose.MarkdownSuccess (Markdown.kt:241)");
            }
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(i.a.k(), y1.e.a.k(), composerD, 0);
            int iA = g.a(composerD, 0);
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            w2.g.a aVar = w2.g.y0;
            kotlin.jvm.functions.Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            composerD.v(-978381257);
            Iterator it = success.getNode().getChildren().iterator();
            while (it.hasNext()) {
                C0084r.a((oo0.a) it.next(), eVar, success.getContent(), false, success.getLinksLookedUp(), composerD, i3 & 112, 8);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        final Modifier modifier2 = modifier;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: eh0.u
                public final Object invoke(Object obj, Object obj2) {
                    return v.j(success, eVar, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n0.Success success, fh0.e eVar, Modifier modifier, int i, int i2, Composer composer, int i3) {
        i(success, eVar, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
