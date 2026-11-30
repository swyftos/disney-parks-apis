package com.disney.wdpro.hawkeye.ui.hub.manage.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import be.b0;
import be.j;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.dash.dao.t;
import com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import gu.l;
import gu.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pu.b;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\fR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\r0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "Lbe/j;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "f", "(Lbe/j;)V", "g", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a;", t.CONFIG_PROPERTY, "e", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a;)V", "Lpu/b;", "getTabIdentifier", "()Lpu/b;", "", "selected", "setSelected", "(Z)V", "onDetachedFromWindow", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "tabIconLottieAssetView", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "tabIconPlaceholderAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "tabLabelTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a;", "Lbe/b0;", "successListener", "Lbe/b0;", "", "failureListener", "Lcom/airbnb/lottie/r;", "task", "Lcom/airbnb/lottie/r;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMediaTypeTabView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaTypeTabView.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,136:1\n1#2:137\n257#3,2:138\n257#3,2:140\n257#3,2:142\n257#3,2:144\n*S KotlinDebug\n*F\n+ 1 HawkeyeMediaTypeTabView.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView\n*L\n95#1:138,2\n96#1:140,2\n48#1:142,2\n49#1:144,2\n*E\n"})
public final class HawkeyeMediaTypeTabView extends ConstraintLayout {
    public static final int $stable = 8;

    @Nullable
    private Config config;

    @Nullable
    private o crashHelper;

    @NotNull
    private final b0<Throwable> failureListener;

    @NotNull
    private final b0<j> successListener;

    @Nullable
    private LottieAnimationView tabIconLottieAssetView;

    @Nullable
    private MAAssetView tabIconPlaceholderAssetView;

    @Nullable
    private TextView tabLabelTextView;

    @Nullable
    private r<j> task;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a;", "", "Lww/e;", "tabData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a$a;", "placeholderConfig", "<init>", "(Lww/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lww/e;", "b", "()Lww/e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a$a;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        public static final int $stable = 8;

        @NotNull
        private final PlaceholderConfig placeholderConfig;

        @NotNull
        private final HawkeyeMediaTypeTab tabData;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/tab/HawkeyeMediaTypeTabView$a$a;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "placeholder", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactoryProvider", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "c", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "a", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PlaceholderConfig {
            public static final int $stable = 8;

            @NotNull
            private final MADrawableFactoryProvider drawableFactoryProvider;

            @NotNull
            private final MAAssetType placeholder;

            @NotNull
            private final MAAssetTypeRendererFactory rendererFactory;

            public PlaceholderConfig(@NotNull MAAssetType mAAssetType, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADrawableFactoryProvider mADrawableFactoryProvider) {
                Intrinsics.checkNotNullParameter(mAAssetType, "placeholder");
                Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(mADrawableFactoryProvider, "drawableFactoryProvider");
                this.placeholder = mAAssetType;
                this.rendererFactory = mAAssetTypeRendererFactory;
                this.drawableFactoryProvider = mADrawableFactoryProvider;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MADrawableFactoryProvider getDrawableFactoryProvider() {
                return this.drawableFactoryProvider;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getPlaceholder() {
                return this.placeholder;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PlaceholderConfig)) {
                    return false;
                }
                PlaceholderConfig placeholderConfig = (PlaceholderConfig) other;
                return Intrinsics.areEqual(this.placeholder, placeholderConfig.placeholder) && Intrinsics.areEqual(this.rendererFactory, placeholderConfig.rendererFactory) && Intrinsics.areEqual(this.drawableFactoryProvider, placeholderConfig.drawableFactoryProvider);
            }

            public int hashCode() {
                return (((this.placeholder.hashCode() * 31) + this.rendererFactory.hashCode()) * 31) + this.drawableFactoryProvider.hashCode();
            }

            @NotNull
            public String toString() {
                return "PlaceholderConfig(placeholder=" + this.placeholder + ", rendererFactory=" + this.rendererFactory + ", drawableFactoryProvider=" + this.drawableFactoryProvider + ")";
            }
        }

        public Config(@NotNull HawkeyeMediaTypeTab hawkeyeMediaTypeTab, @NotNull PlaceholderConfig placeholderConfig) {
            Intrinsics.checkNotNullParameter(hawkeyeMediaTypeTab, "tabData");
            Intrinsics.checkNotNullParameter(placeholderConfig, "placeholderConfig");
            this.tabData = hawkeyeMediaTypeTab;
            this.placeholderConfig = placeholderConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final PlaceholderConfig getPlaceholderConfig() {
            return this.placeholderConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMediaTypeTab getTabData() {
            return this.tabData;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.tabData, config.tabData) && Intrinsics.areEqual(this.placeholderConfig, config.placeholderConfig);
        }

        public int hashCode() {
            return (this.tabData.hashCode() * 31) + this.placeholderConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(tabData=" + this.tabData + ", placeholderConfig=" + this.placeholderConfig + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public HawkeyeMediaTypeTabView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.successListener = new b0() { // from class: hx.a
            public final void onResult(Object obj) {
                HawkeyeMediaTypeTabView.j(this.a, (j) obj);
            }
        };
        this.failureListener = new b0() { // from class: hx.b
            public final void onResult(Object obj) {
                HawkeyeMediaTypeTabView.h(this.a, (Throwable) obj);
            }
        };
        LayoutInflater.from(context).inflate(n.hawkeye_tab_media_type, (ViewGroup) this, true);
        this.tabIconLottieAssetView = findViewById(l.tabIconLottieAssetView);
        this.tabIconPlaceholderAssetView = findViewById(l.tabIconPlaceholderAssetView);
        this.tabLabelTextView = (TextView) findViewById(l.tabLabelTextView);
        LottieAnimationView lottieAnimationView = this.tabIconLottieAssetView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(0);
        }
    }

