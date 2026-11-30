package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketAssignModel;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.squareup.picasso.Picasso;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public class TicketTapAssignViewItem extends TicketAssignViewItem {
    private final TicketSalesAnalyticsHelper analyticsHelper;
    private final Context context;
    private final SelectedTicketProducts selectedTicket;
    private final ImageView ticketAssignFriendImage;
    private final TextView ticketAssignFriendName;
    private final TicketAssignModel ticketAssignModel;
    private final TextView ticketAssignTapLabel;
    private final TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions;
    private final TextView ticketTitleForAssignment;

    public TicketTapAssignViewItem(Context context, AttributeSet attributeSet, TicketSalesConfigManager ticketSalesConfigManager, TicketAssignModel ticketAssignModel, TicketAssignViewItem.TicketAssignViewItemActions ticketAssignViewItemActions, SelectedTicketProducts selectedTicketProducts, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        super(context, attributeSet, ticketSalesConfigManager);
        this.context = context;
        this.ticketAssignModel = ticketAssignModel;
        this.ticketAssignViewItemActions = ticketAssignViewItemActions;
        this.selectedTicket = selectedTicketProducts;
        this.analyticsHelper = ticketSalesAnalyticsHelper;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_tap_assign_ticket_item_view, (ViewGroup) this, true);
        this.ticketTitleForAssignment = (TextView) viewInflate.findViewById(R.id.ticket_title_for_assignment);
        this.ticketAssignTapLabel = (TextView) viewInflate.findViewById(R.id.ticket_assign_tap_label);
        this.ticketAssignFriendImage = (ImageView) viewInflate.findViewById(R.id.ticket_assign_friend_image);
        this.ticketAssignFriendName = (TextView) viewInflate.findViewById(R.id.ticket_assign_friend_name);
        populate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchAssignFriendScreen(TicketAssignModel ticketAssignModel) {
        sendAssignTicketAnalytics();
        this.ticketAssignViewItemActions.assignFriends(ticketAssignModel);
    }

    private void populate() {
        String string;
        populateTicketTitleForAssignment(this.ticketTitleForAssignment, this.ticketAssignModel, (DisplayNames) this.selectedTicket.getTicketDisplayNames().c());
        if (this.ticketAssignModel.getUserDataContainer().getPersonName().getFirstName().d()) {
            this.ticketAssignTapLabel.setVisibility(8);
            Avatar avatar = this.ticketAssignModel.getAvatar();
            renderImage(this.ticketAssignFriendImage, avatar != null ? avatar.getImageAvatar() : "");
            this.ticketAssignFriendName.setText(getName(this.ticketAssignModel.getUserDataContainer()));
            this.ticketAssignFriendImage.setVisibility(0);
            this.ticketAssignFriendName.setVisibility(0);
            string = getContext().getString(R.string.ticket_sales_cd_tap_assigned_ticket_to, this.ticketTitleForAssignment.getText(), getName(this.ticketAssignModel.getUserDataContainer()));
        } else {
            this.ticketAssignFriendImage.setVisibility(8);
            this.ticketAssignFriendName.setVisibility(8);
            string = getContext().getString(R.string.ticket_sales_cd_tap_assign_to_continue_ticket, this.ticketTitleForAssignment.getText());
            this.ticketAssignTapLabel.setText(getContext().getString(R.string.ticket_sales_assign_text));
            this.ticketAssignTapLabel.setVisibility(0);
        }
        this.ticketTitleForAssignment.setContentDescription(getUpdatedContentDescriptionString(this.ticketAssignModel.getAgeGroup(), string));
        setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.views.TicketTapAssignViewItem.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TicketTapAssignViewItem ticketTapAssignViewItem = TicketTapAssignViewItem.this;
                ticketTapAssignViewItem.launchAssignFriendScreen(ticketTapAssignViewItem.ticketAssignModel);
            }
        });
    }

    private void renderImage(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R.drawable.default_avatar);
        } else {
            Picasso.get().load(str).into(imageView);
        }
    }

    private void sendAssignTicketAnalytics() {
        Map<String, String> defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put(TicketSalesAnalyticsConstants.TICKET_SALES_KEY_PRODUCT_STRING, TicketSalesAnalyticsUtil.getAnalyticsProductString(this.selectedTicket));
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(this.selectedTicket));
        this.analyticsHelper.trackAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_ASSIGN, defaultContext);
    }
}
