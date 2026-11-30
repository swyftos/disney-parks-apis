package com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.support.util.f;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.collect.a1;
import com.google.common.collect.y0;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes35.dex */
public class PartyMixAdapter extends RecyclerView.h<PartyMixViewHolder> implements Observer {
    private static final int OFFSET_ONE = 1;
    private static final String WDW = "WDW";
    private final AvatarUiProvider avatarUiProvider;
    private final Context context;
    private final y0<Map.Entry<Pair<CharSequence, CharSequence>, CharSequence>> guests;
    private final n parkAppConfiguration;

    protected class PartyMixViewHolder extends RecyclerView.g0 {
        private final CircleImageView guestAvatar;
        private final TextView guestFirstName;
        private final TextView guestLastName;

        public PartyMixViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_party_mix_guest, viewGroup, false));
            this.guestAvatar = ((RecyclerView.g0) this).itemView.findViewById(R.id.circle_image_party_mix_guest_avatar);
            this.guestFirstName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_view_party_mix_guest_first_name);
            this.guestLastName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_view_party_mix_guest_last_name);
        }
    }

    public PartyMixAdapter(Context context, a1<Pair<CharSequence, CharSequence>, CharSequence> a1Var, n nVar, AvatarUiProvider avatarUiProvider) {
        this.parkAppConfiguration = nVar;
        this.guests = a1Var.k().a();
        this.avatarUiProvider = avatarUiProvider;
        this.context = context;
        if (avatarUiProvider != null) {
            avatarUiProvider.addAvatarObserver(this);
        }
    }

    public int getItemCount() {
        return this.guests.size();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        notifyDataSetChanged();
    }

    public void onBindViewHolder(PartyMixViewHolder partyMixViewHolder, int i) {
        Pair pair = (Pair) ((Map.Entry) this.guests.get(i)).getKey();
        partyMixViewHolder.guestFirstName.setText((CharSequence) pair.first);
        partyMixViewHolder.guestLastName.setText((CharSequence) pair.second);
        CharSequence charSequence = (CharSequence) ((Map.Entry) this.guests.get(i)).getValue();
        ((RecyclerView.g0) partyMixViewHolder).itemView.setContentDescription(String.format(((RecyclerView.g0) partyMixViewHolder).itemView.getContext().getString(R.string.choice_module_fastpass_party_mix_item_accessibility), Integer.valueOf(i + 1), Integer.valueOf(getItemCount()), pair.first, pair.second));
        String str = String.format(this.context.getResources().getString(R.string.avatar_id_format), charSequence.toString());
        String strH = this.parkAppConfiguration.h();
        strH.getClass();
        if (strH.equals("Walt Disney World")) {
            f.a(partyMixViewHolder.guestAvatar, this.avatarUiProvider.getAvatarUrlById(str), R.drawable.default_avatar);
        } else if (strH.equals(CommerceHybridConstants.DLR_DESTINATION_CODE)) {
            f.a(partyMixViewHolder.guestAvatar, (String) null, this.context.getResources().getIdentifier(charSequence.toString(), "drawable", this.context.getPackageName()));
        } else {
            f.a(partyMixViewHolder.guestAvatar, (String) null, R.drawable.icon_ticket_dark);
        }
    }

    public PartyMixViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new PartyMixViewHolder(viewGroup);
    }
}
