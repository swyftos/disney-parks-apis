package com.disney.wdpro.tangram.config.api;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016J,\u0010\u0015\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClientImpl;", "Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;", "tangramEnvironment", "Lcom/disney/wdpro/tangram/config/api/TangramEnvironment;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "context", "Landroid/content/Context;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/tangram/config/api/TangramEnvironment;Lcom/disney/wdpro/httpclient/OAuthApiClient;Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "getContext", "()Landroid/content/Context;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "fetchRemoteStructure", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureResponse;", "queryParams", "", "", "fetchRemoteStructureSync", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUrlFromUserStatus", "originalUrl", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteTangramApiClientImpl implements RemoteTangramApiClient {
    public static final String SP_HOMEPAGE_USER_GROUP = "homepage_user_group";
    public static final String SP_ME_USER_GROUP = "me_user_group";
    public static final String SP_TOTAL_USER_GROUP = "total_user_group";
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private final OAuthApiClient oAuthApiClient;
    private final TangramEnvironment tangramEnvironment;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$fetchRemoteStructureSync$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$fetchRemoteStructureSync$2", f = "RemoteTangramApiClientImpl.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<String, String> $queryParams;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Map<String, String> map, Continuation continuation) {
            super(2, continuation);
            this.$queryParams = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RemoteTangramApiClientImpl.this.new AnonymousClass2(this.$queryParams, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM3346constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RemoteTangramApiClientImpl remoteTangramApiClientImpl = RemoteTangramApiClientImpl.this;
            Map<String, String> map = this.$queryParams;
            try {
                Result.Companion companion = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(remoteTangramApiClientImpl.fetchRemoteStructure(map));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl == null) {
                return objM3346constructorimpl;
            }
            HelperKt.tangramHandle(thM3348exceptionOrNullimpl);
            return new RemoteStructureResponse(null);
        }
    }

    @Inject
    public RemoteTangramApiClientImpl(TangramEnvironment tangramEnvironment, OAuthApiClient oAuthApiClient, Context context, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(tangramEnvironment, "tangramEnvironment");
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.tangramEnvironment = tangramEnvironment;
        this.oAuthApiClient = oAuthApiClient;
        this.context = context;
        this.authenticationManager = authenticationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fetchRemoteStructure$lambda$0(Map.Entry entry) {
        return (StringsKt.isBlank((CharSequence) entry.getKey()) || StringsKt.isBlank((CharSequence) entry.getValue())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fetchRemoteStructure$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchRemoteStructure$lambda$2(HttpApiClient.RequestBuilder requestBuilder, Map.Entry entry) {
        requestBuilder.withParam((String) entry.getKey(), (String) entry.getValue());
        return Unit.INSTANCE;
    }

    private final String getUrlFromUserStatus(String originalUrl) {
        return this.authenticationManager.isUserAuthenticated() ? originalUrl : StringsKt.replace$default(originalUrl, "v4", "v3", false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.tangram.config.api.RemoteTangramApiClient
    public RemoteStructureResponse fetchRemoteStructure(Map<String, String> queryParams) {
        String segmentationId;
        RemoteStructureBean data;
        RemoteStructureBean data2;
        String pageCategory;
        RemoteStructureBean data3;
        Set<Map.Entry<String, String>> setEntrySet;
        Stream<Map.Entry<String, String>> stream;
        OAuthApiClient.RequestBuilder requestBuilder = this.oAuthApiClient.get(getUrlFromUserStatus(this.tangramEnvironment.getAppRevampIndexUrl()), RemoteStructureResponse.class);
        final HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = (this.authenticationManager.isUserAuthenticated() ? requestBuilder.withGuestAuthentication() : requestBuilder.withPublicAuthentication()).withHeader(HttpHeaders.CACHE_CONTROL, "no-cache").withResponseDecoder(new Decoder.GsonDecoder(TangramUtils.INSTANCE.getGsonBuilder()));
        Intrinsics.checkNotNullExpressionValue(requestBuilderWithResponseDecoder, "withResponseDecoder(...)");
        if (queryParams != null && (setEntrySet = queryParams.entrySet()) != null && (stream = setEntrySet.stream()) != null) {
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RemoteTangramApiClientImpl.fetchRemoteStructure$lambda$0((Map.Entry) obj));
                }
            };
            Stream<Map.Entry<String, String>> streamFilter = stream.filter(new Predicate() { // from class: com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return RemoteTangramApiClientImpl.fetchRemoteStructure$lambda$1(function1, obj);
                }
            });
            if (streamFilter != null) {
                final Function1 function2 = new Function1() { // from class: com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RemoteTangramApiClientImpl.fetchRemoteStructure$lambda$2(requestBuilderWithResponseDecoder, (Map.Entry) obj);
                    }
                };
                streamFilter.forEach(new Consumer() { // from class: com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        function2.invoke(obj);
                    }
                });
            }
        }
        Response responseExecute = requestBuilderWithResponseDecoder.execute();
        Intrinsics.checkNotNullExpressionValue(responseExecute, "execute(...)");
        List<String> segmentationIds = null;
        RemoteStructureResponse remoteStructureResponse = new RemoteStructureResponse(null, 1, null);
        if (responseExecute.getStatusCode() != 200) {
            return remoteStructureResponse;
        }
        RemoteStructureResponse remoteStructureResponse2 = (RemoteStructureResponse) responseExecute.getPayload();
        if (remoteStructureResponse2 == null || (data3 = remoteStructureResponse2.getData()) == null || (segmentationId = data3.getSegmentationId()) == null) {
            segmentationId = "";
        }
        if (remoteStructureResponse2 != null && (data2 = remoteStructureResponse2.getData()) != null && (pageCategory = data2.getPageCategory()) != null) {
            if (StringsKt.contains((CharSequence) pageCategory, (CharSequence) TangramUtils.HOME_PAGE_CATEGORY, true)) {
                SharedPreferenceUtility.putString(this.context, SP_HOMEPAGE_USER_GROUP, segmentationId);
            } else if (StringsKt.contains((CharSequence) pageCategory, (CharSequence) "My Center", true)) {
                SharedPreferenceUtility.putString(this.context, SP_ME_USER_GROUP, segmentationId);
            }
        }
        if (remoteStructureResponse2 != null && (data = remoteStructureResponse2.getData()) != null) {
            segmentationIds = data.getSegmentationIds();
        }
        if (segmentationIds == null || !(!segmentationIds.isEmpty())) {
            SharedPreferenceUtility.putString(this.context, SP_TOTAL_USER_GROUP, "");
            return remoteStructureResponse2;
        }
        SharedPreferenceUtility.putString(this.context, SP_TOTAL_USER_GROUP, CollectionsKt.joinToString$default(segmentationIds, ",", null, null, 0, null, null, 62, null));
        return remoteStructureResponse2;
    }

    @Override // com.disney.wdpro.tangram.config.api.RemoteTangramApiClient
    public Object fetchRemoteStructureSync(Map<String, String> map, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        return BuildersKt.withContext(coroutineDispatcher, new AnonymousClass2(map, null), continuation);
    }

    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    public final Context getContext() {
        return this.context;
    }
}
