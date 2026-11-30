package com.disney.wdpro.myplanrevamp.di;

import com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity;
import com.disney.wdpro.myplanrevamp.activities.AllPlanActivity;
import com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity;
import com.disney.wdpro.myplanrevamp.activities.HistoryPlanDetailActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCancelDSPActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanEntryPassActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanMapListActivity;
import com.disney.wdpro.myplanrevamp.activities.TemplateDetailActivity;
import com.disney.wdpro.myplanrevamp.activities.TemplateListActivity;
import com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment;
import com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCancelDSPFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanEntryPassFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanListFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanMapFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment;
import com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001cH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001dH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020 H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020!H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\"H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020#H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020$H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020%H&¨\u0006&"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/di/MyPlanRevampUIComponent;", "", "inject", "", "myPlanRevampFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment;", "myPlanCalenderFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCalenderFragment;", "myPlanEntryPassFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanEntryPassFragment;", "myPlanListFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanListFragment;", "myPlanMapFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanMapFragment;", "addMyPlanListFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment;", "setReminderFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSetReminderFragment;", "myPlanCancelDSPFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCancelDSPFragment;", "editPlanNameDialogFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/EditPlanNameDialogFragment;", "templateFilterFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/TemplateFilterFragment;", "fragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSearchFragment;", ActionFloatingViewItem.a, "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanMapListActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanEntryPassActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/AddMyPlanListActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanDetailActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCancelDSPActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/EditPlanInfoActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/TemplateListActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/TemplateDetailActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/AllPlanActivity;", "Lcom/disney/wdpro/myplanrevamp/activities/HistoryPlanDetailActivity;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanRevampUIComponent {
    void inject(AddMyPlanListActivity activity);

    void inject(AllPlanActivity activity);

    void inject(EditPlanInfoActivity activity);

    void inject(HistoryPlanDetailActivity activity);

    void inject(MyPlanCalenderActivity activity);

    void inject(MyPlanCancelDSPActivity activity);

    void inject(MyPlanDetailActivity activity);

    void inject(MyPlanEntryPassActivity activity);

    void inject(MyPlanMapListActivity activity);

    void inject(TemplateDetailActivity activity);

    void inject(TemplateListActivity activity);

    void inject(AddMyPlanListFragment addMyPlanListFragment);

    void inject(EditPlanNameDialogFragment editPlanNameDialogFragment);

    void inject(MyPlanCalenderFragment myPlanCalenderFragment);

    void inject(MyPlanCancelDSPFragment myPlanCancelDSPFragment);

    void inject(MyPlanEntryPassFragment myPlanEntryPassFragment);

    void inject(MyPlanListFragment myPlanListFragment);

    void inject(MyPlanMapFragment myPlanMapFragment);

    void inject(MyPlanRevampFragment myPlanRevampFragment);

    void inject(MyPlanSearchFragment fragment);

    void inject(MyPlanSetReminderFragment setReminderFragment);

    void inject(TemplateFilterFragment templateFilterFragment);
}
