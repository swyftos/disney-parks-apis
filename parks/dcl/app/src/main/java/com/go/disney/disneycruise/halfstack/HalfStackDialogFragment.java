package com.go.disney.disneycruise.halfstack;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$color;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.common.view.CommonLoaderView;
import com.go.disney.disneycruise.common.view.CommonMickeyLoaderView;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.di.modules.HalfStackModule;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.common.base.Preconditions;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HalfStackDialogFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u0002082\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002002\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010;\u001a\u000208H\u0002J\u0012\u0010<\u001a\u00020=2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u0002082\u0006\u0010B\u001a\u000206H\u0016J\u0010\u0010C\u001a\u0002082\b\b\u0002\u0010D\u001a\u00020EJ\u0006\u0010F\u001a\u000208J\u001a\u0010G\u001a\u0002082\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010IJ\b\u0010K\u001a\u000208H\u0016J\b\u0010L\u001a\u000208H\u0016J\b\u0010M\u001a\u000208H\u0016J\b\u0010N\u001a\u000208H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001e\u0010$\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010'\u001a\u00020(X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "<init>", "()V", "mickeyLoader", "Lcom/go/disney/disneycruise/common/view/CommonMickeyLoaderView;", "commonLoader", "Lcom/go/disney/disneycruise/common/view/CommonLoaderView;", "dclCommonsComponent", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "getDclCommonsComponent", "()Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "setDclCommonsComponent", "(Lcom/go/disney/disneycruise/di/DclCommonsComponent;)V", "bannerHelper", "Lcom/go/disney/disneycruise/util/BannerHelper;", "getBannerHelper", "()Lcom/go/disney/disneycruise/util/BannerHelper;", "setBannerHelper", "(Lcom/go/disney/disneycruise/util/BannerHelper;)V", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "getShipConnectivityLiveData", "()Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "setShipConnectivityLiveData", "(Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;)V", "adapterContent", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "getAdapterContent", "()Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "setAdapterContent", "(Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;)V", "adapterHeader", "getAdapterHeader", "setAdapterHeader", "adapterFooter", "getAdapterFooter", "setAdapterFooter", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "getListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "setListener", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;)V", "itemDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "", "onViewCreated", "view", "initRecyclerView", "onCreateDialog", "Landroid/app/Dialog;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onSaveInstanceState", "outState", "showLoader", "isMickeyLoaderVisible", "", "hideLoader", "showServiceErrorBanner", "title", "", "message", "showNetworkErrorBanner", "onErrorBannerDismiss", "onErrorBannerRetry", "initShipConnectivityLiveData", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HalfStackDialogFragment extends BottomSheetDialogFragment implements ErrorBanner.OnInteractionListener {
    public static final String ACTION_SHEET_DTO = "ACTION_SHEET_DTO";
    public static final String ACTION_SHEET_THEME = "ACTION_SHEET_THEME";
    public static final String CHECK_MINIMUM_ITEM_COUNT = "CHECK_MINIMUM_ITEM_COUNT";
    public static final String CONTENT_ADAPTER = "CONTENT_ADAPTER";
    public static final int CONTENT_ITEM_MIN_COUNT = 5;
    public static final String DELEGATE_CONTENT_MAP = "DELEGATE_CONTENT_MAP";
    public static final String DELEGATE_FOOTER_MAP = "DELEGATE_FOOTER_MAP";
    public static final String DELEGATE_HEADER_MAP = "DELEGATE_HEADER_MAP";
    public static final String FIXED_CONTENT_ENABLED = "FIXED_CONTENT_ENABLED";
    public static final String FOOTER_ADAPTER = "FOOTER_ADAPTER";
    public static final String HALF_STACK_BOTTOM_PADDING = "HALF_STACK_BOTTOM_PADDING";
    public static final String HEADER_ADAPTER = "HEADER_ADAPTER";

    @Inject
    @Named(CONTENT_ADAPTER)
    public DclBaseAdapter adapterContent;

    @Inject
    @Named(FOOTER_ADAPTER)
    public DclBaseAdapter adapterFooter;

    @Inject
    @Named(HEADER_ADAPTER)
    public DclBaseAdapter adapterHeader;

    @Inject
    public BannerHelper bannerHelper;
    private CommonLoaderView commonLoader;
    public DclCommonsComponent dclCommonsComponent;
    private HalfStackDto itemDto;
    protected HalfStackListener listener;
    private CommonMickeyLoaderView mickeyLoader;

    @Inject
    public ShipConnectivityLiveData shipConnectivityLiveData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    @JvmOverloads
    public static final HalfStackDialogFragment newInstance(HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(halfStackDto);
    }

    @JvmStatic
    @JvmOverloads
    public static final HalfStackDialogFragment newInstance(HalfStackDto halfStackDto, int i) {
        return INSTANCE.newInstance(halfStackDto, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final HalfStackDialogFragment newInstance(HalfStackDto halfStackDto, int i, boolean z) {
        return INSTANCE.newInstance(halfStackDto, i, z);
    }

    @JvmStatic
    @JvmOverloads
    public static final HalfStackDialogFragment newInstance(HalfStackDto halfStackDto, int i, boolean z, boolean z2) {
        return INSTANCE.newInstance(halfStackDto, i, z, z2);
    }

    @JvmStatic
    @JvmOverloads
    public static final HalfStackDialogFragment newInstance(HalfStackDto halfStackDto, int i, boolean z, boolean z2, Integer num) {
        return INSTANCE.newInstance(halfStackDto, i, z, z2, num);
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
    }

    public final DclCommonsComponent getDclCommonsComponent() {
        DclCommonsComponent dclCommonsComponent = this.dclCommonsComponent;
        if (dclCommonsComponent != null) {
            return dclCommonsComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dclCommonsComponent");
        return null;
    }

    public final void setDclCommonsComponent(DclCommonsComponent dclCommonsComponent) {
        Intrinsics.checkNotNullParameter(dclCommonsComponent, "<set-?>");
        this.dclCommonsComponent = dclCommonsComponent;
    }

    public final BannerHelper getBannerHelper() {
        BannerHelper bannerHelper = this.bannerHelper;
        if (bannerHelper != null) {
            return bannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    public final void setBannerHelper(BannerHelper bannerHelper) {
        Intrinsics.checkNotNullParameter(bannerHelper, "<set-?>");
        this.bannerHelper = bannerHelper;
    }

    public final ShipConnectivityLiveData getShipConnectivityLiveData() {
        ShipConnectivityLiveData shipConnectivityLiveData = this.shipConnectivityLiveData;
        if (shipConnectivityLiveData != null) {
            return shipConnectivityLiveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shipConnectivityLiveData");
        return null;
    }

    public final void setShipConnectivityLiveData(ShipConnectivityLiveData shipConnectivityLiveData) {
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "<set-?>");
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public final DclBaseAdapter getAdapterContent() {
        DclBaseAdapter dclBaseAdapter = this.adapterContent;
        if (dclBaseAdapter != null) {
            return dclBaseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterContent");
        return null;
    }

    public final void setAdapterContent(DclBaseAdapter dclBaseAdapter) {
        Intrinsics.checkNotNullParameter(dclBaseAdapter, "<set-?>");
        this.adapterContent = dclBaseAdapter;
    }

    public final DclBaseAdapter getAdapterHeader() {
        DclBaseAdapter dclBaseAdapter = this.adapterHeader;
        if (dclBaseAdapter != null) {
            return dclBaseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterHeader");
        return null;
    }

    public final void setAdapterHeader(DclBaseAdapter dclBaseAdapter) {
        Intrinsics.checkNotNullParameter(dclBaseAdapter, "<set-?>");
        this.adapterHeader = dclBaseAdapter;
    }

    public final DclBaseAdapter getAdapterFooter() {
        DclBaseAdapter dclBaseAdapter = this.adapterFooter;
        if (dclBaseAdapter != null) {
            return dclBaseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterFooter");
        return null;
    }

    public final void setAdapterFooter(DclBaseAdapter dclBaseAdapter) {
        Intrinsics.checkNotNullParameter(dclBaseAdapter, "<set-?>");
        this.adapterFooter = dclBaseAdapter;
    }

    protected final HalfStackListener getListener() {
        HalfStackListener halfStackListener = this.listener;
        if (halfStackListener != null) {
            return halfStackListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return null;
    }

    protected final void setListener(HalfStackListener halfStackListener) {
        Intrinsics.checkNotNullParameter(halfStackListener, "<set-?>");
        this.listener = halfStackListener;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_half_stack, container, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        HalfStackListener halfStackListener;
        super.onCreate(savedInstanceState);
        setStyle(0, requireArguments().getInt(ACTION_SHEET_THEME));
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        setDclCommonsComponent(((DclCommonsComponentProvider) application).getDclCommonsComponent());
        if (getParentFragment() instanceof HalfStackListener) {
            LifecycleOwner parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener");
            halfStackListener = (HalfStackListener) parentFragment;
        } else if (getActivity() instanceof HalfStackListener) {
            KeyEventDispatcher.Component activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener");
            halfStackListener = (HalfStackListener) activity2;
        } else if (this instanceof HalfStackListener) {
            halfStackListener = (HalfStackListener) this;
        } else {
            throw new IllegalAccessException("Please implement [HalfStackListener]");
        }
        setListener(halfStackListener);
        getDclCommonsComponent().plus(new HalfStackModule(getListener())).inject(this);
        initShipConnectivityLiveData();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mickeyLoader = (CommonMickeyLoaderView) view.findViewById(R$id.mickey_loader);
        this.commonLoader = (CommonLoaderView) view.findViewById(R$id.common_loader);
        CommonMickeyLoaderView commonMickeyLoaderView = this.mickeyLoader;
        if (commonMickeyLoaderView != null) {
            commonMickeyLoaderView.setTintColor(ContextCompat.getColor(view.getContext(), R$color.dark_blue));
        }
        initRecyclerView();
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RelativeLayout relativeLayout;
        Preconditions.checkState(getArguments() != null, "Arguments must be passed with actionItems", new Object[0]);
        Preconditions.checkState(requireArguments().containsKey(ACTION_SHEET_DTO), "Must pass items in arguments", new Object[0]);
        Object obj = requireArguments().get(ACTION_SHEET_DTO);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.halfstack.HalfStackDto");
        this.itemDto = (HalfStackDto) obj;
        boolean z = requireArguments().getBoolean(FIXED_CONTENT_ENABLED, false);
        boolean z2 = requireArguments().getBoolean(CHECK_MINIMUM_ITEM_COUNT, true);
        int i = requireArguments().getInt(HALF_STACK_BOTTOM_PADDING, R$dimen.margin_xxxlarge);
        View view = getView();
        if (view != null && (relativeLayout = (RelativeLayout) view.findViewById(R$id.actionSheetContainer)) != null) {
            relativeLayout.setPadding(relativeLayout.getPaddingLeft(), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getContext().getResources().getDimensionPixelSize(i));
        }
        View view2 = getView();
        HalfStackDto halfStackDto = null;
        if (view2 != null && (recyclerView3 = (RecyclerView) view2.findViewById(R$id.recyclerViewContent)) != null) {
            if (z) {
                ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.removeRule(2);
                }
                HalfStackDto halfStackDto2 = this.itemDto;
                if (halfStackDto2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemDto");
                    halfStackDto2 = null;
                }
                if (halfStackDto2.getContentItems().size() > 5 && z2) {
                    recyclerView3.getLayoutParams().height = (int) recyclerView3.getResources().getDimension(com.go.disney.disneycruise.R$dimen.half_stack_content_height);
                }
            }
            recyclerView3.setAdapter(getAdapterContent());
            recyclerView3.setLayoutManager(new LinearLayoutManager(recyclerView3.getContext()));
        }
        View view3 = getView();
        if (view3 != null && (recyclerView2 = (RecyclerView) view3.findViewById(R$id.headerRecyclerView)) != null) {
            recyclerView2.setAdapter(getAdapterHeader());
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        }
        View view4 = getView();
        if (view4 != null && (recyclerView = (RecyclerView) view4.findViewById(R$id.footerRecyclerView)) != null) {
            if (z) {
                ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.removeRule(12);
                }
                if (layoutParams4 != null) {
                    layoutParams4.addRule(3, R$id.recyclerViewContent);
                }
            }
            recyclerView.setAdapter(getAdapterFooter());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
        List<RecyclerViewType> items = getAdapterHeader().getItems();
        HalfStackDto halfStackDto3 = this.itemDto;
        if (halfStackDto3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDto");
            halfStackDto3 = null;
        }
        items.addAll(halfStackDto3.getHeaderItems());
        List<RecyclerViewType> items2 = getAdapterContent().getItems();
        HalfStackDto halfStackDto4 = this.itemDto;
        if (halfStackDto4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDto");
            halfStackDto4 = null;
        }
        items2.addAll(halfStackDto4.getContentItems());
        List<RecyclerViewType> items3 = getAdapterFooter().getItems();
        HalfStackDto halfStackDto5 = this.itemDto;
        if (halfStackDto5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDto");
        } else {
            halfStackDto = halfStackDto5;
        }
        items3.addAll(halfStackDto.getFooterItems());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.go.disney.disneycruise.halfstack.HalfStackDialogFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                HalfStackDialogFragment.onCreateDialog$lambda$5(this.f$0, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$5(HalfStackDialogFragment halfStackDialogFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(com.disney.wdpro.R$id.design_bottom_sheet);
        View viewFindViewById = bottomSheetDialog.findViewById(com.disney.wdpro.R$id.touch_outside);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setHideable(false);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(halfStackDialogFragment.getString(R$string.half_stack_touch_view_description));
        }
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        getListener().onDismissHalfStack();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getListener().onSaveInstanceStateHalfStack();
        super.onSaveInstanceState(outState);
    }

    public static /* synthetic */ void showLoader$default(HalfStackDialogFragment halfStackDialogFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoader");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        halfStackDialogFragment.showLoader(z);
    }

    public final void showLoader(boolean isMickeyLoaderVisible) {
        if (isMickeyLoaderVisible) {
            CommonMickeyLoaderView commonMickeyLoaderView = this.mickeyLoader;
            if (commonMickeyLoaderView != null) {
                commonMickeyLoaderView.setVisibility(0);
            }
            CommonMickeyLoaderView commonMickeyLoaderView2 = this.mickeyLoader;
            if (commonMickeyLoaderView2 != null) {
                commonMickeyLoaderView2.playAnimation();
                return;
            }
            return;
        }
        CommonLoaderView commonLoaderView = this.commonLoader;
        if (commonLoaderView != null) {
            commonLoaderView.setVisibility(0);
        }
    }

    public final void hideLoader() {
        CommonMickeyLoaderView commonMickeyLoaderView = this.mickeyLoader;
        if (commonMickeyLoaderView != null) {
            commonMickeyLoaderView.setVisibility(8);
        }
        CommonLoaderView commonLoaderView = this.commonLoader;
        if (commonLoaderView != null) {
            commonLoaderView.setVisibility(8);
        }
    }

    public final void showServiceErrorBanner(String title, String message) {
        BannerHelper bannerHelper = getBannerHelper();
        View view = getView();
        bannerHelper.setMView(view != null ? (CoordinatorLayout) view.findViewById(R$id.coordinatorLayoutDialog) : null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            BannerHelper bannerHelper2 = getBannerHelper();
            Boolean bool = Boolean.FALSE;
            bannerHelper2.showServiceErrorBanner(activity, message, title, bool, bool, this, Boolean.TRUE, null, null, this);
        }
    }

    public void showNetworkErrorBanner() {
        BannerHelper bannerHelper = getBannerHelper();
        View view = getView();
        bannerHelper.setMView(view != null ? (CoordinatorLayout) view.findViewById(R$id.coordinatorLayoutDialog) : null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            BannerHelper.showNetworkErrorBanner$default(getBannerHelper(), activity, R$string.banner_ship_network_error_message, R$string.banner_ship_network_error_title, null, null, null, null, null, 128, null);
        }
    }

    private final void initShipConnectivityLiveData() {
        getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.halfstack.HalfStackDialogFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HalfStackDialogFragment.initShipConnectivityLiveData$lambda$8(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initShipConnectivityLiveData$lambda$8(HalfStackDialogFragment halfStackDialogFragment, Boolean bool) {
        if (bool.booleanValue()) {
            halfStackDialogFragment.getBannerHelper().hideNetworkErrorBanner();
        } else {
            halfStackDialogFragment.showNetworkErrorBanner();
        }
    }

    /* JADX INFO: compiled from: HalfStackDialogFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0003\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment$Companion;", "", "<init>", "()V", HalfStackDialogFragment.ACTION_SHEET_DTO, "", HalfStackDialogFragment.ACTION_SHEET_THEME, HalfStackDialogFragment.FIXED_CONTENT_ENABLED, HalfStackDialogFragment.CHECK_MINIMUM_ITEM_COUNT, HalfStackDialogFragment.HALF_STACK_BOTTOM_PADDING, "CONTENT_ITEM_MIN_COUNT", "", HalfStackDialogFragment.HEADER_ADAPTER, HalfStackDialogFragment.FOOTER_ADAPTER, HalfStackDialogFragment.CONTENT_ADAPTER, HalfStackDialogFragment.DELEGATE_HEADER_MAP, HalfStackDialogFragment.DELEGATE_CONTENT_MAP, HalfStackDialogFragment.DELEGATE_FOOTER_MAP, "newInstance", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "itemDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "styleResId", "fixedContentEnabled", "", "checkMinimumItemCount", "paddingBottom", "(Lcom/go/disney/disneycruise/halfstack/HalfStackDto;IZZLjava/lang/Integer;)Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHalfStackDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfStackDialogFragment.kt\ncom/go/disney/disneycruise/halfstack/HalfStackDialogFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final HalfStackDialogFragment newInstance(HalfStackDto itemDto) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            return newInstance$default(this, itemDto, 0, false, false, null, 30, null);
        }

        @JvmStatic
        @JvmOverloads
        public final HalfStackDialogFragment newInstance(HalfStackDto itemDto, int i) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            return newInstance$default(this, itemDto, i, false, false, null, 28, null);
        }

        @JvmStatic
        @JvmOverloads
        public final HalfStackDialogFragment newInstance(HalfStackDto itemDto, int i, boolean z) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            return newInstance$default(this, itemDto, i, z, false, null, 24, null);
        }

        @JvmStatic
        @JvmOverloads
        public final HalfStackDialogFragment newInstance(HalfStackDto itemDto, int i, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            return newInstance$default(this, itemDto, i, z, z2, null, 16, null);
        }

        private Companion() {
        }

        public static /* synthetic */ HalfStackDialogFragment newInstance$default(Companion companion, HalfStackDto halfStackDto, int i, boolean z, boolean z2, Integer num, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = R$style.DefaultHalfStackDialogTheme;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i2 & 8) != 0) {
                z2 = true;
            }
            boolean z4 = z2;
            if ((i2 & 16) != 0) {
                num = null;
            }
            return companion.newInstance(halfStackDto, i3, z3, z4, num);
        }

        @JvmStatic
        @JvmOverloads
        public final HalfStackDialogFragment newInstance(HalfStackDto itemDto, int styleResId, boolean fixedContentEnabled, boolean checkMinimumItemCount, Integer paddingBottom) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            HalfStackDialogFragment halfStackDialogFragment = new HalfStackDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(HalfStackDialogFragment.ACTION_SHEET_DTO, itemDto);
            bundle.putInt(HalfStackDialogFragment.ACTION_SHEET_THEME, styleResId);
            bundle.putBoolean(HalfStackDialogFragment.FIXED_CONTENT_ENABLED, fixedContentEnabled);
            bundle.putBoolean(HalfStackDialogFragment.CHECK_MINIMUM_ITEM_COUNT, checkMinimumItemCount);
            if (paddingBottom != null) {
                bundle.putInt(HalfStackDialogFragment.HALF_STACK_BOTTOM_PADDING, paddingBottom.intValue());
            }
            halfStackDialogFragment.setArguments(bundle);
            return halfStackDialogFragment;
        }
    }
}
