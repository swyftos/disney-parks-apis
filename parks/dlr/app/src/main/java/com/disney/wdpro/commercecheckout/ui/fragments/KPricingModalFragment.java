package com.disney.wdpro.commercecheckout.ui.fragments;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.commercecheckout.ui.model.KPricingModalListItem;
import com.disney.wdpro.commercecheckout.ui.model.TextItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.KPricingModalInfo;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ModalAgeGroup;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.KPricingModalPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView;
import com.disney.wdpro.commercecheckout.ui.views.KPricingModalAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 X2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001XB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J-\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u0005J\u0011\u0010!\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0019\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b,\u0010&J#\u0010\u0010\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u00152\b\u0010.\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0010\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0019\u00104\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u0010\u0005J\u0019\u00109\u001a\u0004\u0018\u00010\u00152\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u0010\u0017J\u000f\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b<\u0010\u0017J\u0017\u0010>\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u000107¢\u0006\u0004\b>\u0010:J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u0015H\u0016¢\u0006\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR*\u0010U\u001a\u0016\u0012\u0004\u0012\u00020S\u0018\u00010Rj\n\u0012\u0004\u0012\u00020S\u0018\u0001`T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010W¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/fragments/KPricingModalFragment;", "Lcom/disney/wdpro/commercecheckout/ui/fragments/CommerceFragment;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/KPricingModalView;", "Lcom/disney/wdpro/commercecheckout/ui/handlers/CustomBackPressHandler;", "<init>", "()V", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "getNavigationHandler", "(Landroidx/fragment/app/r;)Lcom/disney/wdpro/commercecheckout/ui/CheckoutNavigationHandler;", "Landroid/view/View;", "rootView", "", "initRecyclerView", "(Landroid/view/View;)V", "initButtonLayout", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "getAnalyticsLinkCategory", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "getScreenTitle", "onPause", "Lcom/disney/wdpro/commercecheckout/ui/model/TextItem;", "pricingModalDescriptionItem", "addPricingModalDescription", "(Lcom/disney/wdpro/commercecheckout/ui/model/TextItem;)V", "Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;", "pricingModalItemList", "addPricingModalListItem", "(Lcom/disney/wdpro/commercecheckout/ui/model/KPricingModalListItem;)V", "pricingModalInformationItem", "addPricingModalInformation", "acceptNewPriceText", "removeItemsText", "(Ljava/lang/String;Ljava/lang/String;)V", "showLoader", "hideLoader", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "validationCreateOrderModel", "handleAcceptNewPrice", "(Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;)V", "handleRemoveItems", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ModalAgeGroup;", "modalAgeGroup", "getAgeGroupText", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/model/ModalAgeGroup;)Ljava/lang/String;", "getLinkCategory", "getAnalyticsPageDetailName", "ageGroup", "provideAgeGroupText", "", "customBackHandling", "()Z", "message", "showToast", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/KPricingModalPresenter;", "presenter", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/KPricingModalPresenter;", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingModalAdapter;", "adapter", "Lcom/disney/wdpro/commercecheckout/ui/views/KPricingModalAdapter;", "Landroid/widget/TextView;", "acceptNewPriceButton", "Landroid/widget/TextView;", "removeItemsButton", "Landroid/widget/LinearLayout;", "buttonLayout", "Landroid/widget/LinearLayout;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Lkotlin/collections/ArrayList;", "pricingModalInfo", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKPricingModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPricingModalFragment.kt\ncom/disney/wdpro/commercecheckout/ui/fragments/KPricingModalFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
public final class KPricingModalFragment extends CommerceFragment implements KPricingModalView, CustomBackPressHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PRICING_MODAL_INFO = "PRICING_MODAL_INFO";

    @NotNull
    public static final String VALIDATION_CREATE_ORDER_MODEL = "VALIDATION_CREATE_ORDER_MODEL";

    @Nullable
    private TextView acceptNewPriceButton;

    @Nullable
    private KPricingModalAdapter adapter;

    @Nullable
    private LinearLayout buttonLayout;

    @Inject
    @JvmField
    @Nullable
    public KPricingModalPresenter presenter;

    @Nullable
    private ArrayList<KPricingModalInfo> pricingModalInfo;

    @Nullable
    private TextView removeItemsButton;

    @Nullable
    private CreateOrderModel validationCreateOrderModel;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0007\u001a\u00020\b2\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/fragments/KPricingModalFragment$Companion;", "", "<init>", "()V", KPricingModalFragment.PRICING_MODAL_INFO, "", KPricingModalFragment.VALIDATION_CREATE_ORDER_MODEL, "newInstance", "Lcom/disney/wdpro/commercecheckout/ui/fragments/KPricingModalFragment;", "pricingModalInfoList", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/KPricingModalInfo;", "Lkotlin/collections/ArrayList;", "validationCreateOrderModel", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KPricingModalFragment newInstance(@Nullable ArrayList<KPricingModalInfo> pricingModalInfoList, @Nullable CreateOrderModel validationCreateOrderModel) {
            KPricingModalFragment kPricingModalFragment = new KPricingModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(KPricingModalFragment.PRICING_MODAL_INFO, pricingModalInfoList);
            bundle.putSerializable(KPricingModalFragment.VALIDATION_CREATE_ORDER_MODEL, validationCreateOrderModel);
            kPricingModalFragment.setArguments(bundle);
            return kPricingModalFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModalAgeGroup.values().length];
            try {
                iArr[ModalAgeGroup.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModalAgeGroup.ADULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final CheckoutNavigationHandler getNavigationHandler(r activity) {
        if (activity instanceof CheckoutNavigationHandler) {
            return (CheckoutNavigationHandler) activity;
        }
        throw new ClassCastException("The activity must implement " + CheckoutNavigationHandler.class.getSimpleName());
    }

    private final void initButtonLayout(View rootView) {
        this.buttonLayout = (LinearLayout) rootView.findViewById(R.id.button_layout);
        this.acceptNewPriceButton = (TextView) rootView.findViewById(R.id.btn_checkout);
        this.removeItemsButton = (TextView) rootView.findViewById(R.id.btn_make_more_changes);
        TextView textView = this.acceptNewPriceButton;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KPricingModalFragment.initButtonLayout$lambda$0(this.a, view);
                }
            });
        }
        TextView textView2 = this.removeItemsButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.j
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoWhenBranchMatchedException {
                    KPricingModalFragment.initButtonLayout$lambda$1(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonLayout$lambda$0(KPricingModalFragment kPricingModalFragment, View view) {
        KPricingModalPresenter kPricingModalPresenter = kPricingModalFragment.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.onAcceptNewPriceButtonSelected(kPricingModalFragment.validationCreateOrderModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initButtonLayout$lambda$1(KPricingModalFragment kPricingModalFragment, View view) throws NoWhenBranchMatchedException {
        KPricingModalPresenter kPricingModalPresenter = kPricingModalFragment.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.onRemoveItemsButtonSelected();
        }
    }

    private final void initRecyclerView(View rootView) {
        this.adapter = new KPricingModalAdapter();
        RecyclerView recyclerViewFindViewById = rootView.findViewById(R.id.pricing_modal_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerViewFindViewById.addItemDecoration(new MarginDecorator(context, i, R.dimen.margin_normal, i, i, R.dimen.zero_dimen));
    }

    @JvmStatic
    @NotNull
    public static final KPricingModalFragment newInstance(@Nullable ArrayList<KPricingModalInfo> arrayList, @Nullable CreateOrderModel createOrderModel) {
        return INSTANCE.newInstance(arrayList, createOrderModel);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void addPricingModalDescription(@Nullable TextItem pricingModalDescriptionItem) {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalDescription(pricingModalDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void addPricingModalInformation(@Nullable TextItem pricingModalInformationItem) {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalInformation(pricingModalInformationItem);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void addPricingModalListItem(@NotNull KPricingModalListItem pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalItemList(pricingModalItemList);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler
    public boolean customBackHandling() {
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter == null) {
            return true;
        }
        kPricingModalPresenter.showBackButtonMessage();
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    @Nullable
    public String getAgeGroupText(@NotNull ModalAgeGroup modalAgeGroup) {
        Intrinsics.checkNotNullParameter(modalAgeGroup, "modalAgeGroup");
        return provideAgeGroupText(modalAgeGroup);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    @NotNull
    public String getAnalyticsLinkCategory() {
        return "";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    @NotNull
    public String getAnalyticsPageDetailName() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.commons.f
    @Nullable
    public String getAnalyticsPageName() {
        return "";
    }

    @NotNull
    public final String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    @Nullable
    public String getScreenTitle() {
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            return kPricingModalPresenter.getScreenTitle();
        }
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void handleAcceptNewPrice(@Nullable CreateOrderModel validationCreateOrderModel) {
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.handleAcceptNewPrice(validationCreateOrderModel);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void handleRemoveItems() {
        FragmentManager supportFragmentManager;
        r activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.J1(TicketCommerceConstants.CHANGES_REJECTED_IN_MODAL, new Bundle());
        }
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.handleRemoveItems();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void hideLoader() {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.hideLoader();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        KPricingModalPresenter kPricingModalPresenter;
        super.onActivityCreated(savedInstanceState);
        KPricingModalPresenter kPricingModalPresenter2 = this.presenter;
        if (kPricingModalPresenter2 != null) {
            kPricingModalPresenter2.attachView(this);
        }
        ArrayList<KPricingModalInfo> arrayList = this.pricingModalInfo;
        if (arrayList != null && (kPricingModalPresenter = this.presenter) != null) {
            r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            kPricingModalPresenter.init(arrayList, getNavigationHandler(rVarRequireActivity));
        }
        setScreenTitle();
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            this.pricingModalInfo = arguments != null ? arguments.getParcelableArrayList(PRICING_MODAL_INFO, KPricingModalInfo.class) : null;
            Bundle arguments2 = getArguments();
            this.validationCreateOrderModel = arguments2 != null ? (CreateOrderModel) arguments2.getSerializable(VALIDATION_CREATE_ORDER_MODEL, CreateOrderModel.class) : null;
            return;
        }
        Bundle arguments3 = getArguments();
        this.pricingModalInfo = arguments3 != null ? arguments3.getParcelableArrayList(PRICING_MODAL_INFO) : null;
        Bundle arguments4 = getArguments();
        this.validationCreateOrderModel = arguments4 != null ? arguments4.getSerializable(VALIDATION_CREATE_ORDER_MODEL) : null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_pricing_modal, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initRecyclerView(viewInflate);
        initButtonLayout(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.detachView();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.attachView(this);
        }
    }

    @NotNull
    public final String provideAgeGroupText(@Nullable ModalAgeGroup ageGroup) {
        int i = ageGroup == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ageGroup.ordinal()];
        if (i != 1) {
            return i != 2 ? this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ADULT_LABEL) : this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ADULT_LABEL);
        }
        return this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CHILD_LABEL);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void showLoader() {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.showLoader();
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void showToast(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Toast.makeText(getContext(), message, 0).show();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.KPricingModalView
    public void initButtonLayout(@Nullable String acceptNewPriceText, @Nullable String removeItemsText) {
        TextView textView = this.acceptNewPriceButton;
        if (textView != null) {
            textView.setText(acceptNewPriceText);
        }
        TextView textView2 = this.removeItemsButton;
        if (textView2 != null) {
            textView2.setText(removeItemsText);
        }
        TextView textView3 = this.acceptNewPriceButton;
        if (textView3 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(R.string.pcm_selected_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{acceptNewPriceText}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setContentDescription(str);
        }
        TextView textView4 = this.removeItemsButton;
        if (textView4 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(R.string.pcm_selected_button);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{removeItemsText}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setContentDescription(str2);
        }
    }
}
