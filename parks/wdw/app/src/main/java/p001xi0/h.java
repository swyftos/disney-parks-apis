package p001xi0;

import android.content.Context;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import oo0.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u001a\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&RB\u0010.\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110)j\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011`+0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-RE\u00103\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110)j\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011`+0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102¨\u00064"}, d2 = {"Lxi0/h;", "", "Landroid/content/Context;", "appContext", "Ljk0/e;", "restService", "Lyi0/c;", "fileFactory", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Landroid/content/Context;Ljk0/e;Lyi0/c;Lkotlinx/coroutines/l0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "attachment", "Ljava/io/File;", "j", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/common/api/Result;", "result", "", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Lcom/salesforce/android/smi/common/api/Result;)V", "", "attachments", "i", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "a", "Landroid/content/Context;", "b", "Ljk0/e;", "c", "Lyi0/c;", "d", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "e", "Ljava/util/logging/Logger;", "logger", "Lpo0/d0;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "f", "Lpo0/d0;", "stateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "g", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "flow", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/FileRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,128:1\n1#2:129\n230#3,5:130\n*S KotlinDebug\n*F\n+ 1 FileRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/FileRepository\n*L\n111#1:130,5\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String i = h.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Context appContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final jk0.e restService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final yi0.c fileFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final d0<HashMap<String, Result<File>>> stateFlow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<HashMap<String, Result<File>>> flow;

    /* JADX INFO: renamed from: xi0.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lxi0/h$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljk0/e;", "restService", "Lyi0/c;", "fileFactory", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lxi0/h;", "a", "(Landroid/content/Context;Ljk0/e;Lyi0/c;Lkotlinx/coroutines/l0;)Lxi0/h;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ h b(Companion companion, Context context, jk0.e eVar, yi0.c cVar, l0 l0Var, int i, Object obj) {
            if ((i & 4) != 0) {
                cVar = new yi0.c(a.a.c(context), null, 2, null);
            }
            if ((i & 8) != 0) {
                l0Var = g1.b();
            }
            return companion.a(context, eVar, cVar, l0Var);
        }

        @NotNull
        public final h a(@NotNull Context context, @NotNull jk0.e restService, @NotNull yi0.c fileFactory, @NotNull l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(restService, "restService");
            Intrinsics.checkNotNullParameter(fileFactory, "fileFactory");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new h(applicationContext, restService, fileFactory, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$read$2", f = "FileRepository.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFileRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/FileRepository$read$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1563#2:129\n1634#2,3:130\n*S KotlinDebug\n*F\n+ 1 FileRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/FileRepository$read$2\n*L\n37#1:129\n37#1:130,3\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Result<? extends File>>>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ List<FileAsset> q;
        final /* synthetic */ h r;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$read$2$1$1", f = "FileRepository.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends File>>, Object> {
            int o;
            final /* synthetic */ h p;
            final /* synthetic */ FileAsset q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar, FileAsset fileAsset, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = hVar;
                this.q = fileAsset;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                h hVar = this.p;
                FileAsset fileAsset = this.q;
                this.o = 1;
                Object objH = hVar.h(fileAsset, this);
                return objH == coroutine_suspended ? coroutine_suspended : objH;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<? extends File>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(List<? extends FileAsset> list, h hVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = list;
            this.r = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.q, this.r, continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            p0 p0Var = (p0) this.p;
            List<FileAsset> list = this.q;
            h hVar = this.r;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i.b(p0Var, (CoroutineContext) null, (r0) null, new a(hVar, (FileAsset) it.next(), null), 3, (Object) null));
            }
            this.o = 1;
            Object objA = f.a(arrayList, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<? extends Result<? extends File>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository", f = "FileRepository.kt", i = {0}, l = {83}, m = "read", n = {"attachment"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return h.this.h(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\f\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"xi0/h$d", "Lxi0/b;", "Ljava/io/File;", "Ljava/io/InputStream;", "", "d", "()Z", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cachedResult", "q", "(Ljava/io/File;)Z", "p", "response", "r", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "s", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends p001xi0.b<File, InputStream> {
        final /* synthetic */ FileAsset f;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$read$4", f = "FileRepository.kt", i = {}, l = {52}, m = "loadFromCache", n = {}, s = {}, v = 1)
        static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            int q;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return d.this.l(this);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$read$4", f = "FileRepository.kt", i = {0}, l = {79}, m = "saveProcessedResult", n = {"result"}, s = {"L$0"}, v = 1)
        static final class b extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            int r;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return d.this.o(null, this);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$read$4", f = "FileRepository.kt", i = {}, l = {69}, m = "sendRequest", n = {}, s = {}, v = 1)
        static final class c extends ContinuationImpl {
            /* synthetic */ Object o;
            int q;

            c(Continuation<? super c> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return d.this.p(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(FileAsset fileAsset, l0 l0Var) {
            super(l0Var);
            this.f = fileAsset;
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: d */
        public boolean getE() {
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p001xi0.b
        public Object l(Continuation<? super File> continuation) {
            a aVar;
            File file;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.q;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.q = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object objJ = aVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.q;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objJ);
                Result result = (Result) ((HashMap) h.this.stateFlow.getValue()).get(this.f.getId());
                if ((result instanceof Result.Empty) || (result instanceof Result.Loading)) {
                    file = null;
                } else if (result == null || (file = (File) com.salesforce.android.smi.common.api.ResultKt.getData(result)) == null) {
                    h hVar = h.this;
                    FileAsset fileAsset = this.f;
                    aVar.q = 1;
                    objJ = hVar.j(fileAsset, aVar);
                    if (objJ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                h.this.logger.log(Level.FINE, "Load file from cache: " + file);
                return file;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
            file = (File) objJ;
            h.this.logger.log(Level.FINE, "Load file from cache: " + file);
            return file;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p001xi0.b
        public Object p(Continuation<? super InputStream> continuation) throws Exception {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i = cVar.q;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cVar.q = i - Integer.MIN_VALUE;
                } else {
                    cVar = new c(continuation);
                }
            } else {
                cVar = new c(continuation);
            }
            Object objA = cVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = cVar.q;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                String url = this.f.getUrl();
                if (url != null) {
                    jk0.e eVar = h.this.restService;
                    cVar.q = 1;
                    objA = eVar.A(url, cVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                throw new Exception("Empty URL. Failed to fetch attachment");
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            Result result = (Result) objA;
            if (!(result instanceof Result.Success)) {
                if (result instanceof Result.Error) {
                    throw ((Result.Error) result).getException();
                }
                throw new Exception("unknown");
            }
            InputStream inputStream = (InputStream) ((Result.Success) result).getData();
            if (inputStream != null) {
                return inputStream;
            }
            throw new Exception("Empty URL. Failed to fetch attachment");
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public boolean k(File cachedResult) {
            boolean z = cachedResult == null && ((HashMap) h.this.stateFlow.getValue()).get(this.f.getId()) == null;
            h.this.logger.log(Level.INFO, "Load file is cached result dirty: " + z);
            if (z) {
                h.this.k(this.f, Result.Loading.INSTANCE);
            }
            return z;
        }

        @Override // p001xi0.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Object n(InputStream inputStream, Continuation<? super File> continuation) {
            return h.this.fileFactory.e(this.f.getName(), inputStream, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p001xi0.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Object o(File file, Continuation<? super File> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i = bVar.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.r = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object obj = bVar.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = bVar.r;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                yi0.c cVar = h.this.fileFactory;
                bVar.o = file;
                bVar.r = 1;
                if (cVar.d(file, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) bVar.o;
                ResultKt.throwOnFailure(obj);
            }
            h.this.k(this.f, new Result.Success(file));
            return file;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/File;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.FileRepository$readFile$2", f = "FileRepository.kt", i = {0}, l = {92, 96}, m = "invokeSuspend", n = {"inputFile"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super File>, Object> {
        Object o;
        int p;
        final /* synthetic */ FileAsset q;
        final /* synthetic */ h r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(FileAsset fileAsset, h hVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.q = fileAsset;
            this.r = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.q, this.r, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
        
            if (r6 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            File file;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    file = (File) this.o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (File) obj;
            }
            ResultKt.throwOnFailure(obj);
            file = this.q.getFile();
            yi0.c cVar = this.r.fileFactory;
            String name = this.q.getName();
            this.o = file;
            this.p = 1;
            obj = cVar.c(name, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            File file2 = (File) obj;
            if (file2.exists()) {
                return file2;
            }
            if (file == null) {
                return null;
            }
            yi0.c cVar2 = this.r.fileFactory;
            this.o = null;
            this.p = 2;
            obj = cVar2.d(file, this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super File> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ h(Context context, jk0.e eVar, yi0.c cVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, cVar, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(FileAsset fileAsset, Continuation<? super File> continuation) {
        return i.g(this.ioDispatcher, new e(fileAsset, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(FileAsset attachment, Result<? extends File> result) {
        Object value;
        HashMap map;
        Result result2 = (Result) ((HashMap) this.stateFlow.getValue()).get(attachment.getId());
        if (result2 instanceof Result.Success) {
            return;
        }
        if ((result instanceof Result.Success) || (result2 instanceof Result.Loading) || result2 == null) {
            d0<HashMap<String, Result<File>>> d0Var = this.stateFlow;
            do {
                value = d0Var.getValue();
                map = new HashMap((HashMap) value);
                map.put(attachment.getId(), result);
            } while (!d0Var.c(value, map));
            Unit unit = Unit.INSTANCE;
            this.logger.log(Level.INFO, "Update cache: " + result2 + " with result: " + result);
        }
    }

    @NotNull
    public final StateFlow<HashMap<String, Result<File>>> g() {
        return this.flow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object h(@NotNull FileAsset fileAsset, @NotNull Continuation<? super Result<? extends File>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.r = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objI = cVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI);
            d dVar = new d(fileAsset, this.ioDispatcher);
            cVar.o = fileAsset;
            cVar.r = 1;
            objI = dVar.i(cVar);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileAsset = (FileAsset) cVar.o;
            ResultKt.throwOnFailure(objI);
        }
        Result<? extends File> result = (Result) objI;
        this.logger.log(Level.FINE, "Load file result: " + result);
        if ((result instanceof Result.Error ? (Result.Error) result : null) != null) {
            this.logger.log(Level.WARNING, "Load file exception: " + ((Result.Error) result).getException().getMessage());
        }
        k(fileAsset, result);
        return objI;
    }

    @Nullable
    public final Object i(@NotNull List<? extends FileAsset> list, @NotNull Continuation<? super List<? extends Result<? extends File>>> continuation) {
        return q0.g(new b(list, this, null), continuation);
    }

    private h(Context context, jk0.e eVar, yi0.c cVar, l0 l0Var) {
        this.appContext = context;
        this.restService = eVar;
        this.fileFactory = cVar;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(i);
        d0<HashMap<String, Result<File>>> d0VarA = s0.a(new HashMap());
        this.stateFlow = d0VarA;
        this.flow = k.c(d0VarA);
    }
}
