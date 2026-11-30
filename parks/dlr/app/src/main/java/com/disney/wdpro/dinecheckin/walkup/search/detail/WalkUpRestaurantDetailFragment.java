package com.disney.wdpro.dinecheckin.walkup.search.detail;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.TextViewExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.WalkUpStatus;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInWalkUpRestaurantDetailFragmentBinding;
import com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.detail.model.WalkUpRestaurantDetailState;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.fnb.commons.k;
import com.google.common.base.p;
import javax.inject.Inject;
import jm.f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJU\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b%\u0010$R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00105\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment;", "Lcom/disney/wdpro/dinecheckin/walkup/BaseWalkUpFragment;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;", "restaurantDetailState", "", "onRestaurantDetailStateChanged", "(Lcom/disney/wdpro/dinecheckin/walkup/search/detail/model/WalkUpRestaurantDetailState;)V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "searchResult", "", "waitTimeValue", "waitTimeDescription", "partySizeDescription", "tooFarText", "tooFarTextAccessibility", "unavailableText", "unavailableTextAccessibility", "onInitialized", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "displayWaitTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "item", "onJoinWalkUpListSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpRestaurantDetailFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpRestaurantDetailFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailViewModel;", "viewModel", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpRestaurantDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpRestaurantDetailFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,155:1\n41#2,2:156\n29#2:158\n43#2:159\n13#2,3:160\n16#2:164\n13#3:163\n*S KotlinDebug\n*F\n+ 1 WalkUpRestaurantDetailFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment\n*L\n56#1:156,2\n56#1:158\n56#1:159\n36#1:160,3\n36#1:164\n36#1:163\n*E\n"})
public final class WalkUpRestaurantDetailFragment extends BaseWalkUpFragment {

