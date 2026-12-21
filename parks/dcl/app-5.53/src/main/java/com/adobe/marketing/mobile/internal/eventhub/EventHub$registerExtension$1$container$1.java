package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EventHub.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$registerExtension$1$container$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,922:1\n1#2:923\n*E\n"})
final class EventHub$registerExtension$1$container$1 extends Lambda implements Function1<EventHubError, Unit> {
    final /* synthetic */ Function1<EventHubError, Unit> $completion;
    final /* synthetic */ Class<? extends Extension> $extensionClass;
    final /* synthetic */ EventHub this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    EventHub$registerExtension$1$container$1(EventHub eventHub, Function1<? super EventHubError, Unit> function1, Class<? extends Extension> cls) {
        super(1);
        this.this$0 = eventHub;
        this.$completion = function1;
        this.$extensionClass = cls;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((EventHubError) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(final EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR);
        ExecutorService eventHubExecutor = this.this$0.getEventHubExecutor();
        final Function1<EventHubError, Unit> function1 = this.$completion;
        final EventHub eventHub = this.this$0;
        final Class<? extends Extension> cls = this.$extensionClass;
        eventHubExecutor.submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtension$1$container$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EventHub$registerExtension$1$container$1.invoke$lambda$2(function1, eventHub, cls, eventHubError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(final Function1 function1, EventHub eventHub, Class cls, final EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHub, "this$0");
        Intrinsics.checkNotNullParameter(cls, "$extensionClass");
        Intrinsics.checkNotNullParameter(eventHubError, "$error");
        if (function1 != null) {
            eventHub.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtension$1$container$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EventHub$registerExtension$1$container$1.invoke$lambda$2$lambda$1$lambda$0(function1, eventHubError);
                }
            });
        }
        eventHub.extensionPostRegistration(cls, eventHubError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1$lambda$0(Function1 function1, EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(function1, "$it");
        Intrinsics.checkNotNullParameter(eventHubError, "$error");
        function1.invoke(eventHubError);
    }
}
