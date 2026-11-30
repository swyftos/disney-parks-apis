package com.disney.wdpro.smed_ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.model.PartyMemberModel;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0016R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/smed_ui/adapter/PartyConfirmAdapter;", "Lcom/disney/wdpro/smed_ui/adapter/BaseAdapter;", "Lcom/disney/wdpro/smed_ui/model/PartyMemberModel;", "ctx", "Landroid/content/Context;", "layoutRes", "", "data", "", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "context", "getContext", "()Landroid/content/Context;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "convert", "", "holder", "Lcom/disney/wdpro/smed_ui/adapter/BaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PartyConfirmAdapter extends BaseAdapter<PartyMemberModel> {
    private final ACPUtils acpUtils;
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartyConfirmAdapter(Context ctx, int i, List<PartyMemberModel> data, ACPUtils acpUtils) {
        super(ctx, i, data);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = ctx;
        this.acpUtils = acpUtils;
    }

    @Override // com.disney.wdpro.smed_ui.adapter.BaseAdapter
    public void convert(BaseHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ImageView imageView = (ImageView) holder.getView(R.id.vidImageView);
        MaterialTextView materialTextView = (MaterialTextView) holder.getView(R.id.vidName);
        PartyMemberModel partyMemberModel = getData().get(position);
        materialTextView.setText(Utils.INSTANCE.getDisplayName(this.context, partyMemberModel.getGuestName(), partyMemberModel.getOriginalVisualId()));
        RequestOptions requestOptionsPlaceholder = partyMemberModel.isAP() ? new RequestOptions().placeholder(com.disney.wdpro.support.R.drawable.opt_pass_default_background) : new RequestOptions().placeholder(com.disney.wdpro.support.R.drawable.pass_ticket_card_background);
        Intrinsics.checkNotNull(requestOptionsPlaceholder);
        Glide.with(this.context).load(partyMemberModel.getImageUrl()).apply((BaseRequestOptions<?>) requestOptionsPlaceholder).into(imageView);
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    public final Context getContext() {
        return this.context;
    }
}
