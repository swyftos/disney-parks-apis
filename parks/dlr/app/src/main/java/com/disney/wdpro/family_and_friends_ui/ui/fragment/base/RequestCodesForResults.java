package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/RequestCodesForResults;", "", "<init>", "()V", "CODE_ADD_GUEST_REQUEST", "", "CODE_DETAIL_REGISTERED_GUEST", "CODE_DETAIL_OWNED_GUEST", "CODE_DETAIL_UNOWNED_GUEST", "CODE_DETAIL_PENDING_INVITATION", "CODE_DETAIL_OWNED_GUEST_CHANGE_AVATAR_REQUEST", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequestCodesForResults {
    public static final int CODE_ADD_GUEST_REQUEST = 10000;
    public static final int CODE_DETAIL_OWNED_GUEST = 10002;
    public static final int CODE_DETAIL_OWNED_GUEST_CHANGE_AVATAR_REQUEST = 10005;
    public static final int CODE_DETAIL_PENDING_INVITATION = 10004;
    public static final int CODE_DETAIL_REGISTERED_GUEST = 10001;
    public static final int CODE_DETAIL_UNOWNED_GUEST = 10003;

    @NotNull
    public static final RequestCodesForResults INSTANCE = new RequestCodesForResults();

    private RequestCodesForResults() {
    }
}
