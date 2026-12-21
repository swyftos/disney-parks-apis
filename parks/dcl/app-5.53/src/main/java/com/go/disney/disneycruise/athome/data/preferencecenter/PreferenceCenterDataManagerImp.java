package com.go.disney.disneycruise.athome.data.preferencecenter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonDescriptionViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLoaderViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.ToggleViewRM;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferenceCenterDataManagerImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/athome/data/preferencecenter/PreferenceCenterDataManagerImp;", "Lcom/go/disney/disneycruise/athome/data/preferencecenter/PreferenceCenterDataManager;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "buildListOfRecyclerModels", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PreferenceCenterDataManagerImp implements PreferenceCenterDataManager {
    public static final int $stable = 8;
    private final ResourceProvider resourceProvider;

    @Inject
    public PreferenceCenterDataManagerImp(ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.resourceProvider = resourceProvider;
    }

    @Override // com.go.disney.disneycruise.athome.data.preferencecenter.PreferenceCenterDataManager
    public List<RecyclerViewType> buildListOfRecyclerModels() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonLottieViewRM(ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_header_file, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_header_content_description, null, 2, null), false, null, 0, null, 56, null));
        arrayList.add(new ListItemDividerRM(true, null, null, null, null, 30, null));
        arrayList.add(new CommonTitleViewRM(ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_title_text, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_title_text, null, 2, null) + ", " + ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_title_content_description, null, 2, null), null, null, null, null, null, null, null, null, 1020, null));
        arrayList.add(new CommonDescriptionViewRM(ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_description_text, null, 2, null), null, null, null, null, 30, null));
        arrayList.add(new ListItemDividerRM(false, null, null, null, null, 31, null));
        arrayList.add(new ToggleViewRM(ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_toggle_text, null, 2, null), false, true, ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_toggle_text_subscribed, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R.string.at_home_pref_center_toggle_text_unsubscribed, null, 2, null), false));
        arrayList.add(new CommonLoaderViewRM(ResourceProvider.getString$default(this.resourceProvider, R.string.profile_loader_spinner_loading, null, 2, null)));
        return arrayList;
    }
}
