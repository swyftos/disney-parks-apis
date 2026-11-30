package com.disney.wdpro.opp.dine.mvvm.learn_more.presentation;

import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lpo0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel$SipAndSavorState;", "_sipAndSavorState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "sipAndSavorState", "Lkotlinx/coroutines/flow/StateFlow;", "getSipAndSavorState", "()Lkotlinx/coroutines/flow/StateFlow;", "SipAndSavorState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SipAndSavorLearnMoreViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<SipAndSavorState> _sipAndSavorState;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final StateFlow<SipAndSavorState> sipAndSavorState;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/learn_more/presentation/SipAndSavorLearnMoreViewModel$SipAndSavorState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContentText", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SipAndSavorState {
        public static final int $stable = 0;

        @NotNull
        private final String contentText;

        @NotNull
        private final String title;

        public SipAndSavorState(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "contentText");
            this.title = str;
            this.contentText = str2;
        }

        public static /* synthetic */ SipAndSavorState copy$default(SipAndSavorState sipAndSavorState, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sipAndSavorState.title;
            }
            if ((i & 2) != 0) {
                str2 = sipAndSavorState.contentText;
            }
            return sipAndSavorState.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContentText() {
            return this.contentText;
        }

        @NotNull
        public final SipAndSavorState copy(@NotNull String title, @NotNull String contentText) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(contentText, "contentText");
            return new SipAndSavorState(title, contentText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SipAndSavorState)) {
                return false;
            }
            SipAndSavorState sipAndSavorState = (SipAndSavorState) other;
            return Intrinsics.areEqual(this.title, sipAndSavorState.title) && Intrinsics.areEqual(this.contentText, sipAndSavorState.contentText);
        }

        @NotNull
        public final String getContentText() {
            return this.contentText;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.contentText.hashCode();
        }

        @NotNull
        public String toString() {
            return "SipAndSavorState(title=" + this.title + ", contentText=" + this.contentText + ")";
        }
    }

    @Inject
    public SipAndSavorLearnMoreViewModel(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.copyProvider = mobileOrderCopyProvider;
        d0<SipAndSavorState> d0VarA = s0.a(new SipAndSavorState(mobileOrderCopyProvider.getSipAndSavorSectionHeader(), mobileOrderCopyProvider.getSipAndSavorLearnMoreContent()));
        this._sipAndSavorState = d0VarA;
        this.sipAndSavorState = k.c(d0VarA);
    }

    @NotNull
    public final MobileOrderCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    @NotNull
    public final StateFlow<SipAndSavorState> getSipAndSavorState() {
        return this.sipAndSavorState;
    }
}
