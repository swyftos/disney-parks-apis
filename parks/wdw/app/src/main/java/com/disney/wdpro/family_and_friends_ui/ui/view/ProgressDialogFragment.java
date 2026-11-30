package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "textResId", "I", "Companion", "ProgressDialogManager", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ProgressDialogFragment extends androidx.fragment.app.l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_TEXT = "progress_dialog_text";
    private static final int PROGRESS_ANIMATION_DURATION = 700;

    @NotNull
    private static final String TAG = "progress_dialog";
    public Trace _nr_trace;
    private int textResId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_TEXT", "PROGRESS_ANIMATION_DURATION", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProgressDialogFragment newInstance(int text) {
            ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(ProgressDialogFragment.EXTRA_TEXT, text);
            progressDialogFragment.setArguments(bundle);
            return progressDialogFragment;
        }

        private Companion() {
        }
    }

    @Singleton
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment$ProgressDialogManager;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "manager", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Landroidx/fragment/app/l;", "showProgressDialog", "(Landroidx/fragment/app/FragmentManager;I)Landroidx/fragment/app/l;", "", "hideProgressDialog", "mDialog", "Landroidx/fragment/app/l;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProgressDialogManager {

        @Nullable
        private androidx.fragment.app.l mDialog;

        @Inject
        public ProgressDialogManager() {
        }

        public static /* synthetic */ androidx.fragment.app.l showProgressDialog$default(ProgressDialogManager progressDialogManager, FragmentManager fragmentManager, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = R.array.family_and_friends_loading;
            }
            return progressDialogManager.showProgressDialog(fragmentManager, i);
        }

        public final void hideProgressDialog() {
            androidx.fragment.app.l lVar = this.mDialog;
            if (lVar != null) {
                lVar.dismissAllowingStateLoss();
            }
            this.mDialog = null;
        }

        @JvmOverloads
        @NotNull
        public final androidx.fragment.app.l showProgressDialog(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "manager");
            return showProgressDialog$default(this, fragmentManager, 0, 2, null);
        }

        @JvmOverloads
        @NotNull
        public final androidx.fragment.app.l showProgressDialog(@NotNull FragmentManager manager, int text) {
            TextView textView;
            Intrinsics.checkNotNullParameter(manager, "manager");
            androidx.fragment.app.l lVar = this.mDialog;
            if (lVar != null) {
                View view = lVar.getView();
                if (view != null && (textView = (TextView) view.findViewById(R.id.txt_message)) != null) {
                    textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(lVar.getContext(), text, new String[0]));
                }
                if (!lVar.isVisible() && !lVar.isAdded() && manager.p0(ProgressDialogFragment.TAG) != null) {
                    lVar.show(manager, ProgressDialogFragment.TAG);
                }
                return lVar;
            }
            ProgressDialogFragment progressDialogFragmentNewInstance = ProgressDialogFragment.INSTANCE.newInstance(text);
            progressDialogFragmentNewInstance.setCancelable(false);
            this.mDialog = progressDialogFragmentNewInstance;
            n0 n0VarR = manager.r();
            androidx.fragment.app.l lVar2 = this.mDialog;
            Intrinsics.checkNotNull(lVar2);
            n0VarR.f(lVar2, ProgressDialogFragment.TAG);
            n0VarR.l();
            androidx.fragment.app.l lVar3 = this.mDialog;
            Intrinsics.checkNotNull(lVar3);
            return lVar3;
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("ProgressDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ProgressDialogFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ProgressDialogFragment#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        setStyle(2, 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.textResId = arguments.getInt(EXTRA_TEXT);
        }
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ProgressDialogFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ProgressDialogFragment#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.progress_dialog, container, false);
        ((TextView) viewInflate.findViewById(R.id.txt_message)).setText(this.textResId);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.img_spinner_ring);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.rotate_around_center);
        animationLoadAnimation.setDuration(700L);
        imageView.setAnimation(animationLoadAnimation);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
