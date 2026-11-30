package com.disney.wdpro.hawkeye.ui.link.confirmation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0004VWXYBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010&J=\u0010-\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020)2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00162\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00103R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00104R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00105R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00106R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00107R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010AR \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010<R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010<R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u00103R\u0016\u0010(\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u00103R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u00103R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010GR\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010GR\u0016\u0010H\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010IR\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020:0J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020>0N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u001d\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0J8F¢\u0006\u0006\u001a\u0004\bR\u0010LR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020E0J8F¢\u0006\u0006\u001a\u0004\bT\u0010L¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lhr/b;", "Ltr/c;", "contentRepository", "", "generalErrorMessage", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Luy/a;", "deepLinkNavigator", "Lfv/f;", "pairingReporter", "Lky/a;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVidUseCase", "<init>", "(Lcom/disney/wdpro/analytics/o;Lhr/b;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/c;Luy/a;Lfv/f;Lky/a;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;)V", "content", "", "y", "(Ltr/c;)V", "Lyt/a;", "hub", "Lmt/c;", "gestureType", "F", "(Lyt/a;Lmt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c$a;", "z", "()Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "mediaState", "Ltr/c$b;", "B", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;Ltr/c;)Ltr/c$b;", uy.c.GUEST_ID, "mediaId", "", "launchedFromManageMedia", "productId", "isPrimary", "D", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;)V", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "action", "E", "(Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Luy/a;", "Lfv/f;", "Lky/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "_uiStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c;", "_eventsFlow", "Lpo0/c0;", "Ltr/c;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/a;", "_triggerFireworksLiveData", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;", "_exitNavigationLiveData", "Z", "isGestureReported", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams$MediaState;", "Landroidx/lifecycle/m0;", "getUiStateLiveData", "()Landroidx/lifecycle/m0;", "uiStateLiveData", "Lpo0/h0;", "getEventsFlow", "()Lpo0/h0;", "eventsFlow", "C", "triggerFireworksLiveData", "A", "exitNavigationLiveData", "d", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeLinkingConfirmationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLinkingConfirmationViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationViewModel\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,245:1\n29#2,2:246\n*S KotlinDebug\n*F\n+ 1 HawkeyeLinkingConfirmationViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/confirmation/HawkeyeLinkingConfirmationViewModel\n*L\n193#1:246,2\n*E\n"})
public final class f extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<c> _eventsFlow;

    @NotNull
    private final r0<a> _exitNavigationLiveData;

    @NotNull
    private final r0<MAConsumeOnceEvent<FireworksGestureModel>> _triggerFireworksLiveData;

    @NotNull
    private final r0<d> _uiStateLiveData;

    @NotNull
    private final ky.a analyticsHelper;

    @Nullable
    private final tr.c content;

    @NotNull
    private final uy.a deepLinkNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVidUseCase;

    @NotNull
    private final String generalErrorMessage;
    private String guestId;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;
    private boolean isGestureReported;
    private boolean isPrimary;
    private boolean launchedFromManageMedia;
    private String mediaId;
    private HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState;

    @NotNull
    private final fv.f pairingReporter;
    private String productId;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;", "", "<init>", "()V", "", "a", "()Z", "isMediaPaired", "b", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;", "", "isMediaPaired", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BackPress extends a {
            public static final int $stable = 0;
            private final boolean isMediaPaired;

            public BackPress(boolean z) {
                super(null);
                this.isMediaPaired = z;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.confirmation.f.a
            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getIsMediaPaired() {
                return this.isMediaPaired;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BackPress) && this.isMediaPaired == ((BackPress) other).isMediaPaired;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isMediaPaired);
            }

            @NotNull
            public String toString() {
                return "BackPress(isMediaPaired=" + this.isMediaPaired + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$a;", "", "isMediaPaired", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Finish extends a {
            public static final int $stable = 0;
            private final boolean isMediaPaired;

            public Finish(boolean z) {
                super(null);
                this.isMediaPaired = z;
            }

            @Override // com.disney.wdpro.hawkeye.ui.link.confirmation.f.a
            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getIsMediaPaired() {
                return this.isMediaPaired;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finish) && this.isMediaPaired == ((Finish) other).isMediaPaired;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isMediaPaired);
            }

            @NotNull
            public String toString() {
                return "Finish(isMediaPaired=" + this.isMediaPaired + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean getIsMediaPaired();

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0085b extends b {
            public static final int $stable = 0;

            @NotNull
            public static final C0085b INSTANCE = new C0085b();

            private C0085b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c;", "", "<init>", "()V", "a", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$c;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentErrorEvent extends c {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentErrorEvent(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentErrorEvent) && Intrinsics.areEqual(this.bannerConfig, ((ContentErrorEvent) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentErrorEvent(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class d {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$a;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends d {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$d$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d$b;", "Lcom/disney/wdpro/hawkeye/ui/link/confirmation/f$d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", ResortConfigurationModel.MB_DESC_KEY, "primaryCtaContent", "secondaryCtaContent", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "backgroundAsset", "", "fireworksAccessibility", "fireworkAsset", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "f", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "e", "g", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "d", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MediaState extends d {
            public static final int $stable = 8;

            @Nullable
            private final MAAssetType backgroundAsset;

            @NotNull
            private final TextWithAccessibility description;

            @Nullable
            private final MAAssetType fireworkAsset;

            @NotNull
            private final String fireworksAccessibility;

            @NotNull
            private final TextWithAccessibility primaryCtaContent;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final TextWithAccessibility secondaryCtaContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MediaState(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @Nullable MAAssetType mAAssetType, @NotNull String str, @Nullable MAAssetType mAAssetType2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, ResortConfigurationModel.MB_DESC_KEY);
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "primaryCtaContent");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "secondaryCtaContent");
                Intrinsics.checkNotNullParameter(str, "fireworksAccessibility");
                this.screenTitle = textWithAccessibility;
                this.description = textWithAccessibility2;
                this.primaryCtaContent = textWithAccessibility3;
                this.secondaryCtaContent = textWithAccessibility4;
                this.backgroundAsset = mAAssetType;
                this.fireworksAccessibility = str;
                this.fireworkAsset = mAAssetType2;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MAAssetType getBackgroundAsset() {
                return this.backgroundAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MAAssetType getFireworkAsset() {
                return this.fireworkAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getFireworksAccessibility() {
                return this.fireworksAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final TextWithAccessibility getPrimaryCtaContent() {
                return this.primaryCtaContent;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MediaState)) {
                    return false;
                }
                MediaState mediaState = (MediaState) other;
                return Intrinsics.areEqual(this.screenTitle, mediaState.screenTitle) && Intrinsics.areEqual(this.description, mediaState.description) && Intrinsics.areEqual(this.primaryCtaContent, mediaState.primaryCtaContent) && Intrinsics.areEqual(this.secondaryCtaContent, mediaState.secondaryCtaContent) && Intrinsics.areEqual(this.backgroundAsset, mediaState.backgroundAsset) && Intrinsics.areEqual(this.fireworksAccessibility, mediaState.fireworksAccessibility) && Intrinsics.areEqual(this.fireworkAsset, mediaState.fireworkAsset);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final TextWithAccessibility getSecondaryCtaContent() {
                return this.secondaryCtaContent;
            }

            public int hashCode() {
                int iHashCode = ((((((this.screenTitle.hashCode() * 31) + this.description.hashCode()) * 31) + this.primaryCtaContent.hashCode()) * 31) + this.secondaryCtaContent.hashCode()) * 31;
                MAAssetType mAAssetType = this.backgroundAsset;
                int iHashCode2 = (((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.fireworksAccessibility.hashCode()) * 31;
                MAAssetType mAAssetType2 = this.fireworkAsset;
                return iHashCode2 + (mAAssetType2 != null ? mAAssetType2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MediaState(screenTitle=" + this.screenTitle + ", description=" + this.description + ", primaryCtaContent=" + this.primaryCtaContent + ", secondaryCtaContent=" + this.secondaryCtaContent + ", backgroundAsset=" + this.backgroundAsset + ", fireworksAccessibility=" + this.fireworksAccessibility + ", fireworkAsset=" + this.fireworkAsset + ")";
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.values().length];
            try {
                iArr[HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.LINKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.UPDATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRING_NOT_REQUIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$f, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationViewModel$collectGestures$1", f = "HawkeyeLinkingConfirmationViewModel.kt", i = {0, 1, 1, 2, 2, 2, 2}, l = {171, 175, 176}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "device", "$this$launch", "device", "hub", "$i$a$-let-HawkeyeLinkingConfirmationViewModel$collectGestures$1$1"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class C0086f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ tr.c $content;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$f$a */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements j {
            final /* synthetic */ tr.c $content;
            final /* synthetic */ yt.a $hub;
            final /* synthetic */ f this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.confirmation.f$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationViewModel$collectGestures$1$1$1", f = "HawkeyeLinkingConfirmationViewModel.kt", i = {0}, l = {177}, m = "emit", n = {"gestureType"}, s = {"L$0"}, v = 1)
            static final class C0087a extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ a<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0087a(a<? super T> aVar, Continuation<? super C0087a> continuation) {
                    super(continuation);
                    this.this$0 = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.emit(null, this);
                }
            }

            a(f fVar, yt.a aVar, tr.c cVar) {
                this.this$0 = fVar;
                this.$hub = aVar;
                this.$content = cVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(mt.c cVar, Continuation<? super Unit> continuation) {
                C0087a c0087a;
                if (continuation instanceof C0087a) {
                    c0087a = (C0087a) continuation;
                    int i = c0087a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0087a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0087a = new C0087a(this, continuation);
                    }
                } else {
                    c0087a = new C0087a(this, continuation);
                }
                Object obj = c0087a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0087a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    f fVar = this.this$0;
                    yt.a aVar = this.$hub;
                    c0087a.L$0 = SpillingKt.nullOutSpilledVariable(cVar);
                    c0087a.label = 1;
                    if (fVar.F(aVar, cVar, c0087a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0._triggerFireworksLiveData.postValue(new MAConsumeOnceEvent(new FireworksGestureModel(!this.$content.c().isEmpty() ? (MAAssetType) CollectionsKt.random(this.$content.c(), Random.Default) : null, this.$content.d())));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0086f(tr.c cVar, Continuation<? super C0086f> continuation) {
            super(2, continuation);
            this.$content = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0086f c0086f = f.this.new C0086f(this.$content, continuation);
            c0086f.L$0 = obj;
            return c0086f;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Code duplicated, block: B:29:0x009e  */
        /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
        
            if (r4.collect(r5, r7) == r0) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            C0086f c0086f;
            zt.b bVar;
            yt.a aVar;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = f.this.headlessApi;
                this.L$0 = p0Var;
                this.label = 1;
                obj = cVar.j(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                bVar = (zt.b) this.L$1;
                ResultKt.throwOnFailure(obj);
                c0086f = this;
                aVar = (yt.a) ju.b.a((ju.a) obj);
                if (aVar != null) {
                    return Unit.INSTANCE;
                }
                f fVar = f.this;
                tr.c cVar2 = c0086f.$content;
                h0 h0VarE = aVar.e();
                a aVar2 = new a(fVar, aVar, cVar2);
                c0086f.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                c0086f.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                c0086f.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                c0086f.I$0 = 0;
                c0086f.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
            List list = (List) ju.b.a((ju.a) obj);
            if (list != null) {
                f fVar2 = f.this;
                com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar3 = fVar2.findDeviceForVidUseCase;
                String str = fVar2.mediaId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaId");
                    str = null;
                }
                zt.b bVarA = aVar3.a(str, list);
                if (bVarA != null) {
                    com.disney.wdpro.hawkeye.headless.api.c cVar3 = f.this.headlessApi;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(bVarA);
                    this.label = 2;
                    c0086f = this;
                    obj = com.disney.wdpro.hawkeye.headless.api.c.i(cVar3, p0Var, bVarA, 0L, (zt.a) null, c0086f, 12, (Object) null);
                    if (obj != coroutine_suspended) {
                        bVar = bVarA;
                        aVar = (yt.a) ju.b.a((ju.a) obj);
                        if (aVar != null) {
                            return Unit.INSTANCE;
                        }
                        f fVar3 = f.this;
                        tr.c cVar4 = c0086f.$content;
                        h0 h0VarE2 = aVar.e();
                        a aVar4 = new a(fVar3, aVar, cVar4);
                        c0086f.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        c0086f.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                        c0086f.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                        c0086f.I$0 = 0;
                        c0086f.label = 3;
                    }
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationViewModel$init$2$1", f = "HawkeyeLinkingConfirmationViewModel.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = f.this._eventsFlow;
                c.ContentErrorEvent contentErrorEventZ = f.this.z();
                this.label = 1;
                if (c0Var.emit(contentErrorEventZ, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationViewModel", f = "HawkeyeLinkingConfirmationViewModel.kt", i = {0, 0}, l = {193}, m = "reportGesture", n = {"hub", "gestureType"}, s = {"L$0", "L$1"}, v = 1)
    static final class h extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return f.this.F(null, null, this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public f(@NotNull o oVar, @NotNull hr.b<tr.c> bVar, @NotNull String str, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull uy.a aVar, @NotNull fv.f fVar, @NotNull ky.a aVar2, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar3) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "contentRepository");
        Intrinsics.checkNotNullParameter(str, "generalErrorMessage");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(aVar, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(fVar, "pairingReporter");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar3, "findDeviceForVidUseCase");
        this.generalErrorMessage = str;
        this.headlessApi = cVar;
        this.deepLinkNavigator = aVar;
        this.pairingReporter = fVar;
        this.analyticsHelper = aVar2;
        this.findDeviceForVidUseCase = aVar3;
        this._uiStateLiveData = new r0<>();
        tr.c cVar2 = null;
        this._eventsFlow = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            cVar2 = (tr.c) content.getData();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(((Result.Failure) content).getException());
        }
        this.content = cVar2;
        this._triggerFireworksLiveData = new r0<>();
        this._exitNavigationLiveData = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final tr.c.b B(HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState, tr.c content) throws NoWhenBranchMatchedException {
        int i = e.$EnumSwitchMapping$0[mediaState.ordinal()];
        if (i == 1) {
            return content.e();
        }
        if (i == 2) {
            return content.g();
        }
        if (i == 3) {
            return content.h();
        }
        if (i == 4) {
            return content.f();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(yt.a aVar, mt.c cVar, Continuation<? super Unit> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i = hVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.label = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objQ = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ);
            if (!this.isGestureReported) {
                com.disney.wdpro.hawkeye.headless.api.c cVar2 = this.headlessApi;
                hVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                hVar.L$1 = cVar;
                hVar.label = 1;
                objQ = cVar2.q(aVar, hVar);
                if (objQ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        cVar = (mt.c) hVar.L$1;
        ResultKt.throwOnFailure(objQ);
        ju.a.b bVar = (ju.a) objQ;
        if (bVar instanceof ju.a.b) {
            this.pairingReporter.b(cVar.name(), Boxing.boxInt(((qt.g) bVar.a()).c().a()));
        }
        this.isGestureReported = true;
        return Unit.INSTANCE;
    }

    private final void y(tr.c content) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0086f(content, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c.ContentErrorEvent z() {
        return new c.ContentErrorEvent(new MABannerConfig(this.generalErrorMessage, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
    }

    @NotNull
    public final m0<a> A() {
        return this._exitNavigationLiveData;
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<FireworksGestureModel>> C() {
        return this._triggerFireworksLiveData;
    }

    public final void D(@NotNull String guestId, @NotNull String mediaId, boolean launchedFromManageMedia, @NotNull String productId, boolean isPrimary, @NotNull HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState) {
        tr.c.b bVarE;
        Intrinsics.checkNotNullParameter(guestId, uy.c.GUEST_ID);
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(mediaState, "mediaState");
        this.guestId = guestId;
        this.mediaId = mediaId;
        this.launchedFromManageMedia = launchedFromManageMedia;
        this.isPrimary = isPrimary;
        this.productId = productId;
        this.mediaState = mediaState;
        ky.a aVar = this.analyticsHelper;
        HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState2 = HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.LINKED;
        aVar.e(productId, launchedFromManageMedia, mediaState != mediaState2, isPrimary);
        tr.c cVar = this.content;
        MAAssetType mAAssetType = null;
        if (cVar == null) {
            this._uiStateLiveData.setValue(d.a.INSTANCE);
            i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(null), 3, (Object) null);
            return;
        }
        int i = e.$EnumSwitchMapping$0[mediaState.ordinal()];
        if (i == 1) {
            bVarE = cVar.e();
        } else if (i == 2) {
            bVarE = cVar.g();
        } else if (i == 3) {
            bVarE = cVar.h();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            bVarE = cVar.f();
        }
        boolean z = mediaState != mediaState2;
        if (z) {
            y(cVar);
        }
        r0<d> r0Var = this._uiStateLiveData;
        TextWithAccessibility textWithAccessibilityD = bVarE.d();
        TextWithAccessibility textWithAccessibilityA = bVarE.a();
        TextWithAccessibility textWithAccessibilityB = bVarE.b().b();
        TextWithAccessibility textWithAccessibilityB2 = bVarE.c().b();
        MAAssetType mAAssetTypeA = cVar.a();
        String strB = cVar.b();
        if (z && !cVar.c().isEmpty()) {
            mAAssetType = (MAAssetType) CollectionsKt.random(cVar.c(), Random.Default);
        }
        r0Var.setValue(new d.MediaState(textWithAccessibilityD, textWithAccessibilityA, textWithAccessibilityB, textWithAccessibilityB2, mAAssetTypeA, strB, mAAssetType));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    public final void E(@NotNull b action) {
        boolean z;
        Intrinsics.checkNotNullParameter(action, "action");
        HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState = this.mediaState;
        if (mediaState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaState");
            mediaState = null;
        }
        if (mediaState == HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.LINKED) {
            z = false;
        } else {
            HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState2 = this.mediaState;
            if (mediaState2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaState");
                mediaState2 = null;
            }
            if (mediaState2 != HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRING_NOT_REQUIRED) {
                z = true;
            } else {
                z = false;
            }
        }
        if (Intrinsics.areEqual(action, b.a.INSTANCE)) {
            if (this.launchedFromManageMedia) {
                this._exitNavigationLiveData.setValue(new a.BackPress(z));
                return;
            } else {
                uy.a.b(this.deepLinkNavigator, new mr.a(uy.c.MAGIC_BANDS_AND_MORE.getLink()), null, 2, null);
                this._exitNavigationLiveData.setValue(new a.Finish(z));
                return;
            }
        }
        if (Intrinsics.areEqual(action, b.C0085b.INSTANCE)) {
            ky.a aVar = this.analyticsHelper;
            String str = this.productId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str = null;
            }
            aVar.d(str, this.isPrimary);
            tr.c cVar = this.content;
            if (cVar != null) {
                HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState3 = this.mediaState;
                if (mediaState3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaState");
                    mediaState3 = null;
                }
                uy.a.b(this.deepLinkNavigator, B(mediaState3, cVar).b().a(), null, 2, null);
                this._exitNavigationLiveData.setValue(new a.Finish(z));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(action, b.c.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        ky.a aVar2 = this.analyticsHelper;
        String str2 = this.productId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str2 = null;
        }
        aVar2.c(str2, this.isPrimary);
        tr.c cVar2 = this.content;
        if (cVar2 != null) {
            HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState4 = this.mediaState;
            if (mediaState4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaState");
                mediaState4 = null;
            }
            uy.a.b(this.deepLinkNavigator, B(mediaState4, cVar2).c().a(), null, 2, null);
            this._exitNavigationLiveData.setValue(new a.Finish(z));
        }
    }

    @NotNull
    public final h0<c> getEventsFlow() {
        return this._eventsFlow;
    }

    @NotNull
    public final m0<d> getUiStateLiveData() {
        return this._uiStateLiveData;
    }
}
