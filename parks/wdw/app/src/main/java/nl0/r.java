package nl0;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.PreChatConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.n0;
import po0.s0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001BBK\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\"\b\u0002\u0010\t\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001b8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\"R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00070$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010-\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b8\u0006¢\u0006\f\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\"R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b7\u0010\"R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00070\u001b8\u0006¢\u0006\f\n\u0004\b9\u0010\u001d\u001a\u0004\b:\u0010\"R$\u0010@\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060=j\u0002`>0<0\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b?\u0010\"R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0<0\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010\"¨\u0006E"}, d2 = {"Lnl0/r;", "Lnl0/i;", "Landroidx/lifecycle/r1;", "sharedViewModel", "Lnl0/q;", "preChatViewMode", "Lkotlin/Function1;", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFieldValueProvider", "Lkotlin/Function0;", "", "submitForm", "<init>", "(Lnl0/i;Lnl0/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "u", "()Z", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "()V", "v", "Lnl0/i$a;", "status", "j", "(Lnl0/i$a;)V", "b", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/flow/StateFlow;", "c", "Lkotlinx/coroutines/flow/StateFlow;", "preChatFields", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "d", "getTermsAndConditions", "()Lkotlinx/coroutines/flow/StateFlow;", "termsAndConditions", "Lpo0/i;", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "e", "Lpo0/i;", "submittedFields", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "f", "Ljava/util/logging/Logger;", "logger", "Lpo0/d0;", "g", "Lpo0/d0;", "_displayValidationErrors", "h", "r", "displayValidationErrors", "i", "_viewMode", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "viewMode", "k", "t", "visibleFields", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "getRemoteConfiguration", "remoteConfiguration", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "a", "conversation", "l", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n49#2:89\n51#2:93\n49#2:94\n51#2:98\n49#2:99\n51#2:103\n46#3:90\n51#3:92\n46#3:95\n51#3:97\n46#3:100\n51#3:102\n105#4:91\n105#4:96\n105#4:101\n1869#5,2:104\n1740#5,3:106\n*S KotlinDebug\n*F\n+ 1 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n*L\n28#1:89\n28#1:93\n33#1:94\n33#1:98\n38#1:99\n38#1:103\n28#1:90\n28#1:92\n33#1:95\n33#1:97\n38#1:100\n38#1:102\n28#1:91\n33#1:96\n38#1:101\n70#1:104,2\n75#1:106,3\n*E\n"})
public final class r extends r1 implements i {
    public static final int m = 8;
    private static final String n = r.class.getName();
    private final /* synthetic */ i a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> submitForm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<PreChatField>> preChatFields;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<TermsAndConditions> termsAndConditions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final po0.i<List<FormField>> submittedFields;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final d0<Boolean> _displayValidationErrors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Boolean> displayValidationErrors;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final d0<q> _viewMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<q> viewMode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<FormField>> visibleFields;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.ConversationStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.SessionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.SubmissionReceipt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c implements po0.i<List<? extends PreChatField>> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n*L\n1#1,49:1\n50#2:50\n29#3:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: nl0.r$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatViewModel$special$$inlined$map$1$2", f = "PreChatViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0035a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0035a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0035a c0035a;
                List listEmptyList;
                List forms;
                PreChatConfiguration preChatConfiguration;
                if (continuation instanceof C0035a) {
                    c0035a = (C0035a) continuation;
                    int i = c0035a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0035a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0035a = new C0035a(continuation);
                    }
                } else {
                    c0035a = new C0035a(continuation);
                }
                Object obj2 = c0035a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0035a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    RemoteConfiguration remoteConfiguration = (RemoteConfiguration) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
                    if (remoteConfiguration == null || (forms = remoteConfiguration.getForms()) == null || (preChatConfiguration = (PreChatConfiguration) CollectionsKt.firstOrNull(forms)) == null || (listEmptyList = preChatConfiguration.getFormFields()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    c0035a.p = 1;
                    if (jVar.emit(listEmptyList, c0035a) == coroutine_suspended) {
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

        public c(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements po0.i<TermsAndConditions> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n*L\n1#1,49:1\n50#2:50\n34#3:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: nl0.r$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatViewModel$special$$inlined$map$2$2", f = "PreChatViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0036a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0036a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0036a c0036a;
                if (continuation instanceof C0036a) {
                    c0036a = (C0036a) continuation;
                    int i = c0036a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0036a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0036a = new C0036a(continuation);
                    }
                } else {
                    c0036a = new C0036a(continuation);
                }
                Object obj2 = c0036a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0036a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    RemoteConfiguration remoteConfiguration = (RemoteConfiguration) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
                    TermsAndConditions termsAndConditions = remoteConfiguration != null ? remoteConfiguration.getTermsAndConditions() : null;
                    c0036a.p = 1;
                    if (jVar.emit(termsAndConditions, c0036a) == coroutine_suspended) {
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

        public d(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements po0.i<List<? extends FormField>> {
        final /* synthetic */ po0.i a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n50#2:50\n39#3,3:51\n774#4:54\n865#4,2:55\n*S KotlinDebug\n*F\n+ 1 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel\n*L\n39#1:54\n39#1:55,2\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: nl0.r$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatViewModel$special$$inlined$map$3$2", f = "PreChatViewModel.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0037a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0037a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0037a c0037a;
                List preChatFields;
                if (continuation instanceof C0037a) {
                    c0037a = (C0037a) continuation;
                    int i = c0037a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0037a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0037a = new C0037a(continuation);
                    }
                } else {
                    c0037a = new C0037a(continuation);
                }
                Object obj2 = c0037a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0037a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    Result result = (Result) obj;
                    Conversation conversation = (Conversation) com.salesforce.android.smi.common.api.ResultKt.getData(result);
                    List listFilterNotNull = null;
                    if (conversation != null && (preChatFields = conversation.getPreChatFields()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (T t : preChatFields) {
                            if (!((PreChatField) t).isHidden()) {
                                arrayList.add(t);
                            }
                        }
                        Conversation conversation2 = (Conversation) com.salesforce.android.smi.common.api.ResultKt.getData(result);
                        List listPlus = CollectionsKt.plus(arrayList, conversation2 != null ? conversation2.getTermsAndConditions() : null);
                        if (listPlus != null) {
                            listFilterNotNull = CollectionsKt.filterNotNull(listPlus);
                        }
                    }
                    c0037a.p = 1;
                    if (jVar.emit(listFilterNotNull, c0037a) == coroutine_suspended) {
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

        public e(po0.i iVar) {
            this.a = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n"}, d2 = {"<anonymous>", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "preChatFields", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "termsAndConditions", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatViewModel$visibleFields$1", f = "PreChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPreChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel$visibleFields$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n774#2:89\n865#2,2:90\n*S KotlinDebug\n*F\n+ 1 PreChatViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatViewModel$visibleFields$1\n*L\n58#1:89\n58#1:90,2\n*E\n"})
    static final class f extends SuspendLambda implements Function3<List<? extends PreChatField>, TermsAndConditions, Continuation<? super List<? extends FormField>>, Object> {
        int o;
        /* synthetic */ Object p;
        /* synthetic */ Object q;
        final /* synthetic */ Function1<List<? extends PreChatField>, List<PreChatField>> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> function1, Continuation<? super f> continuation) {
            super(3, continuation);
            this.r = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<? extends PreChatField> list, TermsAndConditions termsAndConditions, Continuation<? super List<? extends FormField>> continuation) {
            f fVar = new f(this.r, continuation);
            fVar.p = list;
            fVar.q = termsAndConditions;
            return fVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            List list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list2 = (List) this.p;
            TermsAndConditions termsAndConditions = (TermsAndConditions) this.q;
            List arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!((PreChatField) obj2).isHidden()) {
                    arrayList.add(obj2);
                }
            }
            Function1<List<? extends PreChatField>, List<PreChatField>> function1 = this.r;
            if (function1 != null && (list = (List) function1.invoke(arrayList)) != null) {
                arrayList = list;
            }
            return CollectionsKt.filterNotNull(CollectionsKt.plus(arrayList, termsAndConditions));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public r(@NotNull i iVar, @NotNull q qVar, @Nullable Function1<? super List<? extends PreChatField>, ? extends List<? extends PreChatField>> function1, @NotNull Function0<Unit> function0) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(iVar, "sharedViewModel");
        Intrinsics.checkNotNullParameter(qVar, "preChatViewMode");
        Intrinsics.checkNotNullParameter(function0, "submitForm");
        this.a = iVar;
        this.submitForm = function0;
        c cVar = new c(getRemoteConfiguration());
        p0 p0VarA = s1.a(this);
        n0.a aVar = n0.a;
        StateFlow<List<PreChatField>> stateFlowE0 = po0.k.e0(cVar, p0VarA, aVar.d(), CollectionsKt.emptyList());
        this.preChatFields = stateFlowE0;
        StateFlow<TermsAndConditions> stateFlowE1 = po0.k.e0(new d(getRemoteConfiguration()), s1.a(this), aVar.d(), (Object) null);
        this.termsAndConditions = stateFlowE1;
        po0.i<List<FormField>> iVarA = po0.k.A(new e(a()));
        this.submittedFields = iVarA;
        this.logger = Logger.getLogger(n);
        d0<Boolean> d0VarA = s0.a(Boolean.FALSE);
        this._displayValidationErrors = d0VarA;
        this.displayValidationErrors = po0.k.c(d0VarA);
        d0<q> d0VarA2 = s0.a(qVar);
        this._viewMode = d0VarA2;
        this.viewMode = po0.k.c(d0VarA2);
        int i = b.a[qVar.ordinal()];
        if (i == 1 || i == 2) {
            iVarA = po0.k.m(stateFlowE0, stateFlowE1, new f(function1, null));
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        this.visibleFields = po0.k.e0(iVarA, s1.a(this), aVar.d(), CollectionsKt.emptyList());
    }

    private final boolean u() {
        Iterable iterable = (Iterable) this.visibleFields.getValue();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!((FormField) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }

    @Override // nl0.i, ll0.a
    @NotNull
    public StateFlow<Result<Conversation>> a() {
        return this.a.a();
    }

    @Override // nl0.i
    @NotNull
    public StateFlow<Result<RemoteConfiguration>> getRemoteConfiguration() {
        return this.a.getRemoteConfiguration();
    }

    @Override // nl0.i
    public void j(@NotNull i.a status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.a.j(status);
    }

    @NotNull
    public final StateFlow<Boolean> r() {
        return this.displayValidationErrors;
    }

    @NotNull
    public final StateFlow<q> s() {
        return this.viewMode;
    }

    @NotNull
    public final StateFlow<List<FormField>> t() {
        return this.visibleFields;
    }

    public final void v() {
        if (u()) {
            this.submitForm.invoke();
        } else {
            this.logger.log(Level.INFO, "Form has not been submitted because one or more of its fields are invalid.");
        }
    }

    public final void w() {
        this._displayValidationErrors.setValue(Boolean.TRUE);
        for (FormField formField : (Iterable) this.visibleFields.getValue()) {
            formField.setErrorType(formField.validate());
        }
    }
}
