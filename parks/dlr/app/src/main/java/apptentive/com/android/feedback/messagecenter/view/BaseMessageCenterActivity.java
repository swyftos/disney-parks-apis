package apptentive.com.android.feedback.messagecenter.view;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.r1;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import apptentive.com.android.core.p;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.dependencyprovider.MessageCenterViewModelUtilsKt;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.ui.q;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/BaseMessageCenterActivity;", "Lapptentive/com/android/ui/h;", "Lapptentive/com/android/feedback/ApptentiveActivityInfo;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/app/Activity;", "getApptentiveActivityInfo", "()Landroid/app/Activity;", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "viewModel", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BaseMessageCenterActivity extends apptentive.com.android.ui.h implements ApptentiveActivityInfo {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public BaseMessageCenterActivity() {
        Function0 function0 = new Function0<u1.c>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$viewModel$2
            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m111invoke() throws p {
                try {
                    return new q(new Function0<r1>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$viewModel$2.1
                        @NotNull
                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final r1 m112invoke() {
                            return MessageCenterViewModelUtilsKt.createMessageCenterViewModel$default(null, null, 3, null);
                        }
                    });
                } catch (p e) {
                    throw new p("One or more dependency providers are not registered " + e, (Throwable) null, 2, (DefaultConstructorMarker) null);
                } catch (Exception e2) {
                    throw new IllegalStateException("Issue creating MessageCenterViewModel " + e2);
                }
            }
        };
        final Function0 function1 = null;
        this.viewModel = new t1(Reflection.getOrCreateKotlinClass(MessageCenterViewModel.class), new Function0<w1>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m109invoke() {
                return this.getViewModelStore();
            }
        }, function0 == null ? new Function0<u1.c>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m108invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        } : function0, new Function0<z5.a>() { // from class: apptentive.com.android.feedback.messagecenter.view.BaseMessageCenterActivity$special$$inlined$viewModels$default$3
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.feedback.ApptentiveActivityInfo
    @NotNull
    public Activity getApptentiveActivityInfo() {
        return this;
    }

    @NotNull
    public final MessageCenterViewModel getViewModel() {
        return (MessageCenterViewModel) this.viewModel.getValue();
    }

    @Override // apptentive.com.android.ui.h, apptentive.com.android.ui.b
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }

    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        Apptentive.registerApptentiveActivityInfoCallback(this);
    }
}
