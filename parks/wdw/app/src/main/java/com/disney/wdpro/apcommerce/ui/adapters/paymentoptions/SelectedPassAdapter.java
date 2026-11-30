package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectedPassAdapter.SelectedPassViewHolder;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.util.f;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class SelectedPassAdapter<VH extends SelectedPassViewHolder, T extends SelectedPassItem> implements com.disney.wdpro.commons.adapter.c<VH, T> {
    private static final String DISPLAY_AGE_GROUP_ADULT = "10+";
    private static final String DISPLAY_AGE_GROUP_ALL_AGES = "3+";
    private static final String DISPLAY_AGE_GROUP_CHILD = "3-9";
    private int layoutId;
    private final PassesResourceManager passesResourceManager;

    public class SelectedPassViewHolder extends RecyclerView.g0 {
        TextView age;
        final ImageView avatarImage;
        final TextView fullName;
        TextView passType;
        public RelativeLayout passholderLayout;
        TextView price;
        LinearLayout savingsContainer;
        final View selectedPaymentItemLayout;
        TextView specialDiscount;
        TextView valueAppliedTxt;

        public SelectedPassViewHolder(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.selectedPaymentItemLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.select_payment_item_layout);
            this.avatarImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
            this.fullName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_fullname);
            this.passType = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_pass_type);
            this.age = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_age);
            this.price = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_price);
            this.specialDiscount = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_special_discount);
            this.valueAppliedTxt = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_value_applied);
            this.savingsContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.savings_container);
            this.passholderLayout = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.passholder_layout);
        }

        public void setItemContentDescription() {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            d dVar = new d(context);
            dVar.m(this.fullName.getText().toString()).m(this.passType.getText().toString()).m(this.age.getText().toString().replace(context.getString(R.string.ticket_sales_cd_hyphen), context.getString(R.string.ticket_sales_cd_through))).m(this.price.getText().toString().replace(context.getString(R.string.ap_pass_accessibility), context.getString(R.string.empty_string))).k(R.string.ap_per_pass_accessibility);
            if (this.savingsContainer.getVisibility() == 0) {
                dVar.m(this.specialDiscount.getText().toString());
            } else if (this.valueAppliedTxt.getVisibility() == 0) {
                dVar.m(this.valueAppliedTxt.getText().toString());
            }
            this.selectedPaymentItemLayout.setContentDescription(dVar.toString());
        }
    }

    public SelectedPassAdapter(int i, PassesResourceManager passesResourceManager) {
        this.layoutId = i;
        this.passesResourceManager = passesResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new SelectedPassViewHolder(viewGroup, this.layoutId);
    }

    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(VH vh, T t) {
        String renewalsPassDetails;
        Context context = ((RecyclerView.g0) vh).itemView.getContext();
        String avatarURL = t.getGuest().getAvatarURL();
        if (t.showAvatar()) {
            f.a(vh.avatarImage, avatarURL, R.drawable.defaut_avatar_selector);
        } else {
            vh.avatarImage.setVisibility(8);
            vh.passholderLayout.setPadding(0, 0, 0, 0);
        }
        String fullName = t.getGuest().getFullName();
        if (t.getGuest().isLoggedInUser()) {
            fullName = context.getString(R.string.ap_guest_selection_logged_guest_name, fullName);
        }
        TextView textView = vh.fullName;
        if (y.b(fullName)) {
            fullName = context.getString(R.string.ap_unassigned);
        }
        textView.setText(fullName);
        vh.passType.setText(t.getProductInstanceName());
        String age = t.getAge();
        age.getClass();
        if (age.equals(DISPLAY_AGE_GROUP_ADULT)) {
            renewalsPassDetails = this.passesResourceManager.getRenewalsPassDetails("adultLabel");
        } else if (!age.equals(DISPLAY_AGE_GROUP_CHILD)) {
            renewalsPassDetails = this.passesResourceManager.getRenewalsPassDetails("allAgesLabel");
        } else {
            renewalsPassDetails = this.passesResourceManager.getRenewalsPassDetails("childLabel");
        }
        vh.age.setText(renewalsPassDetails + APCommerceConstants.BLANK_SPACE);
        String renewalsPassDetails2 = this.passesResourceManager.getRenewalsPassDetails(PassesResourceConstants.RenewalsPassDetailsConstants.PER_PASS);
        String brick = this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.CURRENCY);
        PriceUtils.setPriceWithTemplate(renewalsPassDetails2.replace("[price]", StringUtils.joinNonEmpty("", brick, "[price]")), t.getPrice(), vh.price, "[price]");
        if (y.b(t.getSavings())) {
            vh.savingsContainer.setVisibility(8);
        } else {
            vh.specialDiscount.setText(context.getString(R.string.ap_selected_pass_special_discount_label, t.getSavings()));
            vh.savingsContainer.setVisibility(0);
        }
        if (!y.b(t.getValueApplied())) {
            PriceUtils.setPriceWithTemplate(StringUtils.joinNonEmpty("", brick, this.passesResourceManager.getUpgradesPassDetails("ticketValueApplied")), t.getValueApplied(), vh.valueAppliedTxt, "[price]");
            vh.valueAppliedTxt.setVisibility(0);
            vh.savingsContainer.setVisibility(8);
        } else {
            vh.valueAppliedTxt.setVisibility(8);
        }
        vh.setItemContentDescription();
    }
}
