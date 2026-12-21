package com.go.disney.disneycruise.cache;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclDataStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/cache/DclDataStorage;", "", "", "userSwid", "", "setUserAppLaunchCount", "(Ljava/lang/String;)V", "", "getUserAppLaunchCount", "(Ljava/lang/String;)I", "", "isFirstLogin", "(Ljava/lang/String;)Z", "addSwidToSharedPreferences", "setPrefCenterTakeoverDisplayed", "isPrefCenterTakeoverDisplayed", "legalCopyDismissed", "()V", "isLegalCopyDismissed", "()Z", "firstTimeChatInboxOpen", "isFirstTimeChatInboxOpen", "firstTimeLinkYourStateroomOpen", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclDataStorage {
    void addSwidToSharedPreferences(String userSwid);

    void firstTimeChatInboxOpen();

    void firstTimeLinkYourStateroomOpen();

    int getUserAppLaunchCount(String userSwid);

    boolean isFirstLogin(String userSwid);

    boolean isFirstTimeChatInboxOpen();

    boolean isLegalCopyDismissed();

    boolean isPrefCenterTakeoverDisplayed(String userSwid);

    void legalCopyDismissed();

    void setPrefCenterTakeoverDisplayed(String userSwid);

    void setUserAppLaunchCount(String userSwid);
}
