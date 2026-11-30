package sj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.u;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.z7;
import java.util.List;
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
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004xi0.LeaveScreenDialogColors;
import p004xi0.LeaveScreenDialogText;
import p004xi0.m2;
import p004xi0.y0;
import tj0.v0;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\u001a\\\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u008f\u0002\u0010(\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\"\u0010'\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070%0$\u0012\u0006\u0012\u0004\u0018\u00010&0\u00022#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b(\u0010)\u001aÔ\u0001\u0010+\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00070\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b+\u0010,\u001aM\u0010.\u001a\u00020\u00072\"\u0010'\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070%0$\u0012\u0006\u0012\u0004\u0018\u00010&0\u00022\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00158\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158\nX\u008a\u0084\u0002²\u0006\u000e\u00100\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lvi0/l;", "globalState", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "entryId", "", "navigateToChatFeed", "Lkotlin/Function0;", "navigateToTranscriptViewer", "Lsj0/a;", "sharedViewModel", "Lsj0/o;", "viewModel", "m", "(Lvi0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lsj0/a;Lsj0/o;Ln1/m;II)V", "", "transcriptButtonEnabled", "endSessionButtonEnabled", "useHumanAgentAvatar", "", "recentQueries", "searchQuery", "Lui0/a$a;", "searchResults", "onQueryChanged", "", "onRemoveRecentQuery", "onSelectSearchResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "menuItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "optionItem", "onSelectMenuItem", "onNavigateToTranscriptViewer", "Lkotlin/coroutines/Continuation;", "Lcom/salesforce/android/smi/common/api/Result;", "", "onEndSession", "v", "(ZZZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "onClickEndSession", "D", "(ZZZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "onClose", "G", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "displayLeaveDialog", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationOptionsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n+ 2 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,278:1\n7#2,4:279\n68#3:283\n57#3,10:284\n1282#4,6:294\n1282#4,6:300\n1282#4,6:306\n1282#4,6:312\n1282#4,6:318\n1282#4,6:324\n1282#4,6:330\n1282#4,6:336\n1282#4,6:354\n1282#4,6:360\n1282#4,6:406\n1282#4,6:412\n1282#4,6:418\n1282#4,6:424\n1282#4,6:430\n1282#4,6:436\n1282#4,6:442\n1#5:342\n1563#6:343\n1634#6,3:344\n85#7:347\n85#7:348\n85#7:349\n85#7:350\n85#7:351\n117#7,2:352\n87#8:366\n85#8,8:367\n94#8:405\n80#9,6:375\n87#9,3:390\n90#9,2:399\n94#9:404\n391#10,9:381\n400#10,3:401\n4360#11,6:393\n*S KotlinDebug\n*F\n+ 1 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n*L\n51#1:279,4\n49#1:283\n49#1:284,10\n72#1:294,6\n73#1:300,6\n85#1:306,6\n74#1:312,6\n79#1:318,6\n83#1:324,6\n106#1:330,6\n107#1:336,6\n123#1:354,6\n144#1:360,6\n267#1:406,6\n268#1:412,6\n269#1:418,6\n271#1:424,6\n272#1:430,6\n273#1:436,6\n274#1:442,6\n253#1:343\n253#1:344,3\n60#1:347\n61#1:348\n62#1:349\n63#1:350\n106#1:351\n106#1:352,2\n175#1:366\n175#1:367,8\n175#1:405\n175#1:375,6\n175#1:390,3\n175#1:399,2\n175#1:404\n175#1:381,9\n175#1:401,3\n175#1:393,6\n*E\n"})
public final class n {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"sj0/n$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 ConversationOptionsScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/options/ConversationOptionsScreenKt\n*L\n1#1,11:1\n52#2,5:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ sj0.a b;

        public a(sj0.a aVar) {
            this.b = aVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new o(this.b.a(), this.b.k(), new b(this.b), null, 8, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<OptionItem, Unit> {
        b(Object obj) {
            super(1, obj, sj0.a.class, "sendReply", "sendReply(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;)V", 0);
        }

        public final void a(OptionItem optionItem) {
            Intrinsics.checkNotNullParameter(optionItem, "p0");
            ((sj0.a) ((CallableReference) this).receiver).d(optionItem);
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

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((o) ((CallableReference) this).receiver).y(str);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        d(Object obj) {
            super(1, obj, o.class, "removeRecentQuery", "removeRecentQuery(I)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ((o) ((CallableReference) this).receiver).v(i);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Continuation<? super Result<? extends Unit>>, Object>, SuspendFunction {
        e(Object obj) {
            super(1, obj, sj0.a.class, "endSession", "endSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Result<Unit>> continuation) {
            return ((sj0.a) ((CallableReference) this).receiver).b(continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function1 function1, b2 b2Var, Result result) {
        Intrinsics.checkNotNullParameter(result, "it");
        x(b2Var, false);
        if (result instanceof Result.Success) {
            function1.invoke((Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(b2 b2Var) {
        x(b2Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, List list3, Function1 function4, Function0 function0, Function1 function5, Function1 function6, int i, int i2, n1.m mVar, int i3) {
        v(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, function6, mVar, b3.a(i | 1), b3.a(i2));
        return Unit.INSTANCE;
    }

    private static final void D(final boolean z, final boolean z2, final boolean z3, final List<String> list, final String str, final List<? extends ui0.a.C0085a> list2, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super ui0.a.C0085a, Unit> function3, final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list3, final Function1<? super OptionItem, Unit> function4, final Function0<Unit> function0, final Function0<Unit> function5, n1.m mVar, final int i, final int i2) {
        int i3;
        int i4;
        final Function0<Unit> function6;
        n1.m mVarA = mVar.A(1315264189);
        if ((i & 6) == 0) {
            i3 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.t(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(list) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.changed(str) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= mVarA.P(list2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= mVarA.P(function1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= mVarA.P(function2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= mVarA.P(function3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.P(list3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.P(function4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            function6 = function5;
            i4 |= mVarA.P(function6) ? 256 : 128;
        } else {
            function6 = function5;
        }
        int i5 = i4;
        if (mVarA.e(((i3 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true, i3 & 1)) {
            if (w.P()) {
                w.Y(1315264189, i3, i5, "com.salesforce.android.smi.ui.internal.screens.options.DefaultScreen (ConversationOptionsScreen.kt:163)");
            }
            int i6 = i3 >> 3;
            v0.O(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), z3, list, str, list2, function1, function2, function3, false, v.e(1984158693, true, new Function2() { // from class: sj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.E(list3, function4, z, function0, z2, function6, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i6 & 29360128) | (i6 & 112) | 805306374 | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | (3670016 & i6), 256);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return n.F(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(List list, Function1 function1, boolean z, Function0 function0, boolean z2, Function0 function2, n1.m mVar, int i) {
        int i2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1984158693, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.DefaultScreen.<anonymous> (ConversationOptionsScreen.kt:174)");
            }
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            zj0.a.c cVar = zj0.a.c.a;
            d0 d0VarA = c0.a(jVar.r(cVar.a()), b2.e.a.k(), mVar, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarH);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            g0 g0Var = g0.a;
            tj0.e.e(null, list, function1, mVar, 0, 1);
            if (z) {
                mVar.s(-776898770);
                String strA = e3.h.a(ui0.h.C1, mVar, 0);
                z7 z7Var = z7.a;
                int i3 = z7.b;
                p004xi0.d.g(null, strA, false, zj0.k.j(z7Var, mVar, i3).getOptions().getParticipantClientMenuButton(), zj0.k.j(z7Var, mVar, i3).getOptions().getParticipantClientMenuButtonText(), null, o0.h.d(zj0.a.d.a.a()), u.a(zj0.a.f.a.a(), zj0.k.j(z7Var, mVar, i3).getOptions().getParticipantClientMenuButtonBorder()), false, p2.e(cVar.f()), function0, mVar, 805306368, 0, 293);
                mVar.q();
                i2 = -784752589;
            } else {
                i2 = -784752589;
                mVar.s(-784752589);
                mVar.q();
            }
            if (z2) {
                mVar.s(-776015549);
                String strA2 = e3.h.a(ui0.h.F, mVar, 0);
                z7 z7Var2 = z7.a;
                int i4 = z7.b;
                p004xi0.d.g(null, strA2, false, zj0.k.j(z7Var2, mVar, i4).getOptions().getParticipantClientMenuButton(), zj0.k.j(z7Var2, mVar, i4).getOptions().getParticipantClientMenuButtonText(), null, o0.h.d(zj0.a.d.a.a()), u.a(zj0.a.f.a.a(), zj0.k.j(z7Var2, mVar, i4).getOptions().getParticipantClientMenuButtonBorder()), false, p2.e(cVar.f()), function2, mVar, 805306368, 0, 293);
            } else {
                mVar.s(i2);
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
    public static final Unit F(boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, List list3, Function1 function4, Function0 function0, Function0 function5, int i, int i2, n1.m mVar, int i3) {
        D(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, mVar, b3.a(i | 1), b3.a(i2));
        return Unit.INSTANCE;
    }

    private static final void G(final Function1<? super Continuation<? super Result<Unit>>, ? extends Object> function1, final Function1<? super Result<? extends Object>, Unit> function2, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-1473925552);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1473925552, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.EndSessionLeaveDialog (ConversationOptionsScreen.kt:221)");
            }
            LeaveScreenDialogText leaveScreenDialogText = new LeaveScreenDialogText(e3.h.a(ui0.h.H, mVarA, 0), e3.h.a(ui0.h.G, mVarA, 0), e3.h.a(ui0.h.D, mVarA, 0), e3.h.a(ui0.h.C, mVarA, 0), e3.h.a(ui0.h.w0, mVarA, 0), e3.h.a(ui0.h.E, mVarA, 0));
            z7 z7Var = z7.a;
            int i3 = z7.b;
            y0.h(null, leaveScreenDialogText, new LeaveScreenDialogColors(zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationBackground(), 0L, zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonBackground(), zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonText(), zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonBorder(), zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonCancelBackground(), zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonCancelText(), zj0.k.j(z7Var, mVarA, i3).getOptions().getEndChatConfirmationButtonCancelBorder(), 2, null), function1, function2, mVarA, (i2 << 9) & 64512, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sj0.d
                public final Object invoke(Object obj, Object obj2) {
                    return n.H(function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(Function1 function1, Function1 function2, int i, n1.m mVar, int i2) {
        G(function1, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    public static final void m(@NotNull final vi0.l lVar, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> function0, @NotNull final sj0.a aVar, @Nullable o oVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        o oVar2;
        final o oVar3;
        final o oVar4;
        int i4;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(function0, "navigateToTranscriptViewer");
        Intrinsics.checkNotNullParameter(aVar, "sharedViewModel");
        n1.m mVarA = mVar.A(-1452946513);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? mVarA.changed(aVar) : mVarA.P(aVar) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                oVar2 = oVar;
                int i5 = mVarA.P(oVar2) ? 16384 : 8192;
                i3 |= i5;
            } else {
                oVar2 = oVar;
            }
            i3 |= i5;
        } else {
            oVar2 = oVar;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 16) != 0) {
                    i4 = i3 & (-57345);
                    oVar4 = oVar2;
                } else {
                    oVar4 = oVar2;
                    i4 = i3;
                }
            } else if ((i2 & 16) != 0) {
                a aVar2 = new a(aVar);
                s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                int i6 = i3;
                r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(o.class), sVarC, (String) null, aVar2, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                mVarA = mVarA;
                oVar4 = (o) r1VarC;
                i4 = i6 & (-57345);
            } else {
                oVar4 = oVar2;
                i4 = i3;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1452946513, i4, -1, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsRoute (ConversationOptionsScreen.kt:58)");
            }
            int i7 = i4;
            v4 v4VarA = w5.a.a(oVar4.t(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA2 = w5.a.a(oVar4.s(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA3 = w5.a.a(oVar4.u(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA4 = w5.a.a(oVar4.r(), (e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            boolean allowTranscriptDownload = lVar.getUiConfiguration().getTranscriptConfiguration().getAllowTranscriptDownload();
            boolean allowEndChat = lVar.getUiConfiguration().getConversationOptionsConfiguration().getAllowEndChat();
            boolean useHumanAgentAvatar = lVar.getUiConfiguration().getAgentConfiguration().getUseHumanAgentAvatar();
            List<String> listN = n(v4VarA);
            String strQ = q(v4VarA2);
            List<ui0.a.C0085a> listR = r(v4VarA3);
            boolean zP = mVarA.P(oVar4);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new c(oVar4);
                mVarA.G(objN);
            }
            Function1 function2 = (KFunction) objN;
            boolean zP2 = mVarA.P(oVar4);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new d(oVar4);
                mVarA.G(objN2);
            }
            Function1 function3 = (KFunction) objN2;
            List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> listS = s(v4VarA4);
            boolean z = (i7 & 7168) == 2048 || ((i7 & 4096) != 0 && mVarA.P(aVar));
            Object objN3 = mVarA.N();
            if (z || objN3 == n1.m.a.a()) {
                objN3 = new e(aVar);
                mVarA.G(objN3);
            }
            Function1 function4 = (KFunction) objN3;
            Function1 function5 = function2;
            Function1 function6 = function3;
            int i8 = i7 & 112;
            boolean zP3 = mVarA.P(oVar4) | (i8 == 32);
            Object objN4 = mVarA.N();
            if (zP3 || objN4 == n1.m.a.a()) {
                objN4 = new Function1() { // from class: sj0.b
                    public final Object invoke(Object obj) {
                        return n.t(oVar4, function1, (ui0.a.C0085a) obj);
                    }
                };
                mVarA.G(objN4);
            }
            Function1 function7 = (Function1) objN4;
            boolean zP4 = (i8 == 32) | mVarA.P(oVar4);
            Object objN5 = mVarA.N();
            if (zP4 || objN5 == n1.m.a.a()) {
                objN5 = new Function1() { // from class: sj0.e
                    public final Object invoke(Object obj) {
                        return n.u(oVar4, function1, (OptionItem) obj);
                    }
                };
                mVarA.G(objN5);
            }
            Function1 function8 = (Function1) objN5;
            Function1 function9 = function4;
            boolean z2 = i8 == 32;
            Object objN6 = mVarA.N();
            if (z2 || objN6 == n1.m.a.a()) {
                objN6 = new Function1() { // from class: sj0.f
                    public final Object invoke(Object obj) {
                        return n.o(function1, (String) obj);
                    }
                };
                mVarA.G(objN6);
            }
            o oVar5 = oVar4;
            n1.m mVar2 = mVarA;
            v(allowTranscriptDownload, allowEndChat, useHumanAgentAvatar, listN, strQ, listR, function5, function6, function7, listS, function8, function0, function9, (Function1) objN6, mVar2, 0, (i7 >> 3) & 112);
            mVarA = mVar2;
            if (w.P()) {
                w.X();
            }
            oVar3 = oVar5;
        } else {
            mVarA.n();
            oVar3 = oVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return n.p(lVar, function1, function0, aVar, oVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<String> n(v4<? extends List<String>> v4Var) {
        return (List) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function1 function1, String str) {
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(vi0.l lVar, Function1 function1, Function0 function0, sj0.a aVar, o oVar, int i, int i2, n1.m mVar, int i3) {
        m(lVar, function1, function0, aVar, oVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final String q(v4<String> v4Var) {
        return (String) v4Var.getValue();
    }

    private static final List<ui0.a.C0085a> r(v4<? extends List<? extends ui0.a.C0085a>> v4Var) {
        return (List) v4Var.getValue();
    }

    private static final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> s(v4<? extends List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem>> v4Var) {
        return (List) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(o oVar, Function1 function1, ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        oVar.x(c0085a);
        function1.invoke(c0085a.getEntryId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(o oVar, Function1 function1, OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        oVar.w(optionItem);
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }

    public static final void v(final boolean z, final boolean z2, final boolean z3, @NotNull final List<String> list, @NotNull final String str, @NotNull final List<? extends ui0.a.C0085a> list2, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super Integer, Unit> function2, @NotNull final Function1<? super ui0.a.C0085a, Unit> function3, @NotNull final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list3, @NotNull final Function1<? super OptionItem, Unit> function4, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Continuation<? super Result<Unit>>, ? extends Object> function5, @NotNull final Function1<? super String, Unit> function6, @Nullable n1.m mVar, final int i, final int i2) {
        boolean z4;
        int i3;
        int i4;
        n1.m mVar2;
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
        n1.m mVarA = mVar.A(794098484);
        if ((i & 6) == 0) {
            z4 = z;
            i3 = i | (mVarA.t(z4) ? 4 : 2);
        } else {
            z4 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.t(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(list) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(list2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= mVarA.P(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= mVarA.P(list3) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.P(function4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.P(function5) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.P(function6) ? NewHope.SENDB_BYTES : 1024;
        }
        int i6 = i4;
        if (mVarA.e(((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true, i5 & 1)) {
            if (w.P()) {
                w.Y(794098484, i5, i6, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsScreen (ConversationOptionsScreen.kt:104)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            boolean z5 = (i6 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z5 || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: sj0.h
                    public final Object invoke() {
                        return n.y(function6, b2Var);
                    }
                };
                mVarA.G(objN2);
            }
            Function0 function7 = (Function0) objN2;
            d.m.g(true, function7, mVarA, 6, 0);
            final boolean z6 = z4;
            mVar2 = mVarA;
            m2.x(e3.h.a(ui0.h.N0, mVarA, 0), function7, null, null, zj0.k.j(z7.a, mVarA, z7.b).getOptions().getParticipantClientMenuBackground(), v.e(-1848696125, true, new Function3() { // from class: sj0.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return n.z(function5, function6, z6, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, b2Var, (Function1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar2, 54), mVar2, 196608, 12);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sj0.j
                public final Object invoke(Object obj, Object obj2) {
                    return n.C(z, z2, z3, list, str, list2, function1, function2, function3, list3, function4, function0, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean w(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void x(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Function1 function1, b2 b2Var) {
        if (w(b2Var)) {
            x(b2Var, false);
        } else {
            function1.invoke((Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit z(Function1 function1, final Function1 function2, boolean z, boolean z2, boolean z3, List list, String str, List list2, Function1 function3, Function1 function4, Function1 function5, List list3, Function1 function6, Function0 function0, final b2 b2Var, Function1 function7, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function7, "$unused$var$");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1848696125, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.ConversationOptionsScreen.<anonymous> (ConversationOptionsScreen.kt:120)");
            }
            boolean zW = w(b2Var);
            if (zW) {
                mVar.s(1519487168);
                boolean zChanged = mVar.changed(function2);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: sj0.k
                        public final Object invoke(Object obj) {
                            return n.A(function2, b2Var, (Result) obj);
                        }
                    };
                    mVar.G(objN);
                }
                G(function1, (Function1) objN, mVar, 0);
                mVar.q();
            } else {
                if (zW) {
                    mVar.s(1519485766);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(1519495800);
                Object objN2 = mVar.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: sj0.l
                        public final Object invoke() {
                            return n.B(b2Var);
                        }
                    };
                    mVar.G(objN2);
                }
                D(z, z2, z3, list, str, list2, function3, function4, function5, list3, function6, function0, (Function0) objN2, mVar, 0, KyberEngine.KyberPolyBytes);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }
}
