package com.disney.wdpro.hawkeye.ui.link.pairing;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.s;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 t2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002uvB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001b\u0010s\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r¨\u0006w"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Ltu/f;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "", "B0", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;", "params", "C0", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;)V", "initViews", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "uiState", "z0", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;)V", "", "title", CallDialogFragment.MESSAGE_ARGS, "positiveButtonText", "negativeButtonText", "Lkotlin/Function0;", "positiveButtonClickListener", "negativeButtonClickListener", "o0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/appcompat/app/d;", "activity", "A0", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "v0", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "u0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getImageLoader$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "setImageLoader$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "y0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRenderer", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "t0", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRenderer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Ldv/e$a;", "permissionsInvokerInput", "Ldv/e$a;", "w0", "()Ldv/e$a;", "setPermissionsInvokerInput$hawkeye_ui_release", "(Ldv/e$a;)V", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/c;", "adapter", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/c;", "s0", "()Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/c;", "D0", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/c;)V", "Ldv/c;", "permissionsRequestor", "Ldv/c;", "Ljv/e;", "binding", "Ljv/e;", "viewModel$delegate", "Lkotlin/Lazy;", "x0", "()Lcom/disney/wdpro/hawkeye/ui/link/pairing/m;", "viewModel", "Companion", "PairingParams", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyePairingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,268:1\n106#2,15:269\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingFragment.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment\n*L\n83#1:269,15\n*E\n"})
public final class HawkeyePairingFragment extends Fragment implements MATextViewExtensions, tu.f, MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String PAIRING_PARAMS_ARG = "PAIRING_PARAMS_ARG";
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    public com.disney.wdpro.hawkeye.ui.link.pairing.adapter.c adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRenderer;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private jv.e binding;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    @MAAssetViewImageRendererLoader
    public MAImageLoader imageLoader;

    @Inject
    public dv.e.a permissionsInvokerInput;
    private dv.c permissionsRequestor;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<m> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b&\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b+\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;", "Landroid/os/Parcelable;", "", uy.c.GUEST_ID, "deviceVid", "displayDeviceVid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "productId", uy.c.MEDIA_TYPE, "", "launchedFromManageMedia", "isPrimary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "b", "c", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "f", "e", "Z", "d", "()Z", "g", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingParams implements Parcelable {

        @Nullable
        private final MAAssetType asset;

        @NotNull
        private final String deviceVid;

        @NotNull
        private final String displayDeviceVid;

        @NotNull
        private final String guestId;
        private final boolean isPrimary;
        private final boolean launchedFromManageMedia;

        @NotNull
        private final String mediaType;

        @NotNull
        private final String productId;

        @NotNull
        public static final Parcelable.Creator<PairingParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<PairingParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PairingParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                MAAssetType parcelable = parcel.readParcelable(PairingParams.class.getClassLoader());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new PairingParams(string, string2, string3, parcelable, string4, string5, z, parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PairingParams[] newArray(int i) {
                return new PairingParams[i];
            }
        }

        public PairingParams(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType mAAssetType, @NotNull String str4, @NotNull String str5, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, uy.c.GUEST_ID);
            Intrinsics.checkNotNullParameter(str2, "deviceVid");
            Intrinsics.checkNotNullParameter(str3, "displayDeviceVid");
            Intrinsics.checkNotNullParameter(str4, "productId");
            Intrinsics.checkNotNullParameter(str5, uy.c.MEDIA_TYPE);
            this.guestId = str;
            this.deviceVid = str2;
            this.displayDeviceVid = str3;
            this.asset = mAAssetType;
            this.productId = str4;
            this.mediaType = str5;
            this.launchedFromManageMedia = z;
            this.isPrimary = z2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeviceVid() {
            return this.deviceVid;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDisplayDeviceVid() {
            return this.displayDeviceVid;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getLaunchedFromManageMedia() {
            return this.launchedFromManageMedia;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getMediaType() {
            return this.mediaType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingParams)) {
                return false;
            }
            PairingParams pairingParams = (PairingParams) other;
            return Intrinsics.areEqual(this.guestId, pairingParams.guestId) && Intrinsics.areEqual(this.deviceVid, pairingParams.deviceVid) && Intrinsics.areEqual(this.displayDeviceVid, pairingParams.displayDeviceVid) && Intrinsics.areEqual(this.asset, pairingParams.asset) && Intrinsics.areEqual(this.productId, pairingParams.productId) && Intrinsics.areEqual(this.mediaType, pairingParams.mediaType) && this.launchedFromManageMedia == pairingParams.launchedFromManageMedia && this.isPrimary == pairingParams.isPrimary;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            int iHashCode = ((((this.guestId.hashCode() * 31) + this.deviceVid.hashCode()) * 31) + this.displayDeviceVid.hashCode()) * 31;
            MAAssetType mAAssetType = this.asset;
            return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.productId.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + Boolean.hashCode(this.isPrimary);
        }

        @NotNull
        public String toString() {
            return "PairingParams(guestId=" + this.guestId + ", deviceVid=" + this.deviceVid + ", displayDeviceVid=" + this.displayDeviceVid + ", asset=" + this.asset + ", productId=" + this.productId + ", mediaType=" + this.mediaType + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", isPrimary=" + this.isPrimary + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.deviceVid);
            dest.writeString(this.displayDeviceVid);
            dest.writeParcelable(this.asset, flags);
            dest.writeString(this.productId);
            dest.writeString(this.mediaType);
            dest.writeInt(this.launchedFromManageMedia ? 1 : 0);
            dest.writeInt(this.isPrimary ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingFragment$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;", "paringParams", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment$PairingParams;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", HawkeyePairingFragment.PAIRING_PARAMS_ARG, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull PairingParams paringParams) {
            Intrinsics.checkNotNullParameter(paringParams, "paringParams");
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyePairingFragment.PAIRING_PARAMS_ARG, paringParams);
            HawkeyePairingFragment hawkeyePairingFragment = new HawkeyePairingFragment();
            hawkeyePairingFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(hawkeyePairingFragment).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Result<? extends Unit>, Unit> {
        b(Object obj) {
            super(1, obj, m.class, "onPermissionsResult", "onPermissionsResult(Lcom/disney/wdpro/ma/support/core/result/Result;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Result<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Result<Unit> result) {
            Intrinsics.checkNotNullParameter(result, "p0");
            ((m) ((CallableReference) this).receiver).Y(result);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<m.b, Unit> {
        c(Object obj) {
            super(1, obj, HawkeyePairingFragment.class, "handleUiState", "handleUiState(Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel$UiState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(m.b bVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(bVar, "p0");
            ((HawkeyePairingFragment) ((CallableReference) this).receiver).z0(bVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((m.b) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m450invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m451invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m452invoke() {
            return androidx.fragment.app.s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class h extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            s sVarA = androidx.fragment.app.s0.a(this.$owner$delegate);
            s sVar = sVarA instanceof s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public HawkeyePairingFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.d
            public final Object invoke() {
                return HawkeyePairingFragment.E0(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e(this)));
        this.viewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(m.class), new g(lazy), new h(null, lazy), function0);
    }

    private final void A0(androidx.appcompat.app.d activity, PairingParams params) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.link.di.HawkeyeLinkingFlowSubComponentProvider");
        ((ny.b) activity).e().c().b(new qy.g(activity, getViewLifecycleOwner().getLifecycle(), params.getIsPrimary(), params.getAsset(), params.getProductId(), params.getLaunchedFromManageMedia())).a(new yu.a(this)).build().a(this);
    }

    private final void B0() {
        dv.e eVar = new dv.e(w0(), new b(x0()));
        this.permissionsRequestor = eVar;
        getLifecycle().a(eVar);
    }

    private final void C0(PairingParams params) {
        x0().getUiStateLiveData().observe(getViewLifecycleOwner(), new d(new c(this)));
        x0().T(params.getGuestId(), params.getDeviceVid(), params.getDisplayDeviceVid(), params.getAsset(), params.getProductId(), params.getMediaType(), params.getLaunchedFromManageMedia(), params.getIsPrimary());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c E0(HawkeyePairingFragment hawkeyePairingFragment) {
        return hawkeyePairingFragment.y0();
    }

    private final void initViews() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        D0(new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.c(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(521001, new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b(t0())), TuplesKt.to(Integer.valueOf(com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.VIEW_TYPE), new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())})));
        jv.e eVar = this.binding;
        if (eVar != null && (recyclerView2 = eVar.pairingRecyclerView) != null) {
            recyclerView2.setAdapter(s0());
        }
        jv.e eVar2 = this.binding;
        if (eVar2 == null || (recyclerView = eVar2.pairingRecyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private final void o0(String title, String message, String positiveButtonText, String negativeButtonText, final Function0<Unit> positiveButtonClickListener, final Function0<Unit> negativeButtonClickListener) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.setTitle(title);
        aVar.h(message);
        aVar.o(positiveButtonText, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HawkeyePairingFragment.p0(positiveButtonClickListener, dialogInterface, i);
            }
        });
        aVar.j(negativeButtonText, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HawkeyePairingFragment.q0(negativeButtonClickListener, dialogInterface, i);
            }
        });
        aVar.l(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.g
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                HawkeyePairingFragment.r0(positiveButtonClickListener, dialogInterface);
            }
        });
        aVar.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(Function0 function0, DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(Function0 function0, DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(Function0 function0, DialogInterface dialogInterface) {
        function0.invoke();
    }

    private final m x0() {
        return (m) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void z0(m.b uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof m.b.ContentError) {
            u0().showBanner(((m.b.ContentError) uiState).getBannerConfig());
            return;
        }
        if (uiState instanceof m.b.ReadyToPair) {
            v0().setVisibility(8);
            s0().submitList(((m.b.ReadyToPair) uiState).a());
            return;
        }
        if (uiState instanceof m.b.PairingInProgress) {
            s0().submitList(((m.b.PairingInProgress) uiState).a());
            return;
        }
        if (uiState instanceof m.b.PairingCompleted) {
            r activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            s0().submitList(((m.b.PairingCompleted) uiState).a());
            return;
        }
        if (uiState instanceof m.b.PairingUnsuccessful) {
            m.b.PairingUnsuccessful fVar = (m.b.PairingUnsuccessful) uiState;
            o0(fVar.getTitle(), fVar.getMessage(), fVar.getPositiveButtonText(), fVar.getNegativeButtonText(), fVar.d(), fVar.b());
            return;
        }
        if (uiState instanceof m.b.BluetoothScanningTimedOut) {
            m.b.BluetoothScanningTimedOut aVar = (m.b.BluetoothScanningTimedOut) uiState;
            o0(aVar.getTitle(), aVar.getMessage(), aVar.getPositiveButtonText(), aVar.getNegativeButtonText(), aVar.d(), aVar.b());
        } else if (!Intrinsics.areEqual(uiState, m.b.h.INSTANCE)) {
            if (!(uiState instanceof m.b.GeneralError)) {
                throw new NoWhenBranchMatchedException();
            }
            u0().showBanner(((m.b.GeneralError) uiState).getBannerConfig());
        } else {
            dv.c cVar = this.permissionsRequestor;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionsRequestor");
                cVar = null;
            }
            cVar.q();
        }
    }

    public final void D0(@NotNull com.disney.wdpro.hawkeye.ui.link.pairing.adapter.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.adapter = cVar;
    }

    public boolean onBackPressed() {
        x0().onBackPressed();
        r activity = getActivity();
        if (activity != null) {
            activity.setResult(0);
        }
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyePairingFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyePairingFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        jv.e eVarC = jv.e.c(inflater, container, false);
        this.binding = eVarC;
        ConstraintLayout constraintLayoutB = eVarC != null ? eVarC.b() : null;
        TraceMachine.exitMethod();
        return constraintLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Bundle arguments;
        PairingParams pairingParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        r rVarRequireActivity = requireActivity();
        androidx.appcompat.app.d dVar = rVarRequireActivity instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) rVarRequireActivity : null;
        if (dVar == null || (arguments = getArguments()) == null || (pairingParams = (PairingParams) arguments.getParcelable(PAIRING_PARAMS_ARG)) == null) {
            return;
        }
        A0(dVar, pairingParams);
        B0();
        C0(pairingParams);
        initViews();
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.link.pairing.adapter.c s0() {
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.c cVar = this.adapter;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory t0() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetRenderer;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetRenderer");
        return null;
    }

    @NotNull
    public final MABannerFactory u0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MAHeaderHelper v0() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final dv.e.a w0() {
        dv.e.a aVar = this.permissionsInvokerInput;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsInvokerInput");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<m> y0() {
        MAViewModelFactory<m> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
