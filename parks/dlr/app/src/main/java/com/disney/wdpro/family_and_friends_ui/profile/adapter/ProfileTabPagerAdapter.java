package com.disney.wdpro.family_and_friends_ui.profile.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i0;
import com.disney.wdpro.family_and_friends_ui.profile.adapter.model.TabPageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/profile/adapter/ProfileTabPagerAdapter;", "Landroidx/fragment/app/i0;", "Landroidx/fragment/app/FragmentManager;", "fm", "", "Lcom/disney/wdpro/family_and_friends_ui/profile/adapter/model/TabPageItem;", "tabItems", "<init>", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "", "pagePosition", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", "position", "", "getPageTitle", "(I)Ljava/lang/String;", "Ljava/util/List;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileTabPagerAdapter extends i0 {

    @NotNull
    private final List<TabPageItem> tabItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTabPagerAdapter(@NotNull FragmentManager fragmentManager, @NotNull List<TabPageItem> list) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fm");
        Intrinsics.checkNotNullParameter(list, "tabItems");
        this.tabItems = list;
    }

    public int getCount() {
        return this.tabItems.size();
    }

    @NotNull
    public Fragment getItem(int pagePosition) {
        return this.tabItems.get(pagePosition).getFragment();
    }

    @NotNull
    public String getPageTitle(int position) {
        return this.tabItems.get(position).getTabPageName();
    }
}
