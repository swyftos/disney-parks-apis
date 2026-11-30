package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import gx.SettingsModalItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.h0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002JKB?\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u001bJ\u001f\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b*\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010/R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00100R\u001c\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020'0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010CR\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010DR\u0018\u0010$\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010ER\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020'0F8F¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p;", "Landroidx/lifecycle/r1;", "Ltq/b;", "Lvr/a;", "contentRepository", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/g;", "composeUiModelFactory", "Lcx/a;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVid", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ltq/b;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/g;Lcx/a;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "band", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "guest", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "", "U", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;)V", "R", "()V", "P", "Q", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;)V", "N", "W", "X", "T", "V", "screenContent", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;", "toggleStates", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "S", "(Lvr/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/f;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "onCloseCtaClicked", "Ltq/b;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/g;", "Lcx/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lcom/disney/wdpro/analytics/o;", "Lzm0/c0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;", "_screenEvent", "Lzm0/c0;", "Lzm0/h0;", "screenEvent", "Lzm0/h0;", "getScreenEvent", "()Lzm0/h0;", "Landroidx/lifecycle/r0;", "_composeScreenState", "Landroidx/lifecycle/r0;", "Llt/a;", "magicBandPlusHub", "Llt/a;", "Lct/f$a;", "mbpToggleStatus", "Lct/f$a;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "Lvr/a;", "Landroidx/lifecycle/m0;", "getComposeScreenState", "()Landroidx/lifecycle/m0;", "composeScreenState", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<HawkeyeSettingsState> _composeScreenState;

    @NotNull
    private c0<b> _screenEvent;
    private HawkeyeSettingsModalAnalyticsData analyticsData;

    @NotNull
    private final cx.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.settings.g composeUiModelFactory;

    @NotNull
    private final tq.b<vr.a> contentRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVid;
    private HawkeyeHubGuest guest;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @Nullable
    private lt.a magicBandPlusHub;

    @Nullable
    private ct.f.a mbpToggleStatus;

    @Nullable
    private vr.a screenContent;

    @NotNull
    private final h0<b> screenEvent;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.p$a, reason: from toString */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "description", "", "Lgx/a;", com.disney.wdpro.commons.settings.f.PREFS_NAME, "closeCta", "Lkotlin/Function0;", "", "closeCtaClickListener", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeSettingsState {
        public static final int $stable = 0;

        @NotNull
        private final TextWithAccessibility closeCta;

        @NotNull
        private final Function0<Unit> closeCtaClickListener;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final List<SettingsModalItem> settings;

        @NotNull
        private final TextWithAccessibility title;

        public HawkeyeSettingsState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull List<SettingsModalItem> list, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            Intrinsics.checkNotNullParameter(list, com.disney.wdpro.commons.settings.f.PREFS_NAME);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "closeCta");
            Intrinsics.checkNotNullParameter(function0, "closeCtaClickListener");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.settings = list;
            this.closeCta = textWithAccessibility3;
            this.closeCtaClickListener = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextWithAccessibility getCloseCta() {
            return this.closeCta;
        }

        @NotNull
        public final Function0<Unit> b() {
            return this.closeCtaClickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final List<SettingsModalItem> d() {
            return this.settings;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeSettingsState)) {
                return false;
            }
            HawkeyeSettingsState hawkeyeSettingsState = (HawkeyeSettingsState) other;
            return Intrinsics.areEqual(this.title, hawkeyeSettingsState.title) && Intrinsics.areEqual(this.description, hawkeyeSettingsState.description) && Intrinsics.areEqual(this.settings, hawkeyeSettingsState.settings) && Intrinsics.areEqual(this.closeCta, hawkeyeSettingsState.closeCta) && Intrinsics.areEqual(this.closeCtaClickListener, hawkeyeSettingsState.closeCtaClickListener);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.closeCta.hashCode()) * 31) + this.closeCtaClickListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeSettingsState(title=" + this.title + ", description=" + this.description + ", settings=" + this.settings + ", closeCta=" + this.closeCta + ", closeCtaClickListener=" + this.closeCtaClickListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.p$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/p$b;", "Lfv/a;", "error", "<init>", "(Lfv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lfv/a;", "getError", "()Lfv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SettingsModalError extends b {
            public static final int $stable = 8;

            @NotNull
            private final fv.a error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SettingsModalError(@NotNull fv.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "error");
                this.error = aVar;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SettingsModalError) && Intrinsics.areEqual(this.error, ((SettingsModalError) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "SettingsModalError(error=" + this.error + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$bandLightOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {147}, m = "invokeSuspend", n = {"this_$iv", "localMbpHub$iv", "localMbpDeviceStatus$iv", "localScreenContent$iv", "hub", "status", "$i$f$updateToggle", "$i$a$-updateToggle-HawkeyeSettingsModalViewModel$bandLightOnClick$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$bandLightOnClick$1\n+ 2 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel\n*L\n1#1,303:1\n250#2,27:304\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$bandLightOnClick$1\n*L\n140#1:304,27\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ct.f.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar2) {
            aVar2.f(new z.Changing(aVar.g()));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new c(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final ct.f.a aVar;
            vr.a aVar2;
            p pVar;
            vr.a aVar3;
            ct.f.a aVar4;
            p pVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar3 = p.this;
                lt.a aVar5 = pVar3.magicBandPlusHub;
                if (aVar5 != null && (aVar = pVar3.mbpToggleStatus) != null && (aVar2 = pVar3.screenContent) != null) {
                    pVar3._composeScreenState.setValue(pVar3.S(aVar2, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.q
                        public final Object invoke(Object obj2) {
                            return p.c.c(aVar, (f.a) obj2);
                        }
                    })));
                    com.disney.wdpro.hawkeye.headless.api.c cVar = pVar3.headlessApi;
                    boolean z = !aVar.g();
                    this.L$0 = pVar3;
                    this.L$1 = pVar3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$3 = aVar;
                    this.L$4 = aVar2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cVar.h(aVar5, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pVar = pVar3;
                    aVar3 = aVar2;
                    aVar4 = aVar;
                    pVar2 = pVar;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar3 = (vr.a) this.L$4;
            ct.f.a aVar6 = (ct.f.a) this.L$3;
            p pVar4 = (p) this.L$1;
            pVar = (p) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            pVar2 = pVar4;
            Result.Failure failureA = ps.a.a((wt.a) obj);
            if (failureA instanceof Result.Success) {
                cx.a aVar7 = pVar2.analyticsHelper;
                boolean zG = aVar4.g();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = pVar2.analyticsData;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = null;
                if (hawkeyeSettingsModalAnalyticsData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                }
                int numberOfUsers = hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData2 = hawkeyeSettingsModalAnalyticsData3;
                }
                aVar7.d(zG, numberOfUsers, hawkeyeSettingsModalAnalyticsData2.getPositionOfUser());
                ct.f.a aVarB = ct.f.a.b(aVar4, false, false, false, false, !aVar4.g(), false, 47, (Object) null);
                pVar.mbpToggleStatus = aVarB;
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVarB).a(v.INSTANCE)));
            } else {
                if (!(failureA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.crashHelper.recordHandledException(failureA.getException());
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar4).a(w.INSTANCE)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$displaySettingsModal$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {DineAdapterConstants.DINE_LOCATION_SERVICES_VIEW_TYPE, DineAdapterConstants.LANDING_MESSAGE_VIEW_TYPE, 116}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "previouslyBondedDevices", "device", "$i$a$-let-HawkeyeSettingsModalViewModel$displaySettingsModal$1$1", "$this$launch", "previouslyBondedDevices", "device", "$this$onSuccess$iv", "hub", "$i$a$-let-HawkeyeSettingsModalViewModel$displaySettingsModal$1$1", "$i$f$onSuccess", "$i$a$-onSuccess-HawkeyeSettingsModalViewModel$displaySettingsModal$1$1$1"}, s = {"L$0", "L$0", "L$1", "L$3", "I$0", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$displaySettingsModal$1\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,303:1\n29#2:304\n29#2,2:305\n30#2:307\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$displaySettingsModal$1\n*L\n114#1:304\n116#1:305,2\n114#1:307\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo $band;
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$band = hawkeyeMagicBandPlusBaseInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar) {
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = p.this.new d(this.$band, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:31:0x0104  */
        /* JADX WARN: Code duplicated, block: B:33:0x0119  */
        /* JADX WARN: Code duplicated, block: B:36:0x0141  */
        /* JADX WARN: Code duplicated, block: B:39:0x0151  */
        /* JADX WARN: Code duplicated, block: B:40:0x0157  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            mt.b bVar;
            d dVar;
            Result result;
            int i;
            p pVar;
            wt.a.b bVar2;
            p pVar2;
            wt.a.b bVar3;
            ct.f fVar;
            vr.a aVar;
            HawkeyeHubGuest hawkeyeHubGuest;
            HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData;
            HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = p.this.headlessApi;
                this.L$0 = p0Var;
                this.label = 1;
                obj = cVar.m(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 == 2) {
                    i = this.I$0;
                    bVar = (mt.b) this.L$3;
                    pVar = (p) this.L$2;
                    result = (Result) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    dVar = this;
                    bVar2 = (wt.a) obj;
                    if (bVar2 instanceof wt.a.b) {
                        lt.a aVar2 = (lt.a) bVar2.a();
                        pVar.magicBandPlusHub = aVar2;
                        com.disney.wdpro.hawkeye.headless.api.c cVar2 = pVar.headlessApi;
                        dVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        dVar.L$1 = SpillingKt.nullOutSpilledVariable(result);
                        dVar.L$2 = pVar;
                        dVar.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                        dVar.L$4 = bVar2;
                        dVar.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                        dVar.I$0 = i;
                        dVar.I$1 = 0;
                        dVar.I$2 = 0;
                        dVar.label = 3;
                        obj = cVar2.o(aVar2, dVar);
                        if (obj != coroutine_suspended) {
                            pVar2 = pVar;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pVar2 = (p) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            bVar3 = (wt.a) obj;
            if (bVar3 instanceof wt.a.b) {
                fVar = (ct.f) bVar3.a();
                pVar2.mbpToggleStatus = fVar.d();
                aVar = pVar2.screenContent;
                if (aVar != null) {
                    pVar2._composeScreenState.setValue(pVar2.S(aVar, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(fVar.d()).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.r
                        public final Object invoke(Object obj2) {
                            return p.d.c((f.a) obj2);
                        }
                    })));
                }
                cx.a aVar3 = pVar2.analyticsHelper;
                hawkeyeHubGuest = pVar2.guest;
                hawkeyeSettingsModalAnalyticsData = null;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guest");
                    hawkeyeHubGuest = null;
                }
                boolean zE = hawkeyeHubGuest.e();
                hawkeyeSettingsModalAnalyticsData2 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData = hawkeyeSettingsModalAnalyticsData2;
                }
                aVar3.c(zE, hawkeyeSettingsModalAnalyticsData.getProductsString());
            }
            return Unit.INSTANCE;
            Result resultA = ps.a.a((wt.a) obj);
            if (resultA instanceof Result.Success) {
                mt.b bVarA = p.this.findDeviceForVid.a(this.$band.g(), (List) ((Result.Success) resultA).getData());
                if (bVarA != null) {
                    p pVar3 = p.this;
                    bVar = bVarA;
                    com.disney.wdpro.hawkeye.headless.api.c cVar3 = pVar3.headlessApi;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(resultA);
                    this.L$2 = pVar3;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                    this.I$0 = 0;
                    this.label = 2;
                    dVar = this;
                    Object objR = com.disney.wdpro.hawkeye.headless.api.c.r(cVar3, p0Var, bVar, 0L, (mt.a) null, dVar, 12, (Object) null);
                    if (objR != coroutine_suspended) {
                        result = resultA;
                        i = 0;
                        pVar = pVar3;
                        obj = objR;
                        bVar2 = (wt.a) obj;
                        if (bVar2 instanceof wt.a.b) {
                            lt.a aVar4 = (lt.a) bVar2.a();
                            pVar.magicBandPlusHub = aVar4;
                            com.disney.wdpro.hawkeye.headless.api.c cVar4 = pVar.headlessApi;
                            dVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            dVar.L$1 = SpillingKt.nullOutSpilledVariable(result);
                            dVar.L$2 = pVar;
                            dVar.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                            dVar.L$4 = bVar2;
                            dVar.L$5 = SpillingKt.nullOutSpilledVariable(aVar4);
                            dVar.I$0 = i;
                            dVar.I$1 = 0;
                            dVar.I$2 = 0;
                            dVar.label = 3;
                            obj = cVar4.o(aVar4, dVar);
                            if (obj != coroutine_suspended) {
                                pVar2 = pVar;
                                bVar3 = (wt.a) obj;
                                if (bVar3 instanceof wt.a.b) {
                                    fVar = (ct.f) bVar3.a();
                                    pVar2.mbpToggleStatus = fVar.d();
                                    aVar = pVar2.screenContent;
                                    if (aVar != null) {
                                        pVar2._composeScreenState.setValue(pVar2.S(aVar, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(fVar.d()).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.r
                                            public final Object invoke(Object obj2) {
                                                return p.d.c((f.a) obj2);
                                            }
                                        })));
                                    }
                                    cx.a aVar5 = pVar2.analyticsHelper;
                                    hawkeyeHubGuest = pVar2.guest;
                                    hawkeyeSettingsModalAnalyticsData = null;
                                    if (hawkeyeHubGuest == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("guest");
                                        hawkeyeHubGuest = null;
                                    }
                                    boolean zE2 = hawkeyeHubGuest.e();
                                    hawkeyeSettingsModalAnalyticsData2 = pVar2.analyticsData;
                                    if (hawkeyeSettingsModalAnalyticsData2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                                    } else {
                                        hawkeyeSettingsModalAnalyticsData = hawkeyeSettingsModalAnalyticsData2;
                                    }
                                    aVar5.c(zE2, hawkeyeSettingsModalAnalyticsData.getProductsString());
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            } else {
                if (!(resultA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                p.this.R();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$emitErrorState$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = p.this._screenEvent;
                b.SettingsModalError settingsModalError = new b.SettingsModalError(new fv.a.a(false));
                this.label = 1;
                if (c0Var.emit(settingsModalError, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, p.class, "bandLightOnClick", "bandLightOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m631invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m631invoke() {
            ((p) ((CallableReference) this).receiver).N();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, p.class, "reduceBrightnessOnClick", "reduceBrightnessOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m632invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m632invoke() {
            ((p) ((CallableReference) this).receiver).W();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, p.class, "vibrationOnClick", "vibrationOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m633invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m633invoke() {
            ((p) ((CallableReference) this).receiver).X();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, p.class, "increaseMotionRecognitionOnClick", "increaseMotionRecognitionOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m634invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m634invoke() {
            ((p) ((CallableReference) this).receiver).T();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        j(Object obj) {
            super(0, obj, p.class, "parkExperiencesOnClick", "parkExperiencesOnClick()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m635invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m635invoke() {
            ((p) ((CallableReference) this).receiver).V();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        k(Object obj) {
            super(0, obj, p.class, "onCloseCtaClicked", "onCloseCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m636invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m636invoke() {
            ((p) ((CallableReference) this).receiver).onCloseCtaClicked();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$increaseMotionRecognitionOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {208}, m = "invokeSuspend", n = {"this_$iv", "localMbpHub$iv", "localMbpDeviceStatus$iv", "localScreenContent$iv", "hub", "status", "$i$f$updateToggle", "$i$a$-updateToggle-HawkeyeSettingsModalViewModel$increaseMotionRecognitionOnClick$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$increaseMotionRecognitionOnClick$1\n+ 2 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel\n*L\n1#1,303:1\n250#2,27:304\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$increaseMotionRecognitionOnClick$1\n*L\n201#1:304,27\n*E\n"})
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ct.f.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar2) {
            aVar2.b(new z.Changing(aVar.c()));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new l(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final ct.f.a aVar;
            vr.a aVar2;
            p pVar;
            vr.a aVar3;
            ct.f.a aVar4;
            p pVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar3 = p.this;
                lt.a aVar5 = pVar3.magicBandPlusHub;
                if (aVar5 != null && (aVar = pVar3.mbpToggleStatus) != null && (aVar2 = pVar3.screenContent) != null) {
                    pVar3._composeScreenState.setValue(pVar3.S(aVar2, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.s
                        public final Object invoke(Object obj2) {
                            return p.l.c(aVar, (f.a) obj2);
                        }
                    })));
                    com.disney.wdpro.hawkeye.headless.api.c cVar = pVar3.headlessApi;
                    boolean z = !aVar.c();
                    this.L$0 = pVar3;
                    this.L$1 = pVar3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$3 = aVar;
                    this.L$4 = aVar2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cVar.l(aVar5, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pVar = pVar3;
                    aVar3 = aVar2;
                    aVar4 = aVar;
                    pVar2 = pVar;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar3 = (vr.a) this.L$4;
            ct.f.a aVar6 = (ct.f.a) this.L$3;
            p pVar4 = (p) this.L$1;
            pVar = (p) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            pVar2 = pVar4;
            Result.Failure failureA = ps.a.a((wt.a) obj);
            if (failureA instanceof Result.Success) {
                cx.a aVar7 = pVar2.analyticsHelper;
                boolean zC = aVar4.c();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = pVar2.analyticsData;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = null;
                if (hawkeyeSettingsModalAnalyticsData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                }
                int numberOfUsers = hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData2 = hawkeyeSettingsModalAnalyticsData3;
                }
                aVar7.e(zC, numberOfUsers, hawkeyeSettingsModalAnalyticsData2.getPositionOfUser());
                ct.f.a aVarB = ct.f.a.b(aVar4, false, false, false, !aVar4.c(), false, false, 55, (Object) null);
                pVar.mbpToggleStatus = aVarB;
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVarB).a(v.INSTANCE)));
            } else {
                if (!(failureA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.crashHelper.recordHandledException(failureA.getException());
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar4).a(w.INSTANCE)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$onCloseCtaClicked$1", f = "HawkeyeSettingsModalViewModel.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p.this.P();
                c0 c0Var = p.this._screenEvent;
                b.a aVar = b.a.INSTANCE;
                this.label = 1;
                if (c0Var.emit(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$parkExperiencesOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {231}, m = "invokeSuspend", n = {"this_$iv", "localMbpHub$iv", "localMbpDeviceStatus$iv", "localScreenContent$iv", "hub", "status", "$i$f$updateToggle", "$i$a$-updateToggle-HawkeyeSettingsModalViewModel$parkExperiencesOnClick$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$parkExperiencesOnClick$1\n+ 2 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel\n*L\n1#1,303:1\n250#2,27:304\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$parkExperiencesOnClick$1\n*L\n224#1:304,27\n*E\n"})
    static final class n extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ct.f.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar2) {
            aVar2.d(new z.Changing(aVar.e()));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new n(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final ct.f.a aVar;
            vr.a aVar2;
            p pVar;
            vr.a aVar3;
            ct.f.a aVar4;
            p pVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar3 = p.this;
                lt.a aVar5 = pVar3.magicBandPlusHub;
                if (aVar5 != null && (aVar = pVar3.mbpToggleStatus) != null && (aVar2 = pVar3.screenContent) != null) {
                    pVar3._composeScreenState.setValue(pVar3.S(aVar2, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.t
                        public final Object invoke(Object obj2) {
                            return p.n.c(aVar, (f.a) obj2);
                        }
                    })));
                    com.disney.wdpro.hawkeye.headless.api.c cVar = pVar3.headlessApi;
                    boolean z = !aVar.e();
                    this.L$0 = pVar3;
                    this.L$1 = pVar3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$3 = aVar;
                    this.L$4 = aVar2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cVar.a(aVar5, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pVar = pVar3;
                    aVar3 = aVar2;
                    aVar4 = aVar;
                    pVar2 = pVar;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar3 = (vr.a) this.L$4;
            ct.f.a aVar6 = (ct.f.a) this.L$3;
            p pVar4 = (p) this.L$1;
            pVar = (p) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            pVar2 = pVar4;
            Result.Failure failureA = ps.a.a((wt.a) obj);
            if (failureA instanceof Result.Success) {
                cx.a aVar7 = pVar2.analyticsHelper;
                boolean zE = aVar4.e();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = pVar2.analyticsData;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = null;
                if (hawkeyeSettingsModalAnalyticsData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                }
                int numberOfUsers = hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData2 = hawkeyeSettingsModalAnalyticsData3;
                }
                aVar7.f(zE, numberOfUsers, hawkeyeSettingsModalAnalyticsData2.getPositionOfUser());
                ct.f.a aVarB = ct.f.a.b(aVar4, false, false, !aVar4.e(), false, false, false, 59, (Object) null);
                pVar.mbpToggleStatus = aVarB;
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVarB).a(v.INSTANCE)));
            } else {
                if (!(failureA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.crashHelper.recordHandledException(failureA.getException());
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar4).a(w.INSTANCE)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {166}, m = "invokeSuspend", n = {"this_$iv", "localMbpHub$iv", "localMbpDeviceStatus$iv", "localScreenContent$iv", "hub", "status", "$i$f$updateToggle", "$i$a$-updateToggle-HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1\n+ 2 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel\n*L\n1#1,303:1\n250#2,27:304\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$reduceBrightnessOnClick$1\n*L\n159#1:304,27\n*E\n"})
    static final class o extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ct.f.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar2) {
            aVar2.e(new z.Changing(aVar.f()));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final ct.f.a aVar;
            vr.a aVar2;
            p pVar;
            vr.a aVar3;
            ct.f.a aVar4;
            p pVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar3 = p.this;
                lt.a aVar5 = pVar3.magicBandPlusHub;
                if (aVar5 != null && (aVar = pVar3.mbpToggleStatus) != null && (aVar2 = pVar3.screenContent) != null) {
                    pVar3._composeScreenState.setValue(pVar3.S(aVar2, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.u
                        public final Object invoke(Object obj2) {
                            return p.o.c(aVar, (f.a) obj2);
                        }
                    })));
                    com.disney.wdpro.hawkeye.headless.api.c cVar = pVar3.headlessApi;
                    boolean z = !aVar.f();
                    this.L$0 = pVar3;
                    this.L$1 = pVar3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$3 = aVar;
                    this.L$4 = aVar2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cVar.q(aVar5, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pVar = pVar3;
                    aVar3 = aVar2;
                    aVar4 = aVar;
                    pVar2 = pVar;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar3 = (vr.a) this.L$4;
            ct.f.a aVar6 = (ct.f.a) this.L$3;
            p pVar4 = (p) this.L$1;
            pVar = (p) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            pVar2 = pVar4;
            Result.Failure failureA = ps.a.a((wt.a) obj);
            if (failureA instanceof Result.Success) {
                cx.a aVar7 = pVar2.analyticsHelper;
                boolean zF = aVar4.f();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = pVar2.analyticsData;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = null;
                if (hawkeyeSettingsModalAnalyticsData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                }
                int numberOfUsers = hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData2 = hawkeyeSettingsModalAnalyticsData3;
                }
                aVar7.g(zF, numberOfUsers, hawkeyeSettingsModalAnalyticsData2.getPositionOfUser());
                ct.f.a aVarB = ct.f.a.b(aVar4, false, false, false, false, false, !aVar4.f(), 31, (Object) null);
                pVar.mbpToggleStatus = aVarB;
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVarB).a(v.INSTANCE)));
            } else {
                if (!(failureA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.crashHelper.recordHandledException(failureA.getException());
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar4).a(w.INSTANCE)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.settings.p$p, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.settings.HawkeyeSettingsModalViewModel$vibrationOnClick$1", f = "HawkeyeSettingsModalViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {189}, m = "invokeSuspend", n = {"this_$iv", "localMbpHub$iv", "localMbpDeviceStatus$iv", "localScreenContent$iv", "hub", "status", "$i$f$updateToggle", "$i$a$-updateToggle-HawkeyeSettingsModalViewModel$vibrationOnClick$1$2"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeSettingsModalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$vibrationOnClick$1\n+ 2 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel\n*L\n1#1,303:1\n250#2,27:304\n*S KotlinDebug\n*F\n+ 1 HawkeyeSettingsModalViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/settings/HawkeyeSettingsModalViewModel$vibrationOnClick$1\n*L\n182#1:304,27\n*E\n"})
    static final class C0081p extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        C0081p(Continuation<? super C0081p> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(ct.f.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a aVar2) {
            aVar2.c(new z.Changing(aVar.d()));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new C0081p(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final ct.f.a aVar;
            vr.a aVar2;
            p pVar;
            vr.a aVar3;
            ct.f.a aVar4;
            p pVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar3 = p.this;
                lt.a aVar5 = pVar3.magicBandPlusHub;
                if (aVar5 != null && (aVar = pVar3.mbpToggleStatus) != null && (aVar2 = pVar3.screenContent) != null) {
                    pVar3._composeScreenState.setValue(pVar3.S(aVar2, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar).a(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.settings.x
                        public final Object invoke(Object obj2) {
                            return p.C0081p.c(aVar, (f.a) obj2);
                        }
                    })));
                    com.disney.wdpro.hawkeye.headless.api.c cVar = pVar3.headlessApi;
                    boolean z = !aVar.d();
                    this.L$0 = pVar3;
                    this.L$1 = pVar3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$3 = aVar;
                    this.L$4 = aVar2;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cVar.j(aVar5, z, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pVar = pVar3;
                    aVar3 = aVar2;
                    aVar4 = aVar;
                    pVar2 = pVar;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar3 = (vr.a) this.L$4;
            ct.f.a aVar6 = (ct.f.a) this.L$3;
            p pVar4 = (p) this.L$1;
            pVar = (p) this.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            pVar2 = pVar4;
            Result.Failure failureA = ps.a.a((wt.a) obj);
            if (failureA instanceof Result.Success) {
                cx.a aVar7 = pVar2.analyticsHelper;
                boolean zD = aVar4.d();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = pVar2.analyticsData;
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = null;
                if (hawkeyeSettingsModalAnalyticsData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                    hawkeyeSettingsModalAnalyticsData = null;
                }
                int numberOfUsers = hawkeyeSettingsModalAnalyticsData.getNumberOfUsers();
                HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = pVar2.analyticsData;
                if (hawkeyeSettingsModalAnalyticsData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
                } else {
                    hawkeyeSettingsModalAnalyticsData2 = hawkeyeSettingsModalAnalyticsData3;
                }
                aVar7.i(zD, numberOfUsers, hawkeyeSettingsModalAnalyticsData2.getPositionOfUser());
                ct.f.a aVarB = ct.f.a.b(aVar4, !aVar4.d(), false, false, false, false, false, 62, (Object) null);
                pVar.mbpToggleStatus = aVarB;
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVarB).a(v.INSTANCE)));
            } else {
                if (!(failureA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.crashHelper.recordHandledException(failureA.getException());
                pVar._composeScreenState.setValue(pVar.S(aVar3, new com.disney.wdpro.hawkeye.ui.hub.manage.settings.f.a(aVar4).a(w.INSTANCE)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public p(@NotNull tq.b<vr.a> bVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.settings.g gVar, @NotNull cx.a aVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(gVar, "composeUiModelFactory");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar2, "findDeviceForVid");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.contentRepository = bVar;
        this.headlessApi = cVar;
        this.composeUiModelFactory = gVar;
        this.analyticsHelper = aVar;
        this.findDeviceForVid = aVar2;
        this.crashHelper = oVar;
        c0<b> c0VarB = j0.b(0, 0, null, 7, null);
        this._screenEvent = c0VarB;
        this.screenEvent = zm0.k.b(c0VarB);
        this._composeScreenState = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new c(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        cx.a aVar = this.analyticsHelper;
        HawkeyeHubGuest hawkeyeHubGuest = this.guest;
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData = null;
        if (hawkeyeHubGuest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guest");
            hawkeyeHubGuest = null;
        }
        boolean zE = hawkeyeHubGuest.e();
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData2 = this.analyticsData;
        if (hawkeyeSettingsModalAnalyticsData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
            hawkeyeSettingsModalAnalyticsData2 = null;
        }
        String productsString = hawkeyeSettingsModalAnalyticsData2.getProductsString();
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData3 = this.analyticsData;
        if (hawkeyeSettingsModalAnalyticsData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
            hawkeyeSettingsModalAnalyticsData3 = null;
        }
        int numberOfUsers = hawkeyeSettingsModalAnalyticsData3.getNumberOfUsers();
        HawkeyeSettingsModalAnalyticsData hawkeyeSettingsModalAnalyticsData4 = this.analyticsData;
        if (hawkeyeSettingsModalAnalyticsData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsData");
        } else {
            hawkeyeSettingsModalAnalyticsData = hawkeyeSettingsModalAnalyticsData4;
        }
        aVar.b(zE, productsString, numberOfUsers, hawkeyeSettingsModalAnalyticsData.getPositionOfUser());
    }

    private final void Q(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo band) {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new d(band, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new e(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeSettingsState S(vr.a screenContent, com.disney.wdpro.hawkeye.ui.hub.manage.settings.f toggleStates) {
        return this.composeUiModelFactory.a(screenContent, toggleStates, new SettingsCtaListeners(new f(this), new g(this), new h(this), new i(this), new j(this), new k(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new l(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new n(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new o(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new C0081p(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCloseCtaClicked() {
        kotlinx.coroutines.k.d(s1.a(this), null, null, new m(null), 3, null);
    }

    public final void U(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo band, @NotNull HawkeyeHubGuest guest, @NotNull HawkeyeSettingsModalAnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(band, "band");
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        this.guest = guest;
        this.analyticsData = analyticsData;
        Result.Success content = this.contentRepository.getContent();
        if (content instanceof Result.Success) {
            this.screenContent = (vr.a) content.getData();
            Q(band);
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            R();
        }
    }

    @NotNull
    public final m0<HawkeyeSettingsState> getComposeScreenState() {
        return this._composeScreenState;
    }

    @NotNull
    public final h0<b> getScreenEvent() {
        return this.screenEvent;
    }
}
