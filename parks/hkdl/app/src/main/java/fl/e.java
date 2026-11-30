package fl;

import android.content.Context;
import cl.l;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlfulfillment.data.model.OrderListResponse;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lfl/e;", C4Constants.LogDomain.DEFAULT, "Lcl/l;", "remoteOrderListDataSource", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "loginTokenRepository", "Landroid/content/Context;", "applicationContext", "<init>", "(Lcl/l;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "productType", "productSubType", "salesChannel", C4Constants.LogDomain.DEFAULT, "daysSinceCreation", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcl/l;", "b", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "c", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l remoteOrderListDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LoginTokenRepository loginTokenRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context applicationContext;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.repo.OrderListRepository", f = "OrderListRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {21, 25}, m = "getOrderList", n = {"productType", "productSubType", "salesChannel", "daysSinceCreation", "productType", "productSubType", "salesChannel", C4Replicator.REPLICATOR_AUTH_TOKEN, "daysSinceCreation"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        /* synthetic */ Object o;
        int q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e.this.a(null, null, null, 0, this);
        }
    }

    @Inject
    public e(l lVar, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(lVar, "remoteOrderListDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteOrderListDataSource = lVar;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, int i, Continuation<? super List<OrderListResponse>> continuation) throws NoWhenBranchMatchedException, CustomError {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.q = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object profileA2SAccessToken = aVar2.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar2.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            aVar2.j = str;
            aVar2.k = str2;
            aVar2.l = str3;
            aVar2.n = i;
            aVar2.q = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, aVar2);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
            return profileA2SAccessToken;
        }
        i = aVar2.n;
        str3 = (String) aVar2.l;
        str2 = (String) aVar2.k;
        str = (String) aVar2.j;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        int i4 = i;
        String str7 = (String) profileA2SAccessToken;
        if (str7 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        l lVar = this.remoteOrderListDataSource;
        aVar2.j = SpillingKt.nullOutSpilledVariable(str4);
        aVar2.k = SpillingKt.nullOutSpilledVariable(str5);
        aVar2.l = SpillingKt.nullOutSpilledVariable(str6);
        aVar2.m = SpillingKt.nullOutSpilledVariable(str7);
        aVar2.n = i4;
        aVar2.q = 2;
        Object objC = lVar.c(str7, str4, str5, str6, i4, aVar2);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }
}
