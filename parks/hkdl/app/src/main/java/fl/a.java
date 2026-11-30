package fl;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.ForbiddenError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lfl/a;", C4Constants.LogDomain.DEFAULT, "Lcl/e;", "remoteOrderDetailDataSource", "Lcl/a;", "localMyExperienceDataSource", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "loginTokenRepository", "Landroid/content/Context;", "applicationContext", "<init>", "(Lcl/e;Lcl/a;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "txnhubId", C4Constants.LogDomain.DEFAULT, "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", "a", "Lcl/e;", "Lcl/a;", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "d", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final cl.e remoteOrderDetailDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final cl.a localMyExperienceDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LoginTokenRepository loginTokenRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: fl.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.repo.MyExperienceRepository", f = "MyExperienceRepository.kt", i = {1, 1, 1, 1, 2, 2, 2, 2}, l = {24, 30, 36}, m = "invalidateMyExperience", n = {C4Replicator.REPLICATOR_AUTH_TOKEN, "isLocalMyExperienceNotExist", "$this$invalidateMyExperience_u24lambda_u240", "$i$a$-runCatching-MyExperienceRepository$invalidateMyExperience$2", C4Replicator.REPLICATOR_AUTH_TOKEN, "isLocalMyExperienceNotExist", "$this$invalidateMyExperience_u24lambda_u242", "$i$a$-runCatching-MyExperienceRepository$invalidateMyExperience$4"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class C0131a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        int m;
        /* synthetic */ Object n;
        int p;

        C0131a(Continuation<? super C0131a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return a.this.b(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.repo.MyExperienceRepository", f = "MyExperienceRepository.kt", i = {0, 1, 1}, l = {49, 52}, m = "prepareRedemptionOrder", n = {"txnhubId", "txnhubId", C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return a.this.c(null, this);
        }
    }

    @Inject
    public a(cl.e eVar, cl.a aVar, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(eVar, "remoteOrderDetailDataSource");
        Intrinsics.checkNotNullParameter(aVar, "localMyExperienceDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteOrderDetailDataSource = eVar;
        this.localMyExperienceDataSource = aVar;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    public final Object a(Continuation<? super MyExperienceResponse> continuation) {
        return this.localMyExperienceDataSource.b(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ca, code lost:
    
        if (r0 == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Continuation<? super Unit> continuation) throws CustomError {
        C0131a c0131a;
        Object obj;
        String str;
        Ref.BooleanRef booleanRef;
        Object obj2;
        if (continuation instanceof C0131a) {
            c0131a = (C0131a) continuation;
            int i = c0131a.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0131a.p = i - Integer.MIN_VALUE;
            } else {
                c0131a = new C0131a(continuation);
            }
        } else {
            c0131a = new C0131a(continuation);
        }
        C0131a c0131a2 = c0131a;
        Object profileA2SAccessToken = c0131a2.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0131a2.p;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(profileA2SAccessToken);
                LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
                Context context = this.applicationContext;
                c0131a2.p = 1;
                profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, c0131a2);
                if (profileA2SAccessToken != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(profileA2SAccessToken);
            } else if (i2 == 2) {
                booleanRef = (Ref.BooleanRef) c0131a2.k;
                str = (String) c0131a2.j;
                try {
                    ResultKt.throwOnFailure(profileA2SAccessToken);
                    obj2 = Result.constructor-impl((MyExperienceResponse) profileA2SAccessToken);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.exceptionOrNull-impl(obj2) != null) {
                    booleanRef.element = true;
                }
                cl.e eVar = this.remoteOrderDetailDataSource;
                boolean z = booleanRef.element;
                c0131a2.j = SpillingKt.nullOutSpilledVariable(str);
                c0131a2.k = SpillingKt.nullOutSpilledVariable(booleanRef);
                c0131a2.l = SpillingKt.nullOutSpilledVariable(this);
                c0131a2.m = 0;
                c0131a2.p = 3;
                profileA2SAccessToken = eVar.d(str, z, c0131a2);
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(profileA2SAccessToken);
            }
            obj = Result.constructor-impl((MyExperienceResponse) profileA2SAccessToken);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                CustomError genericError = th2 instanceof CustomError ? (CustomError) th2 : null;
                if (genericError == null) {
                    genericError = new GenericError(null, null, null, null, 15, null);
                }
                if ((genericError instanceof SessionExpiredError) || (genericError instanceof ForbiddenError) || (genericError instanceof NotFoundError)) {
                    throw genericError;
                }
            }
            return Unit.INSTANCE;
            String str2 = (String) profileA2SAccessToken;
            if (str2 == null) {
                throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
            }
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            try {
                Result.Companion companion2 = Result.Companion;
                c0131a2.j = str2;
                c0131a2.k = booleanRef2;
                c0131a2.l = SpillingKt.nullOutSpilledVariable(this);
                c0131a2.m = 0;
                c0131a2.p = 2;
                profileA2SAccessToken = a(c0131a2);
                if (profileA2SAccessToken != coroutine_suspended) {
                    str = str2;
                    booleanRef = booleanRef2;
                    obj2 = Result.constructor-impl((MyExperienceResponse) profileA2SAccessToken);
                    if (Result.exceptionOrNull-impl(obj2) != null) {
                        booleanRef.element = true;
                    }
                    cl.e eVar2 = this.remoteOrderDetailDataSource;
                    boolean z2 = booleanRef.element;
                    c0131a2.j = SpillingKt.nullOutSpilledVariable(str);
                    c0131a2.k = SpillingKt.nullOutSpilledVariable(booleanRef);
                    c0131a2.l = SpillingKt.nullOutSpilledVariable(this);
                    c0131a2.m = 0;
                    c0131a2.p = 3;
                    profileA2SAccessToken = eVar2.d(str, z2, c0131a2);
                }
            } catch (Throwable th3) {
                th = th3;
                str = str2;
                booleanRef = booleanRef2;
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, Continuation<? super Boolean> continuation) throws A2SAccessTokenNotFoundError {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.n = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object profileA2SAccessToken = bVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            bVar.j = str;
            bVar.n = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, bVar);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
            return profileA2SAccessToken;
        }
        str = (String) bVar.j;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        String str2 = (String) profileA2SAccessToken;
        if (str2 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        cl.e eVar = this.remoteOrderDetailDataSource;
        bVar.j = SpillingKt.nullOutSpilledVariable(str);
        bVar.k = SpillingKt.nullOutSpilledVariable(str2);
        bVar.n = 2;
        Object objI = eVar.i(str2, str, bVar);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }
}
