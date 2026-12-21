package com.urbanairship.contacts;

import com.urbanairship.UALog;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.ResponseParser;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@OpenForTesting
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t0\b2\u0006\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/contacts/SubscriptionListApiClient;", "", "runtimeConfig", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "session", "Lcom/urbanairship/http/SuspendingRequestSession;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "getSubscriptionLists", "Lcom/urbanairship/http/RequestResult;", "", "", "", "Lcom/urbanairship/contacts/Scope;", "contactId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscriptionListApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionListApiClient.kt\ncom/urbanairship/contacts/SubscriptionListApiClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,85:1\n1549#2:86\n1620#2,3:87\n1238#2,4:92\n453#3:90\n403#3:91\n*S KotlinDebug\n*F\n+ 1 SubscriptionListApiClient.kt\ncom/urbanairship/contacts/SubscriptionListApiClient\n*L\n56#1:86\n56#1:87,3\n69#1:92,4\n69#1:90\n69#1:91\n*E\n"})
public class SubscriptionListApiClient {
    private static final Companion Companion = new Companion(null);
    private final AirshipRuntimeConfig runtimeConfig;
    private final SuspendingRequestSession session;

    /* JADX INFO: renamed from: com.urbanairship.contacts.SubscriptionListApiClient$getSubscriptionLists$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return SubscriptionListApiClient.getSubscriptionLists$suspendImpl(SubscriptionListApiClient.this, null, this);
        }
    }

    @Nullable
    public Object getSubscriptionLists(@NotNull String str, @NotNull Continuation<? super RequestResult<Map<String, Set<Scope>>>> continuation) {
        return getSubscriptionLists$suspendImpl(this, str, continuation);
    }

    public SubscriptionListApiClient(@NotNull AirshipRuntimeConfig runtimeConfig, @NotNull SuspendingRequestSession session) {
        Intrinsics.checkNotNullParameter(runtimeConfig, "runtimeConfig");
        Intrinsics.checkNotNullParameter(session, "session");
        this.runtimeConfig = runtimeConfig;
        this.session = session;
    }

    public /* synthetic */ SubscriptionListApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getSubscriptionLists$suspendImpl(SubscriptionListApiClient subscriptionListApiClient, final String str, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = subscriptionListApiClient.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = subscriptionListApiClient.new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            final Request request = new Request(subscriptionListApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/subscription_lists/contacts/" + str).build(), "GET", new RequestAuth.ContactTokenAuth(str), null, MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Appkey", subscriptionListApiClient.runtimeConfig.getConfigOptions().appKey)}), false, 40, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.SubscriptionListApiClient.getSubscriptionLists.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Fetching contact subscription lists for " + str + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = subscriptionListApiClient.session;
            ResponseParser responseParser = new ResponseParser() { // from class: com.urbanairship.contacts.SubscriptionListApiClient$$ExternalSyntheticLambda0
                @Override // com.urbanairship.http.ResponseParser
                public final Object parseResponse(int i3, Map map, String str2) {
                    return SubscriptionListApiClient.getSubscriptionLists$lambda$2(i3, map, str2);
                }
            };
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            objExecute = suspendingRequestSession.execute(request, responseParser, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.SubscriptionListApiClient$getSubscriptionLists$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Fetching contact subscription lists for " + str + " finished with result: " + requestResult;
            }
        });
        return objExecute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getSubscriptionLists$lambda$2(int i, Map map, String str) throws JsonException {
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (!UAHttpStatusUtil.inSuccessRange(i)) {
            return null;
        }
        JsonList jsonListRequireList = JsonValue.parseString(str).requireMap().require("subscription_lists").requireList();
        Intrinsics.checkNotNullExpressionValue(jsonListRequireList, "requireList(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonListRequireList, 10));
        for (JsonValue jsonValue : jsonListRequireList) {
            Scope scopeFromJson = Scope.fromJson(jsonValue.optMap().opt(PermissionsResponse.SCOPE_KEY));
            Intrinsics.checkNotNullExpressionValue(scopeFromJson, "fromJson(...)");
            Iterator<JsonValue> it = jsonValue.optMap().opt("list_ids").optList().iterator();
            while (it.hasNext()) {
                String strRequireString = it.next().requireString();
                Intrinsics.checkNotNullExpressionValue(strRequireString, "requireString(...)");
                Set hashSet = (Set) linkedHashMap.get(strRequireString);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    linkedHashMap.put(strRequireString, hashSet);
                }
                hashSet.add(scopeFromJson);
            }
            arrayList.add(Unit.INSTANCE);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt.toSet((Iterable) entry.getValue()));
        }
        return MapsKt.toMap(linkedHashMap2);
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
