package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Extension;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EventHub.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventHub.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHub.kt\ncom/adobe/marketing/mobile/internal/eventhub/EventHub$registerExtensions$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,922:1\n1#2:923\n*E\n"})
final class EventHub$registerExtensions$1$1 extends Lambda implements Function1<EventHubError, Unit> {
    final /* synthetic */ Function0<Unit> $completion;
    final /* synthetic */ Set<Class<? extends Extension>> $extensions;
    final /* synthetic */ AtomicInteger $registeredExtensions;
    final /* synthetic */ EventHub this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    EventHub$registerExtensions$1$1(AtomicInteger atomicInteger, Set<? extends Class<? extends Extension>> set, EventHub eventHub, Function0<Unit> function0) {
        super(1);
        this.$registeredExtensions = atomicInteger;
        this.$extensions = set;
        this.this$0 = eventHub;
        this.$completion = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((EventHubError) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, "it");
        if (this.$registeredExtensions.incrementAndGet() == this.$extensions.size()) {
            this.this$0.start();
            final Function0<Unit> function0 = this.$completion;
            if (function0 != null) {
                this.this$0.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtensions$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventHub$registerExtensions$1$1.invoke$lambda$1$lambda$0(function0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "$it");
        function0.invoke();
    }
}
