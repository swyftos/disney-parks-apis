package com.disney.cruise.disneycruise.adapters;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.delegates.EmptyStateDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.MyPlansDateHeaderItemDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.manager.UnfavoritingHandler;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PlanAdapter extends BaseDelegateAdapter implements StickyHeaders {
    private final Context context;
    private RecyclerViewType footNoteViewType;
    private MyPlanRemovedListener myPlanRemovedListener;
    private MyPlansDateHeaderItemDelegate myPlansDateHeaderItemDelegate;
    private RecyclerViewType noDataViewType;
    private PlanDelegate planDelegate;
    private final List<VoyageDay> sections;

    public interface MyPlanRemovedListener {
        void onPlanRemoved(int position, final Plan plan);
    }

    public PlanAdapter(Context context, RemoteConfig remoteConfig) {
        this(context, false, remoteConfig);
    }

    protected PlanAdapter(Context context, boolean dashboardAdapter, RemoteConfig remoteConfig) {
        this.sections = new ArrayList();
        this.footNoteViewType = new RecyclerViewType() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.1
            @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
            public int getViewType() {
                return ViewType.MY_PLANS_FOOT_NOTE.ordinal();
            }
        };
        this.noDataViewType = new RecyclerViewType() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.2
            @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
            public int getViewType() {
                return ViewType.NO_DATA_ITEM.ordinal();
            }
        };
        this.context = context;
        this.planDelegate = new PlanDelegate(PlanDelegate.Type.MY_PLANS, dashboardAdapter, remoteConfig);
        this.myPlansDateHeaderItemDelegate = new MyPlansDateHeaderItemDelegate();
        this.delegateAdapters.put(ViewType.MY_PLANS_ITEM.ordinal(), this.planDelegate);
        this.delegateAdapters.put(ViewType.NO_DATA_ITEM.ordinal(), new EmptyStateDelegate(R$layout.my_plans_no_data_item));
        this.delegateAdapters.put(ViewType.MY_PLANS_DATE_HEADER.ordinal(), this.myPlansDateHeaderItemDelegate);
        this.delegateAdapters.put(ViewType.MY_PLANS_FOOT_NOTE.ordinal(), new EmptyStateDelegate(R$layout.my_plans_footnote_item));
        setOnFavoriteCheckedChangeListener();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setVoyageDays(List<VoyageDay> list) {
        this.items.clear();
        this.sections.clear();
        if (list.isEmpty()) {
            this.items.add((T) this.noDataViewType);
        } else {
            int i = 900000;
            for (VoyageDay voyageDay : list) {
                int i2 = i + 1;
                voyageDay.setViewType(i);
                this.delegateAdapters.put(voyageDay.getViewType(), this.myPlansDateHeaderItemDelegate);
                this.items.add(voyageDay);
                this.sections.add(voyageDay);
                int size = voyageDay.getPlans().size();
                int i3 = 1;
                for (Plan plan : voyageDay.getPlans()) {
                    plan.setDayActivityPosition(i3);
                    plan.setDayActivityCount(size);
                    this.items.add(plan);
                    i3++;
                }
                i = i2;
            }
            this.items.add((T) this.footNoteViewType);
        }
        notifyDataSetChanged();
    }

    public void setOnViewMenuButtonClickListener(PlanDelegate.OnViewMenuButtonClickListener listener) {
        this.planDelegate.setOnViewMenuButtonClickListener(listener);
    }

    public void setOnLearnMoreButtonClickListener(PlanDelegate.OnLearnMoreButtonClickListener listener) {
        this.planDelegate.setOnLearnMoreButtonClickListener(listener);
    }

    private void setOnFavoriteCheckedChangeListener() {
        this.planDelegate.setOnFavoriteCheckedChangeListener(new PlanDelegate.OnFavoriteCheckedChangeListener() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.3
            @Override // com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.OnFavoriteCheckedChangeListener
            public void onFavoriteCheckedChange(Plan plan, int itemPosition) {
                if (AppFlowControlPreferences.getInstance().shouldShowRemovePlanDialog()) {
                    AppFlowControlPreferences.getInstance().setShowRemovePlanDialog(false);
                    PlanAdapter.this.showRemoveDialog(plan, itemPosition);
                } else {
                    PlanAdapter.this.unfavoritePlan(plan, itemPosition);
                }
            }
        });
    }

    public void setOnDestinationButtonClickListener(MyPlansDateHeaderItemDelegate.OnDestinationButtonClickListener destinationListener) {
        this.myPlansDateHeaderItemDelegate.setOnDestinationButtonClickListener(destinationListener);
    }

    public void setBookableAddActivitiesListener(MyPlansDateHeaderItemDelegate.BookableAddActivitiesListener bookableAddActivitiesListener) {
        this.myPlansDateHeaderItemDelegate.setBookableAddActivitiesListener(bookableAddActivitiesListener);
    }

    public void shouldShowBookableAddButton(boolean show) {
        this.myPlansDateHeaderItemDelegate.setShowBookableAddActivity(show);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRemoveDialog(final Plan plan, final int itemPosition) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setTitle(R$string.my_plans_dialog_remove_item_title);
        builder.setMessage(R$string.my_plans_dialog_remove_message);
        builder.setCancelable(false);
        builder.setPositiveButton(R$string.my_plans_dialog_confirmation_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                PlanAdapter.this.unfavoritePlan(plan, itemPosition);
            }
        });
        builder.setNegativeButton(R$string.my_plans_dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                PlanAdapter.this.notifyItemChanged(itemPosition);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unfavoritePlan(final Plan plan, final int position) {
        new UnfavoritingHandler(plan.getScheduleTime().getId()).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.adapters.PlanAdapter.6
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
                if (PlanAdapter.this.myPlanRemovedListener != null) {
                    PlanAdapter.this.myPlanRemovedListener.onPlanRemoved(position, plan);
                }
                if (plan.fulfillBusinessDayRules()) {
                    for (int i = 0; i < ((GenericBaseRecyclerViewAdapter) PlanAdapter.this).items.size(); i++) {
                        if (((GenericBaseRecyclerViewAdapter) PlanAdapter.this).items.get(i) != null && ((RecyclerViewType) ((GenericBaseRecyclerViewAdapter) PlanAdapter.this).items.get(i)).equals(plan)) {
                            PlanAdapter.this.removeItem(i);
                            break;
                        }
                    }
                }
                BaseDelegateAdapter.OnItemRemovedListener onItemRemovedListener = PlanAdapter.this.onItemRemovedListener;
                if (onItemRemovedListener != null) {
                    onItemRemovedListener.onItemRemoved();
                }
            }
        });
    }

    public void setMyPlanRemovedListener(MyPlanRemovedListener myPlanRemovedListener) {
        this.myPlanRemovedListener = myPlanRemovedListener;
    }

    public boolean isStickyHeader(int position) {
        return this.sections.contains(this.items.get(position));
    }
}
