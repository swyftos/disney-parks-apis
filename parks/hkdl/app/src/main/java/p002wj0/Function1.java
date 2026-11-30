package p002wj0;

import android.os.Bundle;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import b3.h;
import c0.f2;
import c0.l0;
import ck0.d2;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.twobigears.audio360.AudioEngine;
import java.io.File;
import java.util.List;
import k0.d1;
import k0.h1;
import k0.o;
import k0.r0;
import k1.ImmersibleScreenScope;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.p0;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import q2.a0;
import q2.j0;
import q2.t0;
import s1.v;
import u2.d0;
import y1.e;

/* JADX INFO: renamed from: wj0.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aZ\u0010\u000e\u001a\u00020\u00052#\u0010\u0006\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aJ\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122#\u0010\u0006\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001c\u001a\u00020\u0005*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006!²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "entryId", "", "navigateToChatFeed", "Landroidx/navigation/f0;", "backStackEntry", "Lwj0/a;", "sharedViewModel", "startAttachmentId", "Lwj0/o;", "viewModel", "s", "(Lkotlin/jvm/functions/Function1;Landroidx/navigation/f0;Lwj0/a;Ljava/lang/String;Lwj0/o;Landroidx/compose/runtime/Composer;II)V", "", "initialIndex", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachmentList", "w", "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/e0;", "Lk0/d1;", "pagerState", "Lkotlin/Function0;", "onClick", "l", "(Landroidx/compose/foundation/layout/e0;Lk0/d1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "attachmentsList", "", "enablePager", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,163:1\n7#2,4:164\n68#3:168\n57#3,10:169\n1#4:179\n1282#5,6:180\n1282#5,6:186\n1282#5,6:192\n1282#5,6:198\n1282#5,6:206\n1282#5,6:245\n1282#5,6:258\n1282#5,6:264\n1282#5,6:270\n85#6:204\n85#6:205\n85#6:255\n117#6,2:256\n87#7,6:212\n94#7:254\n80#8,6:218\n87#8,3:233\n90#8,2:242\n94#8:253\n391#9,9:224\n400#9:244\n401#9,2:251\n4360#10,6:236\n*S KotlinDebug\n*F\n+ 1 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n*L\n50#1:164,4\n48#1:168\n48#1:169,10\n67#1:180,6\n72#1:186,6\n76#1:192,6\n110#1:198,6\n83#1:206,6\n94#1:245,6\n127#1:258,6\n135#1:264,6\n160#1:270,6\n55#1:204\n56#1:205\n110#1:255\n110#1:256,2\n80#1:212,6\n80#1:254\n80#1:218,6\n80#1:233,3\n80#1:242,2\n80#1:253\n80#1:224,9\n80#1:244\n80#1:251,2\n80#1:236,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: wj0.m$a */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"wj0/m$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n*L\n1#1,11:1\n51#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ String b;
        final /* synthetic */ p002wj0.a c;

        public a(String str, p002wj0.a aVar) {
            this.b = str;
            this.c = aVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new o(this.b, this.c.A());
        }
    }

    /* JADX INFO: renamed from: wj0.m$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {
        final /* synthetic */ kotlin.jvm.functions.Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.jvm.functions.Function1<? super String, Unit> function1) {
            this.a = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(kotlin.jvm.functions.Function1 function1, a0 a0Var, float f) {
            Intrinsics.checkNotNullParameter(a0Var, "<unused var>");
            function1.invoke((Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final kotlin.jvm.functions.Function1<String, Unit> function1 = this.a;
            Object objX = l0.x(j0Var, (kotlin.jvm.functions.Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: wj0.n
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.b.b(function1, (a0) obj, ((Float) obj2).floatValue());
                }
            }, continuation, 7, (Object) null);
            return objX == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objX : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(kotlin.jvm.functions.Function1 function1, d1 d1Var, List list, final ImmersibleScreenScope immersibleScreenScope, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(immersibleScreenScope, "$this$ImmersibleScreen");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(immersibleScreenScope) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-377611589, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerScreen.<anonymous> (AttachmentViewerScreen.kt:77)");
            }
            boolean isInImmersiveMode = immersibleScreenScope.getIsInImmersiveMode();
            Modifier.a aVar = Modifier.a;
            Unit unit = Unit.INSTANCE;
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new b(function1);
                composer.I(objO);
            }
            Modifier modifierF = g3.f(t0.c(aVar, unit, (PointerInputEventHandler) objO), 0.0f, 1, (Object) null);
            d0 d0VarA = b0.a(i.a.e(), e.a.g(), composer, 54);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            int i3 = i2;
            f0 f0Var = f0.a;
            boolean z = (i3 & 14) == 4;
            Object objO2 = composer.O();
            if (z || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: wj0.i
                    public final Object invoke() {
                        return Function1.B(immersibleScreenScope);
                    }
                };
                composer.I(objO2);
            }
            l(f0Var, d1Var, list, (Function0) objO2, composer, 6);
            if (isInImmersiveMode) {
                composer.v(272671153);
            } else {
                composer.v(277270902);
                xj0.g.g((FileAsset) CollectionsKt.getOrNull(list, d1Var.s()), immersibleScreenScope.a(), function1, composer, 0);
            }
            composer.t();
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ImmersibleScreenScope immersibleScreenScope) {
        immersibleScreenScope.b().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(int i, List list, kotlin.jvm.functions.Function1 function1, int i2, Composer composer, int i3) {
        w(i, list, function1, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void l(final e0 e0Var, final d1 d1Var, final List<? extends FileAsset> list, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-1478700026);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(e0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(d1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(list) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function0) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (d.P()) {
                d.Y(-1478700026, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentPager (AttachmentViewerScreen.kt:108)");
            }
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            composer2 = composerD;
            k0.c0.h(d1Var, e0.c(e0Var, g3.h(Modifier.a, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (r2) null, (o) null, 0, 0.0f, (e.c) null, (f2) null, m(o1Var), true, (kotlin.jvm.functions.Function1) null, (p2.a) null, (d0.o) null, (OverscrollEffect) null, v.e(-1577020025, true, new Function4() { // from class: wj0.j
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return Function1.o(list, function0, o1Var, (r0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composer2, ((i2 >> 3) & 14) | 805306368, 24576, 15612);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wj0.k
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.r(e0Var, d1Var, list, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void n(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, Function0 function0, final o1 o1Var, r0 r0Var, int i, Composer composer, int i2) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (d.P()) {
            d.Y(-1577020025, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentPager.<anonymous> (AttachmentViewerScreen.kt:120)");
        }
        FileAsset.PdfAsset pdfAsset = (FileAsset) list.get(i);
        File file = pdfAsset.getFile();
        if (file == null) {
            composer.v(1643802544);
            composer.t();
        } else {
            composer.v(1643802545);
            if (pdfAsset instanceof FileAsset.PdfAsset) {
                composer.v(-564249718);
                Object objO = composer.O();
                if (objO == Composer.a.a()) {
                    objO = new kotlin.jvm.functions.Function1() { // from class: wj0.l
                        public final Object invoke(Object obj) {
                            return Function1.p(o1Var, ((Float) obj).floatValue());
                        }
                    };
                    composer.I(objO);
                }
                composer2 = composer;
                xj0.b0.j(null, file, (kotlin.jvm.functions.Function1) objO, function0, pdfAsset.getFileMimeType() + " " + pdfAsset.getId(), composer2, 384, 1);
                composer2.t();
            } else {
                composer2 = composer;
                if (pdfAsset instanceof FileAsset.ImageAsset) {
                    composer2.v(-564238741);
                    Object objO2 = composer2.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new kotlin.jvm.functions.Function1() { // from class: wj0.c
                            public final Object invoke(Object obj) {
                                return Function1.q(o1Var, ((Float) obj).floatValue());
                            }
                        };
                        composer2.I(objO2);
                    }
                    xj0.o.j(null, file, (kotlin.jvm.functions.Function1) objO2, function0, pdfAsset.getFileMimeType() + " " + i, composer2, 384, 1);
                    composer2.t();
                } else {
                    composer2.v(-564228256);
                    d2.b(o2.n(g3.f(Modifier.a, 0.0f, 1, (Object) null), pk0.a.c.a.d()), pdfAsset.getFileMimeType(), pdfAsset.getFileMimeType() + " " + pdfAsset.getId(), composer2, 6);
                    composer2.t();
                }
            }
            composer2.t();
        }
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(o1 o1Var, float f) {
        n(o1Var, f == 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(o1 o1Var, float f) {
        n(o1Var, f == 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(e0 e0Var, d1 d1Var, List list, Function0 function0, int i, Composer composer, int i2) {
        l(e0Var, d1Var, list, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void s(final kotlin.jvm.functions.Function1<? super String, Unit> function1, final androidx.navigation.f0 f0Var, final p002wj0.a aVar, String str, o oVar, Composer composer, final int i, final int i2) {
        int i3;
        String string;
        o oVar2;
        final String str2;
        final o oVar3;
        int i4;
        o oVar4;
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        Intrinsics.checkNotNullParameter(aVar, "sharedViewModel");
        Composer composerD = composer.D(-1976815976);
        if ((i & 6) == 0) {
            i3 = (composerD.R(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(f0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                string = str;
                int i5 = composerD.changed(string) ? 2048 : 1024;
                i3 |= i5;
            } else {
                string = str;
            }
            i3 |= i5;
        } else {
            string = str;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                oVar2 = oVar;
                int i6 = composerD.R(oVar2) ? 16384 : 8192;
                i3 |= i6;
            } else {
                oVar2 = oVar;
            }
            i3 |= i6;
        } else {
            oVar2 = oVar;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 8) != 0) {
                    Bundle bundleB = f0Var.b();
                    string = bundleB != null ? bundleB.getString("attachmentId") : null;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    a aVar2 = new a(string, aVar);
                    s sVarC = u5.b.a.c(composerD, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    r1 r1VarC = u5.d.c(Reflection.getOrCreateKotlinClass(o.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
                    composerD = composerD;
                    oVar2 = (o) r1VarC;
                    i3 &= -57345;
                }
                i4 = i3;
                oVar4 = oVar2;
            } else {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                i4 = i3;
                oVar4 = oVar2;
            }
            composerD.J();
            if (d.P()) {
                d.Y(-1976815976, i4, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerRoute (AttachmentViewerScreen.kt:53)");
            }
            n3 n3VarA = q5.a.a(oVar4.G(), (androidx.lifecycle.e0) null, (u.b) null, (CoroutineContext) null, composerD, 0, 7);
            List<FileAsset> listU = u(q5.a.a(oVar4.F(), (androidx.lifecycle.e0) null, (u.b) null, (CoroutineContext) null, composerD, 0, 7));
            List<FileAsset> list = listU.isEmpty() ? null : listU;
            if (list == null) {
                composerD.v(1267526181);
            } else {
                composerD.v(1267526182);
                w(t(n3VarA), list, function1, composerD, (i4 << 6) & 896);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
            String str3 = string;
            oVar3 = oVar4;
            str2 = str3;
        } else {
            composerD.r();
            str2 = string;
            oVar3 = oVar2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.v(function1, f0Var, aVar, str2, oVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int t(n3<Integer> n3Var) {
        return ((Number) n3Var.getValue()).intValue();
    }

    private static final List<FileAsset> u(n3<? extends List<? extends FileAsset>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(kotlin.jvm.functions.Function1 function1, androidx.navigation.f0 f0Var, p002wj0.a aVar, String str, o oVar, int i, int i2, Composer composer, int i3) {
        s(function1, f0Var, aVar, str, oVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void w(int i, final List<? extends FileAsset> list, final kotlin.jvm.functions.Function1<? super String, Unit> function1, Composer composer, final int i2) {
        int i3;
        final int i4;
        Intrinsics.checkNotNullParameter(list, "attachmentList");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Composer composerD = composer.D(987086757);
        if ((i2 & 6) == 0) {
            i3 = (composerD.z(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.R(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (d.P()) {
                d.Y(987086757, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerScreen (AttachmentViewerScreen.kt:65)");
            }
            boolean zR = composerD.R(list);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: wj0.d
                    public final Object invoke() {
                        return Integer.valueOf(Function1.x(list));
                    }
                };
                composerD.I(objO);
            }
            final d1 d1VarN = h1.n(i, 0.0f, (Function0) objO, composerD, i3 & 14, 2);
            i4 = i;
            final String strA = h.a(kj0.h.r0, composerD, 0);
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composerD.changed(strA);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == Composer.a.a()) {
                objO2 = new kotlin.jvm.functions.Function1() { // from class: wj0.e
                    public final Object invoke(Object obj) {
                        return Function1.y(strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = d3.u.f(aVar, false, (kotlin.jvm.functions.Function1) objO2, 1, (Object) null);
            int i5 = kj0.h.r;
            boolean z = (i3 & 896) == 256;
            Object objO3 = composerD.O();
            if (z || objO3 == Composer.a.a()) {
                objO3 = new Function0() { // from class: wj0.f
                    public final Object invoke() {
                        return Function1.z(function1);
                    }
                };
                composerD.I(objO3);
            }
            p0.r(modifierF, i5, (Function0) objO3, v.e(-377611589, true, new Function3() { // from class: wj0.g
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Function1.A(function1, d1VarN, list, (ImmersibleScreenScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), false, composerD, 3072, 16);
            composerD = composerD;
            if (d.P()) {
                d.X();
            }
        } else {
            i4 = i;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wj0.h
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.C(i4, list, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(kotlin.jvm.functions.Function1 function1) {
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }
}
