package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.ResortTravelPartyItemBinding;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.utils.DelegateAdapterUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import com.disney.wdpro.support.widget.CircleImageView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001!B#\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter$PartyMemberViewHolder;", "Landroid/content/Context;", "context", "", "roomNumber", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "resortAccessibilityUtils", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter$PartyMemberViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter$PartyMemberViewHolder;I)V", "getItemCount", "()I", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "mPartyMembers", "setTravelPartyMembers", "(Ljava/util/List;)V", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "Ljava/util/List;", "PartyMemberViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TravelPartyAdapter extends RecyclerView.h<PartyMemberViewHolder> {

    @NotNull
    private final Context context;

    @Nullable
    private List<TravelPartyMember> mPartyMembers;

    @NotNull
    private final ResortAccessibilityUtils resortAccessibilityUtils;

    @Nullable
    private final String roomNumber;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter$PartyMemberViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartyAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyItemBinding;)V", "Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyItemBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/databinding/ResortTravelPartyItemBinding;", "Landroidx/appcompat/widget/AppCompatTextView;", "mTravelPartyMemberName", "Landroidx/appcompat/widget/AppCompatTextView;", "getMTravelPartyMemberName", "()Landroidx/appcompat/widget/AppCompatTextView;", "setMTravelPartyMemberName", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "Landroid/widget/ImageView;", "mTravelPartyMemberAvatar", "Landroid/widget/ImageView;", "getMTravelPartyMemberAvatar", "()Landroid/widget/ImageView;", "setMTravelPartyMemberAvatar", "(Landroid/widget/ImageView;)V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PartyMemberViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ResortTravelPartyItemBinding binding;

        @NotNull
        private ImageView mTravelPartyMemberAvatar;

        @NotNull
        private AppCompatTextView mTravelPartyMemberName;
        final /* synthetic */ TravelPartyAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyMemberViewHolder(@NotNull TravelPartyAdapter travelPartyAdapter, ResortTravelPartyItemBinding resortTravelPartyItemBinding) {
            super(resortTravelPartyItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortTravelPartyItemBinding, "binding");
            this.this$0 = travelPartyAdapter;
            this.binding = resortTravelPartyItemBinding;
            AppCompatTextView appCompatTextView = resortTravelPartyItemBinding.travelPartyMemberName;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "travelPartyMemberName");
            this.mTravelPartyMemberName = appCompatTextView;
            CircleImageView circleImageView = resortTravelPartyItemBinding.travelPartyMemberAvatar;
            Intrinsics.checkNotNullExpressionValue(circleImageView, "travelPartyMemberAvatar");
            this.mTravelPartyMemberAvatar = circleImageView;
        }

        @NotNull
        public final ResortTravelPartyItemBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final ImageView getMTravelPartyMemberAvatar() {
            return this.mTravelPartyMemberAvatar;
        }

        @NotNull
        public final AppCompatTextView getMTravelPartyMemberName() {
            return this.mTravelPartyMemberName;
        }

        public final void setMTravelPartyMemberAvatar(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.mTravelPartyMemberAvatar = imageView;
        }

        public final void setMTravelPartyMemberName(@NotNull AppCompatTextView appCompatTextView) {
            Intrinsics.checkNotNullParameter(appCompatTextView, "<set-?>");
            this.mTravelPartyMemberName = appCompatTextView;
        }
    }

    @Inject
    public TravelPartyAdapter(@NotNull Context context, @Nullable String str, @NotNull ResortAccessibilityUtils resortAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAccessibilityUtils, "resortAccessibilityUtils");
        this.context = context;
        this.roomNumber = str;
        this.resortAccessibilityUtils = resortAccessibilityUtils;
    }

    public int getItemCount() {
        List<TravelPartyMember> list = this.mPartyMembers;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setTravelPartyMembers(@NotNull List<TravelPartyMember> mPartyMembers) {
        Intrinsics.checkNotNullParameter(mPartyMembers, "mPartyMembers");
        this.mPartyMembers = mPartyMembers;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull PartyMemberViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<TravelPartyMember> list = this.mPartyMembers;
        TravelPartyMember travelPartyMember = list != null ? list.get(position) : null;
        holder.getMTravelPartyMemberName().setContentDescription(this.resortAccessibilityUtils.getTravelPartyMemberNameContentDescription(this.roomNumber, position));
        String strAsEServicesGlueTextFormatted = GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_member_name), new Object[]{travelPartyMember != null ? travelPartyMember.getFirstName() : null, travelPartyMember != null ? travelPartyMember.getLastName() : null});
        if (travelPartyMember != null && travelPartyMember.getIsCurrentUser()) {
            strAsEServicesGlueTextFormatted = GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.travel_party_name_owner_format), new Object[]{strAsEServicesGlueTextFormatted});
        }
        DelegateAdapterUtils.Companion companion = DelegateAdapterUtils.INSTANCE;
        companion.setTextViewContent(holder.getMTravelPartyMemberName(), strAsEServicesGlueTextFormatted);
        companion.setImageViewImageResourceWithPicasso(holder.getMTravelPartyMemberAvatar(), travelPartyMember != null ? travelPartyMember.getImageAvatar() : null);
    }

    @NotNull
    public PartyMemberViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortTravelPartyItemBinding resortTravelPartyItemBindingInflate = ResortTravelPartyItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortTravelPartyItemBindingInflate, "inflate(...)");
        return new PartyMemberViewHolder(this, resortTravelPartyItemBindingInflate);
    }
}
