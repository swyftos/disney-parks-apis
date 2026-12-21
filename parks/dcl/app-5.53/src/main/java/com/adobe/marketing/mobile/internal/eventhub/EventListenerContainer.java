package com.adobe.marketing.mobile.internal.eventhub;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EventListenerContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H&\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventListenerContainer;", "", "()V", "notify", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "shouldNotify", "", "Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionListenerContainer;", "Lcom/adobe/marketing/mobile/internal/eventhub/ResponseListenerContainer;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class EventListenerContainer {
    public /* synthetic */ EventListenerContainer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void notify(Event event);

    public abstract boolean shouldNotify(Event event);

    private EventListenerContainer() {
    }
}
