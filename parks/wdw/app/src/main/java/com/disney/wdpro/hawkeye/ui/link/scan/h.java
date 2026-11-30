package com.disney.wdpro.hawkeye.ui.link.scan;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.ui.scanner.model.HawkeyeNfcDeviceScanningResult;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.h0;
import po0.j0;
import ty.HawkeyeDialogContent;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002]^BO\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0014\u0010\u001f\u001a\u00020\u0019*\u00020\u001eH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0016\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u0004\u0018\u00010\"2\b\u0010\u0016\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b%\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0016\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010\u001dJ\r\u0010.\u001a\u00020\u0019¢\u0006\u0004\b.\u0010\u001dJ\u0015\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0017¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010<R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER$\u0010H\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\"\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010K\u001a\u0010\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\"\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR$\u0010M\u001a\u0010\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\"\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0016\u0010N\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010AR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020?0S8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020C0W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001d\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P0S8F¢\u0006\u0006\u001a\u0004\b[\u0010U¨\u0006_"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h;", "Landroidx/lifecycle/r1;", "Lhr/b;", "Lns/a;", "screenContentRepository", "Lsy/a;", "viewItemsFactory", "Loy/b;", "navigationHelper", "Lcom/disney/wdpro/hawkeye/domain/link/usecase/a;", "productLookupUseCase", "Loy/a;", "alternateAssignFlowNavigationEntryProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Ley/a;", "analyticsHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lhr/b;Lsy/a;Loy/b;Lcom/disney/wdpro/hawkeye/domain/link/usecase/a;Loy/a;Lcom/disney/wdpro/analytics/o;Ley/a;Lcom/disney/wdpro/commons/n;)V", "Lts/b;", "type", "", "id", "", "H", "(Lts/b;Ljava/lang/String;)V", "y", "()V", "Lts/a;", "K", "(Lts/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "Lkr/e;", "B", "(Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;)Lkr/e;", "C", "Lxy/a;", "A", "(Lxy/a;)Lkr/e;", "", "G", "()Z", "F", "start", "J", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "result", "E", "(Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;)V", "vid", "I", "(Ljava/lang/String;)V", "Lhr/b;", "Lsy/a;", "Loy/b;", "Lcom/disney/wdpro/hawkeye/domain/link/usecase/a;", "Loy/a;", "Lcom/disney/wdpro/analytics/o;", "Ley/a;", "Lcom/disney/wdpro/commons/n;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "_uiStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lty/a;", "_scanDialogEvent", "Lpo0/c0;", "", "Lty/c;", "lookupErrorMap", "Ljava/util/Map;", "Lty/b;", "notSupportedMediaErrorMap", "Lns/a$a;", "hawkeyeNoNfcErrorMap", "screenContent", "Lns/a;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a;", "_mediaScanResultLiveData", "Landroidx/lifecycle/m0;", "getUiStateLiveData", "()Landroidx/lifecycle/m0;", "uiStateLiveData", "Lpo0/h0;", "D", "()Lpo0/h0;", "scanDialogEvent", "z", "mediaScanResultLiveData", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeScanTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScanTabViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n1193#2,2:304\n1267#2,4:306\n1193#2,2:310\n1267#2,4:312\n1193#2,2:316\n1267#2,4:318\n*S KotlinDebug\n*F\n+ 1 HawkeyeScanTabViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabViewModel\n*L\n129#1:304,2\n129#1:306,4\n132#1:310,2\n132#1:312,4\n135#1:316,2\n135#1:318,4\n*E\n"})
public final class h extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<MAConsumeOnceEvent<a>> _mediaScanResultLiveData;

    @NotNull
    private final c0<HawkeyeDialogContent> _scanDialogEvent;

    @NotNull
    private final r0<b> _uiStateLiveData;

    @NotNull
    private final oy.a alternateAssignFlowNavigationEntryProvider;

    @NotNull
    private final ey.a analyticsHelper;

    @NotNull
    private final o crashHelper;

    @Nullable
    private Map<ns.a.a, kr.e> hawkeyeNoNfcErrorMap;

    @Nullable
    private Map<ty.c, kr.e> lookupErrorMap;

    @NotNull
    private final oy.b navigationHelper;

    @Nullable
    private Map<ty.b, kr.e> notSupportedMediaErrorMap;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.link.usecase.a productLookupUseCase;
    private ns.a screenContent;

    @NotNull
    private final hr.b<ns.a> screenContentRepository;

    @NotNull
    private final sy.a viewItemsFactory;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bannerTitle", "bannerMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScanNotValid extends a {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility bannerMessage;

            @NotNull
            private final TextWithAccessibility bannerTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScanNotValid(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "bannerTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "bannerMessage");
                this.bannerTitle = textWithAccessibility;
                this.bannerMessage = textWithAccessibility2;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getBannerMessage() {
                return this.bannerMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getBannerTitle() {
                return this.bannerTitle;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScanNotValid)) {
                    return false;
                }
                ScanNotValid scanNotValid = (ScanNotValid) other;
                return Intrinsics.areEqual(this.bannerTitle, scanNotValid.bannerTitle) && Intrinsics.areEqual(this.bannerMessage, scanNotValid.bannerMessage);
            }

            public int hashCode() {
                return (this.bannerTitle.hashCode() * 31) + this.bannerMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScanNotValid(bannerTitle=" + this.bannerTitle + ", bannerMessage=" + this.bannerMessage + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a;", "", "mediaId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScanSuccessful extends a {
            public static final int $stable = 0;

            @NotNull
            private final String mediaId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScanSuccessful(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "mediaId");
                this.mediaId = str;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ScanSuccessful) && Intrinsics.areEqual(this.mediaId, ((ScanSuccessful) other).mediaId);
            }

            public int hashCode() {
                return this.mediaId.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScanSuccessful(mediaId=" + this.mediaId + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "", "<init>", "()V", "b", "a", "c", "d", "e", "f", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$d;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "Lsv/a;", "errorType", "<init>", "(Lsv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsv/a;", "getErrorType", "()Lsv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentError extends b {
            public static final int $stable = 8;

            @NotNull
            private final sv.a errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentError(@NotNull sv.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "errorType");
                this.errorType = aVar;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentError) && Intrinsics.areEqual(this.errorType, ((ContentError) other).errorType);
            }

            public int hashCode() {
                return this.errorType.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentError(errorType=" + this.errorType + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "scanCtaText", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentRetrieved extends b {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility scanCtaText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "scanCtaText");
                this.items = list;
                this.scanCtaText = textWithAccessibility;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getScanCtaText() {
                return this.scanCtaText;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContentRetrieved)) {
                    return false;
                }
                ContentRetrieved contentRetrieved = (ContentRetrieved) other;
                return Intrinsics.areEqual(this.items, contentRetrieved.items) && Intrinsics.areEqual(this.scanCtaText, contentRetrieved.scanCtaText);
            }

            public int hashCode() {
                return (this.items.hashCode() * 31) + this.scanCtaText.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentRetrieved(items=" + this.items + ", scanCtaText=" + this.scanCtaText + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "errorType", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "a", "()Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends b {
            public static final int $stable = 0;

            @NotNull
            private final f errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull f fVar) {
                super(null);
                Intrinsics.checkNotNullParameter(fVar, "errorType");
                this.errorType = fVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final f getErrorType() {
                return this.errorType;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.errorType, ((Error) other).errorType);
            }

            public int hashCode() {
                return this.errorType.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$d, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$d;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends b {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$e;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends b {
            public static final int $stable = 0;

            @NotNull
            public static final e INSTANCE = new e();

            private e() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "", "<init>", "()V", "b", "a", "d", "c", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$c;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class f {
            public static final int $stable = 0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$f$a, reason: from toString */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "Lkr/e;", "textWithIcon", "<init>", "(Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class AlreadyClaimed extends f {
                public static final int $stable = 8;

                @NotNull
                private final kr.e textWithIcon;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AlreadyClaimed(@NotNull kr.e eVar) {
                    super(null);
                    Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
                    this.textWithIcon = eVar;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final kr.e getTextWithIcon() {
                    return this.textWithIcon;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof AlreadyClaimed) && Intrinsics.areEqual(this.textWithIcon, ((AlreadyClaimed) other).textWithIcon);
                }

                public int hashCode() {
                    return this.textWithIcon.hashCode();
                }

                @NotNull
                public String toString() {
                    return "AlreadyClaimed(textWithIcon=" + this.textWithIcon + ")";
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$f$b, reason: collision with other inner class name and from toString */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$b;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", CallDialogFragment.MESSAGE_ARGS, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class LookupServiceError extends f {
                public static final int $stable = 8;

                @NotNull
                private final TextWithAccessibility message;

                @NotNull
                private final TextWithAccessibility title;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public LookupServiceError(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                    super(null);
                    Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                    Intrinsics.checkNotNullParameter(textWithAccessibility2, CallDialogFragment.MESSAGE_ARGS);
                    this.title = textWithAccessibility;
                    this.message = textWithAccessibility2;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final TextWithAccessibility getMessage() {
                    return this.message;
                }

                @NotNull
                /* JADX INFO: renamed from: b, reason: from getter */
                public final TextWithAccessibility getTitle() {
                    return this.title;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LookupServiceError)) {
                        return false;
                    }
                    LookupServiceError lookupServiceError = (LookupServiceError) other;
                    return Intrinsics.areEqual(this.title, lookupServiceError.title) && Intrinsics.areEqual(this.message, lookupServiceError.message);
                }

                public int hashCode() {
                    return (this.title.hashCode() * 31) + this.message.hashCode();
                }

                @NotNull
                public String toString() {
                    return "LookupServiceError(title=" + this.title + ", message=" + this.message + ")";
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$f$c, reason: from toString */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$c;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "Lkr/e;", "textWithIcon", "<init>", "(Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class NfcNotAvailable extends f {
                public static final int $stable = 8;

                @NotNull
                private final kr.e textWithIcon;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public NfcNotAvailable(@NotNull kr.e eVar) {
                    super(null);
                    Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
                    this.textWithIcon = eVar;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final kr.e getTextWithIcon() {
                    return this.textWithIcon;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof NfcNotAvailable) && Intrinsics.areEqual(this.textWithIcon, ((NfcNotAvailable) other).textWithIcon);
                }

                public int hashCode() {
                    return this.textWithIcon.hashCode();
                }

                @NotNull
                public String toString() {
                    return "NfcNotAvailable(textWithIcon=" + this.textWithIcon + ")";
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.h$b$f$d, reason: from toString */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f$d;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b$f;", "Lkr/e;", "textWithIcon", "<init>", "(Lkr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkr/e;", "a", "()Lkr/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class NotMbp extends f {
                public static final int $stable = 8;

                @NotNull
                private final kr.e textWithIcon;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public NotMbp(@NotNull kr.e eVar) {
                    super(null);
                    Intrinsics.checkNotNullParameter(eVar, "textWithIcon");
                    this.textWithIcon = eVar;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final kr.e getTextWithIcon() {
                    return this.textWithIcon;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof NotMbp) && Intrinsics.areEqual(this.textWithIcon, ((NotMbp) other).textWithIcon);
                }

                public int hashCode() {
                    return this.textWithIcon.hashCode();
                }

                @NotNull
                public String toString() {
                    return "NotMbp(textWithIcon=" + this.textWithIcon + ")";
                }
            }

            public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private f() {
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HawkeyeGuestProduct.b.values().length];
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.MAGIC_BAND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeGuestProduct.b.ADMISSION_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[xy.a.values().length];
            try {
                iArr2[xy.a.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[xy.a.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabViewModel$lookUpProduct$1", f = "HawkeyeScanTabViewModel.kt", i = {1}, l = {215, 216}, m = "invokeSuspend", n = {"lookUpResult"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ ts.b $type;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ts.b bVar, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$type = bVar;
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new d(this.$type, this.$id, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (r1.K(r3, r5) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                h.this._uiStateLiveData.setValue(b.e.INSTANCE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.domain.link.usecase.a aVar = h.this.productLookupUseCase;
            ts.b bVar = this.$type;
            String str = this.$id;
            this.label = 1;
            obj = aVar.a(bVar, str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                h hVar = h.this;
                ts.a aVar2 = (ts.a) success.getData();
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.label = 2;
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                h.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                h.this.y();
            }
            h.this._uiStateLiveData.setValue(b.e.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabViewModel$onScanDeviceTapped$1", f = "HawkeyeScanTabViewModel.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = h.this._scanDialogEvent;
                ns.a aVar = h.this.screenContent;
                ns.a aVar2 = null;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar = null;
                }
                TextWithAccessibility textWithAccessibilityC = aVar.g().c();
                ns.a aVar3 = h.this.screenContent;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    aVar3 = null;
                }
                TextWithAccessibility textWithAccessibilityB = aVar3.g().b();
                ns.a aVar4 = h.this.screenContent;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    aVar2 = aVar4;
                }
                HawkeyeDialogContent hawkeyeDialogContent = new HawkeyeDialogContent(textWithAccessibilityC, textWithAccessibilityB, aVar2.g().a());
                this.label = 1;
                if (c0Var.emit(hawkeyeDialogContent, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabViewModel", f = "HawkeyeScanTabViewModel.kt", i = {0}, l = {264}, m = "processLookupData", n = {"$this$processLookupData"}, s = {"L$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return h.this.K(null, this);
        }
    }

    @Inject
    public h(@NotNull hr.b<ns.a> bVar, @NotNull sy.a aVar, @NotNull oy.b bVar2, @NotNull com.disney.wdpro.hawkeye.domain.link.usecase.a aVar2, @NotNull oy.a aVar3, @NotNull o oVar, @NotNull ey.a aVar4, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(bVar, "screenContentRepository");
        Intrinsics.checkNotNullParameter(aVar, "viewItemsFactory");
        Intrinsics.checkNotNullParameter(bVar2, "navigationHelper");
        Intrinsics.checkNotNullParameter(aVar2, "productLookupUseCase");
        Intrinsics.checkNotNullParameter(aVar3, "alternateAssignFlowNavigationEntryProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar4, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.screenContentRepository = bVar;
        this.viewItemsFactory = aVar;
        this.navigationHelper = bVar2;
        this.productLookupUseCase = aVar2;
        this.alternateAssignFlowNavigationEntryProvider = aVar3;
        this.crashHelper = oVar;
        this.analyticsHelper = aVar4;
        this.parkAppConfiguration = nVar;
        this._uiStateLiveData = new r0<>();
        this._scanDialogEvent = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this._mediaScanResultLiveData = new r0<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final kr.e A(xy.a type) throws NoWhenBranchMatchedException {
        int i = c.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            Map<ns.a.a, kr.e> map = this.hawkeyeNoNfcErrorMap;
            if (map != null) {
                return map.get(ns.a.a.DISABLED);
            }
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Map<ns.a.a, kr.e> map2 = this.hawkeyeNoNfcErrorMap;
        if (map2 != null) {
            return map2.get(ns.a.a.NO_NFC);
        }
        return null;
    }

    private final kr.e B(HawkeyeGuestProduct.b type) {
        Map<ty.c, kr.e> map;
        int i = type == null ? -1 : c.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            Map<ty.c, kr.e> map2 = this.lookupErrorMap;
            if (map2 != null) {
                return map2.get(ty.c.BAND_PLUS);
            }
            return null;
        }
        if (i != 2) {
            if (i == 3 && (map = this.lookupErrorMap) != null) {
                return map.get(ty.c.CARD);
            }
            return null;
        }
        Map<ty.c, kr.e> map3 = this.lookupErrorMap;
        if (map3 != null) {
            return map3.get(ty.c.BAND);
        }
        return null;
    }

    private final kr.e C(HawkeyeGuestProduct.b type) {
        int i = type == null ? -1 : c.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 2) {
            Map<ty.b, kr.e> map = this.notSupportedMediaErrorMap;
            if (map != null) {
                return map.get(ty.b.BAND);
            }
            return null;
        }
        if (i != 3) {
            Map<ty.b, kr.e> map2 = this.notSupportedMediaErrorMap;
            if (map2 != null) {
                return map2.get(ty.b.OTHER);
            }
            return null;
        }
        Map<ty.b, kr.e> map3 = this.notSupportedMediaErrorMap;
        if (map3 != null) {
            return map3.get(ty.b.CARD);
        }
        return null;
    }

    private final boolean F() {
        return !G();
    }

    private final boolean G() {
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), "WDW");
    }

    private final void H(ts.b type, String id) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(type, id, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(ts.a aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.label = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objA = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (F() && !aVar.g()) {
                kr.e eVarC = C(aVar.c());
                this._uiStateLiveData.setValue(eVarC == null ? new b.ContentError(new sv.a.a(false)) : new b.Error(new b.f.NotMbp(eVarC)));
                return Unit.INSTANCE;
            }
            if (!aVar.f()) {
                kr.e eVarB = B(aVar.c());
                this._uiStateLiveData.setValue(eVarB == null ? new b.ContentError(new sv.a.a(false)) : new b.Error(new b.f.AlreadyClaimed(eVarB)));
                return Unit.INSTANCE;
            }
            HawkeyeGuestProduct.b bVarC = aVar.c();
            if ((bVarC == null ? -1 : c.$EnumSwitchMapping$0[bVarC.ordinal()]) == 1) {
                this.navigationHelper.a(new oy.b.a.AssignGuest(aVar.e(), aVar.b(), aVar.a(), aVar.d(), "MAGIC_BAND_PLUS"));
            } else {
                oy.a aVar2 = this.alternateAssignFlowNavigationEntryProvider;
                String strB = aVar.b();
                HawkeyeGuestProduct.b bVarC2 = aVar.c();
                String value = bVarC2 != null ? bVarC2.getValue() : null;
                List<String> listEmptyList = CollectionsKt.emptyList();
                fVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                fVar.label = 1;
                objA = aVar2.a(strB, listEmptyList, value, fVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        Result.Success success = (Result) objA;
        if (success instanceof Result.Success) {
            this.navigationHelper.a(new oy.b.a.MagicBandAndOtherMediaLinking((NavigationEntry) success.getData()));
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            y();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        r0<b> r0Var = this._uiStateLiveData;
        ns.a aVar = this.screenContent;
        ns.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        TextWithAccessibility textWithAccessibilityB = aVar.h().a().b();
        ns.a aVar3 = this.screenContent;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            aVar2 = aVar3;
        }
        r0Var.setValue(new b.Error(new b.f.LookupServiceError(textWithAccessibilityB, aVar2.h().a().a())));
    }

    @NotNull
    public final h0<HawkeyeDialogContent> D() {
        return this._scanDialogEvent;
    }

    public final void E(@NotNull HawkeyeNfcDeviceScanningResult result) {
        MAConsumeOnceEvent mAConsumeOnceEvent;
        Intrinsics.checkNotNullParameter(result, "result");
        ns.a aVar = null;
        if (result instanceof HawkeyeNfcDeviceScanningResult.Failed) {
            kr.e eVarA = A(((HawkeyeNfcDeviceScanningResult.Failed) result).getErrorType());
            if (eVarA != null) {
                this._uiStateLiveData.setValue(new b.Error(new b.f.NfcNotAvailable(eVarA)));
                return;
            }
            r0<MAConsumeOnceEvent<a>> r0Var = this._mediaScanResultLiveData;
            ns.a aVar2 = this.screenContent;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                aVar2 = null;
            }
            TextWithAccessibility textWithAccessibilityB = aVar2.h().b().b();
            ns.a aVar3 = this.screenContent;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            } else {
                aVar = aVar3;
            }
            r0Var.setValue(new MAConsumeOnceEvent(new a.ScanNotValid(textWithAccessibilityB, aVar.h().b().a())));
            return;
        }
        if (!(result instanceof HawkeyeNfcDeviceScanningResult.ScanSuccessful)) {
            if (!Intrinsics.areEqual(result, HawkeyeNfcDeviceScanningResult.ScanCancelled.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        r0<b> r0Var2 = this._uiStateLiveData;
        ns.a aVar4 = this.screenContent;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            aVar = aVar4;
        }
        r0Var2.setValue(new b.Loading(aVar.c()));
        r0<MAConsumeOnceEvent<a>> r0Var3 = this._mediaScanResultLiveData;
        HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue value = ((HawkeyeNfcDeviceScanningResult.ScanSuccessful) result).getValue();
        if (value instanceof HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Pid) {
            HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Pid pid = (HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Pid) value;
            H(ts.b.PUBLIC_ID, pid.getPid());
            mAConsumeOnceEvent = new MAConsumeOnceEvent(new a.ScanSuccessful(pid.getPid()));
        } else {
            if (!(value instanceof HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Vid)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Vid vid = (HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Vid) value;
            H(ts.b.VISUAL_ID, vid.getVid());
            mAConsumeOnceEvent = new MAConsumeOnceEvent(new a.ScanSuccessful(vid.getVid()));
        }
        r0Var3.setValue(mAConsumeOnceEvent);
    }

    public final void I(@NotNull String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        r0<b> r0Var = this._uiStateLiveData;
        ns.a aVar = this.screenContent;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            aVar = null;
        }
        r0Var.setValue(new b.Loading(aVar.c()));
        H(ts.b.VISUAL_ID, vid);
    }

    public final void J() {
        this.analyticsHelper.e();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
    }

    @NotNull
    public final m0<b> getUiStateLiveData() {
        return this._uiStateLiveData;
    }

    public final void start() {
        Object contentError;
        r0<b> r0Var = this._uiStateLiveData;
        Result.Success content = this.screenContentRepository.getContent();
        if (content instanceof Result.Success) {
            Result.Success success = content;
            this.screenContent = (ns.a) success.getData();
            Set<Map.Entry> setEntrySet = ((ns.a) success.getData()).a().entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            for (Map.Entry entry : setEntrySet) {
                Pair pair = TuplesKt.to(ty.c.valueOf((String) entry.getKey()), entry.getValue());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            this.lookupErrorMap = linkedHashMap;
            Set<Map.Entry> setEntrySet2 = ((ns.a) success.getData()).e().entrySet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet2, 10)), 16));
            for (Map.Entry entry2 : setEntrySet2) {
                Pair pair2 = TuplesKt.to(ty.b.valueOf((String) entry2.getKey()), entry2.getValue());
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
            this.notSupportedMediaErrorMap = linkedHashMap2;
            Set<Map.Entry> setEntrySet3 = ((ns.a) success.getData()).d().entrySet();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet3, 10)), 16));
            for (Map.Entry entry3 : setEntrySet3) {
                Pair pair3 = TuplesKt.to(ns.a.a.valueOf((String) entry3.getKey()), entry3.getValue());
                linkedHashMap3.put(pair3.getFirst(), pair3.getSecond());
            }
            this.hawkeyeNoNfcErrorMap = linkedHashMap3;
            contentError = new b.ContentRetrieved(this.viewItemsFactory.a((ns.a) success.getData()), ((ns.a) success.getData()).f());
            this.analyticsHelper.d();
        } else {
            if (!(content instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) content).getException());
            contentError = new b.ContentError(new sv.a.a(false));
        }
        r0Var.setValue(contentError);
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<a>> z() {
        return this._mediaScanResultLiveData;
    }
}
