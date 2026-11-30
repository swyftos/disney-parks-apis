package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.NoLayoutInteractionFragment;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AcceptInvitationInformationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/NoLayoutInteractionFragment;", "<init>", "()V", "onResume", "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AcceptInvitationInformationFragment extends NoLayoutInteractionFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AcceptInvitationInformationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AcceptInvitationInformationFragment;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AcceptInvitationInformationFragment newInstance() {
            AcceptInvitationInformationFragment acceptInvitationInformationFragment = new AcceptInvitationInformationFragment();
            acceptInvitationInformationFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(NoLayoutInteractionFragment.LAYOUT_RESOURCE_KEY, Integer.valueOf(R.layout.fragment_accept_invitation_legal_description)), TuplesKt.to(NoLayoutInteractionFragment.SCREEN_TITLE_KEY, Integer.valueOf(R.array.fnf_accept_invitation_screen_title)), TuplesKt.to(NoLayoutInteractionFragment.SCREEN_CONTENT_DESCRIPTION, Integer.valueOf(R.array.fnf_accept_invitation_screen_title))}));
            return acceptInvitationInformationFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final AcceptInvitationInformationFragment newInstance() {
        return INSTANCE.newInstance();
    }

    public void onResume() {
        super.onResume();
        requireView().requestFocus();
    }
}
