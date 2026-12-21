package com.disney.wdpro.profile_ui.adapters;

import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.model.adapter_items.AvatarRowItem;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileLandingMainAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ*\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "profileLandingRowItems", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "onAvatarRowClickListener", "Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;", "onTextRowClickListener", "Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/adapters/ProfileAvatarRowDelegateAdapter$OnProfileAvatarRowClickListener;Lcom/disney/wdpro/profile_ui/adapters/TitleAndIconDelegateAdapter$OnProfileLandingTextRowClickListener;)V", "avatarRowItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "setAvatarRow", "", "fullName", "", "avatarURL", "updateAvatarRow", "fullNameContentDescription", "avatarName", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileLandingMainAdapter extends ProfileRecyclerViewAdapter {
    private final AvatarRowItem avatarRowItem;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public ProfileLandingMainAdapter(List<ProfileLandingRowItem> list, ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener onProfileAvatarRowClickListener, TitleAndIconDelegateAdapter.OnProfileLandingTextRowClickListener onProfileLandingTextRowClickListener) {
        Intrinsics.checkNotNullParameter(list, "profileLandingRowItems");
        Intrinsics.checkNotNullParameter(onProfileAvatarRowClickListener, "onAvatarRowClickListener");
        Intrinsics.checkNotNullParameter(onProfileLandingTextRowClickListener, "onTextRowClickListener");
        this.avatarRowItem = new AvatarRowItem(null, null, 3, null);
        SparseArrayCompat<DelegateAdapter> sparseArrayCompat = new SparseArrayCompat<>(2);
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(2, new ProfileAvatarRowDelegateAdapter(onProfileAvatarRowClickListener));
        this.delegateAdapters.put(3, new TitleAndIconDelegateAdapter(onProfileLandingTextRowClickListener));
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setAvatarRow(String fullName, String avatarURL) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        this.avatarRowItem.setUserFullName(fullName);
        this.avatarRowItem.setAvatarURL(avatarURL);
        this.items.add(0, this.avatarRowItem);
    }

    public final void updateAvatarRow(String fullName, String fullNameContentDescription, String avatarURL, String avatarName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(fullNameContentDescription, "fullNameContentDescription");
        this.avatarRowItem.setUserFullName(fullName);
        this.avatarRowItem.setUserFullNameContentDescription(fullNameContentDescription);
        this.avatarRowItem.setAvatarURL(avatarURL);
        this.avatarRowItem.setAvatarName(avatarName);
        notifyItemChanged(0);
    }
}
