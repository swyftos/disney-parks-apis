package apptentive.com.android.feedback.link.view;

import androidx.lifecycle.r1;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.link.NavigateToLinkViewModel;
import apptentive.com.android.ui.h;
import apptentive.com.android.ui.q;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0004R\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/link/view/BaseNavigateToLinkActivity;", "Lapptentive/com/android/ui/h;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "getApptentiveActivityInfo", "()Lapptentive/com/android/feedback/link/view/BaseNavigateToLinkActivity;", "", "onResume", "Lapptentive/com/android/feedback/link/NavigateToLinkViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lapptentive/com/android/feedback/link/NavigateToLinkViewModel;", "viewModel", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseNavigateToLinkActivity extends h implements ApptentiveActivityInfo {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public BaseNavigateToLinkActivity() {
        Function0 function0 = new Function0<u1.c>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$viewModel$2
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m99invoke() {
                return new q(new Function0<r1>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$viewModel$2.1
                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final r1 m100invoke() {
                        return new NavigateToLinkViewModel();
                    }
                });
            }
        };
        final Function0 function1 = null;
        this.viewModel = new t1(Reflection.getOrCreateKotlinClass(NavigateToLinkViewModel.class), new Function0<w1>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m97invoke() {
                return this.getViewModelStore();
            }
        }, function0 == null ? new Function0<u1.c>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m96invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        } : function0, new Function0<z5.a>() { // from class: apptentive.com.android.feedback.link.view.BaseNavigateToLinkActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function2 = function1;
                return (function2 == null || (aVar = (z5.a) function2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public BaseNavigateToLinkActivity getApptentiveActivityInfo() {
        return this;
    }

    @NotNull
    public final NavigateToLinkViewModel getViewModel() {
        return (NavigateToLinkViewModel) this.viewModel.getValue();
    }

    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
