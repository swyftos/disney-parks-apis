package com.disney.wdpro.ma.das.ui.errors;

import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "General", "PartyRetrievalFailure", "SingleExperienceAvailabilityFailure", "ReviewUnableToLoadSomeInformation", "CancelEntitlementsFailure", "PartySelectionErrors", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$General;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartyRetrievalFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$ReviewUnableToLoadSomeInformation;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$SingleExperienceAvailabilityFailure;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasErrors extends BaseBannerMessageType {
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class CancelEntitlementsFailure extends DasErrors {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        public CancelEntitlementsFailure() {
            Throwable th = null;
            this(false, th, 3, th);
        }

        public CancelEntitlementsFailure(boolean z, @Nullable Throwable th) {
            super(z, th, null);
        }

        public /* synthetic */ CancelEntitlementsFailure(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : th);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$General;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class General extends DasErrors {
        public static final int $stable = 8;

        public General(boolean z, @Nullable Throwable th) {
            super(z, th, null);
        }

        public /* synthetic */ General(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : th);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartyRetrievalFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class PartyRetrievalFailure extends DasErrors {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        public PartyRetrievalFailure() {
            Throwable th = null;
            this(th, 1, th);
        }

        public PartyRetrievalFailure(@Nullable Throwable th) {
            super(true, th, null);
        }

        public /* synthetic */ PartyRetrievalFailure(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "MaxPartyError", "EligibilityFailure", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors$EligibilityFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors$MaxPartyError;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static abstract class PartySelectionErrors extends DasErrors {
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors$EligibilityFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
        public static final class EligibilityFailure extends PartySelectionErrors {
            public static final int $stable = 8;

            public EligibilityFailure(boolean z, @Nullable Throwable th) {
                super(z, th, null);
            }

            public /* synthetic */ EligibilityFailure(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? null : th);
            }
        }

        public /* synthetic */ PartySelectionErrors(boolean z, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, th);
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors$MaxPartyError;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$PartySelectionErrors;", "partySize", "", "throwable", "", "<init>", "(ILjava/lang/Throwable;)V", "getPartySize", "()I", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
        public static final class MaxPartyError extends PartySelectionErrors {
            public static final int $stable = 8;
            private final int partySize;

            public MaxPartyError(int i, @Nullable Throwable th) {
                super(false, th, null);
                this.partySize = i;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            public /* synthetic */ MaxPartyError(int i, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, (i2 & 2) != 0 ? null : th);
            }
        }

        private PartySelectionErrors(boolean z, Throwable th) {
            super(z, th, null);
        }

        public /* synthetic */ PartySelectionErrors(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : th, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$ReviewUnableToLoadSomeInformation;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "withRetry", "", "throwable", "", "<init>", "(ZLjava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class ReviewUnableToLoadSomeInformation extends DasErrors {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        public ReviewUnableToLoadSomeInformation() {
            Throwable th = null;
            this(false, th, 3, th);
        }

        public ReviewUnableToLoadSomeInformation(boolean z, @Nullable Throwable th) {
            super(z, th, null);
        }

        public /* synthetic */ ReviewUnableToLoadSomeInformation(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : th);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrors$SingleExperienceAvailabilityFailure;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class SingleExperienceAvailabilityFailure extends DasErrors {
        public static final int $stable = 8;

        /* JADX WARN: Illegal instructions before constructor call */
        public SingleExperienceAvailabilityFailure() {
            Throwable th = null;
            this(th, 1, th);
        }

        public SingleExperienceAvailabilityFailure(@Nullable Throwable th) {
            super(true, th, null);
        }

        public /* synthetic */ SingleExperienceAvailabilityFailure(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }
    }

    public /* synthetic */ DasErrors(boolean z, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, th);
    }

    private DasErrors(boolean z, Throwable th) {
        super(z);
    }

    public /* synthetic */ DasErrors(boolean z, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : th, null);
    }
}
