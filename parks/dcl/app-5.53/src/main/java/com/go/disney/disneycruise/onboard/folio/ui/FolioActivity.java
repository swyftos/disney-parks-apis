package com.go.disney.disneycruise.onboard.folio.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.NetworkConnectionFailed;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderFailed;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderSuccess;
import com.go.disney.disneycruise.onboard.folio.data.model.UnAuthorized;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.error.FolioErrorFragment;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.go.disney.disneycruise.sdui.view.Template42PageFragment;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\u0012\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\u000fJ\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\u000fH\u0016J\b\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/FolioActivity;", "Lcom/go/disney/disneycruise/onboard/app/DclOnBoardActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "folioActivityViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "contentLoadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "showContentLoadingDialog", "message", "", "hideContentLoadingDialog", "setUpLoaderListener", "observeResponseState", "onOrderResponseStateChanged", "state", "Lcom/go/disney/disneycruise/onboard/folio/data/model/OrderResponseState;", "setFolioTitle", "title", "", "isNavigationButtonEnabled", "", "onDismissButtonPressed", "switchRoute", "addFolioTabFragment", "getLoadingErrorMessage", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioActivity.kt\ncom/go/disney/disneycruise/onboard/folio/ui/FolioActivity\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n*L\n1#1,251:1\n39#2,2:252\n27#2:254\n41#2:255\n*S KotlinDebug\n*F\n+ 1 FolioActivity.kt\ncom/go/disney/disneycruise/onboard/folio/ui/FolioActivity\n*L\n99#1:252,2\n99#1:254\n99#1:255\n*E\n"})
public final class FolioActivity extends DclOnBoardActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ORDER_ID = "orderId";
    private static final String ORDER_TITLE = "orderTitle";
    private static final String PATH = "path";
    private static final String PRESENTATION = "presentation";
    private static final String RECENT_TAB = "recent";
    private static final String REFRESH = "refresh";
    private static final String TAB = "tab";
    private ContentLoadingDialog contentLoadingDialog;
    private FolioActivityViewModel folioActivityViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @JvmStatic
    public static final String getFolioDetailRoute(String str, String str2) {
        return INSTANCE.getFolioDetailRoute(str, str2);
    }

    @JvmStatic
    public static final String getFolioErrorRoute(String str) {
        return INSTANCE.getFolioErrorRoute(str);
    }

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
        return INSTANCE.getNavigationEntry(context, uri);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyGrayStackSystemBars();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider");
        ((DclOnBoardFolioComponentProvider) application).getDclOnBoardFolioComponent().inject(this);
        this.folioActivityViewModel = (FolioActivityViewModel) new ViewModelProvider(this, getViewModelFactory()).get(FolioActivityViewModel.class);
        this.contentLoadingDialog = new ContentLoadingDialog(this);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.onboard.folio.ui.FolioActivity.onCreate.1
            {
                super(true);
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, com.go.disney.disneycruise.onboard.folio.ui.FolioActivity] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public void handleOnBackPressed() {
                setEnabled(false);
                FolioActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
                if (FolioActivity.this.getSupportFragmentManager().findFragmentById(R$id.fragment_container) instanceof FolioTabFragment) {
                    Intent intent = FolioActivity.this.getIntent();
                    if (Intrinsics.areEqual(intent != null ? intent.getStringExtra(FolioActivity.PATH) : null, "more/cruise-folio/detail")) {
                        return;
                    }
                    ?? r3 = FolioActivity.this;
                    String string = r3.getString(R.string.title_my_charges);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    r3.setFolioTitle(string, true);
                }
            }
        });
        setUpLoaderListener();
        observeResponseState();
        setFolioTitle();
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        applyGrayStackSystemBars();
    }

    private final void showContentLoadingDialog(CharSequence message) {
        hideServiceErrorBanner();
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.setMessage(message);
        }
        ContentLoadingDialog contentLoadingDialog2 = this.contentLoadingDialog;
        if (contentLoadingDialog2 != null) {
            contentLoadingDialog2.show();
        }
    }

    private final void hideContentLoadingDialog() {
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
    }

    private final void setUpLoaderListener() {
        FolioActivityViewModel folioActivityViewModel = this.folioActivityViewModel;
        if (folioActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            folioActivityViewModel = null;
        }
        folioActivityViewModel.getLoaderListener().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.FolioActivity$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                FolioActivity.setUpLoaderListener$lambda$0(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLoaderListener$lambda$0(FolioActivity folioActivity, Boolean bool) {
        if (bool.booleanValue()) {
            folioActivity.showContentLoadingDialog("");
        } else {
            folioActivity.hideContentLoadingDialog();
        }
    }

    private final void observeResponseState() {
        FolioActivityViewModel folioActivityViewModel = this.folioActivityViewModel;
        if (folioActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            folioActivityViewModel = null;
        }
        LiveData<OrderResponseState> orderResponseState = folioActivityViewModel.getOrderResponseState();
        ViewModelExtensionsKt.unObserve(this, orderResponseState);
        orderResponseState.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.FolioActivity$observeResponseState$lambda$1$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onOrderResponseStateChanged((OrderResponseState) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onOrderResponseStateChanged(OrderResponseState state) {
        if (state instanceof OrderSuccess) {
            switchRoute();
            return;
        }
        FolioActivityViewModel folioActivityViewModel = null;
        if (state instanceof OrderFailed) {
            String stringExtra = getIntent().getStringExtra(ORDER_TITLE);
            if (stringExtra == null) {
                FolioActivityViewModel folioActivityViewModel2 = this.folioActivityViewModel;
                if (folioActivityViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                } else {
                    folioActivityViewModel = folioActivityViewModel2;
                }
                folioActivityViewModel.trackActionFolioErrorPage(AnalyticsConstants.CRUISE_FOLIO_ERROR, AnalyticsConstants.CRUISE_FOLIO_ENTITY_TYPE);
            } else {
                FolioActivityViewModel folioActivityViewModel3 = this.folioActivityViewModel;
                if (folioActivityViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                    folioActivityViewModel3 = null;
                }
                FolioActivityViewModel.trackActionFolioErrorPage$default(folioActivityViewModel3, AnalyticsConstants.RECEIPT_ERROR, null, 2, null);
            }
            FolioErrorFragment.Companion companion = FolioErrorFragment.INSTANCE;
            if (stringExtra == null) {
                stringExtra = getString(R.string.title_my_charges);
                Intrinsics.checkNotNullExpressionValue(stringExtra, "getString(...)");
            }
            addFragment(companion.newInstance(stringExtra, getLoadingErrorMessage()));
            return;
        }
        if (state instanceof NetworkConnectionFailed) {
            String stringExtra2 = getIntent().getStringExtra(ORDER_TITLE);
            if (stringExtra2 == null) {
                FolioActivityViewModel folioActivityViewModel4 = this.folioActivityViewModel;
                if (folioActivityViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                    folioActivityViewModel4 = null;
                }
                FolioActivityViewModel.trackActionFolioErrorPage$default(folioActivityViewModel4, AnalyticsConstants.CRUISE_FOLIO_CONNECTION_ERROR, null, 2, null);
            } else {
                FolioActivityViewModel folioActivityViewModel5 = this.folioActivityViewModel;
                if (folioActivityViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                    folioActivityViewModel5 = null;
                }
                FolioActivityViewModel.trackActionFolioErrorPage$default(folioActivityViewModel5, AnalyticsConstants.RECEIPT_CONNECTION_ERROR, null, 2, null);
            }
            FolioErrorFragment.Companion companion2 = FolioErrorFragment.INSTANCE;
            if (stringExtra2 == null) {
                stringExtra2 = getString(R.string.title_my_charges);
                Intrinsics.checkNotNullExpressionValue(stringExtra2, "getString(...)");
            }
            addFragment(companion2.newInstance(stringExtra2, getLoadingErrorMessage()));
            return;
        }
        if (state instanceof UnAuthorized) {
            if (getIntent().getStringExtra(ORDER_TITLE) == null) {
                FolioActivityViewModel folioActivityViewModel6 = this.folioActivityViewModel;
                if (folioActivityViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                } else {
                    folioActivityViewModel = folioActivityViewModel6;
                }
                folioActivityViewModel.trackActionFolioErrorPage(AnalyticsConstants.CRUISE_FOLIO_ERROR, AnalyticsConstants.CRUISE_FOLIO_ENTITY_TYPE);
                return;
            }
            FolioActivityViewModel folioActivityViewModel7 = this.folioActivityViewModel;
            if (folioActivityViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
                folioActivityViewModel7 = null;
            }
            FolioActivityViewModel.trackActionFolioErrorPage$default(folioActivityViewModel7, AnalyticsConstants.RECEIPT_ERROR, null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFolioTitle() {
        String stringExtra = getIntent().getStringExtra(ORDER_TITLE);
        if (stringExtra == null) {
            stringExtra = getString(R.string.title_my_charges);
            Intrinsics.checkNotNullExpressionValue(stringExtra, "getString(...)");
        }
        updateTitle(stringExtra);
    }

    public final void setFolioTitle(String title, boolean isNavigationButtonEnabled) {
        Intrinsics.checkNotNullParameter(title, "title");
        updateTitle(title);
        FolioActivityViewModel folioActivityViewModel = this.folioActivityViewModel;
        if (folioActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            folioActivityViewModel = null;
        }
        folioActivityViewModel.setPageTitle(title);
        getHeaderView().setUpNavigationButtonEnabled(isNavigationButtonEnabled);
        setTitleAccessibility(getResources().getString(R$string.accessibility_label_comma_separate_heading, title));
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        FolioActivityViewModel folioActivityViewModel = null;
        if (getSupportFragmentManager().findFragmentById(R$id.fragment_container) instanceof TransactionDetailsFragment) {
            FolioActivityViewModel folioActivityViewModel2 = this.folioActivityViewModel;
            if (folioActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            } else {
                folioActivityViewModel = folioActivityViewModel2;
            }
            folioActivityViewModel.trackCloseCtaTransactionDetails();
        } else {
            FolioActivityViewModel folioActivityViewModel3 = this.folioActivityViewModel;
            if (folioActivityViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            } else {
                folioActivityViewModel = folioActivityViewModel3;
            }
            folioActivityViewModel.trackCloseCtaAnalytics();
        }
        super.onDismissButtonPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void switchRoute() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(PATH) : null;
        if (stringExtra != null) {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -1449418069) {
                if (iHashCode != -1434316747) {
                    if (iHashCode == 647777700 && stringExtra.equals("more/cruise-folio/error")) {
                        String stringExtra2 = getIntent().getStringExtra(ORDER_TITLE);
                        if (stringExtra2 != null) {
                            addFragment(FolioErrorFragment.Companion.newInstance$default(FolioErrorFragment.INSTANCE, stringExtra2, null, 2, null));
                            return;
                        }
                        return;
                    }
                } else if (stringExtra.equals("more/cruise-folio/detail")) {
                    String stringExtra3 = getIntent().getStringExtra(ORDER_ID);
                    if (stringExtra3 != null) {
                        addFragment(TransactionDetailsFragment.INSTANCE.newInstance(true, true, stringExtra3));
                        return;
                    }
                    return;
                }
            } else if (stringExtra.equals("more/cruise-folio")) {
                String stringExtra4 = getIntent().getStringExtra(TAB);
                if (stringExtra4 != null) {
                    addFragment(FolioTabFragment.INSTANCE.newInstance(Integer.valueOf(!Intrinsics.areEqual(stringExtra4, RECENT_TAB) ? 1 : 0)));
                    String string = getString(R.string.title_my_charges);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    setFolioTitle(string, true);
                    return;
                }
                addFolioTabFragment();
                return;
            }
        }
        addFolioTabFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addFolioTabFragment() {
        addFragment(FolioTabFragment.Companion.newInstance$default(FolioTabFragment.INSTANCE, null, 1, null));
        String string = getString(R.string.title_my_charges);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setFolioTitle(string, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getLoadingErrorMessage() {
        String stringExtra = getIntent().getStringExtra(PATH);
        if (stringExtra != null && Intrinsics.areEqual(stringExtra, "more/cruise-folio/detail")) {
            String string = getString(R.string.receipt_load_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = getString(R.string.service_or_network_error);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    /* JADX INFO: compiled from: FolioActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/FolioActivity$Companion;", "", "<init>", "()V", "ORDER_ID", "", "ORDER_TITLE", "REFRESH", Template42PageFragment.ARG_PRESENTATION, "TAB", "PATH", "RECENT_TAB", "getFolioDetailRoute", FolioActivity.ORDER_ID, FolioActivity.ORDER_TITLE, "getFolioErrorRoute", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String getFolioDetailRoute(String orderId, String orderTitle) {
            return "dcl://more/cruise-folio/detail?orderId=" + orderId + "&orderTitle=" + orderTitle;
        }

        @JvmStatic
        public final String getFolioErrorRoute(String orderTitle) {
            Intrinsics.checkNotNullParameter(orderTitle, FolioActivity.ORDER_TITLE);
            return "dcl://more/cruise-folio/error?orderTitle=" + orderTitle;
        }

        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter("source");
            Intent intent = new Intent(context, (Class<?>) FolioActivity.class);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            intent.putExtra(FolioActivity.ORDER_ID, uri.getQueryParameter(FolioActivity.ORDER_ID));
            intent.putExtra(FolioActivity.ORDER_TITLE, uri.getQueryParameter(FolioActivity.ORDER_TITLE));
            intent.putExtra(FolioActivity.REFRESH, uri.getQueryParameter(FolioActivity.REFRESH));
            intent.putExtra("presentation", uri.getQueryParameter("presentation"));
            intent.putExtra(FolioActivity.TAB, uri.getQueryParameter(FolioActivity.TAB));
            String host = uri.getHost();
            if (host != null) {
                str = host + uri.getPath();
            } else {
                str = null;
            }
            intent.putExtra(FolioActivity.PATH, str);
            NavigationEntry.CustomAnimations customAnimations = new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.pull_up_from_bottom, com.disney.wdpro.R.anim.do_nothing);
            if (Intrinsics.areEqual(queryParameter, "vga")) {
                customAnimations = new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left);
            }
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(customAnimations).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
