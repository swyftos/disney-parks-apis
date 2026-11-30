package com.disney.wdpro.park.fragments.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyFavoriteUnavailableSavedItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00014BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020!J\u001a\u0010)\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020'2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020/H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FinderListAdapter;", "context", "Landroid/content/Context;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getContext", "()Landroid/content/Context;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "clickListener", "Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter$OnClickLister;", "deleteText", "", "unavailableSavedItem", "Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;", "setOnClickListener", "", "listener", "setItemInfo", "onCreateViewHolder", "Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "OnClickLister", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFavoriteAdapter extends FinderListAdapter {
    private final ACPUtils acpUtils;
    private final AuthenticationManager authenticationManager;
    private OnClickLister clickListener;
    private final Context context;
    private String deleteText;
    private final FacilityDAO facilityDAO;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityUIManager facilityUIManager;
    private MyFavoriteUnavailableSavedItem unavailableSavedItem;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J*\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteAdapter$OnClickLister;", "", "onDeleteClick", "", "id", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "normalState", "", "onItemClick", "findItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnClickLister {
        void onDeleteClick(String id, int position, boolean normalState);

        void onItemClick(FinderItem findItem, String id, int position, boolean normalState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MyFavoriteAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, ACPUtils acpUtils) {
        super(context, facilityLocationRule, facilityStatusRule, facilityDAO, facilityUIManager, authenticationManager, acpUtils);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.facilityLocationRule = facilityLocationRule;
        this.facilityStatusRule = facilityStatusRule;
        this.facilityDAO = facilityDAO;
        this.facilityUIManager = facilityUIManager;
        this.authenticationManager = authenticationManager;
        this.acpUtils = acpUtils;
        String string = context.getString(R.string.my_favorite_layout_delete);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.deleteText = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$0(MyFavoriteAdapter myFavoriteAdapter, int i, RecyclerView.ViewHolder viewHolder, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (myFavoriteAdapter.getFacilities().get(i).getType() == Facility.FacilityDataType.UNKNONW) {
            OnClickLister onClickLister = myFavoriteAdapter.clickListener;
            if (onClickLister != null) {
                String id = myFavoriteAdapter.getFacilities().get(i).getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                onClickLister.onDeleteClick(id, i, false);
            }
        } else {
            OnClickLister onClickLister2 = myFavoriteAdapter.clickListener;
            if (onClickLister2 != null) {
                String id2 = ((MyFavoriteViewHolder) viewHolder).finderItem.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                onClickLister2.onDeleteClick(id2, i, true);
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$1(MyFavoriteAdapter myFavoriteAdapter, int i, RecyclerView.ViewHolder viewHolder, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (myFavoriteAdapter.getFacilities().get(i).getType() == Facility.FacilityDataType.UNKNONW) {
            OnClickLister onClickLister = myFavoriteAdapter.clickListener;
            if (onClickLister != null) {
                String id = myFavoriteAdapter.getFacilities().get(i).getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                onClickLister.onItemClick(null, id, i, false);
            }
        } else {
            OnClickLister onClickLister2 = myFavoriteAdapter.clickListener;
            if (onClickLister2 != null) {
                FinderItem finderItem = ((MyFavoriteViewHolder) viewHolder).finderItem;
                String id2 = finderItem.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                onClickLister2.onItemClick(finderItem, id2, i, true);
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    public final Context getContext() {
        return this.context;
    }

    public final FacilityDAO getFacilityDAO() {
        return this.facilityDAO;
    }

    public final FacilityLocationRule getFacilityLocationRule() {
        return this.facilityLocationRule;
    }

    public final FacilityStatusRule getFacilityStatusRule() {
        return this.facilityStatusRule;
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, final int position) {
        String unavailableItemTitle;
        String unavailableItemDescription;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        MyFavoriteViewHolder myFavoriteViewHolder = (MyFavoriteViewHolder) viewHolder;
        if (getFacilities().get(position).getType() == Facility.FacilityDataType.UNKNONW) {
            myFavoriteViewHolder.getLayoutMyFavoriteItemExpire().setVisibility(0);
            myFavoriteViewHolder.getLayoutContent().setVisibility(8);
            TextView itemExpireTitleText = myFavoriteViewHolder.getItemExpireTitleText();
            MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem = this.unavailableSavedItem;
            if (myFavoriteUnavailableSavedItem == null) {
                unavailableItemTitle = this.context.getString(R.string.my_favorite_unavailable_title);
            } else {
                unavailableItemTitle = myFavoriteUnavailableSavedItem != null ? myFavoriteUnavailableSavedItem.getUnavailableItemTitle() : null;
            }
            FinderAdapterUtils.setTextOrHide(itemExpireTitleText, unavailableItemTitle);
            TextView itemExpireContentText = myFavoriteViewHolder.getItemExpireContentText();
            MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem2 = this.unavailableSavedItem;
            if (myFavoriteUnavailableSavedItem2 == null) {
                unavailableItemDescription = this.context.getString(R.string.my_favorite_unavailable_content);
            } else {
                unavailableItemDescription = myFavoriteUnavailableSavedItem2 != null ? myFavoriteUnavailableSavedItem2.getUnavailableItemDescription() : null;
            }
            FinderAdapterUtils.setTextOrHide(itemExpireContentText, unavailableItemDescription);
            RequestManager requestManagerWith = Glide.with(this.context);
            MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem3 = this.unavailableSavedItem;
            Intrinsics.checkNotNull(requestManagerWith.load(myFavoriteUnavailableSavedItem3 != null ? myFavoriteUnavailableSavedItem3.getUnavailableItemIcon() : null).apply((BaseRequestOptions<?>) RequestOptions.bitmapTransform(new CircleCrop())).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(R.drawable.my_favorite_default_avatar)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(R.drawable.my_favorite_default_avatar)).into(myFavoriteViewHolder.getItemExpireImageView()));
        } else {
            myFavoriteViewHolder.getLayoutMyFavoriteItemExpire().setVisibility(8);
            myFavoriteViewHolder.getLayoutContent().setVisibility(0);
            super.onBindViewHolder(viewHolder, position);
        }
        myFavoriteViewHolder.getLayoutDelete().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFavoriteAdapter.onBindViewHolder$lambda$0(this.f$0, position, viewHolder, view);
            }
        });
        myFavoriteViewHolder.getLayoutMyFavoriteItem().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.adapter.MyFavoriteAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyFavoriteAdapter.onBindViewHolder$lambda$1(this.f$0, position, viewHolder, view);
            }
        });
        myFavoriteViewHolder.getItemDeleteText().setText(this.deleteText);
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public MyFavoriteViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cell_my_favorite_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MyFavoriteViewHolder(viewInflate);
    }

    public final void setItemInfo(String deleteText, MyFavoriteUnavailableSavedItem unavailableSavedItem) {
        if (deleteText != null && deleteText.length() != 0) {
            this.deleteText = deleteText;
        }
        this.unavailableSavedItem = unavailableSavedItem;
    }

    public final void setOnClickListener(OnClickLister listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListener = listener;
    }
}
