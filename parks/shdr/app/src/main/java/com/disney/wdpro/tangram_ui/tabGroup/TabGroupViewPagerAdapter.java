package com.disney.wdpro.tangram_ui.tabGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupViewPagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "<init>", "(Lcom/disney/wdpro/tangram/core/service/ServiceManager;Landroidx/fragment/app/FragmentActivity;)V", "fragment", "Landroidx/fragment/app/Fragment;", "(Lcom/disney/wdpro/tangram/core/service/ServiceManager;Landroidx/fragment/app/Fragment;)V", "tabGroupModelList", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "createFragment", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "getItemCount", "setModels", "", "models", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabGroupViewPagerAdapter extends FragmentStateAdapter {
    private ServiceManager serviceManager;
    private List<BaseData> tabGroupModelList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupViewPagerAdapter(ServiceManager serviceManager, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.serviceManager = serviceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupViewPagerAdapter(ServiceManager serviceManager, FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.serviceManager = serviceManager;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        BaseData baseData;
        TabGroupCTAFragment.Companion companion = TabGroupCTAFragment.INSTANCE;
        ServiceManager serviceManager = this.serviceManager;
        List<BaseData> list = this.tabGroupModelList;
        return companion.newInstance(serviceManager, (list == null || (baseData = list.get(position)) == null) ? null : baseData.getSubItems());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseData> list = this.tabGroupModelList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setModels(List<BaseData> models) {
        this.tabGroupModelList = models;
        notifyDataSetChanged();
    }
}
