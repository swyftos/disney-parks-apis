package p003zk0;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;
import po0.k;
import po0.n0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\nB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lzk0/o;", "Landroidx/lifecycle/r1;", "", "startAttachmentId", "Lpo0/i;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachments", "<init>", "(Ljava/lang/String;Lpo0/i;)V", "a", "Ljava/lang/String;", "Lkotlinx/coroutines/flow/StateFlow;", "b", "Lkotlinx/coroutines/flow/StateFlow;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "()Lkotlinx/coroutines/flow/StateFlow;", "attachmentsList", "", "c", "t", "initialIndex", "d", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttachmentViewerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentViewerViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,43:1\n49#2:44\n51#2:48\n46#3:45\n51#3:47\n105#4:46\n*S KotlinDebug\n*F\n+ 1 AttachmentViewerViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerViewModel\n*L\n23#1:44\n23#1:48\n23#1:45\n23#1:47\n23#1:46\n*E\n"})
public final class o extends r1 {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String startAttachmentId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<FileAsset>> attachmentsList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Integer> initialIndex;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b implements i<Integer> {
        final /* synthetic */ i a;
        final /* synthetic */ o b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AttachmentViewerViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n24#3:51\n360#4,7:52\n*S KotlinDebug\n*F\n+ 1 AttachmentViewerViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/attachmentViewer/AttachmentViewerViewModel\n*L\n24#1:52,7\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ j a;
            final /* synthetic */ o b;

            /* JADX INFO: renamed from: zk0.o$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.attachmentViewer.AttachmentViewerViewModel$special$$inlined$map$1$2", f = "AttachmentViewerViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0070a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0070a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar, o oVar) {
                this.a = jVar;
                this.b = oVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0070a c0070a;
                if (continuation instanceof C0070a) {
                    c0070a = (C0070a) continuation;
                    int i = c0070a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0070a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0070a = new C0070a(continuation);
                    }
                } else {
                    c0070a = new C0070a(continuation);
                }
                Object obj2 = c0070a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0070a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.a;
                    Iterator it = ((List) obj).iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(((FileAsset) it.next()).getId(), this.b.startAttachmentId)) {
                            break;
                        }
                        i3++;
                    }
                    Integer numBoxInt = Boxing.boxInt(i3);
                    c0070a.p = 1;
                    if (jVar.emit(numBoxInt, c0070a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public b(i iVar, o oVar) {
            this.a = iVar;
            this.b = oVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public o(@Nullable String str, @NotNull i<? extends List<? extends FileAsset>> iVar) {
        Intrinsics.checkNotNullParameter(iVar, "attachments");
        this.startAttachmentId = str;
        p0 p0VarA = s1.a(this);
        n0.a aVar = n0.a;
        StateFlow<List<FileAsset>> stateFlowE0 = k.e0(iVar, p0VarA, aVar.d(), CollectionsKt.emptyList());
        this.attachmentsList = stateFlowE0;
        this.initialIndex = k.e0(new b(stateFlowE0, this), s1.a(this), aVar.c(), 0);
    }

    @NotNull
    public final StateFlow<List<FileAsset>> s() {
        return this.attachmentsList;
    }

    @NotNull
    public final StateFlow<Integer> t() {
        return this.initialIndex;
    }
}
