package p001yi0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.api.rest.QueryDirection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import ii0.DatabaseConversationEntry;
import ii0.DatabaseConversationEntryWithRelated;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w8.o0;
import w8.p0;
import w8.r0;
import w8.w;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001#B¹\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012~\u0010\u0013\u001az\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0006\u0012(\u0010\u0016\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014¢\u0006\u0004\b\u0017\u0010\u0018J*\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u0004\u0018\u00010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u001e0\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u0004\u0018\u00010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u001e0\u0010H\u0002¢\u0006\u0004\b!\u0010 J\u0010\u0010#\u001a\u00020\"H\u0096@¢\u0006\u0004\b#\u0010$J,\u0010'\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030%H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R\u008c\u0001\u0010\u0013\u001az\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*R6\u0010\u0016\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00100\u001a\n .*\u0004\u0018\u00010-0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010/R\u0018\u00103\u001a\u00020\f*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lyi0/a;", "Lw8/r0;", "", "Lii0/f;", "Ljava/util/UUID;", "conversationId", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "limit", "", "timestamp", "Lcom/salesforce/android/smi/network/api/rest/QueryDirection;", "comparison", "Lkotlin/coroutines/Continuation;", "Lcom/salesforce/android/smi/common/api/Result;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "", "getConversationEntries", "Lkotlin/Function2;", "", "saveConversationEntries", "<init>", "(Ljava/util/UUID;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;)V", "Lw8/w;", "loadType", "Lw8/r0$b;", "g", "(Ljava/lang/Long;ILw8/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw8/o0$b$c;", "e", "(Ljava/util/List;)Lii0/f;", "d", "Lw8/r0$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw8/p0;", "state", "b", "(Lw8/w;Lw8/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "Lkotlin/jvm/functions/Function5;", "c", "Lkotlin/jvm/functions/Function2;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "f", "(Lw8/w;)Lcom/salesforce/android/smi/network/api/rest/QueryDirection;", "toQueryDirection", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConversationEntryRemoteMediator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationEntryRemoteMediator.kt\ncom/salesforce/android/smi/database/storage/ConversationEntryRemoteMediator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n295#2,2:137\n295#2,2:139\n*S KotlinDebug\n*F\n+ 1 ConversationEntryRemoteMediator.kt\ncom/salesforce/android/smi/database/storage/ConversationEntryRemoteMediator\n*L\n117#1:137,2\n127#1:139,2\n*E\n"})
public final class a extends r0<Integer, DatabaseConversationEntryWithRelated> {
    private static final String f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UUID conversationId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function5<UUID, Integer, Long, QueryDirection, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object> getConversationEntries;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2<List<? extends ConversationEntry>, Continuation<? super Unit>, Object> saveConversationEntries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Logger logger;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.storage.ConversationEntryRemoteMediator", f = "ConversationEntryRemoteMediator.kt", i = {}, l = {75, 88}, m = "load", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return a.this.g(null, 0, null, this);
        }
    }

    static {
        String name = a.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        f = name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(UUID uuid, Function5<? super UUID, ? super Integer, ? super Long, ? super QueryDirection, ? super Continuation<? super Result<? extends List<? extends ConversationEntry>>>, ? extends Object> function5, Function2<? super List<? extends ConversationEntry>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(function5, "getConversationEntries");
        Intrinsics.checkNotNullParameter(function2, "saveConversationEntries");
        this.conversationId = uuid;
        this.getConversationEntries = function5;
        this.saveConversationEntries = function2;
        this.logger = Logger.getLogger(f);
    }

    private final DatabaseConversationEntryWithRelated d(List<o0.b.c<Integer, DatabaseConversationEntryWithRelated>> list) {
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        Iterator<T> it = list.iterator();
        do {
            databaseConversationEntryWithRelated = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            for (Object obj2 : ((o0.b.c) it.next()).c()) {
                if (!((DatabaseConversationEntryWithRelated) obj2).getConversationEntry().getIsDirty()) {
                    obj = obj2;
                    break;
                }
            }
            databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) obj;
        } while (databaseConversationEntryWithRelated == null);
        return databaseConversationEntryWithRelated;
    }

    private final DatabaseConversationEntryWithRelated e(List<o0.b.c<Integer, DatabaseConversationEntryWithRelated>> list) {
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated;
        Iterator it = CollectionsKt.asReversed(list).iterator();
        do {
            databaseConversationEntryWithRelated = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            for (Object obj2 : CollectionsKt.asReversed(((o0.b.c) it.next()).c())) {
                if (!((DatabaseConversationEntryWithRelated) obj2).getConversationEntry().getIsDirty()) {
                    obj = obj2;
                    break;
                }
            }
            databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) obj;
        } while (databaseConversationEntryWithRelated == null);
        return databaseConversationEntryWithRelated;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final QueryDirection f(w wVar) throws NoWhenBranchMatchedException {
        int i = b.a[wVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return QueryDirection.Ascending;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return QueryDirection.Descending;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f1, code lost:
    
        if (r10.invoke(r11, r6) == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Long l, int i, w wVar, Continuation<? super r0.b> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.l = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objInvoke = cVar2.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar2.l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.throwOnFailure(objInvoke);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objInvoke);
                }
                return new r0.b.b(false);
            }
            ResultKt.throwOnFailure(objInvoke);
            QueryDirection queryDirectionF = f(wVar);
            this.logger.log(Level.INFO, "Querying entries - conversationId: " + this.conversationId + " | timestamp: " + l + " | direction " + queryDirectionF);
            Function5<UUID, Integer, Long, QueryDirection, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object> function5 = this.getConversationEntries;
            UUID uuid = this.conversationId;
            Integer numBoxInt = Boxing.boxInt(i);
            cVar2.l = 1;
            objInvoke = function5.invoke(uuid, numBoxInt, l, queryDirectionF, cVar2);
            if (objInvoke == coroutine_suspended) {
            }
            return coroutine_suspended;
            Result result = (Result) objInvoke;
            if (!(result instanceof Result.Success)) {
                if (Intrinsics.areEqual(result, Result.Empty.INSTANCE)) {
                    this.logger.log(Level.INFO, "Query Empty response");
                    return new r0.b.b(true);
                }
                if (!(result instanceof Result.Error)) {
                    r0.b.a aVar = new r0.b.a(new Exception("Query unknown response"));
                    this.logger.log(Level.WARNING, aVar.a().getMessage());
                    return aVar;
                }
                this.logger.log(Level.WARNING, "Query Error response: " + ((Result.Error) result).getException().getMessage());
                return new r0.b.a(((Result.Error) result).getException());
            }
            this.logger.log(Level.INFO, "Query Success response: entries found - " + ((List) ((Result.Success) result).getData()).size() + " | start: " + ((ConversationEntry) CollectionsKt.first((List) ((Result.Success) result).getData())).getTimestamp() + " | end: " + ((ConversationEntry) CollectionsKt.last((List) ((Result.Success) result).getData())).getTimestamp());
            Function2<List<? extends ConversationEntry>, Continuation<? super Unit>, Object> function2 = this.saveConversationEntries;
            Object data = ((Result.Success) result).getData();
            cVar2.l = 2;
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "MediatorError: " + e.getMessage());
            return new r0.b.a(e);
        }
    }

    public Object a(Continuation<? super r0.a> continuation) {
        return r0.a.SKIP_INITIAL_REFRESH;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public Object b(w wVar, p0<Integer, DatabaseConversationEntryWithRelated> p0Var, Continuation<? super r0.b> continuation) throws NoWhenBranchMatchedException {
        DatabaseConversationEntryWithRelated databaseConversationEntryWithRelatedD;
        DatabaseConversationEntry conversationEntry;
        this.logger.log(Level.INFO, "Load type: " + wVar + " Pages loaded: " + p0Var.c().size());
        int[] iArr = b.a;
        int i = iArr[wVar.ordinal()];
        Long lBoxLong = null;
        if (i == 1) {
            databaseConversationEntryWithRelatedD = null;
        } else if (i == 2) {
            databaseConversationEntryWithRelatedD = d(p0Var.c());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            databaseConversationEntryWithRelatedD = e(p0Var.c());
        }
        if (databaseConversationEntryWithRelatedD != null && (conversationEntry = databaseConversationEntryWithRelatedD.getConversationEntry()) != null) {
            lBoxLong = Boxing.boxLong(conversationEntry.getTimestamp());
        }
        return g(lBoxLong, iArr[wVar.ordinal()] == 1 ? p0Var.b().d : p0Var.b().a, wVar, continuation);
    }
}
