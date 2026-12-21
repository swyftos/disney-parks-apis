package com.disney.wdpro.mblecore.data.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.data.storage.MbleTokenEntity;
import com.disney.wdpro.mblecore.data.storage.TokenDao;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MbleDataManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 72\u00020\u0001:\u00017B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ;\u0010$\u001a\u00020#2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManagerImpl;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "getTokenDao", "()Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "", "swid", "", "updateStoredDataSwidAndTimestamp", "(Ljava/lang/String;)V", "removeStoredDataSwidAndTimestamp", "()V", "userSwid", "getSwidHash", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/SharedPreferences;", "getSharedPref", "()Landroid/content/SharedPreferences;", "", "isValidUser", "(Ljava/lang/String;)Z", "isValidTokensAvailable", "", "tokenIdList", "", "expirationTTL", "dropTTL", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "saveTokenIdList", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "getRandomUnusedToken", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$ClearTokenDataEvent;", "clearTokenData", "()Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$ClearTokenDataEvent;", "getLastFetchPeriodInHours", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleDataManagerImpl implements MbleDataManager {
    private static final int DATA_VALIDITY_DEFAULT_TIMEOUT_HOURS = 24;
    private static final String MBLE_SHARED_PREF_FILE = "mble_shared_pref";
    private static final String SHARED_PREF_KEY_SWID_ID = "SHARED_PREF_KEY_SWID_ID";
    private static final String SHARED_PREF_KEY_TIMESTAMP = "SHARED_PREF_KEY_TIMESTAMP";
    private final Context context;
    private final MbleCoreLogger mbleCoreLogger;
    private final MbleCoreToggles mbleCoreToggles;

    @Inject
    public MbleDataManagerImpl(Context context, MbleCoreToggles mbleCoreToggles, MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.mbleCoreToggles = mbleCoreToggles;
        this.mbleCoreLogger = mbleCoreLogger;
    }

    public final Context getContext() {
        return this.context;
    }

    public final MbleCoreLogger getMbleCoreLogger() {
        return this.mbleCoreLogger;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public boolean isValidUser(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        String string = getSharedPref().getString(SHARED_PREF_KEY_SWID_ID, "");
        return (string == null || string.length() == 0 || !Intrinsics.areEqual(string, getSwidHash(swid))) ? false : true;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public boolean isValidTokensAvailable(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        SharedPreferences sharedPref = getSharedPref();
        if (!isValidUser(swid)) {
            return false;
        }
        long j = sharedPref.getLong(SHARED_PREF_KEY_TIMESTAMP, 0L);
        int refreshTokenListTimePeriodHours = this.mbleCoreToggles.getRefreshTokenListTimePeriodHours();
        if (refreshTokenListTimePeriodHours <= 0) {
            refreshTokenListTimePeriodHours = DATA_VALIDITY_DEFAULT_TIMEOUT_HOURS;
        }
        return !((((Calendar.getInstance().getTimeInMillis() - j) > Time.hours(refreshTokenListTimePeriodHours) ? 1 : ((Calendar.getInstance().getTimeInMillis() - j) == Time.hours(refreshTokenListTimePeriodHours) ? 0 : -1)) > 0) | Long.valueOf(j).equals(0));
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public MbleDataManager.SaveTokenIdListEvent saveTokenIdList(List<String> tokenIdList, Long expirationTTL, Long dropTTL, String swid) {
        Intrinsics.checkNotNullParameter(tokenIdList, "tokenIdList");
        Intrinsics.checkNotNullParameter(swid, "swid");
        MbleDataManager.SaveTokenIdListEvent saveTokenIdListEvent = new MbleDataManager.SaveTokenIdListEvent();
        if (!((swid.length() == 0) | tokenIdList.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (String str : tokenIdList) {
                if (str != null && str.length() != 0 && expirationTTL != null && dropTTL != null) {
                    arrayList.add(new MbleTokenEntity(str, false, expirationTTL.longValue(), dropTTL.longValue(), 2, null));
                }
            }
            if (!arrayList.isEmpty()) {
                TokenDao tokenDao = getTokenDao();
                Iterator<MbleTokenEntity> it = tokenDao.getAll().iterator();
                while (it.hasNext()) {
                    tokenDao.deleteOne(it.next());
                }
                tokenDao.insertAll(arrayList);
                updateStoredDataSwidAndTimestamp(swid);
                saveTokenIdListEvent.setResult(true);
            }
        }
        return saveTokenIdListEvent;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public MbleDataManager.UnusedTokenEvent getRandomUnusedToken() {
        return (MbleDataManager.UnusedTokenEvent) BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(BuildersKt.async$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new MbleDataManagerImpl$getRandomUnusedToken$event$1(this, null), 3, (Object) null), null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getRandomUnusedToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MbleDataManagerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getRandomUnusedToken$1", f = "MbleDataManagerImpl.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MbleDataManager.UnusedTokenEvent>, Object> {
        final /* synthetic */ Deferred<MbleDataManager.UnusedTokenEvent> $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Deferred<MbleDataManager.UnusedTokenEvent> deferred, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MbleDataManager.UnusedTokenEvent> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Deferred<MbleDataManager.UnusedTokenEvent> deferred = this.$event;
            this.label = 1;
            Object objAwait = deferred.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    @UIEvent
    public MbleDataManager.ClearTokenDataEvent clearTokenData() {
        MbleDataManager.ClearTokenDataEvent clearTokenDataEvent = new MbleDataManager.ClearTokenDataEvent();
        getTokenDao().deleteAll();
        removeStoredDataSwidAndTimestamp();
        clearTokenDataEvent.setResult(true);
        return clearTokenDataEvent;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public String getLastFetchPeriodInHours() {
        return String.valueOf(Calendar.getInstance().getTimeInMillis() - getSharedPref().getLong(SHARED_PREF_KEY_TIMESTAMP, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TokenDao getTokenDao() {
        return (TokenDao) BuildersKt.runBlocking$default((CoroutineContext) null, new C00681(BuildersKt.async$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new MbleDataManagerImpl$getTokenDao$token$1(this, null), 3, (Object) null), null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getTokenDao$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MbleDataManagerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getTokenDao$1", f = "MbleDataManagerImpl.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TokenDao>, Object> {
        final /* synthetic */ Deferred<TokenDao> $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00681(Deferred<? extends TokenDao> deferred, Continuation<? super C00681> continuation) {
            super(2, continuation);
            this.$token = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00681(this.$token, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TokenDao> continuation) {
            return ((C00681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Deferred<TokenDao> deferred = this.$token;
            this.label = 1;
            Object objAwait = deferred.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }
    }

    private final void updateStoredDataSwidAndTimestamp(String swid) {
        getSharedPref().edit().putString(SHARED_PREF_KEY_SWID_ID, getSwidHash(swid)).putLong(SHARED_PREF_KEY_TIMESTAMP, Calendar.getInstance().getTimeInMillis()).apply();
    }

    private final void removeStoredDataSwidAndTimestamp() {
        getSharedPref().edit().remove(SHARED_PREF_KEY_SWID_ID).remove(SHARED_PREF_KEY_TIMESTAMP).apply();
    }

    private final String getSwidHash(String userSwid) {
        return String.valueOf(userSwid.hashCode());
    }

    private final SharedPreferences getSharedPref() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(MBLE_SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
