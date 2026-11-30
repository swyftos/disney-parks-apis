package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.graphics.Typeface;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.i;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.data.PolicyItem;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.cta.CTASection;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.StringUtilsKt;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.common.base.y;
import java.util.List;
import l4.h;

/* JADX INFO: loaded from: classes29.dex */
public class TicketUsageDelegate implements TicketsAndPassesViewDelegate {
    private static final String KEY_END_DATE = "[validityEndDate]";
    private static final String KEY_LINK_TEXT = "[linkText]";
    private static final String KEY_NUM_DAYS = "[numDays]";
    private static final String KEY_NUM_VISITS = "[numVisits]";
    private static final String KEY_START_DATE = "[validityStartDate]";
    private CTASection ctaSection;
    private View featureStickyDescriptionBottomSeparator;
    private LinearLayout featureStickyDescriptionLayout;
    private View featureStickyDescriptionView;
    private boolean isBarcodeBelowPoliciesEnabled;
    private boolean isDLRWithStandardizeEnabled;
    private boolean isWDW;
    private View policyBottomSeparator;
    private LinearLayout policyLayout;
    private View ticketPolicyView;
    private x time;
    private View topSeparator;
    private String webBaseUrl;

    public TicketUsageDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, x xVar, CouchbaseResourceManager couchbaseResourceManager, boolean z, boolean z2, String str) {
        this.time = xVar;
        this.isWDW = z;
        this.isDLRWithStandardizeEnabled = z2;
        this.isBarcodeBelowPoliciesEnabled = z && couchbaseResourceManager.isBarcodeBelowPoliciesEnabled();
        this.webBaseUrl = str;
        this.ctaSection = (CTASection) viewGroup.findViewById(R.id.entitlement_option);
        View viewInflate = layoutInflater.inflate(R.layout.include_feature_sticky_description, viewGroup, false);
        this.featureStickyDescriptionView = viewInflate;
        this.featureStickyDescriptionLayout = (LinearLayout) viewInflate.findViewById(R.id.feature_sticky_description_layout);
        this.featureStickyDescriptionBottomSeparator = this.featureStickyDescriptionView.findViewById(R.id.txt_feature_sticky_description_bottom_separator);
        this.featureStickyDescriptionView.setVisibility(8);
        viewGroup.addView(this.featureStickyDescriptionView);
        View viewInflate2 = layoutInflater.inflate(R.layout.include_ticket_usage, viewGroup, false);
        this.ticketPolicyView = viewInflate2;
        this.policyLayout = (LinearLayout) viewInflate2.findViewById(R.id.policy_layout);
        this.topSeparator = this.ticketPolicyView.findViewById(R.id.txt_policy_top_separator);
        this.policyBottomSeparator = this.ticketPolicyView.findViewById(R.id.txt_policy_bottom_separator);
        viewGroup.addView(this.ticketPolicyView);
    }

    private String addBaseUrlToLink(String str, String str2) {
        if (y.b(str) || str.startsWith("http") || TicketsAndPassesStringUtils.isDeepLinkValid(str)) {
            return str;
        }
        return str2 + str;
    }

    private String addBaseUrlToLinks(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("href=\"(?!http|mdx|dlr)([^\"]+)\"", "href=\"" + str2 + "$1\"");
    }

    private void addFeatureStickyDescriptionView(PolicyItem policyItem) {
        String str;
        String str2;
        View viewInflate = LayoutInflater.from(this.featureStickyDescriptionLayout.getContext()).inflate(R.layout.include_feature_sticky_description_item, (ViewGroup) this.featureStickyDescriptionLayout, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.txt_feature_sticky_description_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_feature_sticky_description_content);
        textView.setText(policyItem.getTitle());
        textView.setVisibility(y.b(policyItem.getTitle()) ? 8 : 0);
        String strAddBaseUrlToLinks = addBaseUrlToLinks(policyItem.getDescription(), this.webBaseUrl);
        String strAddBaseUrlToLink = addBaseUrlToLink(policyItem.getLink(), this.webBaseUrl);
        String linkText = policyItem.getLinkText();
        Spanned textforHtml = TicketsAndPassesStringUtils.getTextforHtml(y.e(strAddBaseUrlToLinks));
        if (!y.b(strAddBaseUrlToLinks) && strAddBaseUrlToLinks.contains(KEY_LINK_TEXT) && linkText != null) {
            String string = textforHtml.toString();
            textView2.setText(TicketsAndPassesStringUtils.createSpannableString(this.featureStickyDescriptionLayout.getContext(), string.replace(KEY_LINK_TEXT, linkText), linkText, strAddBaseUrlToLink));
            textView2.setContentDescription(string.replace(KEY_LINK_TEXT, linkText + textView2.getResources().getString(R.string.tickets_and_passes_link_accessibility)));
        } else if (y.b(linkText) || y.b(strAddBaseUrlToLink)) {
            textView2.setText(textforHtml);
        } else {
            String string2 = textforHtml.toString();
            if (y.b(string2)) {
                str = linkText;
            } else {
                str = string2 + StringUtilsKt.DELIMITER + linkText;
            }
            textView2.setText(TicketsAndPassesStringUtils.createSpannableString(this.featureStickyDescriptionLayout.getContext(), str, linkText, strAddBaseUrlToLink));
            String string3 = textView2.getResources().getString(R.string.tickets_and_passes_link_accessibility);
            if (y.b(string2)) {
                str2 = linkText + string3;
            } else {
                str2 = string2 + StringUtilsKt.DELIMITER + linkText + string3;
            }
            textView2.setContentDescription(str2);
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        this.featureStickyDescriptionLayout.addView(viewInflate);
    }

    private String getFlexFormattedDay(String str) {
        return x.g(str, this.time.b("MM/dd/yyyy"), this.time.n());
    }

    private String getFormattedDay(String str) {
        return x.g(str, this.time.b("MM/dd/yyyy"), this.time.b("MMM dd, yyyy"));
    }

    private boolean updateFeatureStickyDescription(Entitlement entitlement) {
        this.featureStickyDescriptionLayout.removeAllViews();
        this.featureStickyDescriptionView.setVisibility(8);
        this.featureStickyDescriptionBottomSeparator.setVisibility(8);
        if (entitlement.getType() != Entitlement.Type.TICKET) {
            return false;
        }
        List<PolicyItem> featureStickyDescriptions = ((TicketEntitlement) entitlement).getFeatureStickyDescriptions();
        if (CollectionUtils.isEmpty(featureStickyDescriptions)) {
            return false;
        }
        boolean z = false;
        for (PolicyItem policyItem : featureStickyDescriptions) {
            if (!y.b(policyItem.getTitle()) || !y.b(policyItem.getDescription())) {
                addFeatureStickyDescriptionView(policyItem);
                z = true;
            }
        }
        if (z) {
            this.featureStickyDescriptionView.setVisibility(0);
            this.featureStickyDescriptionBottomSeparator.setVisibility(0);
        }
        return z;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.TICKET_USAGE;
    }

    public void setViewEnable(boolean z) {
        this.ticketPolicyView.setAlpha(z ? 1.0f : 0.5f);
        this.ticketPolicyView.setEnabled(z);
        this.featureStickyDescriptionView.setAlpha(z ? 1.0f : 0.5f);
        this.featureStickyDescriptionView.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        String formattedDay;
        List<PolicyItem> policyContent;
        int daysRemaining;
        String flexFormattedDay;
        boolean zUpdateFeatureStickyDescription = updateFeatureStickyDescription(entitlement);
        this.policyLayout.removeAllViews();
        this.policyLayout.setVisibility(0);
        this.topSeparator.setVisibility(0);
        this.policyBottomSeparator.setVisibility(8);
        Entitlement.Type type = entitlement.getType();
        Entitlement.Type type2 = Entitlement.Type.TICKET;
        if ((type != type2 || (!this.isWDW && !this.isDLRWithStandardizeEnabled)) && entitlement.getType() != Entitlement.Type.MAIN_ENTRANCE_PASS && entitlement.getType() != Entitlement.Type.ANNUAL_PASS) {
            this.ticketPolicyView.setVisibility(8);
            return;
        }
        if (this.isDLRWithStandardizeEnabled) {
            CTASection cTASection = this.ctaSection;
            this.topSeparator.setVisibility(cTASection != null && cTASection.hasCTAs() ? 8 : 0);
        }
        if (entitlement.getType() == type2) {
            TicketEntitlement ticketEntitlement = (TicketEntitlement) entitlement;
            policyContent = ticketEntitlement.getTicketPolicyItems();
            formattedDay = getFormattedDay(ticketEntitlement.getValidStartDate());
            flexFormattedDay = ticketEntitlement.isFlex() ? getFlexFormattedDay(ticketEntitlement.getValidEndDate()) : getFormattedDay(ticketEntitlement.getValidEndDate());
            daysRemaining = ticketEntitlement.getDaysRemaining();
        } else {
            formattedDay = null;
            if (entitlement.getType() == Entitlement.Type.MAIN_ENTRANCE_PASS) {
                MainEntrancePassEntitlement mainEntrancePassEntitlement = (MainEntrancePassEntitlement) entitlement;
                policyContent = mainEntrancePassEntitlement.getTicketPolicyItems();
                String formattedDay2 = !y.b(mainEntrancePassEntitlement.getFormattedStartDate()) ? getFormattedDay(mainEntrancePassEntitlement.getFormattedStartDate()) : null;
                formattedDay = y.b(mainEntrancePassEntitlement.getFormattedDate()) ? null : getFormattedDay(mainEntrancePassEntitlement.getFormattedDate());
                daysRemaining = mainEntrancePassEntitlement.getDaysRemaining();
                String str = formattedDay2;
                flexFormattedDay = formattedDay;
                formattedDay = str;
            } else {
                policyContent = ((AnnualPassEntitlement) entitlement).getPolicyContent();
                this.topSeparator.setVisibility(8);
                daysRemaining = 0;
                flexFormattedDay = null;
            }
        }
        if (zUpdateFeatureStickyDescription) {
            this.topSeparator.setVisibility(8);
        }
        if (CollectionUtils.isEmpty(policyContent)) {
            this.policyLayout.setVisibility(8);
            this.ticketPolicyView.setVisibility(this.isBarcodeBelowPoliciesEnabled ? 0 : 8);
            return;
        }
        if (zUpdateFeatureStickyDescription) {
            this.featureStickyDescriptionBottomSeparator.setVisibility(8);
        }
        for (PolicyItem policyItem : policyContent) {
            String title = policyItem.getTitle();
            String strAddBaseUrlToLinks = addBaseUrlToLinks(policyItem.getDescription(), this.webBaseUrl);
            String strAddBaseUrlToLink = addBaseUrlToLink(policyItem.getLink(), this.webBaseUrl);
            TextView textView = new TextView(this.ticketPolicyView.getContext());
            TextView textView2 = new TextView(this.ticketPolicyView.getContext());
            if (entitlement.getType() != Entitlement.Type.ANNUAL_PASS) {
                strAddBaseUrlToLinks = strAddBaseUrlToLinks.replace(KEY_START_DATE, formattedDay).replace(KEY_END_DATE, flexFormattedDay).replace(KEY_NUM_DAYS, String.valueOf(daysRemaining)).replace(KEY_NUM_VISITS, String.valueOf(daysRemaining));
            }
            Spanned textforHtml = TicketsAndPassesStringUtils.getTextforHtml(y.e(strAddBaseUrlToLinks));
            if (!strAddBaseUrlToLinks.contains(KEY_LINK_TEXT) || policyItem.getLinkText() == null) {
                textView2.setText(textforHtml);
            } else {
                String string = textforHtml.toString();
                textView2.setText(TicketsAndPassesStringUtils.createSpannableString(this.policyLayout.getContext(), string.replace(KEY_LINK_TEXT, policyItem.getLinkText()), policyItem.getLinkText(), strAddBaseUrlToLink));
                textView2.setContentDescription(string.replace(KEY_LINK_TEXT, policyItem.getLinkText() + textView2.getResources().getString(R.string.tickets_and_passes_link_accessibility)));
            }
            textView.setText(title);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHyphenationFrequency(0);
            int dimensionPixelOffset = this.ticketPolicyView.getResources().getDimensionPixelOffset(R.dimen.margin_small);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, dimensionPixelOffset, 0, 0);
            i.n(textView, R.style.TWDCFont_Heavy_H3_D);
            i.n(textView2, R.style.TWDCFont_Light_B3_D);
            Typeface typefaceH = h.h(this.ticketPolicyView.getContext(), R.font.twdc_font_heavy);
            Typeface typefaceH2 = h.h(this.ticketPolicyView.getContext(), R.font.twdc_font_light);
            textView.setTypeface(typefaceH);
            textView.setTextSize(18.0f);
            textView2.setTypeface(typefaceH2);
            if (!y.b(textView.getText().toString())) {
                this.policyLayout.addView(textView, layoutParams);
            }
            if (!y.b(textView2.getText().toString())) {
                this.policyLayout.addView(textView2, layoutParams);
            }
        }
        this.ticketPolicyView.setVisibility(0);
        this.policyLayout.setVisibility(0);
        if (this.isWDW) {
            return;
        }
        this.policyBottomSeparator.setVisibility(0);
    }
}
