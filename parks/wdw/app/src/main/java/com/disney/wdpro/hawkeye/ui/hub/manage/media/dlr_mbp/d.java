package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.ChangeThemeResult;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.contract.AssignAdmissionResult;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tw.HawkeyeMagicBandPlusBatteryInformation;
import tw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import tw.HawkeyeMbpInfoWithDetails;
import tw.HawkeyeMbpSelectionDetailsData;
import tw.SelectedMbpBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 Ð\u00012\u00020\u0001:\u0004Ñ\u0001Ò\u0001B\u0085\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J \u0010/\u001a\u00020!2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J)\u00103\u001a\u00020!2\u0006\u0010&\u001a\u00020%2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b3\u00104J(\u00105\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020-H\u0002¢\u0006\u0004\b7\u00108J+\u0010<\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00132\u0006\u00109\u001a\u0002012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020!H\u0002¢\u0006\u0004\b>\u0010#J\u0017\u0010A\u001a\u00020!2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020!2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bC\u0010BJ!\u0010E\u001a\u00020!2\b\u0010D\u001a\u0004\u0018\u0001012\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010D\u001a\u000201H\u0002¢\u0006\u0004\bH\u0010IJ)\u0010M\u001a\u00020!2\u0006\u0010@\u001a\u00020?2\u0010\b\u0002\u0010L\u001a\n\u0018\u00010Jj\u0004\u0018\u0001`KH\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010Q\u001a\u0004\u0018\u0001012\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ3\u0010V\u001a\u00020O2\b\b\u0002\u0010.\u001a\u00020-2\u0006\u0010S\u001a\u00020?2\u0010\b\u0002\u0010U\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010TH\u0002¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020!H\u0082@¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020!2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020!H\u0002¢\u0006\u0004\b\\\u0010#J\u001f\u0010_\u001a\u00020!2\u0006\u0010&\u001a\u00020%2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020!2\u0006\u0010^\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020!H\u0002¢\u0006\u0004\bd\u0010#J\u0017\u0010e\u001a\u00020!2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\be\u0010fJ0\u0010j\u001a\u00020'\"\u0004\b\u0000\u0010g*\b\u0012\u0004\u0012\u00028\u00000h2\u0006\u0010&\u001a\u00020%2\u0006\u0010i\u001a\u00028\u0000H\u0082@¢\u0006\u0004\bj\u0010kJ/\u0010m\u001a\u00020'\"\u0004\b\u0000\u0010g*\b\u0012\u0004\u0012\u00028\u00000l2\u0006\u0010&\u001a\u00020%2\u0006\u0010i\u001a\u00028\u0000H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020!H\u0002¢\u0006\u0004\bo\u0010#J\u0017\u0010r\u001a\u00020!2\b\u0010q\u001a\u0004\u0018\u00010p¢\u0006\u0004\br\u0010sJ%\u0010x\u001a\u00020!2\u0016\u0010w\u001a\u0012\u0012\u0004\u0012\u00020u0tj\b\u0012\u0004\u0012\u00020u`v¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020!2\u0006\u0010w\u001a\u00020z¢\u0006\u0004\b{\u0010|J\u0015\u0010~\u001a\u00020!2\u0006\u0010w\u001a\u00020}¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0082\u0001\u001a\u00020!2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0085\u0001\u001a\u00020!2\u0007\u0010w\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0087\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0088\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0089\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008a\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u008b\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u008c\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u008d\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u008e\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u008f\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0090\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0091\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0092\u0001R\u001f\u0010\u0093\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010l8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010h8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010h8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0097\u0001R\u001e\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010l8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0094\u0001R\u001f\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020?0h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0097\u0001R\u001a\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010¡\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¬\u0001R\u0018\u0010¯\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010´\u0001R\u0019\u0010¶\u0001\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R#\u0010½\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010h8\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010\u0097\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010À\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001d\u0010Ç\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001010Ä\u00018F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010È\u00018F¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001c\u0010Í\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010È\u00018F¢\u0006\b\u001a\u0006\bÌ\u0001\u0010Ê\u0001R\u001c\u0010Ï\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010Ä\u00018F¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Æ\u0001¨\u0006Ó\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "singleJobManager", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/c;", "getMbpDetailsUseCase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/use_case/b;", "connectionUsecase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/f;", "detailsUiMapper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVidUseCase", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/ui/common/d;", "throttledExecutor", "Lhr/b;", "Lzr/b;", "viewContentRepository", "Llr/a;", "magicbandPlusConfigurationRepository", "Lfv/d;", "manageReporter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/c;", "detailsResultMapper", "Law/a;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;", "productStatusCompatibilityMapper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/use_case/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/f;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/ui/common/d;Lhr/b;Lhr/b;Lfv/d;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/c;Law/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;)V", "", "f0", "()V", "content", "", "vid", "", "isBandPaired", "n0", "(Lzr/b;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "newDetailsInfo", "Ltw/e$a;", "connectionStatus", "N0", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;Ltw/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltw/d;", "detailsModel", "c0", "(Ljava/lang/String;Ltw/d;Lzr/b;)V", "z0", "(Lzr/b;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", "()Ltw/e$a;", "detailsUiModel", "Lvs/a;", "action", "k0", "(Lzr/b;Ltw/d;Lvs/a;)V", "d0", "Ltw/h;", "mbpDevice", "g0", "(Ltw/h;)V", "L0", "uiModel", "I0", "(Ltw/d;Ljava/lang/String;)V", "Ltw/k;", "w0", "(Ltw/d;)Ltw/k;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "P0", "(Ltw/h;Ljava/lang/Exception;)V", "Ltw/e;", "bandConfiguration", "h0", "(Ltw/e;)Ltw/d;", "magicBandModel", "Lkotlin/Function0;", "bannerActionListener", "s0", "(Ltw/e$a;Ltw/h;Lkotlin/jvm/functions/Function0;)Ltw/e;", "O0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "(Lvs/a;)V", "D0", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "newStatus", "G0", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;)V", "Lps/c;", "i0", "(Lps/c;)V", "J0", "E0", "(Ljava/lang/String;)V", "T", "Lpo0/c0;", "value", "j0", "(Lpo0/c0;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/r0;", "K0", "(Landroidx/lifecycle/r0;Ljava/lang/String;Ljava/lang/Object;)Z", "M0", "Ltw/i;", "mbpSelectionData", "m0", "(Ltw/i;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "result", "C0", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;", "y0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;)V", "Lmw/b;", "B0", "(Lmw/b;)V", "Lvw/c;", MMEConstants.CUSTOM_INFO_LOG, "v0", "(Lvw/c;)V", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/contract/AssignAdmissionResult;", "x0", "(Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/contract/AssignAdmissionResult;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/use_case/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/f;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/ui/common/d;", "Lfv/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/c;", "Law/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;", "_detailsInformationLiveData", "Landroidx/lifecycle/r0;", "Ltw/f;", "_errorBannerFlow", "Lpo0/c0;", "Ltw/b;", "_detailsEventsFlow", "Ltw/c;", "_selectedMbpBasicInfoStateLiveData", "mbpConnectionRequestsFlow", "", "mbpConnectionTimeoutInMillis", "J", "_isReportAsLostEnabled", "Ljava/lang/Boolean;", "_isDeactivateEnabled", "_isActivateEnabled", "_isFoundEnabled", "Lyt/a;", "magicBandPlusHub", "Lyt/a;", "viewContent", "Lzr/b;", "Lkotlinx/coroutines/f2;", "connectionJob", "Lkotlinx/coroutines/f2;", "detailsRefetchJob", "Lwo0/a;", "hubMutex", "Lwo0/a;", "mbpFullData", "Ltw/h;", "requestVid", "Ljava/lang/String;", "guestSwid", "ownerName", "Ltw/i$a;", "analyticsPassThrough", "Ltw/i$a;", "mbpConnectionStatus", "Ltw/e$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d$c;", "mbpRefreshEvent", "r0", "()Lpo0/c0;", "reconnectionTried", "Z", "stateBeforeStatusChangedProgress", "Ltw/c;", "Landroidx/lifecycle/m0;", "p0", "()Landroidx/lifecycle/m0;", "detailsInformationLiveData", "Lpo0/h0;", "q0", "()Lpo0/h0;", "errorBannerFlow", "o0", "detailsEventsFlow", "u0", "selectedMbpBasicInfoStateLiveData", "Companion", "c", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusDetailsViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,826:1\n62#2,2:827\n71#2,2:829\n116#3,11:831\n1#4:842\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusDetailsViewModel\n*L\n164#1:827,2\n173#1:829,2\n319#1:831,11\n*E\n"})
public final class d extends r1 {
    private static final long CONNECTION_TIMEOUT_NOT_INITIALIZED = 0;

    @NotNull
    private static final String INITIALIZATION_DETAILS_JOB_TAG = "magicbandplus_details_initialization_tag";
    private static final long MBP_DETAILS_DEBOUNCE = 500;

    @NotNull
    private final po0.c0<tw.b> _detailsEventsFlow;

    @NotNull
    private final r0<tw.d> _detailsInformationLiveData;

    @NotNull
    private final po0.c0<tw.f> _errorBannerFlow;

    @Nullable
    private Boolean _isActivateEnabled;

    @Nullable
    private Boolean _isDeactivateEnabled;

    @Nullable
    private Boolean _isFoundEnabled;

    @Nullable
    private Boolean _isReportAsLostEnabled;

    @NotNull
    private final r0<tw.c> _selectedMbpBasicInfoStateLiveData;

    @NotNull
    private final aw.a analyticsHelper;
    private HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough analyticsPassThrough;

    @Nullable
    private f2 connectionJob;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b connectionUsecase;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private f2 detailsRefetchJob;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c detailsResultMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f detailsUiMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVidUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c getMbpDetailsUseCase;
    private String guestSwid;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @NotNull
    private final wo0.a hubMutex;

    @Nullable
    private yt.a magicBandPlusHub;

    @NotNull
    private final fv.d manageReporter;

    @NotNull
    private po0.c0<HawkeyeMbpInfoWithDetails> mbpConnectionRequestsFlow;

    @NotNull
    private HawkeyeMagicBandPlusDetailsViewUiConfiguration.a mbpConnectionStatus;
    private long mbpConnectionTimeoutInMillis;
    private HawkeyeMbpInfoWithDetails mbpFullData;

    @NotNull
    private final po0.c0<HawkeyeMbpRefreshEvent> mbpRefreshEvent;
    private String ownerName;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n productStatusCompatibilityMapper;
    private boolean reconnectionTried;
    private String requestVid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.b singleJobManager;

    @Nullable
    private tw.c stateBeforeStatusChangedProgress;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.common.d throttledExecutor;

    @Nullable
    private final zr.b viewContent;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ltw/h;", "it", "", "<anonymous>", "(Ltw/h;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$3", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0}, l = {178}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<HawkeyeMbpInfoWithDetails, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit e(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) throws NoWhenBranchMatchedException {
            dVar.g0(hawkeyeMbpInfoWithDetails);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit f(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) throws NoWhenBranchMatchedException {
            d.Q0(dVar, hawkeyeMbpInfoWithDetails, null, 2, null);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super Unit> continuation) {
            return create(hawkeyeMbpInfoWithDetails, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.ui.common.d dVar = d.this.throttledExecutor;
                kotlinx.coroutines.p0 p0VarA = s1.a(d.this);
                final d dVar2 = d.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.b
                    public final Object invoke() {
                        return d.a.e(dVar2, hawkeyeMbpInfoWithDetails);
                    }
                };
                final d dVar3 = d.this;
                Function0 function1 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.c
                    public final Object invoke() {
                        return d.a.f(dVar3, hawkeyeMbpInfoWithDetails);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpInfoWithDetails);
                this.label = 1;
                if (dVar.c(p0VarA, function0, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/d$c;", "", "", "shouldRefresh", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShouldRefresh", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpRefreshEvent {
        public static final int $stable = 0;
        private final boolean shouldRefresh;

        public HawkeyeMbpRefreshEvent() {
            this(false, 1, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HawkeyeMbpRefreshEvent) && this.shouldRefresh == ((HawkeyeMbpRefreshEvent) other).shouldRefresh;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldRefresh);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpRefreshEvent(shouldRefresh=" + this.shouldRefresh + ")";
        }

        public HawkeyeMbpRefreshEvent(boolean z) {
            this.shouldRefresh = z;
        }

        public /* synthetic */ HawkeyeMbpRefreshEvent(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {445, 832, 843}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "connectionStatus", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "connectionStatus", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,826:1\n116#2,11:827\n116#2,11:838\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1\n*L\n459#1:827,11\n465#1:838,11\n*E\n"})
    static final class C0052d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<tw.d> $detailsUiModel;
        final /* synthetic */ zt.b $device;
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.d$d$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/use_case/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/use_case/a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1$connectionStatus$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {446}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a>, Object> {
            final /* synthetic */ zt.b $device;
            final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, zt.b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$mbpDevice = hawkeyeMbpInfoWithDetails;
                this.$device = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$mbpDevice, this.$device, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b bVar = this.this$0.connectionUsecase;
                String strG = this.$mbpDevice.getBaseInfo().g();
                zt.b bVar2 = this.$device;
                yt.a aVar = this.this$0.magicBandPlusHub;
                long j = this.this$0.mbpConnectionTimeoutInMillis;
                kotlinx.coroutines.p0 p0VarA = s1.a(this.this$0);
                String str = this.this$0.guestSwid;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
                    str = null;
                }
                this.label = 1;
                Object objE = bVar.e(strG, bVar2, aVar, j, p0VarA, str, this);
                return objE == coroutine_suspended ? coroutine_suspended : objE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0052d(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Ref.ObjectRef<tw.d> objectRef, zt.b bVar, Continuation<? super C0052d> continuation) {
            super(2, continuation);
            this.$mbpDevice = hawkeyeMbpInfoWithDetails;
            this.$detailsUiModel = objectRef;
            this.$device = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0052d c0052d = d.this.new C0052d(this.$mbpDevice, this.$detailsUiModel, this.$device, continuation);
            c0052d.L$0 = obj;
            return c0052d;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:36:0x0103  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a aVar;
            wo0.a aVar2;
            d dVar;
            wo0.a aVar3;
            d dVar2;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.l0 l0VarB = g1.b();
                a aVar4 = new a(d.this, this.$mbpDevice, this.$device, null);
                this.L$0 = p0Var;
                this.label = 1;
                obj = kotlinx.coroutines.i.g(l0VarB, aVar4, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    dVar2 = (d) this.L$3;
                    aVar3 = (wo0.a) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    try {
                        dVar2.magicBandPlusHub = null;
                        Unit unit = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    } finally {
                        aVar3.E((Object) null);
                    }
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) this.L$3;
                aVar2 = (wo0.a) this.L$2;
                aVar = (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a) this.L$1;
                ResultKt.throwOnFailure(obj);
                try {
                    dVar.magicBandPlusHub = ((com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.Connected) aVar).getHub();
                    Unit unit2 = Unit.INSTANCE;
                    aVar2.E((Object) null);
                    d.this.d0();
                    Ref.ObjectRef<tw.d> objectRef = this.$detailsUiModel;
                    d dVar3 = d.this;
                    HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar5 = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                    hawkeyeMbpInfoWithDetails = dVar3.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails = null;
                    }
                    objectRef.element = dVar3.h0(d.t0(dVar3, aVar5, hawkeyeMbpInfoWithDetails, null, 4, null));
                    d.this.I0((tw.d) this.$detailsUiModel.element, this.$mbpDevice.getBaseInfo().g());
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            aVar = (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a) obj;
            if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.Connected) {
                if (kotlinx.coroutines.q0.i(p0Var)) {
                    d.this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                    d.this.mbpFullData = HawkeyeMbpInfoWithDetails.b(this.$mbpDevice, null, null, null, ((com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.Connected) aVar).getDeviceStatus(), 7, null);
                    wo0.a aVar6 = d.this.hubMutex;
                    d dVar4 = d.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = aVar;
                    this.L$2 = aVar6;
                    this.L$3 = dVar4;
                    this.I$0 = 0;
                    this.label = 3;
                    if (aVar6.q((Object) null, this) != coroutine_suspended) {
                        aVar2 = aVar6;
                        dVar = dVar4;
                        dVar.magicBandPlusHub = ((com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.Connected) aVar).getHub();
                        Unit unit3 = Unit.INSTANCE;
                        aVar2.E((Object) null);
                        d.this.d0();
                        Ref.ObjectRef<tw.d> objectRef2 = this.$detailsUiModel;
                        d dVar5 = d.this;
                        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar7 = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                        hawkeyeMbpInfoWithDetails = dVar5.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails = null;
                        }
                        objectRef2.element = dVar5.h0(d.t0(dVar5, aVar7, hawkeyeMbpInfoWithDetails, null, 4, null));
                        d.this.I0((tw.d) this.$detailsUiModel.element, this.$mbpDevice.getBaseInfo().g());
                    }
                } else {
                    wo0.a aVar8 = d.this.hubMutex;
                    d dVar6 = d.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = aVar8;
                    this.L$3 = dVar6;
                    this.I$0 = 0;
                    this.label = 2;
                    if (aVar8.q((Object) null, this) != coroutine_suspended) {
                        aVar3 = aVar8;
                        dVar2 = dVar6;
                        dVar2.magicBandPlusHub = null;
                        Unit unit4 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            if (!(aVar instanceof com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.NotConnected)) {
                throw new NoWhenBranchMatchedException();
            }
            d.this.P0(this.$mbpDevice, ((com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.a.NotConnected) aVar).getException());
            if (d.this.reconnectionTried) {
                d.this.L0(this.$mbpDevice);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0, 0}, l = {779}, m = "emitIfSelected", n = {"$this$emitIfSelected", "vid", "value"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class e<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.j0(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {240, 253, 255, 269, 296}, m = "invokeSuspend", n = {"$this$launchWithId", "connectionStatus", "$this$launchWithId", "connectionStatus", "detailsResult", "detailsInfo", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1$2", "$this$launchWithId", "connectionStatus", "detailsResult", "detailsInfo", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1$2", "$this$launchWithId", "connectionStatus", "detailsResult", "detailsInfo", "detailsModel", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1$2", "$this$launchWithId", "connectionStatus", "detailsResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$6", "I$0", "L$0", "L$1", "L$2", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2"}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        final /* synthetic */ boolean $isBandPaired;
        final /* synthetic */ String $vid;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, zr.b bVar, boolean z, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$vid = str;
            this.$content = bVar;
            this.$isBandPaired = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(d dVar, zr.b bVar, String str, boolean z, MABannerAction mABannerAction) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            if (mABannerAction instanceof MABannerAction.Retry) {
                dVar.n0(bVar, str, z);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = d.this.new f(this.$vid, this.$content, this.$isBandPaired, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:45:0x0187  */
        /* JADX WARN: Code duplicated, block: B:48:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:50:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:54:0x01de  */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x014d, code lost:
        
            if (r8.z0(r3, r13, r14, r22) == r2) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x02ed, code lost:
        
            if (r3.j0(r5, r6, r7, r22) == r2) goto L71;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVarE0;
            Object objInvoke;
            HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfoA;
            d dVar;
            Result result;
            zr.b bVar;
            String str;
            int i;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            tw.d dVarA;
            po0.c0 c0Var;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2;
            String str2;
            tw.d dVar2;
            d dVar3;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVarE0 = d.this.e0();
                com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar = d.this.detailsUiMapper;
                d dVar4 = d.this;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = dVar4.mbpFullData;
                if (hawkeyeMbpInfoWithDetails3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails3 = null;
                }
                tw.d dVarA2 = fVar.a(d.t0(dVar4, aVarE0, hawkeyeMbpInfoWithDetails3, null, 4, null));
                if (dVarA2 != null) {
                    d.l0(d.this, this.$content, dVarA2, null, 4, null);
                }
                com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c cVar = d.this.getMbpDetailsUseCase;
                String str3 = this.$vid;
                this.L$0 = p0Var;
                this.L$1 = aVarE0;
                this.label = 1;
                objInvoke = cVar.invoke(str3, this);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a) this.L$1;
                ResultKt.throwOnFailure(obj);
                aVarE0 = aVar;
                objInvoke = obj;
            } else if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
            } else if (i2 == 3) {
                i = this.I$0;
                hawkeyeMBPDetailsInfoA = (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo) this.L$6;
                str = (String) this.L$5;
                bVar = (zr.b) this.L$4;
                d dVar5 = (d) this.L$3;
                Result result2 = (Result) this.L$2;
                aVarE0 = (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a) this.L$1;
                ResultKt.throwOnFailure(obj);
                dVar = dVar5;
                result = result2;
                com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar2 = dVar.detailsUiMapper;
                hawkeyeMbpInfoWithDetails = dVar.mbpFullData;
                if (hawkeyeMbpInfoWithDetails == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails = null;
                }
                dVarA = fVar2.a(d.t0(dVar, aVarE0, hawkeyeMbpInfoWithDetails, null, 4, null));
                dVar.c0(str, dVarA, bVar);
                dVar.I0(dVarA, str);
                if (aVarE0 != HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED) {
                    c0Var = dVar.mbpConnectionRequestsFlow;
                    hawkeyeMbpInfoWithDetails2 = dVar.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails2 = null;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVarE0);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$3 = dVar;
                    this.L$4 = str;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                    this.L$6 = dVarA;
                    this.I$0 = i;
                    this.label = 4;
                    if (c0Var.emit(hawkeyeMbpInfoWithDetails2, this) != coroutine_suspended) {
                        str2 = str;
                        dVar2 = dVarA;
                        dVar3 = dVar;
                        dVarA = dVar2;
                        str = str2;
                        dVar = dVar3;
                    }
                    return coroutine_suspended;
                }
                Boxing.boxBoolean(dVar.K0(dVar._detailsInformationLiveData, str, dVarA));
                Unit unit2 = Unit.INSTANCE;
            } else if (i2 == 4) {
                dVar2 = (tw.d) this.L$6;
                str2 = (String) this.L$4;
                dVar3 = (d) this.L$3;
                ResultKt.throwOnFailure(obj);
                dVarA = dVar2;
                str = str2;
                dVar = dVar3;
                Boxing.boxBoolean(dVar.K0(dVar._detailsInformationLiveData, str, dVarA));
                Unit unit3 = Unit.INSTANCE;
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result result3 = (Result) objInvoke;
            if (result3 instanceof Result.Success) {
                kotlinx.coroutines.q0.i(p0Var);
                if (!kotlinx.coroutines.q0.i(p0Var)) {
                    return Unit.INSTANCE;
                }
                com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c cVar2 = d.this.detailsResultMapper;
                Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>> mapMapOf = MapsKt.mapOf(TuplesKt.to(this.$vid, new Result.Success(((Result.Success) result3).getData())));
                String str4 = this.$vid;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = d.this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails4 = null;
                }
                hawkeyeMBPDetailsInfoA = cVar2.a(mapMapOf, str4, hawkeyeMbpInfoWithDetails4.getPhysicalDevice());
                d dVar6 = d.this;
                zr.b bVar2 = this.$content;
                String str5 = this.$vid;
                boolean z = this.$isBandPaired;
                if (hawkeyeMBPDetailsInfoA == null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVarE0);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(result3);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                    this.I$0 = 0;
                    this.label = 2;
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = aVarE0;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(result3);
                    this.L$3 = dVar6;
                    this.L$4 = bVar2;
                    this.L$5 = str5;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                    this.I$0 = 0;
                    this.label = 3;
                    if (dVar6.N0(hawkeyeMBPDetailsInfoA, aVarE0, this) != coroutine_suspended) {
                        dVar = dVar6;
                        result = result3;
                        bVar = bVar2;
                        str = str5;
                        i = 0;
                        com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar3 = dVar.detailsUiMapper;
                        hawkeyeMbpInfoWithDetails = dVar.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails = null;
                        }
                        dVarA = fVar3.a(d.t0(dVar, aVarE0, hawkeyeMbpInfoWithDetails, null, 4, null));
                        dVar.c0(str, dVarA, bVar);
                        dVar.I0(dVarA, str);
                        if (aVarE0 != HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED) {
                            c0Var = dVar.mbpConnectionRequestsFlow;
                            hawkeyeMbpInfoWithDetails2 = dVar.mbpFullData;
                            if (hawkeyeMbpInfoWithDetails2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                                hawkeyeMbpInfoWithDetails2 = null;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(aVarE0);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(result);
                            this.L$3 = dVar;
                            this.L$4 = str;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                            this.L$6 = dVarA;
                            this.I$0 = i;
                            this.label = 4;
                            if (c0Var.emit(hawkeyeMbpInfoWithDetails2, this) != coroutine_suspended) {
                                str2 = str;
                                dVar2 = dVarA;
                                dVar3 = dVar;
                                dVarA = dVar2;
                                str = str2;
                                dVar = dVar3;
                            }
                        }
                        Boxing.boxBoolean(dVar.K0(dVar._detailsInformationLiveData, str, dVarA));
                        Unit unit4 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    }
                }
            } else {
                if (!(result3 instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                d.this.crashHelper.recordHandledException(new IllegalStateException("Something went wrong mapping the mb+"));
                kr.e eVar = (kr.e) this.$content.o().get(zr.a.NOT_CONNECTED);
                if (eVar != null) {
                    zr.b bVar3 = this.$content;
                    d dVar7 = d.this;
                    String str6 = this.$vid;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails5 = dVar7.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails5 = null;
                    }
                    TextWithAccessibility textWithAccessibilityE = bVar3.e(hawkeyeMbpInfoWithDetails5.getBaseInfo().f());
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails6 = dVar7.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails6 = null;
                    }
                    Boxing.boxBoolean(dVar7.K0(dVar7._selectedMbpBasicInfoStateLiveData, str6, new tw.c.DetailsLoadFailed(new SelectedMbpBaseInfo(textWithAccessibilityE, bVar3.c(hawkeyeMbpInfoWithDetails6.getBaseInfo().e()), new HawkeyeMagicBandPlusBatteryInformation(eVar.c(), eVar.d())), wu.a.a(bVar3.y().c().c()), bVar3.y().c().d())));
                }
                d dVar8 = d.this;
                po0.c0 c0Var2 = dVar8._errorBannerFlow;
                String str7 = this.$vid;
                String text = this.$content.y().a().getText();
                String text2 = this.$content.y().b().getText();
                final d dVar9 = d.this;
                final zr.b bVar4 = this.$content;
                final String str8 = this.$vid;
                final boolean z2 = this.$isBandPaired;
                tw.f.ShowBanner showBanner = new tw.f.ShowBanner(new MABannerConfig(text, text2, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.e
                    public final Object invoke(Object obj2) {
                        return d.f.b(dVar9, bVar4, str8, z2, (MABannerAction) obj2);
                    }
                }), (Throwable) null, 8, (DefaultConstructorMarker) null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aVarE0);
                this.L$2 = SpillingKt.nullOutSpilledVariable(result3);
                this.label = 5;
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$handleRowUpdateEvents$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {734}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vw.c $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(vw.c cVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$event = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new g(this.$event, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                po0.c0 c0Var = dVar._errorBannerFlow;
                String vid = ((vw.c.GeneralErrorEvent) this.$event).getVid();
                tw.f.b bVar = tw.f.b.INSTANCE;
                this.label = 1;
                if (dVar.j0(c0Var, vid, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onAssignAdmissionResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.J0();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onChangeThemeResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.J0();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onChangeThemeResult$2", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {625}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(zr.b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$content = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new j(this.$content, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                po0.c0 c0Var = dVar._errorBannerFlow;
                String str = d.this.requestVid;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("requestVid");
                    str = null;
                }
                tw.f.ShowBanner showBanner = new tw.f.ShowBanner(new MABannerConfig(this.$content.x().a().getText(), this.$content.x().b().getText(), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
                this.label = 1;
                if (dVar.j0(c0Var, str, showBanner, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onDetailsFetchFailed$bannerListener$1$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        final /* synthetic */ boolean $isBandPaired;
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, zr.b bVar, boolean z, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$vid = str;
            this.$content = bVar;
            this.$isBandPaired = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new k(this.$vid, this.$content, this.$isBandPaired, continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                po0.c0 c0Var = dVar._errorBannerFlow;
                String str = this.$vid;
                tw.f.b bVar = tw.f.b.INSTANCE;
                this.label = 1;
                if (dVar.j0(c0Var, str, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            d.this.n0(this.$content, this.$vid, this.$isBandPaired);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onOtaResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ mw.b $result;
        int label;
        final /* synthetic */ d this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[mw.b.values().length];
                try {
                    iArr[mw.b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[mw.b.FAILURE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(mw.b bVar, d dVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$result = bVar;
            this.this$0 = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.$result, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = a.$EnumSwitchMapping$0[this.$result.ordinal()];
            if (i == 1) {
                this.this$0.J0();
            } else if (i == 2) {
                if (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED == this.this$0.e0()) {
                    this.this$0.J0();
                } else {
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = null;
                    this.this$0.magicBandPlusHub = null;
                    com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar = this.this$0.detailsUiMapper;
                    d dVar = this.this$0;
                    HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = dVar.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails2 = null;
                    }
                    tw.d dVarA = fVar.a(d.t0(dVar, aVar, hawkeyeMbpInfoWithDetails2, null, 4, null));
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.this$0.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails3 = null;
                    }
                    String strG = hawkeyeMbpInfoWithDetails3.getBaseInfo().g();
                    d dVar2 = this.this$0;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = dVar2.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    } else {
                        hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails4;
                    }
                    dVar2.I0(dVarA, hawkeyeMbpInfoWithDetails.getBaseInfo().g());
                    d dVar3 = this.this$0;
                    Boxing.boxBoolean(dVar3.K0(dVar3._detailsInformationLiveData, strG, dVarA));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onPairingResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {602, 603}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new m(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r7.O0(r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            po0.c0<HawkeyeMbpRefreshEvent> c0VarR0 = d.this.r0();
            HawkeyeMbpRefreshEvent hawkeyeMbpRefreshEvent = new HawkeyeMbpRefreshEvent(false, i2, null);
            this.label = 1;
            if (c0VarR0.emit(hawkeyeMbpRefreshEvent, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            d dVar = d.this;
            this.label = 2;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onReconnectClicked$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {655}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = d.this.mbpConnectionRequestsFlow;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = d.this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails = null;
                }
                this.label = 1;
                if (c0Var.emit(hawkeyeMbpInfoWithDetails, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$onStatusUpdated$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new o(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.J0();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel$showConnectionErrorBanner$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {487}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ kr.c $connectionBannerError;
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, kr.c cVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.$mbpDevice = hawkeyeMbpInfoWithDetails;
            this.$connectionBannerError = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new p(this.$mbpDevice, this.$connectionBannerError, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                po0.c0 c0Var = dVar._errorBannerFlow;
                String strG = this.$mbpDevice.getBaseInfo().g();
                tw.f.ShowBanner showBanner = new tw.f.ShowBanner(new MABannerConfig(this.$connectionBannerError.a().getText(), this.$connectionBannerError.b().getText(), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
                this.label = 1;
                if (dVar.j0(c0Var, strG, showBanner, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {832, 321}, m = "updateMbpData", n = {"newDetailsInfo", "connectionStatus", "$this$withLock_u24default$iv", "$i$f$withLock", "newDetailsInfo", "connectionStatus", "$this$withLock_u24default$iv", "it", "$i$f$withLock", "$i$a$-withLock$default-HawkeyeMagicBandPlusDetailsViewModel$updateMbpData$deviceStatusResult$1", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$updateMbpData$deviceStatusResult$1$1"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 1)
    static final class q extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.N0(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusDetailsViewModel", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {585}, m = "updatePhysicalDeviceAndRefresh", n = {}, s = {}, v = 1)
    static final class r extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.O0(this);
        }
    }

    @Inject
    public d(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c cVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b bVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar2, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.ui.common.d dVar, @NotNull hr.b<zr.b> bVar3, @NotNull hr.b<lr.a> bVar4, @NotNull fv.d dVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c cVar3, @NotNull aw.a aVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar) {
        Intrinsics.checkNotNullParameter(bVar, "singleJobManager");
        Intrinsics.checkNotNullParameter(cVar, "getMbpDetailsUseCase");
        Intrinsics.checkNotNullParameter(bVar2, "connectionUsecase");
        Intrinsics.checkNotNullParameter(fVar, "detailsUiMapper");
        Intrinsics.checkNotNullParameter(aVar, "findDeviceForVidUseCase");
        Intrinsics.checkNotNullParameter(cVar2, "headlessApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dVar, "throttledExecutor");
        Intrinsics.checkNotNullParameter(bVar3, "viewContentRepository");
        Intrinsics.checkNotNullParameter(bVar4, "magicbandPlusConfigurationRepository");
        Intrinsics.checkNotNullParameter(dVar2, "manageReporter");
        Intrinsics.checkNotNullParameter(cVar3, "detailsResultMapper");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "productStatusCompatibilityMapper");
        this.singleJobManager = bVar;
        this.getMbpDetailsUseCase = cVar;
        this.connectionUsecase = bVar2;
        this.detailsUiMapper = fVar;
        this.findDeviceForVidUseCase = aVar;
        this.headlessApi = cVar2;
        this.crashHelper = oVar;
        this.throttledExecutor = dVar;
        this.manageReporter = dVar2;
        this.detailsResultMapper = cVar3;
        this.analyticsHelper = aVar2;
        this.productStatusCompatibilityMapper = nVar;
        this._detailsInformationLiveData = new r0<>();
        this._errorBannerFlow = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this._detailsEventsFlow = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this._selectedMbpBasicInfoStateLiveData = new r0<>();
        this.mbpConnectionRequestsFlow = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.viewContent = (zr.b) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar3.getContent(), oVar);
        this.hubMutex = wo0.g.b(false, 1, (Object) null);
        this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.mbpRefreshEvent = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        bVar.c(s1.a(this), 500L);
        Result.Success content = bVar4.getContent();
        if (content instanceof Result.Success) {
            lr.a.b.a aVar3 = (lr.a.b) ((lr.a) content.getData()).a().get("MAGICBAND_PLUS");
            lr.a.b.a aVar4 = aVar3 instanceof lr.a.b.a ? aVar3 : null;
            if (aVar4 != null) {
                this.mbpConnectionTimeoutInMillis = TimeUnit.SECONDS.toMillis(aVar4.d());
                this._isReportAsLostEnabled = Boolean.valueOf(aVar4.c());
                this._isDeactivateEnabled = Boolean.valueOf(aVar4.b());
                this._isActivateEnabled = Boolean.valueOf(aVar4.a());
                this._isFoundEnabled = Boolean.valueOf(aVar4.g());
            }
        }
        if (content instanceof Result.Failure) {
            oVar.recordHandledException(new Exception(((Result.Failure) content).getException()));
        }
        po0.k.P(po0.k.U(this.mbpConnectionRequestsFlow, new a(null)), s1.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(d dVar, String str, zr.b bVar, boolean z) {
        dVar.detailsRefetchJob = kotlinx.coroutines.i.d(s1.a(dVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, dVar.new k(str, bVar, z, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final void D0() {
        this.reconnectionTried = true;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new n(null), 3, (Object) null);
    }

    private final void E0(String vid) {
        String str = this.requestVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str = null;
        }
        if (Intrinsics.areEqual(vid, str)) {
            tw.c cVar = this.stateBeforeStatusChangedProgress;
            if (cVar != null) {
                this._selectedMbpBasicInfoStateLiveData.setValue(cVar);
            }
            this.stateBeforeStatusChangedProgress = null;
        }
    }

    private final void F0(vs.a action) {
        zr.b bVar = this.viewContent;
        if (bVar != null) {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar = this.detailsUiMapper;
            HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVarE0 = e0();
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails = null;
            }
            tw.d dVarA = fVar.a(t0(this, aVarE0, hawkeyeMbpInfoWithDetails, null, 4, null));
            if (dVarA != null) {
                k0(bVar, dVarA, action);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void G0(String vid, HawkeyeProduct.HawkeyeProductStatus newStatus) throws NoWhenBranchMatchedException {
        String str = this.requestVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str = null;
        }
        if (Intrinsics.areEqual(vid, str)) {
            ps.c cVarA = this.productStatusCompatibilityMapper.a(newStatus);
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails = null;
            }
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails2 = null;
            }
            this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo.b(hawkeyeMbpInfoWithDetails2.getBaseInfo(), (String) null, (String) null, (MAAssetType) null, (String) null, cVarA, 15, (Object) null), null, null, null, 14, null);
            i0(cVarA);
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new o(null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void I0(tw.d uiModel, String vid) throws NoWhenBranchMatchedException {
        Object detailsLoadFailed;
        Object detailsFetched;
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            return;
        }
        if (uiModel instanceof tw.d.MagicBandPlusDetailsActive) {
            detailsFetched = new tw.c.DetailsFetched(w0(uiModel), ((tw.d.MagicBandPlusDetailsActive) uiModel).getConnectionLoader());
        } else if (uiModel instanceof tw.d.MagicBandPlusDetailsInactive) {
            detailsFetched = new tw.c.DetailsFetched(w0(uiModel), null);
        } else {
            if (uiModel instanceof tw.d.MagicBandPlusDetailsRetrievalError) {
                detailsLoadFailed = new tw.c.DetailsLoadFailed(w0(uiModel), bVar.y().c().c(), bVar.y().c().d());
            } else {
                if (uiModel != null) {
                    throw new NoWhenBranchMatchedException();
                }
                kr.e eVar = (kr.e) bVar.o().get(zr.a.UNKNOWN);
                if (eVar == null) {
                    return;
                } else {
                    detailsLoadFailed = new tw.c.DetailsLoadFailed(new SelectedMbpBaseInfo(new TextWithAccessibility("Unknown Band", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(vid, (String) null, 2, (DefaultConstructorMarker) null), new HawkeyeMagicBandPlusBatteryInformation(eVar.c(), eVar.d())), bVar.y().c().c(), bVar.y().c().d());
                }
            }
            detailsFetched = detailsLoadFailed;
        }
        K0(this._selectedMbpBasicInfoStateLiveData, vid, detailsFetched);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0() throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        zt.b.c cVarC;
        Boolean boolE;
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            this.crashHelper.recordHandledException(new hr.a());
            return;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = null;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        String strG = hawkeyeMbpInfoWithDetails.getBaseInfo().g();
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
        } else {
            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails3;
        }
        zt.b physicalDevice = hawkeyeMbpInfoWithDetails2.getPhysicalDevice();
        n0(bVar, strG, (physicalDevice == null || (cVarC = physicalDevice.c()) == null || (boolE = cVarC.e()) == null) ? false : boolE.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> boolean K0(r0<T> r0Var, String str, T t) {
        String str2 = this.requestVid;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str2 = null;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            return false;
        }
        r0Var.setValue(t);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(HawkeyeMbpInfoWithDetails mbpDevice) {
        kr.c cVarU;
        zr.b bVar = this.viewContent;
        if (bVar == null || (cVarU = bVar.u()) == null) {
            return;
        }
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new p(mbpDevice, cVarU, null), 3, (Object) null);
    }

    private final void M0() {
        aw.a aVar = this.analyticsHelper;
        HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough = this.analyticsPassThrough;
        String str = null;
        if (hawkeyeMbpDetailsAnalyticsPassThrough == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsPassThrough");
            hawkeyeMbpDetailsAnalyticsPassThrough = null;
        }
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listC = hawkeyeMbpDetailsAnalyticsPassThrough.c();
        String str2 = this.requestVid;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
        } else {
            str = str2;
        }
        aVar.l(listC, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object N0(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar, Continuation<? super Unit> continuation) throws Throwable {
        q qVar;
        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar2;
        ju.a aVar3;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo2;
        wo0.a aVar4;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo3;
        int i2;
        wo0.a aVar5;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo4;
        Result resultA;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails5;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails6;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i3 = qVar.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qVar.label = i3 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        } else {
            qVar = new q(continuation);
        }
        Object obj = qVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = qVar.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar2 = aVar;
                if (aVar2 == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED) {
                    aVar4 = this.hubMutex;
                    hawkeyeMBPDetailsInfo3 = hawkeyeMBPDetailsInfo;
                    qVar.L$0 = hawkeyeMBPDetailsInfo3;
                    qVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
                    qVar.L$2 = aVar4;
                    qVar.I$0 = 0;
                    qVar.label = 1;
                    if (aVar4.q((Object) null, qVar) != coroutine_suspended) {
                        i2 = 0;
                    }
                    return coroutine_suspended;
                }
                aVar3 = null;
                hawkeyeMBPDetailsInfo2 = hawkeyeMBPDetailsInfo;
                if (aVar3 != null) {
                    resultA = ct.a.a(aVar3);
                } else {
                    resultA = null;
                }
                if (resultA instanceof Result.Success) {
                    hawkeyeMbpInfoWithDetails5 = this.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails6 = null;
                    } else {
                        hawkeyeMbpInfoWithDetails6 = hawkeyeMbpInfoWithDetails5;
                    }
                    this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails6, null, hawkeyeMBPDetailsInfo2, null, (qt.g) ((Result.Success) resultA).getData(), 5, null);
                } else if (resultA instanceof Result.Failure) {
                    hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails4 = null;
                    } else {
                        hawkeyeMbpInfoWithDetails4 = hawkeyeMbpInfoWithDetails3;
                    }
                    this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails4, null, hawkeyeMBPDetailsInfo2, null, null, 5, null);
                    this.crashHelper.recordHandledException(((Result.Failure) resultA).getException());
                } else {
                    if (resultA != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hawkeyeMbpInfoWithDetails = this.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails2 = null;
                    } else {
                        hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                    }
                    this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails2, null, hawkeyeMBPDetailsInfo2, null, (qt.g) resultA, 5, null);
                }
                return Unit.INSTANCE;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar5 = (wo0.a) qVar.L$2;
                hawkeyeMBPDetailsInfo4 = (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo) qVar.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    aVar3 = (ju.a) obj;
                    aVar5.E((Object) null);
                    hawkeyeMBPDetailsInfo2 = hawkeyeMBPDetailsInfo4;
                    if (aVar3 != null) {
                        resultA = ct.a.a(aVar3);
                    } else {
                        resultA = null;
                    }
                    if (resultA instanceof Result.Success) {
                        hawkeyeMbpInfoWithDetails5 = this.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails6 = null;
                        } else {
                            hawkeyeMbpInfoWithDetails6 = hawkeyeMbpInfoWithDetails5;
                        }
                        this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails6, null, hawkeyeMBPDetailsInfo2, null, (qt.g) ((Result.Success) resultA).getData(), 5, null);
                    } else if (resultA instanceof Result.Failure) {
                        hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails4 = null;
                        } else {
                            hawkeyeMbpInfoWithDetails4 = hawkeyeMbpInfoWithDetails3;
                        }
                        this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails4, null, hawkeyeMBPDetailsInfo2, null, null, 5, null);
                        this.crashHelper.recordHandledException(((Result.Failure) resultA).getException());
                    } else {
                        if (resultA != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        hawkeyeMbpInfoWithDetails = this.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails2 = null;
                        } else {
                            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                        }
                        this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails2, null, hawkeyeMBPDetailsInfo2, null, (qt.g) resultA, 5, null);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    aVar5.E((Object) null);
                    throw th;
                }
            }
            int i5 = qVar.I$0;
            wo0.a aVar6 = (wo0.a) qVar.L$2;
            HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar7 = (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a) qVar.L$1;
            HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo5 = (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo) qVar.L$0;
            ResultKt.throwOnFailure(obj);
            aVar4 = aVar6;
            i2 = i5;
            aVar2 = aVar7;
            hawkeyeMBPDetailsInfo3 = hawkeyeMBPDetailsInfo5;
            yt.a aVar8 = this.magicBandPlusHub;
            if (aVar8 != null) {
                com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
                qVar.L$0 = hawkeyeMBPDetailsInfo3;
                qVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
                qVar.L$2 = aVar4;
                qVar.L$3 = SpillingKt.nullOutSpilledVariable(aVar8);
                qVar.I$0 = i2;
                qVar.I$1 = 0;
                qVar.I$2 = 0;
                qVar.label = 2;
                Object objQ = cVar.q(aVar8, qVar);
                if (objQ != coroutine_suspended) {
                    aVar5 = aVar4;
                    obj = objQ;
                    hawkeyeMBPDetailsInfo4 = hawkeyeMBPDetailsInfo3;
                    aVar3 = (ju.a) obj;
                }
                return coroutine_suspended;
            }
            aVar5 = aVar4;
            aVar3 = null;
            hawkeyeMBPDetailsInfo4 = hawkeyeMBPDetailsInfo3;
            aVar5.E((Object) null);
            hawkeyeMBPDetailsInfo2 = hawkeyeMBPDetailsInfo4;
            if (aVar3 != null) {
                resultA = ct.a.a(aVar3);
            } else {
                resultA = null;
            }
            if (resultA instanceof Result.Success) {
                hawkeyeMbpInfoWithDetails5 = this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails6 = null;
                } else {
                    hawkeyeMbpInfoWithDetails6 = hawkeyeMbpInfoWithDetails5;
                }
                this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails6, null, hawkeyeMBPDetailsInfo2, null, (qt.g) ((Result.Success) resultA).getData(), 5, null);
            } else if (resultA instanceof Result.Failure) {
                hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails4 = null;
                } else {
                    hawkeyeMbpInfoWithDetails4 = hawkeyeMbpInfoWithDetails3;
                }
                this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails4, null, hawkeyeMBPDetailsInfo2, null, null, 5, null);
                this.crashHelper.recordHandledException(((Result.Failure) resultA).getException());
            } else {
                if (resultA != null) {
                    throw new NoWhenBranchMatchedException();
                }
                hawkeyeMbpInfoWithDetails = this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails2 = null;
                } else {
                    hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                }
                this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails2, null, hawkeyeMBPDetailsInfo2, null, (qt.g) resultA, 5, null);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            aVar5 = aVar4;
            aVar5.E((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O0(Continuation<? super Unit> continuation) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
        r rVar;
        zt.b bVarA;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
        if (continuation instanceof r) {
            rVar = (r) continuation;
            int i2 = rVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rVar.label = i2 - Integer.MIN_VALUE;
            } else {
                rVar = new r(continuation);
            }
        } else {
            rVar = new r(continuation);
        }
        Object objJ = rVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = rVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            rVar.label = 1;
            objJ = cVar.j(rVar);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        Result.Success successA = ct.a.a((ju.a) objJ);
        if (successA instanceof Result.Success) {
            com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar = this.findDeviceForVidUseCase;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails2 = null;
            }
            bVarA = aVar.a(hawkeyeMbpInfoWithDetails2.getBaseInfo().g(), (List) successA.getData());
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            bVarA = null;
        }
        if (bVarA != null) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails = null;
            } else {
                hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails3;
            }
            this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, null, null, bVarA, null, 11, null);
            J0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void P0(HawkeyeMbpInfoWithDetails mbpDevice, Exception exception) throws NoWhenBranchMatchedException {
        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = this.reconnectionTried ? HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.REPAIR : HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.mbpConnectionStatus = aVar;
        I0(h0(t0(this, aVar, mbpDevice, null, 4, null)), mbpDevice.getBaseInfo().g());
        if (exception != null) {
            this.crashHelper.recordHandledException(exception);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void Q0(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Exception exc, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 2) != 0) {
            exc = null;
        }
        dVar.P0(hawkeyeMbpInfoWithDetails, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(String vid, tw.d detailsModel, zr.b content) {
        if (detailsModel instanceof tw.d.MagicBandPlusDetailsRetrievalError) {
            tw.d.MagicBandPlusDetailsRetrievalError magicBandPlusDetailsRetrievalError = (tw.d.MagicBandPlusDetailsRetrievalError) detailsModel;
            K0(this._selectedMbpBasicInfoStateLiveData, vid, new tw.c.DetailsLoadFailed(new SelectedMbpBaseInfo(magicBandPlusDetailsRetrievalError.getProductName(), magicBandPlusDetailsRetrievalError.getVid(), magicBandPlusDetailsRetrievalError.getBatteryInfo()), content.y().c().c(), content.y().c().d()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0() {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail hawkeyeUpdateDetailE;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        String str = null;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = hawkeyeMbpInfoWithDetails.getDetailsInfo();
        if (((detailsInfo == null || (hawkeyeUpdateDetailE = detailsInfo.e()) == null) ? null : hawkeyeUpdateDetailE.b()) == ps.a.UPDATE_NEEDED) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails2 = null;
            }
            qt.g physicalDeviceStatus = hawkeyeMbpInfoWithDetails2.getPhysicalDeviceStatus();
            hv.b bVar = physicalDeviceStatus != null ? new hv.b(String.valueOf(physicalDeviceStatus.c().a()), physicalDeviceStatus.f().b(), physicalDeviceStatus.f().c(), physicalDeviceStatus.f().a()) : null;
            fv.d dVar = this.manageReporter;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails3 = null;
            }
            String strG = hawkeyeMbpInfoWithDetails3.getBaseInfo().g();
            String str2 = this.guestSwid;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
            } else {
                str = str2;
            }
            dVar.j(strG, str, bVar, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeMagicBandPlusDetailsViewUiConfiguration.a e0() {
        po0.h0 h0VarB;
        List listB;
        yt.a aVar = this.magicBandPlusHub;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = null;
        if (((aVar == null || (h0VarB = aVar.b()) == null || (listB = h0VarB.b()) == null) ? null : (bu.a) CollectionsKt.lastOrNull(listB)) instanceof bu.a.a) {
            return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails2 = null;
        }
        if (hawkeyeMbpInfoWithDetails2.getPhysicalDevice() != null) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            } else {
                hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails3;
            }
            if (hawkeyeMbpInfoWithDetails.getBaseInfo().c() == ps.c.ACTIVATED) {
                return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING;
            }
        }
        return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
    }

    private final void f0() {
        f2 f2Var = this.detailsRefetchJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.detailsRefetchJob = null;
        this.magicBandPlusHub = null;
        this.requestVid = "";
        this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.reconnectionTried = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g0(HawkeyeMbpInfoWithDetails mbpDevice) throws NoWhenBranchMatchedException {
        zt.b physicalDevice = mbpDevice.getPhysicalDevice();
        if (physicalDevice != null) {
            mbpDevice.getBaseInfo().g();
            mbpDevice.getBaseInfo().f();
            f2 f2Var = this.connectionJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            HawkeyeMagicBandPlusDetailsViewUiConfiguration hawkeyeMagicBandPlusDetailsViewUiConfigurationT0 = t0(this, this.reconnectionTried ? HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING : HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.AUTO_RECONNECTING, mbpDevice, null, 4, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            tw.d dVarH0 = h0(hawkeyeMagicBandPlusDetailsViewUiConfigurationT0);
            objectRef.element = dVarH0;
            I0(dVarH0, mbpDevice.getBaseInfo().g());
            this.connectionJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0052d(mbpDevice, objectRef, physicalDevice, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tw.d h0(HawkeyeMagicBandPlusDetailsViewUiConfiguration bandConfiguration) {
        String strG = bandConfiguration.getMagicBandModel().getBaseInfo().g();
        tw.d dVarA = this.detailsUiMapper.a(bandConfiguration);
        K0(this._detailsInformationLiveData, strG, dVarA);
        return dVarA;
    }

    private final void i0(ps.c newStatus) {
        yt.a aVar = this.magicBandPlusHub;
        if (aVar == null || newStatus == ps.c.ACTIVATED) {
            return;
        }
        this.headlessApi.k(aVar);
        this.magicBandPlusHub = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object j0(po0.c0<T> c0Var, String str, T t, Continuation<? super Boolean> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.label = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.label;
        boolean z = true;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.requestVid;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestVid");
                str2 = null;
            }
            if (Intrinsics.areEqual(str, str2)) {
                eVar.L$0 = SpillingKt.nullOutSpilledVariable(c0Var);
                eVar.L$1 = SpillingKt.nullOutSpilledVariable(str);
                eVar.L$2 = SpillingKt.nullOutSpilledVariable(t);
                eVar.label = 1;
                if (c0Var.emit(t, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                z = false;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    private final void k0(zr.b content, tw.d detailsUiModel, vs.a action) {
        TextWithAccessibility textWithAccessibilityM;
        if (action == null || (textWithAccessibilityM = (TextWithAccessibility) content.l().get(action)) == null) {
            textWithAccessibilityM = content.m();
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        TextWithAccessibility textWithAccessibilityE = content.e(hawkeyeMbpInfoWithDetails.getBaseInfo().f());
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails2 = null;
        }
        SelectedMbpBaseInfo selectedMbpBaseInfo = new SelectedMbpBaseInfo(textWithAccessibilityE, content.c(hawkeyeMbpInfoWithDetails2.getBaseInfo().e()), detailsUiModel.getBatteryInfo());
        r0<tw.c> r0Var = this._selectedMbpBasicInfoStateLiveData;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails3 = null;
        }
        K0(r0Var, hawkeyeMbpInfoWithDetails3.getBaseInfo().g(), new tw.c.LoadingDetails(selectedMbpBaseInfo, textWithAccessibilityM));
        r0<tw.d> r0Var2 = this._detailsInformationLiveData;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails4 = null;
        }
        K0(r0Var2, hawkeyeMbpInfoWithDetails4.getBaseInfo().g(), null);
    }

    static /* synthetic */ void l0(d dVar, zr.b bVar, tw.d dVar2, vs.a aVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            aVar = null;
        }
        dVar.k0(bVar, dVar2, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(zr.b content, String vid, boolean isBandPaired) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.b(this.singleJobManager, INITIALIZATION_DETAILS_JOB_TAG, null, new f(vid, content, isBandPaired, null), 2, null);
    }

    private final HawkeyeMagicBandPlusDetailsViewUiConfiguration s0(HawkeyeMagicBandPlusDetailsViewUiConfiguration.a connectionStatus, HawkeyeMbpInfoWithDetails magicBandModel, Function0<Unit> bannerActionListener) {
        String str;
        HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough;
        String str2;
        String str3 = this.guestSwid;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
            str = null;
        } else {
            str = str3;
        }
        HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough2 = this.analyticsPassThrough;
        if (hawkeyeMbpDetailsAnalyticsPassThrough2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsPassThrough");
            hawkeyeMbpDetailsAnalyticsPassThrough = null;
        } else {
            hawkeyeMbpDetailsAnalyticsPassThrough = hawkeyeMbpDetailsAnalyticsPassThrough2;
        }
        Boolean bool = this._isReportAsLostEnabled;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = this._isDeactivateEnabled;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = this._isFoundEnabled;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
        Boolean bool4 = this._isActivateEnabled;
        boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
        String str4 = this.ownerName;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ownerName");
            str2 = null;
        } else {
            str2 = str4;
        }
        return new HawkeyeMagicBandPlusDetailsViewUiConfiguration(connectionStatus, str, str2, hawkeyeMbpDetailsAnalyticsPassThrough, magicBandModel, bannerActionListener, zBooleanValue, zBooleanValue4, zBooleanValue3, zBooleanValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ HawkeyeMagicBandPlusDetailsViewUiConfiguration t0(d dVar, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return dVar.s0(aVar, hawkeyeMbpInfoWithDetails, function0);
    }

    private final SelectedMbpBaseInfo w0(tw.d uiModel) {
        return new SelectedMbpBaseInfo(uiModel.getProductName(), uiModel.getVid(), uiModel.getBatteryInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object z0(final zr.b bVar, final String str, final boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        Function0<Unit> function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.a
            public final Object invoke() {
                return d.A0(this.a, str, bVar, z);
            }
        };
        com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar = this.detailsUiMapper;
        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        tw.d dVarA = fVar.a(s0(aVar, hawkeyeMbpInfoWithDetails, function0));
        c0(str, dVarA, bVar);
        K0(this._detailsInformationLiveData, str, dVarA);
        I0(dVarA, str);
        return Unit.INSTANCE;
    }

    public final void B0(@NotNull mw.b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(result, this, null), 3, (Object) null);
    }

    public final void C0(@NotNull Result<? extends HawkeyePairingFlowActivity.PairingFlowResult> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Result.Success) {
            if (Intrinsics.areEqual(((Result.Success) result).getData(), HawkeyePairingFlowActivity.PairingFlowResult.Paired.INSTANCE)) {
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(null), 3, (Object) null);
            }
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) result).getException());
        }
    }

    public final void m0(@Nullable HawkeyeMbpSelectionDetailsData mbpSelectionData) {
        HawkeyeMbpBaseInfoWithPhysicalDevice magicBandPlus;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfoC;
        if (mbpSelectionData != null && (magicBandPlus = mbpSelectionData.getMagicBandPlus()) != null && (hawkeyeMagicBandPlusBaseInfoC = magicBandPlus.c()) != null) {
            hawkeyeMagicBandPlusBaseInfoC.g();
        }
        f0();
        if (mbpSelectionData != null) {
            HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfoC2 = mbpSelectionData.getMagicBandPlus().c();
            this.guestSwid = mbpSelectionData.getGuestSwid();
            this.ownerName = mbpSelectionData.getOwnerName();
            this.requestVid = hawkeyeMagicBandPlusBaseInfoC2.g();
            this.mbpFullData = new HawkeyeMbpInfoWithDetails(mbpSelectionData.getMagicBandPlus().c(), null, mbpSelectionData.getMagicBandPlus().d(), null, 8, null);
            this.analyticsPassThrough = mbpSelectionData.getAnalyticsPassThrough();
            zr.b bVar = this.viewContent;
            if (bVar != null) {
                n0(bVar, hawkeyeMagicBandPlusBaseInfoC2.g(), mbpSelectionData.getMagicBandPlus().d() != null);
            }
        }
    }

    @NotNull
    public final po0.h0<tw.b> o0() {
        return this._detailsEventsFlow;
    }

    @NotNull
    public final androidx.lifecycle.m0<tw.d> p0() {
        return this._detailsInformationLiveData;
    }

    @NotNull
    public final po0.h0<tw.f> q0() {
        return this._errorBannerFlow;
    }

    @NotNull
    public final po0.c0<HawkeyeMbpRefreshEvent> r0() {
        return this.mbpRefreshEvent;
    }

    @NotNull
    public final androidx.lifecycle.m0<tw.c> u0() {
        return this._selectedMbpBasicInfoStateLiveData;
    }

    public final synchronized void v0(@NotNull vw.c event) {
        try {
            Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
            if (event instanceof vw.c.GeneralErrorEvent) {
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(event, null), 3, (Object) null);
            } else if (event instanceof vw.c.Reconnect) {
                D0();
            } else if (event instanceof vw.c.AbstractC0209c.StatusChanged) {
                this.stateBeforeStatusChangedProgress = null;
                G0(((vw.c.AbstractC0209c.StatusChanged) event).getNewProduct().d().b(), ((vw.c.AbstractC0209c.StatusChanged) event).getNewProduct().c());
            } else if (event instanceof vw.c.AbstractC0209c.StatusUpdateInProgress) {
                this.stateBeforeStatusChangedProgress = (tw.c) this._selectedMbpBasicInfoStateLiveData.getValue();
                F0(((vw.c.AbstractC0209c.StatusUpdateInProgress) event).getAction());
            } else if (event instanceof vw.c.AbstractC0209c.FailedToChange) {
                E0(((vw.c.AbstractC0209c.FailedToChange) event).getVid());
            } else if (event instanceof vw.c.d.Unlinked) {
                f2 f2Var = this.connectionJob;
                if (f2Var != null) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                f2 f2Var2 = this.detailsRefetchJob;
                if (f2Var2 != null) {
                    f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void x0(@NotNull AssignAdmissionResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result, AssignAdmissionResult.AssignAdmissionSuccess.INSTANCE)) {
            M0();
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(null), 3, (Object) null);
        } else if (!Intrinsics.areEqual(result, AssignAdmissionResult.AssignAdmissionFailed.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void y0(@NotNull ChangeThemeResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            this.crashHelper.recordHandledException(new zu.a("The content was null when obtaining the change theme result"));
            return;
        }
        if (result instanceof ChangeThemeResult.ThemeChanged) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(null), 3, (Object) null);
        } else if (Intrinsics.areEqual(result, ChangeThemeResult.ThemeChangeFailed.INSTANCE)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(bVar, null), 3, (Object) null);
        } else {
            Unit unit = Unit.INSTANCE;
        }
    }
}
