package com.disney.wdpro.smed_ui.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.smed_ui.create_party.common.SafeLinkMovementMethod;
import com.disney.wdpro.smed_ui.databinding.FragmentTcContentBinding;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.ui.view.ClickableSpanSingleOnClick;
import com.disney.wdpro.smed_ui.utils.HybridWebClickUtil;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.disney.wdpro.support.util.ListTagHandler;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u001bH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/TCContentFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "binding", "Lcom/disney/wdpro/smed_ui/databinding/FragmentTcContentBinding;", "tcViewModel", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "", "initView", "setLinkClickIntercept", "Landroid/text/SpannableStringBuilder;", "htmlString", "Landroid/text/Spanned;", "setLinkClickable", "clickableHtmlBuilder", "urlSpan", "Landroid/text/style/URLSpan;", "navigateToHybridWeb", "url", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TCContentFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentTcContentBinding binding;
    private TCViewModel tcViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/fragment/TCContentFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCContentFragment;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TCContentFragment newInstance() {
            return new TCContentFragment();
        }
    }

    private final void initView() {
        FragmentTcContentBinding fragmentTcContentBinding = this.binding;
        FragmentTcContentBinding fragmentTcContentBinding2 = null;
        if (fragmentTcContentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTcContentBinding = null;
        }
        fragmentTcContentBinding.headerInclude.titleCloseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.fragment.TCContentFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TCContentFragment.initView$lambda$0(this.f$0, view);
            }
        });
        FragmentTcContentBinding fragmentTcContentBinding3 = this.binding;
        if (fragmentTcContentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTcContentBinding3 = null;
        }
        MaterialTextView materialTextView = fragmentTcContentBinding3.headerInclude.titleTextView;
        TCViewModel tCViewModel = this.tcViewModel;
        if (tCViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcViewModel");
            tCViewModel = null;
        }
        materialTextView.setText(tCViewModel.getTCTitle());
        TCViewModel tCViewModel2 = this.tcViewModel;
        if (tCViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcViewModel");
            tCViewModel2 = null;
        }
        Spanned spannedFromHtml = Html.fromHtml(tCViewModel2.getTCContent(), null, new ListTagHandler());
        Intrinsics.checkNotNull(spannedFromHtml);
        SpannableStringBuilder linkClickIntercept = setLinkClickIntercept(spannedFromHtml);
        FragmentTcContentBinding fragmentTcContentBinding4 = this.binding;
        if (fragmentTcContentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTcContentBinding4 = null;
        }
        fragmentTcContentBinding4.dialogFragmentTcContent.setText(linkClickIntercept);
        FragmentTcContentBinding fragmentTcContentBinding5 = this.binding;
        if (fragmentTcContentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTcContentBinding2 = fragmentTcContentBinding5;
        }
        fragmentTcContentBinding2.dialogFragmentTcContent.setMovementMethod(SafeLinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(TCContentFragment tCContentFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TCViewModel tCViewModel = tCContentFragment.tcViewModel;
        if (tCViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tcViewModel");
            tCViewModel = null;
        }
        tCViewModel.changeState(TCFragmentState.Dismiss);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToHybridWeb(String url) {
        Intent hybridWebClickIntent;
        if (TextUtils.isEmpty(url) || TextUtils.isEmpty(url) || (hybridWebClickIntent = HybridWebClickUtil.getHybridWebClickIntent(getActivity(), url)) == null) {
            return;
        }
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(hybridWebClickIntent).withAnimations(new SlidingUpAnimation())).build();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
        ((BaseActivity) activity).navigate("", intentNavigationEntryBuild);
    }

    private final SpannableStringBuilder setLinkClickIntercept(Spanned htmlString) {
        Intrinsics.checkNotNull(htmlString, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) htmlString;
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        if (uRLSpanArr == null || uRLSpanArr.length == 0) {
            return spannableStringBuilder;
        }
        Iterator it = ArrayIteratorKt.iterator(uRLSpanArr);
        while (it.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it.next();
            Intrinsics.checkNotNull(uRLSpan);
            setLinkClickable(spannableStringBuilder, uRLSpan);
        }
        return spannableStringBuilder;
    }

    private final void setLinkClickable(SpannableStringBuilder clickableHtmlBuilder, final URLSpan urlSpan) {
        int spanStart = clickableHtmlBuilder.getSpanStart(urlSpan);
        int spanEnd = clickableHtmlBuilder.getSpanEnd(urlSpan);
        clickableHtmlBuilder.removeSpan(urlSpan);
        clickableHtmlBuilder.setSpan(new ClickableSpanSingleOnClick() { // from class: com.disney.wdpro.smed_ui.ui.fragment.TCContentFragment$setLinkClickable$clickableSpan$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }

            @Override // com.disney.wdpro.smed_ui.ui.view.ClickableSpanSingleOnClick
            public void onSingleClick(View v) {
                this.this$0.navigateToHybridWeb(urlSpan.getURL());
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(this.this$0.getResources().getColor(R.color.shdr_mulan_activate_blue));
                ds.setUnderlineText(true);
                ds.clearShadowLayer();
            }
        }, spanStart, spanEnd, 33);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        this.tcViewModel = (TCViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(TCViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentTcContentBinding fragmentTcContentBindingInflate = FragmentTcContentBinding.inflate(getLayoutInflater(), container, false);
        this.binding = fragmentTcContentBindingInflate;
        if (fragmentTcContentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTcContentBindingInflate = null;
        }
        LinearLayoutCompat root = fragmentTcContentBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
