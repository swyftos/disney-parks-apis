package com.disney.wdpro.profile_ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.profile_ui.model.adapter_items.AvatarRowItem;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J*\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "profileLandingRowItems", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "onAvatarRowClickListener", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "onTextRowClickListener", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;)V", "avatarRowItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "setAvatarRow", "", "fullName", "", "avatarURL", "updateAvatarRow", "fullNameContentDescription", "avatarName", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileLandingMainAdapter extends ProfileRecyclerViewAdapter {
    private static final int FIRST_POSITION = 0;
    private static final int VIEWS_TYPES_COUNT = 2;

    @NotNull
    private final AvatarRowItem avatarRowItem;

    public ProfileLandingMainAdapter(@NotNull List<ProfileLandingRowItem> list, @NotNull ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener onProfileAvatarRowClickListener, @NotNull TitleAndIconDelegateAdapter.OnProfileLandingTextRowClickListener onProfileLandingTextRowClickListener) {
        Intrinsics.checkNotNullParameter(list, "profileLandingRowItems");
        Intrinsics.checkNotNullParameter(onProfileAvatarRowClickListener, "onAvatarRowClickListener");
        Intrinsics.checkNotNullParameter(onProfileLandingTextRowClickListener, "onTextRowClickListener");
        this.avatarRowItem = new AvatarRowItem(null, null, 3, null);
        m1 m1Var = new m1(2);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(2, new ProfileAvatarRowDelegateAdapter(onProfileAvatarRowClickListener));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(3, new TitleAndIconDelegateAdapter(onProfileLandingTextRowClickListener));
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    public final void setAvatarRow(@NotNull String fullName, @Nullable String avatarURL) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        this.avatarRowItem.setUserFullName(fullName);
        this.avatarRowItem.setAvatarURL(avatarURL);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(0, this.avatarRowItem);
    }

    public final void updateAvatarRow(@NotNull String fullName, @NotNull String fullNameContentDescription, @Nullable String avatarURL, @Nullable String avatarName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(fullNameContentDescription, "fullNameContentDescription");
        this.avatarRowItem.setUserFullName(fullName);
        this.avatarRowItem.setUserFullNameContentDescription(fullNameContentDescription);
        this.avatarRowItem.setAvatarURL(avatarURL);
        this.avatarRowItem.setAvatarName(avatarName);
        notifyItemChanged(0);
    }
}
