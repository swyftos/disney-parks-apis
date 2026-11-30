package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.databinding.RowPartyMemberBinding;
import com.disney.wdpro.my_plans_ui.decorator.ViewHolderUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.widget.CircleImageView;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/PartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/my_plans_ui/adapter/PartyMemberAdapter$PartyViewHolder;", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "partyMemberList", "", "", "partyMemberAvatars", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/util/Map;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "guest", "", "position", "getGuestName", "(Lcom/disney/wdpro/service/model/itinerary/Guest;I)Ljava/lang/String;", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/my_plans_ui/adapter/PartyMemberAdapter$PartyViewHolder;", "holder", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/PartyMemberAdapter$PartyViewHolder;I)V", "Landroid/content/Context;", "Ljava/util/List;", "Ljava/util/Map;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;", "binding", "Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;", "PartyViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PartyMemberAdapter extends RecyclerView.h<PartyViewHolder> {

    @Nullable
    private RowPartyMemberBinding binding;

    @NotNull
    private Context context;

    @NotNull
    private MyPlansRepository myPlansRepository;

    @NotNull
    private Map<String, String> partyMemberAvatars;

    @NotNull
    private List<? extends Guest> partyMemberList;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/PartyMemberAdapter$PartyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;", "binding", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;)V", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;", "getBinding", "()Lcom/disney/wdpro/my_plans_ui/databinding/RowPartyMemberBinding;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartyViewHolder extends RecyclerView.g0 {

        @NotNull
        private final RowPartyMemberBinding binding;

        @NotNull
        private final View itemView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyViewHolder(@NotNull View view, @NotNull RowPartyMemberBinding rowPartyMemberBinding) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(rowPartyMemberBinding, "binding");
            this.itemView = view;
            this.binding = rowPartyMemberBinding;
        }

        @NotNull
        public final RowPartyMemberBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final View getItemView() {
            return this.itemView;
        }
    }

    public PartyMemberAdapter(@NotNull Context context, @NotNull List<? extends Guest> list, @NotNull Map<String, String> map, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "partyMemberList");
        Intrinsics.checkNotNullParameter(map, "partyMemberAvatars");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.context = context;
        this.partyMemberList = list;
        this.partyMemberAvatars = map;
        this.myPlansRepository = myPlansRepository;
    }

    private final String getGuestName(Guest guest, int position) {
        String firstName = guest.getFirstName();
        if (firstName == null || firstName.length() == 0) {
            String stringFormatted = this.myPlansRepository.getStringFormatted(this.context.getString(R.string.my_plans_guest), new Object[]{Integer.valueOf(position + 1)});
            Intrinsics.checkNotNull(stringFormatted);
            return stringFormatted;
        }
        String lastName = guest.getLastName();
        if (lastName == null) {
            lastName = "";
        }
        String stringFormatted2 = this.myPlansRepository.getStringFormatted(this.context.getString(R.string.my_plans_party_member_name), new Object[]{guest.getFirstName(), lastName});
        Intrinsics.checkNotNull(stringFormatted2);
        return stringFormatted2;
    }

    public int getItemCount() {
        return this.partyMemberList.size();
    }

    public void onBindViewHolder(@NotNull PartyViewHolder holder, int position) {
        String imageAvatar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Guest guest = this.partyMemberList.get(position);
        Avatar avatar = guest.getAvatar();
        if (avatar == null || (imageAvatar = avatar.getImageAvatar()) == null) {
            imageAvatar = this.partyMemberAvatars.get(guest.getAvatarId());
        }
        holder.getBinding().partyMemberName.setText(getGuestName(guest, position));
        CircleImageView circleImageView = holder.getBinding().partyMemberAvatar;
        if (imageAvatar == null) {
            imageAvatar = "";
        }
        ViewHolderUtils.setAvatarImage(circleImageView, imageAvatar);
    }

    @NotNull
    public PartyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = RowPartyMemberBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        RowPartyMemberBinding rowPartyMemberBinding = this.binding;
        Intrinsics.checkNotNull(rowPartyMemberBinding);
        LinearLayout root = rowPartyMemberBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        RowPartyMemberBinding rowPartyMemberBinding2 = this.binding;
        Intrinsics.checkNotNull(rowPartyMemberBinding2);
        return new PartyViewHolder(root, rowPartyMemberBinding2);
    }
}
