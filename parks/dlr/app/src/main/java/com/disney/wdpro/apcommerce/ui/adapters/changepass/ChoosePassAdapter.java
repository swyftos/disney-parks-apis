package com.disney.wdpro.apcommerce.ui.adapters.changepass;

import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.ButtonAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.ImportantInformationDelegateAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SectionEligiblePassesAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.TitleAndTextAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.AffiliationButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderImageDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ImportantInformationDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.SectionUpdateListenerAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.StickyHeaderShadowAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.VistaLoaderAdapter;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AffiliationButtonItem;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.apcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.apcommerce.ui.model.LinkWithIconAndDescriptionSectionItem;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.support.sticky_header.f;
import com.disney.wdpro.support.sticky_header.l;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ChoosePassAdapter extends BaseChangePassAdapter implements l, ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener, LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener {
    private static final int VIEWS_TYPES_COUNT = 3;
    private int changeAffiliationButtonPosition;
    private final ButtonAdapter.ButtonAdapterListener changeAffiliationListener;
    private DisneyThemePark disneyThemePark;
    private Section<AnnualPassItem> eligiblePassesSection;
    private HeaderImageItem headerImageItem;
    private int headerLayout;
    private ChangeAffiliationListener listener;
    private d loaderViewItem;
    private final PassesResourceManager passesResourceManager;
    private final SectionUpdateListenerAdapter sectionUpdateListenerAdapter;
    private TitleAndDescriptionTextItem textHeader;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface ChangeAffiliationListener {
        void onAvailCalendarLinkClicked(String str, String str2);

        void onChangeAffiliationClicked();
    }

    public ChoosePassAdapter(BaseChangePassAdapter.BaseChangePassAdapterListener baseChangePassAdapterListener, ChangeAffiliationListener changeAffiliationListener, int i, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, a aVar, DisneyThemePark disneyThemePark) {
        super(baseChangePassAdapterListener, passesResourceManager, remoteConfiguration, aVar);
        this.changeAffiliationButtonPosition = 1;
        this.sectionUpdateListenerAdapter = new SectionUpdateListenerAdapter() { // from class: com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.1
            @Override // com.disney.wdpro.apcommerce.ui.adapters.SectionUpdateListenerAdapter, com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
            public void notifyItemsAndHeaderInserted(Section section, List list) {
                int sectionPosition = ChoosePassAdapter.this.getSectionPosition(section);
                ChoosePassAdapter.this.getItems().add(sectionPosition, section);
                ChoosePassAdapter.this.getItems().addAll(sectionPosition + 1, list);
                ChoosePassAdapter.this.notifyItemRangeInserted(sectionPosition, section.sizeIncludingSection());
            }
        };
        this.changeAffiliationListener = new ButtonAdapter.ButtonAdapterListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.2
            @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter.ButtonAdapterListener
            public void onButtonClicked() {
                if (ChoosePassAdapter.this.listener != null) {
                    ChoosePassAdapter.this.listener.onChangeAffiliationClicked();
                }
            }
        };
        this.headerLayout = i;
        this.passesResourceManager = passesResourceManager;
        this.listener = changeAffiliationListener;
        this.disneyThemePark = disneyThemePark;
        initChildDelegateAdapters();
        initSections();
        addSectionDelegates();
        initOtherAccessibilityDelegates();
        initGenericViews();
    }

    private void addSectionDelegates() {
        ((e) this).delegateAdapters.e(this.eligiblePassesSection.getViewType());
        ((e) this).delegateAdapters.k(this.eligiblePassesSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
    }

    private Section getSectionByViewType(int i) {
        if (i == this.eligiblePassesSection.getViewType()) {
            return this.eligiblePassesSection;
        }
        return null;
    }

    private int getSectionOffset(Section section) {
        return this.changeAffiliationButtonPosition + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSectionPosition(Section section) {
        int iIndexOf = ((e) this).items.indexOf(section);
        return iIndexOf == -1 ? getSectionOffset(section) : iIndexOf + 1;
    }

    private void initGenericViews() {
        this.loaderViewItem = new d(RecyclerViewConstants.LOADER_ITEM);
    }

    private void initOtherAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM_AFFILIATION_CHANGE, new ButtonAccessibilityAdapter(this.passesResourceManager.getSalesLanding("affiliationButton"), R.id.button_change_affiliation));
        ((b) this).accessibilityDelegateAdapters.k(this.eligiblePassesSection.getViewType(), new SectionEligiblePassesAccessibilityAdapter());
    }

    private void initSections() {
        String salesLanding = this.passesResourceManager.getSalesLanding("passSelectionTitle");
        this.eligiblePassesSection = new Section.SectionBuilder().viewType(RecyclerViewConstants.ELIGIBLE_PASSES_SECTION).setAccessibilityText(salesLanding).setText(salesLanding).countVisible(false).showBottomLine(false).listener(this.sectionUpdateListenerAdapter).build();
    }

    public void addAffiliationChangeButton(String str, String str2, String str3) {
        if (str2.isEmpty() && y.b(str3)) {
            return;
        }
        this.changeAffiliationButtonPosition = 2;
        int iIndexOf = indexOf(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM);
        int iIndexOf2 = indexOf(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM);
        int iIndexOf3 = indexOf(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM);
        if (iIndexOf != -1) {
            this.changeAffiliationButtonPosition++;
        }
        if (iIndexOf2 != -1) {
            this.changeAffiliationButtonPosition++;
        }
        if (iIndexOf3 != -1) {
            this.changeAffiliationButtonPosition++;
        }
        ((e) this).items.add(new AffiliationButtonItem(RecyclerViewConstants.BUTTON_ITEM_AFFILIATION_CHANGE, str, str2, str3));
    }

    public void addDisclaimer(String str, String str2) {
        TextItem textItem = new TextItem(str, 1000);
        textItem.setWebBaseUrl(str2);
        ((e) this).items.add(textItem);
    }

    public void addHeader() {
        boolean z = this.listener instanceof APSalesLandingFragment;
        HeaderImageItem headerImageItem = new HeaderImageItem(RecyclerViewConstants.IMAGE_ITEM_CHANGE_PASS);
        this.headerImageItem = headerImageItem;
        headerImageItem.setImageURL(z ? this.passesResourceManager.getSaleHeaderHeroImageUrl("heroImageURL") : this.passesResourceManager.getUpgradeHeaderHeroImageUrl("heroImageURL"));
        addViewTypeOnceAndNotify(this.headerImageItem);
    }

    public void addImportantInformation(String str, String str2, String str3, String str4) {
        addViewTypeOnceAndNotify(new ImportantInformationSectionItem(str, str2, str3, str4));
    }

    public void addTitleAndDescription(String str, String str2) {
        TitleAndDescriptionTextItem titleAndDescriptionTextItem = new TitleAndDescriptionTextItem();
        this.textHeader = titleAndDescriptionTextItem;
        titleAndDescriptionTextItem.setTitle(str);
        this.textHeader.setDescription(str2);
        addViewTypeOnceAndNotify(this.textHeader);
    }

    public void addViewLinkWithIconAndDescriptionSectionItem(LinkWithIconAndDescriptionSectionItem linkWithIconAndDescriptionSectionItem) {
        addViewTypeOnceAndNotify(linkWithIconAndDescriptionSectionItem);
    }

    public int getHeaderType(int i) {
        g gVar = (g) ((e) this).items.get(i);
        if (gVar instanceof AnnualPassItem) {
            return this.eligiblePassesSection.getViewType();
        }
        if (gVar instanceof Section) {
            return gVar.getViewType();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return 0;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected int getNumberOfDelegateAdapters() {
        return 3;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected void initAccessibilityDelegates() {
        super.initAccessibilityDelegates();
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new TitleAndTextAccessibilityAdapter());
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAccessibilityAdapter());
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    public void initAnnualPassItems(List<AnnualPassItem> list) {
        if (!this.eligiblePassesSection.isEmpty()) {
            initSections();
        }
        if (list.isEmpty()) {
            return;
        }
        this.eligiblePassesSection.addAllAndNotify(list);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    protected void initChildDelegateAdapters() {
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader_ap_commerce, "", getClass().getSimpleName());
        ((e) this).delegateAdapters.k(RecyclerViewConstants.IMAGE_ITEM_CHANGE_PASS, new HeaderImageDelegateAdapter(this.headerLayout));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.IMPORTANT_INFORMATION_SECTION_ITEM, new ImportantInformationDelegateAdapter(this, true));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM_AFFILIATION_CHANGE, new AffiliationButtonAdapter(R.layout.item_button_change_affiliation, R.id.button_change_affiliation, this.changeAffiliationListener, this.passesResourceManager));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.LOADER_ITEM, this.vistaLoaderAdapter);
        ((e) this).delegateAdapters.k(1000, new TextAdapter(R.layout.item_disclaimer, R.id.disclaimer));
    }

    public boolean isHeader(int i) {
        return ((e) this).items.get(i) instanceof Section;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.ImportantInformationDelegateAdapter.OnAvailCalendarLinkClickListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        ChangeAffiliationListener changeAffiliationListener = this.listener;
        if (changeAffiliationListener != null) {
            changeAffiliationListener.onAvailCalendarLinkClicked(str, str2);
        }
    }

    public void onBindHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        if (getSectionByViewType(i) != null) {
            ((c) ((e) this).delegateAdapters.e(i)).onBindViewHolder(g0Var, getSectionByViewType(i));
        }
    }

    public void onBindStickyHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        Section sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((f) ((e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(g0Var, sectionByViewType);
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

    public void removeItemsBelowImageHeader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        removeItemsAfterAndNotify(this.headerImageItem);
    }

    public void showEmptyScreen(String str) {
        this.vistaLoaderAdapter.stopVistaSpinner();
        removeItemsAfterAndNotify(this.textHeader);
        addTitleAndDescription(null, str);
    }

    public void showLoaderScreen(String str, String str2) {
        removeItemsAfterAndNotify(this.headerImageItem);
        addTitleAndDescription(str, str2);
        addViewTypeOnceAndNotify(this.loaderViewItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    public int positionInGroup(AnnualPassItem annualPassItem) {
        return this.eligiblePassesSection.indexOf(annualPassItem) + 1;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter
    public int size(AnnualPassItem annualPassItem) {
        return this.eligiblePassesSection.size();
    }
}
