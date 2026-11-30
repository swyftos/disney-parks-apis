package com.disney.wdpro.hawkeye.ui.hub.manage.media.pin;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0003567B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010(R\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010+R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010$R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\"0/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u001d\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0/8F¢\u0006\u0006\u001a\u0004\b3\u00101¨\u00068"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Lis/a;", "contentRepository", "Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;", "saveNewPin", "Lex/a;", "analyticsHelper", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;Lex/a;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "", "y", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)V", "", "newPin", "confirmationPin", "A", "(Ljava/lang/String;Ljava/lang/String;)V", "z", "()V", "Lcv/b;", "selectedMedia", "w", "(Lcv/b;)V", "onBackPressed", "Lhr/b;", "Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;", "Lex/a;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;", "_screenContentLiveData", "Landroidx/lifecycle/r0;", "", "isViewShowed", "Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "content", "Lis/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a;", "_pinResetResult", "Landroidx/lifecycle/m0;", "getViewState", "()Landroidx/lifecycle/m0;", "viewState", "x", "pinResetResult", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<MAConsumeOnceEvent<a>> _pinResetResult;

    @NotNull
    private final r0<c> _screenContentLiveData;
    private HawkeyeSettingsModalAnalyticsData analyticsData;

    @NotNull
    private final ex.a analyticsHelper;
    private is.a content;

    @NotNull
    private final hr.b<is.a> contentRepository;
    private HawkeyeHubGuest guest;
    private boolean isViewShowed;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.pin.usecase.a saveNewPin;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.k$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility loadingDescription;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "loadingDescription");
                this.loadingDescription = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getLoadingDescription() {
                return this.loadingDescription;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loadingDescription, ((Loading) other).loadingDescription);
            }

            public int hashCode() {
                return this.loadingDescription.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loadingDescription=" + this.loadingDescription + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.k$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$b;", "pinResultMessage", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$b;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Result extends a {
            public static final int $stable = 0;

            @NotNull
            private final PinResultMessage pinResultMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Result(@NotNull PinResultMessage pinResultMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(pinResultMessage, "pinResultMessage");
                this.pinResultMessage = pinResultMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final PinResultMessage getPinResultMessage() {
                return this.pinResultMessage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Result) && Intrinsics.areEqual(this.pinResultMessage, ((Result) other).pinResultMessage);
            }

            public int hashCode() {
                return this.pinResultMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(pinResultMessage=" + this.pinResultMessage + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.k$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$b;", "", "", "title", CallDialogFragment.MESSAGE_ARGS, "actionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PinResultMessage {
        public static final int $stable = 0;

        @NotNull
        private final String actionText;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public PinResultMessage(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, CallDialogFragment.MESSAGE_ARGS);
            Intrinsics.checkNotNullParameter(str3, "actionText");
            this.title = str;
            this.message = str2;
            this.actionText = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActionText() {
            return this.actionText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PinResultMessage)) {
                return false;
            }
            PinResultMessage pinResultMessage = (PinResultMessage) other;
            return Intrinsics.areEqual(this.title, pinResultMessage.title) && Intrinsics.areEqual(this.message, pinResultMessage.message) && Intrinsics.areEqual(this.actionText, pinResultMessage.actionText);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.actionText.hashCode();
        }

        @NotNull
        public String toString() {
            return "PinResultMessage(title=" + this.title + ", message=" + this.message + ", actionText=" + this.actionText + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.k$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "pinViewTitle", "pinRequirements", "newPinFieldHint", "confirmPinFieldHint", "resetPinCta", "pinDisclaimer", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "b", "a", "f", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentLoaded extends c {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility confirmPinFieldHint;

            @NotNull
            private final TextWithAccessibility newPinFieldHint;

            @NotNull
            private final TextWithAccessibility pinDisclaimer;

            @NotNull
            private final TextWithAccessibility pinRequirements;

            @NotNull
            private final TextWithAccessibility pinViewTitle;

            @NotNull
            private final TextWithAccessibility resetPinCta;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentLoaded(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "pinViewTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "pinRequirements");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "newPinFieldHint");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "confirmPinFieldHint");
                Intrinsics.checkNotNullParameter(textWithAccessibility5, "resetPinCta");
                Intrinsics.checkNotNullParameter(textWithAccessibility6, "pinDisclaimer");
                this.pinViewTitle = textWithAccessibility;
                this.pinRequirements = textWithAccessibility2;
                this.newPinFieldHint = textWithAccessibility3;
                this.confirmPinFieldHint = textWithAccessibility4;
                this.resetPinCta = textWithAccessibility5;
                this.pinDisclaimer = textWithAccessibility6;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getConfirmPinFieldHint() {
                return this.confirmPinFieldHint;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getNewPinFieldHint() {
                return this.newPinFieldHint;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getPinDisclaimer() {
                return this.pinDisclaimer;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextWithAccessibility getPinRequirements() {
                return this.pinRequirements;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final TextWithAccessibility getPinViewTitle() {
                return this.pinViewTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContentLoaded)) {
                    return false;
                }
                ContentLoaded contentLoaded = (ContentLoaded) other;
                return Intrinsics.areEqual(this.pinViewTitle, contentLoaded.pinViewTitle) && Intrinsics.areEqual(this.pinRequirements, contentLoaded.pinRequirements) && Intrinsics.areEqual(this.newPinFieldHint, contentLoaded.newPinFieldHint) && Intrinsics.areEqual(this.confirmPinFieldHint, contentLoaded.confirmPinFieldHint) && Intrinsics.areEqual(this.resetPinCta, contentLoaded.resetPinCta) && Intrinsics.areEqual(this.pinDisclaimer, contentLoaded.pinDisclaimer);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TextWithAccessibility getResetPinCta() {
                return this.resetPinCta;
            }

            public int hashCode() {
                return (((((((((this.pinViewTitle.hashCode() * 31) + this.pinRequirements.hashCode()) * 31) + this.newPinFieldHint.hashCode()) * 31) + this.confirmPinFieldHint.hashCode()) * 31) + this.resetPinCta.hashCode()) * 31) + this.pinDisclaimer.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentLoaded(pinViewTitle=" + this.pinViewTitle + ", pinRequirements=" + this.pinRequirements + ", newPinFieldHint=" + this.newPinFieldHint + ", confirmPinFieldHint=" + this.confirmPinFieldHint + ", resetPinCta=" + this.resetPinCta + ", pinDisclaimer=" + this.pinDisclaimer + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/pin/k$c;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends c {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.pin.HawkeyeManagePinViewModel$resetGuestPin$1", f = "HawkeyeManagePinViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationPin;
        final /* synthetic */ String $newPin;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ps.d.values().length];
                try {
                    iArr[ps.d.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ps.d.PIN_MISMATCH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ps.d.VALIDATION_FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ps.d.ERROR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$newPin = str;
            this.$confirmationPin = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k.this.new d(this.$newPin, this.$confirmationPin, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            is.a.a aVarK;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            is.a aVar = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.domain.pin.usecase.a aVar2 = k.this.saveNewPin;
                HawkeyeHubGuest hawkeyeHubGuest = k.this.guest;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    hawkeyeHubGuest = null;
                }
                String strB = hawkeyeHubGuest.d().b();
                String str = this.$newPin;
                String str2 = this.$confirmationPin;
                this.label = 1;
                obj = aVar2.a(strB, str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                k.this.analyticsHelper.g(success);
                int i2 = a.$EnumSwitchMapping$0[((ps.d) success.getData()).ordinal()];
                if (i2 == 1) {
                    is.a aVar3 = k.this.content;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        aVar = aVar3;
                    }
                    aVarK = aVar.j();
                } else if (i2 == 2) {
                    is.a aVar4 = k.this.content;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        aVar = aVar4;
                    }
                    aVarK = aVar.i();
                } else if (i2 == 3) {
                    is.a aVar5 = k.this.content;
                    if (aVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        aVar = aVar5;
                    }
                    aVarK = aVar.h();
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    is.a aVar6 = k.this.content;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("content");
                    } else {
                        aVar = aVar6;
                    }
                    aVarK = aVar.h();
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                k.this.analyticsHelper.g(success);
                is.a aVar7 = k.this.content;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("content");
                } else {
                    aVar = aVar7;
                }
                aVarK = aVar.k();
            }
            k.this._pinResetResult.setValue(new MAConsumeOnceEvent(new a.Result(new PinResultMessage(aVarK.c(), aVarK.b(), aVarK.a()))));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public k(@NotNull hr.b<is.a> bVar, @NotNull com.disney.wdpro.hawkeye.domain.pin.usecase.a aVar, @NotNull ex.a aVar2) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(aVar, "saveNewPin");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        this.contentRepository = bVar;
        this.saveNewPin = aVar;
        this.analyticsHelper = aVar2;
        this._screenContentLiveData = new r0<>();
        this._pinResetResult = new r0<>();
    }

    public final void A(@NotNull String newPin, @NotNull String confirmationPin) {
        Intrinsics.checkNotNullParameter(newPin, "newPin");
        Intrinsics.checkNotNullParameter(confirmationPin, "confirmationPin");
        ex.a aVar = this.analyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        aVar.c(hawkeyeHubGuest.e());
        r0<MAConsumeOnceEvent<a>> r0Var = this._pinResetResult;
        is.a aVar2 = this.content;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("content");
            aVar2 = null;
        }
        r0Var.setValue(new MAConsumeOnceEvent(new a.Loading(aVar2.f())));
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(newPin, confirmationPin, null), 3, (Object) null);
    }

    @NotNull
    public final m0<c> getViewState() {
        return this._screenContentLiveData;
    }

    public final void onBackPressed() {
        if (this.isViewShowed) {
            this.analyticsHelper.b();
        }
    }

    public final void w(@Nullable cv.b selectedMedia) {
        boolean z = selectedMedia == cv.b.PIN;
        this.isViewShowed = z;
        if (z) {
            ex.a aVar = this.analyticsHelper;
            HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = this.analyticsData;
            HawkeyeHubGuest hawkeyeHubGuest = null;
            if (hawkeyeSettingsModalAnalyticsData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                hawkeyeSettingsModalAnalyticsData = null;
            }
            HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
            if (hawkeyeHubGuest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            } else {
                hawkeyeHubGuest = hawkeyeHubGuest2;
            }
            aVar.e(hawkeyeSettingsModalAnalyticsData, hawkeyeHubGuest.e());
        }
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<a>> x() {
        return this._pinResetResult;
    }

    public final void y(@NotNull HawkeyeHubGuest guest, @NotNull HawkeyeSettingsModalAnalyticsData analyticsData) {
        Object contentLoaded;
        Intrinsics.checkNotNullParameter(guest, ParkReservationModuleDTO.GUEST_KEY);
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.guest = guest;
        this.analyticsData = analyticsData;
        r0<c> r0Var = this._screenContentLiveData;
        Result.Success content = this.contentRepository.getContent();
        if (content instanceof Result.Success) {
            this.content = (is.a) content.getData();
            is.a aVar = this.content;
            is.a aVar2 = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                aVar = null;
            }
            TextWithAccessibility textWithAccessibilityB = aVar.b();
            is.a aVar3 = this.content;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                aVar3 = null;
            }
            TextWithAccessibility textWithAccessibilityE = aVar3.e();
            is.a aVar4 = this.content;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                aVar4 = null;
            }
            TextWithAccessibility textWithAccessibilityC = aVar4.c();
            is.a aVar5 = this.content;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                aVar5 = null;
            }
            TextWithAccessibility textWithAccessibilityA = aVar5.a();
            is.a aVar6 = this.content;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                aVar6 = null;
            }
            TextWithAccessibility textWithAccessibilityG = aVar6.g();
            is.a aVar7 = this.content;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
            } else {
                aVar2 = aVar7;
            }
            contentLoaded = new c.ContentLoaded(textWithAccessibilityB, textWithAccessibilityE, textWithAccessibilityC, textWithAccessibilityA, textWithAccessibilityG, aVar2.d());
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            contentLoaded = c.b.INSTANCE;
        }
        r0Var.setValue(contentLoaded);
    }

    public final void z() {
        ex.a aVar = this.analyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        }
        aVar.d(hawkeyeHubGuest.e());
    }
}
