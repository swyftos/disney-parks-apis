package com.disney.wdpro.hawkeye.ui.link.scan;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j0;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.disney.wdpro.hawkeye.ui.scanner.model.HawkeyeNfcDeviceScanningResult;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import ey.p;
import gu.q;
import gy.HawkeyeDialogContent;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import wu.n;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003hijB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020#H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005R(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001b\u0010<\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\"\u0010>\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010f¨\u0006k"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lgu/e;", "<init>", "()V", "", "initDependencyInjection", "initViews", "initViewModel", "Lgy/a;", "hawkeyeDialogContent", "r0", "(Lgy/a;)V", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$a;", "event", "j0", "(Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;)V", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;", "uiState", "l0", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/h$b;)V", "Lwq/e;", "textWithIcon", "t0", "(Lwq/e;)V", "claimableError", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "b0", "(Lwq/e;)Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/h;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "i0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "scanTabViewModel$delegate", "Lkotlin/Lazy;", "h0", "()Lcom/disney/wdpro/hawkeye/ui/link/scan/h;", "scanTabViewModel", "Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/b;", "scanTabAdapter", "Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/b;", "g0", "()Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/b;", "setScanTabAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/b;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "a0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "f0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "e0", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "c0", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput$VidInput;", "_vidInput", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput$VidInput;", "Lwu/n;", "binding", "Lwu/n;", "Companion", "ViewInput", "NfcDeviceScannerArguments", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeScanTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScanTabFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,291:1\n1#2:292\n257#3,2:293\n257#3,2:295\n257#3,2:302\n10#4,3:297\n13#4:301\n10#5:300\n*S KotlinDebug\n*F\n+ 1 HawkeyeScanTabFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment\n*L\n223#1:293,2\n242#1:295,2\n134#1:302,2\n68#1:297,3\n68#1:301\n68#1:300\n*E\n"})
public final class HawkeyeScanTabFragment extends Fragment implements MALoaderExtensions, gu.e, TraceFieldInterface {

    @NotNull
    private static final String ARG_VID = "VID";
    public Trace _nr_trace;

    @Nullable
    private ViewInput.VidInput _vidInput;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private n binding;

    @Inject
    public o crashHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public com.disney.wdpro.hawkeye.ui.link.scan.adapter.b scanTabAdapter;