    @NotNull
    private static final String ARG_SEARCH_RESULT = "ArgSearchResult";
    private DineCheckInWalkUpRestaurantDetailFragmentBinding binding;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.detail.b
        public final Object invoke() {
            return WalkUpRestaurantDetailFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<WalkUpRestaurantDetailViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment$Companion;", "", "<init>", "()V", "ARG_SEARCH_RESULT", "", "newInstance", "Lcom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment;", "searchResult", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalkUpRestaurantDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpRestaurantDetailFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/detail/WalkUpRestaurantDetailFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WalkUpRestaurantDetailFragment newInstance(@NotNull WalkUpSearchResultDA.Model searchResult) {
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            Bundle bundle = new Bundle();
            bundle.putParcelable(WalkUpRestaurantDetailFragment.ARG_SEARCH_RESULT, searchResult);
            WalkUpRestaurantDetailFragment walkUpRestaurantDetailFragment = new WalkUpRestaurantDetailFragment();
            walkUpRestaurantDetailFragment.setArguments(bundle);
            return walkUpRestaurantDetailFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WalkUpStatus.values().length];
            try {
                iArr[WalkUpStatus.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WalkUpStatus.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WalkUpStatus.OUT_OF_REACH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void displayWaitTime(String waitTimeValue, String waitTimeDescription, String partySizeDescription) {
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding = this.binding;
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding2 = null;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding = null;
        }
        View view = dineCheckInWalkUpRestaurantDetailFragmentBinding.viewSectionDivider;
        Intrinsics.checkNotNullExpressionValue(view, "viewSectionDivider");
        ViewExtKt.setAsVisible(view);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding3 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding3 = null;
        }
        TextView textView = dineCheckInWalkUpRestaurantDetailFragmentBinding3.waitTimeValueTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "waitTimeValueTextView");
        TextViewExtKt.setTextWithVisibility(textView, waitTimeValue);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding4 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding4 = null;
        }
        TextView textView2 = dineCheckInWalkUpRestaurantDetailFragmentBinding4.waitTimeDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "waitTimeDescriptionTextView");
        TextViewExtKt.setTextWithVisibility(textView2, waitTimeDescription);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding5 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInWalkUpRestaurantDetailFragmentBinding2 = dineCheckInWalkUpRestaurantDetailFragmentBinding5;
        }
        TextView textView3 = dineCheckInWalkUpRestaurantDetailFragmentBinding2.partySizeDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView3, "partySizeDescriptionTextView");
        TextViewExtKt.setTextWithVisibility(textView3, partySizeDescription);
    }

    private final WalkUpRestaurantDetailViewModel getViewModel() {
        return (WalkUpRestaurantDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onInitialized(final WalkUpSearchResultDA.Model searchResult, String waitTimeValue, String waitTimeDescription, String partySizeDescription, String tooFarText, String tooFarTextAccessibility, String unavailableText, String unavailableTextAccessibility) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[searchResult.getStatus().ordinal()];
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding = null;
        if (i == 1) {
            displayWaitTime(waitTimeValue, waitTimeDescription, partySizeDescription);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding2 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding2 = null;
            }
            TextView textView = dineCheckInWalkUpRestaurantDetailFragmentBinding2.walkUpListCta;
            Intrinsics.checkNotNullExpressionValue(textView, "walkUpListCta");
            ViewExtKt.setAsVisible(textView);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding3 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding3 = null;
            }
            LinearLayout linearLayout = dineCheckInWalkUpRestaurantDetailFragmentBinding3.tooFarToJoinLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "tooFarToJoinLinearLayout");
            ViewExtKt.setAsGone(linearLayout);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding4 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding4 = null;
            }
            TextView textView2 = dineCheckInWalkUpRestaurantDetailFragmentBinding4.unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "unavailableTextView");
            ViewExtKt.setAsGone(textView2);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding5 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInWalkUpRestaurantDetailFragmentBinding = dineCheckInWalkUpRestaurantDetailFragmentBinding5;
            }
            dineCheckInWalkUpRestaurantDetailFragmentBinding.walkUpListCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.walkup.search.detail.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalkUpRestaurantDetailFragment.onInitialized$lambda$0(this.a, searchResult, view);
                }
            });
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            displayWaitTime(waitTimeValue, waitTimeDescription, partySizeDescription);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding6 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding6 = null;
            }
            TextView textView3 = dineCheckInWalkUpRestaurantDetailFragmentBinding6.walkUpListCta;
            Intrinsics.checkNotNullExpressionValue(textView3, "walkUpListCta");
            ViewExtKt.setAsGone(textView3);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding7 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding7 = null;
            }
            LinearLayout linearLayout2 = dineCheckInWalkUpRestaurantDetailFragmentBinding7.tooFarToJoinLinearLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "tooFarToJoinLinearLayout");
            ViewExtKt.setAsVisible(linearLayout2);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding8 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding8 = null;
            }
            TextView textView4 = dineCheckInWalkUpRestaurantDetailFragmentBinding8.unavailableTextView;
            Intrinsics.checkNotNullExpressionValue(textView4, "unavailableTextView");
            ViewExtKt.setAsGone(textView4);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding9 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dineCheckInWalkUpRestaurantDetailFragmentBinding9 = null;
            }
            dineCheckInWalkUpRestaurantDetailFragmentBinding9.tooFarTextView.setText(tooFarText);
            DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding10 = this.binding;
            if (dineCheckInWalkUpRestaurantDetailFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                dineCheckInWalkUpRestaurantDetailFragmentBinding = dineCheckInWalkUpRestaurantDetailFragmentBinding10;
            }
            dineCheckInWalkUpRestaurantDetailFragmentBinding.tooFarTextView.setContentDescription(tooFarTextAccessibility);
            return;
        }
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding11 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding11 = null;
        }
        View view = dineCheckInWalkUpRestaurantDetailFragmentBinding11.viewSectionDivider;
        Intrinsics.checkNotNullExpressionValue(view, "viewSectionDivider");
        ViewExtKt.setAsGone(view);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding12 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding12 = null;
        }
        TextView textView5 = dineCheckInWalkUpRestaurantDetailFragmentBinding12.walkUpListCta;
        Intrinsics.checkNotNullExpressionValue(textView5, "walkUpListCta");
        ViewExtKt.setAsGone(textView5);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding13 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding13 = null;
        }
        LinearLayout linearLayout3 = dineCheckInWalkUpRestaurantDetailFragmentBinding13.tooFarToJoinLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "tooFarToJoinLinearLayout");
        ViewExtKt.setAsGone(linearLayout3);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding14 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding14 = null;
        }
        TextView textView6 = dineCheckInWalkUpRestaurantDetailFragmentBinding14.waitTimeValueTextView;
        Intrinsics.checkNotNullExpressionValue(textView6, "waitTimeValueTextView");
        ViewExtKt.setAsGone(textView6);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding15 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding15 = null;
        }
        TextView textView7 = dineCheckInWalkUpRestaurantDetailFragmentBinding15.waitTimeDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView7, "waitTimeDescriptionTextView");
        ViewExtKt.setAsGone(textView7);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding16 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding16 = null;
        }
        TextView textView8 = dineCheckInWalkUpRestaurantDetailFragmentBinding16.partySizeDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(textView8, "partySizeDescriptionTextView");
        ViewExtKt.setAsGone(textView8);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding17 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding17 = null;
        }
        TextView textView9 = dineCheckInWalkUpRestaurantDetailFragmentBinding17.unavailableTextView;
        Intrinsics.checkNotNullExpressionValue(textView9, "unavailableTextView");
        ViewExtKt.setAsVisible(textView9);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding18 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBinding18 = null;
        }
        dineCheckInWalkUpRestaurantDetailFragmentBinding18.unavailableTextView.setText(unavailableText);
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBinding19 = this.binding;
        if (dineCheckInWalkUpRestaurantDetailFragmentBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInWalkUpRestaurantDetailFragmentBinding = dineCheckInWalkUpRestaurantDetailFragmentBinding19;
        }
        dineCheckInWalkUpRestaurantDetailFragmentBinding.unavailableTextView.setContentDescription(unavailableTextAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitialized$lambda$0(WalkUpRestaurantDetailFragment walkUpRestaurantDetailFragment, WalkUpSearchResultDA.Model model, View view) {
        walkUpRestaurantDetailFragment.getViewModel().onJoinWalkUpListClicked(model);
    }

    private final void onJoinWalkUpListSelected(WalkUpSearchResultDA.Model item) {
        p partySize;
        c navigator = getNavigator();
        if (navigator != null) {
            WalkUpListActivity.Companion companion = WalkUpListActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            String id = item.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            navigator.o(WalkUpListActivity.Companion.newNavigationEntry$default(companion, activityH, id, (waitTimeStatus == null || (partySize = waitTimeStatus.getPartySize()) == null) ? null : (Integer) partySize.c(), null, null, WalkUpListActivity.WaitTimeEntryPoint.RESTAURANT_DETAIL, 24, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onRestaurantDetailStateChanged(WalkUpRestaurantDetailState restaurantDetailState) throws NoWhenBranchMatchedException {
        if (restaurantDetailState instanceof WalkUpRestaurantDetailState.Initialized) {
            WalkUpRestaurantDetailState.Initialized initialized = (WalkUpRestaurantDetailState.Initialized) restaurantDetailState;
            onInitialized(initialized.getItem(), initialized.getWaitTimeValue(), initialized.getWaitTimeDescription(), initialized.getPartySizeDescription(), initialized.getTooFarText(), initialized.getTooFarTextAccessibility(), initialized.getUnavailableText(), initialized.getUnavailableTextAccessibility());
        } else if (restaurantDetailState instanceof WalkUpRestaurantDetailState.JoinWalkUpListSelected) {
            onJoinWalkUpListSelected(((WalkUpRestaurantDetailState.JoinWalkUpListSelected) restaurantDetailState).getItem());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpRestaurantDetailViewModel viewModel_delegate$lambda$0(WalkUpRestaurantDetailFragment walkUpRestaurantDetailFragment) {
        return (WalkUpRestaurantDetailViewModel) v1.d(walkUpRestaurantDetailFragment, walkUpRestaurantDetailFragment.getViewModelFactory()).a(WalkUpRestaurantDetailViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final k<WalkUpRestaurantDetailViewModel> getViewModelFactory() {
        k<WalkUpRestaurantDetailViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        m0<WalkUpRestaurantDetailState> stateLiveData = getViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.detail.WalkUpRestaurantDetailFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onRestaurantDetailStateChanged((WalkUpRestaurantDetailState) t);
            }
        });
        WalkUpRestaurantDetailViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        viewModel.startFlow(arguments != null ? (WalkUpSearchResultDA.Model) arguments.getParcelable(ARG_SEARCH_RESULT) : null);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getViewModel());
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInWalkUpRestaurantDetailFragmentBinding dineCheckInWalkUpRestaurantDetailFragmentBindingInflate = DineCheckInWalkUpRestaurantDetailFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInWalkUpRestaurantDetailFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInWalkUpRestaurantDetailFragmentBindingInflate;
        if (dineCheckInWalkUpRestaurantDetailFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpRestaurantDetailFragmentBindingInflate = null;
        }
        LinearLayout root = dineCheckInWalkUpRestaurantDetailFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void setViewModelFactory(@NotNull k<WalkUpRestaurantDetailViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
