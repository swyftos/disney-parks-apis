package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error;

import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragmentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Ln1/b2;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragmentViewModel$ErrorFragmentState;", "_errorScreenState", "Ln1/b2;", "state", "getState", "()Ln1/b2;", "ErrorFragmentState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeListErrorFragmentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final b2<ErrorFragmentState> _errorScreenState;

    @NotNull
    private final b2<ErrorFragmentState> state;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/MobileOrderHomeListErrorFragmentViewModel$ErrorFragmentState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headingText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subHeadingText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeadingText", "()Ljava/lang/String;", "getSubHeadingText", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorFragmentState {
        public static final int $stable = 0;

        @NotNull
        private final String headingText;

        @Nullable
        private final String subHeadingText;

        public ErrorFragmentState(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "headingText");
            this.headingText = str;
            this.subHeadingText = str2;
        }

        public static /* synthetic */ ErrorFragmentState copy$default(ErrorFragmentState errorFragmentState, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorFragmentState.headingText;
            }
            if ((i & 2) != 0) {
                str2 = errorFragmentState.subHeadingText;
            }
            return errorFragmentState.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeadingText() {
            return this.headingText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubHeadingText() {
            return this.subHeadingText;
        }

        @NotNull
        public final ErrorFragmentState copy(@NotNull String headingText, @Nullable String subHeadingText) {
            Intrinsics.checkNotNullParameter(headingText, "headingText");
            return new ErrorFragmentState(headingText, subHeadingText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorFragmentState)) {
                return false;
            }
            ErrorFragmentState errorFragmentState = (ErrorFragmentState) other;
            return Intrinsics.areEqual(this.headingText, errorFragmentState.headingText) && Intrinsics.areEqual(this.subHeadingText, errorFragmentState.subHeadingText);
        }

        @NotNull
        public final String getHeadingText() {
            return this.headingText;
        }

        @Nullable
        public final String getSubHeadingText() {
            return this.subHeadingText;
        }

        public int hashCode() {
            int iHashCode = this.headingText.hashCode() * 31;
            String str = this.subHeadingText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ErrorFragmentState(headingText=" + this.headingText + ", subHeadingText=" + this.subHeadingText + ")";
        }
    }

    @Inject
    public MobileOrderHomeListErrorFragmentViewModel(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        b2<ErrorFragmentState> b2VarI = j4.i(new ErrorFragmentState(mobileOrderCopyProvider.getMaxOrdersErrorsBodyTitle(), mobileOrderCopyProvider.getMaxOrdersErrorsBodyDetail()), (i4) null, 2, (Object) null);
        this._errorScreenState = b2VarI;
        this.state = b2VarI;
    }

    @NotNull
    public final b2<ErrorFragmentState> getState() {
        return this.state;
    }
}
