package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.ChangeThemeResult;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.HawkeyePageTransformerConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.ActiveFeaturesResult;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewPagerExtensions;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import cw.ActiveFeaturesParams;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw.HawkeyeGuestAnalyticsData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ow.HawkeyeMagicBandPlusBatteryInformation;
import ow.HawkeyeMbpSelectionDetailsData;
import ww.HawkeyeDefaultMedia;
import ww.HawkeyeManageViewGuestSelection;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\tJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J:\u0010,\u001a\u00020\n2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020)0$2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010\u0018J\u0019\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020)H\u0002¢\u0006\u0004\b5\u00106J-\u0010>\u001a\u0004\u0018\u00010=2\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010\tJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\tJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\n2\u0006\u0010I\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010I\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010I\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR(\u0010{\u001a\b\u0012\u0004\u0012\u00020z0r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b{\u0010u\u001a\u0004\b|\u0010w\"\u0004\b}\u0010yR*\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0r8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0004\b\u007f\u0010u\u001a\u0005\b\u0080\u0001\u0010w\"\u0005\b\u0081\u0001\u0010yR-\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010u\u001a\u0005\b\u0084\u0001\u0010w\"\u0005\b\u0085\u0001\u0010yR-\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010u\u001a\u0005\b\u0088\u0001\u0010w\"\u0005\b\u0089\u0001\u0010yR-\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010u\u001a\u0005\b\u008c\u0001\u0010w\"\u0005\b\u008d\u0001\u0010yR-\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010u\u001a\u0005\b\u0090\u0001\u0010w\"\u0005\b\u0091\u0001\u0010yR-\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010u\u001a\u0005\b\u0094\u0001\u0010w\"\u0005\b\u0095\u0001\u0010yR0\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u0002040\u0096\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R*\u0010¥\u0001\u001a\u00030¤\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R*\u0010¬\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010³\u0001\u001a\u00030²\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010º\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R \u0010Ã\u0001\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R \u0010Ç\u0001\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0001\u0010À\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R!\u0010Ì\u0001\u001a\u00030È\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0001\u0010À\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R \u0010Ð\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010À\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R!\u0010Ô\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010À\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R!\u0010Ø\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010À\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ü\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010À\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÝ\u0001\u0010À\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R!\u0010ä\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010À\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001R!\u0010é\u0001\u001a\u00030å\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0001\u0010À\u0001\u001a\u0006\bç\u0001\u0010è\u0001R)\u0010ì\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010O0O0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R)\u0010î\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010H0H0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010í\u0001R)\u0010ï\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010R0R0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010í\u0001R)\u0010ð\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010L0L0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010í\u0001¨\u0006ñ\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/m0;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lpw/a;", "Lgu/f;", "<init>", "()V", "", "J1", "initViews", "initDependencyInjection", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView;", "section", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "uiModel", "G1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;)V", "K1", "Low/c;", "bandModel", "I1", "(Low/c;)V", "Ljw/b;", "mbpEvents", "F1", "(Ljw/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "state", "z1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "D1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "currentPosition", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "positionLambda", "defaultPosition", "N0", "(Lkotlin/jvm/functions/Function1;I)V", "R0", "Low/b;", "batteryInformation", "M0", "(Low/b;)V", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "a1", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "onResume", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;", "params", "A", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "e", "(Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)V", "Lcw/a;", "a", "(Lcw/a;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "r1", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "adapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "T0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "setAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "e1", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "pageTransformerFactory", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "o1", "()Lcom/disney/wdpro/hawkeye/ui/common/c;", "setPageTransformerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/common/c;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/v0;", "carouselViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Z0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setCarouselViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d;", "detailsViewModelFactory", "d1", "setDetailsViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/f;", "bluetoothRowViewModelFactory", "X0", "setBluetoothRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/a0;", "updateRowViewModelFactory", "y1", "setUpdateRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/i;", "lightUpThemeRowViewModelFactory", "g1", "setLightUpThemeRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/x;", "settingsRowViewModelFactory", "u1", "setSettingsRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/u;", "mediaStatusRowViewModelFactory", "l1", "setMediaStatusRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/o;", "mediaSecondaryStatusRowViewModelFactory", "j1", "setMediaSecondaryStatusRowViewModelFactory$hawkeye_ui_release", "Lou/a;", "loaderConfigurationProvider", "Lou/a;", "h1", "()Lou/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lou/a;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "V0", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lqu/e$a;", "permissionsInvokerInput", "Lqu/e$a;", "q1", "()Lqu/e$a;", "setPermissionsInvokerInput$hawkeye_ui_release", "(Lqu/e$a;)V", "Lqu/c;", "permissionsRequestor", "Lqu/c;", "Lwu/g;", "binding", "Lwu/g;", "carouselViewModel$delegate", "Lkotlin/Lazy;", "Y0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/v0;", "carouselViewModel", "detailsViewModel$delegate", "b1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d;", "detailsViewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel$delegate", "w1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel", "bluetoothRowViewModel$delegate", "W0", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/f;", "bluetoothRowViewModel", "updateRowViewModel$delegate", "x1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/a0;", "updateRowViewModel", "lightUpThemeRowViewModel$delegate", "f1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/i;", "lightUpThemeRowViewModel", "settingsRowViewModel$delegate", "s1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/x;", "settingsRowViewModel", "mediaStatusRowViewModel$delegate", "k1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/u;", "mediaStatusRowViewModel", "mediaSecondaryStatusRowViewModel$delegate", "i1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/o;", "mediaSecondaryStatusRowViewModel", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig$delegate", "U0", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig", "Lg/c;", "kotlin.jvm.PlatformType", "pairingFlowActivityLauncher", "Lg/c;", "changeThemeLauncher", "activeFeaturesLauncher", "otaLauncher", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusFragmentNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusFragmentNew.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusFragmentNew\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,657:1\n257#2,2:658\n257#2,2:660\n257#2,2:663\n257#2,2:665\n257#2,2:667\n257#2,2:669\n257#2,2:671\n257#2,2:673\n257#2,2:675\n257#2,2:717\n257#2,2:719\n257#2,2:721\n257#2,2:723\n1#3:662\n10#4,3:677\n13#4:681\n10#4,3:682\n13#4:686\n10#4,3:687\n13#4:691\n10#4,3:692\n13#4:696\n10#4,3:697\n13#4:701\n10#4,3:702\n13#4:706\n10#4,3:707\n13#4:711\n10#4,3:712\n13#4:716\n10#5:680\n10#5:685\n10#5:690\n10#5:695\n10#5:700\n10#5:705\n10#5:710\n10#5:715\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusFragmentNew.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusFragmentNew\n*L\n269#1:658,2\n272#1:660,2\n547#1:663,2\n550#1:665,2\n563#1:667,2\n564#1:669,2\n565#1:671,2\n566#1:673,2\n567#1:675,2\n300#1:717,2\n304#1:719,2\n317#1:721,2\n330#1:723,2\n167#1:677,3\n167#1:681\n171#1:682,3\n171#1:686\n180#1:687,3\n180#1:691\n183#1:692,3\n183#1:696\n186#1:697,3\n186#1:701\n189#1:702,3\n189#1:706\n192#1:707,3\n192#1:711\n195#1:712,3\n195#1:716\n167#1:680\n171#1:685\n180#1:690\n183#1:695\n186#1:700\n189#1:705\n192#1:710\n195#1:715\n*E\n"})
public final class m0 extends Fragment implements MATextViewExtensions, MACoreCollectionExtensions, MAViewPagerExtensions, MAViewAccessibilityExtensions, pw.a, gu.f, TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;

    @NotNull
    private g.c<ActiveFeaturesParams> activeFeaturesLauncher;

    @Inject
    public com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a adapter;

    @Inject
    public MABannerFactory bannerFactory;

    @Nullable
    private wu.g binding;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> bluetoothRowViewModelFactory;

    @Inject
    public MAViewModelFactory<v0> carouselViewModelFactory;

    @NotNull
    private g.c<HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams> changeThemeLauncher;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d> detailsViewModelFactory;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> lightUpThemeRowViewModelFactory;

    @Inject
    public ou.a<MALoaderLayout.Config> loaderConfigurationProvider;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> mediaSecondaryStatusRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> mediaStatusRowViewModelFactory;

    @NotNull
    private g.c<HawkeyeOtaUpdateScreenConfig> otaLauncher;

    @Inject
    public com.disney.wdpro.hawkeye.ui.common.c pageTransformerFactory;

    @NotNull
    private g.c<HawkeyePairingFlowActivity.HawkeyePairingData> pairingFlowActivityLauncher;

    @Inject
    public qu.e.a permissionsInvokerInput;
    private qu.c permissionsRequestor;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> settingsRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> updateRowViewModelFactory;

    /* JADX INFO: renamed from: carouselViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carouselViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.l
        public final Object invoke() {
            return m0.J0(this.a);
        }
    });

    /* JADX INFO: renamed from: detailsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.r
        public final Object invoke() {
            return m0.Q0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.s
        public final Object invoke() {
            return m0.l2(this.a);
        }
    });

    /* JADX INFO: renamed from: bluetoothRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bluetoothRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.t
        public final Object invoke() {
            return m0.H0(this.a);
        }
    });

    /* JADX INFO: renamed from: updateRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy updateRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.u
        public final Object invoke() {
            return m0.m2(this.a);
        }
    });

    /* JADX INFO: renamed from: lightUpThemeRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lightUpThemeRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.v
        public final Object invoke() {
            return m0.e2(this.a);
        }
    });

    /* JADX INFO: renamed from: settingsRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy settingsRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.w
        public final Object invoke() {
            return m0.k2(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaStatusRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaStatusRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x
        public final Object invoke() {
            return m0.h2(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaSecondaryStatusRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaSecondaryStatusRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.y
        public final Object invoke() {
            return m0.g2(this.a);
        }
    });

    /* JADX INFO: renamed from: assetViewConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assetViewConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.z
        public final Object invoke() {
            return m0.G0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/m0$a", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "onPageSelected", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ViewPager2.i {
        final /* synthetic */ Function1<Integer, TextWithAccessibility> $positionLambda;
        final /* synthetic */ wu.g $this_run;

        /* JADX WARN: Multi-variable type inference failed */
        a(wu.g gVar, Function1<? super Integer, TextWithAccessibility> function1) {
            this.$this_run = gVar;
            this.$positionLambda = function1;
        }

        public void onPageSelected(int position) {
            super.onPageSelected(position);
            com.disney.wdpro.support.dialog.c.e();
            m0 m0Var = m0.this;
            TextView textView = this.$this_run.itemPositionIndicatorTv;
            Intrinsics.checkNotNullExpressionValue(textView, "itemPositionIndicatorTv");
            m0Var.setTextAndContentDescription(textView, (TextWithAccessibility) this.$positionLambda.invoke(Integer.valueOf(position + 1)));
            m0.this.Y0().Z(position);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Result<? extends Unit>, Unit> {
        b(Object obj) {
            super(1, obj, v0.class, "onPermissionsResult", "onPermissionsResult(Lcom/disney/wdpro/ma/support/core/result/Result;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Result<Unit>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Result<Unit> result) {
            Intrinsics.checkNotNullParameter(result, "p0");
            ((v0) ((CallableReference) this).receiver).a0(result);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$10", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = m0.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$11", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = m0.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$12", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = m0.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$13", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = m0.this.new f(continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends AdaptedFunctionReference implements Function2<HawkeyeMbpSelectionDetailsData, Continuation<? super Unit>, Object>, SuspendFunction {
        g(Object obj) {
            super(2, obj, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.class, "fetchDetails", "fetchDetails(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/model/HawkeyeMbpSelectionDetailsData;)V", 4);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData, Continuation<? super Unit> continuation) {
            return m0.L1((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) ((AdaptedFunctionReference) this).receiver, hawkeyeMbpSelectionDetailsData, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljw/b;", "it", "", "<anonymous>", "(Ljw/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$3", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<jw.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jw.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = m0.this.new h(continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            jw.b bVar = (jw.b) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m0.this.F1(bVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d$c;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d$c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$5", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.HawkeyeMbpRefreshEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.HawkeyeMbpRefreshEvent cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = m0.this.new i(continuation);
            iVar.L$0 = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.HawkeyeMbpRefreshEvent cVar = (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.HawkeyeMbpRefreshEvent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.Y0().W(cVar.getVid(), cVar.getPhysicalDevice());
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$6", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<MABannerConfig, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MABannerConfig mABannerConfig, Continuation<? super Unit> continuation) {
            return create(mABannerConfig, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = m0.this.new j(continuation);
            jVar.L$0 = obj;
            return jVar;
        }

        public final Object invokeSuspend(Object obj) {
            MABannerConfig mABannerConfig = (MABannerConfig) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.V0().showBanner(mABannerConfig);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$8", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = m0.this.new k(continuation);
            kVar.L$0 = obj;
            return kVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqw/d;", "it", "", "<anonymous>", "(Lqw/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$9", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<qw.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(qw.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = m0.this.new l(continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        public final Object invokeSuspend(Object obj) {
            qw.d dVar = (qw.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.b1().u0(dVar);
                m0.this.Y0().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class m implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        m(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public m0() {
        g.c<HawkeyePairingFlowActivity.HawkeyePairingData> cVarRegisterForActivityResult = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.link.pairing.c(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.m
            public final void a(Object obj) {
                m0.j2(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.pairingFlowActivityLauncher = cVarRegisterForActivityResult;
        g.c<HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams> cVarRegisterForActivityResult2 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.n
            public final void a(Object obj) {
                m0.L0(this.a, (ChangeThemeResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.changeThemeLauncher = cVarRegisterForActivityResult2;
        g.c<ActiveFeaturesParams> cVarRegisterForActivityResult3 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.o
            public final void a(Object obj) {
                m0.F0((ActiveFeaturesResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.activeFeaturesLauncher = cVarRegisterForActivityResult3;
        g.c<HawkeyeOtaUpdateScreenConfig> cVarRegisterForActivityResult4 = registerForActivityResult(new zv.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.p
            public final void a(Object obj) {
                m0.i2(this.a, (zv.b) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult4, "registerForActivityResult(...)");
        this.otaLauncher = cVarRegisterForActivityResult4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(m0 m0Var) {
        MAHeaderHelper.requestFocusOnHeader$default(m0Var.getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(m0 m0Var, x0 x0Var) {
        m0Var.Y0().Z(((x0.MagicBandsLoaded) x0Var).getDefaultPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(m0 m0Var) {
        MAHeaderHelper.requestFocusOnHeader$default(m0Var.getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void D1(y0 state) throws NoWhenBranchMatchedException {
        wu.g gVar = this.binding;
        if (gVar != null) {
            if (Intrinsics.areEqual(state, y0.b.INSTANCE)) {
                gVar.loaderLayout.setVisibility(8);
                MABannerFactory mABannerFactoryV0 = V0();
                String string = getString(gu.p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryV0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
            } else if (state instanceof y0.MagicBandPlusDetailsFetched) {
                ow.c detailsModel = ((y0.MagicBandPlusDetailsFetched) state).getDetailsModel();
                if (detailsModel != null) {
                    I1(detailsModel);
                }
            } else if (state instanceof y0.LoadingDetails) {
                gVar.constraintLayoutWithStates.setState(gu.l.loadingBandDetails, 0, 0);
                y0.LoadingDetails loadingDetails = (y0.LoadingDetails) state;
                gVar.connectToMbpLoader.setConfiguration(a1(loadingDetails.getLoaderText()));
                TextView textView = gVar.magicBandName;
                Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
                setTextAndContentDescription(textView, loadingDetails.getMagicBandPlusName());
                M0(loadingDetails.getBatteryLevelInfo());
            } else if (Intrinsics.areEqual(state, y0.c.INSTANCE)) {
                com.disney.wdpro.support.dialog.c.e();
            } else {
                if (!(state instanceof y0.DetailsBannerError)) {
                    throw new NoWhenBranchMatchedException();
                }
                V0().showBanner(((y0.DetailsBannerError) state).getBannerConfig());
            }
        }
        w1().z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(ActiveFeaturesResult activeFeaturesResult) {
        Intrinsics.checkNotNullParameter(activeFeaturesResult, "it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void F1(jw.b mbpEvents) throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(mbpEvents, jw.b.a.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        qu.c cVar = this.permissionsRequestor;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsRequestor");
            cVar = null;
        }
        cVar.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAAssetView.MAAssetViewConfig G0(m0 m0Var) {
        return new MAAssetView.MAAssetViewConfig(m0Var.r1(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void G1(HawkeyeManageDetailsSectionView section, HawkeyeManageDetailsSectionView.d uiModel) throws NoWhenBranchMatchedException {
        if (uiModel == null) {
            section.setVisibility(8);
        } else {
            section.setVisibility(0);
            section.setUpView(uiModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f H0(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f) v1.d(m0Var, m0Var.X0()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void I1(ow.c bandModel) throws NoWhenBranchMatchedException {
        TextView textView;
        wu.g gVar = this.binding;
        if (gVar != null && (textView = gVar.magicBandName) != null) {
            setTextAndContentDescription(textView, bandModel.getProductName());
        }
        R0(bandModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 J0(m0 m0Var) {
        return (v0) v1.d(m0Var, m0Var.Z0()).a(v0.class);
    }

    private final void J1() {
        qu.e eVar = new qu.e(q1(), new b(Y0()));
        this.permissionsRequestor = eVar;
        getLifecycle().a(eVar);
    }

    private final void K1() {
        Y0().getViewState().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.q
            public final Object invoke(Object obj) {
                return m0.M1(this.a, (x0) obj);
            }
        }));
        zm0.k.P(zm0.k.U(Y0().L(), new g(b1())), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(Y0().M(), new h(null)), androidx.lifecycle.f0.a(this));
        b1().o0().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.i0
            public final Object invoke(Object obj) {
                return m0.N1(this.a, (y0) obj);
            }
        }));
        zm0.k.P(zm0.k.U(b1().q0(), new i(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(b1().n0(), new j(null)), androidx.lifecycle.f0.a(this));
        final wu.g gVar = this.binding;
        if (gVar != null) {
            W0().z().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.j0
                public final Object invoke(Object obj) {
                    return m0.O1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            x1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.k0
                public final Object invoke(Object obj) {
                    return m0.P1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            f1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.l0
                public final Object invoke(Object obj) {
                    return m0.R1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            s1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.g
                public final Object invoke(Object obj) {
                    return m0.S1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            k1().B().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.h
                public final Object invoke(Object obj) {
                    return m0.T1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            i1().A().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.i
                public final Object invoke(Object obj) {
                    return m0.U1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            f1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.j
                public final Object invoke(Object obj) {
                    return m0.V1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            s1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.k
                public final Object invoke(Object obj) {
                    return m0.X1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            k1().B().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.b0
                public final Object invoke(Object obj) {
                    return m0.Y1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            i1().A().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.f0
                public final Object invoke(Object obj) {
                    return m0.Z1(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
        }
        zm0.k.P(zm0.k.U(k1().A(), new k(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(i1().z(), new l(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(s1().s(), new c(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(f1().s(), new d(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(x1().s(), new e(null)), androidx.lifecycle.f0.a(this));
        zm0.k.P(zm0.k.U(W0().y(), new f(null)), androidx.lifecycle.f0.a(this));
        w1().r().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.g0
            public final Object invoke(Object obj) {
                return m0.a2(this.a, (HawkeyeManageViewGuestSelection) obj);
            }
        }));
        w1().v().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.h0
            public final Object invoke(Object obj) {
                return m0.c2(this.a, (pu.b) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(m0 m0Var, ChangeThemeResult changeThemeResult) {
        Intrinsics.checkNotNullParameter(changeThemeResult, "changeThemeResult");
        m0Var.b1().v0(changeThemeResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object L1(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d dVar, HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData, Continuation continuation) {
        dVar.k0(hawkeyeMbpSelectionDetailsData);
        return Unit.INSTANCE;
    }

    private final void M0(HawkeyeMagicBandPlusBatteryInformation batteryInformation) {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2;
        if (batteryInformation == null) {
            wu.g gVar = this.binding;
            if (gVar == null || (hawkeyeManageDetailsSectionView2 = gVar.activationStatusSection) == null) {
                return;
            }
            hawkeyeManageDetailsSectionView2.setSecondaryStatus(null);
            return;
        }
        MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(14.0f);
        MAIconWithTextCompoundView.Config config = new MAIconWithTextCompoundView.Config(new MATextStyleConfig(batteryInformation.getStatus(), Integer.valueOf(gu.q.TWDCFont_Light_B2_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MAAssetTypeConfig(r1(), e1(), new MASize(mADimensionInDp, mADimensionInDp), batteryInformation.getBatteryIcon()));
        wu.g gVar2 = this.binding;
        if (gVar2 == null || (hawkeyeManageDetailsSectionView = gVar2.activationStatusSection) == null) {
            return;
        }
        hawkeyeManageDetailsSectionView.setSecondaryStatus(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit M1(m0 m0Var, x0 x0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(x0Var);
        m0Var.z1(x0Var);
        return Unit.INSTANCE;
    }

    private final void N0(Function1<? super Integer, TextWithAccessibility> positionLambda, int defaultPosition) {
        final wu.g gVar = this.binding;
        if (gVar != null) {
            gVar.magicBandsViewPager.j(new a(gVar, positionLambda));
            gVar.magicBandsViewPager.setOffscreenPageLimit(2);
            gVar.magicBandsViewPager.getChildAt(0).setOverScrollMode(2);
            gVar.magicBandsViewPager.setPageTransformer(o1().b(new HawkeyePageTransformerConfiguration(0, 0.76328695f, null, 4, null)));
            gVar.magicBandsViewPager.setCurrentItem(defaultPosition);
            ViewPager2 viewPager2 = gVar.magicBandsViewPager;
            Intrinsics.checkNotNullExpressionValue(viewPager2, "magicBandsViewPager");
            View view = gVar.bandListBackground;
            Intrinsics.checkNotNullExpressionValue(view, "bandListBackground");
            receiveFakeDragsFrom(viewPager2, view);
            ViewPager2 viewPager3 = gVar.magicBandsViewPager;
            Intrinsics.checkNotNullExpressionValue(viewPager3, "magicBandsViewPager");
            com.disney.wdpro.hawkeye.ui.common.i.b(viewPager3, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.e0
                public final Object invoke(Object obj) {
                    return m0.O0(gVar, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N1(m0 m0Var, y0 y0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(y0Var);
        m0Var.D1(y0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(wu.g gVar, boolean z) {
        if (z) {
            ViewPager2 viewPager2 = gVar.magicBandsViewPager;
            viewPager2.m(viewPager2.getCurrentItem() + 1, true);
        } else {
            ViewPager2 viewPager3 = gVar.magicBandsViewPager;
            viewPager3.m(viewPager3.getCurrentItem() - 1, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.bluetoothSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "bluetoothSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider6;
        Intrinsics.checkNotNullExpressionValue(view, "divider6");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.mbPlusUpdatesSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "mbPlusUpdatesSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider3;
        Intrinsics.checkNotNullExpressionValue(view, "divider3");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d Q0(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) v1.d(m0Var, m0Var.d1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void R0(ow.c bandModel) throws NoWhenBranchMatchedException {
        M0(bandModel.getBatteryInfo());
        wu.g gVar = this.binding;
        if (gVar != null) {
            if (bandModel instanceof ow.c.MagicBandPlusDetailsActive) {
                gVar.constraintLayoutWithStates.setState(gu.l.bandActivated, 0, 0);
                ow.c.MagicBandPlusDetailsActive magicBandPlusDetailsActive = (ow.c.MagicBandPlusDetailsActive) bandModel;
                if (magicBandPlusDetailsActive.getConnectionLoader() != null) {
                    MALoaderLayout mALoaderLayout = gVar.connectToMbpLoader;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "connectToMbpLoader");
                    mALoaderLayout.setVisibility(0);
                    gVar.connectToMbpLoader.setConfiguration(a1(magicBandPlusDetailsActive.getConnectionLoader()));
                } else {
                    MALoaderLayout mALoaderLayout2 = gVar.connectToMbpLoader;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "connectToMbpLoader");
                    mALoaderLayout2.setVisibility(8);
                }
                W0().A(magicBandPlusDetailsActive.getPairingState());
                x1().v(magicBandPlusDetailsActive.getSoftwareState());
                f1().u(magicBandPlusDetailsActive.getThemeChange());
                s1().u(magicBandPlusDetailsActive.getSettings());
                k1().E(magicBandPlusDetailsActive.getReportLostBand());
                i1().D(magicBandPlusDetailsActive.getReportLostBand());
            } else if (bandModel instanceof ow.c.MagicBandPlusDetailsInactive) {
                gVar.constraintLayoutWithStates.setState(gu.l.bandDeactivated, 0, 0);
                ConstraintLayout constraintLayout = gVar.bluetoothSection;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "bluetoothSection");
                constraintLayout.setVisibility(8);
                ConstraintLayout constraintLayout2 = gVar.mbPlusUpdatesSection;
                Intrinsics.checkNotNullExpressionValue(constraintLayout2, "mbPlusUpdatesSection");
                constraintLayout2.setVisibility(8);
                ConstraintLayout constraintLayout3 = gVar.lightUpThemeSection;
                Intrinsics.checkNotNullExpressionValue(constraintLayout3, "lightUpThemeSection");
                constraintLayout3.setVisibility(8);
                ConstraintLayout constraintLayout4 = gVar.settingsSection;
                Intrinsics.checkNotNullExpressionValue(constraintLayout4, "settingsSection");
                constraintLayout4.setVisibility(8);
                View view = gVar.divider6;
                Intrinsics.checkNotNullExpressionValue(view, "divider6");
                view.setVisibility(8);
                k1().E(((ow.c.MagicBandPlusDetailsInactive) bandModel).getActivateBand());
            } else {
                if (!(bandModel instanceof ow.c.MagicBandPlusDetailsRetrievalError)) {
                    throw new NoWhenBranchMatchedException();
                }
                gVar.constraintLayoutWithStates.setState(gu.l.error, 0, 0);
                TextView textView = gVar.magicBandName;
                Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
                ow.c.MagicBandPlusDetailsRetrievalError magicBandPlusDetailsRetrievalError = (ow.c.MagicBandPlusDetailsRetrievalError) bandModel;
                setTextAndContentDescription(textView, magicBandPlusDetailsRetrievalError.getProductName());
                gVar.errorIconImageView.drawAsset(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().c());
                gVar.errorDescription.setText(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().d().getText());
                gVar.errorIconWithDescriptionAccessibilityView.setContentDescription(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().d().getAccessibilityText());
                V0().showBanner(magicBandPlusDetailsRetrievalError.getBannerConfig());
            }
            w1().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit R1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lightUpThemeSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lightUpThemeSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit S1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.settingsSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "settingsSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.activationStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "activationStatusSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    private final MAAssetView.MAAssetViewConfig U0() {
        return (MAAssetView.MAAssetViewConfig) this.assetViewConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit U1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lostFoundStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lostFoundStatusSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider5;
        Intrinsics.checkNotNullExpressionValue(view, "divider5");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit V1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lightUpThemeSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lightUpThemeSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f W0() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f) this.bluetoothRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit X1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.settingsSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "settingsSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v0 Y0() {
        return (v0) this.carouselViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Y1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.activationStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "activationStatusSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z1(m0 m0Var, wu.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lostFoundStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lostFoundStatusSection");
        m0Var.G1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider5;
        Intrinsics.checkNotNullExpressionValue(view, "divider5");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    private final MALoaderLayout.Config a1(TextWithAccessibility loaderText) {
        return new MALoaderLayout.Config(e1(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), r1(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, new MAPadding((MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null), (String) null, 40, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, Integer.valueOf(gu.q.HawkeyeMbpConnectionLoaderText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(8.0f), MALoaderLayout.DescriptionPosition.BELOW_LOADER, (MALoaderLayout.ElapsedTimeMessage) null, 8, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a2(m0 m0Var, HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection) {
        v0 v0VarY0 = m0Var.Y0();
        HawkeyeHubGuest guest = hawkeyeManageViewGuestSelection.getGuest();
        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = new HawkeyeGuestAnalyticsData(m0Var.w1().getNumberOfUsers(), new HawkeyeGuestAnalyticsData.CurrentGuest(m0Var.w1().getPositionOfUser(), hawkeyeManageViewGuestSelection.getGuest().e()));
        HawkeyeDefaultMedia defaultMedia = hawkeyeManageViewGuestSelection.getDefaultMedia();
        String vid = defaultMedia != null ? defaultMedia.getVid() : null;
        HawkeyeDefaultMedia defaultMedia2 = hawkeyeManageViewGuestSelection.getDefaultMedia();
        v0VarY0.R(guest, hawkeyeGuestAnalyticsData, vid, defaultMedia2 != null ? defaultMedia2.getCategory() : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d b1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) this.detailsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c2(m0 m0Var, pu.b bVar) {
        m0Var.Y0().K(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d2(m0 m0Var) {
        m0Var.Y0().S();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i e2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i) v1.d(m0Var, m0Var.g1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i f1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i) this.lightUpThemeRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o g2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o) v1.d(m0Var, m0Var.j1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u h2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u) v1.d(m0Var, m0Var.l1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o i1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o) this.mediaSecondaryStatusRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(m0 m0Var, zv.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "result");
        m0Var.b1().y0(bVar);
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.v().h().b(new mw.j(this, this)).a(new lu.a(this)).build().a(this);
    }

    private final void initViews() {
        wu.g gVar = this.binding;
        if (gVar != null) {
            gVar.emptyMagicBandIcon.configure(U0());
            gVar.constraintLayoutWithStates.loadLayoutDescription(gu.r.hawkeye_magicbands_plus_constraintlayout_states);
            gVar.magicBandsViewPager.setAdapter(T0());
            gVar.magicBandsViewPager.setClipChildren(false);
            gVar.magicBandsViewPager.setClipToPadding(false);
            gVar.errorIconImageView.configure(new MAAssetView.MAAssetViewConfig(r1(), new MADrawable.MADrawableRes(gu.j.avatar_placeholder), (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
            TextView textView = gVar.magicBandName;
            Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
            setMAAccessibilityHeading(textView, true);
            MAHyperionButton mAHyperionButton = gVar.linkNewMagicBandPlusBtn;
            mAHyperionButton.setPadding(mAHyperionButton.getPaddingLeft(), 0, gVar.linkNewMagicBandPlusBtn.getPaddingRight(), 0);
            MAHyperionButton mAHyperionButton2 = gVar.linkNewMagicBandPlusBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton2, "linkNewMagicBandPlusBtn");
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton2, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.f
                public final Object invoke() {
                    return m0.d2(this.a);
                }
            }, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(m0 m0Var, Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        m0Var.b1().z0(result);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u k1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u) this.mediaStatusRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x k2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x) v1.d(m0Var, m0Var.u1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.l l2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) v1.c(m0Var.requireParentFragment()).a(com.disney.wdpro.hawkeye.ui.hub.manage.l.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0 m2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0) v1.d(m0Var, m0Var.y1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x s1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x) this.settingsRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.l w1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) this.sharedViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0 x1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0) this.updateRowViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void z1(final x0 state) throws NoWhenBranchMatchedException {
        wu.g gVar = this.binding;
        if (gVar != null) {
            if (state instanceof x0.Loading) {
                w1().A(new com.disney.wdpro.hawkeye.ui.hub.manage.l.b.RetryingObtainingProducts(pu.b.MAGIC_BAND_PLUS));
                x0.Loading loading = (x0.Loading) state;
                gVar.loaderLayout.setConfiguration((MALoaderLayout.Config) h1().a(loading.getLoaderCopy()));
                gVar.constraintLayoutWithStates.setState(gu.l.loading, 0, 0);
                String accessibilityText = loading.getLoaderCopy().getAccessibilityText();
                gVar.loaderLayout.setContentDescription(accessibilityText);
                MALoaderLayout mALoaderLayout = gVar.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "loaderLayout");
                announceForAccessibilityIfScreenReaderOn(mALoaderLayout, accessibilityText);
                return;
            }
            if (state instanceof x0.EmptyState) {
                gVar.constraintLayoutWithStates.setState(gu.l.empty, 0, 0);
                x0.EmptyState emptyState = (x0.EmptyState) state;
                gVar.linkNewMagicBandPlusBtn.configure(iu.a.a(emptyState.getLinkMoreText(), emptyState.getLinkMoreIcon(), r1(), e1()));
                T0().submitList((List) null);
                gVar.noMagicBandDescription.setText(emptyState.getEmptyMessage().getText());
                gVar.noMagicBandDescription.setContentDescription(emptyState.getEmptyMessage().getAccessibilityText());
                gVar.emptyMagicBandIcon.drawAsset(emptyState.getEmptyAsset());
                gVar.emptyMagicBandIcon.setContentDescription(emptyState.getEmptyAssetAccessibilityText());
                gVar.magicBandName.postDelayed(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.A1(this.a);
                    }
                }, 100L);
                return;
            }
            if (Intrinsics.areEqual(state, x0.b.INSTANCE)) {
                gVar.loaderLayout.setVisibility(8);
                MABannerFactory mABannerFactoryV0 = V0();
                String string = getString(gu.p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryV0.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
                return;
            }
            if (state instanceof x0.MagicBandsLoaded) {
                x0.MagicBandsLoaded magicBandsLoaded = (x0.MagicBandsLoaded) state;
                gVar.linkNewMagicBandPlusBtn.configure(iu.a.a(magicBandsLoaded.getLinkMoreText(), magicBandsLoaded.getLinkMoreIcon(), r1(), e1()));
                TextView textView = gVar.itemPositionIndicatorTv;
                Intrinsics.checkNotNullExpressionValue(textView, "itemPositionIndicatorTv");
                setTextAndContentDescription(textView, (TextWithAccessibility) magicBandsLoaded.a().invoke(Integer.valueOf(magicBandsLoaded.getDefaultPosition() + 1)));
                T0().submitList(magicBandsLoaded.e(), new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.B1(this.a, state);
                    }
                });
                N0(magicBandsLoaded.a(), magicBandsLoaded.getDefaultPosition());
                gVar.magicBandName.postDelayed(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.C1(this.a);
                    }
                }, 100L);
                return;
            }
            if (!(state instanceof x0.ProductFetchError)) {
                if (!(state instanceof x0.MBPStatusUpdated)) {
                    throw new NoWhenBranchMatchedException();
                }
                T0().submitList(((x0.MBPStatusUpdated) state).a());
            } else {
                x0.ProductFetchError productFetchError = (x0.ProductFetchError) state;
                w1().A(new com.disney.wdpro.hawkeye.ui.hub.manage.l.b.ErrorWhenObtaining(pu.b.MAGIC_BAND_PLUS, productFetchError.getEmptyScreenError().c(), productFetchError.getEmptyScreenError().d()));
                MABannerConfig bannerConfig = productFetchError.getBannerConfig();
                if (bannerConfig != null) {
                    V0().showBanner(bannerConfig);
                }
            }
        }
    }

    @Override // pw.a
    public void A(@NotNull HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.changeThemeLauncher.a(params);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a T0() {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a aVar = this.adapter;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public final MABannerFactory V0() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> X0() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> mAViewModelFactory = this.bluetoothRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<v0> Z0() {
        MAViewModelFactory<v0> mAViewModelFactory = this.carouselViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("carouselViewModelFactory");
        return null;
    }

    @Override // pw.a
    public void a(@NotNull ActiveFeaturesParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.activeFeaturesLauncher.a(params);
    }

    @Override // pw.a
    public void c(@NotNull HawkeyeOtaUpdateScreenConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.otaLauncher.a(params);
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d> d1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d> mAViewModelFactory = this.detailsViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailsViewModelFactory");
        return null;
    }

    @Override // pw.a
    public void e(@NotNull HawkeyePairingFlowActivity.HawkeyePairingData params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.pairingFlowActivityLauncher.a(params);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e1() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> g1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> mAViewModelFactory = this.lightUpThemeRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightUpThemeRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final ou.a<MALoaderLayout.Config> h1() {
        ou.a<MALoaderLayout.Config> aVar = this.loaderConfigurationProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfigurationProvider");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> j1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> mAViewModelFactory = this.mediaSecondaryStatusRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaSecondaryStatusRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> l1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> mAViewModelFactory = this.mediaStatusRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaStatusRowViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.common.c o1() {
        com.disney.wdpro.hawkeye.ui.common.c cVar = this.pageTransformerFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformerFactory");
        return null;
    }

    public boolean onBackPressed() {
        Y0().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMagicBandPlusFragmentNew#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMagicBandPlusFragmentNew#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        wu.g gVarC = wu.g.c(inflater, container, false);
        this.binding = gVarC;
        ScrollView scrollViewB = gVarC != null ? gVarC.b() : null;
        TraceMachine.exitMethod();
        return scrollViewB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onResume() {
        super.onResume();
        if (w1().v().getValue() == pu.b.MAGIC_BAND_PLUS) {
            Y0().I();
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initDependencyInjection();
        J1();
        initViews();
        K1();
    }

    @NotNull
    public final qu.e.a q1() {
        qu.e.a aVar = this.permissionsInvokerInput;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsInvokerInput");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory r1() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> u1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> mAViewModelFactory = this.settingsRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settingsRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> y1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> mAViewModelFactory = this.updateRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateRowViewModelFactory");
        return null;
    }
}
