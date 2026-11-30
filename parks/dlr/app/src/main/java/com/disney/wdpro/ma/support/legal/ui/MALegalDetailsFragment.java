package com.disney.wdpro.ma.support.legal.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.legal.databinding.FragmentMaLegalDetailsBinding;
import com.disney.wdpro.ma.support.legal.ui.adapter.MALegalDetailsAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00105\u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsFragment;", "Ldagger/android/support/c;", "<init>", "()V", "", "initRecyclerView", "initViewModel", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;", "state", "handleStateChanges", "(Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel$LegalDetailsState;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lkotlin/Function0;", "task", "handleError", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$ma_legal_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_legal_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper$ma_legal_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper$ma_legal_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/support/legal/databinding/FragmentMaLegalDetailsBinding;", "_binding", "Lcom/disney/wdpro/ma/support/legal/databinding/FragmentMaLegalDetailsBinding;", "Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsAdapter;", "legalDetailsAdapter$delegate", "Lkotlin/Lazy;", "getLegalDetailsAdapter", "()Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsAdapter;", "legalDetailsAdapter", "viewModel$delegate", "getViewModel", "()Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsViewModel;", "viewModel", "getBinding", "()Lcom/disney/wdpro/ma/support/legal/databinding/FragmentMaLegalDetailsBinding;", "binding", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMALegalDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALegalDetailsFragment.kt\ncom/disney/wdpro/ma/support/legal/ui/MALegalDetailsFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,87:1\n10#2,3:88\n13#2:92\n10#3:91\n*S KotlinDebug\n*F\n+ 1 MALegalDetailsFragment.kt\ncom/disney/wdpro/ma/support/legal/ui/MALegalDetailsFragment\n*L\n42#1:88,3\n42#1:92\n42#1:91\n*E\n"})
public abstract class MALegalDetailsFragment extends dagger.android.support.c {

    @Nullable
    private FragmentMaLegalDetailsBinding _binding;
    public MAHeaderHelper headerHelper;

    /* JADX INFO: renamed from: legalDetailsAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalDetailsAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.support.legal.ui.a
        public final Object invoke() {
            return MALegalDetailsFragment.legalDetailsAdapter_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.support.legal.ui.b
        public final Object invoke() {
            return MALegalDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MALegalDetailsViewModel> viewModelFactory;

    private final FragmentMaLegalDetailsBinding getBinding() {
        FragmentMaLegalDetailsBinding fragmentMaLegalDetailsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentMaLegalDetailsBinding);
        return fragmentMaLegalDetailsBinding;
    }

    private final MALegalDetailsAdapter getLegalDetailsAdapter() {
        return (MALegalDetailsAdapter) this.legalDetailsAdapter.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChanges(MALegalDetailsViewModel.LegalDetailsState state) throws NoWhenBranchMatchedException {
        if (!(state instanceof MALegalDetailsViewModel.LegalDetailsState.ContentRetrieved)) {
            if (!(state instanceof MALegalDetailsViewModel.LegalDetailsState.LegalError)) {
                throw new NoWhenBranchMatchedException();
            }
            handleError(new Function0() { // from class: com.disney.wdpro.ma.support.legal.ui.c
                public final Object invoke() {
                    return MALegalDetailsFragment.handleStateChanges$lambda$1(this.a);
                }
            });
        } else {
            MALegalDetailsViewModel.LegalDetailsState.ContentRetrieved contentRetrieved = (MALegalDetailsViewModel.LegalDetailsState.ContentRetrieved) state;
            String screenTitle = contentRetrieved.getScreenTitle();
            if (screenTitle != null) {
                getHeaderHelper$ma_legal_release().setTitle(screenTitle);
            }
            getLegalDetailsAdapter().submitList(contentRetrieved.getModelsList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStateChanges$lambda$1(MALegalDetailsFragment mALegalDetailsFragment) {
        r activity = mALegalDetailsFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void initRecyclerView() {
        getBinding().legalItemsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().legalItemsRecyclerView.setAdapter(getLegalDetailsAdapter());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initViewModel() throws NoWhenBranchMatchedException {
        androidx.appcompat.app.d dVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(dVarRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        setHeaderHelper$ma_legal_release(new MASnowballHeaderHelper(dVarRequireActivity));
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new MALegalDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.support.legal.ui.d
            public final Object invoke(Object obj) {
                return MALegalDetailsFragment.initViewModel$lambda$0(this.a, (MALegalDetailsViewModel.LegalDetailsState) obj);
            }
        }));
        getViewModel().initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$0(MALegalDetailsFragment mALegalDetailsFragment, MALegalDetailsViewModel.LegalDetailsState legalDetailsState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(legalDetailsState);
        mALegalDetailsFragment.handleStateChanges(legalDetailsState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MALegalDetailsAdapter legalDetailsAdapter_delegate$lambda$0() {
        return new MALegalDetailsAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickySectionTitleDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null))}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MALegalDetailsViewModel viewModel_delegate$lambda$0(MALegalDetailsFragment mALegalDetailsFragment) {
        return (MALegalDetailsViewModel) v1.d(mALegalDetailsFragment, mALegalDetailsFragment.getViewModelFactory$ma_legal_release()).a(MALegalDetailsViewModel.class);
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper$ma_legal_release() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    protected final MALegalDetailsViewModel getViewModel() {
        return (MALegalDetailsViewModel) this.viewModel.getValue();
    }

    @NotNull
    public final MAViewModelFactory<MALegalDetailsViewModel> getViewModelFactory$ma_legal_release() {
        MAViewModelFactory<MALegalDetailsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public abstract void handleError(@NotNull Function0<Unit> task);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        initViewModel();
        initRecyclerView();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentMaLegalDetailsBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public final void setHeaderHelper$ma_legal_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$ma_legal_release(@NotNull MAViewModelFactory<MALegalDetailsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
