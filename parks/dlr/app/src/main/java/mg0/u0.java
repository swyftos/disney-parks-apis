package mg0;

import androidx.compose.foundation.d1;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import j3.b3;
import j3.c3;
import j3.g3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.d2;
import p001qg0.ImageData;
import p001qg0.PlaceholderConfig;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$¨\u0006%²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, d2 = {"", "content", "Landroidx/compose/ui/e;", "modifier", "Lj3/g3;", ComposeSessionReplayConstants.CSS.STYLE, "", "j", "(Ljava/lang/String;Landroidx/compose/ui/e;Lj3/g3;Ln1/m;II)V", "Lro0/a;", "node", "Lqo0/a;", "contentChildType", "Ljg0/b;", "annotatorSettings", "k", "(Ljava/lang/String;Lro0/a;Lj3/g3;Landroidx/compose/ui/e;Lqo0/a;Ljg0/b;Ln1/m;II)V", "Lj3/e;", "Log0/b;", "extendedSpans", "i", "(Lj3/e;Landroidx/compose/ui/e;Lj3/g3;Log0/b;Ln1/m;II)V", "Lkotlin/Function2;", "Lj3/b3;", "Landroidx/compose/ui/graphics/i0;", "onTextLayout", "h", "(Lj3/e;Landroidx/compose/ui/e;Lj3/g3;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lqg0/k0;", "placeholderState", "Lqg0/l;", "transformer", "Lqg0/z;", "imageState", "Lp0/d2;", "t", "(Lqg0/k0;Lqg0/l;Lqg0/z;)Lp0/d2;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,194:1\n75#2:195\n75#2:198\n75#2:199\n75#2:212\n75#2:213\n75#2:214\n75#2:215\n75#2:216\n1#3:196\n1565#4:197\n1247#5,6:200\n1247#5,6:206\n1247#5,6:217\n1247#5,6:223\n1247#5,6:229\n1247#5,6:235\n1247#5,6:241\n57#6:247\n61#6:250\n60#7:248\n70#7:251\n22#8:249\n22#8:252\n85#9:253\n*S KotlinDebug\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt\n*L\n48#1:195\n80#1:198\n81#1:199\n113#1:212\n116#1:213\n117#1:214\n118#1:215\n119#1:216\n63#1:197\n85#1:200,6\n94#1:206,6\n121#1:217,6\n124#1:223,6\n137#1:229,6\n148#1:235,6\n157#1:241,6\n172#1:247\n173#1:250\n172#1:248\n173#1:251\n172#1:249\n173#1:252\n124#1:253\n*E\n"})
public final class u0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<b3, androidx.compose.ui.graphics.i0, Unit> {
        final /* synthetic */ og0.b a;

        a(og0.b bVar) {
            this.a = bVar;
        }

