package apptentive.com.android.feedback.link.view;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.link.NavigateToLinkViewModel;
import apptentive.com.android.ui.ApptentiveViewModelActivity;
import apptentive.com.android.ui.ViewModelFactory;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BaseNavigateToLinkActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0000H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/link/view/BaseNavigateToLinkActivity;", "Lapptentive/com/android/ui/ApptentiveViewModelActivity;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "viewModel", "Lapptentive/com/android/feedback/link/NavigateToLinkViewModel;", "getViewModel", "()Lapptentive/com/android/feedback/link/NavigateToLinkViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getApptentiveActivityInfo", "onResume", "", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseNavigateToLinkActivity extends ApptentiveViewModelActivity implements ApptentiveActivityInfo {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public BaseNavigateToLinkActivity getApptentiveActivityInfo() {
        return this;
    }

    public BaseNavigateToLinkActivity() {
        Function0 function0 = new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$viewModel$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m95invoke() {
                return new ViewModelFactory(new Function0<ViewModel>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$viewModel$2.1
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final ViewModel m96invoke() {
                        return new NavigateToLinkViewModel();
                    }
                });
            }
        };
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NavigateToLinkViewModel.class), new Function0<ViewModelStore>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$special$$inlined$viewModels$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m94invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$special$$inlined$viewModels$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m93invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    public final NavigateToLinkViewModel getViewModel() {
        return (NavigateToLinkViewModel) this.viewModel.getValue();
    }

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
