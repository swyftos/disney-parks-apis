package ik0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.twobigears.audio360.AudioEngine;
import g1.u7;
import java.util.List;
import jk0.v0;
import k1.LeaveScreenDialogColors;
import k1.LeaveScreenDialogText;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.m2;
import k1.n3;
import k1.o1;
import k1.q3;
import k1.y0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendFunction;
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
import s1.v;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\u001a\\\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u008f\u0002\u0010(\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\"\u0010'\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070%0$\u0012\u0006\u0012\u0004\u0018\u00010&0\u00022#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b(\u0010)\u001aÔ\u0001\u0010+\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b+\u0010,\u001aM\u0010.\u001a\u00020\u00072\"\u0010'\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070%0$\u0012\u0006\u0012\u0004\u0018\u00010&0\u00022\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00158\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Llj0/l;", "globalState", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "entryId", "", "navigateToChatFeed", "Lkotlin/Function0;", "navigateToTranscriptViewer", "Lik0/a;", "sharedViewModel", "Lik0/o;", "viewModel", "m", "(Llj0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lik0/a;Lik0/o;Landroidx/compose/runtime/Composer;II)V", "", "transcriptButtonEnabled", "endSessionButtonEnabled", "useHumanAgentAvatar", "", "recentQueries", "searchQuery", "Lkj0/a$a;", "searchResults", "onQueryChanged", "", "onRemoveRecentQuery", "onSelectSearchResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "menuItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionItem", "onSelectMenuItem", "onNavigateToTranscriptViewer", "Lkotlin/coroutines/Continuation;", "Lcom/salesforce/android/smi/common/api/Result;", "", "onEndSession", "v", "(ZZZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "onClickEndSession", "D", "(ZZZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "onClose", "G", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "displayLeaveDialog", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationOptionsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,278:1\n7#2,4:279\n68#3:283\n57#3,10:284\n1282#4,6:294\n1282#4,6:300\n1282#4,6:306\n1282#4,6:312\n1282#4,6:318\n1282#4,6:324\n1282#4,6:330\n1282#4,6:336\n1282#4,6:354\n1282#4,6:360\n1282#4,6:406\n1282#4,6:412\n1282#4,6:418\n1282#4,6:424\n1282#4,6:430\n1282#4,6:436\n1282#4,6:442\n1#5:342\n1563#6:343\n1634#6,3:344\n85#7:347\n85#7:348\n85#7:349\n85#7:350\n85#7:351\n117#7,2:352\n87#8:366\n85#8,8:367\n94#8:405\n80#9,6:375\n87#9,3:390\n90#9,2:399\n94#9:404\n391#10,9:381\n400#10,3:401\n4360#11,6:393\n*S KotlinDebug\n*F\n+ 1 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n*L\n51#1:279,4\n49#1:283\n49#1:284,10\n72#1:294,6\n73#1:300,6\n85#1:306,6\n74#1:312,6\n79#1:318,6\n83#1:324,6\n106#1:330,6\n107#1:336,6\n123#1:354,6\n144#1:360,6\n267#1:406,6\n268#1:412,6\n269#1:418,6\n271#1:424,6\n272#1:430,6\n273#1:436,6\n274#1:442,6\n253#1:343\n253#1:344,3\n60#1:347\n61#1:348\n62#1:349\n63#1:350\n106#1:351\n106#1:352,2\n175#1:366\n175#1:367,8\n175#1:405\n175#1:375,6\n175#1:390,3\n175#1:399,2\n175#1:404\n175#1:381,9\n175#1:401,3\n175#1:393,6\n*E\n"})
public final class n {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"ik0/n$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n*L\n1#1,11:1\n52#2,5:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ ik0.a b;

