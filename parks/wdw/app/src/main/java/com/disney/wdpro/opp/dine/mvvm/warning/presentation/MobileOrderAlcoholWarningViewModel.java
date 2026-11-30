package com.disney.wdpro.opp.dine.mvvm.warning.presentation;

import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.warning.domain.GetAlcoholWarningCopyUseCase;
import com.disney.wdpro.opp.dine.mvvm.warning.domain.model.AlcoholWarningCopy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.s0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/warning/domain/GetAlcoholWarningCopyUseCase;", "getAlcoholWarningCopyUseCase", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/warning/domain/GetAlcoholWarningCopyUseCase;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "init", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/warning/domain/GetAlcoholWarningCopyUseCase;", "Lpo0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel$MobileOrderAlcoholWarningState;", "alcoholWarningStateMutable", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "getAlcoholWarningState", "()Lkotlinx/coroutines/flow/StateFlow;", "alcoholWarningState", "MobileOrderAlcoholWarningState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderAlcoholWarningViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderAlcoholWarningViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,51:1\n230#2,5:52\n*S KotlinDebug\n*F\n+ 1 MobileOrderAlcoholWarningViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel\n*L\n33#1:52,5\n*E\n"})
public final class MobileOrderAlcoholWarningViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MobileOrderAlcoholWarningState> alcoholWarningStateMutable;

    @NotNull
    private final GetAlcoholWarningCopyUseCase getAlcoholWarningCopyUseCase;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningViewModel$MobileOrderAlcoholWarningState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "topText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "peptasiaIcon", "message", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopText", "()Ljava/lang/String;", "getTitle", "getPeptasiaIcon", "getMessage", "getCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderAlcoholWarningState {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String message;

        @Nullable
        private final String peptasiaIcon;

        @Nullable
        private final String title;

        @Nullable
        private final String topText;

        public MobileOrderAlcoholWarningState() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ MobileOrderAlcoholWarningState copy$default(MobileOrderAlcoholWarningState mobileOrderAlcoholWarningState, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mobileOrderAlcoholWarningState.topText;
            }
            if ((i & 2) != 0) {
                str2 = mobileOrderAlcoholWarningState.title;
            }
            if ((i & 4) != 0) {
                str3 = mobileOrderAlcoholWarningState.peptasiaIcon;
            }
            if ((i & 8) != 0) {
                str4 = mobileOrderAlcoholWarningState.message;
            }
            if ((i & 16) != 0) {
                str5 = mobileOrderAlcoholWarningState.cta;
            }
            String str6 = str5;
            String str7 = str3;
            return mobileOrderAlcoholWarningState.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopText() {
            return this.topText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPeptasiaIcon() {
            return this.peptasiaIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCta() {
            return this.cta;
        }

        @NotNull
        public final MobileOrderAlcoholWarningState copy(@Nullable String topText, @Nullable String title, @Nullable String peptasiaIcon, @Nullable String message, @Nullable String cta) {
            return new MobileOrderAlcoholWarningState(topText, title, peptasiaIcon, message, cta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderAlcoholWarningState)) {
                return false;
            }
            MobileOrderAlcoholWarningState mobileOrderAlcoholWarningState = (MobileOrderAlcoholWarningState) other;
            return Intrinsics.areEqual(this.topText, mobileOrderAlcoholWarningState.topText) && Intrinsics.areEqual(this.title, mobileOrderAlcoholWarningState.title) && Intrinsics.areEqual(this.peptasiaIcon, mobileOrderAlcoholWarningState.peptasiaIcon) && Intrinsics.areEqual(this.message, mobileOrderAlcoholWarningState.message) && Intrinsics.areEqual(this.cta, mobileOrderAlcoholWarningState.cta);
        }

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getPeptasiaIcon() {
            return this.peptasiaIcon;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTopText() {
            return this.topText;
        }

        public int hashCode() {
            String str = this.topText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.peptasiaIcon;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.message;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cta;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MobileOrderAlcoholWarningState(topText=" + this.topText + ", title=" + this.title + ", peptasiaIcon=" + this.peptasiaIcon + ", message=" + this.message + ", cta=" + this.cta + ")";
        }

        public MobileOrderAlcoholWarningState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.topText = str;
            this.title = str2;
            this.peptasiaIcon = str3;
            this.message = str4;
            this.cta = str5;
        }

        public /* synthetic */ MobileOrderAlcoholWarningState(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    @Inject
    public MobileOrderAlcoholWarningViewModel(@NotNull GetAlcoholWarningCopyUseCase getAlcoholWarningCopyUseCase) {
        Intrinsics.checkNotNullParameter(getAlcoholWarningCopyUseCase, "getAlcoholWarningCopyUseCase");
        this.getAlcoholWarningCopyUseCase = getAlcoholWarningCopyUseCase;
        this.alcoholWarningStateMutable = s0.a(new MobileOrderAlcoholWarningState(null, null, null, null, null, 31, null));
    }

    @NotNull
    public final StateFlow<MobileOrderAlcoholWarningState> getAlcoholWarningState() {
        return this.alcoholWarningStateMutable;
    }

    public final void init(@Nullable String message) {
        Object value;
        AlcoholWarningCopy alcoholWarningCopyInvoke = this.getAlcoholWarningCopyUseCase.invoke(message);
        d0<MobileOrderAlcoholWarningState> d0Var = this.alcoholWarningStateMutable;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, ((MobileOrderAlcoholWarningState) value).copy(alcoholWarningCopyInvoke.getTopText(), alcoholWarningCopyInvoke.getTitle(), alcoholWarningCopyInvoke.getPeptasiaIcon(), alcoholWarningCopyInvoke.getMessage(), alcoholWarningCopyInvoke.getCta())));
    }
}
