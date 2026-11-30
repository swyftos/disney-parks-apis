package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoResult;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.CryptoWorker;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B-\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0013J0\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0094@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/EncryptedSharedPrefs;", "T", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "cryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoWorker;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoWorker;Lcom/google/gson/Gson;)V", "save", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "key", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "data", "(Ljava/lang/String;Ljava/lang/Object;)V", "load", "default", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class EncryptedSharedPrefs<T> extends SharedPrefs<T> {

    @NotNull
    private final CryptoWorker cryptoWorker;

    @NotNull
    private final Gson gson;

    @NotNull
    private final KeyStoreManager keyStoreManager;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.common.EncryptedSharedPrefs$load$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.common.EncryptedSharedPrefs", f = "EncryptedSharedPrefs.kt", i = {0, 0, 0, 0, 0}, l = {44}, m = "load$suspendImpl", n = {"$this", "key", "default", "clazz", "json"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ EncryptedSharedPrefs<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(EncryptedSharedPrefs<T> encryptedSharedPrefs, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = encryptedSharedPrefs;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncryptedSharedPrefs.load$suspendImpl((EncryptedSharedPrefs<Object>) this.this$0, (String) null, (Object) null, (Class<Object>) null, (Continuation<? super Object>) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.data.storage.common.EncryptedSharedPrefs$save$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.data.storage.common.EncryptedSharedPrefs$save$1", f = "EncryptedSharedPrefs.kt", i = {0}, l = {25}, m = "invokeSuspend", n = {"json"}, s = {"L$0"}, v = 1)
    @Instrumented
    static final class C00401 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ T $data;
        final /* synthetic */ String $key;
        Object L$0;
        int label;
        final /* synthetic */ EncryptedSharedPrefs<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00401(EncryptedSharedPrefs<T> encryptedSharedPrefs, T t, String str, Continuation<? super C00401> continuation) {
            super(2, continuation);
            this.this$0 = encryptedSharedPrefs;
            this.$data = t;
            this.$key = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00401(this.this$0, this.$data, this.$key, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Gson gson = ((EncryptedSharedPrefs) this.this$0).gson;
                T t = this.$data;
                String json = gson == null ? gson.toJson(t) : GsonInstrumentation.toJson(gson, t);
                CryptoWorker cryptoWorker = ((EncryptedSharedPrefs) this.this$0).cryptoWorker;
                Key key = ((EncryptedSharedPrefs) this.this$0).keyStoreManager.getKey();
                IvParameterSpec fixedIV = ((EncryptedSharedPrefs) this.this$0).keyStoreManager.getFixedIV();
                Intrinsics.checkNotNull(json);
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = json.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(json);
                this.label = 1;
                obj = cryptoWorker.encrypt(key, fixedIV, bytes, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CryptoResult cryptoResult = (CryptoResult) obj;
            if (cryptoResult instanceof CryptoResult.Success) {
                this.this$0.getPrefsEditor().putString(this.$key, Base64.encodeToString((byte[]) ((CryptoResult.Success) cryptoResult).getData(), 2)).commit();
                return Unit.INSTANCE;
            }
            if (cryptoResult instanceof CryptoResult.Error) {
                throw ((CryptoResult.Error) cryptoResult).getException();
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncryptedSharedPrefs(@NotNull WeakReference<Context> weakReference, @NotNull KeyStoreManager keyStoreManager, @NotNull CryptoWorker cryptoWorker, @NotNull Gson gson) {
        super(weakReference, gson, null, 4, null);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(cryptoWorker, "cryptoWorker");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.keyStoreManager = keyStoreManager;
        this.cryptoWorker = cryptoWorker;
        this.gson = gson;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ <T> Object load$suspendImpl(EncryptedSharedPrefs<T> encryptedSharedPrefs, String str, T t, Class<T> cls, Continuation<? super T> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(encryptedSharedPrefs, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(encryptedSharedPrefs, continuation);
        }
        Object objDecrypt = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDecrypt);
            SharedPreferences prefsReader = encryptedSharedPrefs.getPrefsReader();
            String str2 = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            String string = prefsReader.getString(str, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
            if (string != null) {
                str2 = string;
            }
            if (str2.length() == 0) {
                return t;
            }
            CryptoWorker cryptoWorker = ((EncryptedSharedPrefs) encryptedSharedPrefs).cryptoWorker;
            Key key = ((EncryptedSharedPrefs) encryptedSharedPrefs).keyStoreManager.getKey();
            IvParameterSpec fixedIV = ((EncryptedSharedPrefs) encryptedSharedPrefs).keyStoreManager.getFixedIV();
            byte[] bArrDecode = Base64.decode(str2, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            anonymousClass1.L$0 = encryptedSharedPrefs;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(t);
            anonymousClass1.L$3 = cls;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            objDecrypt = cryptoWorker.decrypt(key, fixedIV, bArrDecode, anonymousClass1);
            if (objDecrypt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cls = (Class) anonymousClass1.L$3;
            encryptedSharedPrefs = (EncryptedSharedPrefs) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDecrypt);
        }
        CryptoResult cryptoResult = (CryptoResult) objDecrypt;
        if (!(cryptoResult instanceof CryptoResult.Success)) {
            if (cryptoResult instanceof CryptoResult.Error) {
                throw ((CryptoResult.Error) cryptoResult).getException();
            }
            throw new NoWhenBranchMatchedException();
        }
        Gson gson = ((EncryptedSharedPrefs) encryptedSharedPrefs).gson;
        byte[] bArr = (byte[]) ((CryptoResult.Success) cryptoResult).getData();
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        String str3 = new String(bArr, charset);
        return gson == null ? gson.fromJson(str3, cls) : GsonInstrumentation.fromJson(gson, str3, cls);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefs
    @Nullable
    protected Object load(@NotNull String str, @Nullable T t, @NotNull Class<T> cls, @NotNull Continuation<? super T> continuation) {
        return load$suspendImpl((EncryptedSharedPrefs) this, str, (Object) t, (Class) cls, (Continuation) continuation);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefs
    protected void save(@NotNull String key, T data) {
        Intrinsics.checkNotNullParameter(key, "key");
        i.d(q0.a(g1.a()), (CoroutineContext) null, (r0) null, new C00401(this, data, key, null), 3, (Object) null);
    }
}
