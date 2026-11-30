package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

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
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u0006\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "Landroidx/appcompat/widget/AppCompatImageView;", "id", "", "isTicket", "", "imgUrl", "LinkTicket", "Normal", "NotInPark", "NextSelection", "NoData", "Companion", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NoData;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NotInPark;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SHDRCreatePartyViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "viewType", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/CreatePartyViewTypeWrapper;", "parent", "Landroid/view/ViewGroup;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
                    iArr[CreatePartyViewTypeWrapper.NextSelection.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CreatePartyViewTypeWrapper.NoData.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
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
                View viewInflate = layoutInflaterFrom.inflate(R.layout.shdr_create_party_link_ticket_item, parent, false);
                Intrinsics.checkNotNull(viewInflate);
                return new LinkTicket(viewInflate);
            }
            if (i == 2) {
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.shdr_create_party_nomal_card_item, parent, false);
                Intrinsics.checkNotNull(viewInflate2);
                return new Normal(viewInflate2);
            }
            if (i == 3) {
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.shdr_create_party_not_in_park_card_item, parent, false);
                Intrinsics.checkNotNull(viewInflate3);
                return new NotInPark(viewInflate3);
            }
            if (i == 4) {
                View viewInflate4 = layoutInflaterFrom.inflate(R.layout.shdr_create_party_next_selection_card_item, parent, false);
                Intrinsics.checkNotNull(viewInflate4);
                return new NextSelection(viewInflate4);
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            View viewInflate5 = layoutInflaterFrom.inflate(R.layout.shdr_create_party_no_data_item, parent, false);
            Intrinsics.checkNotNull(viewInflate5);
            return new NoData(viewInflate5);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$LinkTicket;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "linkTicket", "Landroidx/appcompat/widget/LinearLayoutCompat;", "linkTicketText", "Lcom/google/android/material/textview/MaterialTextView;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            View viewFindViewById2 = this.itemView.findViewById(R.id.linkTicketText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.linkTicketText = (MaterialTextView) viewFindViewById2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.LinkTicket) sHDRCreatePartyItem).getOnClickLinkTicket().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder
        public void bind(final SHDRCreatePartyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRCreatePartyItem.LinkTicket)) {
                throw new IllegalArgumentException("LinkTicket ViewHolder must bind LinkTicket SHDRCreatePartyItem");
            }
            this.linkTicketText.setText(((SHDRCreatePartyItem.LinkTicket) item).getLinkTicketText());
            this.linkTicket.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$LinkTicket$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.LinkTicket.bind$lambda$1(item, view);
                }
            });
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NextSelection;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", "nextSelectionLimitText", "nextSelectionLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "nextSelectionTime", "nextSelectionText", "nextSelectionNoticeText", "editNameIv", "dateTv", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NextSelection extends SHDRCreatePartyViewHolder {
        private final AppCompatImageView cardImage;
        private final MaterialTextView dateTv;
        private final AppCompatImageView editNameIv;
        private final MaterialTextView name;
        private final LinearLayoutCompat nextSelectionLayout;
        private final MaterialTextView nextSelectionLimitText;
        private final MaterialTextView nextSelectionNoticeText;
        private final MaterialTextView nextSelectionText;
        private final MaterialTextView nextSelectionTime;
        private final MaterialTextView photo;
        private final MaterialTextView ticketOrPassName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextSelection(View root) {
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
            View viewFindViewById5 = this.itemView.findViewById(R.id.nextSelectionLimitText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.nextSelectionLimitText = (MaterialTextView) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.nextSelectionLayout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.nextSelectionLayout = (LinearLayoutCompat) viewFindViewById6;
            View viewFindViewById7 = this.itemView.findViewById(R.id.nextSelectionTime);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.nextSelectionTime = (MaterialTextView) viewFindViewById7;
            View viewFindViewById8 = this.itemView.findViewById(R.id.nextSelectionText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.nextSelectionText = (MaterialTextView) viewFindViewById8;
            View viewFindViewById9 = this.itemView.findViewById(R.id.nextSelectionNoticeText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.nextSelectionNoticeText = (MaterialTextView) viewFindViewById9;
            View viewFindViewById10 = this.itemView.findViewById(R.id.editNameIv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.editNameIv = (AppCompatImageView) viewFindViewById10;
            View viewFindViewById11 = this.itemView.findViewById(R.id.dateTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.dateTv = (MaterialTextView) viewFindViewById11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.NextSelection) sHDRCreatePartyItem).getOnClickShowPhoto().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$2(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.NextSelection) sHDRCreatePartyItem).getOnClickEditName().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder
        public void bind(final SHDRCreatePartyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRCreatePartyItem.NextSelection)) {
                throw new IllegalArgumentException("NextSelection ViewHolder must bind NextSelection SHDRCreatePartyItem");
            }
            SHDRCreatePartyItem.NextSelection nextSelection = (SHDRCreatePartyItem.NextSelection) item;
            bind(this.cardImage, nextSelection.getId(), nextSelection.isTicket(), nextSelection.getImgUrl());
            this.name.setText(nextSelection.getName());
            this.ticketOrPassName.setText(nextSelection.getTicketOrPassName());
            this.photo.setVisibility(nextSelection.getEnableViewPhoto() ? 0 : 8);
            this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$NextSelection$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.NextSelection.bind$lambda$1(item, view);
                }
            });
            if (nextSelection.isNextSelectionLimit()) {
                this.nextSelectionLayout.setVisibility(8);
                this.nextSelectionLimitText.setVisibility(0);
                this.nextSelectionLimitText.setText(nextSelection.getNextSelectionText());
            } else {
                this.nextSelectionLayout.setVisibility(0);
                this.nextSelectionLimitText.setVisibility(8);
                this.nextSelectionText.setText(nextSelection.getNextSelectionText());
                this.nextSelectionTime.setText(nextSelection.getNextSelectionTime());
            }
            this.nextSelectionNoticeText.setText(nextSelection.getNextSelectionNoticeText());
            if (nextSelection.isTicket()) {
                this.editNameIv.setVisibility(0);
                this.editNameIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$NextSelection$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SHDRCreatePartyViewHolder.NextSelection.bind$lambda$2(item, view);
                    }
                });
            } else {
                this.editNameIv.setVisibility(4);
            }
            this.dateTv.setText(nextSelection.getDate());
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NoData;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "linkBt", "Lcom/google/android/material/button/MaterialButton;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoData extends SHDRCreatePartyViewHolder {
        private final MaterialButton linkBt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoData(View root) {
            super(root, null);
            Intrinsics.checkNotNullParameter(root, "root");
            View viewFindViewById = this.itemView.findViewById(R.id.linkBt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.linkBt = (MaterialButton) viewFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1(SHDRCreatePartyItem sHDRCreatePartyItem) {
            ((SHDRCreatePartyItem.NoData) sHDRCreatePartyItem).getOnClickLinkTicket().mo3339invoke();
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder
        public void bind(final SHDRCreatePartyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRCreatePartyItem.NoData)) {
                throw new IllegalArgumentException("NextSelection ViewHolder must bind NextSelection SHDRCreatePartyItem");
            }
            this.linkBt.setText(((SHDRCreatePartyItem.NoData) item).getLinkTicketText());
            ViewExtensionKt.setDebouncedOnClickListener$default(this.linkBt, 0L, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$NoData$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRCreatePartyViewHolder.NoData.bind$lambda$1(item);
                }
            }, 1, null);
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$Normal;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "background", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "selectIcon", "unselectOrDisableIcon", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", "editNameIv", "dateTv", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "reverseBackgroundAndCheckBox", "isSelected", "", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Normal extends SHDRCreatePartyViewHolder {
        private final ConstraintLayout background;
        private final AppCompatImageView cardImage;
        private final MaterialTextView dateTv;
        private final AppCompatImageView editNameIv;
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
            View viewFindViewById8 = this.itemView.findViewById(R.id.editNameIv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.editNameIv = (AppCompatImageView) viewFindViewById8;
            View viewFindViewById9 = this.itemView.findViewById(R.id.dateTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dateTv = (MaterialTextView) viewFindViewById9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.Normal) sHDRCreatePartyItem).getOnClickItem().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$2(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.Normal) sHDRCreatePartyItem).getOnClickShowPhoto().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$3(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.Normal) sHDRCreatePartyItem).getOnClickEditName().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void reverseBackgroundAndCheckBox(boolean isSelected) {
            if (isSelected) {
                this.background.setBackgroundResource(R.drawable.dsp_border_blue_bg_blue_round_12);
                this.selectIcon.setVisibility(0);
                this.unselectOrDisableIcon.setVisibility(4);
            } else {
                this.background.setBackgroundResource(R.drawable.dsp_border_gray_bg_white_round_12);
                this.selectIcon.setVisibility(4);
                this.unselectOrDisableIcon.setVisibility(0);
            }
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder
        public void bind(final SHDRCreatePartyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRCreatePartyItem.Normal)) {
                throw new IllegalArgumentException("Normal ViewHolder must bind Normal SHDRCreatePartyItem");
            }
            SHDRCreatePartyItem.Normal normal = (SHDRCreatePartyItem.Normal) item;
            bind(this.cardImage, normal.getId(), normal.isTicket(), normal.getImgUrl());
            this.name.setText(normal.getName());
            this.ticketOrPassName.setText(normal.getTicketOrPassName());
            if (normal.getEnable()) {
                reverseBackgroundAndCheckBox(normal.isSelected());
                this.unselectOrDisableIcon.setBackgroundResource(R.drawable.dsp_border_gray_round_4);
                this.background.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$Normal$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SHDRCreatePartyViewHolder.Normal.bind$lambda$1(item, view);
                    }
                });
            } else {
                this.unselectOrDisableIcon.setVisibility(0);
                this.unselectOrDisableIcon.setBackgroundResource(R.drawable.dsp_bg_gray_round_4);
                this.background.setClickable(false);
            }
            this.photo.setVisibility(normal.getEnableViewPhoto() ? 0 : 8);
            this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$Normal$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.Normal.bind$lambda$2(item, view);
                }
            });
            if (normal.isTicket()) {
                this.editNameIv.setVisibility(0);
                this.editNameIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$Normal$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SHDRCreatePartyViewHolder.Normal.bind$lambda$3(item, view);
                    }
                });
            } else {
                this.editNameIv.setVisibility(4);
            }
            this.dateTv.setText(normal.getDate());
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder$NotInPark;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRCreatePartyViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", "notInParkText", "dateTv", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotInPark extends SHDRCreatePartyViewHolder {
        private final AppCompatImageView cardImage;
        private final MaterialTextView dateTv;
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
            View viewFindViewById6 = this.itemView.findViewById(R.id.dateTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.dateTv = (MaterialTextView) viewFindViewById6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$1(SHDRCreatePartyItem sHDRCreatePartyItem, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ((SHDRCreatePartyItem.NotInPark) sHDRCreatePartyItem).getOnClickShowPhoto().mo3339invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder
        public void bind(final SHDRCreatePartyItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof SHDRCreatePartyItem.NotInPark)) {
                throw new IllegalArgumentException("NotInPark ViewHolder must bind NotInPark SHDRCreatePartyItem");
            }
            SHDRCreatePartyItem.NotInPark notInPark = (SHDRCreatePartyItem.NotInPark) item;
            bind(this.cardImage, notInPark.getId(), notInPark.isTicket(), notInPark.getImgUrl());
            this.name.setText(notInPark.getName());
            this.ticketOrPassName.setText(notInPark.getTicketOrPassName());
            this.notInParkText.setText(notInPark.getNotInParkText());
            this.photo.setVisibility(notInPark.getEnableViewPhoto() ? 0 : 8);
            this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRCreatePartyViewHolder$NotInPark$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHDRCreatePartyViewHolder.NotInPark.bind$lambda$1(item, view);
                }
            });
            this.dateTv.setText(notInPark.getDate());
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
            Glide.with(this.itemView.getContext()).load(Integer.valueOf(R.drawable.dsp_ticket_card)).into(appCompatImageView);
        } else {
            RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.drawable.ap_default);
            Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
            Glide.with(this.itemView.getContext()).load(str).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(appCompatImageView);
        }
        appCompatImageView.setTag(id);
    }

    public abstract void bind(SHDRCreatePartyItem item);
}
