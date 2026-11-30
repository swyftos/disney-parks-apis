package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/GuestInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "cardImage", "Landroidx/appcompat/widget/AppCompatImageView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "ticketOrPassName", "photo", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$GuestInfo;", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuestInfoViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AppCompatImageView cardImage;
    private final MaterialTextView name;
    private final MaterialTextView photo;
    private final MaterialTextView ticketOrPassName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/GuestInfoViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/GuestInfoViewHolder;", "parent", "Landroid/view/ViewGroup;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GuestInfoViewHolder from(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.shdr_review_and_confirm_guest_info, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new GuestInfoViewHolder(viewInflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestInfoViewHolder(View root) {
        super(root);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bind$lambda$0(SHDRReviewAndConfirmItem.GuestInfo guestInfo, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        guestInfo.getOnClickShowPhoto().mo3339invoke();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void bind(final SHDRReviewAndConfirmItem.GuestInfo item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Intrinsics.areEqual(this.cardImage.getTag(), item.getId())) {
            if (item.isTicket()) {
                Glide.with(this.itemView.getContext()).load(Integer.valueOf(R.drawable.dsp_ticket_card)).into(this.cardImage);
            } else {
                RequestOptions requestOptionsPlaceholder = new RequestOptions().placeholder(R.drawable.ap_default);
                Intrinsics.checkNotNullExpressionValue(requestOptionsPlaceholder, "placeholder(...)");
                Glide.with(this.itemView.getContext()).load(item.getImageUrl()).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(this.cardImage);
            }
            this.cardImage.setTag(item.getId());
        }
        MaterialTextView materialTextView = this.name;
        Context context = materialTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        materialTextView.setText(SHDRDSPExtensUtilsKt.getDspDisplayName(context, item.getName(), item.getId()));
        this.ticketOrPassName.setText(item.getTicketOrPassName());
        this.photo.setVisibility(item.getEnableViewPhoto() ? 0 : 8);
        this.photo.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.GuestInfoViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuestInfoViewHolder.bind$lambda$0(item, view);
            }
        });
    }
}
