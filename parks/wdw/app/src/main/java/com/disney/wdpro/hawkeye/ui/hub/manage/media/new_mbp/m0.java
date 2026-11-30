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
import bx.HawkeyeMagicBandPlusBatteryInformation;
import bx.HawkeyeMbpSelectionDetailsData;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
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
import com.disney.wdpro.support.dialog.Banner;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import jx.HawkeyeDefaultMedia;
import jx.HawkeyeManageViewGuestSelection;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pw.ActiveFeaturesParams;
import yw.HawkeyeGuestAnalyticsData;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\tJ!\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J:\u0010,\u001a\u00020\n2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020)0$2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010\u0018J\u0019\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020)H\u0002¢\u0006\u0004\b5\u00106J-\u0010>\u001a\u0004\u0018\u00010=2\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020=2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010\tJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\tJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\n2\u0006\u0010I\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010I\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\n2\u0006\u0010I\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR(\u0010{\u001a\b\u0012\u0004\u0012\u00020z0r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b{\u0010u\u001a\u0004\b|\u0010w\"\u0004\b}\u0010yR*\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0r8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0004\b\u007f\u0010u\u001a\u0005\b\u0080\u0001\u0010w\"\u0005\b\u0081\u0001\u0010yR-\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010u\u001a\u0005\b\u0084\u0001\u0010w\"\u0005\b\u0085\u0001\u0010yR-\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010u\u001a\u0005\b\u0088\u0001\u0010w\"\u0005\b\u0089\u0001\u0010yR-\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010u\u001a\u0005\b\u008c\u0001\u0010w\"\u0005\b\u008d\u0001\u0010yR-\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010u\u001a\u0005\b\u0090\u0001\u0010w\"\u0005\b\u0091\u0001\u0010yR-\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010r8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010u\u001a\u0005\b\u0094\u0001\u0010w\"\u0005\b\u0095\u0001\u0010yR0\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u0002040\u0096\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R*\u0010¥\u0001\u001a\u00030¤\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R*\u0010¬\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010³\u0001\u001a\u00030²\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010º\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R \u0010Ã\u0001\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R \u0010Ç\u0001\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0001\u0010À\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R!\u0010Ì\u0001\u001a\u00030È\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0001\u0010À\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R \u0010Ð\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010À\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R!\u0010Ô\u0001\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010À\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R!\u0010Ø\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010À\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ü\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010À\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÝ\u0001\u0010À\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R!\u0010ä\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010À\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001R!\u0010é\u0001\u001a\u00030å\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0001\u0010À\u0001\u001a\u0006\bç\u0001\u0010è\u0001R)\u0010ì\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010O0O0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R)\u0010î\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010H0H0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010í\u0001R)\u0010ï\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010R0R0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010í\u0001R)\u0010ð\u0001\u001a\u0012\u0012\r\u0012\u000b ë\u0001*\u0004\u0018\u00010L0L0ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010í\u0001¨\u0006ñ\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/m0;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcx/a;", "Ltu/f;", "<init>", "()V", "", "U1", "initViews", "initDependencyInjection", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView;", "section", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "uiModel", "S1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView;Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;)V", "V1", "Lbx/c;", "bandModel", "T1", "(Lbx/c;)V", "Lww/b;", "mbpEvents", "R1", "(Lww/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;", "state", "L1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/x0;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "P1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "currentPosition", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "positionLambda", "defaultPosition", "e1", "(Lkotlin/jvm/functions/Function1;I)V", "i1", "Lbx/b;", "batteryInformation", "d1", "(Lbx/b;)V", "loaderText", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "r1", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "onBackPressed", "()Z", "onResume", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;", "params", "J", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$ChangeThemeModalFragmentParams;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "f", "(Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)V", "Lpw/a;", "g", "(Lpw/a;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", OlciNewRelicUtils.OLCI_ERROR_TYPE_E1, "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "adapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "j1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "setAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "u1", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionTransformer$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "pageTransformerFactory", "Lcom/disney/wdpro/hawkeye/ui/common/c;", "C1", "()Lcom/disney/wdpro/hawkeye/ui/common/c;", "setPageTransformerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/common/c;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/v0;", "carouselViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "q1", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setCarouselViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d;", "detailsViewModelFactory", "t1", "setDetailsViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/f;", "bluetoothRowViewModelFactory", "o1", "setBluetoothRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/a0;", "updateRowViewModelFactory", "J1", "setUpdateRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/i;", "lightUpThemeRowViewModelFactory", "w1", "setLightUpThemeRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/x;", "settingsRowViewModelFactory", "G1", "setSettingsRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/u;", "mediaStatusRowViewModelFactory", "B1", "setMediaStatusRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/o;", "mediaSecondaryStatusRowViewModelFactory", "z1", "setMediaSecondaryStatusRowViewModelFactory$hawkeye_ui_release", "Lbv/a;", "loaderConfigurationProvider", "Lbv/a;", "x1", "()Lbv/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lbv/a;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "m1", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager$hawkeye_ui_release", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Ldv/e$a;", "permissionsInvokerInput", "Ldv/e$a;", "D1", "()Ldv/e$a;", "setPermissionsInvokerInput$hawkeye_ui_release", "(Ldv/e$a;)V", "Ldv/c;", "permissionsRequestor", "Ldv/c;", "Ljv/g;", "binding", "Ljv/g;", "carouselViewModel$delegate", "Lkotlin/Lazy;", "p1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/v0;", "carouselViewModel", "detailsViewModel$delegate", "s1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d;", "detailsViewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel$delegate", "H1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "sharedViewModel", "bluetoothRowViewModel$delegate", "n1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/f;", "bluetoothRowViewModel", "updateRowViewModel$delegate", "I1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/a0;", "updateRowViewModel", "lightUpThemeRowViewModel$delegate", "v1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/i;", "lightUpThemeRowViewModel", "settingsRowViewModel$delegate", "F1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/x;", "settingsRowViewModel", "mediaStatusRowViewModel$delegate", "A1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/u;", "mediaStatusRowViewModel", "mediaSecondaryStatusRowViewModel$delegate", "y1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/o;", "mediaSecondaryStatusRowViewModel", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig$delegate", "l1", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "assetViewConfig", "Lg/c;", "kotlin.jvm.PlatformType", "pairingFlowActivityLauncher", "Lg/c;", "changeThemeLauncher", "activeFeaturesLauncher", "otaLauncher", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusFragmentNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusFragmentNew.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusFragmentNew\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,657:1\n257#2,2:658\n257#2,2:660\n257#2,2:663\n257#2,2:665\n257#2,2:667\n257#2,2:669\n257#2,2:671\n257#2,2:673\n257#2,2:675\n257#2,2:717\n257#2,2:719\n257#2,2:721\n257#2,2:723\n1#3:662\n10#4,3:677\n13#4:681\n10#4,3:682\n13#4:686\n10#4,3:687\n13#4:691\n10#4,3:692\n13#4:696\n10#4,3:697\n13#4:701\n10#4,3:702\n13#4:706\n10#4,3:707\n13#4:711\n10#4,3:712\n13#4:716\n10#5:680\n10#5:685\n10#5:690\n10#5:695\n10#5:700\n10#5:705\n10#5:710\n10#5:715\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusFragmentNew.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusFragmentNew\n*L\n269#1:658,2\n272#1:660,2\n547#1:663,2\n550#1:665,2\n563#1:667,2\n564#1:669,2\n565#1:671,2\n566#1:673,2\n567#1:675,2\n300#1:717,2\n304#1:719,2\n317#1:721,2\n330#1:723,2\n167#1:677,3\n167#1:681\n171#1:682,3\n171#1:686\n180#1:687,3\n180#1:691\n183#1:692,3\n183#1:696\n186#1:697,3\n186#1:701\n189#1:702,3\n189#1:706\n192#1:707,3\n192#1:711\n195#1:712,3\n195#1:716\n167#1:680\n171#1:685\n180#1:690\n183#1:695\n186#1:700\n189#1:705\n192#1:710\n195#1:715\n*E\n"})
public final class m0 extends Fragment implements MATextViewExtensions, MACoreCollectionExtensions, MAViewPagerExtensions, MAViewAccessibilityExtensions, cx.a, tu.f, TraceFieldInterface {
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
    private jv.g binding;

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
    public bv.a<MALoaderLayout.Config> loaderConfigurationProvider;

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
    public dv.e.a permissionsInvokerInput;
    private dv.c permissionsRequestor;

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
            return m0.b1(this.a);
        }
    });

    /* JADX INFO: renamed from: detailsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.r
        public final Object invoke() {
            return m0.g1(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.s
        public final Object invoke() {
            return m0.t2(this.a);
        }
    });

    /* JADX INFO: renamed from: bluetoothRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bluetoothRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.t
        public final Object invoke() {
            return m0.a1(this.a);
        }
    });

    /* JADX INFO: renamed from: updateRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy updateRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.u
        public final Object invoke() {
            return m0.u2(this.a);
        }
    });

    /* JADX INFO: renamed from: lightUpThemeRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lightUpThemeRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.v
        public final Object invoke() {
            return m0.n2(this.a);
        }
    });

    /* JADX INFO: renamed from: settingsRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy settingsRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.w
        public final Object invoke() {
            return m0.s2(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaStatusRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaStatusRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.x
        public final Object invoke() {
            return m0.p2(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaSecondaryStatusRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaSecondaryStatusRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.y
        public final Object invoke() {
            return m0.o2(this.a);
        }
    });

    /* JADX INFO: renamed from: assetViewConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assetViewConfig = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.z
        public final Object invoke() {
            return m0.Z0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/m0$a", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "onPageSelected", "(I)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ViewPager2.i {
        final /* synthetic */ Function1<Integer, TextWithAccessibility> $positionLambda;
        final /* synthetic */ jv.g $this_run;

        /* JADX WARN: Multi-variable type inference failed */
        a(jv.g gVar, Function1<? super Integer, TextWithAccessibility> function1) {
            this.$this_run = gVar;
            this.$positionLambda = function1;
        }

        public void onPageSelected(int position) {
            super.onPageSelected(position);
            Banner.dismissCurrentBanner();
            m0 m0Var = m0.this;
            TextView textView = this.$this_run.itemPositionIndicatorTv;
            Intrinsics.checkNotNullExpressionValue(textView, "itemPositionIndicatorTv");
            m0Var.setTextAndContentDescription(textView, (TextWithAccessibility) this.$positionLambda.invoke(Integer.valueOf(position + 1)));
            m0.this.p1().Y(position);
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
            ((v0) ((CallableReference) this).receiver).Z(result);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$10", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = m0.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$11", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = m0.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$12", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = m0.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$13", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = m0.this.new f(continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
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
            return m0.W1((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) ((AdaptedFunctionReference) this).receiver, hawkeyeMbpSelectionDetailsData, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lww/b;", "it", "", "<anonymous>", "(Lww/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$3", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<ww.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ww.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = m0.this.new h(continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            ww.b bVar = (ww.b) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m0.this.R1(bVar);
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
                m0.this.p1().V(cVar.getVid(), cVar.getPhysicalDevice());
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
                m0.this.m1().showBanner(mABannerConfig);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$8", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = m0.this.new k(continuation);
            kVar.L$0 = obj;
            return kVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldx/d;", "it", "", "<anonymous>", "(Ldx/d;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusFragmentNew$initViewModels$9", f = "HawkeyeMagicBandPlusFragmentNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<dx.d, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dx.d dVar, Continuation<? super Unit> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = m0.this.new l(continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        public final Object invokeSuspend(Object obj) {
            dx.d dVar = (dx.d) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(m0.this))) {
                m0.this.s1().u0(dVar);
                m0.this.p1().N(dVar);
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
                m0.r2(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.pairingFlowActivityLauncher = cVarRegisterForActivityResult;
        g.c<HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams> cVarRegisterForActivityResult2 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.n
            public final void a(Object obj) {
                m0.c1(this.a, (ChangeThemeResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.changeThemeLauncher = cVarRegisterForActivityResult2;
        g.c<ActiveFeaturesParams> cVarRegisterForActivityResult3 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.o
            public final void a(Object obj) {
                m0.Y0((ActiveFeaturesResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.activeFeaturesLauncher = cVarRegisterForActivityResult3;
        g.c<HawkeyeOtaUpdateScreenConfig> cVarRegisterForActivityResult4 = registerForActivityResult(new mw.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.p
            public final void a(Object obj) {
                m0.q2(this.a, (mw.b) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult4, "registerForActivityResult(...)");
        this.otaLauncher = cVarRegisterForActivityResult4;
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u A1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u) this.mediaStatusRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x F1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x) this.settingsRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.l H1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) this.sharedViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0 I1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0) this.updateRowViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void L1(final x0 state) throws NoWhenBranchMatchedException {
        jv.g gVar = this.binding;
        if (gVar != null) {
            if (state instanceof x0.Loading) {
                H1().A(new com.disney.wdpro.hawkeye.ui.hub.manage.l.b.RetryingObtainingProducts(cv.b.MAGIC_BAND_PLUS));
                x0.Loading loading = (x0.Loading) state;
                gVar.loaderLayout.setConfiguration((MALoaderLayout.Config) x1().a(loading.getLoaderCopy()));
                gVar.constraintLayoutWithStates.setState(tu.l.loading, 0, 0);
                String accessibilityText = loading.getLoaderCopy().getAccessibilityText();
                gVar.loaderLayout.setContentDescription(accessibilityText);
                MALoaderLayout mALoaderLayout = gVar.loaderLayout;
                Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "loaderLayout");
                announceForAccessibilityIfScreenReaderOn(mALoaderLayout, accessibilityText);
                return;
            }
            if (state instanceof x0.EmptyState) {
                gVar.constraintLayoutWithStates.setState(tu.l.empty, 0, 0);
                x0.EmptyState emptyState = (x0.EmptyState) state;
                gVar.linkNewMagicBandPlusBtn.configure(vu.a.a(emptyState.getLinkMoreText(), emptyState.getLinkMoreIcon(), E1(), u1()));
                j1().submitList((List) null);
                gVar.noMagicBandDescription.setText(emptyState.getEmptyMessage().getText());
                gVar.noMagicBandDescription.setContentDescription(emptyState.getEmptyMessage().getAccessibilityText());
                gVar.emptyMagicBandIcon.drawAsset(emptyState.getEmptyAsset());
                gVar.emptyMagicBandIcon.setContentDescription(emptyState.getEmptyAssetAccessibilityText());
                gVar.magicBandName.postDelayed(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.M1(this.a);
                    }
                }, 100L);
                return;
            }
            if (Intrinsics.areEqual(state, x0.b.INSTANCE)) {
                gVar.loaderLayout.setVisibility(8);
                MABannerFactory mABannerFactoryM1 = m1();
                String string = getString(tu.p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryM1.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
                return;
            }
            if (state instanceof x0.MagicBandsLoaded) {
                x0.MagicBandsLoaded magicBandsLoaded = (x0.MagicBandsLoaded) state;
                gVar.linkNewMagicBandPlusBtn.configure(vu.a.a(magicBandsLoaded.getLinkMoreText(), magicBandsLoaded.getLinkMoreIcon(), E1(), u1()));
                TextView textView = gVar.itemPositionIndicatorTv;
                Intrinsics.checkNotNullExpressionValue(textView, "itemPositionIndicatorTv");
                setTextAndContentDescription(textView, (TextWithAccessibility) magicBandsLoaded.a().invoke(Integer.valueOf(magicBandsLoaded.getDefaultPosition() + 1)));
                j1().submitList(magicBandsLoaded.e(), new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.N1(this.a, state);
                    }
                });
                e1(magicBandsLoaded.a(), magicBandsLoaded.getDefaultPosition());
                gVar.magicBandName.postDelayed(new Runnable() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.O1(this.a);
                    }
                }, 100L);
                return;
            }
            if (!(state instanceof x0.ProductFetchError)) {
                if (!(state instanceof x0.MBPStatusUpdated)) {
                    throw new NoWhenBranchMatchedException();
                }
                j1().submitList(((x0.MBPStatusUpdated) state).a());
            } else {
                x0.ProductFetchError productFetchError = (x0.ProductFetchError) state;
                H1().A(new com.disney.wdpro.hawkeye.ui.hub.manage.l.b.ErrorWhenObtaining(cv.b.MAGIC_BAND_PLUS, productFetchError.getEmptyScreenError().c(), productFetchError.getEmptyScreenError().d()));
                MABannerConfig bannerConfig = productFetchError.getBannerConfig();
                if (bannerConfig != null) {
                    m1().showBanner(bannerConfig);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(m0 m0Var) {
        MAHeaderHelper.requestFocusOnHeader$default(m0Var.getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(m0 m0Var, x0 x0Var) {
        m0Var.p1().Y(((x0.MagicBandsLoaded) x0Var).getDefaultPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(m0 m0Var) {
        MAHeaderHelper.requestFocusOnHeader$default(m0Var.getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void P1(y0 state) throws NoWhenBranchMatchedException {
        jv.g gVar = this.binding;
        if (gVar != null) {
            if (Intrinsics.areEqual(state, y0.b.INSTANCE)) {
                gVar.loaderLayout.setVisibility(8);
                MABannerFactory mABannerFactoryM1 = m1();
                String string = getString(tu.p.hawkeye_default_general_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mABannerFactoryM1.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
            } else if (state instanceof y0.MagicBandPlusDetailsFetched) {
                bx.c detailsModel = ((y0.MagicBandPlusDetailsFetched) state).getDetailsModel();
                if (detailsModel != null) {
                    T1(detailsModel);
                }
            } else if (state instanceof y0.LoadingDetails) {
                gVar.constraintLayoutWithStates.setState(tu.l.loadingBandDetails, 0, 0);
                y0.LoadingDetails loadingDetails = (y0.LoadingDetails) state;
                gVar.connectToMbpLoader.setConfiguration(r1(loadingDetails.getLoaderText()));
                TextView textView = gVar.magicBandName;
                Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
                setTextAndContentDescription(textView, loadingDetails.getMagicBandPlusName());
                d1(loadingDetails.getBatteryLevelInfo());
            } else if (Intrinsics.areEqual(state, y0.c.INSTANCE)) {
                Banner.dismissCurrentBanner();
            } else {
                if (!(state instanceof y0.DetailsBannerError)) {
                    throw new NoWhenBranchMatchedException();
                }
                m1().showBanner(((y0.DetailsBannerError) state).getBannerConfig());
            }
        }
        H1().z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void R1(ww.b mbpEvents) throws NoWhenBranchMatchedException {
        if (!Intrinsics.areEqual(mbpEvents, ww.b.a.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        dv.c cVar = this.permissionsRequestor;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsRequestor");
            cVar = null;
        }
        cVar.q();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void S1(HawkeyeManageDetailsSectionView section, HawkeyeManageDetailsSectionView.d uiModel) throws NoWhenBranchMatchedException {
        if (uiModel == null) {
            section.setVisibility(8);
        } else {
            section.setVisibility(0);
            section.setUpView(uiModel);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void T1(bx.c bandModel) throws NoWhenBranchMatchedException {
        TextView textView;
        jv.g gVar = this.binding;
        if (gVar != null && (textView = gVar.magicBandName) != null) {
            setTextAndContentDescription(textView, bandModel.getProductName());
        }
        i1(bandModel);
    }

    private final void U1() {
        dv.e eVar = new dv.e(D1(), new b(p1()));
        this.permissionsRequestor = eVar;
        getLifecycle().a(eVar);
    }

    private final void V1() {
        p1().getViewState().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.q
            public final Object invoke(Object obj) {
                return m0.X1(this.a, (x0) obj);
            }
        }));
        po0.k.P(po0.k.U(p1().L(), new g(s1())), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(p1().M(), new h(null)), androidx.lifecycle.f0.a(this));
        s1().o0().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.i0
            public final Object invoke(Object obj) {
                return m0.Y1(this.a, (y0) obj);
            }
        }));
        po0.k.P(po0.k.U(s1().q0(), new i(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(s1().n0(), new j(null)), androidx.lifecycle.f0.a(this));
        final jv.g gVar = this.binding;
        if (gVar != null) {
            n1().z().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.j0
                public final Object invoke(Object obj) {
                    return m0.a2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            I1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.k0
                public final Object invoke(Object obj) {
                    return m0.b2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            v1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.l0
                public final Object invoke(Object obj) {
                    return m0.c2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            F1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.g
                public final Object invoke(Object obj) {
                    return m0.d2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            A1().B().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.h
                public final Object invoke(Object obj) {
                    return m0.e2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            y1().A().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.i
                public final Object invoke(Object obj) {
                    return m0.f2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            v1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.j
                public final Object invoke(Object obj) {
                    return m0.g2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            F1().t().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.k
                public final Object invoke(Object obj) {
                    return m0.h2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            A1().B().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.b0
                public final Object invoke(Object obj) {
                    return m0.i2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
            y1().A().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.f0
                public final Object invoke(Object obj) {
                    return m0.j2(this.a, gVar, (HawkeyeManageDetailsSectionView.d) obj);
                }
            }));
        }
        po0.k.P(po0.k.U(A1().A(), new k(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(y1().z(), new l(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(F1().s(), new c(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(v1().s(), new d(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(I1().s(), new e(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(n1().y(), new f(null)), androidx.lifecycle.f0.a(this));
        H1().r().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.g0
            public final Object invoke(Object obj) {
                return m0.k2(this.a, (HawkeyeManageViewGuestSelection) obj);
            }
        }));
        H1().v().observe(getViewLifecycleOwner(), new m(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.h0
            public final Object invoke(Object obj) {
                return m0.l2(this.a, (cv.b) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object W1(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d dVar, HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData, Continuation continuation) {
        dVar.k0(hawkeyeMbpSelectionDetailsData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit X1(m0 m0Var, x0 x0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(x0Var);
        m0Var.L1(x0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(ActiveFeaturesResult activeFeaturesResult) {
        Intrinsics.checkNotNullParameter(activeFeaturesResult, "it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Y1(m0 m0Var, y0 y0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(y0Var);
        m0Var.P1(y0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAAssetView.MAAssetViewConfig Z0(m0 m0Var) {
        return new MAAssetView.MAAssetViewConfig(m0Var.E1(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f a1(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f) v1.d(m0Var, m0Var.o1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.bluetoothSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "bluetoothSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider6;
        Intrinsics.checkNotNullExpressionValue(view, "divider6");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 b1(m0 m0Var) {
        return (v0) v1.d(m0Var, m0Var.q1()).a(v0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit b2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.mbPlusUpdatesSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "mbPlusUpdatesSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider3;
        Intrinsics.checkNotNullExpressionValue(view, "divider3");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(m0 m0Var, ChangeThemeResult changeThemeResult) {
        Intrinsics.checkNotNullParameter(changeThemeResult, "changeThemeResult");
        m0Var.s1().v0(changeThemeResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lightUpThemeSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lightUpThemeSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    private final void d1(HawkeyeMagicBandPlusBatteryInformation batteryInformation) {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2;
        if (batteryInformation == null) {
            jv.g gVar = this.binding;
            if (gVar == null || (hawkeyeManageDetailsSectionView2 = gVar.activationStatusSection) == null) {
                return;
            }
            hawkeyeManageDetailsSectionView2.setSecondaryStatus(null);
            return;
        }
        MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(14.0f);
        MAIconWithTextCompoundView.Config config = new MAIconWithTextCompoundView.Config(new MATextStyleConfig(batteryInformation.getStatus(), Integer.valueOf(tu.q.TWDCFont_Light_B2_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MAAssetTypeConfig(E1(), u1(), new MASize(mADimensionInDp, mADimensionInDp), batteryInformation.getBatteryIcon()));
        jv.g gVar2 = this.binding;
        if (gVar2 == null || (hawkeyeManageDetailsSectionView = gVar2.activationStatusSection) == null) {
            return;
        }
        hawkeyeManageDetailsSectionView.setSecondaryStatus(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit d2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.settingsSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "settingsSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    private final void e1(Function1<? super Integer, TextWithAccessibility> positionLambda, int defaultPosition) {
        final jv.g gVar = this.binding;
        if (gVar != null) {
            gVar.magicBandsViewPager.j(new a(gVar, positionLambda));
            gVar.magicBandsViewPager.setOffscreenPageLimit(2);
            gVar.magicBandsViewPager.getChildAt(0).setOverScrollMode(2);
            gVar.magicBandsViewPager.setPageTransformer(C1().b(new HawkeyePageTransformerConfiguration(0, 0.76328695f, null, 4, null)));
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
                    return m0.f1(gVar, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.activationStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "activationStatusSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f1(jv.g gVar, boolean z) {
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
    public static final Unit f2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lostFoundStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lostFoundStatusSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider5;
        Intrinsics.checkNotNullExpressionValue(view, "divider5");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d g1(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) v1.d(m0Var, m0Var.t1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lightUpThemeSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lightUpThemeSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.settingsSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "settingsSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i1(bx.c bandModel) throws NoWhenBranchMatchedException {
        d1(bandModel.getBatteryInfo());
        jv.g gVar = this.binding;
        if (gVar != null) {
            if (bandModel instanceof bx.c.MagicBandPlusDetailsActive) {
                gVar.constraintLayoutWithStates.setState(tu.l.bandActivated, 0, 0);
                bx.c.MagicBandPlusDetailsActive magicBandPlusDetailsActive = (bx.c.MagicBandPlusDetailsActive) bandModel;
                if (magicBandPlusDetailsActive.getConnectionLoader() != null) {
                    MALoaderLayout mALoaderLayout = gVar.connectToMbpLoader;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout, "connectToMbpLoader");
                    mALoaderLayout.setVisibility(0);
                    gVar.connectToMbpLoader.setConfiguration(r1(magicBandPlusDetailsActive.getConnectionLoader()));
                } else {
                    MALoaderLayout mALoaderLayout2 = gVar.connectToMbpLoader;
                    Intrinsics.checkNotNullExpressionValue(mALoaderLayout2, "connectToMbpLoader");
                    mALoaderLayout2.setVisibility(8);
                }
                n1().A(magicBandPlusDetailsActive.getPairingState());
                I1().v(magicBandPlusDetailsActive.getSoftwareState());
                v1().u(magicBandPlusDetailsActive.getThemeChange());
                F1().u(magicBandPlusDetailsActive.getSettings());
                A1().E(magicBandPlusDetailsActive.getReportLostBand());
                y1().D(magicBandPlusDetailsActive.getReportLostBand());
            } else if (bandModel instanceof bx.c.MagicBandPlusDetailsInactive) {
                gVar.constraintLayoutWithStates.setState(tu.l.bandDeactivated, 0, 0);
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
                A1().E(((bx.c.MagicBandPlusDetailsInactive) bandModel).getActivateBand());
            } else {
                if (!(bandModel instanceof bx.c.MagicBandPlusDetailsRetrievalError)) {
                    throw new NoWhenBranchMatchedException();
                }
                gVar.constraintLayoutWithStates.setState(tu.l.error, 0, 0);
                TextView textView = gVar.magicBandName;
                Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
                bx.c.MagicBandPlusDetailsRetrievalError magicBandPlusDetailsRetrievalError = (bx.c.MagicBandPlusDetailsRetrievalError) bandModel;
                setTextAndContentDescription(textView, magicBandPlusDetailsRetrievalError.getProductName());
                gVar.errorIconImageView.drawAsset(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().c());
                gVar.errorDescription.setText(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().d().getText());
                gVar.errorIconWithDescriptionAccessibilityView.setContentDescription(magicBandPlusDetailsRetrievalError.getErrorTextWithIcon().d().getAccessibilityText());
                m1().showBanner(magicBandPlusDetailsRetrievalError.getBannerConfig());
            }
            H1().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.activationStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "activationStatusSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        return Unit.INSTANCE;
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.w0().h().b(new zw.j(this, this)).a(new yu.a(this)).build().a(this);
    }

    private final void initViews() {
        jv.g gVar = this.binding;
        if (gVar != null) {
            gVar.emptyMagicBandIcon.configure(l1());
            gVar.constraintLayoutWithStates.loadLayoutDescription(tu.r.hawkeye_magicbands_plus_constraintlayout_states);
            gVar.magicBandsViewPager.setAdapter(j1());
            gVar.magicBandsViewPager.setClipChildren(false);
            gVar.magicBandsViewPager.setClipToPadding(false);
            gVar.errorIconImageView.configure(new MAAssetView.MAAssetViewConfig(E1(), new MADrawable.MADrawableRes(tu.j.avatar_placeholder), (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
            TextView textView = gVar.magicBandName;
            Intrinsics.checkNotNullExpressionValue(textView, "magicBandName");
            setMAAccessibilityHeading(textView, true);
            MAHyperionButton mAHyperionButton = gVar.linkNewMagicBandPlusBtn;
            mAHyperionButton.setPadding(mAHyperionButton.getPaddingLeft(), 0, gVar.linkNewMagicBandPlusBtn.getPaddingRight(), 0);
            MAHyperionButton mAHyperionButton2 = gVar.linkNewMagicBandPlusBtn;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton2, "linkNewMagicBandPlusBtn");
            ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton2, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.f
                public final Object invoke() {
                    return m0.m2(this.a);
                }
            }, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j2(m0 m0Var, jv.g gVar, HawkeyeManageDetailsSectionView.d dVar) throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = gVar.lostFoundStatusSection;
        Intrinsics.checkNotNullExpressionValue(hawkeyeManageDetailsSectionView, "lostFoundStatusSection");
        m0Var.S1(hawkeyeManageDetailsSectionView, dVar);
        View view = gVar.divider5;
        Intrinsics.checkNotNullExpressionValue(view, "divider5");
        view.setVisibility(dVar != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k2(m0 m0Var, HawkeyeManageViewGuestSelection hawkeyeManageViewGuestSelection) {
        v0 v0VarP1 = m0Var.p1();
        HawkeyeHubGuest guest = hawkeyeManageViewGuestSelection.getGuest();
        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = new HawkeyeGuestAnalyticsData(m0Var.H1().getNumberOfUsers(), new HawkeyeGuestAnalyticsData.CurrentGuest(m0Var.H1().getPositionOfUser(), hawkeyeManageViewGuestSelection.getGuest().e()));
        HawkeyeDefaultMedia defaultMedia = hawkeyeManageViewGuestSelection.getDefaultMedia();
        String vid = defaultMedia != null ? defaultMedia.getVid() : null;
        HawkeyeDefaultMedia defaultMedia2 = hawkeyeManageViewGuestSelection.getDefaultMedia();
        v0VarP1.Q(guest, hawkeyeGuestAnalyticsData, vid, defaultMedia2 != null ? defaultMedia2.getCategory() : null);
        return Unit.INSTANCE;
    }

    private final MAAssetView.MAAssetViewConfig l1() {
        return (MAAssetView.MAAssetViewConfig) this.assetViewConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l2(m0 m0Var, cv.b bVar) {
        m0Var.p1().K(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m2(m0 m0Var) {
        m0Var.p1().R();
        return Unit.INSTANCE;
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f n1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f) this.bluetoothRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i n2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i) v1.d(m0Var, m0Var.w1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o o2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o) v1.d(m0Var, m0Var.z1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v0 p1() {
        return (v0) this.carouselViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u p2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u) v1.d(m0Var, m0Var.B1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(m0 m0Var, mw.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "result");
        m0Var.s1().y0(bVar);
    }

    private final MALoaderLayout.Config r1(TextWithAccessibility loaderText) {
        return new MALoaderLayout.Config(u1(), new MALoaderLayout.LoaderType.MALoaderAsset(new MAAssetType.MALottieAsset.MALocalLottieAsset(tu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), E1(), new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), (MALoaderLayout.LoaderGravity) null, new MAPadding((MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null), (String) null, 40, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, Integer.valueOf(tu.q.HawkeyeMbpConnectionLoaderText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionInDp(8.0f), MALoaderLayout.DescriptionPosition.BELOW_LOADER, (MALoaderLayout.ElapsedTimeMessage) null, 8, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(m0 m0Var, Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        m0Var.s1().z0(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d s1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d) this.detailsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x s2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x) v1.d(m0Var, m0Var.G1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.l t2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.l) v1.c(m0Var.requireParentFragment()).a(com.disney.wdpro.hawkeye.ui.hub.manage.l.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0 u2(m0 m0Var) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0) v1.d(m0Var, m0Var.J1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i v1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i) this.lightUpThemeRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o y1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o) this.mediaSecondaryStatusRowViewModel.getValue();
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> B1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.u> mAViewModelFactory = this.mediaStatusRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaStatusRowViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.common.c C1() {
        com.disney.wdpro.hawkeye.ui.common.c cVar = this.pageTransformerFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformerFactory");
        return null;
    }

    @NotNull
    public final dv.e.a D1() {
        dv.e.a aVar = this.permissionsInvokerInput;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsInvokerInput");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory E1() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> G1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.x> mAViewModelFactory = this.settingsRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settingsRowViewModelFactory");
        return null;
    }

    @Override // cx.a
    public void J(@NotNull HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.changeThemeLauncher.a(params);
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> J1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a0> mAViewModelFactory = this.updateRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateRowViewModelFactory");
        return null;
    }

    @Override // cx.a
    public void d(@NotNull HawkeyeOtaUpdateScreenConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.otaLauncher.a(params);
    }

    @Override // cx.a
    public void f(@NotNull HawkeyePairingFlowActivity.HawkeyePairingData params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.pairingFlowActivityLauncher.a(params);
    }

    @Override // cx.a
    public void g(@NotNull ActiveFeaturesParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.activeFeaturesLauncher.a(params);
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
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a j1() {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a aVar = this.adapter;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public final MABannerFactory m1() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> o1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.f> mAViewModelFactory = this.bluetoothRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothRowViewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        p1().onBackPressed();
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
        jv.g gVarC = jv.g.c(inflater, container, false);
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
        if (H1().v().getValue() == cv.b.MAGIC_BAND_PLUS) {
            p1().I();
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
        U1();
        initViews();
        V1();
    }

    @NotNull
    public final MAViewModelFactory<v0> q1() {
        MAViewModelFactory<v0> mAViewModelFactory = this.carouselViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("carouselViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d> t1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d> mAViewModelFactory = this.detailsViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailsViewModelFactory");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> u1() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionTransformer");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> w1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.i> mAViewModelFactory = this.lightUpThemeRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightUpThemeRowViewModelFactory");
        return null;
    }

    @NotNull
    public final bv.a<MALoaderLayout.Config> x1() {
        bv.a<MALoaderLayout.Config> aVar = this.loaderConfigurationProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfigurationProvider");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> z1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.o> mAViewModelFactory = this.mediaSecondaryStatusRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaSecondaryStatusRowViewModelFactory");
        return null;
    }
}
