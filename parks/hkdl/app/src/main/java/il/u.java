package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;
import com.disney.hkdlcore.domain.entity.StoreType;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import jl.PrepareFoodSectionDisplayModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lil/u;", C4Constants.LogDomain.DEFAULT, "Lil/e;", "myExperienceDetailUseCase", "Lil/a;", "configProductListUseCase", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "storeTypeUseCase", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "dataResourceUseCase", "Lil/a0;", "translationUseCase", "<init>", "(Lil/e;Lil/a;Lcom/disney/hkdlcore/domain/StoreTypeUseCase;Lcom/disney/hkdlcore/domain/DataResourceUseCase;Lil/a0;)V", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "Lcom/disney/hkdlcore/domain/entity/StoreType;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "Ljl/n;", "a", "Lil/e;", "Lil/a;", "c", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "d", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "e", "Lil/a0;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e myExperienceDetailUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final il.a configProductListUseCase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StoreTypeUseCase storeTypeUseCase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DataResourceUseCase dataResourceUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final a0 translationUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StoreType.values().length];
            try {
                iArr[StoreType.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.PrepareFoodSectionUseCase", f = "PrepareFoodSectionUseCase.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {24, 27, 28}, m = "getPrepareFoodSectionDisplayModel", n = {"transactionId", "transactionId", "myExpItem", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "status", "transactionId", "myExpItem", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "waitTime", "status"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        /* synthetic */ Object o;
        int q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return u.this.a(null, this);
        }
    }

    @Inject
    public u(e eVar, il.a aVar, StoreTypeUseCase storeTypeUseCase, DataResourceUseCase dataResourceUseCase, a0 a0Var) {
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        Intrinsics.checkNotNullParameter(aVar, "configProductListUseCase");
        Intrinsics.checkNotNullParameter(storeTypeUseCase, "storeTypeUseCase");
        Intrinsics.checkNotNullParameter(dataResourceUseCase, "dataResourceUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        this.myExperienceDetailUseCase = eVar;
        this.configProductListUseCase = aVar;
        this.storeTypeUseCase = storeTypeUseCase;
        this.dataResourceUseCase = dataResourceUseCase;
        this.translationUseCase = a0Var;
    }

    private final Object b(String str, Continuation<? super StoreType> continuation) {
        String storeCode;
        OnePlatformListing onePlatformListingA = this.configProductListUseCase.a(str);
        return this.storeTypeUseCase.getStoreTypeFromPoiLocation((onePlatformListingA == null || (storeCode = onePlatformListingA.getStoreCode()) == null) ? null : OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation<? super PrepareFoodSectionDisplayModel> continuation) throws Exception {
        b bVar;
        String str2;
        int i;
        String str3;
        MyExpItem myExpItem;
        String str4;
        Object objB;
        String str5;
        MyExpItem myExpItem2;
        StoreType storeType;
        List<String> pickupMethod;
        String upperCase;
        boolean z;
        int i2;
        String str6;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.q = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objA = bVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bVar.q;
        String strA = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            e eVar = this.myExperienceDetailUseCase;
            bVar.j = SpillingKt.nullOutSpilledVariable(str);
            bVar.q = 1;
            objA = eVar.a(str, bVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            str = (String) bVar.j;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i4 == 2) {
                i = bVar.n;
                str3 = (String) bVar.l;
                myExpItem = (MyExpItem) bVar.k;
                str2 = (String) bVar.j;
                ResultKt.throwOnFailure(objA);
                str4 = (String) objA;
                bVar.j = SpillingKt.nullOutSpilledVariable(str2);
                bVar.k = myExpItem;
                bVar.l = SpillingKt.nullOutSpilledVariable(str3);
                bVar.m = str4;
                bVar.n = i;
                bVar.q = 3;
                objB = b(str3, bVar);
                if (objB != coroutine_suspended) {
                    str5 = str4;
                    objA = objB;
                    myExpItem2 = myExpItem;
                }
                return coroutine_suspended;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = bVar.n;
            str5 = (String) bVar.m;
            myExpItem2 = (MyExpItem) bVar.k;
            ResultKt.throwOnFailure(objA);
        }
        storeType = (StoreType) objA;
        pickupMethod = myExpItem2.getPickupMethod();
        if (pickupMethod != null || (str6 = (String) CollectionsKt.firstOrNull(pickupMethod)) == null) {
            upperCase = null;
        } else {
            upperCase = str6.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        boolean zAreEqual = Intrinsics.areEqual(upperCase, "LATER");
        if (storeType == StoreType.SPN) {
            z = true;
        } else {
            z = false;
        }
        if (i != 10) {
            return null;
        }
        if (storeType == null) {
            i2 = -1;
        } else {
            i2 = a.a[storeType.ordinal()];
        }
        if (i2 == 1) {
            str5 = null;
        }
        if (z && zAreEqual) {
            strA = this.translationUseCase.a("my_exp.cta.prepare_food.text");
        }
        return new PrepareFoodSectionDisplayModel(strA, str5);
        MyExpItem myExpItem3 = (MyExpItem) objA;
        if (myExpItem3 == null) {
            return null;
        }
        int iB = el.a.b(myExpItem3);
        String poiCode = myExpItem3.getPoiCode();
        DataResourceUseCase dataResourceUseCase = this.dataResourceUseCase;
        bVar.j = SpillingKt.nullOutSpilledVariable(str);
        bVar.k = myExpItem3;
        bVar.l = poiCode;
        bVar.n = iB;
        bVar.q = 2;
        Object waitTimeContent = dataResourceUseCase.getWaitTimeContent(poiCode, bVar);
        if (waitTimeContent != coroutine_suspended) {
            str2 = str;
            i = iB;
            str3 = poiCode;
            myExpItem = myExpItem3;
            objA = waitTimeContent;
            str4 = (String) objA;
            bVar.j = SpillingKt.nullOutSpilledVariable(str2);
            bVar.k = myExpItem;
            bVar.l = SpillingKt.nullOutSpilledVariable(str3);
            bVar.m = str4;
            bVar.n = i;
            bVar.q = 3;
            objB = b(str3, bVar);
            if (objB != coroutine_suspended) {
                str5 = str4;
                objA = objB;
                myExpItem2 = myExpItem;
                storeType = (StoreType) objA;
                pickupMethod = myExpItem2.getPickupMethod();
                if (pickupMethod != null) {
                    upperCase = null;
                } else {
                    upperCase = null;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(upperCase, "LATER");
                if (storeType == StoreType.SPN) {
                    z = true;
                } else {
                    z = false;
                }
                if (i != 10) {
                    return null;
                }
                if (storeType == null) {
                    i2 = -1;
                } else {
                    i2 = a.a[storeType.ordinal()];
                }
                if (i2 == 1) {
                    str5 = null;
                }
                if (z) {
                    strA = this.translationUseCase.a("my_exp.cta.prepare_food.text");
                }
                return new PrepareFoodSectionDisplayModel(strA, str5);
            }
        }
        return coroutine_suspended;
    }
}