    private final void f(j icon) {
        LottieAnimationView lottieAnimationView = this.tabIconLottieAssetView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setComposition(icon);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g() {
        if (this.config != null) {
            if (isSelected()) {
                LottieAnimationView lottieAnimationView = this.tabIconLottieAssetView;
                if (lottieAnimationView != null) {
                    lottieAnimationView.l();
                }
                LottieAnimationView lottieAnimationView2 = this.tabIconLottieAssetView;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.u();
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView3 = this.tabIconLottieAssetView;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.l();
            }
            LottieAnimationView lottieAnimationView4 = this.tabIconLottieAssetView;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setProgress(0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(HawkeyeMediaTypeTabView hawkeyeMediaTypeTabView, Throwable th) {
        o oVar = hawkeyeMediaTypeTabView.crashHelper;
        if (oVar != null) {
            oVar.recordHandledException(new Exception(th));
        }
        hawkeyeMediaTypeTabView.i();
    }

    private final void i() {
        Config.PlaceholderConfig placeholderConfig;
        Config config = this.config;
        if (config == null || (placeholderConfig = config.getPlaceholderConfig()) == null) {
            return;
        }
        MAAssetView mAAssetView = this.tabIconPlaceholderAssetView;
        if (mAAssetView != null) {
            mAAssetView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.tabIconLottieAssetView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        MAAssetView mAAssetView2 = this.tabIconPlaceholderAssetView;
        if (mAAssetView2 != null) {
            mAAssetView2.configure(new MAAssetView.MAAssetViewConfig(placeholderConfig.getRendererFactory(), (MADrawable) null, placeholderConfig.getDrawableFactoryProvider(), 2, (DefaultConstructorMarker) null));
        }
        MAAssetView mAAssetView3 = this.tabIconPlaceholderAssetView;
        if (mAAssetView3 != null) {
            mAAssetView3.drawAsset(placeholderConfig.getPlaceholder());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(HawkeyeMediaTypeTabView hawkeyeMediaTypeTabView, j jVar) {
        LottieAnimationView lottieAnimationView = hawkeyeMediaTypeTabView.tabIconLottieAssetView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        MAAssetView mAAssetView = hawkeyeMediaTypeTabView.tabIconPlaceholderAssetView;
        if (mAAssetView != null) {
            mAAssetView.setVisibility(8);
        }
        Intrinsics.checkNotNull(jVar);
        hawkeyeMediaTypeTabView.f(jVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(@NotNull Config config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, t.CONFIG_PROPERTY);
        this.config = config;
        MAAssetType.MALottieAsset.MANetworkLottieAsset tabIconLottie = config.getTabData().getTabIconLottie();
        if (tabIconLottie instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            this.task = v.J(getContext(), tabIconLottie.getUrl()).d(this.successListener).c(this.failureListener);
        } else if (tabIconLottie instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
            this.task = v.F(getContext(), ((MAAssetType.MALottieAsset.MALocalLottieAsset) tabIconLottie).getResourceId()).d(this.successListener).c(this.failureListener);
        } else {
            if (tabIconLottie != null) {
                throw new NoWhenBranchMatchedException();
            }
            o oVar = this.crashHelper;
            if (oVar != null) {
                oVar.recordHandledException(new IllegalStateException("No asset tab was provided for " + config.getTabData().getId().getValue() + ", defaulting to placeholder"));
            }
            i();
        }
        TextView textView = this.tabLabelTextView;
        if (textView != null) {
            textView.setText(config.getTabData().getTabTitle().getText());
        }
        String accessibilityText = config.getTabData().getTabTitle().getAccessibilityText();
        if (accessibilityText.length() <= 0) {
            accessibilityText = null;
        }
        if (accessibilityText != null) {
            setContentDescription(accessibilityText);
        }
    }

    @Nullable
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @Nullable
    public final b getTabIdentifier() {
        HawkeyeMediaTypeTab tabData;
        Config config = this.config;
        if (config == null || (tabData = config.getTabData()) == null) {
            return null;
        }
        return tabData.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        r rVarK;
        r<j> rVar = this.task;
        if (rVar != null && (rVarK = rVar.k(this.successListener)) != null) {
            rVarK.j(this.failureListener);
        }
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public final void setCrashHelper(@Nullable o oVar) {
        this.crashHelper = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelected(boolean selected) {
        super/*android.view.View*/.setSelected(selected);
        g();
    }

    public /* synthetic */ HawkeyeMediaTypeTabView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
