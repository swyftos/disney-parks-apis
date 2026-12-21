package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewDA;
import com.go.disney.disneycruise.common.adapter.ContentTextDA;
import com.go.disney.disneycruise.common.adapter.GratuityHeaderImageViewDA;
import com.go.disney.disneycruise.common.adapter.LabelViewDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.adapter.PartySelectDA;
import com.go.disney.disneycruise.common.adapter.PurchasePinViewDA;
import com.go.disney.disneycruise.common.adapter.TipSelectorViewDA;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.adapter.delegates.DefaultHalfStackDelegateAdapter;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HeaderHalfStackDelegateAdapter;
import com.go.disney.disneycruise.halfstack.adapter.delegates.IconHalfStackDelegateAdapter;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class HalfStackModule {
    private HalfStackListener listener;

    public HalfStackModule(HalfStackListener halfStackListener) {
        this.listener = halfStackListener;
    }

    @Provides
    @Named(HalfStackDialogFragment.HEADER_ADAPTER)
    DclBaseAdapter provideHalfStackHeaderAdapter(@Named(HalfStackDialogFragment.DELEGATE_HEADER_MAP) Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return new DclBaseAdapter(map, context);
    }

    @Provides
    @Named(HalfStackDialogFragment.CONTENT_ADAPTER)
    DclBaseAdapter provideHalfStackContentAdapter(@Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP) Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return new DclBaseAdapter(map, context);
    }

    @Provides
    @Named(HalfStackDialogFragment.FOOTER_ADAPTER)
    DclBaseAdapter provideHalfStackFooterAdapter(@Named(HalfStackDialogFragment.DELEGATE_FOOTER_MAP) Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return new DclBaseAdapter(map, context);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_HEADER_MAP)
    DelegateAdapter<?, ?> provideTestAdapterHeader() {
        return new DefaultHalfStackDelegateAdapter(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_HEADER_MAP)
    DelegateAdapter<?, ?> provideHeaderDelegateAdapter() {
        return new HeaderHalfStackDelegateAdapter();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_HEADER_MAP)
    DelegateAdapter<?, ?> provideGratuityHeaderAdapter() {
        return new GratuityHeaderImageViewDA();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideTestAdapterContent() {
        return new DefaultHalfStackDelegateAdapter(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideIconDelegateAdapter() {
        return new IconHalfStackDelegateAdapter(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> providePartySelectDelegateAdapter() {
        return new PartySelectDA(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideListItemDividerDelegateAdapter() {
        return new ListItemDividerDA();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideTipSelectAdapter() {
        return new TipSelectorViewDA(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideTransactionTitlePriceView() {
        return new LabelViewDA();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> provideMagicBandContentView() {
        return new ContentTextDA();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_HEADER_MAP)
    DelegateAdapter<?, ?> provideLabelViewForHeader() {
        return new LabelViewDA();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_FOOTER_MAP)
    DelegateAdapter<?, ?> provideTestAdapterFooter() {
        return new DefaultHalfStackDelegateAdapter(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_FOOTER_MAP)
    DelegateAdapter<?, ?> provideFooterDelegateAdapter() {
        return new HeaderHalfStackDelegateAdapter();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_FOOTER_MAP)
    DelegateAdapter<?, ?> provideButtonLayoutDelegateAdapter() {
        return new ButtonsLayoutViewDA(this.listener);
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_FOOTER_MAP)
    DelegateAdapter<?, ?> provideBlankSPaceDelegateAdapter() {
        return new BlankSpaceDelegate();
    }

    @Provides
    @Named(HalfStackDialogFragment.DELEGATE_CONTENT_MAP)
    DelegateAdapter<?, ?> providePurchasePinViewDA() {
        return new PurchasePinViewDA(this.listener);
    }
}
