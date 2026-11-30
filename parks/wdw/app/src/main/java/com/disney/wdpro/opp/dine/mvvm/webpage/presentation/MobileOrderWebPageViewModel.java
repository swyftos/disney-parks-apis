package com.disney.wdpro.opp.dine.mvvm.webpage.presentation;

import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.webpage.domain.model.TermsAndConditionsModel;
import com.disney.wdpro.opp.dine.mvvm.webpage.domain.use_case.GetTermsAndConditionsUseCase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/use_case/GetTermsAndConditionsUseCase;", "termsAndConditionsUseCase", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/use_case/GetTermsAndConditionsUseCase;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loadTermsAndConditions", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headerTitle", "url", "loadWebPage", "(Ljava/lang/String;Ljava/lang/String;)V", "onPageFinished", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/use_case/GetTermsAndConditionsUseCase;", "getTermsAndConditionsUseCase", "()Lcom/disney/wdpro/opp/dine/mvvm/webpage/domain/use_case/GetTermsAndConditionsUseCase;", "Lpo0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel$WebPageState;", "_webPageState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "webPageState", "Lkotlinx/coroutines/flow/StateFlow;", "getWebPageState", "()Lkotlinx/coroutines/flow/StateFlow;", "WebPageState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderWebPageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderWebPageViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,70:1\n230#2,5:71\n230#2,5:76\n230#2,5:81\n*S KotlinDebug\n*F\n+ 1 MobileOrderWebPageViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel\n*L\n37#1:71,5\n47#1:76,5\n56#1:81,5\n*E\n"})
public final class MobileOrderWebPageViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<WebPageState> _webPageState;

    @NotNull
    private final GetTermsAndConditionsUseCase termsAndConditionsUseCase;

    @NotNull
    private final StateFlow<WebPageState> webPageState;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel$WebPageState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", "baseUrl", "content", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoading", "()Z", "getTitle", "()Ljava/lang/String;", "getUrl", "getBaseUrl", "getContent", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WebPageState {
        public static final int $stable = 0;

        @Nullable
        private final String baseUrl;

        @Nullable
        private final String content;
        private final boolean loading;

        @Nullable
        private final String title;

        @Nullable
        private final String url;

        public WebPageState() {
            this(false, null, null, null, null, 31, null);
        }

        public static /* synthetic */ WebPageState copy$default(WebPageState webPageState, boolean z, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = webPageState.loading;
            }
            if ((i & 2) != 0) {
                str = webPageState.title;
            }
            if ((i & 4) != 0) {
                str2 = webPageState.url;
            }
            if ((i & 8) != 0) {
                str3 = webPageState.baseUrl;
            }
            if ((i & 16) != 0) {
                str4 = webPageState.content;
            }
            String str5 = str4;
            String str6 = str2;
            return webPageState.copy(z, str, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final WebPageState copy(boolean loading, @Nullable String title, @Nullable String url, @Nullable String baseUrl, @Nullable String content) {
            return new WebPageState(loading, title, url, baseUrl, content);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebPageState)) {
                return false;
            }
            WebPageState webPageState = (WebPageState) other;
            return this.loading == webPageState.loading && Intrinsics.areEqual(this.title, webPageState.title) && Intrinsics.areEqual(this.url, webPageState.url) && Intrinsics.areEqual(this.baseUrl, webPageState.baseUrl) && Intrinsics.areEqual(this.content, webPageState.content);
        }

        @Nullable
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loading) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.url;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.baseUrl;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.content;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "WebPageState(loading=" + this.loading + ", title=" + this.title + ", url=" + this.url + ", baseUrl=" + this.baseUrl + ", content=" + this.content + ")";
        }

        public WebPageState(boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.loading = z;
            this.title = str;
            this.url = str2;
            this.baseUrl = str3;
            this.content = str4;
        }

        public /* synthetic */ WebPageState(boolean z, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
        }
    }

    @Inject
    public MobileOrderWebPageViewModel(@NotNull GetTermsAndConditionsUseCase getTermsAndConditionsUseCase) {
        Intrinsics.checkNotNullParameter(getTermsAndConditionsUseCase, "termsAndConditionsUseCase");
        this.termsAndConditionsUseCase = getTermsAndConditionsUseCase;
        d0<WebPageState> d0VarA = s0.a(new WebPageState(true, null, null, null, null, 30, null));
        this._webPageState = d0VarA;
        this.webPageState = k.c(d0VarA);
    }

    @NotNull
    public final GetTermsAndConditionsUseCase getTermsAndConditionsUseCase() {
        return this.termsAndConditionsUseCase;
    }

    @NotNull
    public final StateFlow<WebPageState> getWebPageState() {
        return this.webPageState;
    }

    public final void loadTermsAndConditions() {
        Object value;
        TermsAndConditionsModel termsAndConditionsModelInvoke = this.termsAndConditionsUseCase.invoke();
        d0<WebPageState> d0Var = this._webPageState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, WebPageState.copy$default((WebPageState) value, false, termsAndConditionsModelInvoke.getTitle(), null, termsAndConditionsModelInvoke.getBaseUrl(), termsAndConditionsModelInvoke.getContentData(), 5, null)));
    }

    public final void loadWebPage(@NotNull String headerTitle, @NotNull String url) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(url, "url");
        d0<WebPageState> d0Var = this._webPageState;
        while (true) {
            Object value = d0Var.getValue();
            String str = headerTitle;
            String str2 = url;
            if (d0Var.c(value, WebPageState.copy$default((WebPageState) value, false, str, str2, null, null, 25, null))) {
                return;
            }
            headerTitle = str;
            url = str2;
        }
    }

    public final void onPageFinished() {
        Object value;
        d0<WebPageState> d0Var = this._webPageState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, WebPageState.copy$default((WebPageState) value, false, null, null, null, null, 30, null)));
    }
}
