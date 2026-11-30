package gh0;

import androidx.compose.foundation.d1;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.u2;
import g3.v2;
import g3.z2;
import java.util.List;
import java.util.Map;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import kotlin.ImageData;
import kotlin.Metadata;
import kotlin.PlaceholderConfig;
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
import o0.d2;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$¨\u0006%²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, d2 = {MMEConstants.EMPTY, "content", "Landroidx/compose/ui/Modifier;", "modifier", "Lg3/z2;", "style", MMEConstants.EMPTY, "j", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lg3/z2;Landroidx/compose/runtime/Composer;II)V", "Loo0/a;", "node", "Lno0/a;", "contentChildType", "Ldh0/b;", "annotatorSettings", "k", "(Ljava/lang/String;Loo0/a;Lg3/z2;Landroidx/compose/ui/Modifier;Lno0/a;Ldh0/b;Landroidx/compose/runtime/Composer;II)V", "Lg3/e;", "Lih0/b;", "extendedSpans", "h", "(Lg3/e;Landroidx/compose/ui/Modifier;Lg3/z2;Lih0/b;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function2;", "Lg3/u2;", "Landroidx/compose/ui/graphics/i0;", "onTextLayout", "i", "(Lg3/e;Landroidx/compose/ui/Modifier;Lg3/z2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lkh0/k0;", "placeholderState", "Lkh0/l;", "transformer", "Lkh0/z;", "imageState", "Lo0/d2;", "t", "(Lkh0/k0;Lkh0/l;Lkh0/z;)Lo0/d2;", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,194:1\n75#2:195\n75#2:198\n75#2:199\n75#2:212\n75#2:213\n75#2:214\n75#2:215\n75#2:216\n1#3:196\n1565#4:197\n1247#5,6:200\n1247#5,6:206\n1247#5,6:217\n1247#5,6:223\n1247#5,6:229\n1247#5,6:235\n1247#5,6:241\n57#6:247\n61#6:250\n60#7:248\n70#7:251\n22#8:249\n22#8:252\n85#9:253\n*S KotlinDebug\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt\n*L\n48#1:195\n80#1:198\n81#1:199\n113#1:212\n116#1:213\n117#1:214\n118#1:215\n119#1:216\n63#1:197\n85#1:200,6\n94#1:206,6\n121#1:217,6\n124#1:223,6\n137#1:229,6\n148#1:235,6\n157#1:241,6\n172#1:247\n173#1:250\n172#1:248\n173#1:251\n172#1:249\n173#1:252\n124#1:253\n*E\n"})
public final class u0 {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class a implements Function2<u2, androidx.compose.ui.graphics.i0, Unit> {
        final /* synthetic */ ih0.b a;

        a(ih0.b bVar) {
            this.a = bVar;
        }

