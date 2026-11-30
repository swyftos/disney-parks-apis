package com.disney.wdpro.apcommerce.ui.adapters.changepass;

import android.net.Uri;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.CheckboxDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.LinkWithIconAndDescriptionSectionItem;
import com.disney.wdpro.apcommerce.ui.model.SelectAllViewItem;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ChangePassAdapter extends BaseChangePassAdapter implements CheckboxDelegateAdapter.OnSelectCheckboxListener, LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener {
    private static final int VIEWS_TYPES_COUNT = 2;
    private ChangePassCheckboxListener changePassAdapterListener;

    public interface ChangePassCheckboxListener {
        void onCheckbox(boolean z);
    }

    public ChangePassAdapter(BaseChangePassAdapter.BaseChangePassAdapterListener baseChangePassAdapterListener, ChangePassCheckboxListener changePassCheckboxListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, a aVar) {
        super(baseChangePassAdapterListener, passesResourceManager, remoteConfiguration, aVar);
        this.changePassAdapterListener = changePassCheckboxListener;
        initChildDelegateAdapters();
    }

    public void addDisclaimer(String str, String str2) {
        TextItem textItem = new TextItem(str, 1000);
        textItem.setWebBaseUrl(str2);
        ((e) this).items.add(textItem);
    }

    public void addViewLinkWithIconAndDescriptionSectionItem(LinkWithIconAndDescriptionSectionItem linkWithIconAndDescriptionSectionItem) {
        addViewTypeOnceAndNotify(linkWithIconAndDescriptionSectionItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected int getNumberOfDelegateAdapters() {
        return 2;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected void initChildDelegateAdapters() {
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_ITEM, new TextAdapter(R.layout.item_warning_message, R.id.text_view_alert_description));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(128, new CheckboxDelegateAdapter(R.layout.item_checkbox, this));
        ((e) this).delegateAdapters.k(1000, new TextAdapter(R.layout.item_disclaimer, R.id.disclaimer, true));
    }

    public void initSelectAll(String str, boolean z) {
        ((e) this).items.add(new SelectAllViewItem(z, str));
    }

    public void initTextAlert(String str) {
        ((e) this).items.add(new TextItem(str, RecyclerViewConstants.TEXT_ITEM));
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.CheckboxDelegateAdapter.OnSelectCheckboxListener
    public void onCheckBoxChange(boolean z) {
        ChangePassCheckboxListener changePassCheckboxListener = this.changePassAdapterListener;
        if (changePassCheckboxListener != null) {
            changePassCheckboxListener.onCheckbox(z);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener
    public void onLinkWithIconClicked(String str) {
        if (APCommerceConstants.KEY_BLOCKOUT_CALENDAR_URL.equals(str)) {
            super.onCardCalendarClicked(0);
        } else {
            super.onLinkClicked(Uri.parse(str));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    public int positionInGroup(AnnualPassItem annualPassItem) {
        return getPassPosition(((e) this).items.indexOf(annualPassItem));
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    public int size(AnnualPassItem annualPassItem) {
        return getTotalNumberOfPasses();
    }
}
