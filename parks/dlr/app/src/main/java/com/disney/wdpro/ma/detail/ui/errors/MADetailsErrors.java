package com.disney.wdpro.ma.detail.ui.errors;

import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "withRetry", "", "<init>", "(Z)V", "General", "CancelEntitlementsFailure", "EntitlementsRetrievalFailure", "EntitlementDataOutOfDateFailure", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$EntitlementDataOutOfDateFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$EntitlementsRetrievalFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$General;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class MADetailsErrors extends BaseBannerMessageType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$CancelEntitlementsFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class CancelEntitlementsFailure extends MADetailsErrors {

        @NotNull
        public static final CancelEntitlementsFailure INSTANCE = new CancelEntitlementsFailure();

        private CancelEntitlementsFailure() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$EntitlementDataOutOfDateFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class EntitlementDataOutOfDateFailure extends MADetailsErrors {

        @NotNull
        public static final EntitlementDataOutOfDateFailure INSTANCE = new EntitlementDataOutOfDateFailure();

        private EntitlementDataOutOfDateFailure() {
            super(true, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$EntitlementsRetrievalFailure;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "<init>", "()V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class EntitlementsRetrievalFailure extends MADetailsErrors {

        @NotNull
        public static final EntitlementsRetrievalFailure INSTANCE = new EntitlementsRetrievalFailure();

        private EntitlementsRetrievalFailure() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors$General;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "withRetry", "", "<init>", "(Z)V", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class General extends MADetailsErrors {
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

    public /* synthetic */ MADetailsErrors(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private MADetailsErrors(boolean z) {
        super(z);
    }
}
