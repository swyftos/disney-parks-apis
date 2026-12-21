package apptentive.com.android.feedback.messagecenter.view;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.dependencyprovider.MessageCenterViewModelUtilsKt;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.ui.ApptentiveViewModelActivity;
import apptentive.com.android.ui.ViewModelFactory;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BaseMessageCenterActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/BaseMessageCenterActivity;", "Lapptentive/com/android/ui/ApptentiveViewModelActivity;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "()V", "viewModel", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "getViewModel", "()Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getApptentiveActivityInfo", "Landroid/app/Activity;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseMessageCenterActivity extends ApptentiveViewModelActivity implements ApptentiveActivityInfo {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    public BaseMessageCenterActivity() {
        Function0 function0 = new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$viewModel$2
            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m106invoke() throws MissingProviderException {
                try {
                    return new ViewModelFactory(new Function0<ViewModel>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$viewModel$2.1
                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final ViewModel m107invoke() {
                            return MessageCenterViewModelUtilsKt.createMessageCenterViewModel$default(null, null, 3, null);
                        }
                    });
                } catch (Exception e) {
                    throw new IllegalStateException("Issue creating MessageCenterViewModel " + e);
                } catch (MissingProviderException e2) {
                    throw new MissingProviderException("One or more dependency providers are not registered " + e2, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
            }
        };
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(MessageCenterViewModel.class), new Function0<ViewModelStore>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$special$$inlined$viewModels$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m105invoke() {
                ViewModelStore viewModelStore = this.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$special$$inlined$viewModels$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m104invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
    }

    public final MessageCenterViewModel getViewModel() {
        return (MessageCenterViewModel) this.viewModel.getValue();
    }

    @Override // apptentive.com.android.ui.ApptentiveViewModelActivity, apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
