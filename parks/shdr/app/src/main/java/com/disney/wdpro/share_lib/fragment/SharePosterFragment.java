package com.disney.wdpro.share_lib.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.basicCell.SharePosterCellWrapper;
import com.disney.wdpro.share_lib.basicCell.SharePosterFooterCellWrapper;
import com.disney.wdpro.share_lib.databinding.FragmentSharePosterLayoutBinding;
import com.disney.wdpro.share_lib.di.ShareUIComponentProvider;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.widget.SharePosterFooterView;
import com.disney.wdpro.share_lib.widget.SharePosterView;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.manger.RemoteTangramManger;
import com.disney.wdpro.tangram.core.service.CoroutinesManager;
import com.disney.wdpro.tangram.core.service.imp.CoroutinesManagerImp;
import com.disney.wdpro.tangram.structure.card.CompositeCellCard;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 62\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u000e\u00100\u001a\u00020%H\u0082@¢\u0006\u0002\u00101J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u0004\u0018\u000105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/wdpro/share_lib/fragment/SharePosterFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "facilityPosterInfo", "Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "<init>", "(Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;)V", "trackEventsSupport", "Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "getTrackEventsSupport", "()Lcom/disney/wdpro/tangram/support/TrackEventsSupport;", "setTrackEventsSupport", "(Lcom/disney/wdpro/tangram/support/TrackEventsSupport;)V", "clickEventsSupport", "Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "getClickEventsSupport", "()Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "setClickEventsSupport", "(Lcom/disney/wdpro/tangram/support/ClickEventsSupport;)V", "remoteTangramManger", "Lcom/disney/wdpro/tangram/config/manger/RemoteTangramManger;", "getRemoteTangramManger", "()Lcom/disney/wdpro/tangram/config/manger/RemoteTangramManger;", "setRemoteTangramManger", "(Lcom/disney/wdpro/tangram/config/manger/RemoteTangramManger;)V", "activityScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "getActivityScope", "()Landroidx/lifecycle/LifecycleCoroutineScope;", "activityScope$delegate", "Lkotlin/Lazy;", "tangramBuilder", "Lcom/disney/wdpro/tangram/TangramBuilder$InnerBuilder;", "tangramEngine", "Lcom/disney/wdpro/tangram/TangramEngine;", "viewBinding", "Lcom/disney/wdpro/share_lib/databinding/FragmentSharePosterLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initTangram", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnalyticsPageName", "", "getPosterRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharePosterFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: activityScope$delegate, reason: from kotlin metadata */
    private final Lazy activityScope;

    @Inject
    public ClickEventsSupport clickEventsSupport;
    private final FacilityPosterInfo facilityPosterInfo;

    @Inject
    public RemoteTangramManger remoteTangramManger;
    private TangramBuilder.InnerBuilder tangramBuilder;
    private TangramEngine tangramEngine;

    @Inject
    public TrackEventsSupport trackEventsSupport;
    private FragmentSharePosterLayoutBinding viewBinding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/share_lib/fragment/SharePosterFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/share_lib/fragment/SharePosterFragment;", "facilityPosterInfo", "Lcom/disney/wdpro/share_lib/entity/FacilityPosterInfo;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SharePosterFragment newInstance(FacilityPosterInfo facilityPosterInfo) {
            Intrinsics.checkNotNullParameter(facilityPosterInfo, "facilityPosterInfo");
            return new SharePosterFragment(facilityPosterInfo);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.share_lib.fragment.SharePosterFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.share_lib.fragment.SharePosterFragment$onViewCreated$1", f = "SharePosterFragment.kt", l = {75, 76}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SharePosterFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0060  */
        /* JADX WARN: Code duplicated, block: B:25:0x0068  */
        /* JADX WARN: Code duplicated, block: B:26:0x006c  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
        
            if (r5.insertOrUpdateStructureData(r7, r1, r6) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                java.lang.String r3 = "tangramEngine"
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L23
                if (r1 == r5) goto L1f
                if (r1 != r4) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L54
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L31
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                com.disney.wdpro.share_lib.fragment.SharePosterFragment r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.this
                r6.label = r5
                java.lang.Object r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.access$initTangram(r7, r6)
                if (r7 != r0) goto L31
                goto L53
            L31:
                com.disney.wdpro.share_lib.fragment.SharePosterFragment r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.this
                com.disney.wdpro.share_lib.entity.FacilityPosterInfo r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.access$getFacilityPosterInfo$p(r7)
                com.disney.wdpro.tangram.config.model.RemoteStructureBean r7 = r7.getRemoteStructureBean()
                if (r7 == 0) goto L54
                com.disney.wdpro.share_lib.fragment.SharePosterFragment r1 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.this
                com.disney.wdpro.tangram.config.repository.TangramDataRepository r5 = com.disney.wdpro.tangram.config.repository.TangramDataRepository.INSTANCE
                com.disney.wdpro.tangram.TangramEngine r1 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.access$getTangramEngine$p(r1)
                if (r1 != 0) goto L4b
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r1 = r2
            L4b:
                r6.label = r4
                java.lang.Object r7 = r5.insertOrUpdateStructureData(r7, r1, r6)
                if (r7 != r0) goto L54
            L53:
                return r0
            L54:
                com.disney.wdpro.share_lib.fragment.SharePosterFragment r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.this
                com.disney.wdpro.share_lib.entity.FacilityPosterInfo r7 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.access$getFacilityPosterInfo$p(r7)
                java.lang.String r7 = r7.getPageCategory()
                if (r7 == 0) goto L70
                com.disney.wdpro.share_lib.fragment.SharePosterFragment r6 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.this
                com.disney.wdpro.tangram.TangramEngine r6 = com.disney.wdpro.share_lib.fragment.SharePosterFragment.access$getTangramEngine$p(r6)
                if (r6 != 0) goto L6c
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                goto L6d
            L6c:
                r2 = r6
            L6d:
                r2.refreshCurrentPage(r7)
            L70:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.share_lib.fragment.SharePosterFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SharePosterFragment(FacilityPosterInfo facilityPosterInfo) {
        Intrinsics.checkNotNullParameter(facilityPosterInfo, "facilityPosterInfo");
        this.facilityPosterInfo = facilityPosterInfo;
        this.activityScope = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.share_lib.fragment.SharePosterFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return LifecycleOwnerKt.getLifecycleScope(this.f$0);
            }
        });
    }

    private final LifecycleCoroutineScope getActivityScope() {
        return (LifecycleCoroutineScope) this.activityScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initTangram(Continuation continuation) {
        TangramBuilder.InnerBuilder innerBuilderNewInnerBuilder = TangramBuilder.newInnerBuilder(requireContext());
        this.tangramBuilder = innerBuilderNewInnerBuilder;
        TangramEngine tangramEngine = null;
        if (innerBuilderNewInnerBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramBuilder");
            innerBuilderNewInnerBuilder = null;
        }
        innerBuilderNewInnerBuilder.registerCard("FinderDetailPosterContainer", CompositeCellCard.class);
        TangramBuilder.InnerBuilder innerBuilder = this.tangramBuilder;
        if (innerBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramBuilder");
            innerBuilder = null;
        }
        innerBuilder.registerCell("FinderDetailPosterContainer_T_CELL_COMPOSITE", SharePosterCellWrapper.class, SharePosterView.class);
        TangramBuilder.InnerBuilder innerBuilder2 = this.tangramBuilder;
        if (innerBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramBuilder");
            innerBuilder2 = null;
        }
        innerBuilder2.registerCard("FinderDetailPosterFooter", CompositeCellCard.class);
        TangramBuilder.InnerBuilder innerBuilder3 = this.tangramBuilder;
        if (innerBuilder3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramBuilder");
            innerBuilder3 = null;
        }
        innerBuilder3.registerCell("FinderDetailPosterFooter_T_CELL_COMPOSITE", SharePosterFooterCellWrapper.class, SharePosterFooterView.class);
        TangramBuilder.InnerBuilder innerBuilder4 = this.tangramBuilder;
        if (innerBuilder4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramBuilder");
            innerBuilder4 = null;
        }
        TangramEngine tangramEngineBuild = innerBuilder4.build();
        this.tangramEngine = tangramEngineBuild;
        if (tangramEngineBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
            tangramEngineBuild = null;
        }
        tangramEngineBuild.addClickSupport(getClickEventsSupport());
        TangramEngine tangramEngine2 = this.tangramEngine;
        if (tangramEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
            tangramEngine2 = null;
        }
        tangramEngine2.addTrackSupport(getTrackEventsSupport());
        TangramEngine tangramEngine3 = this.tangramEngine;
        if (tangramEngine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
            tangramEngine3 = null;
        }
        tangramEngine3.register(CoroutinesManager.class, new CoroutinesManagerImp(getActivityScope()));
        TangramEngine tangramEngine4 = this.tangramEngine;
        if (tangramEngine4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
            tangramEngine4 = null;
        }
        FragmentSharePosterLayoutBinding fragmentSharePosterLayoutBinding = this.viewBinding;
        if (fragmentSharePosterLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSharePosterLayoutBinding = null;
        }
        RecyclerView recyclerView = fragmentSharePosterLayoutBinding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        tangramEngine4.bindView(recyclerView);
        TangramEngine tangramEngine5 = this.tangramEngine;
        if (tangramEngine5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
            tangramEngine5 = null;
        }
        tangramEngine5.bindLifecycleOwner(this);
        TangramEngine tangramEngine6 = this.tangramEngine;
        if (tangramEngine6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tangramEngine");
        } else {
            tangramEngine = tangramEngine6;
        }
        return tangramEngine.loadFromCache(continuation);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    public final ClickEventsSupport getClickEventsSupport() {
        ClickEventsSupport clickEventsSupport = this.clickEventsSupport;
        if (clickEventsSupport != null) {
            return clickEventsSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clickEventsSupport");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final RecyclerView getPosterRecyclerView() {
        FragmentSharePosterLayoutBinding fragmentSharePosterLayoutBinding = null;
        if (!isAdded() || !isVisible() || isDetached() || isRemoving()) {
            return null;
        }
        FragmentSharePosterLayoutBinding fragmentSharePosterLayoutBinding2 = this.viewBinding;
        if (fragmentSharePosterLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentSharePosterLayoutBinding = fragmentSharePosterLayoutBinding2;
        }
        return fragmentSharePosterLayoutBinding.recyclerView;
    }

    public final RemoteTangramManger getRemoteTangramManger() {
        RemoteTangramManger remoteTangramManger = this.remoteTangramManger;
        if (remoteTangramManger != null) {
            return remoteTangramManger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteTangramManger");
        return null;
    }

    public final TrackEventsSupport getTrackEventsSupport() {
        TrackEventsSupport trackEventsSupport = this.trackEventsSupport;
        if (trackEventsSupport != null) {
            return trackEventsSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackEventsSupport");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.share_lib.di.ShareUIComponentProvider");
        ((ShareUIComponentProvider) application).getShareUIComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentSharePosterLayoutBinding fragmentSharePosterLayoutBindingInflate = FragmentSharePosterLayoutBinding.inflate(inflater, container, false);
        this.viewBinding = fragmentSharePosterLayoutBindingInflate;
        if (fragmentSharePosterLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentSharePosterLayoutBindingInflate = null;
        }
        RecyclerView root = fragmentSharePosterLayoutBindingInflate.getRoot();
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
        ShareUIUtils.INSTANCE.setSharePosterData(this.facilityPosterInfo);
        BuildersKt__Builders_commonKt.launch$default(getActivityScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void setClickEventsSupport(ClickEventsSupport clickEventsSupport) {
        Intrinsics.checkNotNullParameter(clickEventsSupport, "<set-?>");
        this.clickEventsSupport = clickEventsSupport;
    }

    public final void setRemoteTangramManger(RemoteTangramManger remoteTangramManger) {
        Intrinsics.checkNotNullParameter(remoteTangramManger, "<set-?>");
        this.remoteTangramManger = remoteTangramManger;
    }

    public final void setTrackEventsSupport(TrackEventsSupport trackEventsSupport) {
        Intrinsics.checkNotNullParameter(trackEventsSupport, "<set-?>");
        this.trackEventsSupport = trackEventsSupport;
    }
}
