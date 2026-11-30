package mj0;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import i1.z7;
import java.util.ArrayList;
import java.util.List;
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
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.Attachment;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aq\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00072\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a>\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u001c\u001a\u00020\u0005*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u0010\u0010\"\u001a\u0004\u0018\u00010!8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "isActionMenuVisible", "", "currentAttachmentsSize", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Ljj0/i;", "onAttachmentsUpdated", "", "showSnackBar", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "Landroidx/compose/ui/window/j;", "properties", "u", "(ZILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Landroidx/compose/ui/window/j;Ln1/m;II)V", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "q", "(Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Landroid/content/Context;", "availableItems", "launchBlock", "O", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "max", "M", "(II)I", "Landroid/net/Uri;", "cameraImageUri", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,286:1\n75#2:287\n75#2:359\n607#3:288\n604#3,6:289\n1282#4,3:295\n1285#4,3:299\n1282#4,6:302\n1282#4,6:308\n1282#4,6:314\n1282#4,6:320\n1282#4,6:326\n1282#4,6:332\n1282#4,6:341\n1282#4,6:347\n1282#4,6:353\n605#5:298\n85#6:338\n117#6,2:339\n70#7:360\n68#7,8:361\n77#7:441\n80#8,6:369\n87#8,3:384\n90#8,2:393\n80#8,6:407\n87#8,3:422\n90#8,2:431\n94#8:436\n94#8:440\n391#9,9:375\n400#9:395\n391#9,9:413\n400#9,3:433\n401#9,2:438\n4360#10,6:387\n4360#10,6:425\n87#11:396\n83#11,10:397\n94#11:437\n*S KotlinDebug\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/BottomSheetMenuKt\n*L\n58#1:287\n226#1:359\n59#1:288\n59#1:289,6\n59#1:295,3\n59#1:299,3\n65#1:302,6\n80#1:308,6\n98#1:314,6\n110#1:320,6\n115#1:326,6\n134#1:332,6\n163#1:341,6\n185#1:347,6\n204#1:353,6\n59#1:298\n110#1:338\n110#1:339,2\n230#1:360\n230#1:361,8\n230#1:441\n230#1:369,6\n230#1:384,3\n230#1:393,2\n237#1:407,6\n237#1:422,3\n237#1:431,2\n237#1:436\n230#1:440\n230#1:375,9\n230#1:395\n237#1:413,9\n237#1:433,3\n230#1:438,2\n230#1:387,6\n237#1:425,6\n237#1:396\n237#1:397,10\n237#1:437\n*E\n"})
public final class q {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$cameraLauncher$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Function1<List<Attachment>, Unit> p;
        final /* synthetic */ n1.b2<Uri> q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super List<Attachment>, Unit> function1, n1.b2<Uri> b2Var, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = function1;
            this.q = b2Var;
            this.r = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.p;
            Uri uriY = q.y(this.q);
            function1.invoke(CollectionsKt.listOfNotNull(uriY != null ? new Attachment(uriY, this.r.getContentResolver().getType(uriY)) : null));
            q.z(this.q, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenuKt$BottomSheetMenu$cameraPermissionLauncher$1$1$1", f = "BottomSheetMenu.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ d.v<Uri, Boolean> q;
        final /* synthetic */ n1.b2<Uri> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, d.v<Uri, Boolean> vVar, n1.b2<Uri> b2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = vVar;
            this.r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                bVar = this;
                obj = l2.j.g(context, null, null, bVar, 3, null);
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
                d.v<Uri, Boolean> vVar = bVar.q;
                q.z(bVar.r, uri);
                vVar.a(uri);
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
        int o;
        final /* synthetic */ Function1<List<Attachment>, Unit> p;
        final /* synthetic */ List<Uri> q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super List<Attachment>, Unit> function1, List<Uri> list, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = function1;
            this.q = list;
            this.r = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.p;
            List<Uri> list = this.q;
            Context context = this.r;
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
        int o;
        final /* synthetic */ Function1<List<Attachment>, Unit> p;
        final /* synthetic */ Uri q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super List<Attachment>, Unit> function1, Uri uri, Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = function1;
            this.q = uri;
            this.r = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<List<Attachment>, Unit> function1 = this.p;
            Uri uri = this.q;
            function1.invoke(CollectionsKt.listOfNotNull(uri != null ? new Attachment(uri, this.r.getContentResolver().getType(uri)) : null));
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
        int o;
        final /* synthetic */ Function1<List<Attachment>, Unit> p;
        final /* synthetic */ List<Uri> q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super List<Attachment>, Unit> function1, List<Uri> list, Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.p = function1;
            this.q = list;
            this.r = context;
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
            Function1<List<Attachment>, Unit> function1 = this.p;
            List<Uri> list = this.q;
            Context context = this.r;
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
    public static final Unit A(kotlinx.coroutines.p0 p0Var, Function1 function1, n1.b2 b2Var, Context context, boolean z) {
        if (z) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(function1, b2Var, context, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(kotlinx.coroutines.p0 p0Var, Context context, d.v vVar, n1.b2 b2Var, boolean z) {
        if (z) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(context, vVar, b2Var, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(boolean z, boolean z2, Context context, int i, Function1 function1, final d.v vVar, final Function0 function0, final d.v vVar2, final d.v vVar3, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i2) {
        Function0 function2;
        final Context context2 = context;
        final int i3 = i;
        final Function1 function3 = function1;
        Intrinsics.checkNotNullParameter(f0Var, "$this$BottomDialogContainer");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-971460292, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu.<anonymous> (BottomSheetMenu.kt:150)");
            }
            if (z || z2) {
                mVar.s(-1283817245);
                int i4 = ui0.h.K;
                e1 e1Var = e1.a;
                Function2<n1.m, Integer, Unit> function2L = e1Var.l();
                Function2<n1.m, Integer, Unit> function2O = e1Var.o();
                boolean zP = mVar.P(context2) | mVar.w(i3) | mVar.changed(function3) | mVar.P(vVar) | mVar.changed(function0);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    Function0 function4 = new Function0() { // from class: mj0.n
                        public final Object invoke() {
                            return q.D(context2, i3, function3, function0, vVar);
                        }
                    };
                    mVar.G(function4);
                    objN = function4;
                }
                function2 = function0;
                p004xi0.s.j(null, i4, function2L, function2O, (Function0) objN, false, 0, null, null, mVar, 3456, 481);
                mVar.q();
            } else {
                mVar.s(-1289998490);
                mVar.q();
                context2 = context2;
                i3 = i3;
                function3 = function3;
                function2 = function0;
            }
            if (z) {
                mVar.s(-1282760393);
                int i5 = ui0.h.L;
                e1 e1Var2 = e1.a;
                Function2<n1.m, Integer, Unit> function2N = e1Var2.n();
                Function2<n1.m, Integer, Unit> function2M = e1Var2.m();
                boolean zP2 = mVar.P(context2) | mVar.w(i3) | mVar.changed(function3) | mVar.P(vVar2) | mVar.changed(function2);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    final Function0 function5 = function2;
                    final Context context3 = context2;
                    final int i6 = i3;
                    final Function1 function6 = function3;
                    Function0 function7 = new Function0() { // from class: mj0.o
                        public final Object invoke() {
                            return q.F(context3, i6, function6, function5, vVar2);
                        }
                    };
                    mVar.G(function7);
                    objN2 = function7;
                }
                p004xi0.s.j(null, i5, function2N, function2M, (Function0) objN2, false, 0, null, null, mVar, 3456, 481);
            } else {
                mVar.s(-1289998490);
            }
            mVar.q();
            int i7 = ui0.h.J;
            e1 e1Var3 = e1.a;
            Function2<n1.m, Integer, Unit> function2P = e1Var3.p();
            Function2<n1.m, Integer, Unit> function2K = e1Var3.k();
            boolean zP3 = mVar.P(context2) | mVar.w(i3) | mVar.changed(function3) | mVar.P(vVar3) | mVar.changed(function2);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                final Function0 function8 = function2;
                final Context context4 = context2;
                final int i8 = i3;
                final Function1 function9 = function3;
                Function0 function10 = new Function0() { // from class: mj0.p
                    public final Object invoke() {
                        return q.H(context4, i8, function9, function8, vVar3);
                    }
                };
                mVar.G(function10);
                objN3 = function10;
            }
            p004xi0.s.j(null, i7, function2P, function2K, (Function0) objN3, true, 0, null, null, mVar, 200064, 449);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit D(Context context, int i, Function1 function1, Function0 function0, final d.v vVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: mj0.f
            public final Object invoke() {
                return q.E(vVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(d.v vVar) {
        if (vVar != null) {
            vVar.a(g.i.b(h.f.c.a, 0, false, (h.f.b) null, 14, (Object) null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit F(Context context, int i, Function1 function1, Function0 function0, final d.v vVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: mj0.g
            public final Object invoke() {
                return q.G(vVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(d.v vVar) {
        vVar.a("android.permission.CAMERA");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit H(Context context, int i, Function1 function1, Function0 function0, final d.v vVar) throws NoWhenBranchMatchedException {
        O(context, i, function1, new Function0() { // from class: mj0.e
            public final Object invoke() {
                return q.I(vVar);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(d.v vVar) {
        vVar.a(new String[]{"*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(boolean z, int i, Function0 function0, Function1 function1, Function1 function2, AttachmentConfiguration attachmentConfiguration, androidx.compose.ui.window.j jVar, int i2, int i3, n1.m mVar, int i4) {
        u(z, i, function0, function1, function2, attachmentConfiguration, jVar, mVar, b3.a(i2 | 1), i3);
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
            String string = context.getString(ui0.h.d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function1.invoke(string);
        }
    }

    private static final void q(androidx.compose.ui.window.j jVar, final Function0<Unit> function0, final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function3, n1.m mVar, final int i) {
        int i2;
        final androidx.compose.ui.window.j jVar2;
        final Function0<Unit> function1;
        n1.m mVarA = mVar.A(-1327276749);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(jVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1327276749, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer (BottomSheetMenu.kt:220)");
            }
            jVar2 = jVar;
            function1 = function0;
            androidx.compose.ui.window.a.a(function1, jVar2, v1.v.e(-1334401462, true, new Function2() { // from class: mj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return q.r(function3, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 >> 3) & 14) | KyberEngine.KyberPolyBytes | ((i2 << 3) & 112), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            jVar2 = jVar;
            function1 = function0;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return q.t(jVar2, function1, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function3 function3, final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1334401462, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer.<anonymous> (BottomSheetMenu.kt:225)");
            }
            androidx.compose.ui.window.k parent = ((View) mVar.l(AndroidCompositionLocals_androidKt.k())).getParent();
            androidx.compose.ui.window.k kVar = parent instanceof androidx.compose.ui.window.k ? parent : null;
            if (kVar != null) {
                kVar.getWindow().setDimAmount(0.2f);
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(eVarF, cVar.f());
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.b(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.r(cVar.f()), aVar2.k(), mVar, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, aVar);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            p004xi0.s.f(null, false, null, function3, mVar, 0, 7);
            p004xi0.s.f(null, false, null, v1.v.e(1362811756, true, new Function3() { // from class: mj0.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.s(function0, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 3072, 7);
            mVar.i();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$CardMenu");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1362811756, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomDialogContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheetMenu.kt:241)");
            }
            p004xi0.s.i(null, e3.h.a(ui0.h.a, mVar, 0), null, null, function0, true, 0, z7.a.e(mVar, z7.b).A(), null, 0L, mVar, 196608, 845);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.window.j jVar, Function0 function0, Function3 function3, int i, n1.m mVar, int i2) {
        q(jVar, function0, function3, mVar, b3.a(i | 1));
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
    public static final void u(final boolean z, final int i, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super List<Attachment>, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final AttachmentConfiguration attachmentConfiguration, @Nullable androidx.compose.ui.window.j jVar, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.window.j jVar2;
        boolean z2;
        final androidx.compose.ui.window.j jVar3;
        w3 w3VarC;
        final Context context;
        Object objN;
        n1.m.a aVar;
        final kotlinx.coroutines.p0 p0Var;
        final int iN;
        int i5;
        boolean z3;
        boolean zP;
        Object objN2;
        final d.v vVarD;
        int i6;
        d.v vVarD2;
        Object objN3;
        final n1.b2 b2Var;
        final d.v vVar;
        boolean z4;
        boolean zP2;
        Object objN4;
        final d.v vVarD3;
        boolean zP3;
        Object objN5;
        final d.v vVarD4;
        androidx.compose.ui.window.j jVar4;
        boolean z5;
        boolean zP4;
        Object objN6;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onAttachmentsUpdated");
        Intrinsics.checkNotNullParameter(function2, "showSnackBar");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        n1.m mVarA = mVar.A(750350960);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.t(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.w(i) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA.P(attachmentConfiguration) ? 131072 : 65536;
        }
        int i7 = i3 & 64;
        if (i7 == 0) {
            if ((1572864 & i2) == 0) {
                jVar2 = jVar;
                i4 |= mVarA.changed(jVar2) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i4 & 1)) {
                if (i7 != 0) {
                    jVar2 = new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null);
                }
                if (n1.w.P()) {
                    n1.w.Y(750350960, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu (BottomSheetMenu.kt:56)");
                }
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                iN = N(i, 0, 2, null);
                h.d dVar = new h.d();
                boolean zP5 = mVarA.P(p0Var);
                i5 = i4 & 7168;
                if (i5 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zP = zP5 | z3 | mVarA.P(context);
                objN2 = mVarA.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: mj0.a
                        public final Object invoke(Object obj) {
                            return q.v(p0Var, function1, context, (List) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                vVarD = d.e.d(dVar, (Function1) objN2, mVarA, 0);
                if (iN == 1) {
                    mVarA.s(-467199134);
                    h.f fVar = new h.f();
                    boolean zP6 = mVarA.P(p0Var);
                    i6 = i4;
                    if (i5 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zP4 = z5 | zP6 | mVarA.P(context);
                    objN6 = mVarA.N();
                    if (zP4 || objN6 == aVar.a()) {
                        objN6 = new Function1() { // from class: mj0.h
                            public final Object invoke(Object obj) {
                                return q.w(p0Var, function1, context, (Uri) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    vVarD2 = d.e.d(fVar, (Function1) objN6, mVarA, 0);
                    mVarA.q();
                } else {
                    i6 = i4;
                    if (2 <= iN || iN >= 6) {
                        mVarA.s(-1597188435);
                        mVarA.q();
                        vVarD2 = null;
                    } else {
                        mVarA.s(-467177529);
                        h.e eVar = new h.e(iN);
                        boolean zP7 = mVarA.P(p0Var) | (i5 == 2048) | mVarA.P(context);
                        Object objN7 = mVarA.N();
                        if (zP7 || objN7 == aVar.a()) {
                            objN7 = new Function1() { // from class: mj0.i
                                public final Object invoke(Object obj) {
                                    return q.x(p0Var, function1, context, (List) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        vVarD2 = d.e.d(eVar, (Function1) objN7, mVarA, 0);
                        mVarA.q();
                    }
                }
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA.G(objN3);
                }
                b2Var = (n1.b2) objN3;
                h.k kVar = new h.k();
                boolean zP8 = mVarA.P(p0Var);
                vVar = vVarD2;
                if (i5 == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zP2 = z4 | zP8 | mVarA.P(context);
                objN4 = mVarA.N();
                if (zP2 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: mj0.j
                        public final Object invoke(Object obj) {
                            return q.A(p0Var, function1, b2Var, context, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVarA.G(objN4);
                }
                vVarD3 = d.e.d(kVar, (Function1) objN4, mVarA, 0);
                h.h hVar = new h.h();
                zP3 = mVarA.P(p0Var) | mVarA.P(context) | mVarA.P(vVarD3);
                objN5 = mVarA.N();
                if (zP3 || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: mj0.k
                        public final Object invoke(Object obj) {
                            return q.B(p0Var, context, vVarD3, b2Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVarA.G(objN5);
                }
                vVarD4 = d.e.d(hVar, (Function1) objN5, mVarA, 0);
                if (z) {
                    mVarA.s(-1595815568);
                    final boolean z6 = !attachmentConfiguration.getAllowedFileTypes().getImage().isEmpty();
                    final boolean z7 = !attachmentConfiguration.getAllowedFileTypes().getVideo().isEmpty();
                    jVar4 = jVar2;
                    q(jVar4, function0, v1.v.e(-971460292, true, new Function3() { // from class: mj0.l
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return q.C(z6, z7, context, iN, function2, vVar, function0, vVarD4, vVarD, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i6 >> 18) & 14) | KyberEngine.KyberPolyBytes | ((i6 >> 3) & 112));
                } else {
                    jVar4 = jVar2;
                    mVarA.s(-1601743822);
                }
                mVarA.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                jVar3 = jVar4;
            } else {
                mVarA.n();
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mj0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return q.J(z, i, function0, function1, function2, attachmentConfiguration, jVar3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z2, i4 & 1)) {
            if (i7 != 0) {
                jVar2 = new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null);
            }
            if (n1.w.P()) {
                n1.w.Y(750350960, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.BottomSheetMenu (BottomSheetMenu.kt:56)");
            }
            context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            p0Var = (kotlinx.coroutines.p0) objN;
            iN = N(i, 0, 2, null);
            h.d dVar2 = new h.d();
            boolean zP9 = mVarA.P(p0Var);
            i5 = i4 & 7168;
            if (i5 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            zP = zP9 | z3 | mVarA.P(context);
            objN2 = mVarA.N();
            if (zP) {
                objN2 = new Function1() { // from class: mj0.a
                    public final Object invoke(Object obj) {
                        return q.v(p0Var, function1, context, (List) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: mj0.a
                    public final Object invoke(Object obj) {
                        return q.v(p0Var, function1, context, (List) obj);
                    }
                };
                mVarA.G(objN2);
            }
            vVarD = d.e.d(dVar2, (Function1) objN2, mVarA, 0);
            if (iN == 1) {
                mVarA.s(-467199134);
                h.f fVar2 = new h.f();
                boolean zP10 = mVarA.P(p0Var);
                i6 = i4;
                if (i5 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zP4 = z5 | zP10 | mVarA.P(context);
                objN6 = mVarA.N();
                if (zP4) {
                    objN6 = new Function1() { // from class: mj0.h
                        public final Object invoke(Object obj) {
                            return q.w(p0Var, function1, context, (Uri) obj);
                        }
                    };
                    mVarA.G(objN6);
                } else {
                    objN6 = new Function1() { // from class: mj0.h
                        public final Object invoke(Object obj) {
                            return q.w(p0Var, function1, context, (Uri) obj);
                        }
                    };
                    mVarA.G(objN6);
                }
                vVarD2 = d.e.d(fVar2, (Function1) objN6, mVarA, 0);
                mVarA.q();
            } else {
                i6 = i4;
                if (2 <= iN) {
                    mVarA.s(-1597188435);
                    mVarA.q();
                    vVarD2 = null;
                } else {
                    mVarA.s(-1597188435);
                    mVarA.q();
                    vVarD2 = null;
                }
            }
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN3);
            }
            b2Var = (n1.b2) objN3;
            h.k kVar2 = new h.k();
            boolean zP11 = mVarA.P(p0Var);
            vVar = vVarD2;
            if (i5 == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            zP2 = z4 | zP11 | mVarA.P(context);
            objN4 = mVarA.N();
            if (zP2) {
                objN4 = new Function1() { // from class: mj0.j
                    public final Object invoke(Object obj) {
                        return q.A(p0Var, function1, b2Var, context, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: mj0.j
                    public final Object invoke(Object obj) {
                        return q.A(p0Var, function1, b2Var, context, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN4);
            }
            vVarD3 = d.e.d(kVar2, (Function1) objN4, mVarA, 0);
            h.h hVar2 = new h.h();
            zP3 = mVarA.P(p0Var) | mVarA.P(context) | mVarA.P(vVarD3);
            objN5 = mVarA.N();
            if (zP3) {
                objN5 = new Function1() { // from class: mj0.k
                    public final Object invoke(Object obj) {
                        return q.B(p0Var, context, vVarD3, b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN5);
            } else {
                objN5 = new Function1() { // from class: mj0.k
                    public final Object invoke(Object obj) {
                        return q.B(p0Var, context, vVarD3, b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN5);
            }
            vVarD4 = d.e.d(hVar2, (Function1) objN5, mVarA, 0);
            if (z) {
                mVarA.s(-1595815568);
                final boolean z8 = !attachmentConfiguration.getAllowedFileTypes().getImage().isEmpty();
                final boolean z9 = !attachmentConfiguration.getAllowedFileTypes().getVideo().isEmpty();
                jVar4 = jVar2;
                q(jVar4, function0, v1.v.e(-971460292, true, new Function3() { // from class: mj0.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q.C(z8, z9, context, iN, function2, vVar, function0, vVarD4, vVarD, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i6 >> 18) & 14) | KyberEngine.KyberPolyBytes | ((i6 >> 3) & 112));
            } else {
                jVar4 = jVar2;
                mVarA.s(-1601743822);
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            jVar3 = jVar4;
        } else {
            mVarA.n();
            jVar3 = jVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return q.J(z, i, function0, function1, function2, attachmentConfiguration, jVar3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Uri y(n1.b2<Uri> b2Var) {
        return (Uri) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(n1.b2<Uri> b2Var, Uri uri) {
        b2Var.setValue(uri);
    }
}
