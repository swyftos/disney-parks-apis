package com.disney.wdpro.secommerce.mvp.presenters;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.mvp.views.LearnMoreView;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.DscribeListItem;
import com.disney.wdpro.secommerce.util.DScribeStringBuilderUtil;
import com.disney.wdpro.secommerce.util.TextUtils;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.google.common.base.y;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class LearnMorePresenter extends SpecialEventsCommercePresenter<LearnMoreView> {
    private CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private o crashHelper;
    private DscribeInteractor dscribeInteractor;
    private SpecialEventCommerceDataManager specialEventCommerceDataManager;
    private SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;
    private String token;

    @Inject
    protected LearnMorePresenter(Bus bus, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceDataManager specialEventCommerceDataManager, DscribeInteractor dscribeInteractor, o oVar, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        super(bus);
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.specialEventCommerceDataManager = specialEventCommerceDataManager;
        this.dscribeInteractor = dscribeInteractor;
        this.crashHelper = oVar;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    private void showError(Throwable th) {
        ((LearnMoreView) this.view).clearViews();
        ((LearnMoreView) this.view).removeErrorLoader();
        ((LearnMoreView) this.view).showErrorBanner(th);
        ((LearnMoreView) this.view).displayErrorLoader();
    }

    public void fetchData() {
        if (this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMore() == null || y.b(this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMore().getText()) || !this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMore().getText().contains(SpecialEventCommerceConstants.SPLITTER_START) || !this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMore().getText().contains(SpecialEventCommerceConstants.SPLITTER_END)) {
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
            return;
        }
        String str = TextUtils.stringSplitter(TextUtils.stringSplitter(this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMore().getText(), SpecialEventCommerceConstants.SPLITTER_START)[1], SpecialEventCommerceConstants.SPLITTER_END)[0];
        this.token = str;
        this.dscribeInteractor.fetchData(str);
    }

    public String getScreenTitle() {
        return this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMoreLink() != null ? this.specialEventCommerceDataManager.getSelectedBrickItem().getLearnMoreLink().getText() : this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.LEARN_MORE_LABEL);
    }

    public void init() {
        ((LearnMoreView) this.view).setLearnMoreScreenTitle(getScreenTitle());
    }

    @Subscribe
    public void onLearnMoreEvent(DscribeInteractor.DscribeResponseEvent dscribeResponseEvent) {
        this.crashHelper.trackTimedActionEnd(SpecialEventCommerceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "LearnMore");
        if (dscribeResponseEvent.getPayload() == null || !dscribeResponseEvent.isSuccess()) {
            if (dscribeResponseEvent.getThrowable() != null) {
                dscribeResponseEvent.getThrowable().getMessage();
                showError(dscribeResponseEvent.getThrowable());
                return;
            }
            return;
        }
        try {
            if (((DscribeResponse) dscribeResponseEvent.getPayload()).getId().contains(this.token)) {
                DscribeListItem.Builder builder = new DscribeListItem.Builder();
                builder.setDscribeItemList(DScribeStringBuilderUtil.constructDscribe((DscribeResponse) dscribeResponseEvent.getPayload()));
                ((LearnMoreView) this.view).clearViews();
                ((LearnMoreView) this.view).displayLearnMoreDetails(builder.build());
            }
        } catch (Exception e) {
            e.getMessage();
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
        }
    }
}
