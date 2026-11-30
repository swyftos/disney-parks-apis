package com.disney.wdpro.support.util;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.SupportComponentProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.tekartik.sqflite.Constant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParksWebViewLifecyclePluginListener.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u001a\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/util/SystemWebViewDisabledDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "closeDialogListener", "Lcom/disney/wdpro/support/util/SystemWebViewDisabledDialogFragment$CloseDialogListener;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "txtMessage", "Landroid/widget/TextView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onStart", "onViewCreated", "view", "setOnCloseDialogListener", "CloseDialogListener", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SystemWebViewDisabledDialogFragment extends DialogFragment implements TraceFieldInterface {
    private static final String ARG_MESSAGE = "com.disney.wdpro.support.util.SystemWebViewDisabledDialogFragment.ARG_MESSAGE";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Trace _nr_trace;
    private CloseDialogListener closeDialogListener;

    @Inject
    public GlueTextUtil glueTextUtil;
    private TextView txtMessage;

    /* JADX INFO: compiled from: ParksWebViewLifecyclePluginListener.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/util/SystemWebViewDisabledDialogFragment$CloseDialogListener;", "", "onCloseDialog", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface CloseDialogListener {
        void onCloseDialog();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: compiled from: ParksWebViewLifecyclePluginListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/util/SystemWebViewDisabledDialogFragment$Companion;", "", "()V", "ARG_MESSAGE", "", "newInstance", "Lcom/disney/wdpro/support/util/SystemWebViewDisabledDialogFragment;", Constant.PARAM_ERROR_MESSAGE, "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SystemWebViewDisabledDialogFragment newInstance(String message) {
            Intrinsics.checkNotNullParameter(message, Constant.PARAM_ERROR_MESSAGE);
            Bundle bundle = new Bundle();
            bundle.putString(SystemWebViewDisabledDialogFragment.ARG_MESSAGE, message);
            SystemWebViewDisabledDialogFragment systemWebViewDisabledDialogFragment = new SystemWebViewDisabledDialogFragment();
            systemWebViewDisabledDialogFragment.setArguments(bundle);
            return systemWebViewDisabledDialogFragment;
        }
    }

    public final GlueTextUtil getGlueTextUtil() {
        GlueTextUtil glueTextUtil = this.glueTextUtil;
        if (glueTextUtil != null) {
            return glueTextUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void setGlueTextUtil(GlueTextUtil glueTextUtil) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "<set-?>");
        this.glueTextUtil = glueTextUtil;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "SystemWebViewDisabledDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SystemWebViewDisabledDialogFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_dialog_system_web_view_disabled, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.txt_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.txt_message)");
        this.txtMessage = (TextView) viewFindViewById;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onStart() {
        Window window;
        Window window2;
        Window window3;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.clearFlags(2);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null) {
            dialog4.setCanceledOnTouchOutside(false);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("SystemWebViewDisabledDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "SystemWebViewDisabledDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SystemWebViewDisabledDialogFragment#onCreate", (ArrayList) null);
        }
        if (getActivity() != null) {
            Context context = getContext();
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.support.SupportComponentProvider");
            ((SupportComponentProvider) applicationContext).getSupportComponent().inject(this);
        }
        super.onCreate(savedInstanceState);
        TraceMachine.exitMethod();
    }

    public final void setOnCloseDialogListener(CloseDialogListener closeDialogListener) {
        Intrinsics.checkNotNullParameter(closeDialogListener, "closeDialogListener");
        this.closeDialogListener = closeDialogListener;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        TextView textView = null;
        String string = arguments != null ? arguments.getString(ARG_MESSAGE) : null;
        String str = string;
        if (str == null || str.length() == 0) {
            GlueTextUtil glueTextUtil = getGlueTextUtil();
            String string2 = getString(R.string.cb_system_web_view_disabled);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.cb_system_web_view_disabled)");
            string = glueTextUtil.getString(string2);
        }
        String str2 = string;
        if (str2 == null || str2.length() == 0) {
            string = getString(R.string.system_web_view_disabled_message);
        }
        TextView textView2 = this.txtMessage;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("txtMessage");
        } else {
            textView = textView2;
        }
        textView.setText(string);
    }

    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        CloseDialogListener closeDialogListener = this.closeDialogListener;
        if (closeDialogListener != null) {
            closeDialogListener.onCloseDialog();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.closeDialogListener = null;
    }
}
