package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.ChangeThemeResult;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.ActiveFeaturesResult;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.HawkeyePhotoPassPopupModalActivity;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.navigation.PhotoPassPopupUnlinkMBPResult;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.AssignAdmissionResult;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.disney.wdpro.support.dialog.Banner;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.reflect.KFunction;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pw.ActiveFeaturesParams;
import tw.HawkeyeMbpSelectionDetailsData;
import yw.HawkeyeGuestAnalyticsData;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ã\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004ä\u0001å\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J-\u0010<\u001a\u0004\u0018\u00010;2\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010\u0006J\u0017\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\t2\u0006\u0010D\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010D\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010D\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010D\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\t2\u0006\u0010D\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UR(\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR(\u0010g\u001a\b\u0012\u0004\u0012\u00020f0e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR(\u0010n\u001a\b\u0012\u0004\u0012\u00020m0e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bn\u0010h\u001a\u0004\bo\u0010j\"\u0004\bp\u0010lR(\u0010r\u001a\b\u0012\u0004\u0012\u00020q0e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\br\u0010h\u001a\u0004\bs\u0010j\"\u0004\bt\u0010lR(\u0010v\u001a\b\u0012\u0004\u0012\u00020u0e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bv\u0010h\u001a\u0004\bw\u0010j\"\u0004\bx\u0010lR(\u0010z\u001a\b\u0012\u0004\u0012\u00020y0e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bz\u0010h\u001a\u0004\b{\u0010j\"\u0004\b|\u0010lR)\u0010~\u001a\b\u0012\u0004\u0012\u00020}0e8\u0000@\u0000X\u0081.¢\u0006\u0013\n\u0004\b~\u0010h\u001a\u0004\b\u007f\u0010j\"\u0005\b\u0080\u0001\u0010lR-\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010e8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010h\u001a\u0005\b\u0083\u0001\u0010j\"\u0005\b\u0084\u0001\u0010lR-\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010e8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010h\u001a\u0005\b\u0087\u0001\u0010j\"\u0005\b\u0088\u0001\u0010lR-\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010e8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010h\u001a\u0005\b\u008b\u0001\u0010j\"\u0005\b\u008c\u0001\u0010lR-\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010e8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010h\u001a\u0005\b\u008f\u0001\u0010j\"\u0005\b\u0090\u0001\u0010lR-\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010e8\u0000@\u0000X\u0081.¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010h\u001a\u0005\b\u0093\u0001\u0010j\"\u0005\b\u0094\u0001\u0010lR*\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R*\u0010¤\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010«\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R \u0010±\u0001\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R \u0010µ\u0001\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0001\u0010®\u0001\u001a\u0006\b³\u0001\u0010´\u0001R \u0010¹\u0001\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0001\u0010®\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R \u0010½\u0001\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010®\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R \u0010Á\u0001\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0001\u0010®\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R \u0010Å\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010®\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R!\u0010É\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0001\u0010®\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R!\u0010Í\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010®\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R!\u0010Ñ\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010®\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R!\u0010Õ\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÒ\u0001\u0010®\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R!\u0010Ù\u0001\u001a\u00030\u0091\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÖ\u0001\u0010®\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R)\u0010Ü\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010G0G0Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R)\u0010Þ\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010J0J0Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ý\u0001R)\u0010ß\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010C0C0Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Ý\u0001R'\u0010à\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010M0M0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010Ý\u0001R'\u0010á\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010P0P0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ý\u0001R'\u0010â\u0001\u001a\u0012\u0012\r\u0012\u000b Û\u0001*\u0004\u0018\u00010S0S0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010Ý\u0001¨\u0006ô\u0001²\u0006\u0010\u0010ç\u0001\u001a\u0005\u0018\u00010æ\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010é\u0001\u001a\u0005\u0018\u00010è\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ì\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010í\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010î\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ï\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ð\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ñ\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ò\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002²\u0006\u0010\u0010ó\u0001\u001a\u0005\u0018\u00010ê\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose;", "Landroidx/fragment/app/Fragment;", "Luw/a;", "Ltu/f;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "<init>", "()V", "", "position", "", "j2", "(I)V", "I1", "initDependencyInjection", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose$HawkeyeDLRMbpDetailsArgs;", "fragmentArgs", "L1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose$HawkeyeDLRMbpDetailsArgs;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "state", "H1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;)V", "Lww/b;", "mbpEvents", "G1", "(Lww/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "o2", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;)V", "Lcv/a;", "headerIcon", "T0", "(Lcv/a;)V", "Ltw/b;", MMEConstants.CUSTOM_INFO_LOG, OlciNewRelicUtils.OLCI_ERROR_TYPE_E1, "(Ltw/b;)V", "Ltw/f;", "bannerEvent", "F1", "(Ltw/f;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "D1", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loadingDescription", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "o1", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "Ltw/d;", "bandModel", "i2", "(Ltw/d;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onBackPressed", "()Z", "onStop", "onResume", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "params", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;", "f", "(Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$HawkeyePairingData;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;", "d0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeModalFragment$DLRChangeThemeModalFragmentParams;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;", "e", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$AssignAdmissionParams;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;", "u", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/HawkeyePhotoPassPopupModalActivity$PhotoPassPopUpParams;)V", "Lpw/a;", "g", "(Lpw/a;)V", "Lbv/a;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderConfigurationProvider", "Lbv/a;", "v1", "()Lbv/a;", "setLoaderConfigurationProvider$hawkeye_ui_release", "(Lbv/a;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "l1", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$hawkeye_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0;", "carouselViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "j1", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setCarouselViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d;", "detailsViewModelFactory", "n1", "setDetailsViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/m;", "bluetoothRowViewModelFactory", "g1", "setBluetoothRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/c0;", "updateRowViewModelFactory", "C1", "setUpdateRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/p;", "lightUpThemeRowViewModelFactory", "q1", "setLightUpThemeRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/z;", "settingsRowViewModelFactory", "A1", "setSettingsRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/t;", "linkedBandRowViewModelFactory", "s1", "setLinkedBandRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/f;", "assignAdmissionRowViewModelFactory", "d1", "setAssignAdmissionRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/e0;", "reportLostRowViewModelFactory", "x1", "setReportLostRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/b;", "activateBandRowViewModelFactory", "b1", "setActivateBandRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/w;", "linkedStatusRowViewModelFactory", "u1", "setLinkedStatusRowViewModelFactory$hawkeye_ui_release", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "e1", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setBannerFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Ldv/e$a;", "permissionsInvokerInput", "Ldv/e$a;", "w1", "()Ldv/e$a;", "setPermissionsInvokerInput$hawkeye_ui_release", "(Ldv/e$a;)V", "Ldv/c;", "permissionsRequestor", "Ldv/c;", "carouselViewModel$delegate", "Lkotlin/Lazy;", "i1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0;", "carouselViewModel", "detailsViewModel$delegate", "m1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d;", "detailsViewModel", "bluetoothRowViewModel$delegate", "f1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/m;", "bluetoothRowViewModel", "updateRowViewModel$delegate", "B1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/c0;", "updateRowViewModel", "lightUpThemeRowViewModel$delegate", "p1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/p;", "lightUpThemeRowViewModel", "settingsRowViewModel$delegate", "z1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/z;", "settingsRowViewModel", "linkedBandRowViewModel$delegate", "r1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/t;", "linkedBandRowViewModel", "assignAdmissionRowViewModel$delegate", "c1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/f;", "assignAdmissionRowViewModel", "reportLostViewModel$delegate", "y1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/e0;", "reportLostViewModel", "activateBandRowViewModel$delegate", "a1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/b;", "activateBandRowViewModel", "linkedStatusRowViewModel$delegate", "t1", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/w;", "linkedStatusRowViewModel", "Lg/c;", "kotlin.jvm.PlatformType", "pairingFlowActivityLauncher", "Lg/c;", "changeThemeLauncher", "otaLauncher", "assignAdmissionLauncher", "photoPassPopupLauncher", "activeFeaturesLauncher", "Companion", "HawkeyeDLRMbpDetailsArgs", "a", "Ltw/g;", "carouselState", "Ltw/c;", "selectedMbpBaseDetailsState", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "updateRowState", "bluetoothState", "lightUpThemeState", "settingsState", "linkedBandState", "assignAdmissionState", "reportLostState", "activateRowState", "linkedStatusRowState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusFragmentCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusFragmentCompose.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,588:1\n1#2:589\n10#3,3:590\n13#3:594\n10#3,3:595\n13#3:599\n10#3,3:600\n13#3:604\n10#3,3:605\n13#3:609\n10#3,3:610\n13#3:614\n10#3,3:615\n13#3:619\n10#3,3:620\n13#3:624\n10#3,3:625\n13#3:629\n10#3,3:630\n13#3:634\n10#3,3:635\n13#3:639\n10#3,3:640\n13#3:644\n10#4:593\n10#4:598\n10#4:603\n10#4:608\n10#4:613\n10#4:618\n10#4:623\n10#4:628\n10#4:633\n10#4:638\n10#4:643\n113#5:645\n1282#6,6:646\n85#7:652\n85#7:653\n85#7:654\n85#7:655\n85#7:656\n85#7:657\n85#7:658\n85#7:659\n85#7:660\n85#7:661\n85#7:662\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusFragmentCompose.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose\n*L\n159#1:590,3\n159#1:594\n163#1:595,3\n163#1:599\n168#1:600,3\n168#1:604\n171#1:605,3\n171#1:609\n174#1:610,3\n174#1:614\n177#1:615,3\n177#1:619\n180#1:620,3\n180#1:624\n183#1:625,3\n183#1:629\n186#1:630,3\n186#1:634\n189#1:635,3\n189#1:639\n192#1:640,3\n192#1:644\n159#1:593\n163#1:598\n168#1:603\n171#1:608\n174#1:613\n177#1:618\n180#1:623\n183#1:628\n186#1:633\n189#1:638\n192#1:643\n216#1:645\n228#1:646,6\n202#1:652\n203#1:653\n204#1:654\n205#1:655\n206#1:656\n207#1:657\n208#1:658\n209#1:659\n210#1:660\n211#1:661\n212#1:662\n*E\n"})
public final class HawkeyeMagicBandPlusFragmentCompose extends Fragment implements uw.a, tu.f, MALoaderExtensions, TraceFieldInterface {

    @NotNull
    private static final String MBP_DLR_FRAGMENT_ARGS = "MBP_DLR_FRAGMENT_ARGS";
    public Trace _nr_trace;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b> activateBandRowViewModelFactory;

    @NotNull
    private final g.c<ActiveFeaturesParams> activeFeaturesLauncher;

    @NotNull
    private final g.c<HawkeyeAssignAdmissionActivity.AssignAdmissionParams> assignAdmissionLauncher;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f> assignAdmissionRowViewModelFactory;

    @Inject
    public MABannerFactory bannerFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m> bluetoothRowViewModelFactory;

    @Inject
    public MAViewModelFactory<o0> carouselViewModelFactory;

    @NotNull
    private g.c<HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams> changeThemeLauncher;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d> detailsViewModelFactory;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p> lightUpThemeRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t> linkedBandRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w> linkedStatusRowViewModelFactory;

    @Inject
    public bv.a<MALoaderLayout.Config> loaderConfigurationProvider;

    @NotNull
    private g.c<HawkeyeOtaUpdateScreenConfig> otaLauncher;

    @NotNull
    private g.c<HawkeyePairingFlowActivity.HawkeyePairingData> pairingFlowActivityLauncher;

    @Inject
    public dv.e.a permissionsInvokerInput;
    private dv.c permissionsRequestor;

    @NotNull
    private final g.c<HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams> photoPassPopupLauncher;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0> reportLostRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z> settingsRowViewModelFactory;

    @Inject
    public MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0> updateRowViewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: carouselViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carouselViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.r
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.X0(this.a);
        }
    });

    /* JADX INFO: renamed from: detailsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailsViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.c0
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.Z0(this.a);
        }
    });

    /* JADX INFO: renamed from: bluetoothRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bluetoothRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.h
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.W0(this.a);
        }
    });

    /* JADX INFO: renamed from: updateRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy updateRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.i
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.q2(this.a);
        }
    });

    /* JADX INFO: renamed from: lightUpThemeRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lightUpThemeRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.j
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.S1(this.a);
        }
    });

    /* JADX INFO: renamed from: settingsRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy settingsRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.k
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.p2(this.a);
        }
    });

    /* JADX INFO: renamed from: linkedBandRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy linkedBandRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.l
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.T1(this.a);
        }
    });

    /* JADX INFO: renamed from: assignAdmissionRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy assignAdmissionRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.m
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.V0(this.a);
        }
    });

    /* JADX INFO: renamed from: reportLostViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reportLostViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.n
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.n2(this.a);
        }
    });

    /* JADX INFO: renamed from: activateBandRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activateBandRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.R0(this.a);
        }
    });

    /* JADX INFO: renamed from: linkedStatusRowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy linkedStatusRowViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.v
        public final Object invoke() {
            return HawkeyeMagicBandPlusFragmentCompose.U1(this.a);
        }
    });

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u0014R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose$HawkeyeDLRMbpDetailsArgs;", "Landroid/os/Parcelable;", "", "guestSwid", "defaultBandVid", "", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "magicBandList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeDLRMbpDetailsArgs implements Parcelable {

        @NotNull
        private final String defaultBandVid;

        @NotNull
        private final String guestSwid;

        @NotNull
        private final List<HawkeyeProduct> magicBandList;

        @NotNull
        public static final Parcelable.Creator<HawkeyeDLRMbpDetailsArgs> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeDLRMbpDetailsArgs> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeDLRMbpDetailsArgs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(HawkeyeDLRMbpDetailsArgs.class.getClassLoader()));
                }
                return new HawkeyeDLRMbpDetailsArgs(string, string2, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeDLRMbpDetailsArgs[] newArray(int i) {
                return new HawkeyeDLRMbpDetailsArgs[i];
            }
        }

        public HawkeyeDLRMbpDetailsArgs(@NotNull String str, @NotNull String str2, @NotNull List<HawkeyeProduct> list) {
            Intrinsics.checkNotNullParameter(str, "guestSwid");
            Intrinsics.checkNotNullParameter(str2, "defaultBandVid");
            Intrinsics.checkNotNullParameter(list, "magicBandList");
            this.guestSwid = str;
            this.defaultBandVid = str2;
            this.magicBandList = list;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDefaultBandVid() {
            return this.defaultBandVid;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getGuestSwid() {
            return this.guestSwid;
        }

        @NotNull
        public final List<HawkeyeProduct> c() {
            return this.magicBandList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeDLRMbpDetailsArgs)) {
                return false;
            }
            HawkeyeDLRMbpDetailsArgs hawkeyeDLRMbpDetailsArgs = (HawkeyeDLRMbpDetailsArgs) other;
            return Intrinsics.areEqual(this.guestSwid, hawkeyeDLRMbpDetailsArgs.guestSwid) && Intrinsics.areEqual(this.defaultBandVid, hawkeyeDLRMbpDetailsArgs.defaultBandVid) && Intrinsics.areEqual(this.magicBandList, hawkeyeDLRMbpDetailsArgs.magicBandList);
        }

        public int hashCode() {
            return (((this.guestSwid.hashCode() * 31) + this.defaultBandVid.hashCode()) * 31) + this.magicBandList.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeDLRMbpDetailsArgs(guestSwid=" + this.guestSwid + ", defaultBandVid=" + this.defaultBandVid + ", magicBandList=" + this.magicBandList + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestSwid);
            dest.writeString(this.defaultBandVid);
            List<HawkeyeProduct> list = this.magicBandList;
            dest.writeInt(list.size());
            Iterator<HawkeyeProduct> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), flags);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusFragmentCompose$a;", "", "<init>", "()V", "", "swid", "defaultBandId", "", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "magicBandList", "", "noPush", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", HawkeyeMagicBandPlusFragmentCompose.MBP_DLR_FRAGMENT_ARGS, "Ljava/lang/String;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry a(@NotNull String swid, @NotNull String defaultBandId, @NotNull List<HawkeyeProduct> magicBandList, boolean noPush) {
            Intrinsics.checkNotNullParameter(swid, "swid");
            Intrinsics.checkNotNullParameter(defaultBandId, "defaultBandId");
            Intrinsics.checkNotNullParameter(magicBandList, "magicBandList");
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeMagicBandPlusFragmentCompose.MBP_DLR_FRAGMENT_ARGS, new HawkeyeDLRMbpDetailsArgs(swid, defaultBandId, magicBandList));
            HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose = new HawkeyeMagicBandPlusFragmentCompose();
            hawkeyeMagicBandPlusFragmentCompose.setArguments(bundle);
            FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(hawkeyeMagicBandPlusFragmentCompose);
            if (noPush) {
                bVar.m();
                bVar.withAnimations(new NavigationEntry.b(0, 0));
            } else {
                bVar.withAnimations(new com.disney.wdpro.support.anim.g());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVar.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$10", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = HawkeyeMagicBandPlusFragmentCompose.this.new b(continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$11", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = HawkeyeMagicBandPlusFragmentCompose.this.new c(continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$12", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = HawkeyeMagicBandPlusFragmentCompose.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$13", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = HawkeyeMagicBandPlusFragmentCompose.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$14", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = HawkeyeMagicBandPlusFragmentCompose.this.new f(continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$15", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = HawkeyeMagicBandPlusFragmentCompose.this.new g(continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$16", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = HawkeyeMagicBandPlusFragmentCompose.this.new h(continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvw/c;", "it", "", "<anonymous>", "(Lvw/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$17", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<vw.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(vw.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = HawkeyeMagicBandPlusFragmentCompose.this.new i(continuation);
            iVar.L$0 = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            vw.c cVar = (vw.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.m1().v0(cVar);
                HawkeyeMagicBandPlusFragmentCompose.this.i1().n0(cVar);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class j extends AdaptedFunctionReference implements Function2<HawkeyeMbpSelectionDetailsData, Continuation<? super Unit>, Object>, SuspendFunction {
        j(Object obj) {
            super(2, obj, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d.class, "fetchDetails", "fetchDetails(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/model/HawkeyeMbpSelectionDetailsData;)V", 4);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData, Continuation<? super Unit> continuation) {
            return HawkeyeMagicBandPlusFragmentCompose.M1((com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d) ((AdaptedFunctionReference) this).receiver, hawkeyeMbpSelectionDetailsData, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lww/b;", "it", "", "<anonymous>", "(Lww/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$4", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<ww.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ww.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = HawkeyeMagicBandPlusFragmentCompose.this.new k(continuation);
            kVar.L$0 = obj;
            return kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            ww.b bVar = (ww.b) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeMagicBandPlusFragmentCompose.this.G1(bVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ltw/f;", "it", "", "<anonymous>", "(Ltw/f;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$7", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<tw.f, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(tw.f fVar, Continuation<? super Unit> continuation) {
            return create(fVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = HawkeyeMagicBandPlusFragmentCompose.this.new l(continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            tw.f fVar = (tw.f) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeMagicBandPlusFragmentCompose.this.F1(fVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ltw/b;", "it", "", "<anonymous>", "(Ltw/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$8", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<tw.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(tw.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = HawkeyeMagicBandPlusFragmentCompose.this.new m(continuation);
            mVar.L$0 = obj;
            return mVar;
        }

        public final Object invokeSuspend(Object obj) {
            tw.b bVar = (tw.b) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeMagicBandPlusFragmentCompose.this.E1(bVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d$c;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d$c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose$initViewModels$9", f = "HawkeyeMagicBandPlusFragmentCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d.HawkeyeMbpRefreshEvent, Continuation<? super Unit>, Object> {
        int label;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d.HawkeyeMbpRefreshEvent cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeMagicBandPlusFragmentCompose.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (kotlinx.coroutines.q0.i(androidx.lifecycle.f0.a(HawkeyeMagicBandPlusFragmentCompose.this))) {
                HawkeyeMagicBandPlusFragmentCompose.this.i1().L0();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class o extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        o(Object obj) {
            super(1, obj, HawkeyeMagicBandPlusFragmentCompose.class, "onMbpSelectionChanged", "onMbpSelectionChanged(I)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ((HawkeyeMagicBandPlusFragmentCompose) ((CallableReference) this).receiver).j2(i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class p implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        p(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    public HawkeyeMagicBandPlusFragmentCompose() {
        g.c<HawkeyePairingFlowActivity.HawkeyePairingData> cVarRegisterForActivityResult = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.link.pairing.c(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.w
            public final void a(Object obj) {
                HawkeyeMagicBandPlusFragmentCompose.l2(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.pairingFlowActivityLauncher = cVarRegisterForActivityResult;
        g.c<HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams> cVarRegisterForActivityResult2 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.m(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.x
            public final void a(Object obj) {
                HawkeyeMagicBandPlusFragmentCompose.Y0(this.a, (ChangeThemeResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.changeThemeLauncher = cVarRegisterForActivityResult2;
        g.c<HawkeyeOtaUpdateScreenConfig> cVarRegisterForActivityResult3 = registerForActivityResult(new mw.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.y
            public final void a(Object obj) {
                HawkeyeMagicBandPlusFragmentCompose.k2(this.a, (mw.b) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.otaLauncher = cVarRegisterForActivityResult3;
        g.c<HawkeyeAssignAdmissionActivity.AssignAdmissionParams> cVarRegisterForActivityResult4 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.z
            public final void a(Object obj) {
                HawkeyeMagicBandPlusFragmentCompose.U0(this.a, (AssignAdmissionResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult4, "registerForActivityResult(...)");
        this.assignAdmissionLauncher = cVarRegisterForActivityResult4;
        g.c<HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams> cVarRegisterForActivityResult5 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.navigation.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.a0
            public final void a(Object obj) {
                HawkeyeMagicBandPlusFragmentCompose.m2(this.a, (PhotoPassPopupUnlinkMBPResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult5, "registerForActivityResult(...)");
        this.photoPassPopupLauncher = cVarRegisterForActivityResult5;
        g.c<ActiveFeaturesParams> cVarRegisterForActivityResult6 = registerForActivityResult(new com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.active_features.a(), new g.a() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.b0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(Object obj) throws NoWhenBranchMatchedException {
                HawkeyeMagicBandPlusFragmentCompose.S0(this.a, (ActiveFeaturesResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult6, "registerForActivityResult(...)");
        this.activeFeaturesLauncher = cVarRegisterForActivityResult6;
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0 B1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0) this.updateRowViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void D1(o0.b state) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(state, o0.b.a.INSTANCE)) {
            MABannerFactory mABannerFactoryE1 = e1();
            String string = getString(tu.p.hawkeye_default_general_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mABannerFactoryE1.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
            return;
        }
        if (!(state instanceof o0.b.ProductFetchError)) {
            if (!Intrinsics.areEqual(state, o0.b.c.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Banner.dismissCurrentBanner();
        } else {
            MABannerConfig mABannerConfigA = ((o0.b.ProductFetchError) state).getBannerConfig();
            if (mABannerConfigA != null) {
                e1().showBanner(mABannerConfigA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E1(tw.b event) {
        if (event instanceof tw.b.a) {
            dv.c cVar = this.permissionsRequestor;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionsRequestor");
                cVar = null;
            }
            cVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void F1(tw.f bannerEvent) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(bannerEvent, tw.f.a.INSTANCE)) {
            Banner.dismissCurrentBanner();
            return;
        }
        if (bannerEvent instanceof tw.f.ShowBanner) {
            e1().showBanner(((tw.f.ShowBanner) bannerEvent).getBannerConfig());
        } else {
            if (!Intrinsics.areEqual(bannerEvent, tw.f.b.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            MABannerFactory mABannerFactoryE1 = e1();
            String string = getString(tu.p.hawkeye_default_general_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mABannerFactoryE1.showBanner(new MABannerConfig(string, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void G1(ww.b mbpEvents) throws NoWhenBranchMatchedException {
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
    private final void H1(o0.c state) throws NoWhenBranchMatchedException {
        if (state instanceof o0.c.UnlinkProductFailed) {
            e1().showBanner(((o0.c.UnlinkProductFailed) state).getBannerConfig());
            dismissMAFullScreenLoader(this);
        } else if (state instanceof o0.c.UnlinkProductInProgress) {
            showMAFullScreenLoader(this, o1(((o0.c.UnlinkProductInProgress) state).getText()));
        } else {
            if (!Intrinsics.areEqual(state, o0.c.C0054c.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            dismissMAFullScreenLoader(this);
        }
    }

    private final void I1() {
        dv.e eVar = new dv.e(w1(), new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.u
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusFragmentCompose.J1(this.a, (Result) obj);
            }
        });
        this.permissionsRequestor = eVar;
        getLifecycle().a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, Result result) {
        Intrinsics.checkNotNullParameter(result, "it");
        hawkeyeMagicBandPlusFragmentCompose.i1().D0(result);
        return Unit.INSTANCE;
    }

    private final void L1(HawkeyeDLRMbpDetailsArgs fragmentArgs) {
        i1().l0().observe(getViewLifecycleOwner(), new p(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.p
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusFragmentCompose.N1(this.a, (o0.d) obj);
            }
        }));
        po0.k.P(po0.k.U(i1().g0(), new j(m1())), androidx.lifecycle.f0.a(this));
        i1().i0().observe(getViewLifecycleOwner(), new p(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.q
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusFragmentCompose.O1(this.a, (o0.b) obj);
            }
        }));
        po0.k.P(po0.k.U(i1().k0(), new k(null)), androidx.lifecycle.f0.a(this));
        i1().m0().observe(getViewLifecycleOwner(), new p(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.s
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusFragmentCompose.P1(this.a, (o0.c) obj);
            }
        }));
        m1().p0().observe(getViewLifecycleOwner(), new p(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.t
            public final Object invoke(Object obj) {
                return HawkeyeMagicBandPlusFragmentCompose.R1(this.a, (tw.d) obj);
            }
        }));
        po0.k.P(po0.k.U(m1().q0(), new l(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(m1().o0(), new m(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(m1().r0(), new n(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(z1().s(), new b(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(p1().s(), new c(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(B1().s(), new d(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(f1().y(), new e(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(r1().w(), new f(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(c1().t(), new g(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(y1().v(), new h(null)), androidx.lifecycle.f0.a(this));
        po0.k.P(po0.k.U(a1().v(), new i(null)), androidx.lifecycle.f0.a(this));
        i1().r0(fragmentArgs.getGuestSwid(), fragmentArgs.c(), new HawkeyeGuestAnalyticsData(1, new HawkeyeGuestAnalyticsData.CurrentGuest(0, true)), fragmentArgs.getDefaultBandVid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object M1(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d dVar, HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData, Continuation continuation) {
        dVar.m0(hawkeyeMbpSelectionDetailsData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, o0.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(dVar);
        hawkeyeMagicBandPlusFragmentCompose.o2(dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit O1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, o0.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(bVar);
        hawkeyeMagicBandPlusFragmentCompose.D1(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, o0.c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(cVar);
        hawkeyeMagicBandPlusFragmentCompose.H1(cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b R0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.b1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, tw.d dVar) {
        hawkeyeMagicBandPlusFragmentCompose.i2(dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void S0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, ActiveFeaturesResult activeFeaturesResult) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activeFeaturesResult, "result");
        if (activeFeaturesResult instanceof ActiveFeaturesResult.StartBandPairing) {
            hawkeyeMagicBandPlusFragmentCompose.f1().J();
        } else if (activeFeaturesResult instanceof ActiveFeaturesResult.StartAssignAdmission) {
            hawkeyeMagicBandPlusFragmentCompose.c1().B();
        } else if (!(activeFeaturesResult instanceof ActiveFeaturesResult.Dismissed)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p S1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.q1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p.class);
    }

    private final void T0(cv.a headerIcon) {
        HawkeyeContainerActivity activity = getActivity();
        if (activity != null) {
            activity.i1(headerIcon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t T1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.s1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, AssignAdmissionResult assignAdmissionResult) {
        Intrinsics.checkNotNullParameter(assignAdmissionResult, "result");
        hawkeyeMagicBandPlusFragmentCompose.m1().x0(assignAdmissionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w U1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.u1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f V0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.d1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V1(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, n1.m mVar, int i2) {
        if (mVar.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1112529737, i2, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose.onCreateView.<anonymous>.<anonymous> (HawkeyeMagicBandPlusFragmentCompose.kt:201)");
            }
            v4 v4VarC = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.i1().getViewState(), (Object) null, mVar, 48);
            v4 v4VarC2 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.m1().u0(), (Object) null, mVar, 48);
            v4 v4VarC3 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.B1().t(), (Object) null, mVar, 48);
            v4 v4VarC4 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.f1().z(), (Object) null, mVar, 48);
            v4 v4VarC5 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.p1().t(), (Object) null, mVar, 48);
            v4 v4VarC6 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.z1().t(), (Object) null, mVar, 48);
            v4 v4VarC7 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.r1().z(), (Object) null, mVar, 48);
            v4 v4VarC8 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.c1().u(), (Object) null, mVar, 48);
            v4 v4VarC9 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.y1().w(), (Object) null, mVar, 48);
            v4 v4VarC10 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.a1().w(), (Object) null, mVar, 48);
            v4 v4VarC11 = w1.c.c(hawkeyeMagicBandPlusFragmentCompose.t1().t(), (Object) null, mVar, 48);
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            s2 s2VarI = p2.i(0.0f, 0.0f, 0.0f, x3.h.h(76), 7, (Object) null);
            tw.g gVarW1 = W1(v4VarC);
            tw.c cVarX1 = X1(v4VarC2);
            y0 y0VarA2 = a2(v4VarC3);
            y0 y0VarB2 = b2(v4VarC4);
            y0 y0VarC2 = c2(v4VarC5);
            y0 y0VarD2 = d2(v4VarC6);
            y0 y0VarE2 = e2(v4VarC7);
            y0 y0VarF2 = f2(v4VarC8);
            y0 y0VarG2 = g2(v4VarC9);
            y0 y0VarH2 = h2(v4VarC10);
            y0 y0VarY1 = Y1(v4VarC11);
            boolean zP = mVar.P(hawkeyeMagicBandPlusFragmentCompose);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new o(hawkeyeMagicBandPlusFragmentCompose);
                mVar.G(objN);
            }
            com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.l0.m(eVarH, s2VarI, gVarW1, cVarX1, y0VarA2, y0VarB2, y0VarC2, y0VarD2, (KFunction) objN, y0VarE2, y0VarF2, y0VarG2, y0VarH2, y0VarY1, mVar, 54, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m W0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.g1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m.class);
    }

    private static final tw.g W1(v4<? extends tw.g> v4Var) {
        return (tw.g) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 X0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (o0) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.j1()).a(o0.class);
    }

    private static final tw.c X1(v4<? extends tw.c> v4Var) {
        return (tw.c) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, ChangeThemeResult changeThemeResult) {
        Intrinsics.checkNotNullParameter(changeThemeResult, "changeThemeResult");
        hawkeyeMagicBandPlusFragmentCompose.m1().y0(changeThemeResult);
    }

    private static final y0 Y1(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d Z0(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.n1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b a1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b) this.activateBandRowViewModel.getValue();
    }

    private static final y0 a2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private static final y0 b2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f c1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f) this.assignAdmissionRowViewModel.getValue();
    }

    private static final y0 c2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private static final y0 d2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private static final y0 e2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m f1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m) this.bluetoothRowViewModel.getValue();
    }

    private static final y0 f2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private static final y0 g2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    private static final y0 h2(v4<? extends y0> v4Var) {
        return (y0) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 i1() {
        return (o0) this.carouselViewModel.getValue();
    }

    private final void i2(tw.d bandModel) {
        if (bandModel instanceof tw.d.MagicBandPlusDetailsActive) {
            tw.d.MagicBandPlusDetailsActive magicBandPlusDetailsActive = (tw.d.MagicBandPlusDetailsActive) bandModel;
            t1().u(magicBandPlusDetailsActive.getLinkedStatusState());
            B1().v(magicBandPlusDetailsActive.getSoftwareState());
            f1().A(magicBandPlusDetailsActive.getPairingState());
            p1().u(magicBandPlusDetailsActive.getThemeChange());
            z1().u(magicBandPlusDetailsActive.getSettings());
            r1().A(magicBandPlusDetailsActive.getUnlinkBand());
            c1().x(magicBandPlusDetailsActive.getAssignAdmission());
            y1().x(magicBandPlusDetailsActive.getReportAsLostState());
            a1().y(vw.b.a.INSTANCE);
            return;
        }
        if (bandModel instanceof tw.d.MagicBandPlusDetailsInactive) {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w wVarT1 = t1();
            vw.b.a aVar = vw.b.a.INSTANCE;
            wVarT1.u(aVar);
            B1().v(aVar);
            f1().A(aVar);
            p1().u(aVar);
            z1().u(aVar);
            r1().A(aVar);
            c1().x(aVar);
            y1().x(aVar);
            a1().y(((tw.d.MagicBandPlusDetailsInactive) bandModel).getActivateBand());
            return;
        }
        if (!(bandModel instanceof tw.d.MagicBandPlusDetailsRetrievalError)) {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w wVarT2 = t1();
            vw.b.a aVar2 = vw.b.a.INSTANCE;
            wVarT2.u(aVar2);
            B1().v(aVar2);
            f1().A(aVar2);
            p1().u(aVar2);
            z1().u(aVar2);
            r1().A(aVar2);
            c1().x(aVar2);
            y1().x(aVar2);
            a1().y(aVar2);
            return;
        }
        com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w wVarT3 = t1();
        vw.b.a aVar3 = vw.b.a.INSTANCE;
        wVarT3.u(aVar3);
        B1().v(aVar3);
        f1().A(aVar3);
        p1().u(aVar3);
        z1().u(aVar3);
        r1().A(aVar3);
        c1().x(aVar3);
        y1().x(aVar3);
        a1().y(aVar3);
        e1().showBanner(((tw.d.MagicBandPlusDetailsRetrievalError) bandModel).getBannerConfig());
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.w0().k().b(new rw.q(this, this)).a(new yu.a(this)).build().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j2(int position) {
        i1().C0(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, mw.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "result");
        hawkeyeMagicBandPlusFragmentCompose.m1().B0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        hawkeyeMagicBandPlusFragmentCompose.m1().C0(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d m1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d) this.detailsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, PhotoPassPopupUnlinkMBPResult photoPassPopupUnlinkMBPResult) {
        Intrinsics.checkNotNullParameter(photoPassPopupUnlinkMBPResult, "result");
        hawkeyeMagicBandPlusFragmentCompose.i1().E0(photoPassPopupUnlinkMBPResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0 n2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.x1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0.class);
    }

    private final MAFullScreenLoaderConfig o1(TextWithAccessibility loadingDescription) {
        return new MAFullScreenLoaderConfig((MALoaderLayout.Config) v1().a(loadingDescription), new MAColorType.MAIntColor(-1), new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, l1(), 8, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o2(o0.d state) throws NoWhenBranchMatchedException {
        if (state instanceof o0.d.NavBarAddHeader) {
            T0(((o0.d.NavBarAddHeader) state).getHeaderIcon());
            return;
        }
        if (Intrinsics.areEqual(state, o0.d.b.INSTANCE)) {
            tv.a activity = getActivity();
            if (activity != null) {
                activity.removeRightView();
                return;
            }
            return;
        }
        if (!(state instanceof o0.d.NavBarTitleAndHeader)) {
            throw new NoWhenBranchMatchedException();
        }
        o0.d.NavBarTitleAndHeader cVar = (o0.d.NavBarTitleAndHeader) state;
        getHeaderHelper().setTitle(cVar.getTitle());
        T0(cVar.getHeaderIcon());
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p p1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p) this.lightUpThemeRowViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z p2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.A1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0 q2(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose) {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0) v1.d(hawkeyeMagicBandPlusFragmentCompose, hawkeyeMagicBandPlusFragmentCompose.C1()).a(com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0.class);
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t r1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t) this.linkedBandRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w t1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w) this.linkedStatusRowViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0 y1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0) this.reportLostViewModel.getValue();
    }

    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z z1() {
        return (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z) this.settingsRowViewModel.getValue();
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z> A1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z> mAViewModelFactory = this.settingsRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settingsRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0> C1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0> mAViewModelFactory = this.updateRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updateRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b> b1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b> mAViewModelFactory = this.activateBandRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activateBandRowViewModelFactory");
        return null;
    }

    @Override // uw.a
    public void d(@NotNull HawkeyeOtaUpdateScreenConfig params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.otaLauncher.a(params);
    }

    @Override // uw.a
    public void d0(@NotNull HawkeyeChangeThemeModalFragment.DLRChangeThemeModalFragmentParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.changeThemeLauncher.a(params);
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f> d1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f> mAViewModelFactory = this.assignAdmissionRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assignAdmissionRowViewModelFactory");
        return null;
    }

    @Override // uw.a
    public void e(@NotNull HawkeyeAssignAdmissionActivity.AssignAdmissionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.assignAdmissionLauncher.a(params);
    }

    @NotNull
    public final MABannerFactory e1() {
        MABannerFactory mABannerFactory = this.bannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Override // uw.a
    public void f(@NotNull HawkeyePairingFlowActivity.HawkeyePairingData params) {
        Intrinsics.checkNotNullParameter(params, "params");
        com.disney.wdpro.support.anim.f fVar = new com.disney.wdpro.support.anim.f();
        this.pairingFlowActivityLauncher.b(params, ActivityOptionsCompat.makeCustomAnimation(requireContext(), ((NavigationEntry.b) fVar).enter, ((NavigationEntry.b) fVar).exit));
    }

    @Override // uw.a
    public void g(@NotNull ActiveFeaturesParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.activeFeaturesLauncher.a(params);
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m> g1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m> mAViewModelFactory = this.bluetoothRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothRowViewModelFactory");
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
    public final MAViewModelFactory<o0> j1() {
        MAViewModelFactory<o0> mAViewModelFactory = this.carouselViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("carouselViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.analytics.o l1() {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d> n1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d> mAViewModelFactory = this.detailsViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("detailsViewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        i1().onBackPressed();
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        HawkeyeDLRMbpDetailsArgs hawkeyeDLRMbpDetailsArgs;
        ComposeView content = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeMagicBandPlusFragmentCompose#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "HawkeyeMagicBandPlusFragmentCompose#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null && (hawkeyeDLRMbpDetailsArgs = (HawkeyeDLRMbpDetailsArgs) arguments.getParcelable(MBP_DLR_FRAGMENT_ARGS)) != null) {
            initDependencyInjection();
            I1();
            L1(hawkeyeDLRMbpDetailsArgs);
            content = MAFragmentComposeExtensionsKt.setContent(this, v1.v.c(1112529737, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.g
                public final Object invoke(Object obj, Object obj2) {
                    return HawkeyeMagicBandPlusFragmentCompose.V1(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
        TraceMachine.exitMethod();
        return content;
    }

    public void onResume() {
        super.onResume();
        i1().d0();
        i1().F0();
    }

    protected void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
        i1().G0();
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p> q1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p> mAViewModelFactory = this.lightUpThemeRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightUpThemeRowViewModelFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t> s1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t> mAViewModelFactory = this.linkedBandRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedBandRowViewModelFactory");
        return null;
    }

    @Override // uw.a
    public void u(@NotNull HawkeyePhotoPassPopupModalActivity.PhotoPassPopUpParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.photoPassPopupLauncher.a(params);
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w> u1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w> mAViewModelFactory = this.linkedStatusRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedStatusRowViewModelFactory");
        return null;
    }

    @NotNull
    public final bv.a<MALoaderLayout.Config> v1() {
        bv.a<MALoaderLayout.Config> aVar = this.loaderConfigurationProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderConfigurationProvider");
        return null;
    }

    @NotNull
    public final dv.e.a w1() {
        dv.e.a aVar = this.permissionsInvokerInput;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsInvokerInput");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0> x1() {
        MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0> mAViewModelFactory = this.reportLostRowViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reportLostRowViewModelFactory");
        return null;
    }
}
