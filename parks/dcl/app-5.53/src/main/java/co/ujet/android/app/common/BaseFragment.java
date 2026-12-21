package co.ujet.android.app.common;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.TouchEventUtil$handleLongPressAndReleaseEvents$1;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.UjetContext;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.style.UjetStyle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/common/BaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFragment.kt\nco/ujet/android/app/common/BaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,200:1\n1#2:201\n477#3:202\n1317#3:203\n477#3:204\n1317#3,2:205\n1318#3:207\n*S KotlinDebug\n*F\n+ 1 BaseFragment.kt\nco/ujet/android/app/common/BaseFragment\n*L\n107#1:202\n107#1:203\n108#1:204\n108#1:205,2\n107#1:207\n*E\n"})
public abstract class BaseFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;
    public View a;
    public UjetStyle b;
    public ApiManager c;
    public UjetContext d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lco/ujet/android/app/common/BaseFragment$Companion;", "", "", "ARGS_REQUEST_CODE", "Ljava/lang/String;", "ARGS_REQUEST_KEY", "REQUEST_CODE", "RESULT_CODE", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public static ActionMenuItemView a(Toolbar toolbar, int i) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.getChildren(toolbar), new Function1<Object, Boolean>() { // from class: co.ujet.android.app.common.BaseFragment$getMenuItemView$$inlined$filterIsInstance$1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(obj instanceof ActionMenuView);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator it = sequenceFilter.iterator();
        while (it.hasNext()) {
            Sequence<ActionMenuItemView> sequenceFilter2 = SequencesKt.filter(ViewGroupKt.getChildren((ActionMenuView) it.next()), new Function1<Object, Boolean>() { // from class: co.ujet.android.app.common.BaseFragment$getMenuItemView$lambda$4$$inlined$filterIsInstance$1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof ActionMenuItemView);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            for (ActionMenuItemView actionMenuItemView : sequenceFilter2) {
                if (actionMenuItemView.getItemData().getItemId() == i) {
                    actionMenuItemView.setFocusable(true);
                    actionMenuItemView.setFocusableInTouchMode(true);
                    actionMenuItemView.setClickable(true);
                    a((View) actionMenuItemView);
                    return actionMenuItemView;
                }
            }
        }
        return null;
    }

    public final void K(final String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: co.ujet.android.app.common.BaseFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BaseFragment.a(this.f$0, str);
            }
        });
    }

    public final void L(String str) {
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (ujetBaseActivity == null) {
            return;
        }
        ActionBar supportActionBar = ujetBaseActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(str);
        }
        if (str != null) {
            M(str);
        }
    }

    public final void M(String str) {
        TraceFieldInterface activity = getActivity();
        View view = null;
        TraceFieldInterface traceFieldInterface = activity instanceof UjetBaseActivity ? (UjetBaseActivity) activity : null;
        if (traceFieldInterface != null) {
            ArrayList<View> arrayList = new ArrayList<>();
            View viewFindViewById = traceFieldInterface.findViewById(R.id.toolbar);
            if (viewFindViewById != null) {
                viewFindViewById.findViewsWithText(arrayList, str, 1);
            }
            view = (View) CollectionsKt.firstOrNull(arrayList);
        }
        if (view != null) {
            AccessibilityUtil.INSTANCE.setHeading(view);
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                String string = textView.getText().toString();
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(string, "message");
                Intrinsics.checkNotNullParameter(parentFragmentManager, "manager");
                ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "view.context");
                if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
                    view.getViewTreeObserver().addOnGlobalLayoutListener(new TouchEventUtil$handleLongPressAndReleaseEvents$1(view, string, parentFragmentManager));
                }
                textView.setTypeface(p0().getTypeFace());
            }
        }
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public boolean isActive() {
        return isAdded();
    }

    public final ApiManager l0() {
        ApiManager apiManager = this.c;
        if (apiManager != null) {
            return apiManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        return null;
    }

    public final UjetContext m0() {
        UjetContext ujetContext = this.d;
        if (ujetContext != null) {
            return ujetContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ujetContext");
        return null;
    }

    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        a(activity);
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BaseFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        a((Context) getActivity());
        Logger.a("onCreate %s", getClass().getSimpleName());
        TraceMachine.exitMethod();
    }

    public void onDestroy() {
        super.onDestroy();
        Logger.a("onDestroy %s", getClass().getSimpleName());
    }

    public void onDestroyView() {
        super.onDestroyView();
        Logger.a("onDestroyView %s", getClass().getSimpleName());
    }

    public void onResume() {
        CharSequence title;
        super.onResume();
        TraceFieldInterface activity = getActivity();
        TraceFieldInterface traceFieldInterface = activity instanceof UjetBaseActivity ? (UjetBaseActivity) activity : null;
        if (traceFieldInterface == null) {
            return;
        }
        a((Context) traceFieldInterface);
        ArrayList<View> arrayList = new ArrayList<>();
        View viewFindViewById = traceFieldInterface.findViewById(R.id.toolbar);
        if (viewFindViewById != null) {
            viewFindViewById.findViewsWithText(arrayList, "up", 2);
        }
        View view = (View) CollectionsKt.firstOrNull(arrayList);
        this.a = view;
        if (view != null) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.setClickable(true);
            a(view);
            traceFieldInterface.setTitle(" ");
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            if (!accessibilityUtil.isBackButtonClicked()) {
                Object systemService = traceFieldInterface.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, view);
            }
        }
        ActionBar supportActionBar = traceFieldInterface.getSupportActionBar();
        if (supportActionBar == null || (title = supportActionBar.getTitle()) == null) {
            return;
        }
        M(title.toString());
    }

    public final void onStart() {
        super.onStart();
        Logger.a("onStart %s", getClass().getSimpleName());
    }

    public void onStop() {
        super.onStop();
        Logger.a("onStop %s", getClass().getSimpleName());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Logger.a("onViewCreated %s", getClass().getSimpleName());
    }

    public final UjetStyle p0() {
        UjetStyle ujetStyle = this.b;
        if (ujetStyle != null) {
            return ujetStyle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ujetStyle");
        return null;
    }

    public void u() {
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (ujetBaseActivity == null) {
            return;
        }
        ActionBar supportActionBar = ujetBaseActivity.getSupportActionBar();
        if (supportActionBar != null) {
            String string = getString(R.string.ujet_greeting_navigation_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_greeting_navigation_title)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            supportActionBar.setTitle(upperCase);
        }
        String string2 = getString(R.string.ujet_greeting_navigation_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_greeting_navigation_title)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
        String upperCase2 = string2.toUpperCase(locale2);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        M(upperCase2);
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class));
        this.c = Injection.a(context);
        this.d = Injection.m(context);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a((Context) getActivity());
    }

    public static final void a(BaseFragment baseFragment, String str) {
        Intrinsics.checkNotNullParameter(baseFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "$title");
        TraceFieldInterface activity = baseFragment.getActivity();
        View view = null;
        TraceFieldInterface traceFieldInterface = activity instanceof UjetBaseActivity ? (UjetBaseActivity) activity : null;
        if (traceFieldInterface != null) {
            ArrayList<View> arrayList = new ArrayList<>();
            View viewFindViewById = traceFieldInterface.findViewById(R.id.toolbar);
            if (viewFindViewById != null) {
                viewFindViewById.findViewsWithText(arrayList, str, 1);
            }
            view = (View) CollectionsKt.firstOrNull(arrayList);
        }
        if (view == null || !(view instanceof ActionMenuItemView)) {
            return;
        }
        String string = ((ActionMenuItemView) view).getText().toString();
        FragmentManager parentFragmentManager = baseFragment.getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(string, "message");
        Intrinsics.checkNotNullParameter(parentFragmentManager, "manager");
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new TouchEventUtil$handleLongPressAndReleaseEvents$1(view, string, parentFragmentManager));
        }
    }

    public static void a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: co.ujet.android.app.common.BaseFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return BaseFragment.a(view2, motionEvent);
            }
        });
        view.setTooltipText(null);
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        return true;
    }
}
