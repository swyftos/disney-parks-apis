package com.disney.wdpro.apcommerce.ui.adapters.addoptions;

import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceAddOnDetailsListener;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.support.widget.ExpandableView;
import com.google.common.base.s;
import com.google.common.base.y;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes33.dex */
public final class APRenewalsAndUpgradesAddonAdapter extends RecyclerView.h<AddOnSectionViewHolder> {
    private final APCommerceResourceProvider apCommerceResourceProvider;
    private final Map<AddonData, List<SelectableGuestItem>> dataset;
    private final boolean isUpgrade;
    private final APCommerceAddOnDetailsListener onAddOnOptionDetailsLinkClickListener;
    private final AddOnsGuestSelectionAdapter.OnCheckSelectableGuestAddonItemListener onCheckSelectableGuestAddonItemListener;
    private final PassesResourceManager passesResourceManager;
    private final String webBaseUrl;

    class AddOnSectionViewHolder extends com.disney.wdpro.support.section.b {
        public final RecyclerView collapsedRecyclerView;
        public final View collapsedView;
        public final ExpandableView expandableView;
        public final View expandableViewExpandedView;
        public final View expandableViewHeader;
        public final TextView sectionDescription;
        private final View sectionLayout;
        public final TextView sectionName;

        AddOnSectionViewHolder(ViewGroup viewGroup) {
            super(viewGroup, R.layout.item_add_on_section);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            int dimension = (int) viewGroup.getContext().getResources().getDimension(R.dimen.zero_dimen);
            this.sectionLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.section_description_layout);
            this.sectionName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.section_title);
            this.sectionDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.section_description);
            ExpandableView expandableViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.ap_commerce_addon_guest_selection_expandable_view);
            this.expandableView = expandableViewFindViewById;
            View viewFindViewById = expandableViewFindViewById.findViewById(R.id.expandable_view_header);
            this.expandableViewHeader = viewFindViewById;
            View viewFindViewById2 = expandableViewFindViewById.findViewById(R.id.expandable_view_expanded_view);
            this.expandableViewExpandedView = viewFindViewById2;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.include_ap_commerce_add_on_expandable_view_content, (ViewGroup) expandableViewFindViewById, false);
            this.collapsedView = viewInflate;
            RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.ap_commerce_addon_guest_selection_recycler_view);
            this.collapsedRecyclerView = recyclerViewFindViewById;
            viewFindViewById.setPadding(dimension, dimension, dimension, dimension);
            viewFindViewById2.setPadding(dimension, dimension, dimension, dimension);
            ((TextView) expandableViewFindViewById.findViewById(R.id.expandable_view_title)).setTextAppearance(viewGroup.getContext(), R.style.TWDCFont_Light_B2_B);
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
            expandableViewFindViewById.o(APRenewalsAndUpgradesAddonAdapter.this.isUpgrade ? APRenewalsAndUpgradesAddonAdapter.this.passesResourceManager.getUpgradesAddOptions("selectGuests") : APRenewalsAndUpgradesAddonAdapter.this.passesResourceManager.getRenewalsAddOptions("selectGuests"), R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, viewGroup.getContext().getResources().getColor(R.color.disney_blue), viewInflate);
        }

        public void setExpandableViewHeaderContentDescription() {
            final Context context = ((RecyclerView.g0) this).itemView.getContext();
            final TextView textView = (TextView) this.expandableView.findViewById(R.id.expandable_view_title);
            final String string = this.expandableViewExpandedView.getVisibility() != 8 ? context.getString(R.string.ap_commerce_add_on_selection_header_collapse_accessibility) : context.getString(R.string.ap_commerce_add_on_selection_header_expand_accessibility);
            textView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.APRenewalsAndUpgradesAddonAdapter.AddOnSectionViewHolder.1
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                    super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                    if (accessibilityEvent.getEventType() == 32768) {
                        com.disney.wdpro.support.util.b.F(textView, new com.disney.wdpro.support.accessibility.d(context).m(String.format(string, textView.getText().toString())).m(context.getString(R.string.accessibility_button_suffix)).toString());
                    }
                }
            });
        }

        public void setSectionContentDescription() {
            this.sectionLayout.setContentDescription(new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext()).m(this.sectionName.getText().toString()).m(this.sectionDescription.getText().toString().toLowerCase()).toString());
            setExpandableViewHeaderContentDescription();
        }
    }

    public APRenewalsAndUpgradesAddonAdapter(Map<AddonData, List<SelectableGuestItem>> map, APCommerceAddOnDetailsListener aPCommerceAddOnDetailsListener, AddOnsGuestSelectionAdapter.OnCheckSelectableGuestAddonItemListener onCheckSelectableGuestAddonItemListener, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager, String str, boolean z) {
        s.t(map, "AddonDataToSelectableGuestListMap cannot be null");
        s.t(aPCommerceResourceProvider, "APCommerceResourceProvider cannot be null");
        s.t(passesResourceManager, "PassesResourceManager cannot be null");
        this.dataset = map;
        this.onAddOnOptionDetailsLinkClickListener = aPCommerceAddOnDetailsListener;
        this.onCheckSelectableGuestAddonItemListener = onCheckSelectableGuestAddonItemListener;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
        this.isUpgrade = z;
        this.webBaseUrl = str;
    }

    public static /* synthetic */ boolean c0(SelectableGuestItem selectableGuestItem) {
        return !selectableGuestItem.isEnabled();
    }

    private void replaceUrlSpansWithBrowserNavigation(SpannableString spannableString) {
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            int spanFlags = spannableString.getSpanFlags(uRLSpan);
            final String url = uRLSpan.getURL();
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.APRenewalsAndUpgradesAddonAdapter.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Object context = view.getContext();
                    if (context instanceof APCommerceBaseDownFragment.SalesDownActions) {
                        ((APCommerceBaseDownFragment.SalesDownActions) context).goToBrowserAP(Uri.parse(url));
                    }
                }
            }, spanStart, spanEnd, spanFlags);
        }
    }

    public int getItemCount() {
        return this.dataset.size();
    }

    public void onBindViewHolder(final AddOnSectionViewHolder addOnSectionViewHolder, int i) {
        AddonData addonData = (AddonData) this.dataset.keySet().toArray()[i];
        List list = (List) this.dataset.values().toArray()[i];
        String renewalsAddOptions = this.passesResourceManager.getRenewalsAddOptions("addLabel");
        if (y.b(addonData.getMobileStandardName())) {
            addOnSectionViewHolder.sectionName.setText(StringUtils.joinNonEmpty(APCommerceConstants.BLANK_SPACE, renewalsAddOptions, ""));
        } else {
            addOnSectionViewHolder.sectionName.setText(StringUtils.joinNonEmpty(APCommerceConstants.BLANK_SPACE, renewalsAddOptions, addonData.getMobileStandardName()));
        }
        SpannableString spannableString = new SpannableString(Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(addonData.getMobileDescription(), this.webBaseUrl), 63));
        replaceUrlSpansWithBrowserNavigation(spannableString);
        addOnSectionViewHolder.sectionDescription.setText(spannableString);
        addOnSectionViewHolder.sectionDescription.setMovementMethod(LinkMovementMethod.getInstance());
        addOnSectionViewHolder.collapsedRecyclerView.setAdapter(new AddOnsGuestSelectionAdapter(addonData.getId(), addonData.getMobileStandardName(), list, this.onCheckSelectableGuestAddonItemListener, this.apCommerceResourceProvider, this.passesResourceManager, this.isUpgrade));
        boolean z = this.isUpgrade && APCommerceConstants.WATER_PARK_AND_SPORTS_ADDON_ID.equals(addonData.getId()) && list.stream().anyMatch(new Predicate() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return APRenewalsAndUpgradesAddonAdapter.c0((SelectableGuestItem) obj);
            }
        });
        if (getItemCount() == 1 || z) {
            addOnSectionViewHolder.expandableView.h(false);
        }
        addOnSectionViewHolder.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.b
            public final void a(ExpandableView expandableView, boolean z2) {
                addOnSectionViewHolder.setExpandableViewHeaderContentDescription();
            }
        });
        addOnSectionViewHolder.setSectionContentDescription();
    }

    public AddOnSectionViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new AddOnSectionViewHolder(viewGroup);
    }
}