        public a(ik0.a aVar) {
            this.b = aVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new o(this.b.a(), this.b.l(), new b(this.b), null, 8, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<OptionItem, Unit> {
        b(Object obj) {
            super(1, obj, ik0.a.class, "sendReply", "sendReply(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", 0);
        }

        public final void a(OptionItem optionItem) {
            Intrinsics.checkNotNullParameter(optionItem, "p0");
            ((ik0.a) ((CallableReference) this).receiver).d(optionItem);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((OptionItem) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {
        c(Object obj) {
            super(1, obj, o.class, "submitQuery", "submitQuery(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((o) ((CallableReference) this).receiver).L(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        d(Object obj) {
            super(1, obj, o.class, "removeRecentQuery", "removeRecentQuery(I)V", 0);
        }

        public final void a(int i) {
            ((o) ((CallableReference) this).receiver).I(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Continuation<? super Result<? extends Unit>>, Object>, SuspendFunction {
        e(Object obj) {
            super(1, obj, ik0.a.class, "endSession", "endSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Result<Unit>> continuation) {
            return ((ik0.a) ((CallableReference) this).receiver).b(continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function1 function1, o1 o1Var, Result result) {
        Intrinsics.checkNotNullParameter(result, "it");
        x(o1Var, false);
        if (result instanceof Result.Success) {
            function1.invoke((Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(o1 o1Var) {
        x(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, List list3, Function1 function4, Function0 function0, Function1 function5, Function1 function6, int i, int i2, Composer composer, int i3) {
        v(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, function6, composer, k2.a(i | 1), k2.a(i2));
        return Unit.INSTANCE;
    }

    private static final void D(final boolean z, final boolean z2, final boolean z3, final List<String> list, final String str, final List<? extends kj0.a.a> list2, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super kj0.a.a, Unit> function3, final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list3, final Function1<? super OptionItem, Unit> function4, final Function0<Unit> function0, final Function0<Unit> function5, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        final Function0<Unit> function6;
        Composer composerD = composer.D(1315264189);
        if ((i & 6) == 0) {
            i3 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.changed(str) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= composerD.R(list2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerD.R(function1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerD.R(function2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerD.R(function3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerD.R(list3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerD.R(function4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function6 = function5;
            i4 |= composerD.R(function6) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            function6 = function5;
        }
        int i5 = i4;
        if (composerD.g(((i3 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1315264189, i3, i5, "com.salesforce.android.smi.ui.internal.screens.options.DefaultScreen (ConversationOptionsScreen.kt:163)");
            }
            int i6 = i3 >> 3;
            v0.O(g3.f(Modifier.a, 0.0f, 1, (Object) null), z3, list, str, list2, function1, function2, function3, false, v.e(1984158693, true, new Function2() { // from class: ik0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.E(list3, function4, z, function0, z2, function6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (i6 & 29360128) | (i6 & 112) | 805306374 | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6), AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ik0.c
                public final Object invoke(Object obj, Object obj2) {
                    return n.F(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(List list, Function1 function1, boolean z, Function0 function0, boolean z2, Function0 function2, Composer composer, int i) {
        int i2;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1984158693, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.DefaultScreen.<anonymous> (ConversationOptionsScreen.kt:174)");
            }
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            pk0.a.c cVar = pk0.a.c.a;
            d0 d0VarA = b0.a(iVar.r(cVar.a()), y1.e.a.k(), composer, 6);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            jk0.e.e(null, list, function1, composer, 0, 1);
            if (z) {
                composer.v(-776898770);
                String strA = b3.h.a(kj0.h.C1, composer, 0);
                u7 u7Var = u7.a;
                int i3 = u7.b;
                k1.d.g(null, strA, false, pk0.k.j(u7Var, composer, i3).getOptions().getParticipantClientMenuButton(), pk0.k.j(u7Var, composer, i3).getOptions().getParticipantClientMenuButtonText(), null, n0.h.d(pk0.a.d.a.a()), u.a(pk0.a.f.a.a(), pk0.k.j(u7Var, composer, i3).getOptions().getParticipantClientMenuButtonBorder()), false, o2.e(cVar.f()), function0, composer, 805306368, 0, 293);
                composer.t();
                i2 = -784752589;
            } else {
                i2 = -784752589;
                composer.v(-784752589);
                composer.t();
            }
            if (z2) {
                composer.v(-776015549);
                String strA2 = b3.h.a(kj0.h.F, composer, 0);
                u7 u7Var2 = u7.a;
                int i4 = u7.b;
                k1.d.g(null, strA2, false, pk0.k.j(u7Var2, composer, i4).getOptions().getParticipantClientMenuButton(), pk0.k.j(u7Var2, composer, i4).getOptions().getParticipantClientMenuButtonText(), null, n0.h.d(pk0.a.d.a.a()), u.a(pk0.a.f.a.a(), pk0.k.j(u7Var2, composer, i4).getOptions().getParticipantClientMenuButtonBorder()), false, o2.e(cVar.f()), function2, composer, 805306368, 0, 293);
            } else {
                composer.v(i2);
            }
            composer.t();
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
    public static final Unit F(boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, List list3, Function1 function4, Function0 function0, Function0 function5, int i, int i2, Composer composer, int i3) {
        D(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, composer, k2.a(i | 1), k2.a(i2));
        return Unit.INSTANCE;
    }

    private static final void G(final Function1<? super Continuation<? super Result<Unit>>, ? extends Object> function1, final Function1<? super Result<? extends Object>, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1473925552);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1473925552, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.EndSessionLeaveDialog (ConversationOptionsScreen.kt:221)");
            }
            LeaveScreenDialogText leaveScreenDialogText = new LeaveScreenDialogText(b3.h.a(kj0.h.H, composerD, 0), b3.h.a(kj0.h.G, composerD, 0), b3.h.a(kj0.h.D, composerD, 0), b3.h.a(kj0.h.C, composerD, 0), b3.h.a(kj0.h.w0, composerD, 0), b3.h.a(kj0.h.E, composerD, 0));
            u7 u7Var = u7.a;
            int i3 = u7.b;
            y0.h(null, leaveScreenDialogText, new LeaveScreenDialogColors(pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationBackground(), 0L, pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonBackground(), pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonText(), pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonBorder(), pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonCancelBackground(), pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonCancelText(), pk0.k.j(u7Var, composerD, i3).getOptions().getEndChatConfirmationButtonCancelBorder(), 2, null), function1, function2, composerD, (i2 << 9) & 64512, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ik0.d
                public final Object invoke(Object obj, Object obj2) {
                    return n.H(function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        G(function1, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    public static final void m(final lj0.l lVar, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final ik0.a aVar, o oVar, Composer composer, final int i, final int i2) {
        int i3;
        o oVar2;
        final o oVar3;
        final o oVar4;
        int i4;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(function0, "navigateToTranscriptViewer");
        Intrinsics.checkNotNullParameter(aVar, "sharedViewModel");
        Composer composerD = composer.D(-1452946513);
        if ((i & 6) == 0) {
            i3 = (composerD.R(lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                oVar2 = oVar;
                int i5 = composerD.R(oVar2) ? 16384 : 8192;
                i3 |= i5;
            } else {
                oVar2 = oVar;
            }
            i3 |= i5;
        } else {
            oVar2 = oVar;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 16) != 0) {
                    i4 = i3 & (-57345);
                    oVar4 = oVar2;
                } else {
                    oVar4 = oVar2;
                    i4 = i3;
                }
            } else if ((i2 & 16) != 0) {
                a aVar2 = new a(aVar);
                s sVarC = u5.b.a.c(composerD, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                int i6 = i3;
                r1 r1VarC = u5.d.c(Reflection.getOrCreateKotlinClass(o.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
                composerD = composerD;
                oVar4 = (o) r1VarC;
                i4 = i6 & (-57345);
            } else {
                oVar4 = oVar2;
                i4 = i3;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1452946513, i4, -1, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsRoute (ConversationOptionsScreen.kt:58)");
            }
            int i7 = i4;
            n3 n3VarA = q5.a.a(oVar4.G(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA2 = q5.a.a(oVar4.F(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA3 = q5.a.a(oVar4.H(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            n3 n3VarA4 = q5.a.a(oVar4.E(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, composerD, 0, 7);
            boolean allowTranscriptDownload = lVar.getUiConfiguration().f().getAllowTranscriptDownload();
            boolean allowEndChat = lVar.getUiConfiguration().d().getAllowEndChat();
            boolean useHumanAgentAvatar = lVar.getUiConfiguration().a().getUseHumanAgentAvatar();
            List<String> listN = n(n3VarA);
            String strQ = q(n3VarA2);
            List<kj0.a.a> listR = r(n3VarA3);
            boolean zR = composerD.R(oVar4);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new c(oVar4);
                composerD.I(objO);
            }
            Function1 function2 = (KFunction) objO;
            boolean zR2 = composerD.R(oVar4);
            Object objO2 = composerD.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new d(oVar4);
                composerD.I(objO2);
            }
            Function1 function3 = (KFunction) objO2;
            List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> listS = s(n3VarA4);
            boolean z = (i7 & 7168) == 2048 || ((i7 & 4096) != 0 && composerD.R(aVar));
            Object objO3 = composerD.O();
            if (z || objO3 == Composer.a.a()) {
                objO3 = new e(aVar);
                composerD.I(objO3);
            }
            Function1 function4 = (KFunction) objO3;
            Function1 function5 = function2;
            Function1 function6 = function3;
            int i8 = i7 & 112;
            boolean zR3 = composerD.R(oVar4) | (i8 == 32);
            Object objO4 = composerD.O();
            if (zR3 || objO4 == Composer.a.a()) {
                objO4 = new Function1() { // from class: ik0.b
                    public final Object invoke(Object obj) {
                        return n.t(oVar4, function1, (kj0.a.a) obj);
                    }
                };
                composerD.I(objO4);
            }
            Function1 function7 = (Function1) objO4;
            boolean zR4 = (i8 == 32) | composerD.R(oVar4);
            Object objO5 = composerD.O();
            if (zR4 || objO5 == Composer.a.a()) {
                objO5 = new Function1() { // from class: ik0.e
                    public final Object invoke(Object obj) {
                        return n.u(oVar4, function1, (OptionItem) obj);
                    }
                };
                composerD.I(objO5);
            }
            Function1 function8 = (Function1) objO5;
            Function1 function9 = function4;
            boolean z2 = i8 == 32;
            Object objO6 = composerD.O();
            if (z2 || objO6 == Composer.a.a()) {
                objO6 = new Function1() { // from class: ik0.f
                    public final Object invoke(Object obj) {
                        return n.o(function1, (String) obj);
                    }
                };
                composerD.I(objO6);
            }
            o oVar5 = oVar4;
            Composer composer2 = composerD;
            v(allowTranscriptDownload, allowEndChat, useHumanAgentAvatar, listN, strQ, listR, function5, function6, function7, listS, function8, function0, function9, (Function1) objO6, composer2, 0, (i7 >> 3) & 112);
            composerD = composer2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            oVar3 = oVar5;
        } else {
            composerD.r();
            oVar3 = oVar2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ik0.g
                public final Object invoke(Object obj, Object obj2) {
                    return n.p(lVar, function1, function0, aVar, oVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<String> n(n3<? extends List<String>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function1 function1, String str) {
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(lj0.l lVar, Function1 function1, Function0 function0, ik0.a aVar, o oVar, int i, int i2, Composer composer, int i3) {
        m(lVar, function1, function0, aVar, oVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final String q(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final List<kj0.a.a> r(n3<? extends List<? extends kj0.a.a>> n3Var) {
        return (List) n3Var.getValue();
    }

    private static final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> s(n3<? extends List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(o oVar, Function1 function1, kj0.a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        oVar.K(aVar);
        function1.invoke(aVar.getEntryId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(o oVar, Function1 function1, OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        oVar.J(optionItem);
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }

    public static final void v(final boolean z, final boolean z2, final boolean z3, final List<String> list, final String str, final List<? extends kj0.a.a> list2, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super kj0.a.a, Unit> function3, final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list3, final Function1<? super OptionItem, Unit> function4, final Function0<Unit> function0, final Function1<? super Continuation<? super Result<Unit>>, ? extends Object> function5, final Function1<? super String, Unit> function6, Composer composer, final int i, final int i2) {
        boolean z4;
        int i3;
        int i4;
        Composer composer2;
        Intrinsics.checkNotNullParameter(list, "recentQueries");
        Intrinsics.checkNotNullParameter(str, "searchQuery");
        Intrinsics.checkNotNullParameter(list2, "searchResults");
        Intrinsics.checkNotNullParameter(function1, "onQueryChanged");
        Intrinsics.checkNotNullParameter(function2, "onRemoveRecentQuery");
        Intrinsics.checkNotNullParameter(function3, "onSelectSearchResult");
        Intrinsics.checkNotNullParameter(list3, "menuItems");
        Intrinsics.checkNotNullParameter(function4, "onSelectMenuItem");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToTranscriptViewer");
        Intrinsics.checkNotNullParameter(function5, "onEndSession");
        Intrinsics.checkNotNullParameter(function6, "navigateToChatFeed");
        Composer composerD = composer.D(794098484);
        if ((i & 6) == 0) {
            z4 = z;
            i3 = i | (composerD.w(z4) ? 4 : 2);
        } else {
            z4 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.w(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerD.R(list2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerD.R(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerD.R(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerD.R(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerD.R(list3) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerD.R(function4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.R(function5) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.R(function6) ? 2048 : 1024;
        }
        int i6 = i4;
        if (composerD.g(((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true, i5 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(794098484, i5, i6, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsScreen (ConversationOptionsScreen.kt:104)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            boolean z5 = (i6 & 7168) == 2048;
            Object objO2 = composerD.O();
            if (z5 || objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: ik0.h
                    public final Object invoke() {
                        return n.y(function6, o1Var);
                    }
                };
                composerD.I(objO2);
            }
            Function0 function7 = (Function0) objO2;
            d.m.g(true, function7, composerD, 6, 0);
            final boolean z6 = z4;
            composer2 = composerD;
            m2.x(b3.h.a(kj0.h.N0, composerD, 0), function7, null, null, pk0.k.j(u7.a, composerD, u7.b).getOptions().getParticipantClientMenuBackground(), v.e(-1848696125, true, new Function3() { // from class: ik0.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return n.z(function5, function6, z6, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, o1Var, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 196608, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ik0.j
                public final Object invoke(Object obj, Object obj2) {
                    return n.C(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean w(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void x(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Function1 function1, o1 o1Var) {
        if (w(o1Var)) {
            x(o1Var, false);
        } else {
            function1.invoke((Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit z(Function1 function1, final Function1 function2, boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function3, Function1 function4, Function1 function5, List list3, Function1 function6, Function0 function0, final o1 o1Var, Function1 function7, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function7, "$unused$var$");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1848696125, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsScreen.<anonymous> (ConversationOptionsScreen.kt:120)");
            }
            boolean zW = w(o1Var);
            if (zW) {
                composer.v(1519487168);
                boolean zChanged = composer.changed(function2);
                Object objO = composer.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ik0.k
                        public final Object invoke(Object obj) {
                            return n.A(function2, o1Var, (Result) obj);
                        }
                    };
                    composer.I(objO);
                }
                G(function1, (Function1) objO, composer, 0);
                composer.t();
            } else {
                if (zW) {
                    composer.v(1519485766);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(1519495800);
                Object objO2 = composer.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ik0.l
                        public final Object invoke() {
                            return n.B(o1Var);
                        }
                    };
                    composer.I(objO2);
                }
                D(z, z2, z3, list, str, list2, function3, function4, function5, list3, function6, function0, (Function0) objO2, composer, 0, 384);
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
}
