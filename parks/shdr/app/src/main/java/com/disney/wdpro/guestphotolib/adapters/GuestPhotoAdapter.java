package com.disney.wdpro.guestphotolib.adapters;

import android.content.Context;
import android.text.TextUtils;
import androidx.collection.SparseArrayCompat;
import com.disney.wdpro.commons.adapter.BaseRecyclerViewAdapter;
import com.disney.wdpro.guestphotolib.GuestPhotoLauncher;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.guestphotolib.model.GuestPhotoMemberModel;
import com.disney.wdpro.guestphotolib.services.GuestImageHttpClient;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoConstants;
import com.disney.wdpro.support.acp.ACPUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestPhotoAdapter extends BaseRecyclerViewAdapter {
    private static final int VIEWS_TYPES_COUNT = 3;
    private GuestImageModel guestImageDates;

    public GuestPhotoAdapter(Context context, GuestPhotoMemberModel guestPhotoMemberModel, GuestPhotoMemberAdapter.OnNickNameViewChangeListener onNickNameViewChangeListener, GuestImageHttpClient guestImageHttpClient, GuestPhotoLauncher.PhotoEntryViewType photoEntryViewType, ACPUtils aCPUtils) {
        this.delegateAdapters = new SparseArrayCompat(3);
        boolean zIsNickNameEmpty = isNickNameEmpty(context, guestPhotoMemberModel.getFullName());
        this.delegateAdapters.put(GuestPhotoConstants.GUEST_PHOTO_MEMBER, new GuestPhotoMemberAdapter(photoEntryViewType, onNickNameViewChangeListener, zIsNickNameEmpty, aCPUtils));
        this.delegateAdapters.put(GuestPhotoConstants.GUEST_PHOTO_IMAGE_TYPE, new GuestPhotoImageAdapter(context, guestImageHttpClient, guestPhotoMemberModel.getTicketType(), zIsNickNameEmpty));
        this.delegateAdapters.put(GuestPhotoConstants.GUEST_PHOTO_DESCRIPTION_TYPE, new GuestPhotoDescriptionAdapter(guestPhotoMemberModel.getTicketType(), zIsNickNameEmpty, aCPUtils));
        this.guestImageDates = new GuestImageModel();
        GuestPhotoDescriptionAdapter.GuestPhotoDescriptionViewType guestPhotoDescriptionViewType = new GuestPhotoDescriptionAdapter.GuestPhotoDescriptionViewType();
        this.items.add(guestPhotoMemberModel);
        this.items.add(this.guestImageDates);
        this.items.add(guestPhotoDescriptionViewType);
        notifyItemRangeInserted(0, this.items.size());
    }

    private boolean isNickNameEmpty(Context context, String str) {
        int integer = context.getResources().getInteger(R.integer.fp_party_member_end_length);
        return TextUtils.isEmpty((str.startsWith(context.getString(R.string.guest_photo_id_ending_in)) || str.length() <= integer) ? "" : str.substring(0, str.length() - integer));
    }

    public void refreshPhotoView(GuestImageModel guestImageModel) {
        ((GuestPhotoImageAdapter) this.delegateAdapters.get(GuestPhotoConstants.GUEST_PHOTO_IMAGE_TYPE)).showGuestPhoto(guestImageModel);
    }

    public void showErrorPhoto() {
        refreshPhotoView(null);
    }
}
