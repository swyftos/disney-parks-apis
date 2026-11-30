package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: IamRefreshHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0007R*\u0010\u0003\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/IamRefreshHandler;", "", "()V", "callbacks", "Ljava/util/ArrayList;", "Lcom/adobe/marketing/mobile/AdobeCallback;", "", "Lkotlin/collections/ArrayList;", "updateInProgress", "refreshInAppMessages", "", "callback", "requestIamUpdate", "reset", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IamRefreshHandler {
    public static final IamRefreshHandler INSTANCE = new IamRefreshHandler();
    private static final ArrayList<AdobeCallback<Boolean>> callbacks = new ArrayList<>();
    private static boolean updateInProgress;

    private IamRefreshHandler() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshInAppMessages$default(IamRefreshHandler iamRefreshHandler, AdobeCallback adobeCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            adobeCallback = null;
        }
        iamRefreshHandler.refreshInAppMessages(adobeCallback);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000e  */
    /* JADX WARN: Code duplicated, block: B:8:0x000c A[DONT_GENERATE] */
    public final void refreshInAppMessages(AdobeCallback<Boolean> callback) {
        ArrayList<AdobeCallback<Boolean>> arrayList = callbacks;
        synchronized (arrayList) {
            if (callback != null) {
                arrayList.add(callback);
                if (updateInProgress) {
                    return;
                }
                updateInProgress = true;
                Unit unit = Unit.INSTANCE;
                requestIamUpdate();
                return;
            }
            if (updateInProgress) {
                return;
            }
            updateInProgress = true;
            Unit unit2 = Unit.INSTANCE;
            requestIamUpdate();
            return;
            throw th;
        }
    }

    private final void requestIamUpdate() {
        HashMap map = new HashMap();
        map.put("refreshmessages", true);
        Event eventBuild = new Event.Builder("Refresh in-app messages", EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build();
        MessagingExtension.addCompletionHandler(new CompletionHandler(eventBuild.getUniqueIdentifier(), new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.IamRefreshHandler$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                IamRefreshHandler.requestIamUpdate$lambda$2((Boolean) obj);
            }
        }));
        MobileCore.dispatchEvent(eventBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestIamUpdate$lambda$2(Boolean bool) {
        ArrayList arrayList;
        ArrayList<AdobeCallback<Boolean>> arrayList2 = callbacks;
        synchronized (arrayList2) {
            updateInProgress = false;
            arrayList = new ArrayList(arrayList2);
            arrayList2.clear();
            Unit unit = Unit.INSTANCE;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AdobeCallback) it.next()).call(bool);
        }
    }

    public final void reset() {
        ArrayList<AdobeCallback<Boolean>> arrayList = callbacks;
        synchronized (arrayList) {
            arrayList.clear();
            updateInProgress = false;
            Unit unit = Unit.INSTANCE;
        }
    }
}
