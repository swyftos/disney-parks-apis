package xj0;

import android.content.Context;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.twobigears.audio360.AudioEngine;
import g1.c7;
import g1.g7;
import g1.u7;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import k1.PermissionGateScope;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q0;
import k1.q3;
import k1.u1;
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
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aR\u0010\n\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aD\u0010\u0012\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "currentAttachment", "Lkotlin/Function1;", "", "", "showSnackBar", "Lkotlin/ParameterName;", "name", "entryId", "navigateToChatFeed", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "onDenied", "onGranted", "Lnj0/v1;", "Lkotlin/ExtensionFunctionType;", "content", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentBottomActionBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentBottomActionBar.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentBottomActionBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n75#2:125\n607#3:126\n604#3,6:127\n1282#4,3:133\n1285#4,3:137\n1282#4,6:173\n1282#4,6:179\n1282#4,6:185\n1282#4,6:191\n1282#4,6:202\n605#5:136\n99#6,6:140\n106#6:200\n80#7,6:146\n87#7,3:161\n90#7,2:170\n94#7:199\n391#8,9:152\n400#8:172\n401#8,2:197\n4360#9,6:164\n1#10:201\n*S KotlinDebug\n*F\n+ 1 AttachmentBottomActionBar.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/component/AttachmentBottomActionBarKt\n*L\n41#1:125\n42#1:126\n42#1:127,6\n42#1:133,3\n42#1:137,3\n52#1:173,6\n65#1:179,6\n66#1:185,6\n84#1:191,6\n121#1:202,6\n42#1:136\n44#1:140,6\n44#1:200\n44#1:146,6\n44#1:161,3\n44#1:170,2\n44#1:199\n44#1:152,9\n44#1:172\n44#1:197,2\n44#1:164,6\n*E\n"})
public final class g {
    private static final Logger a = Logger.getLogger("AttachmentViewerRoute");

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentBottomActionBarKt$AttachmentBottomActionBar$1$3$1$1$1", f = "AttachmentBottomActionBar.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Context k;
        final /* synthetic */ File l;
        final /* synthetic */ Function1<String, Unit> m;
        final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Context context, File file, Function1<? super String, Unit> function1, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = context;
            this.l = file;
            this.m = function1;
            this.n = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.k;
                File file = this.l;
                this.j = 1;
                if (i2.j.k(context, file, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.m.invoke(this.n);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void g(final FileAsset fileAsset, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        Intrinsics.checkNotNullParameter(function2, "navigateToChatFeed");
        Composer composerD = composer.D(404105858);
        if ((i & 6) == 0) {
            i2 = (composerD.R(fileAsset) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(404105858, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.AttachmentBottomActionBar (AttachmentBottomActionBar.kt:39)");
            }
            final Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            final p0 p0Var = (p0) objO;
            Modifier modifierH = g3.h(androidx.compose.foundation.h.d(Modifier.a, pk0.k.j(u7.a, composerD, u7.b).getCommon().getNavigationBackground(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            float fD = pk0.a.c.a.d();
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarB = b3.b(iVar.s(fD, aVar2.g()), aVar2.i(), composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f3 f3Var = f3.a;
            boolean zR = ((i2 & 896) == 256) | composerD.R(fileAsset);
            Object objO2 = composerD.O();
            if (zR || objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: xj0.a
                    public final Object invoke() {
                        return g.h(function2, fileAsset);
                    }
                };
                composerD.I(objO2);
            }
            t tVar = t.a;
            g7.c((Function0) objO2, (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, tVar.e(), composerD, 1572864, 62);
            final String strA = b3.h.a(kj0.h.q0, composerD, 0);
            final String strA2 = b3.h.a(kj0.h.s0, composerD, 0);
            int i3 = i2 & 112;
            boolean zChanged = (i3 == 32) | composerD.changed(strA);
            Object objO3 = composerD.O();
            if (zChanged || objO3 == aVar.a()) {
                objO3 = new Function0() { // from class: xj0.b
                    public final Object invoke() {
                        return g.i(function1, strA);
                    }
                };
                composerD.I(objO3);
            }
            Function0 function0 = (Function0) objO3;
            boolean zR2 = composerD.R(fileAsset) | composerD.R(p0Var) | composerD.R(context) | (i3 == 32) | composerD.changed(strA2);
            Object objO4 = composerD.O();
            if (zR2 || objO4 == aVar.a()) {
                Function0 function3 = new Function0() { // from class: xj0.c
                    public final Object invoke() {
                        return g.j(fileAsset, p0Var, context, function1, strA2);
                    }
                };
                composerD.I(function3);
                objO4 = function3;
            }
            m(function0, (Function0) objO4, tVar.f(), composerD, 384);
            boolean zR3 = composerD.R(fileAsset) | composerD.R(context);
            Object objO5 = composerD.O();
            if (zR3 || objO5 == aVar.a()) {
                objO5 = new Function0() { // from class: xj0.d
                    public final Object invoke() {
                        return g.k(fileAsset, context);
                    }
                };
                composerD.I(objO5);
            }
            g7.c((Function0) objO5, (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, tVar.g(), composerD, 1572864, 62);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: xj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(fileAsset, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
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
            i2.j.n(context, file, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(FileAsset fileAsset, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        g(fileAsset, function1, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(Function0<Unit> function0, Function0<Unit> function1, Function3<? super PermissionGateScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function2;
        final Function0<Unit> function4;
        final Function3<? super PermissionGateScope, ? super Composer, ? super Integer, Unit> function5;
        Composer composerD = composer.D(121274740);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(121274740, i2, -1, "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.component.SaveFileButton (AttachmentBottomActionBar.kt:103)");
            }
            function2 = function0;
            function4 = function1;
            function5 = function3;
            u1.d(null, function2, function4, function5, composerD, (i2 << 3) & 8176);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function2 = function0;
            function4 = function1;
            function5 = function3;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: xj0.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(function2, function4, function5, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, Function0 function1, Function3 function3, int i, Composer composer, int i2) {
        m(function0, function1, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
