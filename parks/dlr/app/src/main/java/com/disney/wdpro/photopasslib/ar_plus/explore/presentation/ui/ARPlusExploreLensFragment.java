package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBCloseCta;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBExploreScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasscommons.ext.j;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.custom.ARPlusExploreLensItemSpace;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensViewHolderViewType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.databinding.ArPlusExploreLensGenieInfoItemBinding;
import com.disney.wdpro.photopasslib.databinding.FragmentArPlusExploreLensBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u001d\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter$ARPlusExploreLensListener;", "<init>", "()V", "", "setUpHeader", "setUpAdapter", "setUpObservers", "", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem;", "uiContent", "loadUI", "(Ljava/util/List;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;", "genieBanner", "setUpGenieBanner", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/model/ARPlusExploreLensRecyclerViewItem$ARPlusExploreLensGenieInfo;)V", "", "action", "state", "sendAnalyticsExploreLenses", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", ARPlusLensActivity.LENS_ID, "onLensSelected", "(Ljava/lang/String;)V", "onNavigateToGenieLegalDisclosure", "onNavigateToLearnAboutGenie", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusExploreLensBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusExploreLensBinding;", "binding", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter;", "adapter", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensAdapter;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusExploreLensFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusExploreLensFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,174:1\n23#2,3:175\n26#2:179\n23#3:178\n*S KotlinDebug\n*F\n+ 1 ARPlusExploreLensFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment\n*L\n44#1:175,3\n44#1:179\n44#1:178\n*E\n"})
public final class ARPlusExploreLensFragment extends com.disney.wdpro.commons.f implements ARPlusExploreLensAdapter.ARPlusExploreLensListener {
    private static final int EXPLORE_LENSES_SPAN = 2;
    private static final int GENIE_INFORMATION_SPAN = 1;
    private ARPlusExploreLensAdapter adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final com.disney.wdpro.photopasscommons.ext.i binding = com.disney.wdpro.photopasscommons.ext.g.b(this, ARPlusExploreLensFragment$binding$2.INSTANCE);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.e
        public final Object invoke() {
            return ARPlusExploreLensFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ARPlusExploreLensFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusExploreLensBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment$Companion;", "", "<init>", "()V", "GENIE_INFORMATION_SPAN", "", "EXPLORE_LENSES_SPAN", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusExploreLensFragment newInstance() {
            return new ARPlusExploreLensFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensFragment$setUpObservers$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00461 extends FunctionReferenceImpl implements Function1<List<? extends ARPlusExploreLensRecyclerViewItem>, Unit> {
        C00461(Object obj) {
            super(1, obj, ARPlusExploreLensFragment.class, "loadUI", "loadUI(Ljava/util/List;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends ARPlusExploreLensRecyclerViewItem>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends ARPlusExploreLensRecyclerViewItem> list) {
            Intrinsics.checkNotNullParameter(list, "p0");
            ((ARPlusExploreLensFragment) ((CallableReference) this).receiver).loadUI(list);
        }
    }

    private final FragmentArPlusExploreLensBinding getBinding() {
        return (FragmentArPlusExploreLensBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final ARPlusExploreLensViewModel getViewModel() {
        return (ARPlusExploreLensViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadUI(List<? extends ARPlusExploreLensRecyclerViewItem> uiContent) {
        List<? extends ARPlusExploreLensRecyclerViewItem> listSubList = uiContent.subList(1, uiContent.size());
        Object objFirst = CollectionsKt.first(uiContent);
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo");
        setUpGenieBanner((ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo) objFirst);
        ARPlusExploreLensAdapter aRPlusExploreLensAdapter = this.adapter;
        if (aRPlusExploreLensAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aRPlusExploreLensAdapter = null;
        }
        aRPlusExploreLensAdapter.setExploreLensesUIContent(listSubList);
    }

    private final void sendAnalytics(CBAnalytics analytics, String state) {
        m mVarD = new m.a(analytics.getAction()).a(analytics.getData()).d();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.l(mVarD);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(state, ARPlusExploreLensFragment.class.getSimpleName(), mVarD.b());
    }

    static /* synthetic */ void sendAnalytics$default(ARPlusExploreLensFragment aRPlusExploreLensFragment, CBAnalytics cBAnalytics, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = AnalyticsTrackActions.STATE_AR_PLUS_CAMERA_EXPLORE_LENSES;
        }
        aRPlusExploreLensFragment.sendAnalytics(cBAnalytics, str);
    }

    private final void sendAnalyticsExploreLenses(String action, String state) {
        sendAnalytics(new CBAnalytics(action, MapsKt.mapOf(TuplesKt.to("link.category", "PhotoPassARplusCamera"))), state);
    }

    static /* synthetic */ void sendAnalyticsExploreLenses$default(ARPlusExploreLensFragment aRPlusExploreLensFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = AnalyticsTrackActions.STATE_AR_PLUS_CAMERA_EXPLORE_LENSES;
        }
        aRPlusExploreLensFragment.sendAnalyticsExploreLenses(str, str2);
    }

    private final void setUpAdapter() {
        this.adapter = new ARPlusExploreLensAdapter(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.J(new GridLayoutManager.d() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensFragment.setUpAdapter.1
            public int getSpanSize(int position) {
                ARPlusExploreLensAdapter aRPlusExploreLensAdapter = ARPlusExploreLensFragment.this.adapter;
                if (aRPlusExploreLensAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    aRPlusExploreLensAdapter = null;
                }
                if (aRPlusExploreLensAdapter.getItemViewType(position) == ARPlusExploreLensViewHolderViewType.GENIE_INFO_VIEW_TYPE.ordinal()) {
                    return 2;
                }
                ARPlusExploreLensViewHolderViewType.EXPLORE_LENSES_VIEW_TYPE.ordinal();
                return 1;
            }
        });
        RecyclerView recyclerView = getBinding().arPlusExploreLensesRecycler;
        ARPlusExploreLensAdapter aRPlusExploreLensAdapter = this.adapter;
        if (aRPlusExploreLensAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aRPlusExploreLensAdapter = null;
        }
        recyclerView.setAdapter(aRPlusExploreLensAdapter);
        getBinding().arPlusExploreLensesRecycler.setLayoutManager(gridLayoutManager);
        getBinding().arPlusExploreLensesRecycler.addItemDecoration(new ARPlusExploreLensItemSpace());
    }

    private final void setUpGenieBanner(ARPlusExploreLensRecyclerViewItem.ARPlusExploreLensGenieInfo genieBanner) {
        ArPlusExploreLensGenieInfoItemBinding arPlusExploreLensGenieInfoItemBinding = getBinding().arPlusExploreLensesGenieBanner;
        AppBarLayout root = arPlusExploreLensGenieInfoItemBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        r.g(root, false, 0L, 3, (Object) null);
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenie.setText(genieBanner.getDescription());
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieButton.setText(genieBanner.getPrimaryCTA());
        AppCompatButton appCompatButton = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieButton;
        Intrinsics.checkNotNullExpressionValue(appCompatButton, "arPlusExploreLensesGenieButton");
        r.e(appCompatButton, !genieBanner.getHasGenieEntitlement());
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictions.setText(genieBanner.getDisclosureText());
        ImageView imageView = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsButton;
        Intrinsics.checkNotNullExpressionValue(imageView, "arPlusExploreLensesGenieRestrictionsButton");
        j.b(imageView, genieBanner.getDisclosureIcon(), 0, 0, 6, (Object) null);
        LinearLayoutCompat linearLayoutCompat = arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsContainer;
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getBinding().getRoot().getContext().getString(R.string.button_accessibility)), Arrays.copyOf(new Object[]{genieBanner.getDisclosureText() + genieBanner.getDisclosureIconAccessibility()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        linearLayoutCompat.setContentDescription(str);
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsButton.setContentDescription(genieBanner.getDisclosureIconAccessibility());
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieRestrictionsContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onNavigateToGenieLegalDisclosure();
            }
        });
        arPlusExploreLensGenieInfoItemBinding.arPlusExploreLensesGenieButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusExploreLensFragment.setUpGenieBanner$lambda$0$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpGenieBanner$lambda$0$1(ARPlusExploreLensFragment aRPlusExploreLensFragment, View view) {
        aRPlusExploreLensFragment.getViewModel().navigateToLearnAboutGenie();
    }

    private final void setUpHeader() {
        String text;
        CBText screenTitle;
        String accessibility;
        CBText screenTitle2;
        TextView textView = getBinding().arPlusExploreLensesHeader.arPlusHeaderTitle;
        CBExploreScreenDocument exploreScreen = getViewModel().getExploreContent().getExploreScreen();
        String str = "";
        if (exploreScreen == null || (screenTitle2 = exploreScreen.getScreenTitle()) == null || (text = screenTitle2.getText()) == null) {
            text = "";
        }
        textView.setText(text);
        CBExploreScreenDocument exploreScreen2 = getViewModel().getExploreContent().getExploreScreen();
        if (exploreScreen2 != null && (screenTitle = exploreScreen2.getScreenTitle()) != null && (accessibility = screenTitle.getAccessibility()) != null) {
            str = accessibility;
        }
        textView.setContentDescription(str);
        getBinding().arPlusExploreLensesHeader.arPlusHeaderBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ARPlusExploreLensFragment.setUpHeader$lambda$1(this.a, view);
            }
        });
        r0.o0(getBinding().arPlusExploreLensesHeader.arPlusHeaderTitle, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpHeader$lambda$1(ARPlusExploreLensFragment aRPlusExploreLensFragment, View view) {
        CBCloseCta closeCTA;
        CBAnalytics analytics;
        String action;
        CBExploreScreenDocument exploreScreen = aRPlusExploreLensFragment.getViewModel().getExploreContent().getExploreScreen();
        if (exploreScreen != null && (closeCTA = exploreScreen.getCloseCTA()) != null && (analytics = closeCTA.getAnalytics()) != null && (action = analytics.getAction()) != null) {
            sendAnalyticsExploreLenses$default(aRPlusExploreLensFragment, action, null, 2, null);
        }
        aRPlusExploreLensFragment.getViewModel().navigateBack();
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getUiContent(), new C00461(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusExploreLensViewModel viewModel_delegate$lambda$0(ARPlusExploreLensFragment aRPlusExploreLensFragment) {
        androidx.fragment.app.r rVarRequireActivity = aRPlusExploreLensFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusExploreLensViewModel) v1.f(rVarRequireActivity, aRPlusExploreLensFragment.getViewModelFactory()).a(ARPlusExploreLensViewModel.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ar_plus_explore_lens, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensAdapter.ARPlusExploreLensListener
    public void onLensSelected(@NotNull String lensId) {
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        sendAnalyticsExploreLenses$default(this, "AR+_Preview_LensID_" + lensId, null, 2, null);
        getViewModel().navigateToSingleLensView(lensId);
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensAdapter.ARPlusExploreLensListener
    public void onNavigateToGenieLegalDisclosure() {
        sendAnalyticsExploreLenses$default(this, AnalyticsTrackActions.AR_PLUS_GET_GENIE_RESTRICTIONS, null, 2, null);
        getViewModel().navigateToGenieLegalDisclosure();
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensAdapter.ARPlusExploreLensListener
    public void onNavigateToLearnAboutGenie() {
        CBCta primaryCTA;
        CBAnalytics analytics;
        String action;
        CBExploreScreenDocument exploreScreen = getViewModel().getExploreContent().getExploreScreen();
        if (exploreScreen != null && (primaryCTA = exploreScreen.getPrimaryCTA()) != null && (analytics = primaryCTA.getAnalytics()) != null && (action = analytics.getAction()) != null) {
            sendAnalyticsExploreLenses$default(this, action, null, 2, null);
        }
        getViewModel().navigateToLearnAboutGenie();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        CBAnalytics screenAnalytics;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpHeader();
        setUpAdapter();
        setUpObservers();
        getViewModel().getUIContent();
        CBExploreScreenDocument exploreScreen = getViewModel().getExploreContent().getExploreScreen();
        if (exploreScreen == null || (screenAnalytics = exploreScreen.getScreenAnalytics()) == null) {
            return;
        }
        sendAnalytics$default(this, screenAnalytics, null, 2, null);
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
