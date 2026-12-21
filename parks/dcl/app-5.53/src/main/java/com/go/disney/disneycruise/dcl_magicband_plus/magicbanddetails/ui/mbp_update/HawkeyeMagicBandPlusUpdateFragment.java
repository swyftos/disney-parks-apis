package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.default.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$color;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.R$style;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.model.HawkeyeTextWithIcon;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.adapter.HawkeyeMbpUpdateTroubleshootingAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.adapter.HawkeyeTroubleshootItemDelegateAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeFourStepLoaderStep;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateMainCta;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateScreenState;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.widget.HeaderView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ³\u00012\u00020\u00012\u00020\u0002:\u0002³\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020\u0005*\u000200H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00106\u001a\u00020\u0005*\u0002032\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u001b\u0010:\u001a\u00020\u0005*\u0002032\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J!\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020>H\u0003¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020@2\u0006\u0010=\u001a\u00020<H\u0003¢\u0006\u0004\bC\u0010DJ\u001b\u0010G\u001a\u00020\u0005*\u00020E2\u0006\u0010F\u001a\u00020>H\u0002¢\u0006\u0004\bG\u0010HJ-\u0010O\u001a\u0004\u0018\u00010\u00072\u0006\u0010J\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ!\u0010Q\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\u00052\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR(\u0010q\u001a\b\u0012\u0004\u0012\u00020p0o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R(\u0010\u0081\u0001\u001a\u00020U8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010XR \u0010\u008a\u0001\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009b\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009b\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¢\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¢\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010\u009d\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¢\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u009d\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¢\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001¨\u0006´\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "<init>", "()V", "", "initDependencyInjection", "Landroid/view/View;", "view", "initViews", "(Landroid/view/View;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "updateConfiguration", "initViewModel", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "state", "handleStepsSateData", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "handleUiSateData", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;)V", "addScreenOnFlags", "clearScreenOnFlags", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$FindingBand;", "showFindingBandLoader", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$FindingBand;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable;", "changeToUpdateAvailableState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "setUpdateAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "updateScreenWithLoading", "updateScreenWithConnectionSuccess", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$GeneralErrorState;", "updateScreenWithGeneralError", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$GeneralErrorState;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateInProgress;", "updateScreenWithUpdateInProgress", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateInProgress;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Troubleshoot;", "showTroubleshootingGuide", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$Troubleshoot;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateSucceeded;", "updateScreenWithSuccessfulUpdate", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateSucceeded;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;", "updateMainCta", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateMainCta;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "asset", "setAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;)V", "", "toProgress", "animateToProgress", "(Lcom/airbnb/lottie/LottieAnimationView;F)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "textWithIcon", "", "batteryIssue", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getConfigurationForWarningMessage", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Z)Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getConfigurationForErrorMessage", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;)Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "isEnabled", "enableNavigation", "(Lcom/disney/wdpro/support/widget/SnowballHeader;Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getCurrentState", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/go/disney/disneycruise/widget/HeaderView;", OnBoardMetricsAnalyticsConstants.HEADER, "setHeader", "(Lcom/go/disney/disneycruise/widget/HeaderView;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "getDrawableFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "setDrawableFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionTransformer$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "getAnalytics$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "setAnalytics$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "headerView", "Lcom/go/disney/disneycruise/widget/HeaderView;", "getHeaderView", "()Lcom/go/disney/disneycruise/widget/HeaderView;", "setHeaderView", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateViewModel;", "viewModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeMbpUpdateTroubleshootingAdapter;", "troubleShootingAdapter", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/adapter/HawkeyeMbpUpdateTroubleshootingAdapter;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Landroidx/recyclerview/widget/RecyclerView;", "troubleshootingGuideRv", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "mbpUpdateFailedAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "informationMessage", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layoutProgress", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mbpUpdateLoadingLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "normalViewGroup", "connectionLoaderLayout", "Landroid/widget/TextView;", "textViewFindingBand", "Landroid/widget/TextView;", "mbPlusUpdateTitleTv", "mbpIdTv", "mbpReleaseNotesTv", "updateStepTv", "loaderUpdateLottie", "estimatedTimeTv", "Landroid/widget/Button;", "mbPlusUpdateCta", "Landroid/widget/Button;", "mbpUpdateLottieView", "loadingTv", "Landroid/animation/ValueAnimator;", "progressAnimation", "Landroid/animation/ValueAnimator;", "previousProgress", "F", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusUpdateFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusUpdateFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,561:1\n257#2,2:562\n257#2,2:564\n257#2,2:566\n257#2,2:568\n257#2,2:570\n257#2,2:572\n257#2,2:574\n257#2,2:576\n257#2,2:578\n257#2,2:580\n257#2,2:582\n257#2,2:584\n257#2,2:586\n257#2,2:588\n257#2,2:590\n257#2,2:592\n257#2,2:594\n257#2,2:596\n257#2,2:598\n257#2,2:600\n257#2,2:602\n257#2,2:604\n255#2:606\n257#2,2:607\n257#2,2:609\n257#2,2:611\n257#2,2:613\n255#2,4:615\n257#2,2:619\n257#2,2:621\n257#2,2:623\n257#2,2:625\n257#2,2:627\n257#2,2:633\n257#2,2:635\n257#2,2:637\n255#2,4:639\n1557#3:629\n1628#3,3:630\n10#4,3:643\n13#4:647\n10#5:646\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusUpdateFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment\n*L\n214#1:562,2\n253#1:564,2\n256#1:566,2\n257#1:568,2\n258#1:570,2\n259#1:572,2\n273#1:574,2\n277#1:576,2\n283#1:578,2\n290#1:580,2\n293#1:582,2\n294#1:584,2\n301#1:586,2\n302#1:588,2\n303#1:590,2\n304#1:592,2\n306#1:594,2\n311#1:596,2\n312#1:598,2\n313#1:600,2\n318#1:602,2\n326#1:604,2\n329#1:606\n330#1:607,2\n332#1:609,2\n340#1:611,2\n341#1:613,2\n349#1:615,4\n363#1:619,2\n366#1:621,2\n367#1:623,2\n368#1:625,2\n371#1:627,2\n411#1:633,2\n414#1:635,2\n415#1:637,2\n425#1:639,4\n389#1:629\n389#1:630,3\n91#1:643,3\n91#1:647\n91#1:646\n*E\n"})
public final class HawkeyeMagicBandPlusUpdateFragment extends Fragment implements MATextViewExtensions, TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static HawkeyeMagicBandPlusUpdateFragment instance;
    public Trace _nr_trace;

    @Inject
    public ManagementOptionsAnalytics analytics;
    private MABannerFactory bannerFactory;
    private ConstraintLayout connectionLoaderLayout;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MADrawableFactoryProvider drawableFactory;
    private TextView estimatedTimeTv;
    public HeaderView headerView;
    private MAWarningView informationMessage;
    private ConstraintLayout layoutProgress;
    private LottieAnimationView loaderUpdateLottie;
    private TextView loadingTv;
    private Button mbPlusUpdateCta;
    private TextView mbPlusUpdateTitleTv;
    private TextView mbpIdTv;
    private TextView mbpReleaseNotesTv;
    private MAAssetView mbpUpdateFailedAssetView;
    private LottieAnimationView mbpUpdateLoadingLottieView;
    private LottieAnimationView mbpUpdateLottieView;
    private ConstraintLayout normalViewGroup;
    private float previousProgress;
    private ValueAnimator progressAnimation;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    private SnowballHeader snowballHeader;
    private TextView textViewFindingBand;
    private RecyclerView troubleshootingGuideRv;
    private TextView updateStepTv;

    @Inject
    public MAViewModelFactory<HawkeyeMagicBandPlusUpdateViewModel> viewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return HawkeyeMagicBandPlusUpdateFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final HawkeyeMbpUpdateTroubleshootingAdapter troubleShootingAdapter = new HawkeyeMbpUpdateTroubleshootingAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(HawkeyeTroubleshootItemDelegateAdapter.INSTANCE.getVIEW_TYPE()), new HawkeyeTroubleshootItemDelegateAdapter())}));

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeFourStepLoaderStep.values().length];
            try {
                iArr[HawkeyeFourStepLoaderStep.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeFourStepLoaderStep.INSTALLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeFourStepLoaderStep.APPLYING_AND_RESTARTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeFourStepLoaderStep.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void setTextAndContentDescription(TextView textView, TextWithAccessibility textWithAccessibility) {
        MATextViewExtensions.DefaultImpls.setTextAndContentDescription(this, textView, textWithAccessibility);
    }

    public final MAViewModelFactory<HawkeyeMagicBandPlusUpdateViewModel> getViewModelFactory$dcl_magicband_plus_release() {
        MAViewModelFactory<HawkeyeMagicBandPlusUpdateViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final MAAssetTypeRendererFactory getRendererFactory$dcl_magicband_plus_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer$dcl_magicband_plus_release() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    public final ManagementOptionsAnalytics getAnalytics$dcl_magicband_plus_release() {
        ManagementOptionsAnalytics managementOptionsAnalytics = this.analytics;
        if (managementOptionsAnalytics != null) {
            return managementOptionsAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final HeaderView getHeaderView() {
        HeaderView headerView = this.headerView;
        if (headerView != null) {
            return headerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerView");
        return null;
    }

    public final void setHeaderView(HeaderView headerView) {
        Intrinsics.checkNotNullParameter(headerView, "<set-?>");
        this.headerView = headerView;
    }

    private final HawkeyeMagicBandPlusUpdateViewModel getViewModel() {
        return (HawkeyeMagicBandPlusUpdateViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMagicBandPlusUpdateViewModel viewModel_delegate$lambda$0(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment) {
        return (HawkeyeMagicBandPlusUpdateViewModel) ViewModelProviders.of(hawkeyeMagicBandPlusUpdateFragment, hawkeyeMagicBandPlusUpdateFragment.getViewModelFactory$dcl_magicband_plus_release()).get(HawkeyeMagicBandPlusUpdateViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMagicBandPlusUpdateFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMagicBandPlusUpdateFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.hawkeye_fragment_mbp_update, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        this.snowballHeader = activity != null ? (SnowballHeader) activity.findViewById(R$id.toolbar) : null;
        Bundle arguments = getArguments();
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams = arguments != null ? (HawkeyeUpdateScreenParams) arguments.getParcelable("UPDATE_CONFIG_ARG_KEY") : null;
        HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams2 = hawkeyeUpdateScreenParams != null ? hawkeyeUpdateScreenParams : null;
        if (hawkeyeUpdateScreenParams2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.bannerFactory = new MADefaultBannerFactory(fragmentActivityRequireActivity, requireActivity().getLifecycle());
        initDependencyInjection();
        initViews(view);
        initViewModel(hawkeyeUpdateScreenParams2);
    }

    private final void initDependencyInjection() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider");
        ((ManagementOptionComponentProvider) application).getManagementOptionComponent().inject(this);
    }

    private final void initViews(View view) {
        this.troubleshootingGuideRv = view.findViewById(R$id.troubleshootingGuideRv);
        this.mbpUpdateFailedAssetView = view.findViewById(R$id.mbpUpdateFailedAssetView);
        this.informationMessage = view.findViewById(R$id.informationMessage);
        this.layoutProgress = view.findViewById(R$id.layoutProgress);
        this.mbpUpdateLoadingLottieView = view.findViewById(R$id.mbpUpdateLoadingLottieView);
        this.normalViewGroup = view.findViewById(R$id.normalViewGroup);
        this.connectionLoaderLayout = view.findViewById(R$id.connectionLoaderLayout);
        this.textViewFindingBand = (TextView) view.findViewById(R$id.textViewFindingBand);
        this.mbPlusUpdateTitleTv = (TextView) view.findViewById(R$id.mbPlusUpdateTitleTv);
        this.mbpIdTv = (TextView) view.findViewById(R$id.mbpIdTv);
        this.mbpReleaseNotesTv = (TextView) view.findViewById(R$id.mbpReleaseNotesTv);
        this.updateStepTv = (TextView) view.findViewById(R$id.updateStepTv);
        this.loaderUpdateLottie = view.findViewById(R$id.loaderUpdateLottie);
        this.estimatedTimeTv = (TextView) view.findViewById(R$id.estimatedTimeTv);
        this.mbPlusUpdateCta = (Button) view.findViewById(R$id.mbPlusUpdateCta);
        this.mbpUpdateLottieView = view.findViewById(R$id.mbpUpdateLottieView);
        this.loadingTv = (TextView) view.findViewById(R$id.loadingTv);
        RecyclerView recyclerView = this.troubleshootingGuideRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.troubleShootingAdapter);
        }
        RecyclerView recyclerView2 = this.troubleshootingGuideRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        MAAssetView mAAssetView = this.mbpUpdateFailedAssetView;
        if (mAAssetView != null) {
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(getRendererFactory$dcl_magicband_plus_release(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$initViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<HawkeyeMbpUpdateScreenState, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, HawkeyeMagicBandPlusUpdateFragment.class, "handleUiSateData", "handleUiSateData(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((HawkeyeMbpUpdateScreenState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(HawkeyeMbpUpdateScreenState hawkeyeMbpUpdateScreenState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateScreenState, "p0");
            ((HawkeyeMagicBandPlusUpdateFragment) ((CallableReference) this).receiver).handleUiSateData(hawkeyeMbpUpdateScreenState);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$initViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<HawkeyeFourStepLoaderStep, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, HawkeyeMagicBandPlusUpdateFragment.class, "handleStepsSateData", "handleStepsSateData(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((HawkeyeFourStepLoaderStep) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep) {
            ((HawkeyeMagicBandPlusUpdateFragment) ((CallableReference) this).receiver).handleStepsSateData(hawkeyeFourStepLoaderStep);
        }
    }

    private final void initViewModel(HawkeyeUpdateScreenParams updateConfiguration) {
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new HawkeyeMagicBandPlusUpdateFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
        getViewModel().getUpdateStepState().observe(getViewLifecycleOwner(), new HawkeyeMagicBandPlusUpdateFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        getViewModel().initialize(updateConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStepsSateData(HawkeyeFourStepLoaderStep state) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2 = this.layoutProgress;
        if (constraintLayout2 != null) {
            constraintLayout2.setScreenReaderFocusable(true);
        }
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            ConstraintLayout constraintLayout3 = this.layoutProgress;
            if (constraintLayout3 != null) {
                constraintLayout3.setContentDescription(getString(R$string.accessibility_update_progress_downloading));
            }
        } else if (i == 2) {
            ConstraintLayout constraintLayout4 = this.layoutProgress;
            if (constraintLayout4 != null) {
                constraintLayout4.setContentDescription(getString(R$string.accessibility_update_progress_installing));
            }
        } else if (i == 3) {
            ConstraintLayout constraintLayout5 = this.layoutProgress;
            if (constraintLayout5 != null) {
                constraintLayout5.setContentDescription(getString(R$string.accessibility_update_progress_applying));
            }
        } else if (i == 4 && (constraintLayout = this.layoutProgress) != null) {
            constraintLayout.setContentDescription(getString(R$string.accessibility_update_progress_completed));
        }
        ConstraintLayout constraintLayout6 = this.layoutProgress;
        if (constraintLayout6 != null) {
            constraintLayout6.sendAccessibilityEvent(8);
        }
    }

    public final HawkeyeMbpUpdateScreenState getCurrentState() {
        return (HawkeyeMbpUpdateScreenState) getViewModel().getScreenState().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleUiSateData(HawkeyeMbpUpdateScreenState state) throws NoWhenBranchMatchedException {
        if (state instanceof HawkeyeMbpUpdateScreenState.UpdateAvailable) {
            changeToUpdateAvailableState((HawkeyeMbpUpdateScreenState.UpdateAvailable) state);
            return;
        }
        if (state instanceof HawkeyeMbpUpdateScreenState.Loading) {
            updateScreenWithLoading();
            return;
        }
        if (state instanceof HawkeyeMbpUpdateScreenState.ConnectionSuccessState) {
            updateScreenWithConnectionSuccess();
            return;
        }
        if (state instanceof HawkeyeMbpUpdateScreenState.UpdateInProgress) {
            addScreenOnFlags();
            updateScreenWithUpdateInProgress((HawkeyeMbpUpdateScreenState.UpdateInProgress) state);
            return;
        }
        if (state instanceof HawkeyeMbpUpdateScreenState.UpdateSucceeded) {
            MAWarningView mAWarningView = this.informationMessage;
            if (mAWarningView != null) {
                mAWarningView.setVisibility(8);
            }
            clearScreenOnFlags();
            updateScreenWithSuccessfulUpdate((HawkeyeMbpUpdateScreenState.UpdateSucceeded) state);
            return;
        }
        if (state instanceof HawkeyeMbpUpdateScreenState.Troubleshoot) {
            clearScreenOnFlags();
            showTroubleshootingGuide((HawkeyeMbpUpdateScreenState.Troubleshoot) state);
        } else if (state instanceof HawkeyeMbpUpdateScreenState.FindingBand) {
            clearScreenOnFlags();
            showFindingBandLoader((HawkeyeMbpUpdateScreenState.FindingBand) state);
        } else {
            if (!(state instanceof HawkeyeMbpUpdateScreenState.GeneralErrorState)) {
                throw new NoWhenBranchMatchedException();
            }
            clearScreenOnFlags();
            updateScreenWithGeneralError((HawkeyeMbpUpdateScreenState.GeneralErrorState) state);
        }
    }

    private final void addScreenOnFlags() {
        requireActivity().getWindow().addFlags(128);
        requireActivity().setTurnScreenOn(true);
        requireActivity().setShowWhenLocked(true);
        Object systemService = requireActivity().getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        ((KeyguardManager) systemService).requestDismissKeyguard(requireActivity(), null);
    }

    private final void clearScreenOnFlags() {
        requireActivity().getWindow().clearFlags(128);
        requireActivity().setTurnScreenOn(false);
        requireActivity().setShowWhenLocked(false);
    }

    private final void showFindingBandLoader(HawkeyeMbpUpdateScreenState.FindingBand state) {
        LottieAnimationView lottieAnimationView = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
        MAWarningView mAWarningView = this.informationMessage;
        if (mAWarningView != null) {
            mAWarningView.setVisibility(8);
        }
        RecyclerView recyclerView = this.troubleshootingGuideRv;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.normalViewGroup;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.connectionLoaderLayout;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        TextView textView = this.textViewFindingBand;
        if (textView != null) {
            textView.setText(state.getLoaderText().getText());
        }
        ConstraintLayout constraintLayout3 = this.connectionLoaderLayout;
        if (constraintLayout3 != null) {
            constraintLayout3.setContentDescription(state.getLoaderText().getAccessibilityText());
        }
        updateMainCta(state.getMainCtaText());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void changeToUpdateAvailableState(HawkeyeMbpUpdateScreenState.UpdateAvailable state) throws NoWhenBranchMatchedException {
        MAWarningView.Config configurationForWarningMessage;
        HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation problemInformation = state.getProblemInformation();
        if (problemInformation != null) {
            if (problemInformation.getIsError()) {
                configurationForWarningMessage = getConfigurationForErrorMessage(problemInformation.getContent());
            } else {
                configurationForWarningMessage = getConfigurationForWarningMessage(problemInformation.getContent(), true);
            }
            MAWarningView mAWarningView = this.informationMessage;
            if (mAWarningView != null) {
                mAWarningView.setConfig(configurationForWarningMessage);
            }
            MAWarningView mAWarningView2 = this.informationMessage;
            if (mAWarningView2 != null) {
                mAWarningView2.setVisibility(0);
            }
            SnowballHeader snowballHeader = this.snowballHeader;
            if (snowballHeader != null) {
                enableNavigation(snowballHeader, true);
            }
            getHeaderView().setUpNavigationButtonClickable(true);
        }
        LottieAnimationView lottieAnimationView = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        TextView textView = this.mbPlusUpdateTitleTv;
        if (textView != null) {
            setTextAndContentDescription(textView, state.getUpdateAvailableHeader());
        }
        TextView textView2 = this.mbpIdTv;
        if (textView2 != null) {
            setTextAndContentDescription(textView2, state.getMbpIdText());
        }
        TextView textView3 = this.mbpReleaseNotesTv;
        if (textView3 != null) {
            setTextAndContentDescription(textView3, state.getReleaseNotes());
        }
        setUpdateAsset(state.getMbpAsset());
        TextView textView4 = this.updateStepTv;
        if (textView4 != null) {
            textView4.setText((CharSequence) null);
        }
        LottieAnimationView lottieAnimationView2 = this.loaderUpdateLottie;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(8);
        }
        TextView textView5 = this.estimatedTimeTv;
        if (textView5 != null) {
            setTextAndContentDescription(textView5, state.getUpdateInformation());
        }
        updateMainCta(state.getMainCtaText());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setUpdateAsset(MAAssetType mbpAsset) throws NoWhenBranchMatchedException {
        if (mbpAsset instanceof MAAssetType.MALottieAsset) {
            LottieAnimationView lottieAnimationView = this.mbpUpdateLottieView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = this.mbpUpdateLottieView;
            if (lottieAnimationView2 != null) {
                setAnimation(lottieAnimationView2, (MAAssetType.MALottieAsset) mbpAsset);
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView3 = this.mbpUpdateLottieView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setVisibility(8);
        }
        MAAssetView mAAssetView = this.mbpUpdateFailedAssetView;
        if (mAAssetView != null) {
            mAAssetView.setVisibility(0);
        }
        MAAssetView mAAssetView2 = this.mbpUpdateFailedAssetView;
        if (mAAssetView2 != null) {
            mAAssetView2.drawAsset(mbpAsset);
        }
    }

    private final void updateScreenWithLoading() {
        LottieAnimationView lottieAnimationView = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView == null || lottieAnimationView.isAnimating()) {
            return;
        }
        MAWarningView mAWarningView = this.informationMessage;
        if (mAWarningView != null) {
            mAWarningView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        TextView textView = this.loadingTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        MAAssetView mAAssetView = this.mbpUpdateFailedAssetView;
        if (mAAssetView != null) {
            mAAssetView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView3 = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
        Button button = this.mbPlusUpdateCta;
        if (button != null) {
            button.setVisibility(8);
        }
    }

    private final void updateScreenWithConnectionSuccess() {
        LottieAnimationView lottieAnimationView = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        TextView textView = this.loadingTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Button button = this.mbPlusUpdateCta;
        if (button != null) {
            button.setVisibility(0);
        }
    }

    private final void updateScreenWithGeneralError(HawkeyeMbpUpdateScreenState.GeneralErrorState state) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = this.mbpUpdateLoadingLottieView) != null) {
            lottieAnimationView.setVisibility(8);
        }
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
            mABannerFactory = null;
        }
        mABannerFactory.showBanner(state.getBannerConfig());
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateScreenWithUpdateInProgress(HawkeyeMbpUpdateScreenState.UpdateInProgress state) throws NoWhenBranchMatchedException {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3 = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setVisibility(8);
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, false);
        }
        getHeaderView().setUpNavigationButtonClickable(false);
        MAWarningView mAWarningView = this.informationMessage;
        if (mAWarningView != null && mAWarningView.getVisibility() == 0 && state.getProblemInformation() == null) {
            MAWarningView mAWarningView2 = this.informationMessage;
            if (mAWarningView2 != null) {
                mAWarningView2.setVisibility(8);
            }
        } else if (state.getProblemInformation() != null) {
            MAWarningView mAWarningView3 = this.informationMessage;
            if (mAWarningView3 != null) {
                mAWarningView3.setVisibility(0);
            }
            MAWarningView mAWarningView4 = this.informationMessage;
            if (mAWarningView4 != null) {
                mAWarningView4.setConfig(getConfigurationForWarningMessage$default(this, state.getProblemInformation(), false, 2, null));
            }
        }
        TextView textView = this.mbPlusUpdateTitleTv;
        if (textView != null) {
            setTextAndContentDescription(textView, state.getUpdateAvailableHeader());
        }
        TextView textView2 = this.mbpIdTv;
        if (textView2 != null) {
            setTextAndContentDescription(textView2, state.getMbpIdText());
        }
        TextView textView3 = this.mbpReleaseNotesTv;
        if (textView3 != null) {
            setTextAndContentDescription(textView3, state.getReleaseNotes());
        }
        LottieAnimationView lottieAnimationView4 = this.mbpUpdateLottieView;
        if (lottieAnimationView4 != null && !lottieAnimationView4.isAnimating()) {
            LottieAnimationView lottieAnimationView5 = this.mbpUpdateLottieView;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.setVisibility(0);
            }
            MAAssetView mAAssetView = this.mbpUpdateFailedAssetView;
            if (mAAssetView != null) {
                mAAssetView.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView6 = this.mbpUpdateLottieView;
            if (lottieAnimationView6 != null) {
                MAAssetType mbpAsset = state.getMbpAsset();
                Intrinsics.checkNotNull(mbpAsset, "null cannot be cast to non-null type com.disney.wdpro.ma.support.assets.MAAssetType.MALottieAsset");
                setAnimation(lottieAnimationView6, (MAAssetType.MALottieAsset) mbpAsset);
            }
            LottieAnimationView lottieAnimationView7 = this.mbpUpdateLottieView;
            if (lottieAnimationView7 != null) {
                lottieAnimationView7.playAnimation();
            }
            LottieAnimationView lottieAnimationView8 = this.mbpUpdateLottieView;
            if (lottieAnimationView8 != null) {
                lottieAnimationView8.setRepeatCount(-1);
            }
        }
        TextView textView4 = this.updateStepTv;
        if (textView4 != null) {
            setTextAndContentDescription(textView4, state.getLoadingStage().getTextWithAccessibility());
        }
        LottieAnimationView lottieAnimationView9 = this.loaderUpdateLottie;
        if (lottieAnimationView9 != null && lottieAnimationView9.getVisibility() != 0 && (lottieAnimationView2 = this.loaderUpdateLottie) != null) {
            lottieAnimationView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView10 = this.loaderUpdateLottie;
        if (lottieAnimationView10 != null && !lottieAnimationView10.isAnimating() && (lottieAnimationView = this.loaderUpdateLottie) != null) {
            setAnimation(lottieAnimationView, state.getLoadingStage().getLottieAsset());
        }
        LottieAnimationView lottieAnimationView11 = this.loaderUpdateLottie;
        if (lottieAnimationView11 != null) {
            animateToProgress(lottieAnimationView11, state.getLoadingStage().getProgress() / 100);
        }
        TextView textView5 = this.estimatedTimeTv;
        if (textView5 != null) {
            setTextAndContentDescription(textView5, state.getEstimatedTimeText());
        }
        updateMainCta(state.getMainCtaText());
        Button button = this.mbPlusUpdateCta;
        if (button != null) {
            String string = getString(R$string.accessibility_update_progress_button);
            Button button2 = this.mbPlusUpdateCta;
            button.setContentDescription(string + " " + ((Object) (button2 != null ? button2.getText() : null)));
        }
    }

    private final void showTroubleshootingGuide(HawkeyeMbpUpdateScreenState.Troubleshoot state) {
        getAnalytics$dcl_magicband_plus_release().trackUpdateErrorMagicBandsAction(state.getErrorMessage().getText().getText());
        LottieAnimationView lottieAnimationView = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
        ConstraintLayout constraintLayout = this.connectionLoaderLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.normalViewGroup;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.troubleshootingGuideRv;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        MAWarningView mAWarningView = this.informationMessage;
        if (mAWarningView != null) {
            mAWarningView.setConfig(getConfigurationForErrorMessage(state.getErrorMessage()));
        }
        MAWarningView mAWarningView2 = this.informationMessage;
        if (mAWarningView2 != null) {
            mAWarningView2.setVisibility(0);
        }
        HawkeyeTroubleshootItemDelegateAdapter.TextType.ConfigurableText configurableText = new HawkeyeTroubleshootItemDelegateAdapter.TextType.ConfigurableText(new MATextStyleConfig(TextWithAccessibility.Companion.empty(), Integer.valueOf(R$style.HawkeyeTroubleshootingGuideLink), new MATextStyleConfig.PaddingConfig(getDimensionTransformer$dcl_magicband_plus_release(), new MAPadding(new MADimensionSpec.MADimensionInDp(16.0f), (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), 2, (DefaultConstructorMarker) null))), null, 2, null);
        List<TextWithAccessibility> bullets = state.getBullets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bullets, 10));
        for (TextWithAccessibility textWithAccessibility : bullets) {
            SpannableString spannableString = new SpannableString(textWithAccessibility.getText());
            spannableString.setSpan(new BulletSpan(MathKt.roundToInt(getResources().getDimension(R.dimen.margin_medium))), 0, textWithAccessibility.getText().length(), 17);
            arrayList.add(new HawkeyeTroubleshootItemDelegateAdapter.TextType.SpannableText(spannableString, textWithAccessibility.getAccessibilityText(), R$style.TWDCFont_Roman_B3_HawkeyeSlate900, null, 8, null));
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(configurableText);
        this.troubleShootingAdapter.submitList(CollectionsKt.toList(mutableList));
        updateMainCta(state.getMainCtaText());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateScreenWithSuccessfulUpdate(HawkeyeMbpUpdateScreenState.UpdateSucceeded state) throws NoWhenBranchMatchedException {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3 = this.mbpUpdateLoadingLottieView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setVisibility(8);
        }
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
        ConstraintLayout constraintLayout = this.connectionLoaderLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = this.normalViewGroup;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        TextView textView = this.mbPlusUpdateTitleTv;
        if (textView != null) {
            setTextAndContentDescription(textView, state.getBandUpToDateHeader());
        }
        TextView textView2 = this.mbpIdTv;
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        TextView textView3 = this.mbpReleaseNotesTv;
        if (textView3 != null) {
            textView3.setVisibility(4);
        }
        LottieAnimationView lottieAnimationView4 = this.mbpUpdateLottieView;
        if (lottieAnimationView4 != null) {
            setAnimation(lottieAnimationView4, state.getUpdateCompleteAsset());
        }
        LottieAnimationView lottieAnimationView5 = this.mbpUpdateLottieView;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setRepeatCount(0);
        }
        LottieAnimationView lottieAnimationView6 = this.mbpUpdateLottieView;
        if (lottieAnimationView6 != null) {
            lottieAnimationView6.playAnimation();
        }
        TextView textView4 = this.updateStepTv;
        if (textView4 != null) {
            setTextAndContentDescription(textView4, state.getLoadingStage().getTextWithAccessibility());
        }
        LottieAnimationView lottieAnimationView7 = this.loaderUpdateLottie;
        if (lottieAnimationView7 != null && lottieAnimationView7.getVisibility() != 0 && (lottieAnimationView2 = this.loaderUpdateLottie) != null) {
            lottieAnimationView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView8 = this.loaderUpdateLottie;
        if (lottieAnimationView8 != null && !lottieAnimationView8.isAnimating() && (lottieAnimationView = this.loaderUpdateLottie) != null) {
            setAnimation(lottieAnimationView, state.getLoadingStage().getLottieAsset());
        }
        LottieAnimationView lottieAnimationView9 = this.loaderUpdateLottie;
        if (lottieAnimationView9 != null) {
            animateToProgress(lottieAnimationView9, state.getLoadingStage().getProgress() / 100);
        }
        TextView textView5 = this.estimatedTimeTv;
        if (textView5 != null) {
            textView5.setVisibility(4);
        }
        updateMainCta(state.getMainCtaText());
        requireActivity().setResult(-1);
        Button button = this.mbPlusUpdateCta;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HawkeyeMagicBandPlusUpdateFragment.updateScreenWithSuccessfulUpdate$lambda$4(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateScreenWithSuccessfulUpdate$lambda$4(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, View view) {
        hawkeyeMagicBandPlusUpdateFragment.getAnalytics$dcl_magicband_plus_release().trackCloseMagicBandsAction();
        hawkeyeMagicBandPlusUpdateFragment.requireActivity().finish();
    }

    private final void updateMainCta(HawkeyeMbpUpdateMainCta hawkeyeMbpUpdateMainCta) {
        Button button;
        Button button2;
        Button button3 = this.mbPlusUpdateCta;
        if (button3 != null) {
            button3.setText(hawkeyeMbpUpdateMainCta.getCtaText().getText());
        }
        Button button4 = this.mbPlusUpdateCta;
        if (button4 != null) {
            button4.setEnabled(hawkeyeMbpUpdateMainCta.getIsEnabled());
        }
        final Function0<Unit> ctaAction = hawkeyeMbpUpdateMainCta.getCtaAction();
        if (ctaAction != null && (button2 = this.mbPlusUpdateCta) != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(button2, 0, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return HawkeyeMagicBandPlusUpdateFragment.updateMainCta$lambda$6$lambda$5(ctaAction);
                }
            }, 1, (Object) null);
        }
        if (!hawkeyeMbpUpdateMainCta.getIsEnabled() || (button = this.mbPlusUpdateCta) == null) {
            return;
        }
        button.setContentDescription(hawkeyeMbpUpdateMainCta.getCtaText().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateMainCta$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setAnimation(LottieAnimationView lottieAnimationView, MAAssetType.MALottieAsset mALottieAsset) throws NoWhenBranchMatchedException {
        if (mALottieAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
            lottieAnimationView.setAnimationFromUrl(((MAAssetType.MALottieAsset.MANetworkLottieAsset) mALottieAsset).getUrl());
        } else {
            if (!(mALottieAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset)) {
                throw new NoWhenBranchMatchedException();
            }
            lottieAnimationView.setAnimation(((MAAssetType.MALottieAsset.MALocalLottieAsset) mALottieAsset).getResourceId());
        }
    }

    private final void animateToProgress(final LottieAnimationView lottieAnimationView, float f) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.progressAnimation;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.progressAnimation) != null) {
            valueAnimator.end();
        }
        DLog.d("OTAUpdate: The animation progress is: " + this.previousProgress + " and toProgress is " + f, new Object[0]);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.previousProgress, f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                HawkeyeMagicBandPlusUpdateFragment.animateToProgress$lambda$7(lottieAnimationView, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.start();
        this.previousProgress = f;
        this.progressAnimation = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToProgress$lambda$7(LottieAnimationView lottieAnimationView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue());
    }

    static /* synthetic */ MAWarningView.Config getConfigurationForWarningMessage$default(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, HawkeyeTextWithIcon hawkeyeTextWithIcon, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return hawkeyeMagicBandPlusUpdateFragment.getConfigurationForWarningMessage(hawkeyeTextWithIcon, z);
    }

    @SuppressLint({"ResourceType"})
    private final MAWarningView.Config getConfigurationForWarningMessage(HawkeyeTextWithIcon textWithIcon, boolean batteryIssue) {
        MAColorType.MAHexColor mAHexColor;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
        String string = getString(batteryIssue ? R$string.magicband_update_warning_icon_peptasia_text : R$string.magicband_update_warning_icon_alternative_peptasia_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (batteryIssue) {
            String string2 = getString(R$color.hawkeye_warning_icon_color);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mAHexColor = new MAColorType.MAHexColor(string2);
        } else {
            String string3 = getString(R.color.hyperion_violet_900);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            mAHexColor = new MAColorType.MAHexColor(string3);
        }
        return new MAWarningView.Config(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(string, 0.0f, mAHexColor, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), batteryIssue ? R$color.hawkeye_warning_icon_color : R.color.hyperion_violet_900, batteryIssue ? R$color.hawkeye_warning_icon_background : R.color.hyperion_violet_200, textWithIcon.getText(), getRendererFactory$dcl_magicband_plus_release(), (ViewMargins) null, false, batteryIssue ? R$style.HawkeyeWarningMessage : R$style.HawkeyeWarningMessageAlternative, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null);
    }

    @SuppressLint({"ResourceType"})
    private final MAWarningView.Config getConfigurationForErrorMessage(HawkeyeTextWithIcon textWithIcon) {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            enableNavigation(snowballHeader, true);
        }
        getHeaderView().setUpNavigationButtonClickable(true);
        String string = getString(R$string.magicband_update_error_icon_peptasia_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$color.hawkeye_error_icon_color);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new MAWarningView.Config(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(string, 0.0f, new MAColorType.MAHexColor(string2), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), R.color.hyperion_orange_700, R.color.hyperion_orange_100, textWithIcon.getText(), getRendererFactory$dcl_magicband_plus_release(), (ViewMargins) null, false, R$style.HawkeyeErrorMessage, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null);
    }

    private final void enableNavigation(SnowballHeader snowballHeader, boolean z) {
        if (z) {
            Integer num = (Integer) ResultKt.getData(new MAColorType.MAHexColor("#FF0079BC").toColorInt(snowballHeader.getContext()));
            if (num != null) {
                snowballHeader.setNavigationIconColor(num.intValue());
                return;
            }
            return;
        }
        Integer num2 = (Integer) ResultKt.getData(new MAColorType.MAHexColor("#880079BC").toColorInt(snowballHeader.getContext()));
        if (num2 != null) {
            snowballHeader.setNavigationIconColor(num2.intValue());
        }
    }

    public final void setHeader(HeaderView header) {
        Intrinsics.checkNotNullParameter(header, OnBoardMetricsAnalyticsConstants.HEADER);
        setHeaderView(header);
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment$Companion;", "", "<init>", "()V", "instance", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment;", "getInstance", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment;", "setInstance", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment;)V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "updateConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "createNavigationEntry$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HawkeyeMagicBandPlusUpdateFragment getInstance() {
            HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment = HawkeyeMagicBandPlusUpdateFragment.instance;
            if (hawkeyeMagicBandPlusUpdateFragment != null) {
                return hawkeyeMagicBandPlusUpdateFragment;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        public final void setInstance(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment) {
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUpdateFragment, "<set-?>");
            HawkeyeMagicBandPlusUpdateFragment.instance = hawkeyeMagicBandPlusUpdateFragment;
        }

        public final FragmentNavigationEntry createNavigationEntry$dcl_magicband_plus_release(HawkeyeUpdateScreenParams updateConfig) {
            Intrinsics.checkNotNullParameter(updateConfig, "updateConfig");
            HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment = new HawkeyeMagicBandPlusUpdateFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("UPDATE_CONFIG_ARG_KEY", updateConfig);
            hawkeyeMagicBandPlusUpdateFragment.setArguments(bundle);
            setInstance(hawkeyeMagicBandPlusUpdateFragment);
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(getInstance()).withAnimations(new NavigationEntry.CustomAnimations(0, 0)).noPush().build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
