package com.urbanairship.messagecenter;

import androidx.annotation.VisibleForTesting;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.UALog;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestResult;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB'\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010 J \u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/urbanairship/messagecenter/InboxJobHandler;", "", "user", "Lcom/urbanairship/messagecenter/User;", "runtimeConfig", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "dataStore", "Lcom/urbanairship/PreferenceDataStore;", "messageDao", "Lcom/urbanairship/messagecenter/MessageDao;", "(Lcom/urbanairship/messagecenter/User;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/messagecenter/MessageDao;)V", "inboxApiClient", "Lcom/urbanairship/messagecenter/InboxApiClient;", "(Lcom/urbanairship/messagecenter/User;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/messagecenter/MessageDao;Lcom/urbanairship/messagecenter/InboxApiClient;)V", "createUser", "Lcom/urbanairship/messagecenter/UserCredentials;", "channelId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateUserCredentials", "removeStoredData", "", "removeStoredData$urbanairship_message_center_release", "syncDeletedMessageState", "", "userCredentials", "(Lcom/urbanairship/messagecenter/UserCredentials;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncMessageList", "syncReadMessageState", "updateInbox", "serverMessages", "Lcom/urbanairship/json/JsonList;", "(Lcom/urbanairship/json/JsonList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUser", "Companion", "urbanairship-message-center_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInboxJobHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InboxJobHandler.kt\ncom/urbanairship/messagecenter/InboxJobHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1603#2,9:253\n1855#2:262\n1856#2:264\n1612#2:265\n1549#2:266\n1620#2,3:267\n1549#2:270\n1620#2,3:271\n1603#2,9:274\n1855#2:283\n1856#2:285\n1612#2:286\n1549#2:287\n1620#2,3:288\n1549#2:291\n1620#2,3:292\n1#3:263\n1#3:284\n*S KotlinDebug\n*F\n+ 1 InboxJobHandler.kt\ncom/urbanairship/messagecenter/InboxJobHandler\n*L\n143#1:253,9\n143#1:262\n143#1:264\n143#1:265\n156#1:266\n156#1:267,3\n162#1:270\n162#1:271,3\n175#1:274,9\n175#1:283\n175#1:285\n175#1:286\n187#1:287\n187#1:288,3\n192#1:291\n192#1:292,3\n143#1:263\n175#1:284\n*E\n"})
public final class InboxJobHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LAST_MESSAGE_REFRESH_TIME = "com.urbanairship.messages.LAST_MESSAGE_REFRESH_TIME";

    @NotNull
    public static final String LAST_UPDATE_TIME = "com.urbanairship.user.LAST_UPDATE_TIME";
    private static final long USER_UPDATE_INTERVAL_MS;
    private final PreferenceDataStore dataStore;
    private final InboxApiClient inboxApiClient;
    private final MessageDao messageDao;
    private final User user;

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$createUser$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.createUser(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$syncDeletedMessageState$1, reason: invalid class name and case insensitive filesystem */
    static final class C07241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C07241(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.syncDeletedMessageState(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$syncMessageList$1, reason: invalid class name and case insensitive filesystem */
    static final class C07271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C07271(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.syncMessageList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$syncReadMessageState$1, reason: invalid class name and case insensitive filesystem */
    static final class C07311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C07311(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.syncReadMessageState(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$updateInbox$1, reason: invalid class name and case insensitive filesystem */
    static final class C07341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C07341(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.updateInbox(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.messagecenter.InboxJobHandler$updateUser$1, reason: invalid class name and case insensitive filesystem */
    static final class C07401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C07401(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InboxJobHandler.this.updateUser(null, null, this);
        }
    }

    @VisibleForTesting
    public InboxJobHandler(@NotNull User user, @NotNull PreferenceDataStore dataStore, @NotNull MessageDao messageDao, @NotNull InboxApiClient inboxApiClient) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(messageDao, "messageDao");
        Intrinsics.checkNotNullParameter(inboxApiClient, "inboxApiClient");
        this.user = user;
        this.dataStore = dataStore;
        this.messageDao = messageDao;
        this.inboxApiClient = inboxApiClient;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InboxJobHandler(@NotNull User user, @NotNull AirshipRuntimeConfig runtimeConfig, @NotNull PreferenceDataStore dataStore, @NotNull MessageDao messageDao) {
        this(user, dataStore, messageDao, new InboxApiClient(runtimeConfig, null, 2, 0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(runtimeConfig, "runtimeConfig");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(messageDao, "messageDao");
    }

    public final void removeStoredData$urbanairship_message_center_release() {
        this.dataStore.remove(LAST_MESSAGE_REFRESH_TIME);
        this.dataStore.remove(LAST_UPDATE_TIME);
    }

    @Nullable
    public final Object getOrCreateUserCredentials(@NotNull String str, @NotNull Continuation<? super UserCredentials> continuation) {
        long j = this.dataStore.getLong(LAST_UPDATE_TIME, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        UserCredentials userCredentials$urbanairship_message_center_release = this.user.getUserCredentials$urbanairship_message_center_release();
        if (userCredentials$urbanairship_message_center_release == null) {
            return createUser(str, continuation);
        }
        return (!Intrinsics.areEqual(this.user.getRegisteredChannelId$urbanairship_message_center_release(), str) || j > jCurrentTimeMillis || j + USER_UPDATE_INTERVAL_MS > jCurrentTimeMillis) ? updateUser(userCredentials$urbanairship_message_center_release, str, continuation) : userCredentials$urbanairship_message_center_release;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object syncMessageList(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C07271 c07271;
        InboxJobHandler inboxJobHandler;
        RequestResult requestResult;
        if (continuation instanceof C07271) {
            c07271 = (C07271) continuation;
            int i = c07271.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07271.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07271 = new C07271(continuation);
            }
        } else {
            c07271 = new C07271(continuation);
        }
        Object objFetchMessages = c07271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07271.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchMessages);
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncMessageList.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Refreshing inbox messages.";
                }
            }, 1, (Object) null);
            InboxApiClient inboxApiClient = this.inboxApiClient;
            String string = this.dataStore.getString(LAST_MESSAGE_REFRESH_TIME, (String) null);
            c07271.L$0 = this;
            c07271.label = 1;
            objFetchMessages = inboxApiClient.fetchMessages(userCredentials, str, string, c07271);
            if (objFetchMessages == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                this = (InboxJobHandler) c07271.L$0;
                ResultKt.throwOnFailure(objFetchMessages);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                requestResult = (RequestResult) c07271.L$1;
                inboxJobHandler = (InboxJobHandler) c07271.L$0;
                ResultKt.throwOnFailure(objFetchMessages);
            }
            PreferenceDataStore preferenceDataStore = inboxJobHandler.dataStore;
            Map<String, String> headers = requestResult.getHeaders();
            preferenceDataStore.put(LAST_MESSAGE_REFRESH_TIME, headers != null ? headers.get("Last-Modified") : null);
            return Boxing.boxBoolean(true);
        }
        final RequestResult requestResult2 = (RequestResult) objFetchMessages;
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncMessageList.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Fetch inbox messages response: " + requestResult2;
            }
        }, 1, (Object) null);
        final JsonList jsonList = (JsonList) requestResult2.getValue();
        if (requestResult2.isSuccessful() && jsonList != null) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncMessageList.4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "InboxJobHandler - Received " + jsonList.size() + " inbox messages.";
                }
            }, 1, (Object) null);
            c07271.L$0 = this;
            c07271.L$1 = requestResult2;
            c07271.label = 2;
            if (this.updateInbox(jsonList, c07271) == coroutine_suspended) {
                return coroutine_suspended;
            }
            inboxJobHandler = this;
            requestResult = requestResult2;
            PreferenceDataStore preferenceDataStore2 = inboxJobHandler.dataStore;
            Map<String, String> headers2 = requestResult.getHeaders();
            preferenceDataStore2.put(LAST_MESSAGE_REFRESH_TIME, headers2 != null ? headers2.get("Last-Modified") : null);
            return Boxing.boxBoolean(true);
        }
        Integer status = requestResult2.getStatus();
        if (status != null && status.intValue() == 304) {
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncMessageList.5
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Inbox messages already up-to-date.";
                }
            }, 1, (Object) null);
            return Boxing.boxBoolean(true);
        }
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncMessageList.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Unable to update inbox messages " + requestResult2 + '.';
            }
        }, 1, (Object) null);
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.urbanairship.messagecenter.InboxJobHandler] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v4, types: [com.urbanairship.messagecenter.MessageDao] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.urbanairship.json.JsonList] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.urbanairship.messagecenter.InboxJobHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.urbanairship.messagecenter.InboxJobHandler] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.urbanairship.messagecenter.InboxJobHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f1 -> B:41:0x00f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object updateInbox(com.urbanairship.json.JsonList r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.messagecenter.InboxJobHandler.updateInbox(com.urbanairship.json.JsonList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x010a A[LOOP:0: B:46:0x0104->B:48:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object syncDeletedMessageState(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C07241 c07241;
        InboxJobHandler inboxJobHandler;
        List list;
        final RequestResult requestResult;
        Integer status;
        ArrayList arrayList;
        Iterator it;
        if (continuation instanceof C07241) {
            c07241 = (C07241) continuation;
            int i = c07241.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07241.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07241 = new C07241(continuation);
            }
        } else {
            c07241 = new C07241(continuation);
        }
        Object locallyDeletedMessages = c07241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07241.label;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c07241.L$2;
                userCredentials = (UserCredentials) c07241.L$1;
                this = (InboxJobHandler) c07241.L$0;
                ResultKt.throwOnFailure(locallyDeletedMessages);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c07241.L$1;
                inboxJobHandler = (InboxJobHandler) c07241.L$0;
                ResultKt.throwOnFailure(locallyDeletedMessages);
            }
            requestResult = (RequestResult) locallyDeletedMessages;
            UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncDeletedMessageState.3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Delete inbox messages response: " + requestResult;
                }
            }, 1, (Object) null);
            status = requestResult.getStatus();
            if (status != null && status.intValue() == 200) {
                MessageDao messageDao = inboxJobHandler.messageDao;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getFirst());
                }
                messageDao.deleteMessages(CollectionsKt.toSet(arrayList));
            } else {
                UALog.d(requestResult.getException(), new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncDeletedMessageState.5
                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Deleted message state synchronize failed.";
                    }
                });
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
        ResultKt.throwOnFailure(locallyDeletedMessages);
        MessageDao messageDao2 = this.messageDao;
        c07241.L$0 = this;
        c07241.L$1 = userCredentials;
        c07241.L$2 = str;
        c07241.label = 1;
        locallyDeletedMessages = messageDao2.getLocallyDeletedMessages(c07241);
        if (locallyDeletedMessages == coroutine_suspended) {
            return coroutine_suspended;
        }
        final ArrayList arrayList2 = new ArrayList();
        for (MessageEntity messageEntity : (Iterable) locallyDeletedMessages) {
            JsonValue messageReporting = messageEntity.getMessageReporting();
            Pair pair = messageReporting != null ? TuplesKt.to(messageEntity.getMessageId(), messageReporting) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        if (arrayList2.isEmpty()) {
            return Boxing.boxBoolean(true);
        }
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncDeletedMessageState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Found " + arrayList2.size() + " messages to delete.";
            }
        }, 1, (Object) null);
        InboxApiClient inboxApiClient = this.inboxApiClient;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((JsonValue) ((Pair) it2.next()).getSecond());
        }
        c07241.L$0 = this;
        c07241.L$1 = arrayList2;
        c07241.L$2 = null;
        c07241.label = 2;
        locallyDeletedMessages = inboxApiClient.syncDeletedMessageState(userCredentials, str, arrayList3, c07241);
        if (locallyDeletedMessages == coroutine_suspended) {
            return coroutine_suspended;
        }
        inboxJobHandler = this;
        list = arrayList2;
        requestResult = (RequestResult) locallyDeletedMessages;
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncDeletedMessageState.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Delete inbox messages response: " + requestResult;
            }
        }, 1, (Object) null);
        status = requestResult.getStatus();
        if (status != null) {
            MessageDao messageDao3 = inboxJobHandler.messageDao;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            messageDao3.deleteMessages(CollectionsKt.toSet(arrayList));
        } else {
            UALog.d(requestResult.getException(), new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncDeletedMessageState.5
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Deleted message state synchronize failed.";
                }
            });
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0112 A[LOOP:0: B:48:0x010c->B:50:0x0112, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object syncReadMessageState(@NotNull UserCredentials userCredentials, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        C07311 c07311;
        InboxJobHandler inboxJobHandler;
        List list;
        Integer status;
        MessageDao messageDao;
        ArrayList arrayList;
        Iterator it;
        Set<String> set;
        if (continuation instanceof C07311) {
            c07311 = (C07311) continuation;
            int i = c07311.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07311.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07311 = new C07311(continuation);
            }
        } else {
            c07311 = new C07311(continuation);
        }
        Object locallyReadMessages = c07311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07311.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(locallyReadMessages);
            MessageDao messageDao2 = this.messageDao;
            c07311.L$0 = this;
            c07311.L$1 = userCredentials;
            c07311.L$2 = str;
            c07311.label = 1;
            locallyReadMessages = messageDao2.getLocallyReadMessages(c07311);
            if (locallyReadMessages == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                str = (String) c07311.L$2;
                userCredentials = (UserCredentials) c07311.L$1;
                this = (InboxJobHandler) c07311.L$0;
                ResultKt.throwOnFailure(locallyReadMessages);
            } else if (i2 == 2) {
                list = (List) c07311.L$1;
                inboxJobHandler = (InboxJobHandler) c07311.L$0;
                ResultKt.throwOnFailure(locallyReadMessages);
                final RequestResult requestResult = (RequestResult) locallyReadMessages;
                UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncReadMessageState.3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Mark inbox messages read response: " + requestResult;
                    }
                }, 1, (Object) null);
                status = requestResult.getStatus();
                if (status == null && status.intValue() == 200) {
                    messageDao = inboxJobHandler.messageDao;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((Pair) it.next()).getFirst());
                    }
                    set = CollectionsKt.toSet(arrayList);
                    c07311.L$0 = null;
                    c07311.L$1 = null;
                    c07311.label = 3;
                    if (messageDao.markMessagesReadOrigin(set, c07311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    z = false;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(locallyReadMessages);
            }
            return Boxing.boxBoolean(z);
        }
        final ArrayList arrayList2 = new ArrayList();
        for (MessageEntity messageEntity : (Iterable) locallyReadMessages) {
            JsonValue messageReporting = messageEntity.getMessageReporting();
            Pair pair = messageReporting != null ? TuplesKt.to(messageEntity.getMessageId(), messageReporting) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        if (arrayList2.isEmpty()) {
            return Boxing.boxBoolean(true);
        }
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncReadMessageState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Found " + arrayList2.size() + " messages to mark read.";
            }
        }, 1, (Object) null);
        InboxApiClient inboxApiClient = this.inboxApiClient;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((JsonValue) ((Pair) it2.next()).getSecond());
        }
        c07311.L$0 = this;
        c07311.L$1 = arrayList2;
        c07311.L$2 = null;
        c07311.label = 2;
        locallyReadMessages = inboxApiClient.syncReadMessageState(userCredentials, str, arrayList3, c07311);
        if (locallyReadMessages == coroutine_suspended) {
            return coroutine_suspended;
        }
        inboxJobHandler = this;
        list = arrayList2;
        final RequestResult requestResult2 = (RequestResult) locallyReadMessages;
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.syncReadMessageState.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Mark inbox messages read response: " + requestResult2;
            }
        }, 1, (Object) null);
        status = requestResult2.getStatus();
        if (status == null) {
            z = false;
        } else {
            messageDao = inboxJobHandler.messageDao;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            set = CollectionsKt.toSet(arrayList);
            c07311.L$0 = null;
            c07311.L$1 = null;
            c07311.label = 3;
            if (messageDao.markMessagesReadOrigin(set, c07311) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createUser(String str, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCreateUser = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateUser);
            InboxApiClient inboxApiClient = this.inboxApiClient;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.label = 1;
            objCreateUser = inboxApiClient.createUser(str, anonymousClass1);
            if (objCreateUser == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$1;
            this = (InboxJobHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objCreateUser);
        }
        final RequestResult requestResult = (RequestResult) objCreateUser;
        final UserCredentials userCredentials = (UserCredentials) requestResult.getValue();
        if (requestResult.isSuccessful() && userCredentials != null) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.createUser.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "InboxJobHandler - Created Rich Push user: " + userCredentials.getUsername();
                }
            }, 1, (Object) null);
            this.dataStore.put(LAST_UPDATE_TIME, System.currentTimeMillis());
            this.dataStore.remove(LAST_MESSAGE_REFRESH_TIME);
            this.user.onCreated$urbanairship_message_center_release(userCredentials, str);
            return userCredentials;
        }
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.createUser.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Rich Push user creation failed: " + requestResult;
            }
        }, 1, (Object) null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateUser(UserCredentials userCredentials, String str, Continuation continuation) {
        C07401 c07401;
        if (continuation instanceof C07401) {
            c07401 = (C07401) continuation;
            int i = c07401.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c07401.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c07401 = new C07401(continuation);
            }
        } else {
            c07401 = new C07401(continuation);
        }
        Object objUpdateUser = c07401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c07401.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c07401.L$2;
                userCredentials = (UserCredentials) c07401.L$1;
                this = (InboxJobHandler) c07401.L$0;
                ResultKt.throwOnFailure(objUpdateUser);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objUpdateUser);
            }
        }
        ResultKt.throwOnFailure(objUpdateUser);
        InboxApiClient inboxApiClient = this.inboxApiClient;
        c07401.L$0 = this;
        c07401.L$1 = userCredentials;
        c07401.L$2 = str;
        c07401.label = 1;
        objUpdateUser = inboxApiClient.updateUser(userCredentials, str, c07401);
        if (objUpdateUser == coroutine_suspended) {
            return coroutine_suspended;
        }
        final RequestResult requestResult = (RequestResult) objUpdateUser;
        UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.updateUser.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Update Rich Push user response: " + requestResult;
            }
        }, 1, (Object) null);
        Integer status = requestResult.getStatus();
        if (status != null && status.intValue() == 200) {
            UALog.i$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.updateUser.3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Rich Push user updated.";
                }
            }, 1, (Object) null);
            this.dataStore.put(LAST_UPDATE_TIME, System.currentTimeMillis());
            this.user.onUpdated$urbanairship_message_center_release(str);
            return userCredentials;
        }
        if (status == null || status.intValue() != 401) {
            this.dataStore.put(LAST_UPDATE_TIME, 0);
            return null;
        }
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.messagecenter.InboxJobHandler.updateUser.4
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Re-creating Rich Push user.";
            }
        }, 1, (Object) null);
        this.dataStore.put(LAST_UPDATE_TIME, 0);
        c07401.L$0 = null;
        c07401.L$1 = null;
        c07401.L$2 = null;
        c07401.label = 2;
        objUpdateUser = this.createUser(str, c07401);
        return objUpdateUser == coroutine_suspended ? coroutine_suspended : objUpdateUser;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/messagecenter/InboxJobHandler$Companion;", "", "()V", "LAST_MESSAGE_REFRESH_TIME", "", "getLAST_MESSAGE_REFRESH_TIME$urbanairship_message_center_release$annotations", "LAST_UPDATE_TIME", "USER_UPDATE_INTERVAL_MS", "", "getUSER_UPDATE_INTERVAL_MS$urbanairship_message_center_release", "()J", "urbanairship-message-center_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getLAST_MESSAGE_REFRESH_TIME$urbanairship_message_center_release$annotations() {
        }

        private Companion() {
        }

        public final long getUSER_UPDATE_INTERVAL_MS$urbanairship_message_center_release() {
            return InboxJobHandler.USER_UPDATE_INTERVAL_MS;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        USER_UPDATE_INTERVAL_MS = Duration.getInWholeMilliseconds-impl(DurationKt.toDuration(24, DurationUnit.HOURS));
    }
}
