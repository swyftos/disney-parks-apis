package hj0;

import android.content.Context;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import i1.h7;
import i1.l7;
import i1.z7;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z0;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004xi0.PermissionGateScope;
import p004xi0.u1;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aR\u0010\n\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aD\u0010\u0012\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "currentAttachment", "Lkotlin/Function1;", "", "", "showSnackBar", "Lkotlin/ParameterName;", "name", "entryId", "navigateToChatFeed", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lkotlin/Function0;", "onDenied", "onGranted", "Lxi0/v1;", "Lkotlin/ExtensionFunctionType;", "content", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentBottomActionBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentBottomActionBar.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentBottomActionBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n75#2:125\n607#3:126\n604#3,6:127\n1282#4,3:133\n1285#4,3:137\n1282#4,6:173\n1282#4,6:179\n1282#4,6:185\n1282#4,6:191\n1282#4,6:202\n605#5:136\n99#6,6:140\n106#6:200\n80#7,6:146\n87#7,3:161\n90#7,2:170\n94#7:199\n391#8,9:152\n400#8:172\n401#8,2:197\n4360#9,6:164\n1#10:201\n*S KotlinDebug\n*F\n+ 1 AttachmentBottomActionBar.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentBottomActionBarKt\n*L\n41#1:125\n42#1:126\n42#1:127,6\n42#1:133,3\n42#1:137,3\n52#1:173,6\n65#1:179,6\n66#1:185,6\n84#1:191,6\n121#1:202,6\n42#1:136\n44#1:140,6\n44#1:200\n44#1:146,6\n44#1:161,3\n44#1:170,2\n44#1:199\n44#1:152,9\n44#1:172\n44#1:197,2\n44#1:164,6\n*E\n"})
public final class g {
    private static final Logger a = Logger.getLogger("AttachmentViewerRoute");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentBottomActionBarKt$AttachmentBottomActionBar$1$3$1$1$1", f = "AttachmentBottomActionBar.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ File q;
        final /* synthetic */ Function1<String, Unit> r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Context context, File file, Function1<? super String, Unit> function1, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = file;
            this.r = function1;
            this.s = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, this.s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                File file = this.q;
                this.o = 1;
                if (l2.j.k(context, file, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.r.invoke(this.s);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void g(@Nullable final FileAsset fileAsset, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        Intrinsics.checkNotNullParameter(function2, "navigateToChatFeed");
        n1.m mVarA = mVar.A(404105858);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(fileAsset) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(404105858, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentBottomActionBar (AttachmentBottomActionBar.kt:39)");
            }
            final Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final p0 p0Var = (p0) objN;
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.foundation.h.d(androidx.compose.ui.e.a, zj0.k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            float fD = zj0.a.c.a.d();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarB = c3.b(jVar.s(fD, aVar2.g()), aVar2.i(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            boolean zP = ((i2 & 896) == 256) | mVarA.P(fileAsset);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: hj0.a
                    public final Object invoke() {
                        return g.h(function2, fileAsset);
                    }
                };
                mVarA.G(objN2);
            }
            t tVar = t.a;
            l7.c((Function0) objN2, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, tVar.e(), mVarA, 1572864, 62);
            final String strA = e3.h.a(ui0.h.q0, mVarA, 0);
            final String strA2 = e3.h.a(ui0.h.s0, mVarA, 0);
            int i3 = i2 & 112;
            boolean zChanged = (i3 == 32) | mVarA.changed(strA);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: hj0.b
                    public final Object invoke() {
                        return g.i(function1, strA);
                    }
                };
                mVarA.G(objN3);
            }
            Function0 function0 = (Function0) objN3;
            boolean zP2 = mVarA.P(fileAsset) | mVarA.P(p0Var) | mVarA.P(context) | (i3 == 32) | mVarA.changed(strA2);
            Object objN4 = mVarA.N();
            if (zP2 || objN4 == aVar.a()) {
                Function0 function3 = new Function0() { // from class: hj0.c
                    public final Object invoke() {
                        return g.j(fileAsset, p0Var, context, function1, strA2);
                    }
                };
                mVarA.G(function3);
                objN4 = function3;
            }
            m(function0, (Function0) objN4, tVar.f(), mVarA, KyberEngine.KyberPolyBytes);
            boolean zP3 = mVarA.P(fileAsset) | mVarA.P(context);
            Object objN5 = mVarA.N();
            if (zP3 || objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: hj0.d
                    public final Object invoke() {
                        return g.k(fileAsset, context);
                    }
                };
                mVarA.G(objN5);
            }
            l7.c((Function0) objN5, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, tVar.g(), mVarA, 1572864, 62);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(fileAsset, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, FileAsset fileAsset) {
        function1.invoke(fileAsset != null ? fileAsset.getParentEntryId() : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(FileAsset fileAsset, p0 p0Var, Context context, Function1 function1, String str) {
        File file;
        if (fileAsset == null || (file = fileAsset.getFile()) == null) {
            a.log(Level.INFO, "Cannot save file with entryId: " + (fileAsset != null ? fileAsset.getId() : null) + " to media storage");
        } else {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(context, file, function1, str, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(FileAsset fileAsset, Context context) {
        File file;
        if (fileAsset == null || (file = fileAsset.getFile()) == null) {
            a.log(Level.INFO, "Cannot share file with entryId: " + (fileAsset != null ? fileAsset.getId() : null));
        } else {
            l2.j.n(context, file, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(FileAsset fileAsset, Function1 function1, Function1 function2, int i, n1.m mVar, int i2) {
        g(fileAsset, function1, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(Function0<Unit> function0, Function0<Unit> function1, Function3<? super PermissionGateScope, ? super n1.m, ? super Integer, Unit> function3, n1.m mVar, final int i) {
        int i2;
        final Function0<Unit> function2;
        final Function0<Unit> function4;
        final Function3<? super PermissionGateScope, ? super n1.m, ? super Integer, Unit> function5;
        n1.m mVarA = mVar.A(121274740);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(121274740, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.SaveFileButton (AttachmentBottomActionBar.kt:103)");
            }
            function2 = function0;
            function4 = function1;
            function5 = function3;
            u1.d(null, function2, function4, function5, mVarA, (i2 << 3) & 8176);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function2 = function0;
            function4 = function1;
            function5 = function3;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hj0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(function2, function4, function5, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, Function0 function1, Function3 function3, int i, n1.m mVar, int i2) {
        m(function0, function1, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
