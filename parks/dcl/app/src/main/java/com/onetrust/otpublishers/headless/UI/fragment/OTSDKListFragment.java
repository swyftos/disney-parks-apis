package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.UI.DataModels.SDKItem;
import com.onetrust.otpublishers.headless.UI.DataModels.SDKListData;
import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.UI.adapter.OTSDKAdapter;
import com.onetrust.otpublishers.headless.UI.viewmodel.OTSDKListViewModel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010 J\u001b\u0010,\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001dH\u0002¢\u0006\u0004\b/\u0010 J\u0017\u00100\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b0\u0010&J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00102\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b2\u0010&J\u0017\u00103\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u0010&J\u0017\u00104\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b4\u0010&J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u001d\u00109\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0003J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020<H\u0003¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0003R\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010f¨\u0006i"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "outState", "onSaveInstanceState", "", "isChecked", "allowAllOnClick", "(Z)V", "closeSearchView", "closeViews", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "configureAllowAllToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllToggleColor", "(ZLcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;)V", "configureAllowAllVisibility", "isVisible", "isEmptySelected", "configureFilterButton", "(Ljava/lang/Boolean;)V", "isOn", "configureFilterButtonColor", "configureHeaderElements", "configureSearchBar", "configureSearchbarColors", "configureUIElements", "initializeAdapter", "initializeClickListeners", "", "", "currentSelectedCategories", "initializeOtSdkListFilterFragment", "(Ljava/util/List;)V", "initializeRecyclerview", "", "themeMode", "initializeViewModel", "(I)Z", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setSdkClickListener", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;)V", "setSearchQuery", "showOTSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "_binding", "Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "getBinding", "()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtSdkListBinding;", "binding", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "otSdkListFilterFragment", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSdkListFilterFragment;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkAdapter", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "sdkListener", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKListItemAdapter$OTSdkListener;", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "uiUtils", "Lcom/onetrust/otpublishers/headless/UI/Helper/UIUtils;", "Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "viewModel", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OTSDKListFragment extends BottomSheetDialogFragment {
    public static final a j = new a();
    public com.onetrust.otpublishers.headless.databinding.b a;
    public final Lazy b;
    public OTPublishersHeadlessSDK c;
    public OTConfiguration d;
    public final com.onetrust.otpublishers.headless.UI.Helper.f e;
    public com.onetrust.otpublishers.headless.UI.adapter.h f;
    public OTSDKAdapter g;
    public BottomSheetDialog h;
    public k i;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$a */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$Companion;", "", "()V", "LOG_TAG", "", "newInstance", "Lcom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment;", "fragmentTag", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class a {
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$b */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment$configureSearchBar$1$1", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", "", "newText", "", "onQueryTextSubmit", "query", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class b implements SearchView.OnQueryTextListener {
        public b() {
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String newText) {
            Intrinsics.checkNotNullParameter(newText, "newText");
            if (newText.length() == 0) {
                OTSDKListFragment.this.c().a("");
                return false;
            }
            OTSDKListFragment.this.c().a(newText);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            OTSDKListFragment.this.c().a(query);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$c */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class c extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public Fragment invoke() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$d */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class d extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$e */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class e extends Lambda implements Function0<ViewModelStore> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m2568viewModels$lambda1(this.a).getStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$f */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
    public static final class f extends Lambda implements Function0<CreationExtras> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public CreationExtras invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM2568viewModels$lambda1 = FragmentViewModelLazyKt.m2568viewModels$lambda1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM2568viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM2568viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h$g */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ViewModelProvider.Factory invoke() {
            Application application = OTSDKListFragment.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "requireActivity().application");
            return new OTSDKListViewModel.a(application);
        }
    }

    public OTSDKListFragment() {
        g gVar = new g();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new d(new c(this)));
        this.b = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(OTSDKListViewModel.class), new e(lazy), new f(null, lazy), gVar);
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.f();
    }

    public static final void a(final OTSDKListFragment this$0, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        this$0.h = (BottomSheetDialog) dialogInterface;
        this$0.e.a(this$0.getActivity(), this$0.h);
        BottomSheetDialog bottomSheetDialog2 = this$0.h;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog3 = this$0.h;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setCanceledOnTouchOutside(false);
        }
        if (this$0.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (bottomSheetDialog = this$0.h) != null) {
            bottomSheetDialog.setTitle(this$0.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        BottomSheetDialog bottomSheetDialog4 = this$0.h;
        if (bottomSheetDialog4 != null) {
            bottomSheetDialog4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda11
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return OTSDKListFragment.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void a(OTSDKListFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a();
    }

    public static final void a(OTSDKListFragment this$0, SDKListData sdkListData, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sdkListData, "$sdkListData");
        this$0.a(z, sdkListData);
    }

    public static final void a(OTSDKListFragment this$0, List it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.a((List<String>) it);
    }

    public static final boolean a(OTSDKListFragment this$0, DialogInterface dialogInterface, int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 4 || event.getAction() != 1) {
            return false;
        }
        this$0.a();
        return true;
    }

    public static final void b(OTSDKListFragment this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OTSDKAdapter oTSDKAdapter = this$0.g;
        if (oTSDKAdapter != null) {
            oTSDKAdapter.submitList(list);
        }
    }

    public final void a() {
        dismiss();
        c().a();
        OTSDKListViewModel oTSDKListViewModelC = c();
        for (String str : oTSDKListViewModelC.m.keySet()) {
            JSONArray it = oTSDKListViewModelC.j.b(str);
            Intrinsics.checkNotNullExpressionValue(it, "it");
            int length = it.length();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                String string = it.get(i3).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelC.b;
                if (oTPublishersHeadlessSDK == null || oTPublishersHeadlessSDK.getConsentStatusForSDKId(string) != 0) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = oTSDKListViewModelC.b;
                    if (oTPublishersHeadlessSDK2 != null && 1 == oTPublishersHeadlessSDK2.getConsentStatusForSDKId(string) && (i2 = i2 + 1) == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = oTSDKListViewModelC.b;
                        if (oTPublishersHeadlessSDK3 != null) {
                            oTPublishersHeadlessSDK3.updatePurposeConsent(str, true, true);
                        }
                        i2 = 0;
                    }
                } else {
                    i++;
                    if (i == it.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = oTSDKListViewModelC.b;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, false, true);
                        }
                        i = 0;
                    }
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.adapter.h hVar = this.f;
        if (hVar != null) {
            hVar.a();
        }
    }

    public final void b(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        ImageView imageView = bVar.b.c;
        if (c().q.getValue() == null) {
            return;
        }
        String str = z ? ((SDKListData) com.onetrust.otpublishers.headless.Internal.Helper.u.a(c().q)).filterOnColor : ((SDKListData) com.onetrust.otpublishers.headless.Internal.Helper.u.a(c().q)).filterOffColor;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        com.onetrust.otpublishers.headless.Internal.Helper.u.a(imageView, str);
    }

    public final OTSDKListViewModel c() {
        return (OTSDKListViewModel) this.b.getValue();
    }

    public final void d() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        final com.onetrust.otpublishers.headless.databinding.f fVar = bVar.b;
        fVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTSDKListFragment.a(this.f$0, view);
            }
        });
        fVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTSDKListFragment.b(this.f$0, view);
            }
        });
        fVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OTSDKListFragment.a(this.f$0, fVar, view);
            }
        });
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                OTSDKListFragment.b(this.f$0);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.e.a(requireActivity(), this.h);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        OTSDKListViewModel oTSDKListViewModelC = c();
        Bundle arguments = getArguments();
        oTSDKListViewModelC.getClass();
        if (arguments != null) {
            oTSDKListViewModelC.e = arguments.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
            oTSDKListViewModelC.f = arguments.getString("ALWAYS_ACTIVE_TEXT_COLOR");
            oTSDKListViewModelC.d = arguments.getString("sdkLevelOptOutShow");
            oTSDKListViewModelC.b(arguments.getString("OT_GROUP_ID_LIST"));
        }
        FragmentActivity activity = getActivity();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(activity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, R$style.OTSDKTheme);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                OTSDKListFragment.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewFindViewById;
        View viewFindViewById2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewA = this.e.a(requireContext(), inflater, container, R$layout.fragment_ot_sdk_list);
        int i = R$id.main_layout;
        View viewFindViewById3 = viewA.findViewById(i);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i)));
        }
        int i2 = R$id.back_from_sdklist;
        ImageView imageView = (ImageView) viewFindViewById3.findViewById(i2);
        if (imageView != null) {
            i2 = R$id.filter_sdk;
            ImageView imageView2 = (ImageView) viewFindViewById3.findViewById(i2);
            if (imageView2 != null) {
                i2 = R$id.rv_sdk_list;
                RecyclerView recyclerView = (RecyclerView) viewFindViewById3.findViewById(i2);
                if (recyclerView != null) {
                    i2 = R$id.sdk_allow_all_title;
                    TextView textView = (TextView) viewFindViewById3.findViewById(i2);
                    if (textView != null) {
                        i2 = R$id.sdk_allow_all_toggle;
                        SwitchCompat switchCompat = (SwitchCompat) viewFindViewById3.findViewById(i2);
                        if (switchCompat != null) {
                            i2 = R$id.sdk_list_page_title;
                            TextView textView2 = (TextView) viewFindViewById3.findViewById(i2);
                            if (textView2 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById3;
                                i2 = R$id.sdk_title;
                                TextView textView3 = (TextView) viewFindViewById3.findViewById(i2);
                                if (textView3 != null) {
                                    i2 = R$id.search_sdk;
                                    SearchView searchView = (SearchView) viewFindViewById3.findViewById(i2);
                                    if (searchView != null && (viewFindViewById = viewFindViewById3.findViewById((i2 = R$id.view2))) != null && (viewFindViewById2 = viewFindViewById3.findViewById((i2 = R$id.view3))) != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewA;
                                        com.onetrust.otpublishers.headless.databinding.b bVar = new com.onetrust.otpublishers.headless.databinding.b(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.f(relativeLayout, imageView, imageView2, recyclerView, textView, switchCompat, textView2, relativeLayout, textView3, searchView, viewFindViewById, viewFindViewById2), coordinatorLayout);
                                        this.a = bVar;
                                        Intrinsics.checkNotNull(bVar);
                                        CoordinatorLayout coordinatorLayout2 = bVar.a;
                                        Intrinsics.checkNotNullExpressionValue(coordinatorLayout2, "binding.root");
                                        return coordinatorLayout2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById3.getResources().getResourceName(i2)));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.a = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt("NAV_FROM_PCDETAILS", !c().g ? 1 : 0);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null && savedInstanceState.containsKey("NAV_FROM_PCDETAILS")) {
            int i = savedInstanceState.getInt("NAV_FROM_PCDETAILS");
            c().c = i == 1;
            savedInstanceState.remove("NAV_FROM_PCDETAILS");
        }
        if (!a(com.onetrust.otpublishers.headless.UI.Helper.f.a(requireContext(), this.d))) {
            dismiss();
            return;
        }
        d();
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
        e();
    }

    public final void b() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new b());
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda10
            @Override // androidx.appcompat.widget.SearchView.OnCloseListener
            public final boolean onClose() {
                return OTSDKListFragment.a(this.f$0);
            }
        });
    }

    public final void a(final SDKListData sDKListData) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        switchCompat.setContentDescription(sDKListData.consentLabel);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                OTSDKListFragment.a(this.f$0, sDKListData, compoundButton, z);
            }
        });
    }

    public final void b(SDKListData sDKListData) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        String str = sDKListData.searchBarProperty.i;
        Intrinsics.checkNotNullExpressionValue(str, "sdkListData.searchBarProperty.placeHolderText");
        if (str.length() > 0) {
            searchView.setQueryHint(sDKListData.searchBarProperty.i);
        }
        EditText editText = (EditText) searchView.findViewById(androidx.appcompat.R$id.search_src_text);
        String str2 = sDKListData.searchBarProperty.b;
        if (str2 != null && str2.length() != 0) {
            editText.setTextColor(Color.parseColor(sDKListData.searchBarProperty.b));
        }
        String str3 = sDKListData.searchBarProperty.c;
        if (str3 != null && str3.length() != 0) {
            editText.setHintTextColor(Color.parseColor(sDKListData.searchBarProperty.c));
        }
        String str4 = sDKListData.searchBarProperty.d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView.findViewById(androidx.appcompat.R$id.search_mag_icon)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = sDKListData.searchBarProperty.f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView.findViewById(androidx.appcompat.R$id.search_close_btn)).setColorFilter(Color.parseColor(sDKListData.searchBarProperty.f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(androidx.appcompat.R$id.search_edit_frame);
        viewFindViewById.setBackgroundResource(R$drawable.ot_search_border);
        a0 a0Var = sDKListData.searchBarProperty;
        String str6 = a0Var.g;
        boolean z = true;
        if (str6 == null || str6.length() == 0) {
            str6 = null;
        }
        if (str6 == null) {
            str6 = "0";
        }
        Intrinsics.checkNotNullExpressionValue(str6, "searchBarProperty.border….isNullOrEmpty() } ?: \"0\"");
        String str7 = a0Var.e;
        if (str7 == null || str7.length() == 0) {
            str7 = null;
        }
        if (str7 == null) {
            str7 = sDKListData.backgroundColor;
        }
        String str8 = a0Var.a;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            str8 = "#2D6B6767";
        }
        Intrinsics.checkNotNullExpressionValue(str8, "searchBarProperty.backGr…nstants.TRANSPARENT_COLOR");
        String str9 = a0Var.h;
        if (str9 != null && str9.length() != 0) {
            z = false;
        }
        String str10 = z ? null : str9;
        if (str10 == null) {
            str10 = "20";
        }
        Intrinsics.checkNotNullExpressionValue(str10, "searchBarProperty.border…isNullOrEmpty() } ?: \"20\"");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(str6), Color.parseColor(str7));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor(str8));
        gradientDrawable.setCornerRadius(Float.parseFloat(str10));
        viewFindViewById.setBackground(gradientDrawable);
    }

    public final void a(boolean z, SDKListData sDKListData) {
        com.onetrust.otpublishers.headless.UI.Helper.f fVar;
        Context contextRequireContext;
        SwitchCompat switchCompat;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.f fVar2 = bVar.b;
        if (z) {
            fVar = this.e;
            contextRequireContext = requireContext();
            switchCompat = fVar2.f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOn;
        } else {
            fVar = this.e;
            contextRequireContext = requireContext();
            switchCompat = fVar2.f;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOff;
        }
        fVar.a(contextRequireContext, switchCompat, str, str2);
    }

    public final void a(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.f fVar = bVar.b;
        SwitchCompat sdkAllowAllToggle = fVar.f;
        Intrinsics.checkNotNullExpressionValue(sdkAllowAllToggle, "sdkAllowAllToggle");
        sdkAllowAllToggle.setVisibility(z ? 0 : 8);
        TextView sdkAllowAllTitle = fVar.e;
        Intrinsics.checkNotNullExpressionValue(sdkAllowAllTitle, "sdkAllowAllTitle");
        sdkAllowAllTitle.setVisibility(z ? 0 : 8);
    }

    public final void a(Boolean bool) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.f fVar = bVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = ((SDKListData) com.onetrust.otpublishers.headless.Internal.Helper.u.a(c().q)).otSdkListUIProperty.o;
        Intrinsics.checkNotNullExpressionValue(hVar, "viewModel.sdkListData.re…operty.filterIconProperty");
        if (bool != null) {
            b(bool.booleanValue());
            String strC = bool.booleanValue() ? hVar.c() : hVar.b();
            Intrinsics.checkNotNullExpressionValue(strC, "if (isEmptySelected) {\n …LabelStatus\n            }");
            fVar.c.setContentDescription(strC + hVar.a());
            return;
        }
        b(c().c);
        String strB = c().c ? hVar.b() : hVar.c();
        Intrinsics.checkNotNullExpressionValue(strB, "if (viewModel.isFiltered…ARIALabelStatus\n        }");
        fVar.c.setContentDescription(strB + hVar.a());
    }

    public static final boolean a(OTSDKListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c().a("");
        return false;
    }

    public static final void a(OTSDKListFragment this$0, com.onetrust.otpublishers.headless.databinding.f this_with, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        boolean zIsChecked = this_with.f.isChecked();
        OTSDKListViewModel oTSDKListViewModelC = this$0.c();
        oTSDKListViewModelC.l.clear();
        oTSDKListViewModelC.m.clear();
        Object objA = com.onetrust.otpublishers.headless.Internal.Helper.u.a(oTSDKListViewModelC.p);
        Intrinsics.checkNotNullExpressionValue(objA, "_sdkItems.requireValue()");
        for (SDKItem sDKItem : (Iterable) objA) {
            oTSDKListViewModelC.l.add(sDKItem.id);
            String groupId = oTSDKListViewModelC.j.a(sDKItem.id);
            if (groupId != null) {
                Map<String, List<String>> map = oTSDKListViewModelC.m;
                Intrinsics.checkNotNullExpressionValue(groupId, "groupId");
                map.put(groupId, oTSDKListViewModelC.l);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelC.b;
        if (oTPublishersHeadlessSDK != null) {
            List<String> list = oTSDKListViewModelC.l;
            Intrinsics.checkNotNullParameter(list, "<this>");
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, zIsChecked);
        }
        oTSDKListViewModelC.b();
    }

    public final void a(List<String> list) {
        OTConfiguration oTConfiguration = this.d;
        k kVar = new k();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        kVar.setArguments(bundle);
        kVar.k = Collections.unmodifiableList(list);
        kVar.l = Collections.unmodifiableList(list);
        kVar.o = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(kVar, "newInstance(\n           …figuration,\n            )");
        this.i = kVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = c().b;
        k kVar2 = null;
        if (oTPublishersHeadlessSDK != null) {
            k kVar3 = this.i;
            if (kVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
                kVar3 = null;
            }
            kVar3.i = oTPublishersHeadlessSDK;
        }
        k kVar4 = this.i;
        if (kVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            kVar2 = kVar4;
        }
        kVar2.j = new k.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda12
            @Override // com.onetrust.otpublishers.headless.UI.fragment.k.a
            public final void a(List list2, boolean z) {
                OTSDKListFragment.a(this.f$0, list2, z);
            }
        };
    }

    public static final void b(OTSDKListFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        k kVar = this$0.i;
        k kVar2 = null;
        if (kVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
            kVar = null;
        }
        if (kVar.isAdded()) {
            return;
        }
        k kVar3 = this$0.i;
        if (kVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            kVar2 = kVar3;
        }
        kVar2.show(this$0.requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void b(OTSDKListFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.onetrust.otpublishers.headless.databinding.b bVar = this$0.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.j.setQuery(this$0.c().i, true);
    }

    public static final void a(OTSDKListFragment this$0, List selectedList, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedList, "selectedCategories");
        OTSDKListViewModel oTSDKListViewModelC = this$0.c();
        oTSDKListViewModelC.getClass();
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        oTSDKListViewModelC.o.setValue(selectedList);
        this$0.c().g = z;
        this$0.c().b();
        this$0.a(Boolean.valueOf(z));
        boolean zC = this$0.c().c();
        if (Boolean.parseBoolean(this$0.c().d)) {
            this$0.a(zC);
        } else {
            this$0.a(false);
        }
    }

    public final boolean a(int i) {
        String strA;
        String strA2;
        String strA3;
        JSONObject jSONObject;
        String strA4;
        OTSDKListViewModel oTSDKListViewModelC = c();
        if (this.c == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.c = new OTPublishersHeadlessSDK(context);
        }
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.c;
        Intrinsics.checkNotNull(otPublishersHeadlessSDK);
        oTSDKListViewModelC.getClass();
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        oTSDKListViewModelC.b = otPublishersHeadlessSDK;
        JSONObject pcData = otPublishersHeadlessSDK != null ? otPublishersHeadlessSDK.getPreferenceCenterData() : null;
        if (pcData != null) {
            x xVar = new x(oTSDKListViewModelC.getApplication());
            v otSdkListUIProperty = xVar.b(i);
            Intrinsics.checkNotNullExpressionValue(otSdkListUIProperty, "otUIProperty.getOTSDKListProperty(themeMode)");
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = otSdkListUIProperty.o;
            Intrinsics.checkNotNullExpressionValue(hVar, "otSdkListUIProperty.filterIconProperty");
            if (pcData.has("PCenterCookieListFilterAria")) {
                hVar.a = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCenterCookieListFilterAria", (String) null, 2);
            }
            if (pcData.has("PCVendorListFilterUnselectedAriaLabel")) {
                hVar.c = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCVendorListFilterUnselectedAriaLabel", (String) null, 2);
            }
            if (pcData.has("PCVendorListFilterSelectedAriaLabel")) {
                hVar.b = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCVendorListFilterSelectedAriaLabel", (String) null, 2);
            }
            if (pcData.has("PCenterCookieListSearch")) {
                otSdkListUIProperty.i.i = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCenterCookieListSearch", (String) null, 2);
            }
            if (pcData.has("PCenterBackText")) {
                otSdkListUIProperty.n.a = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCenterBackText", (String) null, 2);
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.c pcDataConfig = new com.onetrust.otpublishers.headless.UI.mobiledatautils.c();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModelC.b;
            if (oTPublishersHeadlessSDK == null || pcDataConfig.a(oTPublishersHeadlessSDK, oTSDKListViewModelC.getApplication(), i)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.a otDataConfigUtils = new com.onetrust.otpublishers.headless.UI.mobiledatautils.a(i);
                z zVarC = xVar.c(i);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.f vlDataConfig = new com.onetrust.otpublishers.headless.UI.mobiledatautils.f();
                Intrinsics.checkNotNullParameter(pcData, "pcData");
                Intrinsics.checkNotNullParameter(otDataConfigUtils, "otDataConfigUtils");
                Intrinsics.checkNotNullParameter(otSdkListUIProperty, "otSdkListUIProperty");
                Intrinsics.checkNotNullParameter(vlDataConfig, "vlDataConfig");
                Intrinsics.checkNotNullParameter(pcDataConfig, "pcDataConfig");
                MutableLiveData<SDKListData> mutableLiveData = oTSDKListViewModelC.q;
                boolean zA = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PCShowCookieDescription", false, 2);
                String str = otSdkListUIProperty.e;
                if (str == null || str.length() == 0) {
                    strA = null;
                } else {
                    String str2 = otSdkListUIProperty.e;
                    Intrinsics.checkNotNull(str2);
                    strA = otDataConfigUtils.a(str2, com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PcTextColor", (String) null, 2), "#696969", "#FFFFFF");
                }
                String str3 = otSdkListUIProperty.a;
                if (str3 == null || str3.length() == 0) {
                    strA2 = null;
                } else {
                    String str4 = otSdkListUIProperty.a;
                    Intrinsics.checkNotNull(str4);
                    strA2 = otDataConfigUtils.a(str4, com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PcBackgroundColor", (String) null, 2), "#696969", "#FFFFFF");
                }
                String str5 = otSdkListUIProperty.c;
                if (str5 == null || str5.length() == 0) {
                    strA3 = null;
                } else {
                    String str6 = otSdkListUIProperty.c;
                    Intrinsics.checkNotNull(str6);
                    strA3 = otDataConfigUtils.a(str6, com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PcButtonColor", (String) null, 2), "#6CC04A", "#80BE5A");
                }
                String str7 = otSdkListUIProperty.d;
                if (str7 == null || str7.length() == 0) {
                    jSONObject = null;
                    strA4 = null;
                } else {
                    String str8 = otSdkListUIProperty.d;
                    Intrinsics.checkNotNull(str8);
                    jSONObject = null;
                    strA4 = otDataConfigUtils.a(str8, com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "PcTextColor", (String) null, 2), "#696969", "#FFFFFF");
                }
                String strA5 = otDataConfigUtils.a(otSdkListUIProperty.b, "PcTextColor", jSONObject);
                String str9 = zVarC != null ? zVarC.c : null;
                String str10 = zVarC != null ? zVarC.d : null;
                String str11 = zVarC != null ? zVarC.e : null;
                String strA6 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(pcData, "BConsentText", (String) null, 2);
                b0 b0VarA = vlDataConfig.a(pcData, otSdkListUIProperty.f, "Name", true);
                Intrinsics.checkNotNullExpressionValue(b0VarA, "vlDataConfig.getTextProp…           true\n        )");
                b0 b0VarA2 = vlDataConfig.a(pcData, otSdkListUIProperty.g, "Description", true);
                Intrinsics.checkNotNullExpressionValue(b0VarA2, "vlDataConfig.getTextProp…SCRIPTION, true\n        )");
                a0 a0VarA = vlDataConfig.a(otSdkListUIProperty.i, otSdkListUIProperty.a);
                Intrinsics.checkNotNullExpressionValue(a0VarA, "vlDataConfig.getSearchBa…ackgroundColor,\n        )");
                b0 b0VarA3 = vlDataConfig.a(pcData, otSdkListUIProperty.h, "PCenterAllowAllConsentText", false);
                Intrinsics.checkNotNullExpressionValue(b0VarA3, "vlDataConfig.getTextProp…ENT_TEXT, false\n        )");
                mutableLiveData.setValue(new SDKListData(zA, strA, strA2, strA3, strA4, strA5, str9, str10, str11, strA6, b0VarA, b0VarA2, a0VarA, b0VarA3, otSdkListUIProperty, pcDataConfig.u));
                oTSDKListViewModelC.b();
                oTSDKListViewModelC.o.observe(getViewLifecycleOwner(), new Observer() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        OTSDKListFragment.a(this.f$0, (List) obj);
                    }
                });
                oTSDKListViewModelC.q.observe(getViewLifecycleOwner(), new Observer() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        OTSDKListFragment.a(this.f$0, (SDKListData) obj);
                    }
                });
                oTSDKListViewModelC.p.observe(getViewLifecycleOwner(), new Observer() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        OTSDKListFragment.b(this.f$0, (List) obj);
                    }
                });
                oTSDKListViewModelC.r.observe(getViewLifecycleOwner(), new Observer() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda3
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        OTSDKListFragment.a(this.f$0, (Boolean) obj);
                    }
                });
                return true;
            }
        }
        return false;
    }

    public static final void a(OTSDKListFragment this$0, SDKListData it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.g = new OTSDKAdapter(it, this$0.d, this$0.c().d, this$0.c().e, this$0.c().f, new i(this$0), new j(this$0));
        com.onetrust.otpublishers.headless.databinding.b bVar = this$0.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.setAdapter(this$0.g);
        com.onetrust.otpublishers.headless.databinding.b bVar2 = this$0.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.b.d.setItemAnimator(null);
        this$0.a(it);
        com.onetrust.otpublishers.headless.databinding.b bVar3 = this$0.a;
        Intrinsics.checkNotNull(bVar3);
        CoordinatorLayout parentSdkList = bVar3.c;
        Intrinsics.checkNotNullExpressionValue(parentSdkList, "parentSdkList");
        com.onetrust.otpublishers.headless.Internal.Helper.u.a(parentSdkList, it.backgroundColor);
        RelativeLayout relativeLayout = bVar3.b.h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "mainLayout.sdkParentLayout");
        com.onetrust.otpublishers.headless.Internal.Helper.u.a(relativeLayout, it.backgroundColor);
        bVar3.b.e.setText(it.allowAllToggleTextProperty.e);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(it.allowAllToggleTextProperty.c)) {
            bVar3.b.e.setTextColor(Color.parseColor(it.allowAllToggleTextProperty.c));
        }
        this$0.a(bVar3.b.f.isChecked(), it);
        OTSDKListViewModel oTSDKListViewModelC = this$0.c();
        boolean z = false;
        if (Boolean.parseBoolean(oTSDKListViewModelC.d) && (!OTSDKListViewModel.a(oTSDKListViewModelC, null, 1) || oTSDKListViewModelC.c())) {
            z = true;
        }
        this$0.a(z);
        com.onetrust.otpublishers.headless.databinding.b bVar4 = this$0.a;
        Intrinsics.checkNotNull(bVar4);
        com.onetrust.otpublishers.headless.databinding.f fVar = bVar4.b;
        fVar.i.setBackgroundColor(Color.parseColor(it.backgroundColor));
        fVar.g.setTextColor(Color.parseColor(it.summaryTitle.c));
        TextView sdkListPageTitle = fVar.g;
        Intrinsics.checkNotNullExpressionValue(sdkListPageTitle, "sdkListPageTitle");
        com.onetrust.otpublishers.headless.Internal.Helper.u.a(sdkListPageTitle, it.backgroundColor);
        fVar.b.setContentDescription(it.otSdkListUIProperty.n.a());
        ImageView backFromSdklist = fVar.b;
        Intrinsics.checkNotNullExpressionValue(backFromSdklist, "backFromSdklist");
        com.onetrust.otpublishers.headless.Internal.Helper.u.a(backFromSdklist, it.backButtonColor);
        this$0.a((Boolean) null);
        this$0.b();
        this$0.b(it);
    }

    public static final void a(OTSDKListFragment this$0, Boolean it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.onetrust.otpublishers.headless.databinding.b bVar = this$0.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        switchCompat.setChecked(it.booleanValue());
    }
}
