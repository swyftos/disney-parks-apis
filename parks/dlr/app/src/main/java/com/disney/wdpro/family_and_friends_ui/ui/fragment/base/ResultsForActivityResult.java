package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/ResultsForActivityResult;", "", "<init>", "()V", "ResultsCodes", "ResultDataKeys", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResultsForActivityResult {

    @NotNull
    public static final ResultsForActivityResult INSTANCE = new ResultsForActivityResult();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/ResultsForActivityResult$ResultDataKeys;", "", "<init>", "()V", ResultDataKeys.REMOVED_GUEST, "", ResultDataKeys.INVITATION_CANCELED, ResultDataKeys.OWNED_GUEST_CHANGED_AVATAR_RESULT, ResultDataKeys.OWNED_GUEST_UPDATED_RESULT, ResultDataKeys.REGISTERED_GUEST_UPDATED_KEY, "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultDataKeys {

        @NotNull
        public static final ResultDataKeys INSTANCE = new ResultDataKeys();

        @NotNull
        public static final String INVITATION_CANCELED = "INVITATION_CANCELED";

        @NotNull
        public static final String OWNED_GUEST_CHANGED_AVATAR_RESULT = "OWNED_GUEST_CHANGED_AVATAR_RESULT";

        @NotNull
        public static final String OWNED_GUEST_UPDATED_RESULT = "OWNED_GUEST_UPDATED_RESULT";

        @NotNull
        public static final String REGISTERED_GUEST_UPDATED_KEY = "REGISTERED_GUEST_UPDATED_KEY";

        @NotNull
        public static final String REMOVED_GUEST = "REMOVED_GUEST";

        private ResultDataKeys() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/ResultsForActivityResult$ResultsCodes;", "", "<init>", "()V", "CODE_INVITATION_CANCELLED", "", "CODE_INVITATION_RESENT", "CODE_MANAGED_FRIEND_AVATAR_CHANGED", "CODE_MANAGED_FRIEND_CHANGED", "CODE_INVITATION_SENT", "CODE_MANAGED_FRIEND_LINKED_BY_QR", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResultsCodes {
        public static final int CODE_INVITATION_CANCELLED = 10000;
        public static final int CODE_INVITATION_RESENT = 10001;
        public static final int CODE_INVITATION_SENT = 10004;
        public static final int CODE_MANAGED_FRIEND_AVATAR_CHANGED = 10002;
        public static final int CODE_MANAGED_FRIEND_CHANGED = 10003;
        public static final int CODE_MANAGED_FRIEND_LINKED_BY_QR = 10005;

        @NotNull
        public static final ResultsCodes INSTANCE = new ResultsCodes();

        private ResultsCodes() {
        }
    }

    private ResultsForActivityResult() {
    }
}
