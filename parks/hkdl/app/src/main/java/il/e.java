package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import jl.PickUpStatusDisplayModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0019\u0010\u0015J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u001a\u0010\u0015J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0081@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0081@¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006#"}, d2 = {"Lil/e;", C4Constants.LogDomain.DEFAULT, "Lfl/a;", "myExperienceRepository", "Lil/a0;", "translationUseCase", "Lil/m;", "myExperienceTemplateUseCase", "<init>", "(Lfl/a;Lil/a0;Lil/m;)V", C4Constants.LogDomain.DEFAULT, "transactionId", "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "i", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;)V", "item", C4Constants.LogDomain.DEFAULT, "g", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "b", "Ljl/l;", "c", "f", C4Constants.LogDomain.DEFAULT, "itemStatus", "d", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lfl/a;", "Lil/a0;", "Lil/m;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceDetailUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceDetailUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n774#2:129\n865#2,2:130\n295#2,2:132\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceDetailUseCase\n*L\n30#1:129\n30#1:130,2\n35#1:132,2\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final fl.a myExperienceRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final m myExperienceTemplateUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceDetailUseCase", f = "MyExperienceDetailUseCase.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {28, 32}, m = "getDetailById", n = {"transactionId", "transactionId", MethodChannelParams.DATA, "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-MyExperienceDetailUseCase$getDetailById$myExpItem$1"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        int r;
        int s;
        int t;
        /* synthetic */ Object u;
        int w;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return e.this.a(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceDetailUseCase", f = "MyExperienceDetailUseCase.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {79, 84, 88, 89}, m = "mapPickUpStatusDisplayModel", n = {"item", "item", "status", "item", "status", "item", "status"}, s = {"L$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        int m;
        /* synthetic */ Object n;
        int p;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return e.this.c(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceDetailUseCase", f = "MyExperienceDetailUseCase.kt", i = {0, 0}, l = {95}, m = "shouldDisplayPickUpStatus", n = {"item", "withPickUpNumber"}, s = {"L$0", "I$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object j;
        int k;
        /* synthetic */ Object l;
        int n;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return e.this.f(null, this);
        }
    }

    @Inject
    public e(fl.a aVar, a0 a0Var, m mVar) {
        Intrinsics.checkNotNullParameter(aVar, "myExperienceRepository");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(mVar, "myExperienceTemplateUseCase");
        this.myExperienceRepository = aVar;
        this.translationUseCase = a0Var;
        this.myExperienceTemplateUseCase = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00da  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r1 == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c7, code lost:
    
        if (r1 == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c9, code lost:
    
        return r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c7 -> B:25:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Continuation<? super MyExpItem> continuation) throws Exception {
        a aVar;
        String str2;
        MyExperienceResponse myExperienceResponse;
        String str3;
        Iterable iterable;
        Iterable iterable2;
        int i;
        int i2;
        Collection collection;
        Iterator it;
        Iterator it2;
        Object next;
        MyExpItem myExpItem;
        Object next2;
        MyExpItem myExpItem2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.w;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.w = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = aVar.w;
        if (i4 != 0) {
            if (i4 == 1) {
                str2 = (String) aVar.j;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = aVar.s;
                i2 = aVar.r;
                myExpItem2 = (MyExpItem) aVar.q;
                next2 = aVar.p;
                it = (Iterator) aVar.o;
                collection = (Collection) aVar.n;
                iterable = (Iterable) aVar.m;
                iterable2 = (Iterable) aVar.l;
                myExperienceResponse = (MyExperienceResponse) aVar.k;
                str3 = (String) aVar.j;
                ResultKt.throwOnFailure(objA);
            }
            if (((List) objA).contains(myExpItem2.getType())) {
                collection.add(next2);
            }
            if (it.hasNext()) {
                it2 = ((List) collection).iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((MyExpItem) next).getTxnhubId(), str3));
                myExpItem = (MyExpItem) next;
                if (myExpItem != null) {
                    i(myExpItem);
                }
                return myExpItem;
            }
            next2 = it.next();
            myExpItem2 = (MyExpItem) next2;
            m mVar = this.myExperienceTemplateUseCase;
            aVar.j = str3;
            aVar.k = SpillingKt.nullOutSpilledVariable(myExperienceResponse);
            aVar.l = SpillingKt.nullOutSpilledVariable(iterable2);
            aVar.m = SpillingKt.nullOutSpilledVariable(iterable);
            aVar.n = collection;
            aVar.o = it;
            aVar.p = next2;
            aVar.q = myExpItem2;
            aVar.r = i2;
            aVar.s = i;
            aVar.t = 0;
            aVar.w = 2;
            objA = mVar.a(aVar);
        } else {
            ResultKt.throwOnFailure(objA);
            fl.a aVar2 = this.myExperienceRepository;
            str2 = str;
            aVar.j = str2;
            aVar.w = 1;
            objA = aVar2.a(aVar);
        }
        MyExperienceResponse myExperienceResponse2 = (MyExperienceResponse) objA;
        List<MyExpItem> myExpItems = myExperienceResponse2.getMyExpItems();
        ArrayList arrayList = new ArrayList();
        Iterator it3 = myExpItems.iterator();
        myExperienceResponse = myExperienceResponse2;
        str3 = str2;
        iterable = myExpItems;
        iterable2 = iterable;
        i = 0;
        i2 = 0;
        collection = arrayList;
        it = it3;
        if (it.hasNext()) {
            it2 = ((List) collection).iterator();
            do {
                if (it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((MyExpItem) next).getTxnhubId(), str3));
            myExpItem = (MyExpItem) next;
            if (myExpItem != null) {
                i(myExpItem);
            }
            return myExpItem;
        }
        next2 = it.next();
        myExpItem2 = (MyExpItem) next2;
        m mVar2 = this.myExperienceTemplateUseCase;
        aVar.j = str3;
        aVar.k = SpillingKt.nullOutSpilledVariable(myExperienceResponse);
        aVar.l = SpillingKt.nullOutSpilledVariable(iterable2);
        aVar.m = SpillingKt.nullOutSpilledVariable(iterable);
        aVar.n = collection;
        aVar.o = it;
        aVar.p = next2;
        aVar.q = myExpItem2;
        aVar.r = i2;
        aVar.s = i;
        aVar.t = 0;
        aVar.w = 2;
        objA = mVar2.a(aVar);
    }

    public final Object b(MyExpItem myExpItem, Continuation<? super String> continuation) {
        String strA = el.a.a(myExpItem);
        return (el.a.b(myExpItem) != 30 || strA == null || StringsKt.isBlank(strA)) ? C4Constants.LogDomain.DEFAULT : this.translationUseCase.a(strA);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(MyExpItem myExpItem, Continuation<? super PickUpStatusDisplayModel> continuation) {
        b bVar;
        String strA;
        MyExpItem myExpItem2;
        int i;
        String str;
        Object objD;
        int i2;
        String str2;
        MyExpItem myExpItem3;
        Integer num;
        Integer num2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.p = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objF = bVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bVar.p;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objF);
            bVar.j = myExpItem;
            bVar.p = 1;
            objF = f(myExpItem, bVar);
            if (objF != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            myExpItem = (MyExpItem) bVar.j;
            ResultKt.throwOnFailure(objF);
        } else {
            if (i4 == 2) {
                i = bVar.m;
                strA = (String) bVar.k;
                myExpItem2 = (MyExpItem) bVar.j;
                ResultKt.throwOnFailure(objF);
                str = strA + objF;
                Integer numBoxInt = Boxing.boxInt(i);
                bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem2);
                bVar.k = str;
                bVar.m = i;
                bVar.p = 3;
                objD = d(numBoxInt, bVar);
                if (objD != coroutine_suspended) {
                    i2 = i;
                    str2 = str;
                    myExpItem3 = myExpItem2;
                    num = (Integer) objD;
                    Integer numBoxInt2 = Boxing.boxInt(i2);
                    bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem3);
                    bVar.k = str2;
                    bVar.l = num;
                    bVar.m = i2;
                    bVar.p = 4;
                    objF = e(numBoxInt2, bVar);
                    if (objF != coroutine_suspended) {
                        num2 = num;
                    }
                }
                return coroutine_suspended;
            }
            if (i4 == 3) {
                int i5 = bVar.m;
                String str3 = (String) bVar.k;
                myExpItem3 = (MyExpItem) bVar.j;
                ResultKt.throwOnFailure(objF);
                i2 = i5;
                str2 = str3;
                objD = objF;
                num = (Integer) objD;
                Integer numBoxInt3 = Boxing.boxInt(i2);
                bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem3);
                bVar.k = str2;
                bVar.l = num;
                bVar.m = i2;
                bVar.p = 4;
                objF = e(numBoxInt3, bVar);
                if (objF != coroutine_suspended) {
                    num2 = num;
                }
                return coroutine_suspended;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num2 = (Integer) bVar.l;
            str2 = (String) bVar.k;
            ResultKt.throwOnFailure(objF);
        }
        return new PickUpStatusDisplayModel(str2, num2, (String) objF);
        if (!((Boolean) objF).booleanValue()) {
            return null;
        }
        int iB = el.a.b(myExpItem);
        strA = this.translationUseCase.a("pickup_status.title." + iB + ".text");
        bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem);
        bVar.k = strA;
        bVar.m = iB;
        bVar.p = 2;
        Object objB = b(myExpItem, bVar);
        if (objB != coroutine_suspended) {
            myExpItem2 = myExpItem;
            i = iB;
            objF = objB;
            str = strA + objF;
            Integer numBoxInt4 = Boxing.boxInt(i);
            bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem2);
            bVar.k = str;
            bVar.m = i;
            bVar.p = 3;
            objD = d(numBoxInt4, bVar);
            if (objD != coroutine_suspended) {
                i2 = i;
                str2 = str;
                myExpItem3 = myExpItem2;
                num = (Integer) objD;
                Integer numBoxInt5 = Boxing.boxInt(i2);
                bVar.j = SpillingKt.nullOutSpilledVariable(myExpItem3);
                bVar.k = str2;
                bVar.l = num;
                bVar.m = i2;
                bVar.p = 4;
                objF = e(numBoxInt5, bVar);
                if (objF != coroutine_suspended) {
                    num2 = num;
                    return new PickUpStatusDisplayModel(str2, num2, (String) objF);
                }
            }
        }
        return coroutine_suspended;
    }

    public final Object d(Integer num, Continuation<? super Integer> continuation) {
        if (num != null && num.intValue() == 10) {
            return Boxing.boxInt(zk.f.d);
        }
        if (num != null && num.intValue() == 20) {
            return Boxing.boxInt(zk.f.e);
        }
        if (num != null && num.intValue() == 30) {
            return Boxing.boxInt(zk.f.f);
        }
        return null;
    }

    public final Object e(Integer num, Continuation<? super String> continuation) {
        if ((num == null || num.intValue() != 10) && ((num == null || num.intValue() != 20) && (num == null || num.intValue() != 30))) {
            return null;
        }
        return this.translationUseCase.a("pickup_status.description." + num + ".text");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(MyExpItem myExpItem, Continuation<? super Boolean> continuation) {
        c cVar;
        int i;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.n = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.n;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String strD = el.a.d(myExpItem);
            int i4 = (strD == null || !(StringsKt.isBlank(strD) ^ true)) ? 0 : 1;
            cVar.j = myExpItem;
            cVar.k = i4;
            cVar.n = 1;
            Object objB = b(myExpItem, cVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            int i5 = i4;
            obj = objB;
            i = i5;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cVar.k;
            myExpItem = (MyExpItem) cVar.j;
            ResultKt.throwOnFailure(obj);
        }
        boolean zIsBlank = StringsKt.isBlank((CharSequence) obj);
        int iB = el.a.b(myExpItem);
        if (iB == 10 || iB == 20) {
            z = true;
        } else if (iB != 30) {
            if (iB == 40) {
                z = true;
            } else if (iB == 50 || iB != 60) {
            }
        } else if (i != 0 && !zIsBlank) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final Object g(MyExpItem myExpItem, Continuation<? super Boolean> continuation) {
        int iB = el.a.b(myExpItem);
        return Boxing.boxBoolean(iB == 10 || iB == 20 || iB == 30);
    }

    public final Object h(MyExpItem myExpItem, Continuation<? super Boolean> continuation) {
        boolean z = false;
        if (el.a.b(myExpItem) == 30 && !Intrinsics.areEqual(this.translationUseCase.a("store_listing.image.pickup_counter.url"), "store_listing.image.pickup_counter.url")) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final void i(MyExpItem myExpItem) throws Exception {
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        if (myExpItem.getRedemptionOrders() == null) {
            throw new Exception("detail page redemption order null");
        }
    }
}
