package com.disney.wdpro.zootopia_ui_lib.ticketlist;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaActivityChooseTicketActivateBinding;
import com.disney.wdpro.zootopia_ui_lib.model.TicketListEntryPointData;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaEntryPointParamsModelKt;
import com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaViewStandardKt;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketSharedViewModel;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\b\u0010*\u001a\u00020'H\u0014J\b\u0010+\u001a\u00020'H\u0002J\b\u0010,\u001a\u00020'H\u0002J\b\u0010-\u001a\u00020'H\u0002J\b\u0010.\u001a\u00020'H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "navigationEntryProvider", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "getNavigationEntryProvider", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "setNavigationEntryProvider", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;)V", "dlrFastPassEnvironment", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "getDlrFastPassEnvironment", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "setDlrFastPassEnvironment", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "sharedViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/vm/ZootopiaChooseTicketSharedViewModel;", "ticketListAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "getTicketListAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$TicketListAcp;", "ticketListAcp$delegate", "Lkotlin/Lazy;", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaActivityChooseTicketActivateBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "initObserver", "observeLinkTicket", "observeHomePage", "setPageTitle", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaChooseTicketActivity extends BaseActivity {
    public static final String APP_HOME_PAGE_DEEPLINK = "wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public ZootopiaEnvironment dlrFastPassEnvironment;
    private ZootopiaActivityChooseTicketActivateBinding mBindingView;

    @Inject
    public ZootopiaNavigationEntriesProvider navigationEntryProvider;
    private ZootopiaChooseTicketSharedViewModel sharedViewModel;

    /* JADX INFO: renamed from: ticketListAcp$delegate, reason: from kotlin metadata */
    private final Lazy ticketListAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketActivity$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaChooseTicketActivity.ticketListAcp_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaChooseTicketActivity$Companion;", "", "<init>", "()V", "APP_HOME_PAGE_DEEPLINK", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "data", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String data) {
            TicketListEntryPointData ticketListEntryPointDataParsingEntryPoint;
            String entryPoint;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ZootopiaChooseTicketActivity.class);
            if (data != null && data.length() != 0 && (ticketListEntryPointDataParsingEntryPoint = ZootopiaEntryPointParamsModelKt.parsingEntryPoint(data)) != null && (entryPoint = ticketListEntryPointDataParsingEntryPoint.getEntryPoint()) != null) {
                intent.putExtra("entry_point", entryPoint);
            }
            return intent;
        }
    }

    public static final Intent createIntent(Context context, String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final ZootopiaExpansionAcpUtils.TicketListAcp getTicketListAcp() {
        return (ZootopiaExpansionAcpUtils.TicketListAcp) this.ticketListAcp.getValue();
    }

    private final void initObserver() {
        ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel = this.sharedViewModel;
        if (zootopiaChooseTicketSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            zootopiaChooseTicketSharedViewModel = null;
        }
        zootopiaChooseTicketSharedViewModel.getNavigateToHomePageLiveData().observe(this, new ZootopiaChooseTicketActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketActivity.initObserver$lambda$5$lambda$3(this.f$0, (Unit) obj);
            }
        }));
        zootopiaChooseTicketSharedViewModel.getBindTicketLiveData().observe(this, new ZootopiaChooseTicketActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaChooseTicketActivity.initObserver$lambda$5$lambda$4(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$5$lambda$3(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, Unit unit) {
        zootopiaChooseTicketActivity.observeHomePage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$5$lambda$4(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, Unit unit) {
        zootopiaChooseTicketActivity.observeLinkTicket();
        return Unit.INSTANCE;
    }

    private final void observeHomePage() {
        this.navigator.navigateTo((NavigationEntry) getNavigationEntryProvider().getDeepLinkNavigationEntry("wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page"));
    }

    private final void observeLinkTicket() {
        navigate("", getNavigationEntryProvider().getScanEntry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreate$lambda$2(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        zootopiaChooseTicketActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setPageTitle() {
        String pageName = getTicketListAcp().getPageName();
        ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBinding = null;
        if (pageName.length() <= 0) {
            ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBinding2 = this.mBindingView;
            if (zootopiaActivityChooseTicketActivateBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            } else {
                zootopiaActivityChooseTicketActivateBinding = zootopiaActivityChooseTicketActivateBinding2;
            }
            zootopiaActivityChooseTicketActivateBinding.pageTitle.setText(getResources().getString(R.string.zootopia_ticketlist_pageTitle));
            return;
        }
        ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBinding3 = this.mBindingView;
        if (zootopiaActivityChooseTicketActivateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaActivityChooseTicketActivateBinding = zootopiaActivityChooseTicketActivateBinding3;
        }
        MaterialTextView pageTitle = zootopiaActivityChooseTicketActivateBinding.pageTitle;
        Intrinsics.checkNotNullExpressionValue(pageTitle, "pageTitle");
        ZootopiaViewStandardKt.setTextWithAnimation(pageTitle, pageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.TicketListAcp ticketListAcp_delegate$lambda$0(ZootopiaChooseTicketActivity zootopiaChooseTicketActivity) {
        return new ZootopiaExpansionAcpUtils.TicketListAcp(zootopiaChooseTicketActivity.getAcpUtils());
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ZootopiaEnvironment getDlrFastPassEnvironment() {
        ZootopiaEnvironment zootopiaEnvironment = this.dlrFastPassEnvironment;
        if (zootopiaEnvironment != null) {
            return zootopiaEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dlrFastPassEnvironment");
        return null;
    }

    public final ZootopiaNavigationEntriesProvider getNavigationEntryProvider() {
        ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider = this.navigationEntryProvider;
        if (zootopiaNavigationEntriesProvider != null) {
            return zootopiaNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntryProvider");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBindingInflate = ZootopiaActivityChooseTicketActivateBinding.inflate(getLayoutInflater());
        this.mBindingView = zootopiaActivityChooseTicketActivateBindingInflate;
        ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBinding = null;
        if (zootopiaActivityChooseTicketActivateBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityChooseTicketActivateBindingInflate = null;
        }
        setContentView(zootopiaActivityChooseTicketActivateBindingInflate.getRoot());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider");
        ((ZootopiaUIComponentProvider) application).getZootopiaUIComponent().inject(this);
        this.sharedViewModel = (ZootopiaChooseTicketSharedViewModel) ViewModelProviders.of(this).get(ZootopiaChooseTicketSharedViewModel.class);
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            String stringExtra = intent != null ? intent.getStringExtra("entry_point") : null;
            ZootopiaChooseTicketFragment.Companion companion = ZootopiaChooseTicketFragment.INSTANCE;
            if (stringExtra == null) {
                stringExtra = "";
            }
            Fragment fragmentNewInstance = companion.newInstance(stringExtra);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.setReorderingAllowed(true);
            fragmentTransactionBeginTransaction.add(R.id.fragment_container, fragmentNewInstance);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        ZootopiaActivityChooseTicketActivateBinding zootopiaActivityChooseTicketActivateBinding2 = this.mBindingView;
        if (zootopiaActivityChooseTicketActivateBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaActivityChooseTicketActivateBinding = zootopiaActivityChooseTicketActivateBinding2;
        }
        zootopiaActivityChooseTicketActivateBinding.backIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaChooseTicketActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZootopiaChooseTicketActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
        initObserver();
        setPageTitle();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel = this.sharedViewModel;
        if (zootopiaChooseTicketSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            zootopiaChooseTicketSharedViewModel = null;
        }
        zootopiaChooseTicketSharedViewModel.onLinkTicketComplete();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setDlrFastPassEnvironment(ZootopiaEnvironment zootopiaEnvironment) {
        Intrinsics.checkNotNullParameter(zootopiaEnvironment, "<set-?>");
        this.dlrFastPassEnvironment = zootopiaEnvironment;
    }

    public final void setNavigationEntryProvider(ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(zootopiaNavigationEntriesProvider, "<set-?>");
        this.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
