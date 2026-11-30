package com.disney.wdpro.media_player_lib.banner.controller;

import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.support.util.AccessibilityUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TimingSwitchController implements BannerController {
    private BaseBanner<?> banner;
    private final long interval;
    private boolean isPause = true;
    private Job timerJob = JobKt__JobKt.Job$default(null, 1, null);

    /* JADX INFO: renamed from: com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController$startNewJob$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TimingSwitchController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:12:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0029
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2a
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                kotlin.ResultKt.throwOnFailure(r6)
            L1b:
                com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController r6 = com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController.this
                long r3 = com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController.access$getInterval$p(r6)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
                if (r6 != r0) goto L2a
                return r0
            L2a:
                com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController r6 = com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController.this
                com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController.access$switch(r6)
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public TimingSwitchController(long j) {
        this.interval = j;
    }

    private final void cancelJob() {
        Job.DefaultImpls.cancel$default(this.timerJob, null, 1, null);
    }

    private final void goNextPosition() {
        ViewPager2 currentPageView2;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (currentPageView2 = baseBanner.getCurrentPageView2()) == null) {
            return;
        }
        int currentItem = currentPageView2.getCurrentItem();
        RecyclerView.Adapter adapter = currentPageView2.getAdapter();
        int currentItem2 = currentItem < (adapter != null ? adapter.getItemCount() : 1) - 1 ? currentPageView2.getCurrentItem() + 1 : 0;
        BaseBanner<?> baseBanner2 = this.banner;
        if (baseBanner2 != null) {
            BaseBanner.setCurrentItemSmart$default(baseBanner2, currentItem2, 600L, new LinearOutSlowInInterpolator(), 0, 8, null);
        }
    }

    private final Job startNewJob() {
        LifecycleOwner lifecycleOwner;
        if (this.isPause) {
            return JobKt__JobKt.Job$default(null, 1, null);
        }
        if (this.timerJob.isActive()) {
            Job.DefaultImpls.cancel$default(this.timerJob, null, 1, null);
        }
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (lifecycleOwner = baseBanner.getLifecycleOwner()) == null) {
            return JobKt__JobKt.Job$default(null, 1, null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), BannerUtils.INSTANCE.getExceptionHandler(), null, new AnonymousClass1(null), 2, null);
        this.timerJob = jobLaunch$default;
        return jobLaunch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public final void m2330switch() {
        LifecycleOwner lifecycleOwner;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (lifecycleOwner = baseBanner.getLifecycleOwner()) == null || !lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        goNextPosition();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        banner.getRecyclerView().post(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.controller.TimingSwitchController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.start();
            }
        });
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStart() {
        this.timerJob = startNewJob();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStop() {
        cancelJob();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        this.banner = null;
        Job.DefaultImpls.cancel$default(this.timerJob, null, 1, null);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        cancelJob();
        this.timerJob = startNewJob();
    }

    public final void start() {
        BaseBanner<?> baseBanner = this.banner;
        if (AccessibilityUtil.getInstance(baseBanner != null ? baseBanner.getContext() : null).isAccessibilityService()) {
            return;
        }
        this.isPause = false;
        this.timerJob = startNewJob();
    }
}
