package com.disney.wdpro.base_sales_ui_lib.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.util.e;
import com.google.common.base.l;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PassHolderViewItem extends RelativeLayout {
    private TextView annualPassName;
    private ImageView avatar;
    private LinearLayout guestInformationLayout;
    private final Button passHolderAddGuestInfoButton;
    private NorgieView passHolderDetailsNorgieView;
    private FrameLayout passHolderDetailsViewGroup;
    private TextView passholderName;

    public PassHolderViewItem(Context context) {
        this(context, null);
    }

    private void setContentDescription() {
        this.passHolderDetailsNorgieView.setContentDescription(l.k(getContext().getString(R.string.ticket_sales_comma)).g(this.passHolderDetailsNorgieView.getTitle().toString(), this.passHolderDetailsNorgieView.getDetails1().toString(), new Object[]{this.passHolderDetailsNorgieView.getDetails2().toString()}));
    }

    public Button getAddGuestInfoButton() {
        return this.passHolderAddGuestInfoButton;
    }

    public NorgieView getPassholderDetails() {
        return this.passHolderDetailsNorgieView;
    }

    public void hideAvatar() {
        this.avatar.setVisibility(8);
    }

    public void setAnnualPassName(CharSequence charSequence) {
        this.annualPassName.setText(charSequence);
    }

    public void setAnnualPassNameAppearance(int i) {
        this.annualPassName.setTextAppearance(getContext(), i);
    }

    public void setAvatar(Bitmap bitmap) {
        if (bitmap == null) {
            this.avatar.setVisibility(8);
        } else {
            this.avatar.setVisibility(0);
            this.avatar.setImageBitmap(bitmap);
        }
    }

    public void setGuestInformationContentDescription(CharSequence charSequence, CharSequence charSequence2) {
        String strReplace = charSequence2.toString().replace(getContext().getString(R.string.ticket_sales_cd_hyphen), getContext().getString(R.string.ticket_sales_cd_through)).replace(getContext().getString(R.string.ap_commerce_florida_res), getContext().getString(R.string.ap_commerce_florida_res_accessibility));
        d dVar = new d(getContext());
        dVar.f(charSequence.toString());
        dVar.m(strReplace);
        this.guestInformationLayout.setContentDescription(dVar.toString());
    }

    public void setPassholderDetails(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.passHolderDetailsNorgieView.setTitle(charSequence);
        this.passHolderDetailsNorgieView.setDetails1(charSequence2);
        this.passHolderDetailsNorgieView.setDetails2(charSequence3);
    }

    public void setPassholderDetailsContentDescription(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.passHolderDetailsNorgieView.setContentDescription(l.k(getContext().getString(R.string.ticket_sales_comma)).g(charSequence, charSequence2, new Object[]{charSequence3}));
        this.passHolderDetailsNorgieView.setTitleContentDescription(charSequence.toString());
    }

    public void setPassholderDetailsVisibility(int i) {
        this.passHolderDetailsViewGroup.setVisibility(i);
    }

    public void setPassholderName(CharSequence charSequence) {
        this.passholderName.setText(charSequence);
    }

    public void setPassholderNameAppearance(int i) {
        this.passholderName.setTextAppearance(getContext(), i);
    }

    public void showAddPassHolderView() {
        this.passHolderDetailsViewGroup.setVisibility(0);
        this.passHolderDetailsNorgieView.setVisibility(8);
        this.passHolderAddGuestInfoButton.setVisibility(0);
    }

    public void showPassHolderDetailsView() {
        this.passHolderDetailsViewGroup.setVisibility(0);
        this.passHolderDetailsNorgieView.setVisibility(0);
        this.passHolderDetailsNorgieView.setTitleImportantForAccessibility();
        this.passHolderAddGuestInfoButton.setVisibility(8);
    }

    @TargetApi(19)
    public PassHolderViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_pass_holder_view, (ViewGroup) this, true);
        this.avatar = (ImageView) viewInflate.findViewById(R.id.ticket_sales_avatar_image);
        this.passholderName = (TextView) viewInflate.findViewById(R.id.ticket_sales_passholder_name);
        this.annualPassName = (TextView) viewInflate.findViewById(R.id.ticket_sales_annual_pass_name);
        this.guestInformationLayout = (LinearLayout) viewInflate.findViewById(R.id.ticket_sales_guest_information);
        this.passHolderDetailsViewGroup = (FrameLayout) viewInflate.findViewById(R.id.ap_commerce_pass_holder_details_view_group);
        this.passHolderDetailsNorgieView = (NorgieView) viewInflate.findViewById(R.id.ticket_sales_pass_holder_details);
        this.passHolderAddGuestInfoButton = (Button) viewInflate.findViewById(R.id.btn_add_guest_info);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PassHolderViewItem, 0, 0);
        try {
            setAvatar(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PassHolderViewItem_avatar, -1));
            setPassholderName(typedArrayObtainStyledAttributes.getText(R.styleable.PassHolderViewItem_passholder_name));
            setAnnualPassName(typedArrayObtainStyledAttributes.getText(R.styleable.PassHolderViewItem_annual_pass_name));
            setPassholderNameAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PassHolderViewItem_passholder_name_appearance, -1));
            setAnnualPassNameAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PassHolderViewItem_annual_pass_name_appearance, -1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setAnnualPassName(int i) {
        this.annualPassName.setText(i);
    }

    public void setPassholderName(int i) {
        this.passholderName.setText(i);
    }

    public void setAvatar(int i) {
        if (i != -1) {
            this.avatar.setImageResource(i);
            this.avatar.setVisibility(0);
        } else {
            this.avatar.setVisibility(8);
        }
    }

    public void setPassholderDetails(int i, int i2, int i3) {
        this.passHolderDetailsNorgieView.setTitle(i);
        this.passHolderDetailsNorgieView.setDetails1(i2);
        this.passHolderDetailsNorgieView.setDetails2(i3);
        setContentDescription();
    }

    public void setAvatar(String str, int i) {
        this.avatar.setVisibility(0);
        e.a(this.avatar, str, i);
    }
}
