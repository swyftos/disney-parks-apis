package com.go.disney.flutter.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.flutter.engines.FlutterEngineBase;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.listeners.JourneyDashboardListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DclFlutterJourneyDashboardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterJourneyDashboardFragment;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "<init>", "()V", "isViewCreated", "", "fragmentListener", "Lcom/go/disney/flutter/view/DclFlutterJourneyDashboardFragment$JourneyDashboardFragmentListener;", "journeyDashboardListener", "Lcom/go/disney/flutter/listeners/JourneyDashboardListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "Companion", "JourneyDashboardFragmentListener", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclFlutterJourneyDashboardFragment extends DclFlutterBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private JourneyDashboardFragmentListener fragmentListener;
    private boolean isViewCreated;
    private JourneyDashboardListener journeyDashboardListener;

    /* JADX INFO: compiled from: DclFlutterJourneyDashboardFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterJourneyDashboardFragment$JourneyDashboardFragmentListener;", "", "onJourneyDashboardVisible", "", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface JourneyDashboardFragmentListener {
        void onJourneyDashboardVisible();
    }

    /* JADX INFO: compiled from: DclFlutterJourneyDashboardFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterJourneyDashboardFragment$Companion;", "", "<init>", "()V", "EXTRA_CACHED_ENGINE_ID", "", "EXTRA_ENGINE_TYPE", "TAG", "newInstance", "Lcom/go/disney/flutter/view/DclFlutterJourneyDashboardFragment;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "cacheId", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclFlutterJourneyDashboardFragment newInstance(EngineType flutterEngineEnum, String cacheId) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            DclFlutterJourneyDashboardFragment dclFlutterJourneyDashboardFragment = new DclFlutterJourneyDashboardFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("engineType", flutterEngineEnum);
            bundle.putString("cached_engine_id", cacheId);
            dclFlutterJourneyDashboardFragment.setArguments(bundle);
            return dclFlutterJourneyDashboardFragment;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getContext() instanceof JourneyDashboardFragmentListener) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.flutter.view.DclFlutterJourneyDashboardFragment.JourneyDashboardFragmentListener");
            this.fragmentListener = (JourneyDashboardFragmentListener) context;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterJourneyDashboardFragment$onCreateView$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclFlutterJourneyDashboardFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterJourneyDashboardFragment$onCreateView$1", f = "DclFlutterJourneyDashboardFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFlutterJourneyDashboardFragment.this.new AnonymousClass1(continuation);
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
            DclFlutterJourneyDashboardFragment dclFlutterJourneyDashboardFragment = DclFlutterJourneyDashboardFragment.this;
            FlutterEngineBase flutterManager = dclFlutterJourneyDashboardFragment.getFlutterManager();
            Intrinsics.checkNotNull(flutterManager, "null cannot be cast to non-null type com.go.disney.flutter.engines.JourneyDashboardEngine");
            dclFlutterJourneyDashboardFragment.journeyDashboardListener = (JourneyDashboardEngine) flutterManager;
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        if (!this.isViewCreated) {
            getFlutterManager().refreshInitialPage();
            this.isViewCreated = true;
        }
        return getCustomFlutterView();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        JourneyDashboardFragmentListener journeyDashboardFragmentListener = this.fragmentListener;
        if (journeyDashboardFragmentListener != null) {
            journeyDashboardFragmentListener.onJourneyDashboardVisible();
        }
    }
}
