package com.go.disney.disneycruise.athome.network;

import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import com.go.disney.disneycruise.athome.network.interceptors.DclAuthenticationInterceptor;
import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.athome.repository.ItemStateroomsRepository;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: DclApiClientHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ,\u0010\u0010\u001a\f\u0012\u0004\u0012\u0002H\u00120\u0011R\u00020\u0005\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0016J8\u0010\u0017\u001a\f\u0012\u0004\u0012\u0002H\u00120\u0011R\u00020\u0005\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J,\u0010\u001a\u001a\f\u0012\u0004\u0012\u0002H\u00120\u0011R\u00020\u0005\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0016J,\u0010\u001b\u001a\f\u0012\u0004\u0012\u0002H\u00120\u0011R\u00020\u0005\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/athome/network/DclApiClientHelper;", "", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "httpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "itemStateroomsRepository", "Lcom/go/disney/disneycruise/athome/repository/ItemStateroomsRepository;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/httpclient/HttpApiClient;Lcom/go/disney/disneycruise/athome/repository/ItemStateroomsRepository;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "delete", "Lcom/disney/wdpro/httpclient/HttpApiClient$RequestBuilder;", "T", "url", "", "payloadClass", "Ljava/lang/Class;", "get", "authenticated", "", "post", "postDclAuthenticated", "getStateroomNumbers", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DclApiClientHelper {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private final CoroutineDispatcher defaultDispatcher;
    private final HttpApiClient httpApiClient;
    private final ItemStateroomsRepository itemStateroomsRepository;
    private final OAuthApiClient oAuthApiClient;

    @JvmOverloads
    public final <T> HttpApiClient.RequestBuilder<T> get(String url, Class<T> payloadClass) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payloadClass, "payloadClass");
        return get$default(this, url, payloadClass, false, 4, null);
    }

    @Inject
    public DclApiClientHelper(OAuthApiClient oAuthApiClient, HttpApiClient httpApiClient, ItemStateroomsRepository itemStateroomsRepository, @Named(DCLProfileModule.IO_DISPATCHER) CoroutineDispatcher defaultDispatcher, AtHomeConfigPreference atHomeConfigPreference, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(itemStateroomsRepository, "itemStateroomsRepository");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.oAuthApiClient = oAuthApiClient;
        this.httpApiClient = httpApiClient;
        this.itemStateroomsRepository = itemStateroomsRepository;
        this.defaultDispatcher = defaultDispatcher;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.authenticationManager = authenticationManager;
    }

    public final <T> HttpApiClient.RequestBuilder<T> delete(String url, Class<T> payloadClass) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payloadClass, "payloadClass");
        HttpApiClient.RequestBuilder<T> requestBuilderWithHeader = this.oAuthApiClient.delete(url, payloadClass).withGuestAuthentication().withHeader("X-Reservation-Staterooms", getStateroomNumbers()).withHeader("x-origin-system-id", this.atHomeConfigPreference.getAuthzClientId());
        Intrinsics.checkNotNullExpressionValue(requestBuilderWithHeader, "withHeader(...)");
        return requestBuilderWithHeader;
    }

    public static /* synthetic */ HttpApiClient.RequestBuilder get$default(DclApiClientHelper dclApiClientHelper, String str, Class cls, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return dclApiClientHelper.get(str, cls, z);
    }

    @JvmOverloads
    public final <T> HttpApiClient.RequestBuilder<T> get(String url, Class<T> payloadClass, boolean authenticated) {
        HttpApiClient.RequestBuilder<T> requestBuilderWithResponseInterceptor;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payloadClass, "payloadClass");
        if (authenticated) {
            String swidId = this.atHomeConfigPreference.getSwidId();
            Intrinsics.checkNotNullExpressionValue(swidId, "getSwidId(...)");
            DclAuthenticationInterceptor dclAuthenticationInterceptor = new DclAuthenticationInterceptor(this.authenticationManager, "com.disney.android.guest", swidId);
            requestBuilderWithResponseInterceptor = this.httpApiClient.get(url, payloadClass).withRequestInterceptor(dclAuthenticationInterceptor).withResponseInterceptor(dclAuthenticationInterceptor);
        } else {
            requestBuilderWithResponseInterceptor = this.httpApiClient.get(url, payloadClass);
        }
        HttpApiClient.RequestBuilder<T> requestBuilderWithHeader = requestBuilderWithResponseInterceptor.withHeader("X-Reservation-Staterooms", getStateroomNumbers()).withHeader("x-origin-system-id", this.atHomeConfigPreference.getAuthzClientId());
        Intrinsics.checkNotNullExpressionValue(requestBuilderWithHeader, "withHeader(...)");
        return requestBuilderWithHeader;
    }

    public final <T> HttpApiClient.RequestBuilder<T> post(String url, Class<T> payloadClass) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payloadClass, "payloadClass");
        HttpApiClient.RequestBuilder<T> requestBuilderWithHeader = this.oAuthApiClient.post(url, payloadClass).withGuestAuthentication().withHeader("X-Reservation-Staterooms", getStateroomNumbers()).withHeader("x-origin-system-id", this.atHomeConfigPreference.getAuthzClientId());
        Intrinsics.checkNotNullExpressionValue(requestBuilderWithHeader, "withHeader(...)");
        return requestBuilderWithHeader;
    }

    public final <T> HttpApiClient.RequestBuilder<T> postDclAuthenticated(String url, Class<T> payloadClass) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(payloadClass, "payloadClass");
        String swidId = this.atHomeConfigPreference.getSwidId();
        Intrinsics.checkNotNullExpressionValue(swidId, "getSwidId(...)");
        DclAuthenticationInterceptor dclAuthenticationInterceptor = new DclAuthenticationInterceptor(this.authenticationManager, "com.disney.android.guest", swidId);
        HttpApiClient.RequestBuilder<T> requestBuilderWithHeader = this.httpApiClient.post(url, payloadClass).withRequestInterceptor(dclAuthenticationInterceptor).withResponseInterceptor(dclAuthenticationInterceptor).withHeader("X-Reservation-Staterooms", getStateroomNumbers()).withHeader("x-origin-system-id", this.atHomeConfigPreference.getAuthzClientId());
        Intrinsics.checkNotNullExpressionValue(requestBuilderWithHeader, "withHeader(...)");
        return requestBuilderWithHeader;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.network.DclApiClientHelper$getStateroomNumbers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclApiClientHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.network.DclApiClientHelper$getStateroomNumbers$1", f = "DclApiClientHelper.kt", i = {}, l = {EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclApiClientHelper.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = DclApiClientHelper.this.defaultDispatcher;
                DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1 dclApiClientHelper$getStateroomNumbers$1$listStaterooms$1 = new DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1(DclApiClientHelper.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcher, dclApiClientHelper$getStateroomNumbers$1$listStaterooms$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            return list.isEmpty() ? "N/A" : CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.go.disney.disneycruise.athome.network.DclApiClientHelper$getStateroomNumbers$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DclApiClientHelper.AnonymousClass1.invokeSuspend$lambda$0((ItemStateroom) obj2);
                }
            }, 31, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(ItemStateroom itemStateroom) {
            String number = itemStateroom.getNumber();
            Intrinsics.checkNotNullExpressionValue(number, "getNumber(...)");
            return number;
        }
    }

    private final String getStateroomNumbers() {
        return (String) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(null), 1, null);
    }
}