    /* JADX INFO: renamed from: scanTabViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy scanTabViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.d
        public final Object invoke() {
            return HawkeyeScanTabFragment.q0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<h> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$NfcDeviceScannerArguments;", "Landroid/os/Parcelable;", "", "title", "message", "cancelText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NfcDeviceScannerArguments implements Parcelable {

        @NotNull
        private final String cancelText;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        @NotNull
        public static final Parcelable.Creator<NfcDeviceScannerArguments> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<NfcDeviceScannerArguments> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NfcDeviceScannerArguments createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new NfcDeviceScannerArguments(parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NfcDeviceScannerArguments[] newArray(int i) {
                return new NfcDeviceScannerArguments[i];
            }
        }

        public NfcDeviceScannerArguments(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "cancelText");
            this.title = str;
            this.message = str2;
            this.cancelText = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCancelText() {
            return this.cancelText;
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

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NfcDeviceScannerArguments)) {
                return false;
            }
            NfcDeviceScannerArguments nfcDeviceScannerArguments = (NfcDeviceScannerArguments) other;
            return Intrinsics.areEqual(this.title, nfcDeviceScannerArguments.title) && Intrinsics.areEqual(this.message, nfcDeviceScannerArguments.message) && Intrinsics.areEqual(this.cancelText, nfcDeviceScannerArguments.cancelText);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.cancelText.hashCode();
        }

        @NotNull
        public String toString() {
            return "NfcDeviceScannerArguments(title=" + this.title + ", message=" + this.message + ", cancelText=" + this.cancelText + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.message);
            dest.writeString(this.cancelText);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput;", "Landroid/os/Parcelable;", "<init>", "()V", "VidInput", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput$VidInput;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ViewInput implements Parcelable {
        public static final int $stable = 0;

        public /* synthetic */ ViewInput(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ViewInput() {
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput$VidInput;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$ViewInput;", "", "vid", "", "consumed", "<init>", "(Ljava/lang/String;Z)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Z", "a", "()Z", "c", "(Z)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class VidInput extends ViewInput {
            private boolean consumed;

            @NotNull
            private final String vid;

            @NotNull
            public static final Parcelable.Creator<VidInput> CREATOR = new a();
            public static final int $stable = 8;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<VidInput> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final VidInput createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new VidInput(parcel.readString(), parcel.readInt() != 0);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final VidInput[] newArray(int i) {
                    return new VidInput[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VidInput(@NotNull String str, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "vid");
                this.vid = str;
                this.consumed = z;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public boolean getConsumed() {
                return this.consumed;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getVid() {
                return this.vid;
            }

            public void c(boolean z) {
                this.consumed = z;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VidInput)) {
                    return false;
                }
                VidInput vidInput = (VidInput) other;
                return Intrinsics.areEqual(this.vid, vidInput.vid) && this.consumed == vidInput.consumed;
            }

            public int hashCode() {
                return (this.vid.hashCode() * 31) + Boolean.hashCode(this.consumed);
            }

            @NotNull
            public String toString() {
                return "VidInput(vid=" + this.vid + ", consumed=" + this.consumed + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.vid);
                dest.writeInt(this.consumed ? 1 : 0);
            }

            public /* synthetic */ VidInput(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$a;", "", "<init>", "()V", "", "vid", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment;", "ARG_VID", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final HawkeyeScanTabFragment a(@Nullable String vid) {
            HawkeyeScanTabFragment hawkeyeScanTabFragment = new HawkeyeScanTabFragment();
            Bundle bundle = new Bundle();
            if (vid != null) {
                bundle.putString(HawkeyeScanTabFragment.ARG_VID, vid);
            }
            hawkeyeScanTabFragment.setArguments(bundle);
            return hawkeyeScanTabFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgy/a;", "it", "", "<anonymous>", "(Lgy/a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment$initViewModel$3", f = "HawkeyeScanTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<HawkeyeDialogContent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HawkeyeDialogContent hawkeyeDialogContent, Continuation<? super Unit> continuation) {
            return create(hawkeyeDialogContent, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = HawkeyeScanTabFragment.this.new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            HawkeyeDialogContent hawkeyeDialogContent = (HawkeyeDialogContent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeScanTabFragment.this.r0(hawkeyeDialogContent);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final MAWarningView.Config b0(wq.e claimableError) {
        return new MAWarningView.Config(claimableError.c(), gu.h.hawkeye_error_icon_color, gu.h.hawkeye_error_icon_background, claimableError.d(), f0(), (ViewMargins) null, false, q.HawkeyeErrorMessage, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null);
    }

    private final h h0() {
        return (h) this.scanTabViewModel.getValue();
    }

    private final void initDependencyInjection() {
        r activity = getActivity();
        if (activity != null) {
            l application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
            p.a aVarA = application.h().g().a();
            u lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            aVarA.a(new ey.e(activity, lifecycle)).build().a(this);
        }
    }

    private final void initViewModel() {
        h0().getUiStateLiveData().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.b
            public final Object invoke(Object obj) {
                return HawkeyeScanTabFragment.m0(this.a, (h.b) obj);
            }
        }));
        h0().z().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.c
            public final Object invoke(Object obj) {
                return HawkeyeScanTabFragment.n0(this.a, (MAConsumeOnceEvent) obj);
            }
        }));
        k.P(k.U(h0().D(), new b(null)), f0.a(this));
        h0().start();
    }

    private final void initViews() {
        final n nVar = this.binding;
        if (nVar != null) {
            nVar.itemRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            nVar.itemRecyclerView.setAdapter(g0());
            MAHyperionButton mAHyperionButton = nVar.scanMediaBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "scanMediaBtn");
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.a
                public final Object invoke() {
                    return HawkeyeScanTabFragment.o0(nVar, this);
                }
            }, 1, (Object) null);
        }
    }

    private final void j0(MAConsumeOnceEvent<h.a> event) {
        h.a aVar = (h.a) event.getPayloadIfNotHandled();
        if (aVar instanceof h.a.ScanNotValid) {
            h.a.ScanNotValid c0106a = (h.a.ScanNotValid) aVar;
            a0().showBanner(new MABannerConfig(c0106a.getBannerMessage().getText(), c0106a.getBannerTitle().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.f
                public final Object invoke(Object obj) {
                    return HawkeyeScanTabFragment.k0(this.a, (MABannerAction) obj);
                }
            }), (Throwable) null, 8, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(HawkeyeScanTabFragment hawkeyeScanTabFragment, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            hawkeyeScanTabFragment.h0().J();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void l0(h.b uiState) throws NoWhenBranchMatchedException {
        n nVar = this.binding;
        if (nVar != null) {
            if (uiState instanceof h.b.ContentRetrieved) {
                h.b.ContentRetrieved c0107b = (h.b.ContentRetrieved) uiState;
                nVar.scanMediaBtn.setTextStyle(new MATextStyleConfig(c0107b.getScanCtaText(), Integer.valueOf(q.TWDCFont_Heavy_B1_W), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null));
                MAAccessibleViewType.Button button = MAAccessibleViewType.Button.INSTANCE;
                MAHyperionButton mAHyperionButton = nVar.scanMediaBtn;
                Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "scanMediaBtn");
                MAAccessibleViewTypeKt.updateAccessibilityConfiguration(button, mAHyperionButton);
                g0().submitList(c0107b.a());
                ViewInput.VidInput vidInput = this._vidInput;
                if (vidInput == null || vidInput.getConsumed()) {
                    return;
                }
                h0().I(vidInput.getVid());
                ViewInput.VidInput vidInput2 = this._vidInput;
                if (vidInput2 != null) {
                    vidInput2.c(true);
                    return;
                }
                return;
            }
            if (uiState instanceof h.b.ContentError) {
                nVar.scanMediaBtn.setEnabled(false);
                MABannerFactory mABannerFactoryA0 = a0();
                String string = getString(gu.p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryA0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
                return;
            }
            if (!(uiState instanceof h.b.Error)) {
                if (uiState instanceof h.b.Loading) {
                    showMAFullScreenLoader(this, G(this, ((h.b.Loading) uiState).getLoadingDescription(), f0(), e0(), c0()));
                    return;
                } else {
                    if (!(uiState instanceof h.b.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dismissMAFullScreenLoader(this);
                    return;
                }
            }
            dismissMAFullScreenLoader(this);
            h.b.Error cVar = (h.b.Error) uiState;
            h.b.f fVarA = cVar.getErrorType();
            if (fVarA instanceof h.b.f.AlreadyClaimed) {
                t0(((h.b.f.AlreadyClaimed) cVar.getErrorType()).getTextWithIcon());
                return;
            }
            if (fVarA instanceof h.b.f.NotMbp) {
                t0(((h.b.f.NotMbp) cVar.getErrorType()).getTextWithIcon());
                return;
            }
            if (fVarA instanceof h.b.f.NfcNotAvailable) {
                t0(((h.b.f.NfcNotAvailable) cVar.getErrorType()).getTextWithIcon());
                return;
            }
            if (!(fVarA instanceof h.b.f.LookupServiceError)) {
                throw new NoWhenBranchMatchedException();
            }
            a0().showBanner(new MABannerConfig(((h.b.f.LookupServiceError) cVar.getErrorType()).getMessage().getText(), ((h.b.f.LookupServiceError) cVar.getErrorType()).getTitle().getText(), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
            MAWarningView mAWarningView = nVar.warningMessage;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningMessage");
            mAWarningView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit m0(HawkeyeScanTabFragment hawkeyeScanTabFragment, h.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(bVar);
        hawkeyeScanTabFragment.l0(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(HawkeyeScanTabFragment hawkeyeScanTabFragment, MAConsumeOnceEvent mAConsumeOnceEvent) {
        Intrinsics.checkNotNull(mAConsumeOnceEvent);
        hawkeyeScanTabFragment.j0(mAConsumeOnceEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(n nVar, HawkeyeScanTabFragment hawkeyeScanTabFragment) {
        MAWarningView mAWarningView = nVar.warningMessage;
        Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningMessage");
        mAWarningView.setVisibility(8);
        hawkeyeScanTabFragment.h0().J();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final HawkeyeScanTabFragment p0(@Nullable String str) {
        return INSTANCE.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q0(HawkeyeScanTabFragment hawkeyeScanTabFragment) {
        return (h) v1.d(hawkeyeScanTabFragment, hawkeyeScanTabFragment.i0()).a(h.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(HawkeyeDialogContent hawkeyeDialogContent) {
        com.disney.wdpro.hawkeye.ui.scanner.d dVarA = com.disney.wdpro.hawkeye.ui.scanner.d.INSTANCE.a(new NfcDeviceScannerArguments(hawkeyeDialogContent.getDialogTitle().getText(), hawkeyeDialogContent.getDialogMessage().getText(), hawkeyeDialogContent.getDialogCancelText().getText()));
        r rVarRequireActivity = requireActivity();
        rVarRequireActivity.getSupportFragmentManager().K1(com.disney.wdpro.hawkeye.ui.scanner.d.NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_KEY, getViewLifecycleOwner(), new j0() { // from class: com.disney.wdpro.hawkeye.ui.link.scan.e
            public final void a(String str, Bundle bundle) {
                HawkeyeScanTabFragment.s0(this.a, str, bundle);
            }
        });
        dVarA.show(rVarRequireActivity.getSupportFragmentManager(), "HawkeyeNfcDeviceScannerFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(HawkeyeScanTabFragment hawkeyeScanTabFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HawkeyeNfcDeviceScanningResult hawkeyeNfcDeviceScanningResult = (HawkeyeNfcDeviceScanningResult) bundle.getParcelable(com.disney.wdpro.hawkeye.ui.scanner.d.NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_VALUE);
        if (hawkeyeNfcDeviceScanningResult != null) {
            hawkeyeScanTabFragment.h0().E(hawkeyeNfcDeviceScanningResult);
        }
    }

    private final void t0(wq.e textWithIcon) {
        n nVar = this.binding;
        if (nVar != null) {
            nVar.warningMessage.setConfig(b0(textWithIcon));
            MAWarningView mAWarningView = nVar.warningMessage;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningMessage");
            mAWarningView.setVisibility(0);
            nVar.warningMessage.sendAccessibilityEvent(Uuid.SIZE_BITS);
        }
    }

    @NotNull
    public final MABannerFactory a0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final o c0() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e0() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory f0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.link.scan.adapter.b g0() {
        com.disney.wdpro.hawkeye.ui.link.scan.adapter.b bVar = this.scanTabAdapter;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanTabAdapter");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<h> i0() {
        MAViewModelFactory<h> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeScanTabFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeScanTabFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        n nVarC = n.c(inflater, container, false);
        this.binding = nVarC;
        ConstraintLayout constraintLayoutB = nVarC != null ? nVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onResume() {
        super.onResume();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ViewInput.VidInput vidInput = this._vidInput;
        if (vidInput != null) {
            outState.putParcelable(ARG_VID, vidInput);
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ViewInput.VidInput vidInput;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState == null || (vidInput = (ViewInput.VidInput) savedInstanceState.getParcelable(ARG_VID)) == null) {
            Bundle arguments = getArguments();
            vidInput = (arguments == null || (string = arguments.getString(ARG_VID)) == null) ? null : new ViewInput.VidInput(string, false, 2, null);
        }
        this._vidInput = vidInput;
        initDependencyInjection();
        initViews();
        initViewModel();
    }
}
