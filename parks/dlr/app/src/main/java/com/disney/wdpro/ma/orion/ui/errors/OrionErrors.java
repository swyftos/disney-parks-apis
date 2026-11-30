package com.disney.wdpro.ma.orion.ui.errors;

import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "withRetry", "", "<init>", "(Z)V", "General", "PartyLimitReached", "EligibilityRetrievalFailure", "UnableToDisplay", "OfferCreationFailure", "BasketCreationFailure", "CancelEntitlementsFailure", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$BasketCreationFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$EligibilityRetrievalFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$General;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$OfferCreationFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$PartyLimitReached;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$UnableToDisplay;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionErrors extends BaseBannerMessageType {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$BasketCreationFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "withRetry", "", "<init>", "(Z)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BasketCreationFailure extends OrionErrors {
        public static final int $stable = 8;

        public BasketCreationFailure() {
            this(false, 1, null);
        }

        public BasketCreationFailure(boolean z) {
            super(z, null);
        }

        public /* synthetic */ BasketCreationFailure(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "withRetry", "", "<init>", "(Z)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CancelEntitlementsFailure extends OrionErrors {
        public static final int $stable = 8;

        public CancelEntitlementsFailure() {
            this(false, 1, null);
        }

        public CancelEntitlementsFailure(boolean z) {
            super(z, null);
        }

        public /* synthetic */ CancelEntitlementsFailure(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$EligibilityRetrievalFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "withRetry", "", "<init>", "(Z)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EligibilityRetrievalFailure extends OrionErrors {
        public static final int $stable = 8;

        public EligibilityRetrievalFailure(boolean z) {
            super(z, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$General;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "withRetry", "", "<init>", "(Z)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class General extends OrionErrors {
        public static final int $stable = 8;

        public General() {
            this(false, 1, null);
        }

        public General(boolean z) {
            super(z, null);
        }

        public /* synthetic */ General(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$OfferCreationFailure;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OfferCreationFailure extends OrionErrors {

        @NotNull
        public static final OfferCreationFailure INSTANCE = new OfferCreationFailure();
        public static final int $stable = 8;

        private OfferCreationFailure() {
            super(true, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$PartyLimitReached;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "partySize", "", "<init>", "(I)V", "getPartySize", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartyLimitReached extends OrionErrors {
        public static final int $stable = 8;
        private final int partySize;

        public PartyLimitReached(int i) {
            super(false, null);
            this.partySize = i;
        }

        public final int getPartySize() {
            return this.partySize;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors$UnableToDisplay;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnableToDisplay extends OrionErrors {

        @NotNull
        public static final UnableToDisplay INSTANCE = new UnableToDisplay();
        public static final int $stable = 8;

        private UnableToDisplay() {
            super(true, null);
        }
    }

    public /* synthetic */ OrionErrors(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private OrionErrors(boolean z) {
        super(z);
    }
}
