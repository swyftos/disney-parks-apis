package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import java.util.Date;
import javax.inject.Inject;
import jl.RedemptionExpiredSectionDisplayModel;
import jl.RedemptionStatusDisplayModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u0019"}, d2 = {"Lil/y;", C4Constants.LogDomain.DEFAULT, "Lil/a0;", "translationUseCase", "Lil/e;", "myExperienceDetailUseCase", "<init>", "(Lil/a0;Lil/e;)V", C4Constants.LogDomain.DEFAULT, "transactionId", C4Constants.LogDomain.DEFAULT, "isShowTxnId", "Lkotlin/Pair;", "Ljl/q;", "b", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isShowTxnIdInRedemptionQrCode", "item", "c", "(ZLcom/disney/hkdlfulfillment/data/model/MyExpItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lil/a0;", "Lil/e;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e myExperienceDetailUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.RedemptionStatusUseCase", f = "RedemptionStatusUseCase.kt", i = {0, 0}, l = {30}, m = "getQrCodePopupDisplayModel", n = {"transactionId", "isShowTxnId"}, s = {"L$0", "Z$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        boolean k;
        /* synthetic */ Object l;
        int n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return y.this.b(null, false, this);
        }
    }

    @Inject
    public y(a0 a0Var, e eVar) {
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        this.translationUseCase = a0Var;
        this.myExperienceDetailUseCase = eVar;
    }

    public final Object a(String str, Continuation<? super MyExpItem> continuation) {
        return this.myExperienceDetailUseCase.a(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, boolean z, Continuation<? super Pair<String, RedemptionStatusDisplayModel>> continuation) throws Exception {
        a aVar;
        boolean z2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.n = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            e eVar = this.myExperienceDetailUseCase;
            aVar.j = SpillingKt.nullOutSpilledVariable(str);
            aVar.k = z;
            aVar.n = 1;
            objA = eVar.a(str, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = aVar.k;
            ResultKt.throwOnFailure(objA);
            z2 = z3;
        }
        MyExpItem myExpItem = (MyExpItem) objA;
        if (myExpItem == null) {
            return null;
        }
        Date dateF = el.a.f(myExpItem);
        String strI = dateF != null ? kl.g.i(dateF) : null;
        String strD = el.a.d(myExpItem);
        String strA = this.translationUseCase.a("qr_code.label.pickup_number.text");
        String strA2 = this.translationUseCase.a("qr_code.label.pickup_number_symbol.text");
        int iB = el.a.b(myExpItem);
        if (iB != 20 && iB != 40) {
            return null;
        }
        String strA3 = this.translationUseCase.a("my_exp.title.qr_code.text");
        if (strD != null && !StringsKt.isBlank(strD)) {
            strA = strA + strA2 + el.a.d(myExpItem);
        }
        return new Pair(strA3, new RedemptionStatusDisplayModel(strA, null, 0, myExpItem.getQrCodeImageUrl(), false, myExpItem.getTxnhubId(), z2, this.translationUseCase.a("qr_code.label.valid_till.text") + strI, null, 0, null, 1814, null));
    }

    public final Object c(boolean z, MyExpItem myExpItem, Continuation<? super RedemptionStatusDisplayModel> continuation) {
        String str = null;
        if (myExpItem == null) {
            return null;
        }
        Date dateF = el.a.f(myExpItem);
        String strI = dateF != null ? kl.g.i(dateF) : null;
        String strA = this.translationUseCase.a("qr_code.label.pickup_number.text");
        String strA2 = this.translationUseCase.a("qr_code.label.pickup_number_symbol.text");
        String strD = el.a.d(myExpItem);
        int iB = el.a.b(myExpItem);
        if (iB == 10) {
            return new RedemptionStatusDisplayModel(null, null, 0, null, false, null, false, null, Boxing.boxInt(zk.f.g), 0, null, 1791, null);
        }
        if (iB == 20) {
            if (strD != null && !StringsKt.isBlank(strD)) {
                str = strA + strA2 + el.a.d(myExpItem);
            }
            return new RedemptionStatusDisplayModel(str, Boxing.boxInt(zk.b.j), 0, null, false, null, false, null, Boxing.boxInt(zk.f.c), 0, null, 1788, null);
        }
        if (iB == 30) {
            if (strD != null && !StringsKt.isBlank(strD)) {
                str = strA + strA2 + el.a.d(myExpItem);
            }
            String str2 = str;
            String txnhubId = myExpItem.getTxnhubId();
            return new RedemptionStatusDisplayModel(str2, null, 0, myExpItem.getQrCodeImageUrl(), false, txnhubId, z, this.translationUseCase.a("qr_code.label.valid_till.text") + strI, null, 0, null, 1814, null);
        }
        if (iB == 40) {
            if (strD != null && !StringsKt.isBlank(strD)) {
                strA = strA + strA2 + el.a.d(myExpItem);
            }
            return new RedemptionStatusDisplayModel(strA, Boxing.boxInt(zk.b.j), 0, null, false, null, false, null, Boxing.boxInt(zk.f.a), 0, null, 1788, null);
        }
        if (iB != 50 && iB != 60 && iB != 70) {
            throw new IllegalArgumentException("unexpected status in detail page");
        }
        return new RedemptionStatusDisplayModel(null, null, 0, null, false, null, false, null, null, 0, new RedemptionExpiredSectionDisplayModel(this.translationUseCase.a("my_exp.title.expired.text"), this.translationUseCase.a("my_exp.title.expired_valid_till.text") + strI), 1023, null);
    }
}
