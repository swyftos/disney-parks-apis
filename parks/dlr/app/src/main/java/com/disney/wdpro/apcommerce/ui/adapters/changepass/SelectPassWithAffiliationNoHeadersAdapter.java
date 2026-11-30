package com.disney.wdpro.apcommerce.ui.adapters.changepass;

import android.net.Uri;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.adapters.AffiliationButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.VistaLoaderAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AffiliationButtonItem;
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
public class SelectPassWithAffiliationNoHeadersAdapter extends BaseChangePassAdapter implements LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener {
    private static final int VIEWS_TYPES_COUNT = 4;
    private final ButtonAdapter.ButtonAdapterListener changeAffiliationListener;
    private ChangeAffiliationListener listener;
    private final PassesResourceManager passesResourceManager;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface ChangeAffiliationListener {
        void onChangeAffiliationClicked();
    }

    public SelectPassWithAffiliationNoHeadersAdapter(BaseChangePassAdapter.BaseChangePassAdapterListener baseChangePassAdapterListener, ChangeAffiliationListener changeAffiliationListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, a aVar) {
        super(baseChangePassAdapterListener, passesResourceManager, remoteConfiguration, aVar);
        this.changeAffiliationListener = new ButtonAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.changepass.SelectPassWithAffiliationNoHeadersAdapter.1
            @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter.ButtonAdapterListener
            public void onButtonClicked() {
                if (SelectPassWithAffiliationNoHeadersAdapter.this.listener != null) {
                    SelectPassWithAffiliationNoHeadersAdapter.this.listener.onChangeAffiliationClicked();
                }
            }
        };
        this.listener = changeAffiliationListener;
        this.passesResourceManager = passesResourceManager;
        initChildDelegateAdapters();
    }

    public void addAffiliationChangeButton(String str, String str2, String str3) {
        ((e) this).items.add(new AffiliationButtonItem(RecyclerViewConstants.BUTTON_ITEM_AFFILIATION_CHANGE, str, str2, str3));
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
    public void emptyScreen() {
        super.emptyScreen();
        this.vistaLoaderAdapter.stopVistaSpinner();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected int getNumberOfDelegateAdapters() {
        return 4;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected void initChildDelegateAdapters() {
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader_ap_commerce, this.passesResourceManager.getSalesLanding("loadingMessage"), getClass().getSimpleName());
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM_AFFILIATION_CHANGE, new AffiliationButtonAdapter(R.layout.item_button_change_affiliation, R.id.button_change_affiliation, this.changeAffiliationListener, this.passesResourceManager));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.LOADER_ITEM, this.vistaLoaderAdapter);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_ITEM, new TextAdapter(R.layout.item_warning_message, R.id.text_view_alert_description, false));
        ((e) this).delegateAdapters.k(1000, new TextAdapter(R.layout.item_disclaimer, R.id.disclaimer));
    }

    public void initSelectAll(String str, boolean z) {
        ((e) this).items.add(new SelectAllViewItem(z, str));
    }

    public void initTextAlert(String str) {
        ((e) this).items.add(new TextItem(str, RecyclerViewConstants.TEXT_ITEM));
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
