package com.disney.commerce.hkdlcommercelib.features.dpa.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.navigation.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;
import com.disney.commerce.hkdlcommercelib.features.custom.detail.CustomDetailSectionAdapter;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSection;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.components.NavbarType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragment;", "Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragmentArgs;", "args", C4Constants.LogDomain.DEFAULT, "isTNC$delegate", "Lkotlin/Lazy;", "isTNC", "()Z", "Lcom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionAdapter;", "adapter$delegate", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionAdapter;", "adapter", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDPASectionDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DPASectionDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n42#2,3:65\n3919#3:68\n4434#3,2:69\n*S KotlinDebug\n*F\n+ 1 DPASectionDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/dpa/detail/DPASectionDetailFragment\n*L\n19#1:65,3\n48#1:68\n48#1:69,2\n*E\n"})
public final class DPASectionDetailFragment extends BaseRecyclerViewFragment {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(DPASectionDetailFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.dpa.detail.DPASectionDetailFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m170invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: isTNC$delegate, reason: from kotlin metadata */
    private final Lazy isTNC = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.dpa.detail.c
        public final Object invoke() {
            return Boolean.valueOf(DPASectionDetailFragment.isTNC_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.dpa.detail.d
        public final Object invoke() {
            return DPASectionDetailFragment.adapter_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomDetailSectionAdapter adapter_delegate$lambda$0() {
        com.disney.wdpro.commons.d dVar = null;
        return new CustomDetailSectionAdapter(true, dVar, 2, dVar);
    }

    private final DPASectionDetailFragmentArgs getArgs() {
        return (DPASectionDetailFragmentArgs) this.args.getValue();
    }

    private final boolean isTNC() {
        return ((Boolean) this.isTNC.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTNC_delegate$lambda$0(DPASectionDetailFragment dPASectionDetailFragment) {
        return dPASectionDetailFragment.getArgs().getAnchor().isTNC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(final DPASectionDetailFragment dPASectionDetailFragment, ImageButton imageButton) {
        Intrinsics.checkNotNullParameter(imageButton, "$this$setLeftImageButton");
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.dpa.detail.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DPASectionDetailFragment.onViewCreated$lambda$0$0$0(this.a, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0$0(DPASectionDetailFragment dPASectionDetailFragment, View view) {
        dPASectionDetailFragment.requireActivity().onBackPressed();
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    /* JADX WARN: Type inference failed for: r7v11, types: [android.view.View, com.disney.hkdlcore.views.components.HKDLToolbar] */
    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Context context;
        String str;
        List listListOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ImageButton imageButton = getBinding().toolBar.getBinding().toolbarIconLeft;
        Intrinsics.checkNotNullExpressionValue(imageButton, "toolbarIconLeft");
        ViewXKt.setContentDesc$default(imageButton, AutomationID.DPA_BUTTON_NAVIGATION_BAR_BACK, null, 2, null);
        TextView textView = getBinding().toolBar.getBinding().toolbarTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "toolbarTitle");
        ViewXKt.setContentDesc$default(textView, AutomationID.DPA_LABEL_NAVIGATION_BAR_TITLE, null, 2, null);
        ?? hKDLToolbar = getHKDLToolbar();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (isTNC()) {
            context = hKDLToolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            str = "dpa_detail_page_tnc";
        } else {
            context = hKDLToolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            str = "product_detail.product_description.title.text";
        }
        hKDLToolbar.setNavbarType(new NavbarType.Back(ViewKt.localize(contextRequireContext, ViewKt.localize(context, str)), false, null, 6, null));
        hKDLToolbar.setLeftImageButton(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.dpa.detail.a
            public final Object invoke(Object obj) {
                return DPASectionDetailFragment.onViewCreated$lambda$0$0(this.a, (ImageButton) obj);
            }
        });
        if (isTNC()) {
            listListOf = CollectionsKt.listOf(getArgs().getAnchor());
        } else {
            DPADetailSection[] sections = getArgs().getSections();
            Intrinsics.checkNotNullExpressionValue(sections, "getSections(...)");
            ArrayList arrayList = new ArrayList();
            for (DPADetailSection dPADetailSection : sections) {
                if (dPADetailSection.getShouldShowInSectionDetail()) {
                    arrayList.add(dPADetailSection);
                }
            }
            listListOf = arrayList;
        }
        getAdapter().submit(listListOf);
        int iIndexOf = isTNC() ? -1 : listListOf.indexOf(getArgs().getAnchor());
        if (iIndexOf != -1) {
            LinearLayoutManager layoutManager = getBinding().recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            layoutManager.scrollToPositionWithOffset(iIndexOf, -(getBinding().recyclerView.getPaddingTop() + getResources().getDimensionPixelSize(R.dimen.margin_normal)));
        }
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment
    public CustomDetailSectionAdapter getAdapter() {
        return (CustomDetailSectionAdapter) this.adapter.getValue();
    }
}
