package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H¦@¢\u0006\u0004\b\t\u0010\u0006J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u000bH&J\b\u0010\u0013\u001a\u00020\u000bH&J\b\u0010\u0014\u001a\u00020\u000bH&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "", "fetchPaymentSession", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "fetchPaymentSession-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPaymentSessionDetails", "", "fetchPaymentSessionDetails-IoAF18A", "trackPaymentError", "", SelfEncodeViewModel.ERROR_CODE_KEY, "", CallDialogFragment.MESSAGE_ARGS, "saveCard", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "removeCard", "cleanPaymentSession", "disableCardStep", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CreditCardRepository {
    void cleanPaymentSession();

    void disableCardStep();

    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSession-IoAF18A */
    Object mo77fetchPaymentSessionIoAF18A(@NotNull Continuation<? super Result<DpayScreenData>> continuation);

    @Nullable
    /* JADX INFO: renamed from: fetchPaymentSessionDetails-IoAF18A */
    Object mo78fetchPaymentSessionDetailsIoAF18A(@NotNull Continuation<? super Result<Boolean>> continuation);

    void removeCard();

    void saveCard(@Nullable Card card);

    void trackPaymentError(@NotNull String errorCode, @Nullable String message);
}
