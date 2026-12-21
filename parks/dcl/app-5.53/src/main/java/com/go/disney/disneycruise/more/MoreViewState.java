package com.go.disney.disneycruise.more;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.more.adapter.MoreScreenModelWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoreViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/more/MoreViewState;", "", "<init>", "()V", "GuestUnauthenticated", "GuestAuthenticated", "Lcom/go/disney/disneycruise/more/MoreViewState$GuestAuthenticated;", "Lcom/go/disney/disneycruise/more/MoreViewState$GuestUnauthenticated;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class MoreViewState {
    public /* synthetic */ MoreViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MoreViewState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/more/MoreViewState$GuestUnauthenticated;", "Lcom/go/disney/disneycruise/more/MoreViewState;", "Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "moreScreenModelWrapper", "Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "getMoreScreenModelWrapper", "()Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GuestUnauthenticated extends MoreViewState {
        private final MoreScreenModelWrapper moreScreenModelWrapper;

        public final MoreScreenModelWrapper getMoreScreenModelWrapper() {
            return this.moreScreenModelWrapper;
        }
    }

    private MoreViewState() {
    }

    /* JADX INFO: compiled from: MoreViewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/more/MoreViewState$GuestAuthenticated;", "Lcom/go/disney/disneycruise/more/MoreViewState;", "moreScreenModelWrapper", "Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "<init>", "(Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;)V", "getMoreScreenModelWrapper", "()Lcom/go/disney/disneycruise/more/adapter/MoreScreenModelWrapper;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GuestAuthenticated extends MoreViewState {
        private final MoreScreenModelWrapper moreScreenModelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuestAuthenticated(MoreScreenModelWrapper moreScreenModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(moreScreenModelWrapper, "moreScreenModelWrapper");
            this.moreScreenModelWrapper = moreScreenModelWrapper;
        }

        public final MoreScreenModelWrapper getMoreScreenModelWrapper() {
            return this.moreScreenModelWrapper;
        }
    }
}
