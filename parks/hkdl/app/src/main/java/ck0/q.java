package ck0;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import com.twobigears.audio360.AudioEngine;
import g1.u7;
import java.util.ArrayList;
import java.util.List;
import k1.d3;
import k1.l3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p003zj0.Attachment;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aq\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00072\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a>\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001c\u001a\u00020\u0005*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u0010\u0010\"\u001a\u0004\u0018\u00010!8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "isActionMenuVisible", "", "currentAttachmentsSize", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Lzj0/i;", "onAttachmentsUpdated", "", "showSnackBar", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Landroidx/compose/ui/window/j;", "properties", "u", "(ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Landroidx/compose/ui/window/j;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "q", "(Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "availableItems", "launchBlock", "O", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "max", "M", "(II)I", "Landroid/net/Uri;", "cameraImageUri", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,286:1\n75#2:287\n75#2:359\n607#3:288\n604#3,6:289\n1282#4,3:295\n1285#4,3:299\n1282#4,6:302\n1282#4,6:308\n1282#4,6:314\n1282#4,6:320\n1282#4,6:326\n1282#4,6:332\n1282#4,6:341\n1282#4,6:347\n1282#4,6:353\n605#5:298\n85#6:338\n117#6,2:339\n70#7:360\n68#7,8:361\n77#7:441\n80#8,6:369\n87#8,3:384\n90#8,2:393\n80#8,6:407\n87#8,3:422\n90#8,2:431\n94#8:436\n94#8:440\n391#9,9:375\n400#9:395\n391#9,9:413\n400#9,3:433\n401#9,2:438\n4360#10,6:387\n4360#10,6:425\n87#11:396\n83#11,10:397\n94#11:437\n*S KotlinDebug\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt\n*L\n58#1:287\n226#1:359\n59#1:288\n59#1:289,6\n59#1:295,3\n59#1:299,3\n65#1:302,6\n80#1:308,6\n98#1:314,6\n110#1:320,6\n115#1:326,6\n134#1:332,6\n163#1:341,6\n185#1:347,6\n204#1:353,6\n59#1:298\n110#1:338\n110#1:339,2\n230#1:360\n230#1:361,8\n230#1:441\n230#1:369,6\n230#1:384,3\n230#1:393,2\n237#1:407,6\n237#1:422,3\n237#1:431,2\n237#1:436\n230#1:440\n230#1:375,9\n230#1:395\n237#1:413,9\n237#1:433,3\n230#1:438,2\n230#1:387,6\n237#1:425,6\n237#1:396\n237#1:397,10\n237#1:437\n*E\n"})
public final class q {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$cameraLauncher$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function1<List<Attachment>, Unit> k;
        final /* synthetic */ k1.o1<Uri> l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super List<Attachment>, Unit> function1, k1.o1<Uri> o1Var, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = function1;
            this.l = o1Var;
            this.m = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.k;
            Uri uriY = q.y(this.l);
            function1.invoke(CollectionsKt.listOfNotNull(uriY != null ? new Attachment(uriY, this.m.getContentResolver().getType(uriY)) : null));
            q.z(this.l, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$cameraPermissionLauncher$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Context k;
        final /* synthetic */ d.x<Uri, Boolean> l;
        final /* synthetic */ k1.o1<Uri> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, d.x<Uri, Boolean> xVar, k1.o1<Uri> o1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = context;
            this.l = xVar;
            this.m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.k;
                this.j = 1;
                bVar = this;
                obj = i2.j.g(context, null, null, bVar, 3, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                bVar = this;
            }
            Uri uri = (Uri) obj;
            if (uri != null) {
                d.x<Uri, Boolean> xVar = bVar.l;
                q.z(bVar.m, uri);
                xVar.a(uri);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$multipleFilePickerRequest$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nBottomSheetMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt$BottomSheetMenu$multipleFilePickerRequest$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n1563#2:287\n1634#2,3:288\n*S KotlinDebug\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt$BottomSheetMenu$multipleFilePickerRequest$1$1$1\n*L\n68#1:287\n68#1:288,3\n*E\n"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function1<List<Attachment>, Unit> k;
        final /* synthetic */ List<Uri> l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super List<Attachment>, Unit> function1, List<Uri> list, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = function1;
            this.l = list;
            this.m = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.k;
            List<Uri> list = this.l;
            Context context = this.m;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Uri uri : list) {
                arrayList.add(new Attachment(uri, context.getContentResolver().getType(uri)));
            }
            function1.invoke(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$photoPickerLauncher$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function1<List<Attachment>, Unit> k;
        final /* synthetic */ Uri l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super List<Attachment>, Unit> function1, Uri uri, Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = function1;
            this.l = uri;
            this.m = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.k;
            Uri uri = this.l;
            function1.invoke(CollectionsKt.listOfNotNull(uri != null ? new Attachment(uri, this.m.getContentResolver().getType(uri)) : null));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$photoPickerLauncher$2$1$1", f = "BottomSheetMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nBottomSheetMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt$BottomSheetMenu$photoPickerLauncher$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n1563#2:287\n1634#2,3:288\n*S KotlinDebug\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt$BottomSheetMenu$photoPickerLauncher$2$1$1\n*L\n101#1:287\n101#1:288,3\n*E\n"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function1<List<Attachment>, Unit> k;
        final /* synthetic */ List<Uri> l;
        final /* synthetic */ Context m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super List<Attachment>, Unit> function1, List<Uri> list, Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = function1;
            this.l = list;
            this.m = context;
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
            Function1<List<Attachment>, Unit> function1 = this.k;
            List<Uri> list = this.l;
            Context context = this.m;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Uri uri : list) {
                arrayList.add(new Attachment(uri, context.getContentResolver().getType(uri)));
            }
            function1.invoke(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(kotlinx.coroutines.p0 p0Var, Function1 function1, k1.o1 o1Var, Context context, boolean z) {
        if (z) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(function1, o1Var, context, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(kotlinx.coroutines.p0 p0Var, Context context, d.x xVar, k1.o1 o1Var, boolean z) {
        if (z) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(context, xVar, o1Var, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(boolean z, boolean z2, Context context, int i, Function1 function1, final d.x xVar, final Function0 function0, final d.x xVar2, final d.x xVar3, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i2) {
        Function0 function2;
        final Context context2 = context;
        final int i3 = i;
        final Function1 function3 = function1;
        Intrinsics.checkNotNullParameter(e0Var, "$this$BottomDialogContainer");
        if (composer.g((i2 & 17) != 16, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-971460292, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu.<anonymous> (BottomSheetMenu.kt:150)");
            }
            if (z || z2) {
                composer.v(-1283817245);
                int i4 = kj0.h.K;
                e1 e1Var = e1.a;
                Function2<Composer, Integer, Unit> function2L = e1Var.l();
                Function2<Composer, Integer, Unit> function2O = e1Var.o();
                boolean zR = composer.R(context2) | composer.z(i3) | composer.changed(function3) | composer.R(xVar) | composer.changed(function0);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    Function0 function4 = new Function0() { // from class: ck0.n
                        public final Object invoke() {
                            return q.D(context2, i3, function3, function0, xVar);
                        }
                    };
                    composer.I(function4);
                    objO = function4;
                }
                function2 = function0;
                k1.s.j(null, i4, function2L, function2O, (Function0) objO, false, 0, null, null, composer, 3456, 481);
                composer.t();
            } else {
                composer.v(-1289998490);
                composer.t();
                context2 = context2;
                i3 = i3;
                function3 = function3;
                function2 = function0;
            }
            if (z) {
                composer.v(-1282760393);
                int i5 = kj0.h.L;
                e1 e1Var2 = e1.a;
                Function2<Composer, Integer, Unit> function2N = e1Var2.n();
                Function2<Composer, Integer, Unit> function2M = e1Var2.m();
                boolean zR2 = composer.R(context2) | composer.z(i3) | composer.changed(function3) | composer.R(xVar2) | composer.changed(function2);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    final Function0 function5 = function2;
                    final Context context3 = context2;
                    final int i6 = i3;
                    final Function1 function6 = function3;
                    Function0 function7 = new Function0() { // from class: ck0.o
                        public final Object invoke() {
                            return q.F(context3, i6, function6, function5, xVar2);
                        }
                    };
                    composer.I(function7);
                    objO2 = function7;
                }
                k1.s.j(null, i5, function2N, function2M, (Function0) objO2, false, 0, null, null, composer, 3456, 481);
            } else {
                composer.v(-1289998490);
            }
            composer.t();
            int i7 = kj0.h.J;
            e1 e1Var3 = e1.a;
            Function2<Composer, Integer, Unit> function2P = e1Var3.p();
            Function2<Composer, Integer, Unit> function2K = e1Var3.k();
            boolean zR3 = composer.R(context2) | composer.z(i3) | composer.changed(function3) | composer.R(xVar3) | composer.changed(function2);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                final Function0 function8 = function2;
                final Context context4 = context2;
                final int i8 = i3;
                final Function1 function9 = function3;
                Function0 function10 = new Function0() { // from class: ck0.p
                    public final Object invoke() {
                        return q.H(context4, i8, function9, function8, xVar3);
                    }
                };
                composer.I(function10);
                objO3 = function10;
            }
            k1.s.j(null, i7, function2P, function2K, (Function0) objO3, true, 0, null, null, composer, 200064, 449);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit D(Context context, int i, Function1 function1, Function0 function0, final d.x xVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: ck0.f
            public final Object invoke() {
                return q.E(xVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(d.x xVar) {
        if (xVar != null) {
            xVar.a(g.h.b(h.f.c.a, 0, false, (h.f.b) null, 14, (Object) null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit F(Context context, int i, Function1 function1, Function0 function0, final d.x xVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: ck0.g
            public final Object invoke() {
                return q.G(xVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(d.x xVar) {
        xVar.a("android.permission.CAMERA");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit H(Context context, int i, Function1 function1, Function0 function0, final d.x xVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: ck0.e
            public final Object invoke() {
                return q.I(xVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(d.x xVar) {
        xVar.a(new String[]{"*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(boolean z, int i, Function0 function0, Function1 function1, Function1 function2, AttachmentConfiguration attachmentConfiguration, androidx.compose.ui.window.j jVar, int i2, int i3, Composer composer, int i4) {
        u(z, i, function0, function1, function2, attachmentConfiguration, jVar, composer, k1.k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final int M(int i, int i2) {
        return RangesKt.coerceIn(i2 - i, 0, i2);
    }

    static /* synthetic */ int N(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 5;
        }
        return M(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void O(Context context, int i, Function1<? super String, Unit> function1, Function0<Unit> function0) throws NoWhenBranchMatchedException {
        boolean z = false;
        if (1 <= i && i < 6) {
            z = true;
        }
        if (z) {
            function0.invoke();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            String string = context.getString(kj0.h.d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function1.invoke(string);
        }
    }

    private static final void q(androidx.compose.ui.window.j jVar, final Function0<Unit> function0, final Function3<? super androidx.compose.foundation.layout.e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        final androidx.compose.ui.window.j jVar2;
        final Function0<Unit> function1;
        Composer composerD = composer.D(-1327276749);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(jVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1327276749, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer (BottomSheetMenu.kt:220)");
            }
            jVar2 = jVar;
            function1 = function0;
            androidx.compose.ui.window.a.a(function1, jVar2, s1.v.e(-1334401462, true, new Function2() { // from class: ck0.b
                public final Object invoke(Object obj, Object obj2) {
                    return q.r(function3, function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 384 | ((i2 << 3) & 112), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            jVar2 = jVar;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.c
                public final Object invoke(Object obj, Object obj2) {
                    return q.t(jVar2, function1, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function3 function3, final Function0 function0, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1334401462, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer.<anonymous> (BottomSheetMenu.kt:225)");
            }
            androidx.compose.ui.window.k parent = ((View) composer.p(AndroidCompositionLocals_androidKt.k())).getParent();
            androidx.compose.ui.window.k kVar = parent instanceof androidx.compose.ui.window.k ? parent : null;
            if (kVar != null) {
                kVar.getWindow().setDimAmount(0.2f);
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(modifierF, cVar.f());
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.b(), false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierN);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.r(cVar.f()), aVar2.k(), composer, 6);
            int iHashCode2 = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI2 = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, aVar);
            Function0 function0A2 = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            k1.s.f(null, false, null, function3, composer, 0, 7);
            k1.s.f(null, false, null, s1.v.e(1362811756, true, new Function3() { // from class: ck0.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.s(function0, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 7);
            composer.l();
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function0 function0, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$CardMenu");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1362811756, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheetMenu.kt:241)");
            }
            k1.s.i(null, b3.h.a(kj0.h.a, composer, 0), null, null, function0, true, 0, u7.a.e(composer, u7.b).y(), null, 0L, composer, 196608, 845);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.window.j jVar, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        q(jVar, function0, function3, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:109:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:118:0x0203  */
    /* JADX WARN: Code duplicated, block: B:123:0x0231  */
    /* JADX WARN: Code duplicated, block: B:126:0x0242  */
    /* JADX WARN: Code duplicated, block: B:128:0x0291  */
    /* JADX WARN: Code duplicated, block: B:131:0x029f  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:73:0x0114  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0150  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    public static final void u(final boolean z, final int i, final Function0<Unit> function0, final Function1<? super List<Attachment>, Unit> function1, final Function1<? super String, Unit> function2, final AttachmentConfiguration attachmentConfiguration, androidx.compose.ui.window.j jVar, Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.window.j jVar2;
        boolean z2;
        final androidx.compose.ui.window.j jVar3;
        d3 d3VarF;
        final Context context;
        Object objO;
        Composer.a aVar;
        final kotlinx.coroutines.p0 p0Var;
        final int iN;
        int i5;
        boolean z3;
        boolean zR;
        Object objO2;
        final d.x xVarD;
        int i6;
        d.x xVarD2;
        Object objO3;
        final k1.o1 o1Var;
        final d.x xVar;
        boolean z4;
        boolean zR2;
        Object objO4;
        final d.x xVarD3;
        boolean zR3;
        Object objO5;
        final d.x xVarD4;
        androidx.compose.ui.window.j jVar4;
        boolean z5;
        boolean zR4;
        Object objO6;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onAttachmentsUpdated");
        Intrinsics.checkNotNullParameter(function2, "showSnackBar");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Composer composerD = composer.D(750350960);
        if ((i2 & 6) == 0) {
            i4 = (composerD.w(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerD.R(attachmentConfiguration) ? 131072 : 65536;
        }
        int i7 = i3 & 64;
        if (i7 == 0) {
            if ((1572864 & i2) == 0) {
                jVar2 = jVar;
                i4 |= composerD.changed(jVar2) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i4 & 1)) {
                if (i7 != 0) {
                    jVar2 = new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null);
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(750350960, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu (BottomSheetMenu.kt:56)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                iN = N(i, 0, 2, null);
                h.d dVar = new h.d();
                boolean zR5 = composerD.R(p0Var);
                i5 = i4 & 7168;
                if (i5 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zR = zR5 | z3 | composerD.R(context);
                objO2 = composerD.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: ck0.a
                        public final Object invoke(Object obj) {
                            return q.v(p0Var, function1, context, (List) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                xVarD = d.e.d(dVar, (Function1) objO2, composerD, 0);
                if (iN == 1) {
                    composerD.v(-467199134);
                    h.f fVar = new h.f();
                    boolean zR6 = composerD.R(p0Var);
                    i6 = i4;
                    if (i5 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zR4 = z5 | zR6 | composerD.R(context);
                    objO6 = composerD.O();
                    if (zR4 || objO6 == aVar.a()) {
                        objO6 = new Function1() { // from class: ck0.h
                            public final Object invoke(Object obj) {
                                return q.w(p0Var, function1, context, (Uri) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    xVarD2 = d.e.d(fVar, (Function1) objO6, composerD, 0);
                    composerD.t();
                } else {
                    i6 = i4;
                    if (2 <= iN || iN >= 6) {
                        composerD.v(-1597188435);
                        composerD.t();
                        xVarD2 = null;
                    } else {
                        composerD.v(-467177529);
                        h.e eVar = new h.e(iN);
                        boolean zR7 = composerD.R(p0Var) | (i5 == 2048) | composerD.R(context);
                        Object objO7 = composerD.O();
                        if (zR7 || objO7 == aVar.a()) {
                            objO7 = new Function1() { // from class: ck0.i
                                public final Object invoke(Object obj) {
                                    return q.x(p0Var, function1, context, (List) obj);
                                }
                            };
                            composerD.I(objO7);
                        }
                        xVarD2 = d.e.d(eVar, (Function1) objO7, composerD, 0);
                        composerD.t();
                    }
                }
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO3);
                }
                o1Var = (k1.o1) objO3;
                h.k kVar = new h.k();
                boolean zR8 = composerD.R(p0Var);
                xVar = xVarD2;
                if (i5 == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zR2 = z4 | zR8 | composerD.R(context);
                objO4 = composerD.O();
                if (zR2 || objO4 == aVar.a()) {
                    objO4 = new Function1() { // from class: ck0.j
                        public final Object invoke(Object obj) {
                            return q.A(p0Var, function1, o1Var, context, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO4);
                }
                xVarD3 = d.e.d(kVar, (Function1) objO4, composerD, 0);
                h.h hVar = new h.h();
                zR3 = composerD.R(p0Var) | composerD.R(context) | composerD.R(xVarD3);
                objO5 = composerD.O();
                if (zR3 || objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: ck0.k
                        public final Object invoke(Object obj) {
                            return q.B(p0Var, context, xVarD3, o1Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO5);
                }
                xVarD4 = d.e.d(hVar, (Function1) objO5, composerD, 0);
                if (z) {
                    composerD.v(-1595815568);
                    final boolean z6 = !attachmentConfiguration.getAllowedFileTypes().getImage().isEmpty();
                    final boolean z7 = !attachmentConfiguration.getAllowedFileTypes().getVideo().isEmpty();
                    jVar4 = jVar2;
                    q(jVar4, function0, s1.v.e(-971460292, true, new Function3() { // from class: ck0.l
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return q.C(z6, z7, context, iN, function2, xVar, function0, xVarD4, xVarD, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i6 >> 18) & 14) | 384 | ((i6 >> 3) & 112));
                } else {
                    jVar4 = jVar2;
                    composerD.v(-1601743822);
                }
                composerD.t();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                jVar3 = jVar4;
            } else {
                composerD.r();
                jVar3 = jVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ck0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return q.J(z, i, function0, function1, function2, attachmentConfiguration, jVar3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 1572864;
        jVar2 = jVar;
        if ((599187 & i4) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerD.g(z2, i4 & 1)) {
            if (i7 != 0) {
                jVar2 = new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(750350960, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu (BottomSheetMenu.kt:56)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            p0Var = (kotlinx.coroutines.p0) objO;
            iN = N(i, 0, 2, null);
            h.d dVar2 = new h.d();
            boolean zR9 = composerD.R(p0Var);
            i5 = i4 & 7168;
            if (i5 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            zR = zR9 | z3 | composerD.R(context);
            objO2 = composerD.O();
            if (zR) {
                objO2 = new Function1() { // from class: ck0.a
                    public final Object invoke(Object obj) {
                        return q.v(p0Var, function1, context, (List) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: ck0.a
                    public final Object invoke(Object obj) {
                        return q.v(p0Var, function1, context, (List) obj);
                    }
                };
                composerD.I(objO2);
            }
            xVarD = d.e.d(dVar2, (Function1) objO2, composerD, 0);
            if (iN == 1) {
                composerD.v(-467199134);
                h.f fVar2 = new h.f();
                boolean zR10 = composerD.R(p0Var);
                i6 = i4;
                if (i5 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zR4 = z5 | zR10 | composerD.R(context);
                objO6 = composerD.O();
                if (zR4) {
                    objO6 = new Function1() { // from class: ck0.h
                        public final Object invoke(Object obj) {
                            return q.w(p0Var, function1, context, (Uri) obj);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function1() { // from class: ck0.h
                        public final Object invoke(Object obj) {
                            return q.w(p0Var, function1, context, (Uri) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                xVarD2 = d.e.d(fVar2, (Function1) objO6, composerD, 0);
                composerD.t();
            } else {
                i6 = i4;
                if (2 <= iN) {
                    composerD.v(-1597188435);
                    composerD.t();
                    xVarD2 = null;
                } else {
                    composerD.v(-1597188435);
                    composerD.t();
                    xVarD2 = null;
                }
            }
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO3);
            }
            o1Var = (k1.o1) objO3;
            h.k kVar2 = new h.k();
            boolean zR11 = composerD.R(p0Var);
            xVar = xVarD2;
            if (i5 == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            zR2 = z4 | zR11 | composerD.R(context);
            objO4 = composerD.O();
            if (zR2) {
                objO4 = new Function1() { // from class: ck0.j
                    public final Object invoke(Object obj) {
                        return q.A(p0Var, function1, o1Var, context, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: ck0.j
                    public final Object invoke(Object obj) {
                        return q.A(p0Var, function1, o1Var, context, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO4);
            }
            xVarD3 = d.e.d(kVar2, (Function1) objO4, composerD, 0);
            h.h hVar2 = new h.h();
            zR3 = composerD.R(p0Var) | composerD.R(context) | composerD.R(xVarD3);
            objO5 = composerD.O();
            if (zR3) {
                objO5 = new Function1() { // from class: ck0.k
                    public final Object invoke(Object obj) {
                        return q.B(p0Var, context, xVarD3, o1Var, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: ck0.k
                    public final Object invoke(Object obj) {
                        return q.B(p0Var, context, xVarD3, o1Var, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO5);
            }
            xVarD4 = d.e.d(hVar2, (Function1) objO5, composerD, 0);
            if (z) {
                composerD.v(-1595815568);
                final boolean z8 = !attachmentConfiguration.getAllowedFileTypes().getImage().isEmpty();
                final boolean z9 = !attachmentConfiguration.getAllowedFileTypes().getVideo().isEmpty();
                jVar4 = jVar2;
                q(jVar4, function0, s1.v.e(-971460292, true, new Function3() { // from class: ck0.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q.C(z8, z9, context, iN, function2, xVar, function0, xVarD4, xVarD, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i6 >> 18) & 14) | 384 | ((i6 >> 3) & 112));
            } else {
                jVar4 = jVar2;
                composerD.v(-1601743822);
            }
            composerD.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            jVar3 = jVar4;
        } else {
            composerD.r();
            jVar3 = jVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ck0.m
                public final Object invoke(Object obj, Object obj2) {
                    return q.J(z, i, function0, function1, function2, attachmentConfiguration, jVar3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(kotlinx.coroutines.p0 p0Var, Function1 function1, Context context, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(function1, list, context, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(kotlinx.coroutines.p0 p0Var, Function1 function1, Context context, Uri uri) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(function1, uri, context, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(kotlinx.coroutines.p0 p0Var, Function1 function1, Context context, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(function1, list, context, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri y(k1.o1<Uri> o1Var) {
        return (Uri) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(k1.o1<Uri> o1Var, Uri uri) {
        o1Var.setValue(uri);
    }
}
