package com.go.disney.flutter.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.R;
import com.go.disney.disneycruise.R$anim;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.go.disney.flutter.listeners.FinderSearchListener;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.systemchannels.NavigationChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DclFlutterFinderSearchFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002 !B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\b\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0002J\b\u0010\u001e\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "<init>", "()V", "isViewCreated", "", "contextDelegate", "Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment$ContextDelegate;", "finderSearchListener", "Lcom/go/disney/flutter/listeners/FinderSearchListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onAttach", "context", "Landroid/content/Context;", "onDestroyView", "onDestroy", "onResume", "getEngine", "onErrorBannerDismiss", "onErrorBannerRetry", "Companion", "ContextDelegate", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclFlutterFinderSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterFinderSearchFragment.kt\ncom/go/disney/flutter/view/DclFlutterFinderSearchFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class DclFlutterFinderSearchFragment extends DclFlutterBaseFragment implements ErrorBanner.OnInteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ContextDelegate contextDelegate;
    private FinderSearchListener finderSearchListener;
    private boolean isViewCreated;

    /* JADX INFO: compiled from: DclFlutterFinderSearchFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment$ContextDelegate;", "", "openExplorePage", "", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ContextDelegate {
        void openExplorePage();
    }

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(EngineType engineType, int i) {
        return INSTANCE.getNavigationEntry(engineType, i);
    }

    /* JADX INFO: compiled from: DclFlutterFinderSearchFragment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment$Companion;", "", "<init>", "()V", "EXTRA_CACHED_ENGINE_ID", "", "EXTRA_ENGINE_TYPE", "EXTRA_CONTAINER_ID", "TAG", "CONTAINER_ALIAS", "KEYBOARD_DELAY_MILLIS", "", "INITIAL_ALPHA", "", "FINAL_ALPHA", "newInstance", "Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "containerId", "", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclFlutterFinderSearchFragment newInstance(EngineType flutterEngineEnum) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment = new DclFlutterFinderSearchFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("engineType", flutterEngineEnum);
            bundle.putString("cached_engine_id", "finder/search");
            bundle.putString("container_id", "finder_fragment_container");
            dclFlutterFinderSearchFragment.setArguments(bundle);
            return dclFlutterFinderSearchFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(EngineType flutterEngineEnum, int containerId) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            FragmentNavigationEntry.Builder builderWithTag = new FragmentNavigationEntry.Builder(newInstance(flutterEngineEnum)).withContainerId(containerId).withTag("finder_search_flutter_fragment");
            int i = R$anim.fade_in;
            int i2 = R.anim.fade_out;
            FragmentNavigationEntry fragmentNavigationEntryBuild = builderWithTag.withAnimations(new NavigationEntry.CustomAnimations(i, i2, i, i2)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getEngine();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            getFlutterView().attachToFlutterEngine(flutterEngine);
        }
        getCustomFlutterView().setVisibility(0);
        getCustomFlutterView().setAlpha(0.0f);
        if (!this.isViewCreated) {
            getFlutterManager().refreshInitialPage();
            this.isViewCreated = true;
        }
        return getCustomFlutterView();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().getCloseView().observe(getViewLifecycleOwner(), new DclFlutterFinderSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.view.DclFlutterFinderSearchFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DclFlutterFinderSearchFragment.onViewCreated$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        getCustomFlutterView().postDelayed(new Runnable() { // from class: com.go.disney.flutter.view.DclFlutterFinderSearchFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DclFlutterFinderSearchFragment.onViewCreated$lambda$3(this.f$0);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment, Boolean bool) {
        if (bool.booleanValue()) {
            dclFlutterFinderSearchFragment.getParentFragmentManager().popBackStack();
            ContextDelegate contextDelegate = dclFlutterFinderSearchFragment.contextDelegate;
            if (contextDelegate != null) {
                contextDelegate.openExplorePage();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(final DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = dclFlutterFinderSearchFragment.getCustomFlutterView().animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: com.go.disney.flutter.view.DclFlutterFinderSearchFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DclFlutterFinderSearchFragment.onViewCreated$lambda$3$lambda$2(this.f$0);
            }
        })) == null) {
            return;
        }
        viewPropertyAnimatorWithEndAction.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2(DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment) {
        dclFlutterFinderSearchFragment.getCustomFlutterView().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof ContextDelegate) {
            this.contextDelegate = (ContextDelegate) context;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.contextDelegate = null;
        getViewModel().getShouldHandleBackPress().removeObservers(getViewLifecycleOwner());
        getViewModel().getCloseView().removeObservers(getViewLifecycleOwner());
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        getFlutterManager().disableTransitionAnimation();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
    }

    private final void getEngine() {
        NavigationChannel navigationChannel;
        FlutterEngine flutterEngine;
        setFlutterManager(getFlutterEngineFactory().createEngine(getFlutterEngineEnum()));
        String engineId = getEngineId();
        if (engineId != null) {
            if (engineId.length() > 0) {
                flutterEngine = FlutterEngineCache.getInstance().get(engineId);
            } else {
                flutterEngine = FlutterEngineCache.getInstance().get("DclEngine");
            }
            setFlutterEngine(flutterEngine);
        }
        getFlutterManager().setProxyConfigurations(getFlutterProxyConfigurations());
        getFlutterManager().disableTransitionAnimation();
        FlutterEngine flutterEngine2 = getFlutterEngine();
        if (flutterEngine2 != null && (navigationChannel = flutterEngine2.getNavigationChannel()) != null) {
            navigationChannel.pushRoute(StringsKt.removePrefix("finder/search", "dcl://"));
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterFinderSearchFragment$getEngine$3, reason: invalid class name */
    /* JADX INFO: compiled from: DclFlutterFinderSearchFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterFinderSearchFragment$getEngine$3", f = "DclFlutterFinderSearchFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDclFlutterFinderSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterFinderSearchFragment.kt\ncom/go/disney/flutter/view/DclFlutterFinderSearchFragment$getEngine$3\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n*L\n1#1,174:1\n27#2:175\n*S KotlinDebug\n*F\n+ 1 DclFlutterFinderSearchFragment.kt\ncom/go/disney/flutter/view/DclFlutterFinderSearchFragment$getEngine$3\n*L\n150#1:175\n*E\n"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFlutterFinderSearchFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DclFlutterFinderSearchFragment.this.addObservers();
            DclFlutterFinderSearchFragment.this.completeUI();
            DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment = DclFlutterFinderSearchFragment.this;
            Object flutterManager = dclFlutterFinderSearchFragment.getFlutterManager();
            dclFlutterFinderSearchFragment.finderSearchListener = flutterManager instanceof FinderSearchListener ? (FinderSearchListener) flutterManager : null;
            FinderSearchListener finderSearchListener = DclFlutterFinderSearchFragment.this.finderSearchListener;
            if (finderSearchListener != null) {
                final DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment2 = DclFlutterFinderSearchFragment.this;
                finderSearchListener.getIsShowBanner().observe(dclFlutterFinderSearchFragment2, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterFinderSearchFragment$getEngine$3$invokeSuspend$lambda$2$$inlined$observe$1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void onChanged(T t) {
                        Boolean bool = (Boolean) t;
                        if (bool == null || !bool.booleanValue()) {
                            return;
                        }
                        dclFlutterFinderSearchFragment2.showGeneralServiceErrorBanner(false, new ReportPrefs(true, null));
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        FinderSearchListener finderSearchListener = this.finderSearchListener;
        if (finderSearchListener != null) {
            finderSearchListener.updateIsShowBanner(false);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        FinderSearchListener finderSearchListener = this.finderSearchListener;
        if (finderSearchListener != null) {
            finderSearchListener.updateIsShowBanner(false);
        }
    }
}
