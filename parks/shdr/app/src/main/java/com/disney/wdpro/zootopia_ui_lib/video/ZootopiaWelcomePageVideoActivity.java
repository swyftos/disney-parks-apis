package com.disney.wdpro.zootopia_ui_lib.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.cache.PreloadManager;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import com.disney.wdpro.media_player_lib.controller.component.ErrorView;
import com.disney.wdpro.media_player_lib.controller.component.GestureView;
import com.disney.wdpro.media_player_lib.controller.component.PrepareView;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.disney.wdpro.media_player_lib.player.VideoViewManager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ZootopiaProfileWelcomePage;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaActivityWelcomePageVideoBinding;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntryManager;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020#H\u0014J\b\u0010'\u001a\u00020#H\u0014J\b\u0010(\u001a\u00020#H\u0014J\b\u0010)\u001a\u00020#H\u0016J\b\u0010*\u001a\u00020#H\u0002J\b\u0010-\u001a\u00020#H\u0002J\b\u0010.\u001a\u00020/H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/video/ZootopiaWelcomePageVideoActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "entryManager", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;", "getEntryManager", "()Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;", "setEntryManager", "(Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntryManager;)V", "zootopiaEntranceHelper", "Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;", "getZootopiaEntranceHelper", "()Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;", "setZootopiaEntranceHelper", "(Lcom/disney/wdpro/zootopia_ui_lib/entrance/ZootopiaEntranceHelper;)V", "navigationEntryProvider", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "getNavigationEntryProvider", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "setNavigationEntryProvider", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaActivityWelcomePageVideoBinding;", "preloadManager", "Lcom/disney/wdpro/media_player_lib/cache/PreloadManager;", "mCurPlayPos", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "onBackPressed", "initView", "mOnStateChangeListener", "Lcom/disney/wdpro/media_player_lib/player/VideoView$OnStateChangeListener;", "onNextStep", "getPlayUrl", "", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaWelcomePageVideoActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public ZootopiaEntryManager entryManager;
    private ZootopiaActivityWelcomePageVideoBinding mBindingView;
    private final int mCurPlayPos;
    private final VideoView.OnStateChangeListener mOnStateChangeListener = new VideoView.SimpleOnStateChangeListener() { // from class: com.disney.wdpro.zootopia_ui_lib.video.ZootopiaWelcomePageVideoActivity$mOnStateChangeListener$1
        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayStateChanged(int playState) {
            if (playState != 5) {
                return;
            }
            this.this$0.onNextStep();
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayerStateChanged(int playerState) {
        }
    };

    @Inject
    public ZootopiaNavigationEntriesProvider navigationEntryProvider;
    private PreloadManager preloadManager;

    @Inject
    public ZootopiaEntranceHelper zootopiaEntranceHelper;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/video/ZootopiaWelcomePageVideoActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ZootopiaWelcomePageVideoActivity.class);
        }
    }

    public static final Intent createIntent(Context context) {
        return INSTANCE.createIntent(context);
    }

    private final String getPlayUrl() {
        String videoUrl;
        ZootopiaProfileWelcomePage zootopiaProfileWelcomePage = getAcpUtils().getZootopiaProfileWelcomePage();
        if (zootopiaProfileWelcomePage == null || (videoUrl = zootopiaProfileWelcomePage.getVideoUrl()) == null) {
            videoUrl = "";
        }
        PreloadManager preloadManager = this.preloadManager;
        String playUrlWithCache = preloadManager != null ? preloadManager.getPlayUrlWithCache(videoUrl) : null;
        return (playUrlWithCache == null || playUrlWithCache.length() == 0) ? videoUrl : playUrlWithCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void initView() {
        this.preloadManager = PreloadManager.getInstance(this);
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding = null;
        if (getIntent() != null) {
            VideoViewManager.instance().setPlayOnMobileNetwork(true);
            String playUrl = getPlayUrl();
            StandardVideoController standardVideoController = new StandardVideoController(this);
            standardVideoController.setEnableOrientation(false);
            PrepareView prepareView = new PrepareView(this);
            Glide.with(this).load(Integer.valueOf(R.drawable.image_mulan_placeholder_loading)).into((ImageView) prepareView.findViewById(R$id.thumb));
            standardVideoController.addControlComponent(prepareView);
            standardVideoController.addControlComponent(new ErrorView(this));
            PreloadManager preloadManager = this.preloadManager;
            if (preloadManager != null) {
                preloadManager.addPreloadTask(playUrl, 0);
            }
            standardVideoController.addControlComponent(new GestureView(this));
            standardVideoController.setCanChangePosition(true);
            standardVideoController.setEnableInNormal(true);
            standardVideoController.setGestureEnabled(false);
            standardVideoController.setAdaptCutout(false);
            ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding2 = this.mBindingView;
            if (zootopiaActivityWelcomePageVideoBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityWelcomePageVideoBinding2 = null;
            }
            zootopiaActivityWelcomePageVideoBinding2.player.setVideoController(standardVideoController);
            ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding3 = this.mBindingView;
            if (zootopiaActivityWelcomePageVideoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityWelcomePageVideoBinding3 = null;
            }
            zootopiaActivityWelcomePageVideoBinding3.player.setUrl(playUrl);
            ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding4 = this.mBindingView;
            if (zootopiaActivityWelcomePageVideoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityWelcomePageVideoBinding4 = null;
            }
            zootopiaActivityWelcomePageVideoBinding4.player.addOnStateChangeListener(this.mOnStateChangeListener);
            ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding5 = this.mBindingView;
            if (zootopiaActivityWelcomePageVideoBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityWelcomePageVideoBinding5 = null;
            }
            zootopiaActivityWelcomePageVideoBinding5.player.setScreenScaleType(3);
            ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding6 = this.mBindingView;
            if (zootopiaActivityWelcomePageVideoBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                zootopiaActivityWelcomePageVideoBinding6 = null;
            }
            zootopiaActivityWelcomePageVideoBinding6.player.start();
        }
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding7 = this.mBindingView;
        if (zootopiaActivityWelcomePageVideoBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaActivityWelcomePageVideoBinding = zootopiaActivityWelcomePageVideoBinding7;
        }
        zootopiaActivityWelcomePageVideoBinding.btnSkip.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.video.ZootopiaWelcomePageVideoActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZootopiaWelcomePageVideoActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(ZootopiaWelcomePageVideoActivity zootopiaWelcomePageVideoActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        zootopiaWelcomePageVideoActivity.onNextStep();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onNextStep() {
        getEntryManager().saveIsFirstEnterZootopia(false);
        this.navigator.navigateTo((NavigationEntry) getNavigationEntryProvider().getZootopiaHomeNavigationEntry());
        finish();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ZootopiaEntryManager getEntryManager() {
        ZootopiaEntryManager zootopiaEntryManager = this.entryManager;
        if (zootopiaEntryManager != null) {
            return zootopiaEntryManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entryManager");
        return null;
    }

    public final ZootopiaNavigationEntriesProvider getNavigationEntryProvider() {
        ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider = this.navigationEntryProvider;
        if (zootopiaNavigationEntriesProvider != null) {
            return zootopiaNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntryProvider");
        return null;
    }

    public final ZootopiaEntranceHelper getZootopiaEntranceHelper() {
        ZootopiaEntranceHelper zootopiaEntranceHelper = this.zootopiaEntranceHelper;
        if (zootopiaEntranceHelper != null) {
            return zootopiaEntranceHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("zootopiaEntranceHelper");
        return null;
    }

    public void onBackPressed() {
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding = this.mBindingView;
        if (zootopiaActivityWelcomePageVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityWelcomePageVideoBinding = null;
        }
        if (zootopiaActivityWelcomePageVideoBinding.player.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(ZootopiaWelcomePageVideoActivity.class, this, savedInstanceState, 56);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding = this.mBindingView;
        if (zootopiaActivityWelcomePageVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityWelcomePageVideoBinding = null;
        }
        zootopiaActivityWelcomePageVideoBinding.player.release();
        PreloadManager preloadManager = this.preloadManager;
        if (preloadManager != null) {
            preloadManager.removeAllPreloadTask();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding = this.mBindingView;
        if (zootopiaActivityWelcomePageVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityWelcomePageVideoBinding = null;
        }
        zootopiaActivityWelcomePageVideoBinding.player.pause();
        PreloadManager preloadManager = this.preloadManager;
        if (preloadManager != null) {
            preloadManager.pausePreload(this.mCurPlayPos, false);
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        ZootopiaActivityWelcomePageVideoBinding zootopiaActivityWelcomePageVideoBinding = this.mBindingView;
        if (zootopiaActivityWelcomePageVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaActivityWelcomePageVideoBinding = null;
        }
        zootopiaActivityWelcomePageVideoBinding.player.resume();
        PreloadManager preloadManager = this.preloadManager;
        if (preloadManager != null) {
            preloadManager.resumePreload(this.mCurPlayPos, false);
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setEntryManager(ZootopiaEntryManager zootopiaEntryManager) {
        Intrinsics.checkNotNullParameter(zootopiaEntryManager, "<set-?>");
        this.entryManager = zootopiaEntryManager;
    }

    public final void setNavigationEntryProvider(ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(zootopiaNavigationEntriesProvider, "<set-?>");
        this.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public final void setZootopiaEntranceHelper(ZootopiaEntranceHelper zootopiaEntranceHelper) {
        Intrinsics.checkNotNullParameter(zootopiaEntranceHelper, "<set-?>");
        this.zootopiaEntranceHelper = zootopiaEntranceHelper;
    }
}
