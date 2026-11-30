package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.Presentation;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Presentation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u0015\b\u0004\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "", "listener", "Lcom/adobe/marketing/mobile/services/ui/PresentationEventListener;", "(Lcom/adobe/marketing/mobile/services/ui/PresentationEventListener;)V", "id", "", "getId", "()Ljava/lang/String;", "getListener", "()Lcom/adobe/marketing/mobile/services/ui/PresentationEventListener;", "Lcom/adobe/marketing/mobile/services/ui/Alert;", "Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "Lcom/adobe/marketing/mobile/services/ui/InAppMessage;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class Presentation<T extends Presentation<T>> {
    public static final int $stable = 8;
    private final String id;
    private final PresentationEventListener<T> listener;

    public /* synthetic */ Presentation(PresentationEventListener presentationEventListener, DefaultConstructorMarker defaultConstructorMarker) {
        this(presentationEventListener);
    }

    private Presentation(PresentationEventListener<T> presentationEventListener) {
        this.listener = presentationEventListener;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.id = string;
    }

    public final PresentationEventListener<T> getListener() {
        return this.listener;
    }

    public final String getId() {
        return this.id;
    }
}
