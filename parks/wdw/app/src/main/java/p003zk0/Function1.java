package p003zk0;

import a6.d;
import al0.b0;
import android.os.Bundle;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import d0.g2;
import d0.l0;
import fl0.d2;
import java.io.File;
import java.util.List;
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
import l0.d1;
import l0.h1;
import l0.o;
import l0.r0;
import n1.b2;
import n1.b3;
import n1.h;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000qk0.ImmersibleScreenScope;
import p000qk0.p0;
import t2.a0;
import t2.j0;
import t2.t0;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: renamed from: zk0.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aZ\u0010\u000e\u001a\u00020\u00052#\u0010\u0006\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aJ\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122#\u0010\u0006\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001c\u001a\u00020\u0005*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006!²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "entryId", "", "navigateToChatFeed", "Lu8/f0;", "backStackEntry", "Lzk0/a;", "sharedViewModel", "startAttachmentId", "Lzk0/o;", "viewModel", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Lkotlin/jvm/functions/Function1;Lu8/f0;Lzk0/a;Ljava/lang/String;Lzk0/o;Ln1/m;II)V", "", "initialIndex", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachmentList", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Landroidx/compose/foundation/layout/f0;", "Ll0/d1;", "pagerState", "Lkotlin/Function0;", "onClick", "l", "(Landroidx/compose/foundation/layout/f0;Ll0/d1;Ljava/util/List;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "attachmentsList", "", "enablePager", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,163:1\n7#2,4:164\n68#3:168\n57#3,10:169\n1#4:179\n1282#5,6:180\n1282#5,6:186\n1282#5,6:192\n1282#5,6:198\n1282#5,6:206\n1282#5,6:245\n1282#5,6:258\n1282#5,6:264\n1282#5,6:270\n85#6:204\n85#6:205\n85#6:255\n117#6,2:256\n87#7,6:212\n94#7:254\n80#8,6:218\n87#8,3:233\n90#8,2:242\n94#8:253\n391#9,9:224\n400#9:244\n401#9,2:251\n4360#10,6:236\n*S KotlinDebug\n*F\n+ 1 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n*L\n50#1:164,4\n48#1:168\n48#1:169,10\n67#1:180,6\n72#1:186,6\n76#1:192,6\n110#1:198,6\n83#1:206,6\n94#1:245,6\n127#1:258,6\n135#1:264,6\n160#1:270,6\n55#1:204\n56#1:205\n110#1:255\n110#1:256,2\n80#1:212,6\n80#1:254\n80#1:218,6\n80#1:233,3\n80#1:242,2\n80#1:253\n80#1:224,9\n80#1:244\n80#1:251,2\n80#1:236,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: zk0.m$a */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"zk0/m$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 AttachmentViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerScreenKt\n*L\n1#1,11:1\n51#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ String b;
        final /* synthetic */ p003zk0.a c;

        public a(String str, p003zk0.a aVar) {
            this.b = str;
            this.c = aVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new o(this.b, this.c.p());
        }
    }

    /* JADX INFO: renamed from: zk0.m$b */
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
            Object objX = l0.x(j0Var, (kotlin.jvm.functions.Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: zk0.n
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.b.b(function1, (a0) obj, ((Float) obj2).floatValue());
                }
            }, continuation, 7, (Object) null);
            return objX == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objX : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(kotlin.jvm.functions.Function1 function1, d1 d1Var, List list, final ImmersibleScreenScope immersibleScreenScope, m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(immersibleScreenScope, "$this$ImmersibleScreen");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(immersibleScreenScope) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-377611589, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerScreen.<anonymous> (AttachmentViewerScreen.kt:77)");
            }
            boolean isInImmersiveMode = immersibleScreenScope.getIsInImmersiveMode();
            e.a aVar = e.a;
            Unit unit = Unit.INSTANCE;
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == m.a.a()) {
                objN = new b(function1);
                mVar.G(objN);
            }
            e eVarF = i3.f(t0.c(aVar, unit, (PointerInputEventHandler) objN), 0.0f, 1, (Object) null);
            d0 d0VarA = c0.a(j.a.e(), b2.e.a.g(), mVar, 54);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarF);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            int i3 = i2;
            g0 g0Var = g0.a;
            boolean z = (i3 & 14) == 4;
            Object objN2 = mVar.N();
            if (z || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: zk0.i
                    public final Object invoke() {
                        return Function1.B(immersibleScreenScope);
                    }
                };
                mVar.G(objN2);
            }
            l(g0Var, d1Var, list, (Function0) objN2, mVar, 6);
            if (isInImmersiveMode) {
                mVar.s(272671153);
            } else {
                mVar.s(277270902);
                al0.g.g((FileAsset) CollectionsKt.getOrNull(list, d1Var.s()), immersibleScreenScope.a(), function1, mVar, 0);
            }
            mVar.q();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ImmersibleScreenScope immersibleScreenScope) {
        immersibleScreenScope.b().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(int i, List list, kotlin.jvm.functions.Function1 function1, int i2, m mVar, int i3) {
        w(i, list, function1, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    private static final void l(final f0 f0Var, final d1 d1Var, final List<? extends FileAsset> list, final Function0<Unit> function0, m mVar, final int i) {
        int i2;
        m mVar2;
        m mVarA = mVar.A(-1478700026);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(f0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(d1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(-1478700026, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentPager (AttachmentViewerScreen.kt:108)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            mVar2 = mVarA;
            l0.c0.h(d1Var, f0.c(f0Var, i3.h(e.a, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), (s2) null, (o) null, 0, 0.0f, (b2.e.c) null, (g2) null, m(b2Var), true, (kotlin.jvm.functions.Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v.e(-1577020025, true, new Function4() { // from class: zk0.j
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return Function1.o(list, function0, b2Var, (r0) obj, ((Integer) obj2).intValue(), (m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVar2, ((i2 >> 3) & 14) | 805306368, 24576, 15612);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zk0.k
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.r(f0Var, d1Var, list, function0, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void n(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, Function0 function0, final b2 b2Var, r0 r0Var, int i, m mVar, int i2) {
        m mVar2;
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (w.P()) {
            w.Y(-1577020025, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentPager.<anonymous> (AttachmentViewerScreen.kt:120)");
        }
        FileAsset.PdfAsset pdfAsset = (FileAsset) list.get(i);
        File file = pdfAsset.getFile();
        if (file == null) {
            mVar.s(1643802544);
            mVar.q();
        } else {
            mVar.s(1643802545);
            if (pdfAsset instanceof FileAsset.PdfAsset) {
                mVar.s(-564249718);
                Object objN = mVar.N();
                if (objN == m.a.a()) {
                    objN = new kotlin.jvm.functions.Function1() { // from class: zk0.l
                        public final Object invoke(Object obj) {
                            return Function1.p(b2Var, ((Float) obj).floatValue());
                        }
                    };
                    mVar.G(objN);
                }
                mVar2 = mVar;
                b0.j(null, file, (kotlin.jvm.functions.Function1) objN, function0, pdfAsset.getFileMimeType() + StringUtils.SPACE + pdfAsset.getId(), mVar2, 384, 1);
                mVar2.q();
            } else {
                mVar2 = mVar;
                if (pdfAsset instanceof FileAsset.ImageAsset) {
                    mVar2.s(-564238741);
                    Object objN2 = mVar2.N();
                    if (objN2 == m.a.a()) {
                        objN2 = new kotlin.jvm.functions.Function1() { // from class: zk0.c
                            public final Object invoke(Object obj) {
                                return Function1.q(b2Var, ((Float) obj).floatValue());
                            }
                        };
                        mVar2.G(objN2);
                    }
                    al0.o.j(null, file, (kotlin.jvm.functions.Function1) objN2, function0, pdfAsset.getFileMimeType() + StringUtils.SPACE + i, mVar2, 384, 1);
                    mVar2.q();
                } else {
                    mVar2.s(-564228256);
                    d2.b(p2.n(i3.f(e.a, 0.0f, 1, (Object) null), sl0.a.c.a.d()), pdfAsset.getFileMimeType(), pdfAsset.getFileMimeType() + StringUtils.SPACE + pdfAsset.getId(), mVar2, 6);
                    mVar2.q();
                }
            }
            mVar2.q();
        }
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(b2 b2Var, float f) {
        n(b2Var, f == 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(b2 b2Var, float f) {
        n(b2Var, f == 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(f0 f0Var, d1 d1Var, List list, Function0 function0, int i, m mVar, int i2) {
        l(f0Var, d1Var, list, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void s(@NotNull final kotlin.jvm.functions.Function1<? super String, Unit> function1, @NotNull final u8.f0 f0Var, @NotNull final p003zk0.a aVar, @Nullable String str, @Nullable o oVar, @Nullable m mVar, final int i, final int i2) {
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
        m mVarA = mVar.A(-1976815976);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(f0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                string = str;
                int i5 = mVarA.changed(string) ? 2048 : 1024;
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
                int i6 = mVarA.P(oVar2) ? 16384 : 8192;
                i3 |= i6;
            } else {
                oVar2 = oVar;
            }
            i3 |= i6;
        } else {
            oVar2 = oVar;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 8) != 0) {
                    Bundle bundleB = f0Var.b();
                    string = bundleB != null ? bundleB.getString("attachmentId") : null;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    a aVar2 = new a(string, aVar);
                    s sVarC = a6.b.a.c(mVarA, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    r1 r1VarC = d.c(Reflection.getOrCreateKotlinClass(o.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                    mVarA = mVarA;
                    oVar2 = (o) r1VarC;
                    i3 &= -57345;
                }
                i4 = i3;
                oVar4 = oVar2;
            } else {
                mVarA.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                i4 = i3;
                oVar4 = oVar2;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1976815976, i4, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerRoute (AttachmentViewerScreen.kt:53)");
            }
            v4 v4VarA = w5.a.a(oVar4.t(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            List<FileAsset> listU = u(w5.a.a(oVar4.s(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7));
            List<FileAsset> list = listU.isEmpty() ? null : listU;
            if (list == null) {
                mVarA.s(1267526181);
            } else {
                mVarA.s(1267526182);
                w(t(v4VarA), list, function1, mVarA, (i4 << 6) & 896);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
            String str3 = string;
            oVar3 = oVar4;
            str2 = str3;
        } else {
            mVarA.n();
            str2 = string;
            oVar3 = oVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zk0.b
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.v(function1, f0Var, aVar, str2, oVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int t(v4<Integer> v4Var) {
        return ((Number) v4Var.getValue()).intValue();
    }

    private static final List<FileAsset> u(v4<? extends List<? extends FileAsset>> v4Var) {
        return (List) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(kotlin.jvm.functions.Function1 function1, u8.f0 f0Var, p003zk0.a aVar, String str, o oVar, int i, int i2, m mVar, int i3) {
        s(function1, f0Var, aVar, str, oVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void w(int i, @NotNull final List<? extends FileAsset> list, @NotNull final kotlin.jvm.functions.Function1<? super String, Unit> function1, @Nullable m mVar, final int i2) {
        int i3;
        final int i4;
        Intrinsics.checkNotNullParameter(list, "attachmentList");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        m mVarA = mVar.A(987086757);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (w.P()) {
                w.Y(987086757, i3, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerScreen (AttachmentViewerScreen.kt:65)");
            }
            boolean zP = mVarA.P(list);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: zk0.d
                    public final Object invoke() {
                        return Integer.valueOf(Function1.x(list));
                    }
                };
                mVarA.G(objN);
            }
            final d1 d1VarN = h1.n(i, 0.0f, (Function0) objN, mVarA, i3 & 14, 2);
            i4 = i;
            final String strA = e3.h.a(nk0.h.smi_image_preview_accessibility, mVarA, 0);
            e.a aVar = e.a;
            boolean zChanged = mVarA.changed(strA);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == m.a.a()) {
                objN2 = new kotlin.jvm.functions.Function1() { // from class: zk0.e
                    public final Object invoke(Object obj) {
                        return Function1.y(strA, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarF = g3.u.f(aVar, false, (kotlin.jvm.functions.Function1) objN2, 1, (Object) null);
            int i5 = nk0.h.smi_chat_feed_title;
            boolean z = (i3 & 896) == 256;
            Object objN3 = mVarA.N();
            if (z || objN3 == m.a.a()) {
                objN3 = new Function0() { // from class: zk0.f
                    public final Object invoke() {
                        return Function1.z(function1);
                    }
                };
                mVarA.G(objN3);
            }
            p0.r(eVarF, i5, (Function0) objN3, v.e(-377611589, true, new Function3() { // from class: zk0.g
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return Function1.A(function1, d1VarN, list, (ImmersibleScreenScope) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), false, mVarA, 3072, 16);
            mVarA = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            i4 = i;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zk0.h
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.C(i4, list, function1, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(kotlin.jvm.functions.Function1 function1) {
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }
}
