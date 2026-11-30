package ok0;

import android.content.Context;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.common.api.Result;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.c7;
import g1.g7;
import g1.u7;
import g3.z2;
import java.io.File;
import k1.LeaveScreenDialogColors;
import k1.LeaveScreenDialogText;
import k1.b1;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.m2;
import k1.n3;
import k1.o1;
import k1.q0;
import k1.q3;
import k1.y0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0090\u0001\u0010\u0016\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00030\u000e26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a¤\u0001\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00030\u000e26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u00132\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000eH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001e\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"Llj0/l;", "globalState", "Lkotlin/Function0;", "", "navigateToOptions", "Lok0/f0;", "viewModel", "x", "(Llj0/l;Lkotlin/jvm/functions/Function0;Lok0/f0;Landroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/File;", "transcript", "", "transcriptTitle", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "file", "saveFile", "Lkotlin/Function2;", "shareText", "shareFile", "B", "(Lcom/salesforce/android/smi/common/api/Result;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "titleText", "showSnackBar", "q", "(Ljava/lang/String;Lcom/salesforce/android/smi/common/api/Result;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "onBack", "onClose", "o", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "displayLeaveDialog", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,265:1\n7#2,4:266\n68#3:270\n57#3,10:271\n75#4:281\n607#5:282\n604#5,6:283\n1282#6,3:289\n1285#6,3:293\n1282#6,6:296\n1282#6,6:302\n1282#6,6:308\n1282#6,6:314\n1282#6,6:320\n1282#6,6:326\n1282#6,6:332\n1282#6,6:371\n1282#6,6:413\n1282#6,6:419\n1282#6,6:425\n1282#6,6:443\n1282#6,6:449\n605#7:292\n87#8,6:338\n94#8:438\n80#9,6:344\n87#9,3:359\n90#9,2:368\n80#9,6:386\n87#9,3:401\n90#9,2:410\n94#9:433\n94#9:437\n391#10,9:350\n400#10:370\n391#10,9:392\n400#10:412\n401#10,2:431\n401#10,2:435\n4360#11,6:362\n4360#11,6:404\n99#12:377\n97#12,8:378\n106#12:434\n85#13:439\n85#13:440\n117#13,2:441\n*S KotlinDebug\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n*L\n62#1:266,4\n62#1:270\n62#1:271,10\n64#1:281\n65#1:282\n65#1:283,6\n65#1:289,3\n65#1:293,3\n70#1:296,6\n78#1:302,6\n79#1:308,6\n91#1:314,6\n95#1:320,6\n99#1:326,6\n131#1:332,6\n147#1:371,6\n173#1:413,6\n174#1:419,6\n188#1:425,6\n102#1:443,6\n108#1:449,6\n65#1:292\n127#1:338,6\n127#1:438\n127#1:344,6\n127#1:359,3\n127#1:368,2\n155#1:386,6\n155#1:401,3\n155#1:410,2\n155#1:433\n127#1:437\n127#1:350,9\n127#1:370\n155#1:392,9\n155#1:412\n155#1:431,2\n127#1:435,2\n127#1:362,6\n155#1:404,6\n155#1:377\n155#1:378,8\n155#1:434\n67#1:439\n91#1:440\n91#1:441,2\n*E\n"})
public final class e0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"ok0/e0$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n*L\n1#1,11:1\n62#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ lj0.l b;

        public a(lj0.l lVar) {
            this.b = lVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new f0(this.b, null, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreenKt$TranscriptViewerRoute$2$1", f = "TranscriptViewerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ f0 k;
        final /* synthetic */ Context l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f0 f0Var, Context context, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = f0Var;
            this.l = context;
            this.m = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.k.I(this.l, this.m);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreenKt$TranscriptViewerRoute$3$1$1", f = "TranscriptViewerScreen.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Context k;
        final /* synthetic */ File l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, File file, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = context;
            this.l = file;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, continuation);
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
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function2<File, String, Unit> {
        d(Object obj) {
            super(2, obj, i2.j.class, "shareFile", "shareFile(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V", 1);
        }

        public final void a(File file, String str) {
            Intrinsics.checkNotNullParameter(file, "p0");
            Intrinsics.checkNotNullParameter(str, "p1");
            i2.j.m((Context) ((CallableReference) this).receiver, file, str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((File) obj, (String) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreenKt$TranscriptViewerScreen$3$1$1", f = "TranscriptViewerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nTranscriptViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt$TranscriptViewerScreen$3$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Result<File> k;
        final /* synthetic */ Function2<File, String, Unit> l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Result<? extends File> result, Function2<? super File, ? super String, Unit> function2, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = result;
            this.l = function2;
            this.m = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = (File) com.salesforce.android.smi.common.api.ResultKt.getData(this.k);
            if (file != null) {
                this.l.invoke(file, this.m);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(lj0.l lVar, Function0 function0, f0 f0Var, int i, int i2, Composer composer, int i3) {
        x(lVar, function0, f0Var, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void B(final Result<? extends File> result, String str, final Function0<Unit> function0, final Function1<? super File, Unit> function1, final Function2<? super File, ? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        String strA;
        Composer composer2;
        final String str2;
        Intrinsics.checkNotNullParameter(result, "transcript");
        Intrinsics.checkNotNullParameter(function0, "navigateToOptions");
        Intrinsics.checkNotNullParameter(function1, "saveFile");
        Intrinsics.checkNotNullParameter(function2, "shareFile");
        Composer composerD = composer.D(-669523233);
        if ((i & 6) == 0) {
            i3 = (composerD.R(result) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                strA = str;
                int i4 = composerD.changed(strA) ? 32 : 16;
                i3 |= i4;
            } else {
                strA = str;
            }
            i3 |= i4;
        } else {
            strA = str;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function2) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                strA = b3.h.a(kj0.h.F1, composerD, 0);
                i3 &= -113;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-669523233, i3, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreen (TranscriptViewerScreen.kt:89)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            final String strA2 = b3.h.a(kj0.h.F1, composerD, 0);
            final String strA3 = b3.h.a(kj0.h.E1, composerD, 0);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: ok0.w
                    public final Object invoke() {
                        return e0.E(o1Var);
                    }
                };
                composerD.I(objO2);
            }
            d.m.g(true, (Function0) objO2, composerD, 54, 0);
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function0() { // from class: ok0.x
                    public final Object invoke() {
                        return e0.F(o1Var);
                    }
                };
                composerD.I(objO3);
            }
            final String str3 = strA;
            composer2 = composerD;
            m2.x(strA2, (Function0) objO3, null, null, pk0.k.j(u7.a, composerD, u7.b).getTranscript().getBackground(), s1.v.e(1746247918, true, new Function3() { // from class: ok0.y
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e0.G(result, function2, strA3, function0, strA2, str3, function1, o1Var, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composer2, 196656, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str2 = str3;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = strA;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok0.z
                public final Object invoke(Object obj, Object obj2) {
                    return e0.I(result, str2, function0, function1, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean C(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void D(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(o1 o1Var) {
        D(o1Var, !C(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(o1 o1Var) {
        D(o1Var, !C(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit G(Result result, Function2 function2, String str, Function0 function0, String str2, String str3, Function1 function1, final o1 o1Var, Function1 function3, Composer composer, int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(function3, "showSnackBar");
        if ((i & 6) == 0) {
            i2 = i | (composer.R(function3) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1746247918, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreen.<anonymous> (TranscriptViewerScreen.kt:101)");
            }
            Object data = com.salesforce.android.smi.common.api.ResultKt.getData(result);
            boolean zR = composer.R(result) | composer.changed(function2) | composer.changed(str);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new e(result, function2, str, null);
                composer.I(objO);
            }
            q0.g(data, (Function2) objO, composer, 0);
            boolean zC = C(o1Var);
            if (zC) {
                composer.v(-1187956641);
                Object objO2 = composer.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ok0.a0
                        public final Object invoke() {
                            return e0.H(o1Var);
                        }
                    };
                    composer.I(objO2);
                }
                o(function0, (Function0) objO2, composer, 48);
                composer.t();
            } else {
                if (zC) {
                    composer.v(-1187958490);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(-1187952300);
                q(str2, result, str3, str, function1, function2, function3, composer, (i2 << 18) & 3670016);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(o1 o1Var) {
        D(o1Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Result result, String str, Function0 function0, Function1 function1, Function2 function2, int i, int i2, Composer composer, int i3) {
        B(result, str, function0, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1057085633);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1057085633, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptLeaveScreenDialog (TranscriptViewerScreen.kt:213)");
            }
            LeaveScreenDialogText leaveScreenDialogText = new LeaveScreenDialogText(b3.h.a(kj0.h.B1, composerD, 0), b3.h.a(kj0.h.A1, composerD, 0), b3.h.a(kj0.h.z1, composerD, 0), b3.h.a(kj0.h.x1, composerD, 0), null, null, 48, null);
            u7 u7Var = u7.a;
            int i3 = u7.b;
            y0.g(null, leaveScreenDialogText, new LeaveScreenDialogColors(pk0.k.j(u7Var, composerD, i3).getTranscript().getBackground(), pk0.k.j(u7Var, composerD, i3).getTranscript().getText(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonLeave(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonLeaveText(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonLeaveBorder(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonCancel(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonCancelText(), pk0.k.j(u7Var, composerD, i3).getTranscript().getButtonCancelBorder(), null), function0, function1, composerD, (i2 << 9) & 64512, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok0.u
                public final Object invoke(Object obj, Object obj2) {
                    return e0.p(function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        o(function0, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void q(final String str, final Result<? extends File> result, final String str2, String str3, final Function1<? super File, Unit> function1, Function2<? super File, ? super String, Unit> function2, final Function1<? super String, Unit> function3, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function2<? super File, ? super String, Unit> function4;
        androidx.compose.foundation.layout.i.m mVarD;
        final String str4 = str3;
        Composer composerD = composer.D(786689676);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(result) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.R(function3) ? 1048576 : 524288;
        }
        if (composerD.g((i2 & 599187) != 599186, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(786689676, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewer (TranscriptViewerScreen.kt:125)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            boolean z = (i2 & 14) == 4;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ok0.b0
                    public final Object invoke(Object obj) {
                        return e0.r(str, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = d3.u.f(modifierF, false, (Function1) objO, 1, (Object) null);
            y1.e.a aVar2 = y1.e.a;
            y1.e.b bVarG = aVar2.g();
            if (result instanceof Result.Loading) {
                mVarD = androidx.compose.foundation.layout.i.a.k();
            } else {
                mVarD = result instanceof Result.Success ? androidx.compose.foundation.layout.i.a.d() : androidx.compose.foundation.layout.i.a.e();
            }
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarD, bVarG, composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF2);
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            if (Intrinsics.areEqual(result, Result.Loading.INSTANCE)) {
                composerD.v(585212240);
                final String strA = b3.h.a(kj0.h.w0, composerD, 0);
                Modifier modifierN = o2.n(aVar, pk0.a.c.a.a());
                boolean zChanged = composerD.changed(strA);
                Object objO2 = composerD.O();
                if (zChanged || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: ok0.c0
                        public final Object invoke(Object obj) {
                            return e0.s(strA, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF3 = d3.u.f(modifierN, false, (Function1) objO2, 1, (Object) null);
                u7 u7Var = u7.a;
                int i3 = u7.b;
                b1.b(modifierF3, pk0.k.j(u7Var, composerD, i3).getTranscript().getProgressIndicator(), pk0.k.j(u7Var, composerD, i3).getTranscript().getProgressIndicatorBackground(), composerD, 0, 0);
                composerD.t();
                function4 = function2;
            } else if (result instanceof Result.Success) {
                composerD.v(585837324);
                xj0.b0.j(androidx.compose.foundation.layout.e0.c(f0Var, aVar, 1.0f, false, 2, (Object) null), (File) ((Result.Success) result).getData(), null, null, str2, composerD, (i2 << 6) & 57344, 12);
                Modifier modifierD = androidx.compose.foundation.h.d(g3.h(aVar, 0.0f, 1, (Object) null), pk0.k.j(u7.a, composerD, u7.b).getCommon().getNavigationBackground(), (x1) null, 2, (Object) null);
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.i(), aVar2.l(), composerD, 6);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD);
                Function0 function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f3 f3Var = f3.a;
                final String strA2 = b3.h.a(kj0.h.v1, composerD, 0);
                final String strA3 = b3.h.a(kj0.h.w1, composerD, 0);
                int i4 = 3670016 & i2;
                boolean zChanged2 = (i4 == 1048576) | composerD.changed(strA2);
                Object objO3 = composerD.O();
                if (zChanged2 || objO3 == Composer.a.a()) {
                    objO3 = new Function0() { // from class: ok0.d0
                        public final Object invoke() {
                            return e0.t(function3, strA2);
                        }
                    };
                    composerD.I(objO3);
                }
                Function0 function0 = (Function0) objO3;
                boolean zR = composerD.R(result) | ((i2 & 57344) == 16384) | (i4 == 1048576) | composerD.changed(strA3);
                Object objO4 = composerD.O();
                if (zR || objO4 == Composer.a.a()) {
                    objO4 = new Function0() { // from class: ok0.r
                        public final Object invoke() {
                            return e0.u(function1, result, function3, strA3);
                        }
                    };
                    composerD.I(objO4);
                }
                p pVar = p.a;
                k1.u1.d(null, function0, (Function0) objO4, pVar.p(), composerD, 3072);
                boolean zR2 = composerD.R(result) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048);
                Object objO5 = composerD.O();
                if (zR2 || objO5 == Composer.a.a()) {
                    str4 = str3;
                    function4 = function2;
                    objO5 = new Function0() { // from class: ok0.s
                        public final Object invoke() {
                            return e0.v(function4, result, str4);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    str4 = str3;
                    function4 = function2;
                }
                g7.c((Function0) objO5, (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, pVar.q(), composerD, 1572864, 62);
                composerD = composerD;
                composerD.l();
                composerD.t();
            } else {
                function4 = function2;
                if (!Intrinsics.areEqual(result, Result.Empty.INSTANCE) && !(result instanceof Result.Error)) {
                    composerD.v(-119668429);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(588121001);
                af.g(b3.h.a(kj0.h.y1, composerD, 0), (Modifier) null, pk0.k.j(u7.a, composerD, u7.b).getTranscript().getText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 261114);
                composerD = composerD;
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function4 = function2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Function2<? super File, ? super String, Unit> function5 = function4;
            d3VarF.a(new Function2() { // from class: ok0.t
                public final Object invoke(Object obj, Object obj2) {
                    return e0.w(str, result, str2, str4, function1, function5, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function1 function1, Result result, Function1 function2, String str) {
        function1.invoke(((Result.Success) result).getData());
        function2.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function2 function2, Result result, String str) {
        function2.invoke(((Result.Success) result).getData(), str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit w(String str, Result result, String str2, String str3, Function1 function1, Function2 function2, Function1 function3, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        q(str, result, str2, str3, function1, function2, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    public static final void x(final lj0.l lVar, final Function0<Unit> function0, f0 f0Var, Composer composer, final int i, final int i2) {
        int i3;
        f0 f0Var2;
        Composer composer2;
        final f0 f0Var3;
        Composer composer3;
        f0 f0Var4;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateToOptions");
        Composer composerD = composer.D(-375983186);
        if ((i & 6) == 0) {
            i3 = (composerD.R(lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                f0Var2 = f0Var;
                int i4 = composerD.R(f0Var2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
                i3 |= i4;
            } else {
                f0Var2 = f0Var;
            }
            i3 |= i4;
        } else {
            f0Var2 = f0Var;
        }
        int i5 = i3;
        if (composerD.g((i5 & 147) != 146, i5 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                    f0Var4 = f0Var2;
                    composer3 = composerD;
                } else {
                    composer3 = composerD;
                    f0Var4 = f0Var2;
                }
            } else if ((i2 & 4) != 0) {
                a aVar = new a(lVar);
                androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                composer3 = composerD;
                i5 &= -897;
                f0Var4 = (f0) u5.d.c(Reflection.getOrCreateKotlinClass(f0.class), sVarC, (String) null, aVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composer3, 0, 0);
            } else {
                composer3 = composerD;
                f0Var4 = f0Var2;
            }
            composer3.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-375983186, i5, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerRoute (TranscriptViewerScreen.kt:62)");
            }
            final Context context = (Context) composer3.p(AndroidCompositionLocals_androidKt.g());
            Object objO = composer3.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composer3);
                composer3.I(objO);
            }
            final p0 p0Var = (p0) objO;
            Composer composer4 = composer3;
            n3 n3VarA = q5.a.a(f0Var4.G(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composer4, 0, 7);
            String strA = b3.h.a(kj0.h.F1, composer4, 0);
            Unit unit = Unit.INSTANCE;
            boolean zR = composer4.R(f0Var4) | composer4.R(context) | composer4.changed(strA);
            Object objO2 = composer4.O();
            if (zR || objO2 == aVar2.a()) {
                objO2 = new b(f0Var4, context, strA, null);
                composer4.I(objO2);
            }
            q0.g(unit, (Function2) objO2, composer4, 6);
            Result<File> resultY = y(n3VarA);
            boolean zR2 = composer4.R(p0Var) | composer4.R(context);
            Object objO3 = composer4.O();
            if (zR2 || objO3 == aVar2.a()) {
                objO3 = new Function1() { // from class: ok0.q
                    public final Object invoke(Object obj) {
                        return e0.z(p0Var, context, (File) obj);
                    }
                };
                composer4.I(objO3);
            }
            Function1 function1 = (Function1) objO3;
            boolean zR3 = composer4.R(context);
            Object objO4 = composer4.O();
            if (zR3 || objO4 == aVar2.a()) {
                objO4 = new d(context);
                composer4.I(objO4);
            }
            B(resultY, strA, function0, function1, (KFunction) objO4, composer4, (i5 << 3) & 896, 0);
            composer2 = composer4;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            f0Var3 = f0Var4;
        } else {
            composer2 = composerD;
            composer2.r();
            f0Var3 = f0Var2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ok0.v
                public final Object invoke(Object obj, Object obj2) {
                    return e0.A(lVar, function0, f0Var3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Result<File> y(n3<? extends Result<? extends File>> n3Var) {
        return (Result) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(p0 p0Var, Context context, File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(context, file, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
