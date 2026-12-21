package com.twilio.conversations.content;

import com.twilio.twilsock.client.Twilsock;
import com.twilio.twilsock.commands.BaseCommand;
import com.twilio.twilsock.commands.CommandsConfig;
import com.twilio.twilsock.util.HttpRequest;
import com.twilio.twilsock.util.HttpResponse;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioException;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLUtilsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: GetContentTemplatesCommand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0094@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/twilio/conversations/content/GetContentTemplatesCommand;", "Lcom/twilio/twilsock/commands/BaseCommand;", "Lcom/twilio/conversations/content/ContentTemplatesResponse;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "config", "Lcom/twilio/twilsock/commands/CommandsConfig;", "contentTemplatesUrl", "", "pageSize", "", "pageToken", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/twilio/twilsock/commands/CommandsConfig;Ljava/lang/String;ILjava/lang/String;)V", "makeRequest", "twilsock", "Lcom/twilio/twilsock/client/Twilsock;", "(Lcom/twilio/twilsock/client/Twilsock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetContentTemplatesCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetContentTemplatesCommand.kt\ncom/twilio/conversations/content/GetContentTemplatesCommand\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BaseCommand.kt\ncom/twilio/twilsock/commands/BaseCommand$Companion\n+ 4 Json.kt\nkotlinx/serialization/json/Json\n+ 5 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n*L\n1#1,46:1\n1#2:47\n1#2:55\n135#3,7:48\n150#3:65\n147#3:66\n146#3:67\n145#3:68\n144#3,6:69\n96#4:56\n103#5,8:57\n*S KotlinDebug\n*F\n+ 1 GetContentTemplatesCommand.kt\ncom/twilio/conversations/content/GetContentTemplatesCommand\n*L\n43#1:55\n43#1:48,7\n43#1:65\n43#1:66\n43#1:67\n43#1:68\n43#1:69,6\n43#1:56\n43#1:57,8\n*E\n"})
public final class GetContentTemplatesCommand extends BaseCommand<ContentTemplatesResponse> {
    private final CommandsConfig config;
    private final String contentTemplatesUrl;
    private final CoroutineScope coroutineScope;
    private final int pageSize;
    private final String pageToken;

    /* JADX INFO: renamed from: com.twilio.conversations.content.GetContentTemplatesCommand$makeRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetContentTemplatesCommand.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.content.GetContentTemplatesCommand", f = "GetContentTemplatesCommand.kt", i = {}, l = {43, 63}, m = "makeRequest", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetContentTemplatesCommand.this.makeRequest(null, this);
        }
    }

    public /* synthetic */ GetContentTemplatesCommand(CoroutineScope coroutineScope, CommandsConfig commandsConfig, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, commandsConfig, str, i, (i2 & 16) != 0 ? null : str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetContentTemplatesCommand(CoroutineScope coroutineScope, CommandsConfig commandsConfig, String str, int i, String str2) {
        super(coroutineScope, commandsConfig);
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsConfig, "config");
        Intrinsics.checkNotNullParameter(str, "contentTemplatesUrl");
        this.coroutineScope = coroutineScope;
        this.config = commandsConfig;
        this.contentTemplatesUrl = str;
        this.pageSize = i;
        this.pageToken = str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010a, code lost:
    
        if (r1 == r3) goto L44;
     */
    @Override // com.twilio.twilsock.commands.BaseCommand
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object makeRequest(Twilsock twilsock, Continuation<? super ContentTemplatesResponse> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        BaseCommand.Companion companion;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSendRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                companion = (BaseCommand.Companion) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSendRequest);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSendRequest);
            }
            throw ((Throwable) objSendRequest);
        }
        ResultKt.throwOnFailure(objSendRequest);
        URLBuilder URLBuilder = URLUtilsKt.URLBuilder(this.contentTemplatesUrl);
        URLBuilder.getParameters().append("PageSize", String.valueOf(this.pageSize));
        String str = this.pageToken;
        if (str != null) {
            URLBuilder.getParameters().append("PageToken", str);
        }
        HttpRequest httpRequest = new HttpRequest(URLBuilder.buildString(), null, null, this.config.m2344getHttpTimeoutUwyO8pc(), null, 22, null);
        companion = BaseCommand.INSTANCE;
        anonymousClass1.L$0 = companion;
        anonymousClass1.label = 1;
        objSendRequest = twilsock.sendRequest(httpRequest, anonymousClass1);
        if (objSendRequest != coroutine_suspended) {
        }
        return coroutine_suspended;
        HttpResponse httpResponse = (HttpResponse) objSendRequest;
        HttpStatusCode.Companion companion2 = HttpStatusCode.Companion;
        HttpStatusCode httpStatusCodeFromValue = companion2.fromValue(httpResponse.getStatusCode());
        if (Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getOK()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getCreated()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getNoContent())) {
            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(ContentTemplatesResponse.class), Reflection.getOrCreateKotlinClass(Unit.class))) {
                return Unit.INSTANCE;
            }
            try {
                Result.Companion companion3 = Result.Companion;
                Json json = InternalUtilsKt.getJson();
                String payload = httpResponse.getPayload();
                json.getSerializersModule();
                obj = Result.constructor-impl(json.decodeFromString(ContentTemplatesResponse.INSTANCE.serializer(), payload));
            } catch (Throwable th) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            ErrorReason errorReason = ErrorReason.CannotParse;
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 == null) {
                return obj;
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            objSendRequest = InternalUtilsKt.toTwilioException(th2, errorReason, anonymousClass1);
        } else {
            if (Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getServiceUnavailable()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getGatewayTimeout()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getBadGateway()) ? true : Intrinsics.areEqual(httpStatusCodeFromValue, companion2.getTooManyRequests())) {
                throw new TwilioException(companion.parseError(httpResponse, ErrorReason.CommandRecoverableError), null, 2, null);
            }
            throw new TwilioException(companion.parseError(httpResponse, ErrorReason.CommandPermanentError), null, 2, null);
        }
    }
}
