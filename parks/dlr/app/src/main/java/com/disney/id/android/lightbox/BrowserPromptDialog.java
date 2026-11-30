package com.disney.id.android.lightbox;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SCALPController;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.databinding.OneidBrowserPromptBinding;
import com.disney.id.android.logging.Logger;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/disney/id/android/lightbox/BrowserPromptDialog;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/content/DialogInterface;", "dialog", "", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/SCALPController;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "Lcom/disney/id/android/databinding/OneidBrowserPromptBinding;", "binding", "Lcom/disney/id/android/databinding/OneidBrowserPromptBinding;", "Lcom/disney/id/android/lightbox/BrowserPromptDialog$BrowserPromptListener;", "listener", "Lcom/disney/id/android/lightbox/BrowserPromptDialog$BrowserPromptListener;", "Companion", "BrowserPromptListener", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class BrowserPromptDialog extends androidx.fragment.app.l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = BrowserPromptDialog.class.getSimpleName();

    @NotNull
    private static final String URI_KEY = "uri";
    public Trace _nr_trace;

    @Nullable
    private OneidBrowserPromptBinding binding;
    private BrowserPromptListener listener;

    @Inject
    public Logger logger;

    @Inject
    public SCALPController scalpController;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/lightbox/BrowserPromptDialog$BrowserPromptListener;", "", "onApprove", "", "onDeny", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface BrowserPromptListener {
        void onApprove();

        void onDeny();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/lightbox/BrowserPromptDialog$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG$OneID_release", "()Ljava/lang/String;", "URI_KEY", "getDialog", "Lcom/disney/id/android/lightbox/BrowserPromptDialog;", "targetUri", "Landroid/net/Uri;", "listener", "Lcom/disney/id/android/lightbox/BrowserPromptDialog$BrowserPromptListener;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BrowserPromptDialog getDialog(@NotNull Uri targetUri, @NotNull BrowserPromptListener listener) {
            Intrinsics.checkNotNullParameter(targetUri, "targetUri");
            Intrinsics.checkNotNullParameter(listener, "listener");
            BrowserPromptDialog browserPromptDialog = new BrowserPromptDialog();
            Logger logger$OneID_release = browserPromptDialog.getLogger$OneID_release();
            String tAG$OneID_release = getTAG$OneID_release();
            Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
            Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "Getting dialog for URI // " + targetUri, null, 4, null);
            Bundle bundle = new Bundle();
            bundle.putParcelable(BrowserPromptDialog.URI_KEY, targetUri);
            browserPromptDialog.setArguments(bundle);
            browserPromptDialog.listener = listener;
            return browserPromptDialog;
        }

        public final String getTAG$OneID_release() {
            return BrowserPromptDialog.TAG;
        }

        private Companion() {
        }
    }

    public BrowserPromptDialog() {
        OneIDDagger.getComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(BrowserPromptDialog browserPromptDialog, View view) {
        Intrinsics.checkNotNullParameter(browserPromptDialog, "this$0");
        BrowserPromptListener browserPromptListener = browserPromptDialog.listener;
        if (browserPromptListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            browserPromptListener = null;
        }
        browserPromptListener.onApprove();
        browserPromptDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(BrowserPromptDialog browserPromptDialog, View view) {
        Intrinsics.checkNotNullParameter(browserPromptDialog, "this$0");
        BrowserPromptListener browserPromptListener = browserPromptDialog.listener;
        if (browserPromptListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            browserPromptListener = null;
        }
        browserPromptListener.onDeny();
        browserPromptDialog.dismiss();
    }

    @NotNull
    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @NotNull
    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BrowserPromptListener browserPromptListener = this.listener;
        if (browserPromptListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            browserPromptListener = null;
        }
        browserPromptListener.onDeny();
        dismiss();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("BrowserPromptDialog");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BrowserPromptDialog#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BrowserPromptDialog#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.Theme.Material.Light.Dialog);
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.45f;
            attributes.flags |= 2;
            window.setAttributes(attributes);
        }
        return dialogOnCreateDialog;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "BrowserPromptDialog#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BrowserPromptDialog#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OneidBrowserPromptBinding oneidBrowserPromptBindingInflate = OneidBrowserPromptBinding.inflate(inflater, container, false);
        this.binding = oneidBrowserPromptBindingInflate;
        LinearLayout root = oneidBrowserPromptBindingInflate != null ? oneidBrowserPromptBindingInflate.getRoot() : null;
        if (root != null) {
            TraceMachine.exitMethod();
            return root;
        }
        NullPointerException nullPointerException = new NullPointerException("Expression 'binding' must not be null");
        TraceMachine.exitMethod();
        throw nullPointerException;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OneidBrowserPromptBinding oneidBrowserPromptBinding = this.binding;
        if (oneidBrowserPromptBinding != null && (button2 = oneidBrowserPromptBinding.okButton) != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BrowserPromptDialog.onViewCreated$lambda$0(this.a, view2);
                }
            });
        }
        OneidBrowserPromptBinding oneidBrowserPromptBinding2 = this.binding;
        if (oneidBrowserPromptBinding2 != null && (button = oneidBrowserPromptBinding2.cancelButton) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.id.android.lightbox.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BrowserPromptDialog.onViewCreated$lambda$1(this.a, view2);
                }
            });
        }
        Bundle arguments = getArguments();
        Uri uri = arguments != null ? (Uri) arguments.getParcelable(URI_KEY) : null;
        if (uri != null) {
            OneidBrowserPromptBinding oneidBrowserPromptBinding3 = this.binding;
            TextView textView = oneidBrowserPromptBinding3 != null ? oneidBrowserPromptBinding3.target : null;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%s://%s", Arrays.copyOf(new Object[]{uri.getScheme(), uri.getHost()}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setTitle(getScalpController$OneID_release().getMessage("DIALOG_OPEN_IN_WEB_BROWSER"));
        }
        OneidBrowserPromptBinding oneidBrowserPromptBinding4 = this.binding;
        Button button3 = oneidBrowserPromptBinding4 != null ? oneidBrowserPromptBinding4.okButton : null;
        if (button3 != null) {
            button3.setText(getScalpController$OneID_release().getMessage("DIALOG_OK"));
        }
        OneidBrowserPromptBinding oneidBrowserPromptBinding5 = this.binding;
        Button button4 = oneidBrowserPromptBinding5 != null ? oneidBrowserPromptBinding5.cancelButton : null;
        if (button4 == null) {
            return;
        }
        button4.setText(getScalpController$OneID_release().getMessage("DIALOG_CANCEL"));
    }

    public final void setLogger$OneID_release(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final void setScalpController$OneID_release(@NotNull SCALPController sCALPController) {
        Intrinsics.checkNotNullParameter(sCALPController, "<set-?>");
        this.scalpController = sCALPController;
    }
}
