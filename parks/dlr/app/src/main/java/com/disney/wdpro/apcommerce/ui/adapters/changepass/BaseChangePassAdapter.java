package com.disney.wdpro.apcommerce.ui.adapters.changepass;

import android.net.Uri;
import androidx.collection.m1;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.AnnualPassAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.CardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.ButtonItem;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.support.accessibility.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class BaseChangePassAdapter extends b implements BaseCardDelegateAdapter.AnnualPassCardListener, CardDelegateAdapter.OnBlockoutCalendarClickedListener, ButtonAdapter.ButtonAdapterListener, e<AnnualPassItem> {
    private static final int BASE_VIEW_TYPES_COUNT = 2;
    private a appVersionUtils;
    private BaseChangePassAdapterListener changePassAdapterListener;
    private final PassesResourceManager passesResourceManager;
    private RemoteConfiguration remoteConfiguration;

    public interface BaseChangePassAdapterListener {
        void onBlockoutCalendarClicked(String str);

        void onCardFlipped(boolean z, AnnualPassItem annualPassItem);

        void onComparePassesClicked();

        void onLinkClicked(Uri uri);

        void onPassItemSelected(AnnualPassItem annualPassItem);
    }

    public BaseChangePassAdapter(BaseChangePassAdapterListener baseChangePassAdapterListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration, a aVar) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(getNumberOfDelegateAdapters() + 2);
        ((b) this).accessibilityDelegateAdapters = new m1();
        this.changePassAdapterListener = baseChangePassAdapterListener;
        this.passesResourceManager = passesResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        initDelegateAdapter();
        initAccessibilityDelegates();
    }

    private void initDelegateAdapter() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.ANNUAL_PASS_ITEM, new CardDelegateAdapter(R.layout.item_annual_pass_card, this, this, this.passesResourceManager, this.remoteConfiguration, this.appVersionUtils));
    }

    public void emptyScreen() {
        removeItemsAfterAndNotify(-1);
    }

    protected abstract int getNumberOfDelegateAdapters();

    protected int getPassPosition(int i) {
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            if (getItemViewType(i3) == 201) {
                i2++;
            }
        }
        return i2;
    }

    protected int getTotalNumberOfPasses() {
        int i = 0;
        for (int i2 = 0; i2 < getItemCount(); i2++) {
            if (getItemViewType(i2) == 201) {
                i++;
            }
        }
        return i;
    }

    <T extends g> T getViewTypeByPosition(int i) {
        if (i == -1) {
            return null;
        }
        return (T) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
    }

    int indexOf(int i) {
        for (int i2 = 0; i2 < ((com.disney.wdpro.commons.adapter.e) this).items.size(); i2++) {
            if (((g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i2)).getViewType() == i) {
                return i2;
            }
        }
        return -1;
    }

    int indexOfLastItem(int i) {
        for (int size = ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1; size >= 0; size--) {
            if (((g) ((com.disney.wdpro.commons.adapter.e) this).items.get(size)).getViewType() == i) {
                return size;
            }
        }
        return -1;
    }

    protected void initAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.ANNUAL_PASS_ITEM, new AnnualPassAccessibilityAdapter(this, this.passesResourceManager));
    }

    public void initAnnualPassItems(List<AnnualPassItem> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
    }

    protected abstract void initChildDelegateAdapters();

    public void initCompareButton() {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new ButtonItem(RecyclerViewConstants.BUTTON_ITEM));
    }

    public void initNeedDetailsText() {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new d(RecyclerViewConstants.TEXT_ITEM_MORE_DETAILS));
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onBackCardFlipped(int i) {
        BaseChangePassAdapterListener baseChangePassAdapterListener = this.changePassAdapterListener;
        if (baseChangePassAdapterListener != null) {
            baseChangePassAdapterListener.onCardFlipped(false, (AnnualPassItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter.ButtonAdapterListener
    public void onButtonClicked() {
        BaseChangePassAdapterListener baseChangePassAdapterListener = this.changePassAdapterListener;
        if (baseChangePassAdapterListener != null) {
            baseChangePassAdapterListener.onComparePassesClicked();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.CardDelegateAdapter.OnBlockoutCalendarClickedListener
    public void onCardCalendarClicked(int i) {
        if (this.changePassAdapterListener != null) {
            this.changePassAdapterListener.onBlockoutCalendarClicked(((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof AnnualPassItem ? ((AnnualPassItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i)).getProductTypeId() : "");
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onCardPositionClicked(int i) {
        BaseChangePassAdapterListener baseChangePassAdapterListener = this.changePassAdapterListener;
        if (baseChangePassAdapterListener != null) {
            baseChangePassAdapterListener.onPassItemSelected((AnnualPassItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onFrontCardFlipped(int i) {
        BaseChangePassAdapterListener baseChangePassAdapterListener = this.changePassAdapterListener;
        if (baseChangePassAdapterListener != null) {
            baseChangePassAdapterListener.onCardFlipped(true, (AnnualPassItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter.AnnualPassCardListener
    public void onLinkClicked(Uri uri) {
        BaseChangePassAdapterListener baseChangePassAdapterListener = this.changePassAdapterListener;
        if (baseChangePassAdapterListener != null) {
            baseChangePassAdapterListener.onLinkClicked(uri);
        }
    }

    public abstract /* synthetic */ int positionInGroup(g gVar);

    public abstract /* synthetic */ int size(g gVar);

    int indexOf(int i, int i2) {
        int i3 = 1;
        for (int i4 = 0; i4 < ((com.disney.wdpro.commons.adapter.e) this).items.size(); i4++) {
            if (((g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i4)).getViewType() == i) {
                if (i3 == i2) {
                    return i4;
                }
                i3++;
            }
        }
        return -1;
    }
}
