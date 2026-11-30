package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseBookingMapper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentAlertDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCtaDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentHeaderDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentIllustrationDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentStateroomsDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTermsConditionsDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTotalCardDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTotalDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCtaSectionItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DepositPaymentAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001%B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0017H\u0016J\u0012\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010!\u001a\u00020\u0013H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u001bH\u0016J\u0012\u0010$\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter;", "Lcom/go/disney/disneycruise/widget/adapter/MultiViewTypeAdapter;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentPinDelegate$DepositPaymentPinListener;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCtaDelegate$DepositPaymentCtaListener;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$DepositPaymentTermsConditionsListener;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentCreditCardDelegate$DepositPaymentMethodListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter$OnInteractionListener;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter$OnInteractionListener;)V", "depositPayment", "", "Lcom/go/disney/disneycruise/onboard/content/data/model/FutureCruiseSection;", "depositPaymentCta", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentCtaSectionItem;", "ctaPosition", "", "addAdapterInfo", "", "setDepositPaymentInfo", "updateCtaState", "enabled", "", "onDepositPaymentCtaClicked", "onDepositPaymentPinFieldChange", "pin", "", "onDepositPaymentPinLinkClicked", "onTermsCheckChanged", "checked", "onDepositPaymentTermsLinkClicked", "url", "onDepositPaymentMethodLinkClicked", "onDepositPaymentZipChanged", "value", "onHyperlinkClicked", "OnInteractionListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepositPaymentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepositPaymentAdapter.kt\ncom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
public final class DepositPaymentAdapter extends MultiViewTypeAdapter implements DepositPaymentPinDelegate.DepositPaymentPinListener, DepositPaymentCtaDelegate.DepositPaymentCtaListener, DepositPaymentTermsConditionsDelegate.DepositPaymentTermsConditionsListener, DepositPaymentCreditCardDelegate.DepositPaymentMethodListener, OnHyperlinkClickListener {
    private int ctaPosition;
    private List<FutureCruiseSection> depositPayment;
    private DepositPaymentCtaSectionItem depositPaymentCta;
    private final OnInteractionListener listener;

