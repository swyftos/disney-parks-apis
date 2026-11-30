package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "", "<init>", "()V", "ErrorProcessCard", "ErrorLibrarySession", "ErrorDpayInstanceNotFound", "GeneralError", "CardSaveSuccess", "CardInputInvalid", "CardProcessSuccess", "NoError", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardInputInvalid;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardProcessSuccess;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardSaveSuccess;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorDpayInstanceNotFound;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorLibrarySession;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorProcessCard;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$GeneralError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$NoError;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OlciAddCreditCardError {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardInputInvalid;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardInputInvalid extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final CardInputInvalid INSTANCE = new CardInputInvalid();

        private CardInputInvalid() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardProcessSuccess;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardProcessSuccess extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final CardProcessSuccess INSTANCE = new CardProcessSuccess();

        private CardProcessSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$CardSaveSuccess;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardSaveSuccess extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final CardSaveSuccess INSTANCE = new CardSaveSuccess();

        private CardSaveSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorDpayInstanceNotFound;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorDpayInstanceNotFound extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final ErrorDpayInstanceNotFound INSTANCE = new ErrorDpayInstanceNotFound();

        private ErrorDpayInstanceNotFound() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorLibrarySession;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorLibrarySession extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final ErrorLibrarySession INSTANCE = new ErrorLibrarySession();

        private ErrorLibrarySession() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$ErrorProcessCard;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorProcessCard extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final ErrorProcessCard INSTANCE = new ErrorProcessCard();

        private ErrorProcessCard() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$GeneralError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GeneralError extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final GeneralError INSTANCE = new GeneralError();

        private GeneralError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError$NoError;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoError extends OlciAddCreditCardError {
        public static final int $stable = 0;

        @NotNull
        public static final NoError INSTANCE = new NoError();

        private NoError() {
            super(null);
        }
    }

    public /* synthetic */ OlciAddCreditCardError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OlciAddCreditCardError() {
    }
}
