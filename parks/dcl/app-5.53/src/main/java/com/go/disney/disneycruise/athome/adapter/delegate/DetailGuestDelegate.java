package com.go.disney.disneycruise.athome.adapter.delegate;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.CircleImageView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DetailGuestDelegate implements Delegate<ViewHolder, Integer> {
    private List<ResProfile> profiles;

    public DetailGuestDelegate(List<ResProfile> profileArray) {
        this.profiles = profileArray;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.detail_guest_item, parent, false));
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Integer integer) {
        holder.guestFullName.setText(this.profiles.get(integer.intValue()).getName().getFirstName() + " " + this.profiles.get(integer.intValue()).getName().getLastName());
        holder.guestFullName.setContentDescription(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(R.string.accessibility_guest_name, this.profiles.get(integer.intValue()).getName().getFirstName(), this.profiles.get(integer.intValue()).getName().getLastName(), Integer.valueOf(integer.intValue() + 1), Integer.valueOf(this.profiles.size())));
        String url = TextUtils.isEmpty(this.profiles.get(integer.intValue()).getAvatar().getMedia().getCharacterSmall().getUrl()) ? null : this.profiles.get(integer.intValue()).getAvatar().getMedia().getCharacterSmall().getUrl();
        if (url != null) {
            Picasso.get().load(url).placeholder(R.drawable.avtar_profile).error(R.drawable.avtar_profile).into(holder.guestAvatar);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private CircleImageView guestAvatar;
        private TextView guestFullName;

        public ViewHolder(View itemView) {
            super(itemView);
            this.guestFullName = (TextView) itemView.findViewById(R.id.guest_full_name);
            this.guestAvatar = itemView.findViewById(R.id.guest_avtar_image);
        }
    }
}
