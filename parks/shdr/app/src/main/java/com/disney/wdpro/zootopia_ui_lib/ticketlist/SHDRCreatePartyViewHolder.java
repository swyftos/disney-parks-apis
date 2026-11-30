package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.guestphotolib.utils.RemoteConfigUtil;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaTicketListItemModel;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00172\u00020\u0001:\u0005\u0013\u0014\u0015\u0016\u0017B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u0006\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012\u0082\u0001\u0004\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "Landroidx/appcompat/widget/AppCompatImageView;", "id", "", "isTicket", "", "imgUrl", "setShowOrHideGuestPhoto", "photo", "Lcom/google/android/material/textview/MaterialTextView;", "LinkTicket", "Normal", "NotInPark", "NoData", "Companion", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$LinkTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$NoData;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$Normal;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$NotInPark;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRCreatePartyViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "viewType", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/CreatePartyViewTypeWrapper;", "parent", "Landroid/view/ViewGroup;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CreatePartyViewTypeWrapper.values().length];
                try {
                    iArr[CreatePartyViewTypeWrapper.LinkTicket.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CreatePartyViewTypeWrapper.Normal.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CreatePartyViewTypeWrapper.NotInPark.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CreatePartyViewTypeWrapper.NoData.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SHDRCreatePartyViewHolder from(CreatePartyViewTypeWrapper viewType, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            int i = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
            if (i == 1) {
                View viewInflate = layoutInflaterFrom.inflate(R.layout.zootopia_item_ticketlist_bind_ticket, parent, false);
                Intrinsics.checkNotNull(viewInflate);
                return new LinkTicket(viewInflate);
            }
            if (i == 2) {
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.zootopia_item_ticketlist_normal, parent, false);
                Intrinsics.checkNotNull(viewInflate2);
                return new Normal(viewInflate2);
            }
            if (i == 3) {
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.zootopia_item_ticketlist_not_in_park, parent, false);
                Intrinsics.checkNotNull(viewInflate3);
                return new NotInPark(viewInflate3);
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            View viewInflate4 = layoutInflaterFrom.inflate(R.layout.zootopia_item_ticketlist_no_data, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new NoData(viewInflate4);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$LinkTicket;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "linkTicket", "Landroidx/appcompat/widget/LinearLayoutCompat;", "linkTicketText", "Lcom/google/android/material/textview/MaterialTextView;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LinkTicket extends SHDRCreatePartyViewHolder {
        private final LinearLayoutCompat linkTicket;
        private final MaterialTextView linkTicketText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkTicket(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.linkTicket);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.linkTicket = (LinearLayoutCompat) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.bindTicketText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.linkTicketText = (MaterialTextView) viewFindViewById2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(ZootopiaTicketListItemModel zootopiaTicketListItemModel, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((ZootopiaTicketListItemModel.BindTicket) zootopiaTicketListItemModel).getOnClickLinkTicket().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder
        public void bind(final ZootopiaTicketListItemModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof ZootopiaTicketListItemModel.BindTicket)) {
                throw new IllegalArgumentException("LinkTicket ViewHolder must bind LinkTicket SHDRCreatePartyItem");
            }
            this.linkTicketText.setText(((ZootopiaTicketListItemModel.BindTicket) item).getLinkTicketText());
            this.linkTicket.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder$LinkTicket$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.LinkTicket.bind$lambda$1(item, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$NoData;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "ivEmptyIcon", "Landroidx/appcompat/widget/AppCompatImageView;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoData extends SHDRCreatePartyViewHolder {
        private AppCompatImageView ivEmptyIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoData(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = root.findViewById(R.id.ivEmptyIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivEmptyIcon = (AppCompatImageView) viewFindViewById;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder
        public void bind(ZootopiaTicketListItemModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            AppCompatImageView appCompatImageView = this.ivEmptyIcon;
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context context = this.ivEmptyIcon.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int screenRealWidth = densityUtils.getScreenRealWidth(context);
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = screenRealWidth;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (screenRealWidth * 1.016f);
            appCompatImageView.setLayoutParams(layoutParams2);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$Normal;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "background", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "selectIcon", "unselectOrDisableIcon", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "reverseBackgroundAndCheckBox", "isSelected", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Normal extends SHDRCreatePartyViewHolder {
        private final ConstraintLayout background;
        private final AppCompatImageView cardImage;
        private final MaterialTextView name;
        private final MaterialTextView photo;
        private final AppCompatImageView selectIcon;
        private final MaterialTextView ticketOrPassName;
        private final View unselectOrDisableIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Normal(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.background);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.background = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.cardImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.cardImage = (AppCompatImageView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.selectIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.selectIcon = (AppCompatImageView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.unselectOrDisableIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.unselectOrDisableIcon = viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.name = (MaterialTextView) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.ticketOrPassName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.ticketOrPassName = (MaterialTextView) viewFindViewById6;
            View viewFindViewById7 = this.itemView.findViewById(R.id.photo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.photo = (MaterialTextView) viewFindViewById7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(ZootopiaTicketListItemModel zootopiaTicketListItemModel, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((ZootopiaTicketListItemModel.Normal) zootopiaTicketListItemModel).getOnClickItem().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$2(ZootopiaTicketListItemModel zootopiaTicketListItemModel, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((ZootopiaTicketListItemModel.Normal) zootopiaTicketListItemModel).getOnClickShowPhoto().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void reverseBackgroundAndCheckBox(boolean isSelected) {
            if (isSelected) {
                this.background.setBackgroundResource(R.drawable.zootopia_item_bg_selected_for_ticket_list);
                this.selectIcon.setVisibility(0);
                this.unselectOrDisableIcon.setVisibility(4);
            } else {
                this.background.setBackgroundResource(R.drawable.zootopia_item_bg_unselected_for_ticket_list);
                this.selectIcon.setVisibility(4);
                this.unselectOrDisableIcon.setVisibility(0);
            }
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder
        public void bind(final ZootopiaTicketListItemModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof ZootopiaTicketListItemModel.Normal)) {
                throw new IllegalArgumentException("Normal ViewHolder must bind Normal SHDRCreatePartyItem");
            }
            ZootopiaTicketListItemModel.Normal normal = (ZootopiaTicketListItemModel.Normal) item;
            bind(this.cardImage, normal.getId(), normal.isTicket(), normal.getImgUrl());
            this.name.setText(normal.getName());
            this.ticketOrPassName.setText(normal.getTicketOrPassName());
            if (normal.getEnable()) {
                reverseBackgroundAndCheckBox(normal.isSelected());
                this.unselectOrDisableIcon.setBackgroundResource(R.drawable.zootopia_checkbox_normal_style_for_ticket_item);
                this.background.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder$Normal$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SHDRCreatePartyViewHolder.Normal.bind$lambda$1(item, view);
                    }
                });
            } else {
                this.unselectOrDisableIcon.setVisibility(0);
                this.unselectOrDisableIcon.setBackgroundResource(R.drawable.zootopia_checkbox_not_click_style_for_ticket_item);
                this.background.setClickable(false);
            }
            this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder$Normal$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.Normal.bind$lambda$2(item, view);
                }
            });
            setShowOrHideGuestPhoto(this.photo);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\n \u000e*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder$NotInPark;", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", "notInParkText", "errorHint", "kotlin.jvm.PlatformType", "Lcom/google/android/material/textview/MaterialTextView;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaTicketListItemModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotInPark extends SHDRCreatePartyViewHolder {
        private final AppCompatImageView cardImage;
        private final MaterialTextView errorHint;
        private final MaterialTextView name;
        private final MaterialTextView notInParkText;
        private final MaterialTextView photo;
        private final MaterialTextView ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotInPark(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.cardImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardImage = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.name = (MaterialTextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.ticketOrPassName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ticketOrPassName = (MaterialTextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.photo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.photo = (MaterialTextView) viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.notInParkText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.notInParkText = (MaterialTextView) viewFindViewById5;
            this.errorHint = (MaterialTextView) this.itemView.findViewById(R.id.errorHint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(ZootopiaTicketListItemModel zootopiaTicketListItemModel, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((ZootopiaTicketListItemModel.NotInPark) zootopiaTicketListItemModel).getOnClickShowPhoto().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder
        public void bind(final ZootopiaTicketListItemModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof ZootopiaTicketListItemModel.NotInPark)) {
                throw new IllegalArgumentException("NotInPark ViewHolder must bind NotInPark SHDRCreatePartyItem");
            }
            ZootopiaTicketListItemModel.NotInPark notInPark = (ZootopiaTicketListItemModel.NotInPark) item;
            bind(this.cardImage, notInPark.getId(), notInPark.isTicket(), notInPark.getImgUrl());
            this.name.setText(notInPark.getName());
            this.ticketOrPassName.setText(notInPark.getTicketOrPassName());
            this.notInParkText.setText(notInPark.getTag());
            if (notInPark.getHint().length() == 0) {
                this.errorHint.setVisibility(8);
            } else {
                this.errorHint.setText(notInPark.getHint());
                this.errorHint.setVisibility(0);
            }
            this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.SHDRCreatePartyViewHolder$NotInPark$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.NotInPark.bind$lambda$1(item, view);
                }
            });
            setShowOrHideGuestPhoto(this.photo);
        }
    }

    private SHDRCreatePartyViewHolder(View view) {
        super(view);
    }

    public /* synthetic */ SHDRCreatePartyViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    public final void bind(AppCompatImageView appCompatImageView, String id, boolean z, String str) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(appCompatImageView.getTag(), id)) {
            return;
        }
        if (z) {
            Glide.with(this.itemView.getContext()).load(Integer.valueOf(R.mipmap.zootopia_placeholder_ticket_card)).into(appCompatImageView);
        } else {
            RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.mipmap.zootopia_placeholder_ap_card);
            Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
            Glide.with(this.itemView.getContext()).load(str).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(appCompatImageView);
        }
        appCompatImageView.setTag(id);
    }

    public abstract void bind(ZootopiaTicketListItemModel item);

    public final void setShowOrHideGuestPhoto(MaterialTextView photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        photo.setVisibility(RemoteConfigUtil.getEnableGuestPhoto(this.itemView.getContext()) ? 0 : 8);
    }
}
