package rl0;

import android.content.Context;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.common.api.Result;
import g3.g0;
import i1.h7;
import i1.jg;
import i1.l7;
import i1.z7;
import java.io.File;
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
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000qk0.LeaveScreenDialogColors;
import p000qk0.LeaveScreenDialogText;
import p000qk0.b1;
import p000qk0.m2;
import p000qk0.y0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0090\u0001\u0010\u0016\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00030\u000e26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a¤\u0001\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00030\u000e26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u00132\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000eH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001e\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lok0/l;", "globalState", "Lkotlin/Function0;", "", "navigateToOptions", "Lrl0/f0;", "viewModel", "x", "(Lok0/l;Lkotlin/jvm/functions/Function0;Lrl0/f0;Ln1/m;II)V", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/File;", "transcript", "", "transcriptTitle", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "file", "saveFile", "Lkotlin/Function2;", "shareText", "shareFile", "B", "(Lcom/salesforce/android/smi/common/api/Result;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "titleText", "showSnackBar", "q", "(Ljava/lang/String;Lcom/salesforce/android/smi/common/api/Result;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "onBack", "onClose", "o", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "", "displayLeaveDialog", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,265:1\n7#2,4:266\n68#3:270\n57#3,10:271\n75#4:281\n607#5:282\n604#5,6:283\n1282#6,3:289\n1285#6,3:293\n1282#6,6:296\n1282#6,6:302\n1282#6,6:308\n1282#6,6:314\n1282#6,6:320\n1282#6,6:326\n1282#6,6:332\n1282#6,6:371\n1282#6,6:413\n1282#6,6:419\n1282#6,6:425\n1282#6,6:443\n1282#6,6:449\n605#7:292\n87#8,6:338\n94#8:438\n80#9,6:344\n87#9,3:359\n90#9,2:368\n80#9,6:386\n87#9,3:401\n90#9,2:410\n94#9:433\n94#9:437\n391#10,9:350\n400#10:370\n391#10,9:392\n400#10:412\n401#10,2:431\n401#10,2:435\n4360#11,6:362\n4360#11,6:404\n99#12:377\n97#12,8:378\n106#12:434\n85#13:439\n85#13:440\n117#13,2:441\n*S KotlinDebug\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n*L\n62#1:266,4\n62#1:270\n62#1:271,10\n64#1:281\n65#1:282\n65#1:283,6\n65#1:289,3\n65#1:293,3\n70#1:296,6\n78#1:302,6\n79#1:308,6\n91#1:314,6\n95#1:320,6\n99#1:326,6\n131#1:332,6\n147#1:371,6\n173#1:413,6\n174#1:419,6\n188#1:425,6\n102#1:443,6\n108#1:449,6\n65#1:292\n127#1:338,6\n127#1:438\n127#1:344,6\n127#1:359,3\n127#1:368,2\n155#1:386,6\n155#1:401,3\n155#1:410,2\n155#1:433\n127#1:437\n127#1:350,9\n127#1:370\n155#1:392,9\n155#1:412\n155#1:431,2\n127#1:435,2\n127#1:362,6\n155#1:404,6\n155#1:377\n155#1:378,8\n155#1:434\n67#1:439\n91#1:440\n91#1:441,2\n*E\n"})
public final class e0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"rl0/e0$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/TranscriptViewerScreenKt\n*L\n1#1,11:1\n62#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ ok0.l b;

        public a(ok0.l lVar) {
            this.b = lVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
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
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ Context q;
        final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f0 f0Var, Context context, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = f0Var;
            this.q = context;
            this.r = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.p.v(this.q, this.r);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreenKt$TranscriptViewerRoute$3$1$1", f = "TranscriptViewerScreen.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ File q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, File file, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = file;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.p, this.q, continuation);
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
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function2<File, String, Unit> {
        d(Object obj) {
            super(2, obj, l2.j.class, "shareFile", "shareFile(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V", 1);
        }

        public final void a(File file, String str) {
            Intrinsics.checkNotNullParameter(file, "p0");
            Intrinsics.checkNotNullParameter(str, "p1");
            l2.j.m((Context) ((CallableReference) this).receiver, file, str);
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
        int o;
        final /* synthetic */ Result<File> p;
        final /* synthetic */ Function2<File, String, Unit> q;
        final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Result<? extends File> result, Function2<? super File, ? super String, Unit> function2, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.p = result;
            this.q = function2;
            this.r = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = (File) com.salesforce.android.smi.common.api.ResultKt.getData(this.p);
            if (file != null) {
                this.q.invoke(file, this.r);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(ok0.l lVar, Function0 function0, f0 f0Var, int i, int i2, n1.m mVar, int i3) {
        x(lVar, function0, f0Var, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void B(@NotNull final Result<? extends File> result, @Nullable String str, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super File, Unit> function1, @NotNull final Function2<? super File, ? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        String strA;
        n1.m mVar2;
        final String str2;
        Intrinsics.checkNotNullParameter(result, "transcript");
        Intrinsics.checkNotNullParameter(function0, "navigateToOptions");
        Intrinsics.checkNotNullParameter(function1, "saveFile");
        Intrinsics.checkNotNullParameter(function2, "shareFile");
        n1.m mVarA = mVar.A(-669523233);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(result) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                strA = str;
                int i4 = mVarA.changed(strA) ? 32 : 16;
                i3 |= i4;
            } else {
                strA = str;
            }
            i3 |= i4;
        } else {
            strA = str;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                strA = e3.h.a(nk0.h.smi_transcript_title, mVarA, 0);
                i3 &= -113;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-669523233, i3, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreen (TranscriptViewerScreen.kt:89)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            final String strA2 = e3.h.a(nk0.h.smi_transcript_title, mVarA, 0);
            final String strA3 = e3.h.a(nk0.h.smi_transcript_share_button_accessibility, mVarA, 0);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: rl0.w
                    public final Object invoke() {
                        return e0.E(b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            d.m.g(true, (Function0) objN2, mVarA, 54, 0);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: rl0.x
                    public final Object invoke() {
                        return e0.F(b2Var);
                    }
                };
                mVarA.G(objN3);
            }
            final String str3 = strA;
            mVar2 = mVarA;
            m2.x(strA2, (Function0) objN3, null, null, sl0.k.j(z7.a, mVarA, z7.b).getTranscript().getBackground(), v1.v.e(1746247918, true, new Function3() { // from class: rl0.y
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e0.G(result, function2, strA3, function0, strA2, str3, function1, b2Var, (Function1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 196656, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
            str2 = str3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str2 = strA;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rl0.z
                public final Object invoke(Object obj, Object obj2) {
                    return e0.I(result, str2, function0, function1, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean C(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void D(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(b2 b2Var) {
        D(b2Var, !C(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(b2 b2Var) {
        D(b2Var, !C(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit G(Result result, Function2 function2, String str, Function0 function0, String str2, String str3, Function1 function1, final b2 b2Var, Function1 function3, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(function3, "showSnackBar");
        if ((i & 6) == 0) {
            i2 = i | (mVar.P(function3) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1746247918, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerScreen.<anonymous> (TranscriptViewerScreen.kt:101)");
            }
            Object data = com.salesforce.android.smi.common.api.ResultKt.getData(result);
            boolean zP = mVar.P(result) | mVar.changed(function2) | mVar.changed(str);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new e(result, function2, str, null);
                mVar.G(objN);
            }
            z0.g(data, (Function2) objN, mVar, 0);
            boolean zC = C(b2Var);
            if (zC) {
                mVar.s(-1187956641);
                Object objN2 = mVar.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: rl0.a0
                        public final Object invoke() {
                            return e0.H(b2Var);
                        }
                    };
                    mVar.G(objN2);
                }
                o(function0, (Function0) objN2, mVar, 48);
                mVar.q();
            } else {
                if (zC) {
                    mVar.s(-1187958490);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-1187952300);
                q(str2, result, str3, str, function1, function2, function3, mVar, (i2 << 18) & 3670016);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(b2 b2Var) {
        D(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Result result, String str, Function0 function0, Function1 function1, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        B(result, str, function0, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(final Function0<Unit> function0, final Function0<Unit> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(1057085633);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1057085633, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptLeaveScreenDialog (TranscriptViewerScreen.kt:213)");
            }
            LeaveScreenDialogText leaveScreenDialogText = new LeaveScreenDialogText(e3.h.a(nk0.h.smi_transcript_leave_title, mVarA, 0), e3.h.a(nk0.h.smi_transcript_leave_subtitle, mVarA, 0), e3.h.a(nk0.h.smi_transcript_leave_button, mVarA, 0), e3.h.a(nk0.h.smi_transcript_cancel_button, mVarA, 0), null, null, 48, null);
            z7 z7Var = z7.a;
            int i3 = z7.b;
            y0.g(null, leaveScreenDialogText, new LeaveScreenDialogColors(sl0.k.j(z7Var, mVarA, i3).getTranscript().getBackground(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getText(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonLeave(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonLeaveText(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonLeaveBorder(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonCancel(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonCancelText(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getButtonCancelBorder(), null), function0, function1, mVarA, (i2 << 9) & 64512, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rl0.u
                public final Object invoke(Object obj, Object obj2) {
                    return e0.p(function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, Function0 function1, int i, n1.m mVar, int i2) {
        o(function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void q(final String str, final Result<? extends File> result, final String str2, String str3, final Function1<? super File, Unit> function1, Function2<? super File, ? super String, Unit> function2, final Function1<? super String, Unit> function3, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function2<? super File, ? super String, Unit> function4;
        androidx.compose.foundation.layout.j.m mVarD;
        final String str4 = str3;
        n1.m mVarA = mVar.A(786689676);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(result) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        if (mVarA.e((i2 & 599187) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(786689676, i2, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewer (TranscriptViewerScreen.kt:125)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            boolean z = (i2 & 14) == 4;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: rl0.b0
                    public final Object invoke(Object obj) {
                        return e0.r(str, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            b2.e.b bVarG = aVar2.g();
            if (result instanceof Result.Loading) {
                mVarD = androidx.compose.foundation.layout.j.a.k();
            } else {
                mVarD = result instanceof Result.Success ? androidx.compose.foundation.layout.j.a.d() : androidx.compose.foundation.layout.j.a.e();
            }
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarD, bVarG, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF2);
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
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (Intrinsics.areEqual(result, Result.Loading.INSTANCE)) {
                mVarA.s(585212240);
                final String strA = e3.h.a(nk0.h.smi_loading_screen_accessibility, mVarA, 0);
                androidx.compose.ui.e eVarN = p2.n(aVar, sl0.a.c.a.a());
                boolean zChanged = mVarA.changed(strA);
                Object objN2 = mVarA.N();
                if (zChanged || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: rl0.c0
                        public final Object invoke(Object obj) {
                            return e0.s(strA, (g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarF3 = g3.u.f(eVarN, false, (Function1) objN2, 1, (Object) null);
                z7 z7Var = z7.a;
                int i3 = z7.b;
                b1.b(eVarF3, sl0.k.j(z7Var, mVarA, i3).getTranscript().getProgressIndicator(), sl0.k.j(z7Var, mVarA, i3).getTranscript().getProgressIndicatorBackground(), mVarA, 0, 0);
                mVarA.q();
                function4 = function2;
            } else if (result instanceof Result.Success) {
                mVarA.s(585837324);
                al0.b0.j(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), (File) ((Result.Success) result).getData(), null, null, str2, mVarA, (i2 << 6) & 57344, 12);
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.h(aVar, 0.0f, 1, (Object) null), sl0.k.j(z7.a, mVarA, z7.b).getCommon().getNavigationBackground(), (x1) null, 2, (Object) null);
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.i(), aVar2.l(), mVarA, 6);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarD);
                Function0 function0A2 = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarB, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                g3 g3Var = g3.a;
                final String strA2 = e3.h.a(nk0.h.smi_transcript_alert_save_failed, mVarA, 0);
                final String strA3 = e3.h.a(nk0.h.smi_transcript_alert_save_succeed, mVarA, 0);
                int i4 = 3670016 & i2;
                boolean zChanged2 = (i4 == 1048576) | mVarA.changed(strA2);
                Object objN3 = mVarA.N();
                if (zChanged2 || objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: rl0.d0
                        public final Object invoke() {
                            return e0.t(function3, strA2);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function0 function0 = (Function0) objN3;
                boolean zP = mVarA.P(result) | ((i2 & 57344) == 16384) | (i4 == 1048576) | mVarA.changed(strA3);
                Object objN4 = mVarA.N();
                if (zP || objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: rl0.r
                        public final Object invoke() {
                            return e0.u(function1, result, function3, strA3);
                        }
                    };
                    mVarA.G(objN4);
                }
                p pVar = p.a;
                p000qk0.u1.d(null, function0, (Function0) objN4, pVar.p(), mVarA, 3072);
                boolean zP2 = mVarA.P(result) | ((458752 & i2) == 131072) | ((i2 & 7168) == 2048);
                Object objN5 = mVarA.N();
                if (zP2 || objN5 == n1.m.a.a()) {
                    str4 = str3;
                    function4 = function2;
                    objN5 = new Function0() { // from class: rl0.s
                        public final Object invoke() {
                            return e0.v(function4, result, str4);
                        }
                    };
                    mVarA.G(objN5);
                } else {
                    str4 = str3;
                    function4 = function2;
                }
                l7.c((Function0) objN5, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, pVar.q(), mVarA, 1572864, 62);
                mVarA = mVarA;
                mVarA.i();
                mVarA.q();
            } else {
                function4 = function2;
                if (!Intrinsics.areEqual(result, Result.Empty.INSTANCE) && !(result instanceof Result.Error)) {
                    mVarA.s(-119668429);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(588121001);
                jg.j(e3.h.a(nk0.h.smi_transcript_error_message, mVarA, 0), (androidx.compose.ui.e) null, sl0.k.j(z7.a, mVarA, z7.b).getTranscript().getText(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 0, 0, 261114);
                mVarA = mVarA;
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function4 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final Function2<? super File, ? super String, Unit> function5 = function4;
            w3VarC.a(new Function2() { // from class: rl0.t
                public final Object invoke(Object obj, Object obj2) {
                    return e0.w(str, result, str2, str4, function1, function5, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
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
    public static final Unit w(String str, Result result, String str2, String str3, Function1 function1, Function2 function2, Function1 function3, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        q(str, result, str2, str3, function1, function2, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    public static final void x(@NotNull final ok0.l lVar, @NotNull final Function0<Unit> function0, @Nullable f0 f0Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        f0 f0Var2;
        n1.m mVar2;
        final f0 f0Var3;
        n1.m mVar3;
        f0 f0Var4;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function0, "navigateToOptions");
        n1.m mVarA = mVar.A(-375983186);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                f0Var2 = f0Var;
                int i4 = mVarA.P(f0Var2) ? 256 : 128;
                i3 |= i4;
            } else {
                f0Var2 = f0Var;
            }
            i3 |= i4;
        } else {
            f0Var2 = f0Var;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 147) != 146, i5 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                    f0Var4 = f0Var2;
                    mVar3 = mVarA;
                } else {
                    mVar3 = mVarA;
                    f0Var4 = f0Var2;
                }
            } else if ((i2 & 4) != 0) {
                a aVar = new a(lVar);
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                mVar3 = mVarA;
                i5 &= -897;
                f0Var4 = (f0) a6.d.c(Reflection.getOrCreateKotlinClass(f0.class), sVarC, (String) null, aVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVar3, 0, 0);
            } else {
                mVar3 = mVarA;
                f0Var4 = f0Var2;
            }
            mVar3.H();
            if (n1.w.P()) {
                n1.w.Y(-375983186, i5, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.TranscriptViewerRoute (TranscriptViewerScreen.kt:62)");
            }
            final Context context = (Context) mVar3.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVar3.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                mVar3.G(objN);
            }
            final p0 p0Var = (p0) objN;
            n1.m mVar4 = mVar3;
            v4 v4VarA = w5.a.a(f0Var4.t(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7);
            String strA = e3.h.a(nk0.h.smi_transcript_title, mVar4, 0);
            Unit unit = Unit.INSTANCE;
            boolean zP = mVar4.P(f0Var4) | mVar4.P(context) | mVar4.changed(strA);
            Object objN2 = mVar4.N();
            if (zP || objN2 == aVar2.a()) {
                objN2 = new b(f0Var4, context, strA, null);
                mVar4.G(objN2);
            }
            z0.g(unit, (Function2) objN2, mVar4, 6);
            Result<File> resultY = y(v4VarA);
            boolean zP2 = mVar4.P(p0Var) | mVar4.P(context);
            Object objN3 = mVar4.N();
            if (zP2 || objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: rl0.q
                    public final Object invoke(Object obj) {
                        return e0.z(p0Var, context, (File) obj);
                    }
                };
                mVar4.G(objN3);
            }
            Function1 function1 = (Function1) objN3;
            boolean zP3 = mVar4.P(context);
            Object objN4 = mVar4.N();
            if (zP3 || objN4 == aVar2.a()) {
                objN4 = new d(context);
                mVar4.G(objN4);
            }
            B(resultY, strA, function0, function1, (KFunction) objN4, mVar4, (i5 << 3) & 896, 0);
            mVar2 = mVar4;
            if (n1.w.P()) {
                n1.w.X();
            }
            f0Var3 = f0Var4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            f0Var3 = f0Var2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rl0.v
                public final Object invoke(Object obj, Object obj2) {
                    return e0.A(lVar, function0, f0Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Result<File> y(v4<? extends Result<? extends File>> v4Var) {
        return (Result) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(p0 p0Var, Context context, File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(context, file, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
