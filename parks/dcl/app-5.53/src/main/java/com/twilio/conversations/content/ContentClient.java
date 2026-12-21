package com.twilio.conversations.content;

import com.twilio.twilsock.commands.CommandsConfig;
import com.twilio.twilsock.commands.CommandsScheduler;
import com.twilio.util.ExpirableValueKt;
import com.twilio.voice.MetricEventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContentClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR;\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/twilio/conversations/content/ContentClient;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "commandsScheduler", "Lcom/twilio/twilsock/commands/CommandsScheduler;", "contentTemplatesUrl", "", "pageSize", "", "cacheTtl", "Lkotlin/time/Duration;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/twilio/twilsock/commands/CommandsScheduler;Ljava/lang/String;IJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "<set-?>", "", "Lcom/twilio/conversations/content/ContentTemplate;", "cachedTemplates", "getCachedTemplates", "()Ljava/util/List;", "setCachedTemplates", "(Ljava/util/List;)V", "cachedTemplates$delegate", "Lkotlin/properties/ReadWriteProperty;", "commandsConfig", "Lcom/twilio/twilsock/commands/CommandsConfig;", "getContentTemplates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentClient.kt\ncom/twilio/conversations/content/ContentClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class ContentClient {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ContentClient.class, "cachedTemplates", "getCachedTemplates()Ljava/util/List;", 0))};
    private final long cacheTtl;

    /* JADX INFO: renamed from: cachedTemplates$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty cachedTemplates;
    private final CommandsConfig commandsConfig;
    private final CommandsScheduler commandsScheduler;
    private final String contentTemplatesUrl;
    private final CoroutineScope coroutineScope;
    private final int pageSize;

    /* JADX INFO: renamed from: com.twilio.conversations.content.ContentClient$getContentTemplates$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContentClient.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.content.ContentClient", f = "ContentClient.kt", i = {0, 1, 1}, l = {MetricEventConstants.ThresholdsValue.MAX_JITTER_THRESHOLD, 37}, m = "getContentTemplates", n = {"this", "this", "templates"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentClient.this.getContentTemplates(this);
        }
    }

    public /* synthetic */ ContentClient(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String str, int i, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, commandsScheduler, str, i, j);
    }

    private ContentClient(CoroutineScope coroutineScope, CommandsScheduler commandsScheduler, String str, int i, long j) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(commandsScheduler, "commandsScheduler");
        Intrinsics.checkNotNullParameter(str, "contentTemplatesUrl");
        this.coroutineScope = coroutineScope;
        this.commandsScheduler = commandsScheduler;
        this.contentTemplatesUrl = str;
        this.pageSize = i;
        this.cacheTtl = j;
        this.cachedTemplates = ExpirableValueKt.m2358expirableValueSxA4cEA(Delegates.INSTANCE, coroutineScope, j);
        this.commandsConfig = commandsScheduler.getConfig();
    }

    private final List<ContentTemplate> getCachedTemplates() {
        return (List) this.cachedTemplates.getValue(this, $$delegatedProperties[0]);
    }

    private final void setCachedTemplates(List<ContentTemplate> list) {
        this.cachedTemplates.setValue(this, $$delegatedProperties[0], list);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r15 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
    
        if (r15 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a7 -> B:28:0x00aa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getContentTemplates(Continuation<? super List<ContentTemplate>> continuation) {
        AnonymousClass1 anonymousClass1;
        ContentTemplatesResponse contentTemplatesResponse;
        ContentClient contentClient;
        List<ContentTemplate> mutableList;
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
        Object objPost = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                this = (ContentClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPost);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableList = (List) anonymousClass1.L$1;
                contentClient = (ContentClient) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPost);
            }
            contentTemplatesResponse = (ContentTemplatesResponse) objPost;
            CollectionsKt.addAll(mutableList, contentTemplatesResponse.getTemplates());
            if (contentTemplatesResponse.getMeta().getNextToken() != null) {
                GetContentTemplatesCommand getContentTemplatesCommand = new GetContentTemplatesCommand(contentClient.coroutineScope, contentClient.commandsConfig, contentClient.contentTemplatesUrl, contentClient.pageSize, contentTemplatesResponse.getMeta().getNextToken());
                CommandsScheduler commandsScheduler = contentClient.commandsScheduler;
                anonymousClass1.L$0 = contentClient;
                anonymousClass1.L$1 = mutableList;
                anonymousClass1.label = 2;
                objPost = commandsScheduler.post(getContentTemplatesCommand, anonymousClass1);
            } else {
                contentClient.setCachedTemplates(mutableList);
                return mutableList;
            }
        } else {
            ResultKt.throwOnFailure(objPost);
            List<ContentTemplate> cachedTemplates = getCachedTemplates();
            if (cachedTemplates != null) {
                return cachedTemplates;
            }
            GetContentTemplatesCommand getContentTemplatesCommand2 = new GetContentTemplatesCommand(this.coroutineScope, this.commandsConfig, this.contentTemplatesUrl, this.pageSize, null, 16, null);
            CommandsScheduler commandsScheduler2 = this.commandsScheduler;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objPost = commandsScheduler2.post(getContentTemplatesCommand2, anonymousClass1);
        }
        contentTemplatesResponse = (ContentTemplatesResponse) objPost;
        contentClient = this;
        mutableList = CollectionsKt.toMutableList(contentTemplatesResponse.getTemplates());
        if (contentTemplatesResponse.getMeta().getNextToken() != null) {
            GetContentTemplatesCommand getContentTemplatesCommand3 = new GetContentTemplatesCommand(contentClient.coroutineScope, contentClient.commandsConfig, contentClient.contentTemplatesUrl, contentClient.pageSize, contentTemplatesResponse.getMeta().getNextToken());
            CommandsScheduler commandsScheduler3 = contentClient.commandsScheduler;
            anonymousClass1.L$0 = contentClient;
            anonymousClass1.L$1 = mutableList;
            anonymousClass1.label = 2;
            objPost = commandsScheduler3.post(getContentTemplatesCommand3, anonymousClass1);
        } else {
            contentClient.setCachedTemplates(mutableList);
            return mutableList;
        }
    }
}