        public final void a(b3 b3Var, androidx.compose.ui.graphics.i0 i0Var) {
            Intrinsics.checkNotNullParameter(b3Var, "layoutResult");
            this.a.d(b3Var, i0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((b3) obj, (androidx.compose.ui.graphics.i0) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt$createImageInlineTextContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,194:1\n1247#2,6:195\n*S KotlinDebug\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt$createImageInlineTextContent$1\n*L\n179#1:195,6\n*E\n"})
    static final class b implements Function3<String, n1.m, Integer, Unit> {
        final /* synthetic */ p001qg0.l a;
        final /* synthetic */ p001qg0.z b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.mikepenz.markdown.compose.elements.MarkdownTextKt$createImageInlineTextContent$1$1$1$1", f = "MarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ p001qg0.z p;
            final /* synthetic */ long q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p001qg0.z zVar, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = zVar;
                this.q = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.p.c(this.q);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(p001qg0.l lVar, p001qg0.z zVar) {
            this.a = lVar;
            this.b = zVar;
        }

        public final void a(String str, n1.m mVar, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "link");
            if ((i & 6) == 0) {
                i2 = (mVar.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(1076257268, i2, -1, "com.mikepenz.markdown.compose.elements.createImageInlineTextContent.<anonymous> (MarkdownText.kt:176)");
            }
            ImageData imageDataB = this.a.b(str, mVar, i2 & 14);
            if (imageDataB != null) {
                p001qg0.l lVar = this.a;
                p001qg0.z zVar = this.b;
                long jA = lVar.a(imageDataB.getPainter(), mVar, 0);
                h2.k kVarC = h2.k.c(jA);
                mVar.s(-1633490746);
                boolean zP = mVar.P(zVar) | mVar.x(jA);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new a(zVar, jA, null);
                    mVar.G(objN);
                }
                mVar.q();
                z0.g(kVarC, (Function2) objN, mVar, 0);
                d1.c(imageDataB.getPainter(), imageDataB.getContentDescription(), imageDataB.getModifier(), imageDataB.getAlignment(), imageDataB.getContentScale(), imageDataB.getAlpha(), imageDataB.getColorFilter(), mVar, 0, 0);
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((String) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0232  */
    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0142  */
    /* JADX WARN: Code duplicated, block: B:80:0x0163  */
    /* JADX WARN: Code duplicated, block: B:82:0x0169  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e2  */
    public static final void h(@NotNull final j3.e eVar, @Nullable androidx.compose.ui.e eVar2, @Nullable g3 g3Var, @Nullable final Function2<? super b3, ? super androidx.compose.ui.graphics.i0, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar3;
        g3 g3Var2;
        int i4;
        androidx.compose.ui.e eVar4;
        int i5;
        androidx.compose.ui.e eVar5;
        final long j;
        p001qg0.n nVar;
        final p001qg0.l lVar;
        p001qg0.c0 c0Var;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        final p001qg0.z zVarA;
        boolean zChanged;
        Object objN2;
        v4 v4Var;
        boolean zP;
        Object objN3;
        androidx.compose.ui.e eVarA;
        Object objN4;
        boolean z;
        boolean zX;
        Object objN5;
        n1.m mVar2;
        final g3 g3Var3;
        final androidx.compose.ui.e eVar6;
        w3 w3VarC;
        int i6;
        Intrinsics.checkNotNullParameter(eVar, "content");
        n1.m mVarA = mVar.A(662911472);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                eVar3 = eVar2;
                i3 |= mVarA.changed(eVar3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    g3Var2 = g3Var;
                    if (mVarA.changed(g3Var2)) {
                        i6 = 256;
                    }
                    i3 |= i6;
                } else {
                    g3Var2 = g3Var;
                }
                i6 = Gestures.TYPE_LONG_PRESS;
                i3 |= i6;
            } else {
                g3Var2 = g3Var;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i4 = 2048;
                } else {
                    i4 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !mVarA.b()) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar3;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.ui.e eVar7 = eVar4;
                        i5 = i3 & (-897);
                        eVar5 = eVar7;
                        g3Var2 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    } else {
                        androidx.compose.ui.e eVar8 = eVar4;
                        i5 = i3;
                        eVar5 = eVar8;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    i5 = i3;
                    eVar5 = eVar3;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
                }
                j = ((p001qg0.u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                nVar = (p001qg0.n) mVarA.l(w2.G());
                lVar = (p001qg0.l) mVarA.l(w2.F());
                c0Var = (p001qg0.c0) mVarA.l(w2.M());
                mVarA.s(1849434622);
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                mVarA.q();
                zVarA = p001qg0.b0.a(mVarA, 0);
                mVarA.s(5004770);
                zChanged = mVarA.changed(zVarA);
                objN2 = mVarA.N();
                if (zChanged || objN2 == aVar.a()) {
                    objN2 = j4.d(new Function0() { // from class: mg0.q0
                        public final Object invoke() {
                            return u0.r(lVar, zVarA);
                        }
                    });
                    mVarA.G(objN2);
                }
                v4Var = (v4) objN2;
                mVarA.q();
                mVarA.s(5004770);
                zP = mVarA.P(zVarA);
                objN3 = mVarA.N();
                if (zP || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: mg0.r0
                        public final Object invoke(Object obj) {
                            return u0.m(zVarA, (x2.r) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                mVarA.q();
                eVarA = androidx.compose.ui.layout.q.a(eVar5, (Function1) objN3);
                if (s(v4Var).getAnimate()) {
                    eVarA = (androidx.compose.ui.e) nVar.a().invoke(eVarA);
                }
                mVarA.s(1849434622);
                objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(v4Var), lVar, zVarA))));
                    mVarA.G(objN4);
                }
                Map map = (Map) objN4;
                mVarA.q();
                mVarA.s(-1746271574);
                if ((i5 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                zX = mVarA.x(j) | z;
                objN5 = mVarA.N();
                if (zX || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: mg0.s0
                        public final Object invoke(Object obj) {
                            return u0.n(b2Var, function2, j, (b3) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                mVarA.q();
                int i8 = (i5 & 14) | ((i5 >> 3) & 112);
                mVar2 = mVarA;
                androidx.compose.ui.e eVar9 = eVar5;
                g3 g3Var4 = g3Var2;
                ng0.d.e(eVar, g3Var4, eVarA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map, (Function1) objN5, mVar2, i8, 0, 65528);
                if (n1.w.P()) {
                    n1.w.X();
                }
                g3Var3 = g3Var4;
                eVar6 = eVar9;
            } else {
                mVarA.n();
                mVar2 = mVarA;
                eVar6 = eVar3;
                g3Var3 = g3Var2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.t0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.o(eVar, eVar6, g3Var3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar3 = eVar2;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                    i6 = 256;
                }
                i3 |= i6;
            } else {
                g3Var2 = g3Var;
            }
            i6 = Gestures.TYPE_LONG_PRESS;
            i3 |= i6;
        } else {
            g3Var2 = g3Var;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (mVarA.P(function2)) {
                i4 = 2048;
            } else {
                i4 = Defaults.RESPONSE_BODY_LIMIT;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar3;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.ui.e eVar10 = eVar4;
                    i5 = i3 & (-897);
                    eVar5 = eVar10;
                    g3Var2 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                } else {
                    androidx.compose.ui.e eVar11 = eVar4;
                    i5 = i3;
                    eVar5 = eVar11;
                }
            } else {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar3;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.ui.e eVar12 = eVar4;
                    i5 = i3 & (-897);
                    eVar5 = eVar12;
                    g3Var2 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                } else {
                    androidx.compose.ui.e eVar13 = eVar4;
                    i5 = i3;
                    eVar5 = eVar13;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
            }
            j = ((p001qg0.u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            nVar = (p001qg0.n) mVarA.l(w2.G());
            lVar = (p001qg0.l) mVarA.l(w2.F());
            c0Var = (p001qg0.c0) mVarA.l(w2.M());
            mVarA.s(1849434622);
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            mVarA.q();
            zVarA = p001qg0.b0.a(mVarA, 0);
            mVarA.s(5004770);
            zChanged = mVarA.changed(zVarA);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = j4.d(new Function0() { // from class: mg0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                mVarA.G(objN2);
            } else {
                objN2 = j4.d(new Function0() { // from class: mg0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                mVarA.G(objN2);
            }
            v4Var = (v4) objN2;
            mVarA.q();
            mVarA.s(5004770);
            zP = mVarA.P(zVarA);
            objN3 = mVarA.N();
            if (zP) {
                objN3 = new Function1() { // from class: mg0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (x2.r) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: mg0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (x2.r) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVarA.q();
            eVarA = androidx.compose.ui.layout.q.a(eVar5, (Function1) objN3);
            if (s(v4Var).getAnimate()) {
                eVarA = (androidx.compose.ui.e) nVar.a().invoke(eVarA);
            }
            mVarA.s(1849434622);
            objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(v4Var), lVar, zVarA))));
                mVarA.G(objN4);
            }
            Map map2 = (Map) objN4;
            mVarA.q();
            mVarA.s(-1746271574);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            zX = mVarA.x(j) | z;
            objN5 = mVarA.N();
            if (zX) {
                objN5 = new Function1() { // from class: mg0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(b2Var, function2, j, (b3) obj);
                    }
                };
                mVarA.G(objN5);
            } else {
                objN5 = new Function1() { // from class: mg0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(b2Var, function2, j, (b3) obj);
                    }
                };
                mVarA.G(objN5);
            }
            mVarA.q();
            int i9 = (i5 & 14) | ((i5 >> 3) & 112);
            mVar2 = mVarA;
            androidx.compose.ui.e eVar14 = eVar5;
            g3 g3Var5 = g3Var2;
            ng0.d.e(eVar, g3Var5, eVarA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map2, (Function1) objN5, mVar2, i9, 0, 65528);
            if (n1.w.P()) {
                n1.w.X();
            }
            g3Var3 = g3Var5;
            eVar6 = eVar14;
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar3;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.ui.e eVar15 = eVar4;
                    i5 = i3 & (-897);
                    eVar5 = eVar15;
                    g3Var2 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                } else {
                    androidx.compose.ui.e eVar16 = eVar4;
                    i5 = i3;
                    eVar5 = eVar16;
                }
            } else {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar3;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.ui.e eVar17 = eVar4;
                    i5 = i3 & (-897);
                    eVar5 = eVar17;
                    g3Var2 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                } else {
                    androidx.compose.ui.e eVar18 = eVar4;
                    i5 = i3;
                    eVar5 = eVar18;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
            }
            j = ((p001qg0.u) mVarA.l(w2.I())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
            nVar = (p001qg0.n) mVarA.l(w2.G());
            lVar = (p001qg0.l) mVarA.l(w2.F());
            c0Var = (p001qg0.c0) mVarA.l(w2.M());
            mVarA.s(1849434622);
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            mVarA.q();
            zVarA = p001qg0.b0.a(mVarA, 0);
            mVarA.s(5004770);
            zChanged = mVarA.changed(zVarA);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = j4.d(new Function0() { // from class: mg0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                mVarA.G(objN2);
            } else {
                objN2 = j4.d(new Function0() { // from class: mg0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                mVarA.G(objN2);
            }
            v4Var = (v4) objN2;
            mVarA.q();
            mVarA.s(5004770);
            zP = mVarA.P(zVarA);
            objN3 = mVarA.N();
            if (zP) {
                objN3 = new Function1() { // from class: mg0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (x2.r) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: mg0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (x2.r) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVarA.q();
            eVarA = androidx.compose.ui.layout.q.a(eVar5, (Function1) objN3);
            if (s(v4Var).getAnimate()) {
                eVarA = (androidx.compose.ui.e) nVar.a().invoke(eVarA);
            }
            mVarA.s(1849434622);
            objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(v4Var), lVar, zVarA))));
                mVarA.G(objN4);
            }
            Map map3 = (Map) objN4;
            mVarA.q();
            mVarA.s(-1746271574);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            zX = mVarA.x(j) | z;
            objN5 = mVarA.N();
            if (zX) {
                objN5 = new Function1() { // from class: mg0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(b2Var, function2, j, (b3) obj);
                    }
                };
                mVarA.G(objN5);
            } else {
                objN5 = new Function1() { // from class: mg0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(b2Var, function2, j, (b3) obj);
                    }
                };
                mVarA.G(objN5);
            }
            mVarA.q();
            int i10 = (i5 & 14) | ((i5 >> 3) & 112);
            mVar2 = mVarA;
            androidx.compose.ui.e eVar19 = eVar5;
            g3 g3Var6 = g3Var2;
            ng0.d.e(eVar, g3Var6, eVarA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map3, (Function1) objN5, mVar2, i10, 0, 65528);
            if (n1.w.P()) {
                n1.w.X();
            }
            g3Var3 = g3Var6;
            eVar6 = eVar19;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.o(eVar, eVar6, g3Var3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0171  */
    /* JADX WARN: Code duplicated, block: B:112:0x0177  */
    /* JADX WARN: Code duplicated, block: B:115:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:86:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x013c  */
    public static final void i(@NotNull final j3.e eVar, @Nullable androidx.compose.ui.e eVar2, @Nullable g3 g3Var, @Nullable og0.b bVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        g3 g3Var2;
        og0.b bVar2;
        androidx.compose.ui.e eVar3;
        g3 g3Var3;
        int i4;
        og0.b bVar3;
        j3.e eVar4;
        androidx.compose.ui.e eVarB;
        final og0.b bVar4;
        final androidx.compose.ui.e eVar5;
        final g3 g3Var4;
        boolean z;
        Object objN;
        boolean z2;
        Object objN2;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(eVar, "content");
        n1.m mVarA = mVar.A(-2055272358);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                    i6 = 256;
                }
                i3 |= i6;
            } else {
                g3Var2 = g3Var;
            }
            i6 = Gestures.TYPE_LONG_PRESS;
            i3 |= i6;
        } else {
            g3Var2 = g3Var;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bVar2 = bVar;
                if (mVarA.changed(bVar2)) {
                    i5 = 2048;
                }
                i3 |= i5;
            } else {
                bVar2 = bVar;
            }
            i5 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i5;
        } else {
            bVar2 = bVar;
        }
        if ((i3 & 1171) == 1170 && mVarA.b()) {
            mVarA.n();
            eVar5 = eVar2;
            g3Var4 = g3Var2;
            bVar4 = bVar2;
        } else {
            mVarA.Q();
            Function2 function2 = null;
            if ((i & 1) == 0 || mVarA.p()) {
                eVar3 = i7 != 0 ? androidx.compose.ui.e.a : eVar2;
                if ((i2 & 4) != 0) {
                    g3Var3 = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    i3 &= -897;
                } else {
                    g3Var3 = g3Var2;
                }
                if ((i2 & 8) != 0) {
                    Function2<n1.m, Integer, og0.b> function2A = ((p001qg0.x) mVarA.l(w2.L())).a();
                    og0.b bVar5 = function2A == null ? null : (og0.b) function2A.invoke(mVarA, 0);
                    i4 = i3 & (-7169);
                    bVar3 = bVar5;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-2055272358, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:81)");
                }
                mVarA.s(568231817);
                if (bVar3 != null) {
                    mVarA.s(5004770);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN2 = mVarA.N();
                    if (z2 || objN2 == n1.m.a.a()) {
                        objN2 = bVar3.b(eVar);
                        mVarA.G(objN2);
                    }
                    eVar4 = (j3.e) objN2;
                    mVarA.q();
                } else {
                    eVar4 = eVar;
                }
                mVarA.q();
                mVarA.s(568240573);
                if (bVar3 != null) {
                    mVarA.s(5004770);
                    z = (((i4 & 7168) ^ 3072) <= 2048 && mVarA.changed(bVar3)) || (i4 & 3072) == 2048;
                    objN = mVarA.N();
                    if (z || objN == n1.m.a.a()) {
                        objN = new a(bVar3);
                        mVarA.G(objN);
                    }
                    function2 = (Function2) objN;
                    mVarA.q();
                }
                mVarA.q();
                if (bVar3 != null) {
                    eVarB = og0.d.b(eVar3, bVar3);
                } else {
                    eVarB = eVar3;
                }
                g3 g3Var5 = g3Var3;
                h(eVar4, eVarB, g3Var5, function2, mVarA, i4 & 896, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                bVar4 = bVar3;
                eVar5 = eVar3;
                g3Var4 = g3Var5;
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                eVar3 = eVar2;
                g3Var3 = g3Var2;
            }
            i4 = i3;
            bVar3 = bVar2;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-2055272358, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:81)");
            }
            mVarA.s(568231817);
            if (bVar3 != null) {
                mVarA.s(5004770);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA.N();
                if (z2) {
                    objN2 = bVar3.b(eVar);
                    mVarA.G(objN2);
                } else {
                    objN2 = bVar3.b(eVar);
                    mVarA.G(objN2);
                }
                eVar4 = (j3.e) objN2;
                mVarA.q();
            } else {
                eVar4 = eVar;
            }
            mVarA.q();
            mVarA.s(568240573);
            if (bVar3 != null) {
                mVarA.s(5004770);
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                objN = mVarA.N();
                if (z) {
                    objN = new a(bVar3);
                    mVarA.G(objN);
                } else {
                    objN = new a(bVar3);
                    mVarA.G(objN);
                }
                function2 = (Function2) objN;
                mVarA.q();
            }
            mVarA.q();
            if (bVar3 != null) {
                eVarB = og0.d.b(eVar3, bVar3);
            } else {
                eVarB = eVar3;
            }
            g3 g3Var6 = g3Var3;
            h(eVar4, eVarB, g3Var6, function2, mVarA, i4 & 896, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            bVar4 = bVar3;
            eVar5 = eVar3;
            g3Var4 = g3Var6;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.q(eVar, eVar5, g3Var4, bVar4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void j(@NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable g3 g3Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        final g3 g3Var2;
        Intrinsics.checkNotNullParameter(str, "content");
        n1.m mVarA = mVar.A(-708519294);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.changed(g3Var)) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i3 & 147) == 146 && mVarA.b()) {
            mVarA.n();
            eVar2 = eVar;
            g3Var2 = g3Var;
        } else {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if (i4 != 0) {
                    eVar = androidx.compose.ui.e.a;
                }
                if ((i2 & 4) != 0) {
                    g3Var = ((p001qg0.i0) mVarA.l(w2.O())).getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                    i3 &= -897;
                }
            } else {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            androidx.compose.ui.e eVar3 = eVar;
            g3 g3Var3 = g3Var;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-708519294, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:48)");
            }
            i(new j3.e(str, (List) null, 2, (DefaultConstructorMarker) null), eVar3, g3Var3, null, mVarA, i3 & 1008, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
            g3Var2 = g3Var3;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.n0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.l(str, eVar2, g3Var2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x016c  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    public static final void k(@NotNull final String str, @NotNull final ro0.a aVar, @NotNull final g3 g3Var, @Nullable androidx.compose.ui.e eVar, @Nullable qo0.a aVar2, @Nullable j3.b bVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        qo0.a aVar3;
        int i5;
        j3.b bVar2;
        int i6;
        androidx.compose.ui.e eVar3;
        qo0.a aVar4;
        ro0.a aVarA;
        final androidx.compose.ui.e eVar4;
        final qo0.a aVar5;
        final j3.b bVar3;
        w3 w3VarC;
        int i7;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(g3Var, ComposeSessionReplayConstants.CSS.STYLE);
        n1.m mVarA = mVar.A(150337670);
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
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    aVar3 = aVar2;
                    if (mVarA.changed(aVar3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        bVar2 = bVar;
                        if (mVarA.changed(bVar2)) {
                            i7 = 131072;
                        }
                        i3 |= i7;
                    } else {
                        bVar2 = bVar;
                    }
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i7;
                } else {
                    bVar2 = bVar;
                }
                i6 = i3;
                if ((74899 & i6) == 74898 || !mVarA.b()) {
                    mVarA.Q();
                    if ((i & 1) != 0 || mVarA.p()) {
                        if (i8 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i4 != 0) {
                            aVar4 = null;
                        } else {
                            aVar4 = aVar3;
                        }
                        if ((i2 & 32) != 0) {
                            j3.b bVarB = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                            mVarA = mVarA;
                            i6 &= -458753;
                            bVar2 = bVarB;
                        }
                        eVar2 = eVar3;
                        aVar3 = aVar4;
                    } else {
                        mVarA.n();
                        if ((i2 & 32) != 0) {
                            i6 &= -458753;
                        }
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                    }
                    if (aVar3 != null || (aVarA = ro0.d.a(aVar, aVar3)) == null) {
                        aVarA = aVar;
                    }
                    j3.e.b bVar4 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                    bVar4.w(g3Var.P());
                    j3.a.f(bVar4, str, aVarA, bVar2);
                    bVar4.r();
                    eVar4 = eVar2;
                    i(bVar4.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    mVarA.n();
                    eVar4 = eVar2;
                }
                aVar5 = aVar3;
                bVar3 = bVar2;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.o0
                        public final Object invoke(Object obj, Object obj2) {
                            return u0.p(str, aVar, g3Var, eVar4, aVar5, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            aVar3 = aVar2;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    bVar2 = bVar;
                    if (mVarA.changed(bVar2)) {
                        i7 = 131072;
                    }
                    i3 |= i7;
                } else {
                    bVar2 = bVar;
                }
                i7 = Streams.DEFAULT_BUFFER_SIZE;
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            i6 = i3;
            if ((74899 & i6) == 74898) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB2 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB2;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                } else {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB3 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB3;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                j3.e.b bVar5 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar5.w(g3Var.P());
                j3.a.f(bVar5, str, aVarA, bVar2);
                bVar5.r();
                eVar4 = eVar2;
                i(bVar5.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB4 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB4;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                } else {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB5 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB5;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                j3.e.b bVar6 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar6.w(g3Var.P());
                j3.a.f(bVar6, str, aVarA, bVar2);
                bVar6.r();
                eVar4 = eVar2;
                i(bVar6.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            aVar5 = aVar3;
            bVar3 = bVar2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.p(str, aVar, g3Var, eVar4, aVar5, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                aVar3 = aVar2;
                if (mVarA.changed(aVar3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    bVar2 = bVar;
                    if (mVarA.changed(bVar2)) {
                        i7 = 131072;
                    }
                    i3 |= i7;
                } else {
                    bVar2 = bVar;
                }
                i7 = Streams.DEFAULT_BUFFER_SIZE;
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            i6 = i3;
            if ((74899 & i6) == 74898) {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB6 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB6;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                } else {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB7 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB7;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                j3.e.b bVar7 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar7.w(g3Var.P());
                j3.a.f(bVar7, str, aVarA, bVar2);
                bVar7.r();
                eVar4 = eVar2;
                i(bVar7.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.Q();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB8 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB8;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                } else {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        j3.b bVarB9 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                        mVarA = mVarA;
                        i6 &= -458753;
                        bVar2 = bVarB9;
                    }
                    eVar2 = eVar3;
                    aVar3 = aVar4;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                j3.e.b bVar8 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar8.w(g3Var.P());
                j3.a.f(bVar8, str, aVarA, bVar2);
                bVar8.r();
                eVar4 = eVar2;
                i(bVar8.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            aVar5 = aVar3;
            bVar3 = bVar2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mg0.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.p(str, aVar, g3Var, eVar4, aVar5, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        aVar3 = aVar2;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                bVar2 = bVar;
                if (mVarA.changed(bVar2)) {
                    i7 = 131072;
                }
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            i7 = Streams.DEFAULT_BUFFER_SIZE;
            i3 |= i7;
        } else {
            bVar2 = bVar;
        }
        i6 = i3;
        if ((74899 & i6) == 74898) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    j3.b bVarB10 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    mVarA = mVarA;
                    i6 &= -458753;
                    bVar2 = bVarB10;
                }
                eVar2 = eVar3;
                aVar3 = aVar4;
            } else {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    j3.b bVarB11 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    mVarA = mVarA;
                    i6 &= -458753;
                    bVar2 = bVarB11;
                }
                eVar2 = eVar3;
                aVar3 = aVar4;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
            }
            if (aVar3 != null) {
                aVarA = aVar;
            } else {
                aVarA = aVar;
            }
            j3.e.b bVar9 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar9.w(g3Var.P());
            j3.a.f(bVar9, str, aVarA, bVar2);
            bVar9.r();
            eVar4 = eVar2;
            i(bVar9.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    j3.b bVarB12 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    mVarA = mVarA;
                    i6 &= -458753;
                    bVar2 = bVarB12;
                }
                eVar2 = eVar3;
                aVar3 = aVar4;
            } else {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    j3.b bVarB13 = c3.b(null, null, null, null, null, null, mVarA, 0, 63);
                    mVarA = mVarA;
                    i6 &= -458753;
                    bVar2 = bVarB13;
                }
                eVar2 = eVar3;
                aVar3 = aVar4;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
            }
            if (aVar3 != null) {
                aVarA = aVar;
            } else {
                aVarA = aVar;
            }
            j3.e.b bVar10 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar10.w(g3Var.P());
            j3.a.f(bVar10, str, aVarA, bVar2);
            bVar10.r();
            eVar4 = eVar2;
            i(bVar10.x(), eVar4, g3Var, null, mVarA, ((i6 >> 6) & 112) | (i6 & 896), 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        aVar5 = aVar3;
        bVar3 = bVar2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mg0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.p(str, aVar, g3Var, eVar4, aVar5, bVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, androidx.compose.ui.e eVar, g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        j(str, eVar, g3Var, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(p001qg0.z zVar, x2.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "it");
        x2.r rVarQ = rVar.Q();
        if (rVarQ != null) {
            zVar.d(x3.s.d(rVarQ.a()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(b2 b2Var, Function2 function2, long j, b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "it");
        b2Var.setValue(b3Var);
        if (function2 != null) {
            function2.invoke(b3Var, androidx.compose.ui.graphics.i0.m(j));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(j3.e eVar, androidx.compose.ui.e eVar2, g3 g3Var, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        h(eVar, eVar2, g3Var, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, ro0.a aVar, g3 g3Var, androidx.compose.ui.e eVar, qo0.a aVar2, j3.b bVar, int i, int i2, n1.m mVar, int i3) {
        k(str, aVar, g3Var, eVar, aVar2, bVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(j3.e eVar, androidx.compose.ui.e eVar2, g3 g3Var, og0.b bVar, int i, int i2, n1.m mVar, int i3) {
        i(eVar, eVar2, g3Var, bVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlaceholderConfig r(p001qg0.l lVar, p001qg0.z zVar) {
        return lVar.c(zVar.getDensity(), zVar.b(), zVar.a());
    }

    private static final PlaceholderConfig s(v4<PlaceholderConfig> v4Var) {
        return (PlaceholderConfig) v4Var.getValue();
    }

    @NotNull
    public static final d2 t(@NotNull PlaceholderConfig placeholderConfig, @NotNull p001qg0.l lVar, @NotNull p001qg0.z zVar) {
        Intrinsics.checkNotNullParameter(placeholderConfig, "placeholderState");
        Intrinsics.checkNotNullParameter(lVar, "transformer");
        Intrinsics.checkNotNullParameter(zVar, "imageState");
        return new d2(new j3.j0(x3.w.h(Float.intBitsToFloat((int) (placeholderConfig.getSize() >> 32))), x3.w.h(Float.intBitsToFloat((int) (placeholderConfig.getSize() & 4294967295L))), placeholderConfig.getVerticalAlign(), (DefaultConstructorMarker) null), v1.v.c(1076257268, true, new b(lVar, zVar)));
    }
}