    /* JADX INFO: compiled from: DepositPaymentAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter$OnInteractionListener;", "", "onDepositPaymentCtaClicked", "", "onDepositPaymentPinFieldChange", "pin", "", "onDepositPaymentPinLinkClicked", "onDepositPaymentMethodLinkClicked", "onTermsCheckChanged", "checked", "", "onTermsLinkChecked", "url", "onDepositPaymentZipChanged", "zip", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnInteractionListener {
        void onDepositPaymentCtaClicked();

        void onDepositPaymentMethodLinkClicked();

        void onDepositPaymentPinFieldChange(String pin);

        void onDepositPaymentPinLinkClicked();

        void onDepositPaymentZipChanged(String zip);

        void onTermsCheckChanged(boolean checked);

        void onTermsLinkChecked(String url);
    }

    public DepositPaymentAdapter(OnInteractionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        putDelegate(ViewType.DEPOSIT_PAYMENT_HEADER.ordinal(), new DepositPaymentHeaderDelegate());
        putDelegate(ViewType.DEPOSIT_PAYMENT_STATEROOMS.ordinal(), new DepositPaymentStateroomsDelegate());
        putDelegate(ViewType.DEPOSIT_PAYMENT_METHOD.ordinal(), new DepositPaymentCreditCardDelegate(this));
        putDelegate(ViewType.DEPOSIT_PAYMENT_PIN.ordinal(), new DepositPaymentPinDelegate(this));
        putDelegate(ViewType.DEPOSIT_PAYMENT_TERMS_CONDITIONS.ordinal(), new DepositPaymentTermsConditionsDelegate(this, this));
        putDelegate(ViewType.DEPOSIT_PAYMENT_CTA.ordinal(), new DepositPaymentCtaDelegate(this));
        putDelegate(ViewType.DEPOSIT_PAYMENT_ILLUSTRATION.ordinal(), new DepositPaymentIllustrationDelegate());
        putDelegate(ViewType.DEPOSIT_PAYMENT_TOTAL.ordinal(), new DepositPaymentTotalDelegate());
        putDelegate(ViewType.DEPOSIT_PAYMENT_TOTAL_CARD.ordinal(), new DepositPaymentTotalCardDelegate());
        putDelegate(ViewType.DEPOSIT_PAYMENT_ALERT.ordinal(), new DepositPaymentAlertDelegate());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void addAdapterInfo() {
        Object next;
        clearItemList();
        List<FutureCruiseSection> list = this.depositPayment;
        List<FutureCruiseSection> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depositPayment");
            list = null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FutureCruiseSection) next).getCode(), FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_ALERT));
        int i = 0;
        boolean z = next != null;
        List<FutureCruiseSection> list3 = this.depositPayment;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depositPayment");
        } else {
            list2 = list3;
        }
        for (FutureCruiseSection futureCruiseSection : list2) {
            String code = futureCruiseSection.getCode();
            if (code != null) {
                int iHashCode = code.hashCode();
                if (iHashCode != -1173940100) {
                    if (iHashCode != 1070509625) {
                        if (iHashCode != 1070509678) {
                            switch (iHashCode) {
                                case 1070509647:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_METHOD)) {
                                        addItem(ViewType.DEPOSIT_PAYMENT_METHOD.ordinal(), futureCruiseSection.getValue());
                                    }
                                    break;
                                case 1070509648:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_STATEROOMS)) {
                                        addItem(ViewType.DEPOSIT_PAYMENT_STATEROOMS.ordinal(), futureCruiseSection.getValue());
                                    }
                                    break;
                                case 1070509649:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_TOTAL)) {
                                        if (z) {
                                            addItem(ViewType.DEPOSIT_PAYMENT_TOTAL.ordinal(), futureCruiseSection.getValue());
                                        } else {
                                            addItem(ViewType.DEPOSIT_PAYMENT_TOTAL_CARD.ordinal(), futureCruiseSection.getValue());
                                        }
                                    }
                                    break;
                                case 1070509650:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_PIN)) {
                                        addItem(ViewType.DEPOSIT_PAYMENT_PIN.ordinal(), futureCruiseSection.getValue());
                                    }
                                    break;
                                case 1070509651:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_TERMS)) {
                                        addItem(ViewType.DEPOSIT_PAYMENT_TERMS_CONDITIONS.ordinal(), futureCruiseSection.getValue());
                                    }
                                    break;
                                case 1070509652:
                                    if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_CTA)) {
                                        addItem(ViewType.DEPOSIT_PAYMENT_CTA.ordinal(), futureCruiseSection.getValue());
                                        Object value = futureCruiseSection.getValue();
                                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentCtaSectionItem");
                                        this.depositPaymentCta = (DepositPaymentCtaSectionItem) value;
                                        this.ctaPosition = i;
                                    }
                                    break;
                            }
                        } else if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_HEADER)) {
                            addItem(ViewType.DEPOSIT_PAYMENT_HEADER.ordinal(), futureCruiseSection.getValue());
                        }
                    } else if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_ALERT)) {
                        addItem(ViewType.DEPOSIT_PAYMENT_ALERT.ordinal(), futureCruiseSection.getValue());
                    }
                } else if (code.equals(FutureCruiseBookingMapper.SECTION_CODE_DEPOSIT_PAYMENT_ILLUSTRATION)) {
                    addItem(ViewType.DEPOSIT_PAYMENT_ILLUSTRATION.ordinal(), futureCruiseSection.getValue());
                }
            }
            i++;
        }
    }

    public final void setDepositPaymentInfo(List<FutureCruiseSection> depositPayment) {
        Intrinsics.checkNotNullParameter(depositPayment, "depositPayment");
        this.depositPayment = depositPayment;
        addAdapterInfo();
    }

    public final void updateCtaState(boolean enabled) {
        DepositPaymentCtaSectionItem depositPaymentCtaSectionItem = this.depositPaymentCta;
        if (depositPaymentCtaSectionItem != null) {
            depositPaymentCtaSectionItem.setEnabled(enabled);
        }
        List<FutureCruiseSection> list = this.depositPayment;
        List<FutureCruiseSection> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depositPayment");
            list = null;
        }
        list.get(this.ctaPosition).setValue(this.depositPaymentCta);
        int iOrdinal = ViewType.DEPOSIT_PAYMENT_CTA.ordinal();
        List<FutureCruiseSection> list3 = this.depositPayment;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depositPayment");
        } else {
            list2 = list3;
        }
        replaceItem(iOrdinal, list2.get(this.ctaPosition).getValue(), this.ctaPosition);
        notifyItemChanged(this.ctaPosition);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCtaDelegate.DepositPaymentCtaListener
    public void onDepositPaymentCtaClicked() {
        this.listener.onDepositPaymentCtaClicked();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate.DepositPaymentPinListener
    public void onDepositPaymentPinFieldChange(String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        this.listener.onDepositPaymentPinFieldChange(pin);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentPinDelegate.DepositPaymentPinListener
    public void onDepositPaymentPinLinkClicked() {
        this.listener.onDepositPaymentPinLinkClicked();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTermsConditionsDelegate.DepositPaymentTermsConditionsListener
    public void onTermsCheckChanged(boolean checked) {
        this.listener.onTermsCheckChanged(checked);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTermsConditionsDelegate.DepositPaymentTermsConditionsListener
    public void onDepositPaymentTermsLinkClicked(String url) {
        this.listener.onTermsLinkChecked(url);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate.DepositPaymentMethodListener
    public void onDepositPaymentMethodLinkClicked() {
        this.listener.onDepositPaymentMethodLinkClicked();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentCreditCardDelegate.DepositPaymentMethodListener
    public void onDepositPaymentZipChanged(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.listener.onDepositPaymentZipChanged(value);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        this.listener.onTermsLinkChecked(url);
    }
}