        public final void a(u2 u2Var, androidx.compose.ui.graphics.i0 i0Var) {
            Intrinsics.checkNotNullParameter(u2Var, "layoutResult");
            this.a.d(u2Var, i0Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((u2) obj, (androidx.compose.ui.graphics.i0) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt$createImageInlineTextContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,194:1\n1247#2,6:195\n*S KotlinDebug\n*F\n+ 1 MarkdownText.kt\ncom/mikepenz/markdown/compose/elements/MarkdownTextKt$createImageInlineTextContent$1\n*L\n179#1:195,6\n*E\n"})
    static final class b implements Function3<String, Composer, Integer, Unit> {
        final /* synthetic */ kotlin.l a;
        final /* synthetic */ kotlin.z b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MMEConstants.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442})
        @DebugMetadata(c = "com.mikepenz.markdown.compose.elements.MarkdownTextKt$createImageInlineTextContent$1$1$1$1", f = "MarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ kotlin.z k;
            final /* synthetic */ long l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(kotlin.z zVar, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = zVar;
                this.l = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, this.l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.k.c(this.l);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(kotlin.l lVar, kotlin.z zVar) {
            this.a = lVar;
            this.b = zVar;
        }

        public final void a(String str, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(str, "link");
            if ((i & 6) == 0) {
                i2 = (composer.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1076257268, i2, -1, "com.mikepenz.markdown.compose.elements.createImageInlineTextContent.<anonymous> (MarkdownText.kt:176)");
            }
            ImageData imageDataA = this.a.a(str, composer, i2 & 14);
            if (imageDataA != null) {
                kotlin.l lVar = this.a;
                kotlin.z zVar = this.b;
                long jC = lVar.c(imageDataA.getPainter(), composer, 0);
                e2.k kVarC = e2.k.c(jC);
                composer.v(-1633490746);
                boolean zR = composer.R(zVar) | composer.A(jC);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new a(zVar, jC, null);
                    composer.I(objO);
                }
                composer.t();
                k1.q0.g(kVarC, (Function2) objO, composer, 0);
                d1.c(imageDataA.getPainter(), imageDataA.getContentDescription(), imageDataA.getModifier(), imageDataA.getAlignment(), imageDataA.getContentScale(), imageDataA.getAlpha(), imageDataA.getColorFilter(), composer, 0, 0);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((String) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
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
    public static final void h(final g3.e eVar, Modifier modifier, z2 z2Var, ih0.b bVar, Composer composer, final int i, final int i2) {
        int i3;
        z2 z2Var2;
        ih0.b bVar2;
        Modifier modifier2;
        z2 text;
        int i4;
        ih0.b bVar3;
        g3.e eVar2;
        Modifier modifierB;
        final ih0.b bVar4;
        final Modifier modifier3;
        final z2 z2Var3;
        boolean z;
        Object objO;
        boolean z2;
        Object objO2;
        Intrinsics.checkNotNullParameter(eVar, "content");
        Composer composerD = composer.D(-2055272358);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                z2Var2 = z2Var;
                int i6 = composerD.changed(z2Var2) ? 256 : 128;
                i3 |= i6;
            } else {
                z2Var2 = z2Var;
            }
            i3 |= i6;
        } else {
            z2Var2 = z2Var;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bVar2 = bVar;
                int i7 = composerD.changed(bVar2) ? 2048 : 1024;
                i3 |= i7;
            } else {
                bVar2 = bVar;
            }
            i3 |= i7;
        } else {
            bVar2 = bVar;
        }
        if ((i3 & 1171) == 1170 && composerD.c()) {
            composerD.r();
            modifier3 = modifier;
            z2Var3 = z2Var2;
            bVar4 = bVar2;
        } else {
            composerD.S();
            Function2 function2 = null;
            if ((i & 1) == 0 || composerD.s()) {
                modifier2 = i5 != 0 ? Modifier.a : modifier;
                if ((i2 & 4) != 0) {
                    text = ((kotlin.i0) composerD.p(g2.O())).getText();
                    i3 &= -897;
                } else {
                    text = z2Var2;
                }
                if ((i2 & 8) != 0) {
                    Function2<Composer, Integer, ih0.b> function2A = ((kotlin.x) composerD.p(g2.L())).a();
                    ih0.b bVar5 = function2A == null ? null : (ih0.b) function2A.invoke(composerD, 0);
                    i4 = i3 & (-7169);
                    bVar3 = bVar5;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-2055272358, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:81)");
                }
                composerD.v(568231817);
                if (bVar3 != null) {
                    composerD.v(5004770);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = composerD.O();
                    if (z2 || objO2 == Composer.a.a()) {
                        objO2 = bVar3.b(eVar);
                        composerD.I(objO2);
                    }
                    eVar2 = (g3.e) objO2;
                    composerD.t();
                } else {
                    eVar2 = eVar;
                }
                composerD.t();
                composerD.v(568240573);
                if (bVar3 != null) {
                    composerD.v(5004770);
                    z = (((i4 & 7168) ^ 3072) <= 2048 && composerD.changed(bVar3)) || (i4 & 3072) == 2048;
                    objO = composerD.O();
                    if (z || objO == Composer.a.a()) {
                        objO = new a(bVar3);
                        composerD.I(objO);
                    }
                    function2 = (Function2) objO;
                    composerD.t();
                }
                composerD.t();
                if (bVar3 != null) {
                    modifierB = ih0.d.b(modifier2, bVar3);
                } else {
                    modifierB = modifier2;
                }
                z2 z2Var4 = text;
                i(eVar2, modifierB, z2Var4, function2, composerD, i4 & 896, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                bVar4 = bVar3;
                modifier3 = modifier2;
                z2Var3 = z2Var4;
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                modifier2 = modifier;
                text = z2Var2;
            }
            i4 = i3;
            bVar3 = bVar2;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2055272358, i4, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:81)");
            }
            composerD.v(568231817);
            if (bVar3 != null) {
                composerD.v(5004770);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2) {
                    objO2 = bVar3.b(eVar);
                    composerD.I(objO2);
                } else {
                    objO2 = bVar3.b(eVar);
                    composerD.I(objO2);
                }
                eVar2 = (g3.e) objO2;
                composerD.t();
            } else {
                eVar2 = eVar;
            }
            composerD.t();
            composerD.v(568240573);
            if (bVar3 != null) {
                composerD.v(5004770);
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                objO = composerD.O();
                if (z) {
                    objO = new a(bVar3);
                    composerD.I(objO);
                } else {
                    objO = new a(bVar3);
                    composerD.I(objO);
                }
                function2 = (Function2) objO;
                composerD.t();
            }
            composerD.t();
            if (bVar3 != null) {
                modifierB = ih0.d.b(modifier2, bVar3);
            } else {
                modifierB = modifier2;
            }
            z2 z2Var5 = text;
            i(eVar2, modifierB, z2Var5, function2, composerD, i4 & 896, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            bVar4 = bVar3;
            modifier3 = modifier2;
            z2Var3 = z2Var5;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.q(eVar, modifier3, z2Var3, bVar4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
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
    public static final void i(final g3.e eVar, Modifier modifier, z2 z2Var, final Function2<? super u2, ? super androidx.compose.ui.graphics.i0, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        z2 text;
        int i4;
        Modifier modifier3;
        int i5;
        Modifier modifier4;
        final long text2;
        kotlin.n nVar;
        final kotlin.l lVar;
        kotlin.c0 c0Var;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        final kotlin.z zVarA;
        boolean zChanged;
        Object objO2;
        n3 n3Var;
        boolean zR;
        Object objO3;
        Modifier modifierA;
        Object objO4;
        boolean z;
        boolean zA;
        Object objO5;
        Composer composer2;
        final z2 z2Var2;
        final Modifier modifier5;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(eVar, "content");
        Composer composerD = composer.D(662911472);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    text = z2Var;
                    int i7 = composerD.changed(text) ? 256 : 128;
                    i3 |= i7;
                } else {
                    text = z2Var;
                }
                i3 |= i7;
            } else {
                text = z2Var;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerD.R(function2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !composerD.c()) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        Modifier modifier6 = modifier3;
                        i5 = i3 & (-897);
                        modifier4 = modifier6;
                        text = ((kotlin.i0) composerD.p(g2.O())).getText();
                    } else {
                        Modifier modifier7 = modifier3;
                        i5 = i3;
                        modifier4 = modifier7;
                    }
                } else {
                    composerD.r();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    i5 = i3;
                    modifier4 = modifier2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
                }
                text2 = ((kotlin.u) composerD.p(g2.I())).getText();
                nVar = (kotlin.n) composerD.p(g2.G());
                lVar = (kotlin.l) composerD.p(g2.F());
                c0Var = (kotlin.c0) composerD.p(g2.M());
                composerD.v(1849434622);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                composerD.t();
                zVarA = kotlin.b0.a(composerD, 0);
                composerD.v(5004770);
                zChanged = composerD.changed(zVarA);
                objO2 = composerD.O();
                if (zChanged || objO2 == aVar.a()) {
                    objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: gh0.q0
                        public final Object invoke() {
                            return u0.r(lVar, zVarA);
                        }
                    });
                    composerD.I(objO2);
                }
                n3Var = (n3) objO2;
                composerD.t();
                composerD.v(5004770);
                zR = composerD.R(zVarA);
                objO3 = composerD.O();
                if (zR || objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: gh0.r0
                        public final Object invoke(Object obj) {
                            return u0.m(zVarA, (u2.r) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composerD.t();
                modifierA = androidx.compose.ui.layout.q.a(modifier4, (Function1) objO3);
                if (s(n3Var).getAnimate()) {
                    modifierA = (Modifier) nVar.a().invoke(modifierA);
                }
                composerD.v(1849434622);
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(n3Var), lVar, zVarA))));
                    composerD.I(objO4);
                }
                Map map = (Map) objO4;
                composerD.t();
                composerD.v(-1746271574);
                if ((i5 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                zA = composerD.A(text2) | z;
                objO5 = composerD.O();
                if (zA || objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: gh0.s0
                        public final Object invoke(Object obj) {
                            return u0.n(o1Var, function2, text2, (u2) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                composerD.t();
                int i8 = (i5 & 14) | ((i5 >> 3) & 112);
                composer2 = composerD;
                Modifier modifier8 = modifier4;
                z2 z2Var3 = text;
                hh0.d.e(eVar, z2Var3, modifierA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map, (Function1) objO5, composer2, i8, 0, 65528);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z2Var2 = z2Var3;
                modifier5 = modifier8;
            } else {
                composerD.r();
                composer2 = composerD;
                modifier5 = modifier2;
                z2Var2 = text;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.t0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.o(eVar, modifier5, z2Var2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                text = z2Var;
                if (composerD.changed(text)) {
                }
                i3 |= i7;
            } else {
                text = z2Var;
            }
            i3 |= i7;
        } else {
            text = z2Var;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerD.R(function2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    Modifier modifier9 = modifier3;
                    i5 = i3 & (-897);
                    modifier4 = modifier9;
                    text = ((kotlin.i0) composerD.p(g2.O())).getText();
                } else {
                    Modifier modifier10 = modifier3;
                    i5 = i3;
                    modifier4 = modifier10;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    Modifier modifier11 = modifier3;
                    i5 = i3 & (-897);
                    modifier4 = modifier11;
                    text = ((kotlin.i0) composerD.p(g2.O())).getText();
                } else {
                    Modifier modifier12 = modifier3;
                    i5 = i3;
                    modifier4 = modifier12;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
            }
            text2 = ((kotlin.u) composerD.p(g2.I())).getText();
            nVar = (kotlin.n) composerD.p(g2.G());
            lVar = (kotlin.l) composerD.p(g2.F());
            c0Var = (kotlin.c0) composerD.p(g2.M());
            composerD.v(1849434622);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            composerD.t();
            zVarA = kotlin.b0.a(composerD, 0);
            composerD.v(5004770);
            zChanged = composerD.changed(zVarA);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: gh0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                composerD.I(objO2);
            } else {
                objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: gh0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                composerD.I(objO2);
            }
            n3Var = (n3) objO2;
            composerD.t();
            composerD.v(5004770);
            zR = composerD.R(zVarA);
            objO3 = composerD.O();
            if (zR) {
                objO3 = new Function1() { // from class: gh0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (u2.r) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: gh0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (u2.r) obj);
                    }
                };
                composerD.I(objO3);
            }
            composerD.t();
            modifierA = androidx.compose.ui.layout.q.a(modifier4, (Function1) objO3);
            if (s(n3Var).getAnimate()) {
                modifierA = (Modifier) nVar.a().invoke(modifierA);
            }
            composerD.v(1849434622);
            objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(n3Var), lVar, zVarA))));
                composerD.I(objO4);
            }
            Map map2 = (Map) objO4;
            composerD.t();
            composerD.v(-1746271574);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            zA = composerD.A(text2) | z;
            objO5 = composerD.O();
            if (zA) {
                objO5 = new Function1() { // from class: gh0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(o1Var, function2, text2, (u2) obj);
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: gh0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(o1Var, function2, text2, (u2) obj);
                    }
                };
                composerD.I(objO5);
            }
            composerD.t();
            int i9 = (i5 & 14) | ((i5 >> 3) & 112);
            composer2 = composerD;
            Modifier modifier13 = modifier4;
            z2 z2Var4 = text;
            hh0.d.e(eVar, z2Var4, modifierA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map2, (Function1) objO5, composer2, i9, 0, 65528);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z2Var2 = z2Var4;
            modifier5 = modifier13;
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    Modifier modifier14 = modifier3;
                    i5 = i3 & (-897);
                    modifier4 = modifier14;
                    text = ((kotlin.i0) composerD.p(g2.O())).getText();
                } else {
                    Modifier modifier15 = modifier3;
                    i5 = i3;
                    modifier4 = modifier15;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    Modifier modifier16 = modifier3;
                    i5 = i3 & (-897);
                    modifier4 = modifier16;
                    text = ((kotlin.i0) composerD.p(g2.O())).getText();
                } else {
                    Modifier modifier17 = modifier3;
                    i5 = i3;
                    modifier4 = modifier17;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(662911472, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:114)");
            }
            text2 = ((kotlin.u) composerD.p(g2.I())).getText();
            nVar = (kotlin.n) composerD.p(g2.G());
            lVar = (kotlin.l) composerD.p(g2.F());
            c0Var = (kotlin.c0) composerD.p(g2.M());
            composerD.v(1849434622);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            composerD.t();
            zVarA = kotlin.b0.a(composerD, 0);
            composerD.v(5004770);
            zChanged = composerD.changed(zVarA);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: gh0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                composerD.I(objO2);
            } else {
                objO2 = androidx.compose.runtime.d0.e(new Function0() { // from class: gh0.q0
                    public final Object invoke() {
                        return u0.r(lVar, zVarA);
                    }
                });
                composerD.I(objO2);
            }
            n3Var = (n3) objO2;
            composerD.t();
            composerD.v(5004770);
            zR = composerD.R(zVarA);
            objO3 = composerD.O();
            if (zR) {
                objO3 = new Function1() { // from class: gh0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (u2.r) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: gh0.r0
                    public final Object invoke(Object obj) {
                        return u0.m(zVarA, (u2.r) obj);
                    }
                };
                composerD.I(objO3);
            }
            composerD.t();
            modifierA = androidx.compose.ui.layout.q.a(modifier4, (Function1) objO3);
            if (s(n3Var).getAnimate()) {
                modifierA = (Modifier) nVar.a().invoke(modifierA);
            }
            composerD.v(1849434622);
            objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = MapsKt.plus(c0Var.a(), MapsKt.mapOf(TuplesKt.to("MARKDOWN_IMAGE_URL", t(s(n3Var), lVar, zVarA))));
                composerD.I(objO4);
            }
            Map map3 = (Map) objO4;
            composerD.t();
            composerD.v(-1746271574);
            if ((i5 & 7168) == 2048) {
                z = true;
            } else {
                z = false;
            }
            zA = composerD.A(text2) | z;
            objO5 = composerD.O();
            if (zA) {
                objO5 = new Function1() { // from class: gh0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(o1Var, function2, text2, (u2) obj);
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: gh0.s0
                    public final Object invoke(Object obj) {
                        return u0.n(o1Var, function2, text2, (u2) obj);
                    }
                };
                composerD.I(objO5);
            }
            composerD.t();
            int i10 = (i5 & 14) | ((i5 >> 3) & 112);
            composer2 = composerD;
            Modifier modifier18 = modifier4;
            z2 z2Var5 = text;
            hh0.d.e(eVar, z2Var5, modifierA, 0L, 0L, null, null, null, 0L, null, 0, 0L, 0, false, 0, 0, map3, (Function1) objO5, composer2, i10, 0, 65528);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z2Var2 = z2Var5;
            modifier5 = modifier18;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.o(eVar, modifier5, z2Var2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void j(final String str, Modifier modifier, z2 z2Var, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        final z2 z2Var2;
        Intrinsics.checkNotNullParameter(str, "content");
        Composer composerD = composer.D(-708519294);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerD.changed(z2Var)) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerD.c()) {
            composerD.r();
            modifier2 = modifier;
            z2Var2 = z2Var;
        } else {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if (i4 != 0) {
                    modifier = Modifier.a;
                }
                if ((i2 & 4) != 0) {
                    z2Var = ((kotlin.i0) composerD.p(g2.O())).getText();
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            Modifier modifier3 = modifier;
            z2 z2Var3 = z2Var;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-708519294, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:48)");
            }
            h(new g3.e(str, (List) null, 2, (DefaultConstructorMarker) null), modifier3, z2Var3, null, composerD, i3 & 1008, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier3;
            z2Var2 = z2Var3;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.n0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.l(str, modifier2, z2Var2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final void k(final String str, final oo0.a aVar, final z2 z2Var, Modifier modifier, no0.a aVar2, g3.b bVar, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        no0.a aVar3;
        int i5;
        g3.b bVar2;
        int i6;
        Modifier modifier3;
        no0.a aVar4;
        oo0.a aVarA;
        final Modifier modifier4;
        final no0.a aVar5;
        final g3.b bVar3;
        d3 d3VarF;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(150337670);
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
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    aVar3 = aVar2;
                    if (composerD.changed(aVar3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        bVar2 = bVar;
                        int i8 = composerD.changed(bVar2) ? 131072 : 65536;
                        i3 |= i8;
                    } else {
                        bVar2 = bVar;
                    }
                    i3 |= i8;
                } else {
                    bVar2 = bVar;
                }
                i6 = i3;
                if ((74899 & i6) == 74898 || !composerD.c()) {
                    composerD.S();
                    if ((i & 1) != 0 || composerD.s()) {
                        if (i7 != 0) {
                            modifier3 = Modifier.a;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i4 != 0) {
                            aVar4 = null;
                        } else {
                            aVar4 = aVar3;
                        }
                        if ((i2 & 32) != 0) {
                            g3.b bVarB = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                            composerD = composerD;
                            i6 &= -458753;
                            bVar2 = bVarB;
                        }
                        modifier2 = modifier3;
                        aVar3 = aVar4;
                    } else {
                        composerD.r();
                        if ((i2 & 32) != 0) {
                            i6 &= -458753;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                    }
                    if (aVar3 != null || (aVarA = oo0.d.a(aVar, aVar3)) == null) {
                        aVarA = aVar;
                    }
                    g3.e.b bVar4 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                    bVar4.v(z2Var.P());
                    g3.a.f(bVar4, str, aVarA, bVar2);
                    bVar4.q();
                    modifier4 = modifier2;
                    h(bVar4.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                    modifier4 = modifier2;
                }
                aVar5 = aVar3;
                bVar3 = bVar2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.o0
                        public final Object invoke(Object obj, Object obj2) {
                            return u0.p(str, aVar, z2Var, modifier4, aVar5, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            aVar3 = aVar2;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    bVar2 = bVar;
                    if (composerD.changed(bVar2)) {
                    }
                    i3 |= i8;
                } else {
                    bVar2 = bVar;
                }
                i3 |= i8;
            } else {
                bVar2 = bVar;
            }
            i6 = i3;
            if ((74899 & i6) == 74898) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB2 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB2;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB3 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB3;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                g3.e.b bVar5 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar5.v(z2Var.P());
                g3.a.f(bVar5, str, aVarA, bVar2);
                bVar5.q();
                modifier4 = modifier2;
                h(bVar5.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB4 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB4;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB5 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB5;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                g3.e.b bVar6 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar6.v(z2Var.P());
                g3.a.f(bVar6, str, aVarA, bVar2);
                bVar6.q();
                modifier4 = modifier2;
                h(bVar6.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            aVar5 = aVar3;
            bVar3 = bVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.p(str, aVar, z2Var, modifier4, aVar5, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                aVar3 = aVar2;
                if (composerD.changed(aVar3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    bVar2 = bVar;
                    if (composerD.changed(bVar2)) {
                    }
                    i3 |= i8;
                } else {
                    bVar2 = bVar;
                }
                i3 |= i8;
            } else {
                bVar2 = bVar;
            }
            i6 = i3;
            if ((74899 & i6) == 74898) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB6 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB6;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB7 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB7;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                g3.e.b bVar7 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar7.v(z2Var.P());
                g3.a.f(bVar7, str, aVarA, bVar2);
                bVar7.q();
                modifier4 = modifier2;
                h(bVar7.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB8 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB8;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        aVar4 = null;
                    } else {
                        aVar4 = aVar3;
                    }
                    if ((i2 & 32) != 0) {
                        g3.b bVarB9 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                        composerD = composerD;
                        i6 &= -458753;
                        bVar2 = bVarB9;
                    }
                    modifier2 = modifier3;
                    aVar3 = aVar4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
                }
                if (aVar3 != null) {
                    aVarA = aVar;
                } else {
                    aVarA = aVar;
                }
                g3.e.b bVar8 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar8.v(z2Var.P());
                g3.a.f(bVar8, str, aVarA, bVar2);
                bVar8.q();
                modifier4 = modifier2;
                h(bVar8.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            aVar5 = aVar3;
            bVar3 = bVar2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: gh0.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return u0.p(str, aVar, z2Var, modifier4, aVar5, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        aVar3 = aVar2;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                bVar2 = bVar;
                if (composerD.changed(bVar2)) {
                }
                i3 |= i8;
            } else {
                bVar2 = bVar;
            }
            i3 |= i8;
        } else {
            bVar2 = bVar;
        }
        i6 = i3;
        if ((74899 & i6) == 74898) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    g3.b bVarB10 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    composerD = composerD;
                    i6 &= -458753;
                    bVar2 = bVarB10;
                }
                modifier2 = modifier3;
                aVar3 = aVar4;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    g3.b bVarB11 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    composerD = composerD;
                    i6 &= -458753;
                    bVar2 = bVarB11;
                }
                modifier2 = modifier3;
                aVar3 = aVar4;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
            }
            if (aVar3 != null) {
                aVarA = aVar;
            } else {
                aVarA = aVar;
            }
            g3.e.b bVar9 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar9.v(z2Var.P());
            g3.a.f(bVar9, str, aVarA, bVar2);
            bVar9.q();
            modifier4 = modifier2;
            h(bVar9.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.S();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    g3.b bVarB12 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    composerD = composerD;
                    i6 &= -458753;
                    bVar2 = bVarB12;
                }
                modifier2 = modifier3;
                aVar3 = aVar4;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                if ((i2 & 32) != 0) {
                    g3.b bVarB13 = v2.b(null, null, null, null, null, null, composerD, 0, 63);
                    composerD = composerD;
                    i6 &= -458753;
                    bVar2 = bVarB13;
                }
                modifier2 = modifier3;
                aVar3 = aVar4;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(150337670, i6, -1, "com.mikepenz.markdown.compose.elements.MarkdownText (MarkdownText.kt:60)");
            }
            if (aVar3 != null) {
                aVarA = aVar;
            } else {
                aVarA = aVar;
            }
            g3.e.b bVar10 = new g3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar10.v(z2Var.P());
            g3.a.f(bVar10, str, aVarA, bVar2);
            bVar10.q();
            modifier4 = modifier2;
            h(bVar10.w(), modifier4, z2Var, null, composerD, ((i6 >> 6) & 112) | (i6 & 896), 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        aVar5 = aVar3;
        bVar3 = bVar2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return u0.p(str, aVar, z2Var, modifier4, aVar5, bVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, Modifier modifier, z2 z2Var, int i, int i2, Composer composer, int i3) {
        j(str, modifier, z2Var, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(kotlin.z zVar, u2.r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "it");
        u2.r rVarN = rVar.N();
        if (rVarN != null) {
            zVar.d(u3.s.d(rVarN.a()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(o1 o1Var, Function2 function2, long j, u2 u2Var) {
        Intrinsics.checkNotNullParameter(u2Var, "it");
        o1Var.setValue(u2Var);
        if (function2 != null) {
            function2.invoke(u2Var, androidx.compose.ui.graphics.i0.l(j));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(g3.e eVar, Modifier modifier, z2 z2Var, Function2 function2, int i, int i2, Composer composer, int i3) {
        i(eVar, modifier, z2Var, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, oo0.a aVar, z2 z2Var, Modifier modifier, no0.a aVar2, g3.b bVar, int i, int i2, Composer composer, int i3) {
        k(str, aVar, z2Var, modifier, aVar2, bVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(g3.e eVar, Modifier modifier, z2 z2Var, ih0.b bVar, int i, int i2, Composer composer, int i3) {
        h(eVar, modifier, z2Var, bVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlaceholderConfig r(kotlin.l lVar, kotlin.z zVar) {
        return lVar.b(zVar.getDensity(), zVar.b(), zVar.a());
    }

    private static final PlaceholderConfig s(n3<PlaceholderConfig> n3Var) {
        return (PlaceholderConfig) n3Var.getValue();
    }

    public static final d2 t(PlaceholderConfig placeholderConfig, kotlin.l lVar, kotlin.z zVar) {
        Intrinsics.checkNotNullParameter(placeholderConfig, "placeholderState");
        Intrinsics.checkNotNullParameter(lVar, "transformer");
        Intrinsics.checkNotNullParameter(zVar, "imageState");
        return new d2(new g3.e0(u3.w.e(Float.intBitsToFloat((int) (placeholderConfig.getSize() >> 32))), u3.w.e(Float.intBitsToFloat((int) (placeholderConfig.getSize() & 4294967295L))), placeholderConfig.getVerticalAlign(), (DefaultConstructorMarker) null), s1.v.c(1076257268, true, new b(lVar, zVar)));
    }
}
