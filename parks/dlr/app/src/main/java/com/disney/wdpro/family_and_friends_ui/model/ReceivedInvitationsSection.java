package com.disney.wdpro.family_and_friends_ui.model;

import com.disney.wdpro.commons.adapter.g;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\n\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/ReceivedInvitationsSection;", "Lcom/disney/wdpro/family_and_friends_ui/model/Section;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "", "invitationFor", "", "viewType", "textResId", "accessibilityResId", "", "isLoggedUserSection", "showBottomLine", "Lcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;", "Lcom/disney/wdpro/commons/adapter/g;", "sectionUpdateListener", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/lang/String;IIIZZLcom/disney/wdpro/family_and_friends_ui/model/Section$SectionUpdateListener;Ljava/util/Comparator;)V", "Ljava/lang/String;", "getInvitationFor", "()Ljava/lang/String;", "Z", "()Z", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReceivedInvitationsSection extends Section<UIReceivedInvitation> {

    @NotNull
    private final String invitationFor;
    private final boolean isLoggedUserSection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceivedInvitationsSection(@NotNull String str, int i, int i2, int i3, boolean z, boolean z2, @NotNull Section.SectionUpdateListener<g> sectionUpdateListener, @Nullable Comparator<UIReceivedInvitation> comparator) {
        super(i, i2, i3, false, z2, sectionUpdateListener, comparator);
        Intrinsics.checkNotNullParameter(str, "invitationFor");
        Intrinsics.checkNotNullParameter(sectionUpdateListener, "sectionUpdateListener");
        this.invitationFor = str;
        this.isLoggedUserSection = z;
    }

    @NotNull
    public final String getInvitationFor() {
        return this.invitationFor;
    }

    /* JADX INFO: renamed from: isLoggedUserSection, reason: from getter */
    public final boolean getIsLoggedUserSection() {
        return this.isLoggedUserSection;
    }
}
