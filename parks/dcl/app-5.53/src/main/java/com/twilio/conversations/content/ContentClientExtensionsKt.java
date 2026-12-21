package com.twilio.conversations.content;

import com.twilio.conversations.CallbackListener;
import com.twilio.conversations.CancellationToken;
import com.twilio.conversations.internal.CallbackListenerForwarder;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ContentClientExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0000¨\u0006\t"}, d2 = {"getContentTemplates", "Lcom/twilio/conversations/CancellationToken;", "Lcom/twilio/conversations/content/ContentClient;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "listener", "Lcom/twilio/conversations/CallbackListener;", "", "Lcom/twilio/conversations/content/ContentTemplate;", "convo-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContentClientExtensionsKt {
    public static final CancellationToken getContentTemplates(ContentClient contentClient, CoroutineScope coroutineScope, CallbackListener<List<ContentTemplate>> callbackListener) {
        Intrinsics.checkNotNullParameter(contentClient, "<this>");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(callbackListener, "listener");
        final Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ContentClientExtensionsKt$getContentTemplates$job$1(new CallbackListenerForwarder(callbackListener), contentClient, null), 3, (Object) null);
        return new CancellationToken() { // from class: com.twilio.conversations.content.ContentClientExtensionsKt$$ExternalSyntheticLambda0
            @Override // com.twilio.conversations.CancellationToken
            public final void cancel() {
                ContentClientExtensionsKt.getContentTemplates$lambda$0(jobLaunch$default);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getContentTemplates$lambda$0(Job job) {
        Intrinsics.checkNotNullParameter(job, "$job");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }
}
