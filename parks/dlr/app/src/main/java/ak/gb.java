package ak;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.sessionreplay.processing.batch.BatchStorageProcessor$getBatchesFromStorage$1", f = "BatchStorageProcessor.kt", i = {0}, l = {41}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nBatchStorageProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatchStorageProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/BatchStorageProcessor$getBatchesFromStorage$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1855#2,2:56\n*S KotlinDebug\n*F\n+ 1 BatchStorageProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/BatchStorageProcessor$getBatchesFromStorage$1\n*L\n36#1:56,2\n*E\n"})
public final class gb extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Pair<? extends Long, ? extends e4>>, Continuation<? super Unit>, Object> {
    public rb o;
    public Iterator p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ rb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(rb rbVar, Continuation<? super gb> continuation) {
        super(2, continuation);
        this.s = rbVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        gb gbVar = new gb(this.s, continuation);
        gbVar.r = obj;
        return gbVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        gb gbVar = new gb(this.s, (Continuation) obj2);
        gbVar.r = (SequenceScope) obj;
        return gbVar.invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SequenceScope sequenceScope;
        rb rbVar;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.q;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.r;
            ec ecVar = this.s.a;
            ArrayList arrayList = new ArrayList();
            String[] strArrN = ecVar.a.n(ecVar.e);
            if (strArrN == null) {
                ecVar.c.l("error while listing folder, returning an empty array.");
            } else {
                Iterator it2 = ArrayIteratorKt.iterator(strArrN);
                while (it2.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf(Long.parseLong((String) it2.next())));
                    } catch (NumberFormatException e) {
                        wd.a(ecVar.c, "Failed to parse the file name to Long", e);
                    }
                }
                CollectionsKt.sort(arrayList);
            }
            rbVar = this.s;
            it = arrayList.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.p;
            rbVar = this.o;
            sequenceScope = (SequenceScope) this.r;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            ec ecVar2 = rbVar.a;
            ecVar2.c.f("Retrieving file content for id " + jLongValue);
            byte[] bArrP = ecVar2.a.p(ecVar2.e + File.separator + jLongValue);
            cj.c cVar = e4.c;
            e4 e4Var = null;
            if (bArrP != null) {
                if (bArrP.length <= 4) {
                    e4.c.h("couldn't transform bytes because data is too small");
                } else {
                    int iA = e4.a.a(bArrP, 0);
                    if (iA == 1) {
                        try {
                            int iA2 = e4.a.a(bArrP, 4);
                            String strB = e4.a.b(bArrP, iA2);
                            int iA3 = e4.a.a(bArrP, iA2 + 8);
                            Intrinsics.checkNotNullParameter(bArrP, "bytes");
                            byte[] bArr = new byte[iA3];
                            System.arraycopy(bArrP, iA2 + 12, bArr, 0, iA3);
                            e4Var = new e4(strB, bArr);
                        } catch (Exception e2) {
                            wd.a(e4.c, "couldn't transform bytes because of an unexpected error", e2);
                        }
                    } else {
                        e4.c.h("couldn't transform bytes because version " + iA + " is unknown");
                    }
                }
            }
            if (e4Var == null) {
                rbVar.a(jLongValue);
            } else {
                Pair pair = new Pair(Boxing.boxLong(jLongValue), e4Var);
                this.r = sequenceScope;
                this.o = rbVar;
                this.p = it;
                this.q = 1;
                if (sequenceScope.yield(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
