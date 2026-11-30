package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.PinInnerItem;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PinBaseSection extends LinearLayout {
    private static final float ALPHA_DISABLED = 0.5f;
    private static final float ALPHA_ENABLED = 1.0f;
    protected Context context;
    protected ImageView imgProfilePicture;
    protected PinInnerItem item;
    protected AppCompatTextView txtName;
    protected AppCompatTextView txtSet;

    public PinBaseSection(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected void loadPersonInfo() {
        PinInnerItem pinInnerItem = this.item;
        if (pinInnerItem != null) {
            this.txtName.setText(pinInnerItem.getName());
            this.txtName.setContentDescription(this.context.getString(R.string.heading, this.item.getName()));
            this.txtName.setEnabled(this.item.getIsGuestEnabled());
            this.txtSet.setEnabled(this.item.getIsGuestEnabled());
            loadProfilePicture();
        }
    }

    protected void loadProfilePicture() {
        if (this.item != null) {
            Picasso.get().load(this.item.getProfilePictureUrl()).transform(new com.disney.wdpro.support.widget.b()).placeholder(R.drawable.defaut_avatar_selector).into(this.imgProfilePicture);
            this.imgProfilePicture.setAlpha(this.item.getIsGuestEnabled() ? 1.0f : ALPHA_DISABLED);
            this.imgProfilePicture.setEnabled(this.item.getIsGuestEnabled());
        }
    }

    public void setData(PinInnerItem pinInnerItem) {
        this.item = pinInnerItem;
    }

    public void updateAvatar(String str) {
        PinInnerItem pinInnerItem = this.item;
        if (pinInnerItem != null) {
            pinInnerItem.setProfilePictureUrl(str);
            loadProfilePicture();
        }
    }
}
