package pl;

import android.app.Application;
import android.content.Context;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.ForbiddenError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.datasource.entity.UnauthorizedError;
import com.disney.hkdlcore.data.model.MyExperience;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;
import com.disney.hkdlcore.domain.entity.StoreType;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdluilib.view.alert.AlertMessageBarDisplayModel;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import java.io.File;
import java.util.concurrent.CancellationException;
import jl.FulfillmentLocationDisplayModel;
import jl.MyOrderSectionDisplayModel;
import jl.NotificationDisplayModel;
import jl.PickUpStatusDisplayModel;
import jl.PickupLocationDisplayModel;
import jl.PrepareFoodSectionDisplayModel;
import jl.RedemptionStatusDisplayModel;
import jl.SectionDisplayModel;
import jl.ServeMethodDisplayModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 \u0084\u00022\u00020\u0001:\u0001RBU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\u001bJ\r\u0010\"\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010\u001dJ\r\u0010#\u001a\u00020\u0017¢\u0006\u0004\b#\u0010\u001dJ\r\u0010$\u001a\u00020\u0017¢\u0006\u0004\b$\u0010\u001dJ\r\u0010%\u001a\u00020\u0017¢\u0006\u0004\b%\u0010\u001dJ\u0015\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0015¢\u0006\u0004\b'\u0010\u001bJ\u0015\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0017¢\u0006\u0004\b+\u0010\u001dJ\u0017\u0010-\u001a\u00020\u00172\b\b\u0002\u0010,\u001a\u00020\u0015¢\u0006\u0004\b-\u0010\u001bJ\u0018\u0010.\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00172\b\b\u0002\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0017¢\u0006\u0004\b4\u0010\u001dJ\r\u00105\u001a\u00020\u0017¢\u0006\u0004\b5\u0010\u001dJ\r\u00106\u001a\u00020\u0017¢\u0006\u0004\b6\u0010\u001dJ+\u0010;\u001a\u00020\u00172\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0017¢\u0006\u0004\b=\u0010\u001dJ\u0010\u0010>\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b>\u0010?J*\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0082@¢\u0006\u0004\bG\u0010HJ\u0016\u0010J\u001a\u0004\u0018\u00010I*\u00020@H\u0082@¢\u0006\u0004\bJ\u0010KJ\u0016\u0010M\u001a\u0004\u0018\u00010L*\u00020@H\u0082@¢\u0006\u0004\bM\u0010KJ\u0017\u0010O\u001a\u00020\u00172\u0006\u0010N\u001a\u00020\u0015H\u0002¢\u0006\u0004\bO\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00150e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010cR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010cR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010cR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010cR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00040a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010cR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00040e8\u0006¢\u0006\f\n\u0004\bu\u0010g\u001a\u0004\bv\u0010iR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010cR\u001f\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0e8\u0006¢\u0006\f\n\u0004\b{\u0010g\u001a\u0004\b|\u0010iR\u001d\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010cR\"\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010~0e8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010g\u001a\u0005\b\u0082\u0001\u0010iR+\u0010\u0086\u0001\u001a\u0017\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020~\u0018\u00010\u0084\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010cR/\u0010\u0089\u0001\u001a\u0017\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020~\u0018\u00010\u0084\u00010e8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010g\u001a\u0005\b\u0088\u0001\u0010iR\u001f\u0010\u008c\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010cR#\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u00010e8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010g\u001a\u0005\b\u008e\u0001\u0010iR\u001e\u0010\u0091\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010cR\"\u0010\u0094\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0e8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010g\u001a\u0005\b\u0093\u0001\u0010iR\u001f\u0010\u0097\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010cR#\u0010\u009a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010e8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010g\u001a\u0005\b\u0099\u0001\u0010iR\u001e\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010cR\"\u0010\u009f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0e8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010g\u001a\u0005\b\u009e\u0001\u0010iR\u001e\u0010¡\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010cR\"\u0010¤\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0e8\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010g\u001a\u0005\b£\u0001\u0010iR\u001f\u0010§\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¥\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010cR#\u0010ª\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¥\u00010e8\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010g\u001a\u0005\b©\u0001\u0010iR\u001f\u0010\u00ad\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010«\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010cR#\u0010°\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010«\u00010e8\u0006¢\u0006\u000e\n\u0005\b®\u0001\u0010g\u001a\u0005\b¯\u0001\u0010iR\u001f\u0010³\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010±\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b²\u0001\u0010cR#\u0010¶\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010±\u00010e8\u0006¢\u0006\u000e\n\u0005\b´\u0001\u0010g\u001a\u0005\bµ\u0001\u0010iR\u001f\u0010¹\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010·\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¸\u0001\u0010cR#\u0010¼\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010·\u00010e8\u0006¢\u0006\u000e\n\u0005\bº\u0001\u0010g\u001a\u0005\b»\u0001\u0010iR\u001c\u0010À\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Ã\u0001\u001a\u00030Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¨\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010¿\u0001R\u001a\u0010Ç\u0001\u001a\u00030Á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010¨\u0001R\u001e\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R#\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170Ì\u00018\u0006¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÒ\u0001\u0010cR\u001c\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÔ\u0001\u0010cR\u001e\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010Ê\u0001R\u001e\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ê\u0001R\u001e\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Ê\u0001R \u0010Ý\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ê\u0001R%\u0010à\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040Ì\u00018\u0006¢\u0006\u0010\n\u0006\bÞ\u0001\u0010Î\u0001\u001a\u0006\bß\u0001\u0010Ð\u0001R+\u0010â\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0084\u00010È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010Ê\u0001R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010Ê\u0001R\u001e\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010Ê\u0001R.\u0010ê\u0001\u001a\u0014\u0012\u000f\u0012\r è\u0001*\u0005\u0018\u00010ç\u00010ç\u00010Ì\u00018\u0006¢\u0006\u0010\n\u0006\bé\u0001\u0010Î\u0001\u001a\u0006\bê\u0001\u0010Ð\u0001R\u0019\u0010ì\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010Ú\u0001R\u001f\u0010ï\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010í\u00010a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bî\u0001\u0010cR#\u0010ò\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010í\u00010e8\u0006¢\u0006\u000e\n\u0005\bð\u0001\u0010g\u001a\u0005\bñ\u0001\u0010iR\u001e\u0010ô\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bó\u0001\u0010cR\u001c\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bõ\u0001\u0010cR\u0018\u0010N\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010Ú\u0001R\u001b\u0010ù\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170Ì\u00018F¢\u0006\b\u001a\u0006\bø\u0001\u0010Ð\u0001R\u001b\u0010û\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040Ì\u00018F¢\u0006\b\u001a\u0006\bú\u0001\u0010Ð\u0001R\u001b\u0010ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040Ì\u00018F¢\u0006\b\u001a\u0006\bü\u0001\u0010Ð\u0001R(\u0010ÿ\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0084\u00010Ì\u00018F¢\u0006\b\u001a\u0006\bþ\u0001\u0010Ð\u0001R\u001b\u0010\u0081\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170Ì\u00018F¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010Ð\u0001R\u001b\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170Ì\u00018F¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010Ð\u0001¨\u0006\u0085\u0002"}, d2 = {"Lpl/h0;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", C4Constants.LogDomain.DEFAULT, "transactionId", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lhl/g;", "fulfillmentUseCaseManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "storeTypeUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lhl/g;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/domain/StoreTypeUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "isGranted", C4Constants.LogDomain.DEFAULT, "Q0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x1", "(Z)V", "setLoading", "()V", "onLoginSuccess", "u1", "triggerByOnResume", "r1", "t1", "n1", CoreConstant.DEFAULT_PRODUCT_ORDER_API_VERSION, "retry", "isFromPopUpPage", "f1", WebPaymentActivity.INTENT_KEY_ORDER_ID, "i1", "(Ljava/lang/String;)V", "g1", "fromIcon", "h1", "k1", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/l0;", "dispatcher", "l1", "(Lkotlinx/coroutines/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w1", "o1", "p1", "Lbb/e$c;", "state", "url", "source", "j1", "(Lbb/e$c;Ljava/lang/String;Ljava/lang/String;)V", "e1", "H0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "item", "Lil/e;", "detailUseCase", "Lil/a0;", "translationUseCase", "Ljl/m;", "d1", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;Lil/e;Lil/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljl/a;", "M0", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlcore/domain/entity/StoreType;", "b1", "isPendingStatusUpdate", "q1", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "d", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "e", "Lhl/g;", "f", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "g", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "h", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "i", "Lqm/n;", "Lln0/d0;", "j", "Lln0/d0;", "_isShowPopup", "Lkotlinx/coroutines/flow/StateFlow;", "k", "Lkotlinx/coroutines/flow/StateFlow;", "c1", "()Lkotlinx/coroutines/flow/StateFlow;", "isShowPopup", "l", "_isShowTxnIdInPopup", "m", "_isShowTxnIdInRedemptionQrCode", "n", "_isCallingApi", "o", "_isFirstTimeCallApi", "p", "_toolbarTitle", "q", "getToolbarTitle", "toolbarTitle", "Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;", "r", "_alertMessageFlow", "s", "I0", "alertMessageFlow", "Ljl/q;", "t", "_redemptionStatusDisplayModel", "u", "W0", "redemptionStatusDisplayModel", "Lkotlin/Pair;", "v", "_qrCodePopupDisplayModel", "w", "V0", "qrCodePopupDisplayModel", "Ljl/l;", "x", "_pickUpStatusFlow", "y", "S0", "pickUpStatusFlow", "z", "_noteSectionDisplayModel", "A", "P0", "noteSectionDisplayModel", "Ljl/n;", "B", "_prepareFoodSectionDisplayModel", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "U0", "prepareFoodSectionDisplayModel", "D", "_pickupLocationDisplayModelFlow", "E", "T0", "pickupLocationDisplayModelFlow", "F", "_fulfillmentLocationDisplayModel", "G", "N0", "fulfillmentLocationDisplayModel", "Ljl/s;", "H", "_serveMethodDisplayModel", "I", "getServeMethodDisplayModel", "serveMethodDisplayModel", "Ljl/d;", "J", "_myOrderItemDisplayModel", "K", "O0", "myOrderItemDisplayModel", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", BaseTLSIdentity.CERT_ATTRIBUTE_LOCALITY, "_emptyViewState", "M", "getEmptyViewState", "emptyViewState", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "N", "_loadingState", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "getLoadingState", "loadingState", "Lkotlinx/coroutines/f2;", "P", "Lkotlinx/coroutines/f2;", "waitTimePollingJob", C4Constants.LogDomain.DEFAULT, "Q", "waitTimePollingInterval", "R", "pollingMyExperienceJob", "S", "pollingMyExperienceInterval", "Lkn0/g;", "T", "Lkn0/g;", "_routeToLoginEvent", "Lln0/i;", "U", "Lln0/i;", "getRouteToLoginEvent", "()Lln0/i;", "routeToLoginEvent", "V", "_isLoggingIn", "W", "_isResourceReady", "X", "_routeToListingPageEvent", "Y", "_routeToOrderHistoryPageEvent", "Z", "_routeToExternalPageEvent", "a0", "_routeToMaintenanceEvent", "b0", "getRouteToMaintenanceEvent", "routeToMaintenanceEvent", "c0", "_displayErrorBannerEvent", "d0", "_showNotificationPermissionDialogEvent", "e0", "_checkPermissionEvent", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType", "f0", "isResourceUpdated", "g0", "isNotificationPermissionDialogPop", "Ljl/e;", "h0", "_notificationPermissionDisplayModel", "i0", "R0", "notificationPermissionDisplayModel", "j0", "_analyticTrackingItem", "k0", "_didPauseState", "l0", "Y0", "routeToListingPageEvent", "Z0", "routeToOrderHistoryPageEvent", "X0", "routeToExternalPageEvent", "K0", "displayErrorBannerEvent", "a1", "showNotificationPermissionDialogEvent", "J0", "checkPermissionEvent", "m0", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class h0 extends androidx.lifecycle.r1 {

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n0 = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final StateFlow<AlertMessageBarDisplayModel> noteSectionDisplayModel;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ln0.d0<PrepareFoodSectionDisplayModel> _prepareFoodSectionDisplayModel;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final StateFlow<PrepareFoodSectionDisplayModel> prepareFoodSectionDisplayModel;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final ln0.d0<PickupLocationDisplayModel> _pickupLocationDisplayModelFlow;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final StateFlow<PickupLocationDisplayModel> pickupLocationDisplayModelFlow;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final ln0.d0<FulfillmentLocationDisplayModel> _fulfillmentLocationDisplayModel;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final StateFlow<FulfillmentLocationDisplayModel> fulfillmentLocationDisplayModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ln0.d0<ServeMethodDisplayModel> _serveMethodDisplayModel;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final StateFlow<ServeMethodDisplayModel> serveMethodDisplayModel;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final ln0.d0<MyOrderSectionDisplayModel> _myOrderItemDisplayModel;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final StateFlow<MyOrderSectionDisplayModel> myOrderItemDisplayModel;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ln0.d0<EmptyStatus> _emptyViewState;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final StateFlow<EmptyStatus> emptyViewState;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final ln0.d0<LoadingState> _loadingState;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final StateFlow<LoadingState> loadingState;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private kotlinx.coroutines.f2 waitTimePollingJob;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private int waitTimePollingInterval;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private kotlinx.coroutines.f2 pollingMyExperienceJob;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private int pollingMyExperienceInterval;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final kn0.g<Unit> _routeToLoginEvent;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final ln0.i<Unit> routeToLoginEvent;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isLoggingIn;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isResourceReady;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final kn0.g<Unit> _routeToListingPageEvent;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final kn0.g<String> _routeToOrderHistoryPageEvent;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final kn0.g<String> _routeToExternalPageEvent;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private final kn0.g<String> _routeToMaintenanceEvent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String transactionId;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private final ln0.i<String> routeToMaintenanceEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String entryPoint;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final kn0.g<Pair<String, String>> _displayErrorBannerEvent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final HKDLCommonResourceManager commonResourceManager;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final kn0.g<Unit> _showNotificationPermissionDialogEvent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final hl.g fulfillmentUseCaseManager;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private final kn0.g<Unit> _checkPermissionEvent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MaintenanceUseCase maintenanceUseCase;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final ln0.i<CommonResourceStatus> isResourceUpdated;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StoreTypeUseCase storeTypeUseCase;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private boolean isNotificationPermissionDialogPop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AnalyticsTracker analyticsTracker;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final ln0.d0<NotificationDisplayModel> _notificationPermissionDisplayModel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final qm.n crashHelper;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final StateFlow<NotificationDisplayModel> notificationPermissionDisplayModel;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isShowPopup;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final ln0.d0<MyExpItem> _analyticTrackingItem;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final StateFlow<Boolean> isShowPopup;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _didPauseState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isShowTxnIdInPopup;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private boolean isPendingStatusUpdate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isShowTxnIdInRedemptionQrCode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isCallingApi;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isFirstTimeCallApi;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ln0.d0<String> _toolbarTitle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final StateFlow<String> toolbarTitle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ln0.d0<AlertMessageBarDisplayModel> _alertMessageFlow;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final StateFlow<AlertMessageBarDisplayModel> alertMessageFlow;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ln0.d0<RedemptionStatusDisplayModel> _redemptionStatusDisplayModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final StateFlow<RedemptionStatusDisplayModel> redemptionStatusDisplayModel;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final ln0.d0<Pair<String, RedemptionStatusDisplayModel>> _qrCodePopupDisplayModel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final StateFlow<Pair<String, RedemptionStatusDisplayModel>> qrCodePopupDisplayModel;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ln0.d0<PickUpStatusDisplayModel> _pickUpStatusFlow;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final StateFlow<PickUpStatusDisplayModel> pickUpStatusFlow;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final ln0.d0<AlertMessageBarDisplayModel> _noteSectionDisplayModel;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;

        /* JADX INFO: renamed from: pl.h0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0145a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ h0 k;

            /* JADX INFO: renamed from: pl.h0$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1$1$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0146a extends SuspendLambda implements Function2<CommonResourceStatus, Continuation<? super Unit>, Object> {
                int j;
                /* synthetic */ Object k;
                final /* synthetic */ h0 l;

                /* JADX INFO: renamed from: pl.h0$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                public static final /* synthetic */ class C0147a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[CommonResourceStatus.values().length];
                        try {
                            iArr[CommonResourceStatus.failure.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[CommonResourceStatus.success.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[CommonResourceStatus.loading.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0146a(h0 h0Var, Continuation<? super C0146a> continuation) {
                    super(2, continuation);
                    this.l = h0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0146a c0146a = new C0146a(this.l, continuation);
                    c0146a.k = obj;
                    return c0146a;
                }

                public final Object invoke(CommonResourceStatus commonResourceStatus, Continuation<? super Unit> continuation) {
                    return create(commonResourceStatus, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    MyExperience myExperience;
                    Integer pollMyExperiencePerSecond;
                    CommonResourceStatus commonResourceStatus = (CommonResourceStatus) this.k;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    int i = commonResourceStatus == null ? -1 : C0147a.a[commonResourceStatus.ordinal()];
                    if (i == 1 || i == 2) {
                        this.l._isResourceReady.setValue(Boxing.boxBoolean(true));
                        h0 h0Var = this.l;
                        OnePlatformUiConfig uiConfig = h0Var.fulfillmentUseCaseManager.getUiConfigUseCase().getUiConfig();
                        h0Var.pollingMyExperienceInterval = (uiConfig == null || (myExperience = uiConfig.getMyExperience()) == null || (pollMyExperiencePerSecond = myExperience.getPollMyExperiencePerSecond()) == null) ? 10 : pollMyExperiencePerSecond.intValue();
                        h0.s1(this.l, false, 1, null);
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.l._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0145a(h0 h0Var, Continuation<? super C0145a> continuation) {
                super(2, continuation);
                this.k = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0145a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<CommonResourceStatus> iVarIsResourceUpdated = this.k.isResourceUpdated();
                    C0146a c0146a = new C0146a(this.k, null);
                    this.j = 1;
                    if (ln0.k.l(iVarIsResourceUpdated, c0146a, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1$2", f = "MyExperienceDetailViewModel.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nMyExperienceDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$1$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,956:1\n17#2:957\n19#2:961\n46#3:958\n51#3:960\n105#4:959\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$1$2\n*L\n269#1:957\n269#1:961\n269#1:958\n269#1:960\n269#1:959\n*E\n"})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ h0 k;

            /* JADX INFO: renamed from: pl.h0$a$b$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1$2$2", f = "MyExperienceDetailViewModel.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0148a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ h0 k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0148a(h0 h0Var, Continuation<? super C0148a> continuation) {
                    super(2, continuation);
                    this.k = h0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0148a(this.k, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        kn0.g gVar = this.k._routeToMaintenanceEvent;
                        Object value = this.k._toolbarTitle.getValue();
                        this.j = 1;
                        if (gVar.o(value, this) == coroutine_suspended) {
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

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: pl.h0$a$b$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", C4Constants.LogDomain.DEFAULT, "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
            public static final class C0149b implements ln0.i<Boolean> {
                final /* synthetic */ ln0.i a;

                /* JADX INFO: renamed from: pl.h0$a$b$b$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$1$2\n*L\n1#1,49:1\n18#2:50\n19#2:52\n269#3:51\n*E\n"})
                public static final class C0150a<T> implements ln0.j {
                    final /* synthetic */ ln0.j a;

                    /* JADX INFO: renamed from: pl.h0$a$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$1$2$invokeSuspend$$inlined$filter$1$2", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                    public static final class C0151a extends ContinuationImpl {
                        /* synthetic */ Object j;
                        int k;
                        Object l;
                        Object m;
                        Object o;
                        Object p;
                        int q;

                        public C0151a(Continuation continuation) {
                            super(continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.j = obj;
                            this.k |= Integer.MIN_VALUE;
                            return C0150a.this.emit(null, this);
                        }
                    }

                    public C0150a(ln0.j jVar) {
                        this.a = jVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    public final Object emit(Object obj, Continuation continuation) {
                        C0151a c0151a;
                        if (continuation instanceof C0151a) {
                            c0151a = (C0151a) continuation;
                            int i = c0151a.k;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                c0151a.k = i - Integer.MIN_VALUE;
                            } else {
                                c0151a = new C0151a(continuation);
                            }
                        } else {
                            c0151a = new C0151a(continuation);
                        }
                        Object obj2 = c0151a.j;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = c0151a.k;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            ln0.j jVar = this.a;
                            if (((Boolean) obj).booleanValue()) {
                                c0151a.l = SpillingKt.nullOutSpilledVariable(obj);
                                c0151a.m = SpillingKt.nullOutSpilledVariable(c0151a);
                                c0151a.o = SpillingKt.nullOutSpilledVariable(obj);
                                c0151a.p = SpillingKt.nullOutSpilledVariable(jVar);
                                c0151a.q = 0;
                                c0151a.k = 1;
                                if (jVar.emit(obj, c0151a) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                public C0149b(ln0.i iVar) {
                    this.a = iVar;
                }

                public Object collect(ln0.j jVar, Continuation continuation) {
                    Object objCollect = this.a.collect(new C0150a(jVar), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0 h0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.k = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0149b c0149b = new C0149b(this.k.maintenanceUseCase.isFulfillmentMaintenance());
                    C0148a c0148a = new C0148a(this.k, null);
                    this.j = 1;
                    if (ln0.k.l(c0149b, c0148a, this) == coroutine_suspended) {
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

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = h0.this.new a(continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0145a(h0.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(h0.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pl.h0$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lpl/h0$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "transactionId", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Landroidx/lifecycle/u1$c;", "b", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/u1$c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nMyExperienceDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,956:1\n32#2:957\n69#2,2:958\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$Companion\n*L\n99#1:957\n100#1:958,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final h0 c(String str, String str2, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            Object objA = aVar.a(androidx.lifecycle.u1.a.e);
            if (objA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Application application = (Application) objA;
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
            HKDLCoreComponentProvider hKDLCoreComponentProvider = (HKDLCoreComponentProvider) application;
            StoreTypeUseCase storeTypeUseCase = hKDLCoreComponentProvider.getHKDLCoreComponent().manager().getStoreTypeUseCase();
            MaintenanceUseCase maintenanceUseCase = hKDLCoreComponentProvider.getHKDLCoreComponent().manager().getMaintenanceUseCase();
            po.b applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
            po.a aVarS = applicationContext.s();
            Object applicationContext2 = application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlfulfillment.constants.HKDLFulfillmentComponentProvider");
            bl.b bVarC = ((bl.c) applicationContext2).c();
            Context applicationContext3 = application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            HKDLCommonResourceManager commonResourceManager = bVarC.getCommonResourceManager();
            hl.g gVarA = bVarC.a();
            AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
            qm.n nVarA = aVarS.a();
            Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
            return new h0(applicationContext3, str, str2, commonResourceManager, gVarA, maintenanceUseCase, storeTypeUseCase, analyticsTracker, nVarA);
        }

        public final androidx.lifecycle.u1.c b(final String transactionId, final String entryPoint) {
            t5.c cVar = new t5.c();
            cVar.a(Reflection.getOrCreateKotlinClass(h0.class), new Function1() { // from class: pl.i0
                public final Object invoke(Object obj) {
                    return h0.Companion.c(transactionId, entryPoint, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel", f = "MyExperienceDetailViewModel.kt", i = {0}, l = {510}, m = "checkPrepareFoodStatusAfterRefresh", n = {"txnhubId"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return h0.this.H0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 0}, l = {925}, m = "getFulfillmentDisplayModel", n = {"$this$getFulfillmentDisplayModel", "expItem", "pickUpLocation", "fulfillmentLocation"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        /* synthetic */ Object n;
        int p;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return h0.this.M0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$getNotificationPermissionDisplayModel$2", f = "MyExperienceDetailViewModel.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z, Continuation<? super e> continuation) {
            super(2, continuation);
            this.l = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new e(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (h0.this.transactionId == null) {
                    return Unit.INSTANCE;
                }
                il.e myExperienceDetailUseCase = h0.this.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                String str = h0.this.transactionId;
                this.j = 1;
                obj = myExperienceDetailUseCase.a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MyExpItem myExpItem = (MyExpItem) obj;
            NotificationDisplayModel notificationDisplayModel = null;
            Integer numBoxInt = myExpItem != null ? Boxing.boxInt(el.a.b(myExpItem)) : null;
            ln0.d0 d0Var = h0.this._notificationPermissionDisplayModel;
            if (!this.l && numBoxInt != null && numBoxInt.intValue() == 20) {
                notificationDisplayModel = new NotificationDisplayModel(h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.notification.text"), h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.notification.text"), 0, 4, null);
            }
            d0Var.setValue(notificationDisplayModel);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0}, l = {945}, m = "getStoreType", n = {"$this$getStoreType", "expItem", "poiLocationConfigUrl"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        /* synthetic */ Object m;
        int o;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return h0.this.b1(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {881, 882, 888, 896}, m = "mapPickupLocationDisplayModel", n = {"item", "detailUseCase", "translationUseCase", "item", "detailUseCase", "translationUseCase", "item", "detailUseCase", "translationUseCase", "title", "symbol", "item", "detailUseCase", "translationUseCase", "title", "symbol", "counter", "sectionTitle"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 1)
    static final class g extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return h0.this.d1(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onClickPrepareMyFood$1", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {806, 814, 831, 851, 859}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "txnhubId", "$i$a$-runCatching-MyExperienceDetailViewModel$onClickPrepareMyFood$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "txnhubId", "$i$a$-runCatching-MyExperienceDetailViewModel$onClickPrepareMyFood$1$1", "result", "$this$launch", "it", "customError", "$i$a$-onFailure-MyExperienceDetailViewModel$onClickPrepareMyFood$1$2", "$this$launch", "it", "customError", "tempTitleRes", "tempDescRes", "errTitleRes", "errDescRes", "$i$a$-onFailure-MyExperienceDetailViewModel$onClickPrepareMyFood$1$2", "$this$launch", "it", "customError", "$i$a$-onFailure-MyExperienceDetailViewModel$onClickPrepareMyFood$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$3", "L$4", "I$0", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$3", "L$4", "I$0"}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        int r;
        boolean s;
        int t;
        private /* synthetic */ Object u;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = h0.this.new h(continuation);
            hVar.u = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0153  */
        /* JADX WARN: Code duplicated, block: B:54:0x015b  */
        /* JADX WARN: Code duplicated, block: B:55:0x015f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0164  */
        /* JADX WARN: Code duplicated, block: B:81:0x0246  */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0205, code lost:
        
            if (r8.o(r9, r17) == r3) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0209, code lost:
        
            r0 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0243, code lost:
        
            if (r7.o(r11, r17) == r3) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x027d, code lost:
        
            if (r7.o(r8, r17) == r3) goto L83;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:52:0x0153, please report this as an issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            h0 h0Var;
            Throwable th;
            CustomError customError;
            h0 h0Var2;
            h0 h0Var3;
            String txnhubId;
            Object objN;
            kotlinx.coroutines.p0 p0Var;
            String str;
            int i;
            kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) this.u;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.t;
            boolean z = true;
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        h0.this._loadingState.setValue(LoadingState.FullScreenLoading.INSTANCE);
                        h0.this.isPendingStatusUpdate = true;
                        h0Var3 = h0.this;
                        Result.Companion companion = Result.Companion;
                        MyExpItem myExpItem = (MyExpItem) h0Var3._analyticTrackingItem.getValue();
                        if (myExpItem == null || (txnhubId = myExpItem.getTxnhubId()) == null) {
                            return Unit.INSTANCE;
                        }
                        il.o myExperienceUseCase = h0Var3.fulfillmentUseCaseManager.getMyExperienceUseCase();
                        this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.j = h0Var3;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = SpillingKt.nullOutSpilledVariable(txnhubId);
                        this.r = 0;
                        this.t = 1;
                        objN = myExperienceUseCase.n(txnhubId, this);
                        if (objN != coroutine_suspended) {
                            p0Var = p0Var2;
                            str = txnhubId;
                            i = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 == 1) {
                        int i3 = this.r;
                        String str2 = (String) this.l;
                        kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0 h0Var4 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        i = i3;
                        h0Var3 = h0Var4;
                        str = str2;
                        p0Var = p0Var3;
                        objN = obj;
                    } else {
                        if (i2 == 2) {
                            h0Var3 = (h0) this.j;
                            ResultKt.throwOnFailure(obj);
                            h0Var3.isPendingStatusUpdate = false;
                            h0Var3.q1(h0Var3.isPendingStatusUpdate);
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            h0Var = h0.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.getLocalizedMessage();
                                if (th instanceof CustomError) {
                                    customError = (CustomError) th;
                                } else {
                                    customError = null;
                                }
                                if (!(customError instanceof SessionExpiredError) || (customError instanceof ForbiddenError) || (customError instanceof UnauthorizedError)) {
                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(z));
                                    kn0.g gVar = h0Var._routeToLoginEvent;
                                    Unit unit = Unit.INSTANCE;
                                    this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.j = obj2;
                                    this.k = h0Var;
                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                    this.r = 0;
                                    this.t = 3;
                                } else {
                                    if ((customError != null ? customError.getErrorResponse() : null) == null || customError.getErrorResponse() == null) {
                                        kn0.g gVar2 = h0Var._displayErrorBannerEvent;
                                        Pair pair = new Pair(ViewKt.localize(h0Var.applicationContext, "general_error.title.backend.text"), ViewKt.localize(h0Var.applicationContext, "general_error.paragraph.backend.text"));
                                        this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        this.r = 0;
                                        this.t = 5;
                                    } else {
                                        HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                                        AkamaiUDSErrorResponse<?> errorResponse = customError.getErrorResponse();
                                        Intrinsics.checkNotNull(errorResponse, "null cannot be cast to non-null type com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse<*>");
                                        Pair<String, String> errorTitleResAndDescriptionRes = hKDLCoreApiErrorHelper.getErrorTitleResAndDescriptionRes(errorResponse, "my_experience_detail");
                                        String str3 = (String) errorTitleResAndDescriptionRes.component1();
                                        String str4 = (String) errorTitleResAndDescriptionRes.component2();
                                        String strLocalize = ViewKt.localize(h0Var.applicationContext, str3);
                                        String strLocalize2 = ViewKt.localize(h0Var.applicationContext, str4);
                                        if (Intrinsics.areEqual(str3, strLocalize)) {
                                            strLocalize = ViewKt.localize(h0Var.applicationContext, "general_error.title.backend.text");
                                        }
                                        if (Intrinsics.areEqual(str4, strLocalize2)) {
                                            strLocalize2 = ViewKt.localize(h0Var.applicationContext, "general_error.paragraph.backend.text");
                                        }
                                        kn0.g gVar3 = h0Var._displayErrorBannerEvent;
                                        Pair pair2 = new Pair(strLocalize, strLocalize2);
                                        this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        this.n = SpillingKt.nullOutSpilledVariable(str3);
                                        this.o = SpillingKt.nullOutSpilledVariable(str4);
                                        this.p = SpillingKt.nullOutSpilledVariable(strLocalize);
                                        this.q = SpillingKt.nullOutSpilledVariable(strLocalize2);
                                        this.r = 0;
                                        this.t = 4;
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        if (i2 != 3) {
                            if (i2 == 4) {
                            } else if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        h0Var2 = (h0) this.k;
                        ResultKt.throwOnFailure(obj);
                    }
                    h0Var2.isPendingStatusUpdate = false;
                    h0Var2.q1(h0Var2.isPendingStatusUpdate);
                    return Unit.INSTANCE;
                    boolean zBooleanValue = ((Boolean) objN).booleanValue();
                    if (zBooleanValue) {
                        h0Var3.n1();
                        z = true;
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        h0Var = h0.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.getLocalizedMessage();
                            if (th instanceof CustomError) {
                                customError = (CustomError) th;
                            } else {
                                customError = null;
                            }
                            if (customError instanceof SessionExpiredError) {
                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(z));
                                kn0.g gVar4 = h0Var._routeToLoginEvent;
                                Unit unit2 = Unit.INSTANCE;
                                this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = h0Var;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                this.r = 0;
                                this.t = 3;
                            } else {
                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(z));
                                kn0.g gVar5 = h0Var._routeToLoginEvent;
                                Unit unit3 = Unit.INSTANCE;
                                this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = h0Var;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                this.r = 0;
                                this.t = 3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (zBooleanValue) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kn0.g gVar6 = h0Var3._displayErrorBannerEvent;
                    Pair pair3 = new Pair(ViewKt.localize(h0Var3.applicationContext, "general_error.title.backend.text"), ViewKt.localize(h0Var3.applicationContext, "general_error.paragraph.backend.text"));
                    this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.j = h0Var3;
                    this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.l = SpillingKt.nullOutSpilledVariable(str);
                    this.r = i;
                    this.s = zBooleanValue;
                    this.t = 2;
                    if (gVar6.o(pair3, this) != coroutine_suspended) {
                        h0Var3.isPendingStatusUpdate = false;
                        h0Var3.q1(h0Var3.isPendingStatusUpdate);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        h0Var = h0.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.getLocalizedMessage();
                            if (th instanceof CustomError) {
                                customError = (CustomError) th;
                            } else {
                                customError = null;
                            }
                            if (customError instanceof SessionExpiredError) {
                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(z));
                                kn0.g gVar7 = h0Var._routeToLoginEvent;
                                Unit unit4 = Unit.INSTANCE;
                                this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = h0Var;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                this.r = 0;
                                this.t = 3;
                            } else {
                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(z));
                                kn0.g gVar8 = h0Var._routeToLoginEvent;
                                Unit unit5 = Unit.INSTANCE;
                                this.u = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.j = obj2;
                                this.k = h0Var;
                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                this.r = 0;
                                this.t = 3;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onClickQrCode$1", f = "MyExperienceDetailViewModel.kt", i = {0}, l = {430}, m = "invokeSuspend", n = {"transactionId"}, s = {"L$0"}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        int l;
        final /* synthetic */ boolean n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z, Continuation<? super i> continuation) {
            super(2, continuation);
            this.n = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new i(this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            Object objB;
            ln0.d0 d0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.l;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = h0.this.transactionId;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                if (this.n) {
                    h0.this._isShowTxnIdInPopup.setValue(Boxing.boxBoolean(!((Boolean) h0.this._isShowTxnIdInPopup.getValue()).booleanValue()));
                    ln0.d0 d0Var2 = h0.this._qrCodePopupDisplayModel;
                    il.y redemptionStatusUseCase = h0.this.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                    boolean zBooleanValue = ((Boolean) h0.this._isShowTxnIdInPopup.getValue()).booleanValue();
                    this.j = SpillingKt.nullOutSpilledVariable(str);
                    this.k = d0Var2;
                    this.l = 1;
                    objB = redemptionStatusUseCase.b(str, zBooleanValue, this);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    d0Var = d0Var2;
                } else {
                    h0.this._isShowTxnIdInRedemptionQrCode.setValue(Boxing.boxBoolean(!((Boolean) h0.this._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue()));
                    ln0.d0 d0Var3 = h0.this._redemptionStatusDisplayModel;
                    RedemptionStatusDisplayModel redemptionStatusDisplayModel = (RedemptionStatusDisplayModel) h0.this._redemptionStatusDisplayModel.getValue();
                    d0Var3.setValue(redemptionStatusDisplayModel != null ? RedemptionStatusDisplayModel.b(redemptionStatusDisplayModel, null, null, 0, null, false, null, ((Boolean) h0.this._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue(), null, null, 0, null, 1983, null) : null);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d0Var = (ln0.d0) this.k;
            ResultKt.throwOnFailure(obj);
            objB = obj;
            d0Var.setValue(objB);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onClickQrCodeClose$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._isShowPopup.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onClickQrCodeIcon$1", f = "MyExperienceDetailViewModel.kt", i = {0}, l = {462}, m = "invokeSuspend", n = {"transactionId"}, s = {"L$0"}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        int l;
        final /* synthetic */ boolean n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z, Continuation<? super k> continuation) {
            super(2, continuation);
            this.n = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new k(this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            ln0.d0 d0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.l;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = h0.this.transactionId;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                h0.this._isShowTxnIdInPopup.setValue(Boxing.boxBoolean(false));
                ln0.d0 d0Var2 = h0.this._qrCodePopupDisplayModel;
                il.y redemptionStatusUseCase = h0.this.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                boolean zBooleanValue = ((Boolean) h0.this._isShowTxnIdInPopup.getValue()).booleanValue();
                this.j = SpillingKt.nullOutSpilledVariable(str);
                this.k = d0Var2;
                this.l = 1;
                obj = redemptionStatusUseCase.b(str, zBooleanValue, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d0Var = d0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0Var = (ln0.d0) this.k;
                ResultKt.throwOnFailure(obj);
            }
            d0Var.setValue(obj);
            h0.this._isShowPopup.setValue(Boxing.boxBoolean(true));
            if (this.n) {
                MyExpItem myExpItem = (MyExpItem) h0.this._analyticTrackingItem.getValue();
                Integer numBoxInt = myExpItem != null ? Boxing.boxInt(el.a.b(myExpItem)) : null;
                if (numBoxInt != null && numBoxInt.intValue() == 20) {
                    h0.this.analyticsTracker.trackAction(null, "getReadytoEatConfirmQRCode");
                } else if (numBoxInt != null && numBoxInt.intValue() == 40) {
                    h0.this.analyticsTracker.trackAction(null, "enjoyYourMealQRCode");
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onClickViewReceipt$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {445}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Continuation<? super l> continuation) {
            super(2, continuation);
            this.l = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new l(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = h0.this._routeToOrderHistoryPageEvent;
                String str = this.l;
                this.j = 1;
                if (gVar.o(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            h0.this.analyticsTracker.trackAction(null, "showReceipt");
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onImageErrorState$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMyExperienceDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$onImageErrorState$1\n+ 2 singletonImageLoaders.android.kt\ncoil3/SingletonImageLoaders_androidKt\n*L\n1#1,956:1\n17#2:957\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$onImageErrorState$1\n*L\n745#1:957\n*E\n"})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ bb.e.c k;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ h0 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(bb.e.c cVar, String str, String str2, h0 h0Var, Continuation<? super m> continuation) {
            super(2, continuation);
            this.k = cVar;
            this.l = str;
            this.m = str2;
            this.n = h0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fb.a c(h0 h0Var) {
            fb.a.a aVar = new fb.a.a();
            File cacheDir = h0Var.applicationContext.getCacheDir();
            Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
            return fb.b.a(aVar, FilesKt.resolve(cacheDir, "image_cache")).c(104857600L).a();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.k, this.l, this.m, this.n, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String str;
            fb.a aVarA;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            bb.e.c cVar = this.k;
            boolean z = false;
            if (cVar instanceof bb.e.c.b) {
                ab.s.a aVarC = ab.d0.a(this.n.applicationContext).c();
                final h0 h0Var = this.n;
                ab.s.a aVarJ = aVarC.j(new Function0() { // from class: pl.j0
                    public final Object invoke() {
                        return h0.m.c(h0Var);
                    }
                });
                rb.c cVar2 = rb.c.ENABLED;
                ab.s sVarD = aVarJ.k(cVar2).m(cVar2).d();
                if (ya.m.b(this.m)) {
                    fb.a aVarA2 = sVarD.a();
                    if ((aVarA2 != null ? aVarA2.b(this.m) : null) != null) {
                        z = true;
                    }
                }
                if (Intrinsics.areEqual(this.l, "qr") || Intrinsics.areEqual(this.l, "qr_popup")) {
                    if (ya.m.b(this.m) && (aVarA = sVarD.a()) != null) {
                        Boxing.boxBoolean(aVarA.remove(this.m));
                    }
                    String str2 = this.l;
                    if (Intrinsics.areEqual(str2, "qr")) {
                        ln0.d0 d0Var = this.n._redemptionStatusDisplayModel;
                        RedemptionStatusDisplayModel redemptionStatusDisplayModel = (RedemptionStatusDisplayModel) this.n._redemptionStatusDisplayModel.getValue();
                        d0Var.setValue(redemptionStatusDisplayModel != null ? RedemptionStatusDisplayModel.b(redemptionStatusDisplayModel, null, null, 0, null, true, null, false, null, null, 0, null, 2031, null) : null);
                    } else if (Intrinsics.areEqual(str2, "qr_popup")) {
                        Pair pair = (Pair) this.n._qrCodePopupDisplayModel.getValue();
                        if (pair == null) {
                            return Unit.INSTANCE;
                        }
                        this.n._qrCodePopupDisplayModel.setValue(Pair.copy$default(pair, (Object) null, RedemptionStatusDisplayModel.b((RedemptionStatusDisplayModel) pair.getSecond(), null, null, 0, null, true, null, false, null, null, 0, null, 2031, null), 1, (Object) null));
                    }
                }
                this.n.crashHelper.recordHandledException(new Exception("Async image display error: onImageErrorState error for source=" + this.l + "; isCacheExist=" + z + "; url=" + this.m));
                Unit unit = Unit.INSTANCE;
            } else {
                if (cVar instanceof bb.e.c.d) {
                    String str3 = this.l;
                    str = str3 != null ? str3 : "any";
                    Boxing.boxInt(jr.e.a("onImageErrorState success for source=" + str + ", url=" + this.m, new Object[0]));
                } else if (cVar instanceof bb.e.c.a) {
                    String str4 = this.l;
                    str = str4 != null ? str4 : "any";
                    Boxing.boxInt(jr.e.a("onImageErrorState empty for source=" + str + ", url=" + this.m, new Object[0]));
                } else {
                    if (!(cVar instanceof bb.e.c.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str5 = this.l;
                    str = str5 != null ? str5 : "any";
                    Boxing.boxInt(jr.e.a("onImageErrorState Loading for source=" + str + ", url=" + this.m, new Object[0]));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$onLoginSuccess$1", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {307, 310, 317, 326}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceDetailViewModel$onLoginSuccess$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "it", "$i$a$-runCatching-MyExperienceDetailViewModel$onLoginSuccess$1$1", "$i$a$-let-MyExperienceDetailViewModel$onLoginSuccess$1$1$expDetail$2", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "expDetail", "$i$a$-runCatching-MyExperienceDetailViewModel$onLoginSuccess$1$1", "$this$launch", "it", "$i$a$-onFailure-MyExperienceDetailViewModel$onLoginSuccess$1$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMyExperienceDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailViewModel$onLoginSuccess$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,956:1\n1#2:957\n*E\n"})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        int m;
        int n;
        int o;
        private /* synthetic */ Object p;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = h0.this.new n(continuation);
            nVar.p = obj;
            return nVar;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00cc A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:12:0x0033, B:43:0x0108, B:17:0x0049, B:36:0x00c4, B:39:0x00cc, B:42:0x00f1, B:20:0x0058, B:27:0x0088, B:32:0x0096, B:23:0x0062), top: B:53:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:42:0x00f1 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:12:0x0033, B:43:0x0108, B:17:0x0049, B:36:0x00c4, B:39:0x00cc, B:42:0x00f1, B:20:0x0058, B:27:0x0088, B:32:0x0096, B:23:0x0062), top: B:53:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0121  */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0142, code lost:
        
            if (r2.o(r5, r14) == r1) goto L50;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            h0 h0Var;
            Throwable th;
            h0 h0Var2;
            kotlinx.coroutines.p0 p0Var;
            int i;
            kotlinx.coroutines.p0 p0Var2;
            h0 h0Var3;
            MyExpItem myExpItem;
            kn0.g gVar;
            Unit unit;
            kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) this.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.o;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0Var2 = h0.this;
                    Result.Companion companion = Result.Companion;
                    il.o myExperienceUseCase = h0Var2.fulfillmentUseCaseManager.getMyExperienceUseCase();
                    this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                    this.j = h0Var2;
                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                    this.m = 0;
                    this.o = 1;
                    if (myExperienceUseCase.m(this) != coroutine_suspended) {
                        p0Var = p0Var3;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    i = this.m;
                    p0Var = (kotlinx.coroutines.p0) this.k;
                    h0 h0Var4 = (h0) this.j;
                    ResultKt.throwOnFailure(obj);
                    h0Var2 = h0Var4;
                } else if (i2 == 2) {
                    i = this.m;
                    p0Var2 = (kotlinx.coroutines.p0) this.k;
                    h0Var3 = (h0) this.j;
                    ResultKt.throwOnFailure(obj);
                    myExpItem = (MyExpItem) obj;
                    if (myExpItem == null) {
                        gVar = h0Var3._routeToListingPageEvent;
                        unit = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.k = SpillingKt.nullOutSpilledVariable(myExpItem);
                        this.l = null;
                        this.m = i;
                        this.o = 3;
                        if (gVar.o(unit, this) == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    h0Var3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                    h0Var3._isLoggingIn.setValue(Boxing.boxBoolean(false));
                    h0.s1(h0Var3, false, 1, null);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    h0Var = h0.this;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                        kn0.g gVar2 = h0Var._routeToListingPageEvent;
                        Unit unit2 = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = obj2;
                        this.k = SpillingKt.nullOutSpilledVariable(th);
                        this.l = null;
                        this.m = 0;
                        this.o = 4;
                    }
                } else if (i2 == 3) {
                    ResultKt.throwOnFailure(obj);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    h0Var = h0.this;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                        kn0.g gVar3 = h0Var._routeToListingPageEvent;
                        Unit unit3 = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = obj2;
                        this.k = SpillingKt.nullOutSpilledVariable(th);
                        this.l = null;
                        this.m = 0;
                        this.o = 4;
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                String str = h0Var2.transactionId;
                if (!ya.m.b(str)) {
                    str = null;
                }
                if (str == null) {
                    p0Var2 = p0Var;
                    h0Var3 = h0Var2;
                    myExpItem = null;
                    if (myExpItem == null) {
                        gVar = h0Var3._routeToListingPageEvent;
                        unit = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.k = SpillingKt.nullOutSpilledVariable(myExpItem);
                        this.l = null;
                        this.m = i;
                        this.o = 3;
                        if (gVar.o(unit, this) == coroutine_suspended) {
                        }
                    } else {
                        h0Var3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                        h0Var3._isLoggingIn.setValue(Boxing.boxBoolean(false));
                        h0.s1(h0Var3, false, 1, null);
                    }
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    h0Var = h0.this;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                        kn0.g gVar4 = h0Var._routeToListingPageEvent;
                        Unit unit4 = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = obj2;
                        this.k = SpillingKt.nullOutSpilledVariable(th);
                        this.l = null;
                        this.m = 0;
                        this.o = 4;
                    }
                    return Unit.INSTANCE;
                }
                il.e myExperienceDetailUseCase = h0Var2.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                this.j = h0Var2;
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.l = SpillingKt.nullOutSpilledVariable(str);
                this.m = i;
                this.n = 0;
                this.o = 2;
                Object objA = myExperienceDetailUseCase.a(str, this);
                if (objA != coroutine_suspended) {
                    kotlinx.coroutines.p0 p0Var4 = p0Var;
                    h0Var3 = h0Var2;
                    obj = objA;
                    p0Var2 = p0Var4;
                    myExpItem = (MyExpItem) obj;
                    if (myExpItem == null) {
                        gVar = h0Var3._routeToListingPageEvent;
                        unit = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.k = SpillingKt.nullOutSpilledVariable(myExpItem);
                        this.l = null;
                        this.m = i;
                        this.o = 3;
                        if (gVar.o(unit, this) == coroutine_suspended) {
                        }
                    } else {
                        h0Var3._loadingState.setValue(LoadingState.Completed.INSTANCE);
                        h0Var3._isLoggingIn.setValue(Boxing.boxBoolean(false));
                        h0.s1(h0Var3, false, 1, null);
                    }
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                    h0Var = h0.this;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                        kn0.g gVar5 = h0Var._routeToListingPageEvent;
                        Unit unit5 = Unit.INSTANCE;
                        this.p = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = obj2;
                        this.k = SpillingKt.nullOutSpilledVariable(th);
                        this.l = null;
                        this.m = 0;
                        this.o = 4;
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {495, 499}, m = "pullTransaction", n = {"transactionId", "config", "myExpConfig", "transactionExist", "myExpConfigDelayTime", "myExpConfigMaxRetryTime", "totalTime", "i", "transactionId", "config", "myExpConfig", "transactionExist", "myExpConfigDelayTime", "myExpConfigMaxRetryTime", "totalTime", "i"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class o extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        int m;
        int n;
        int o;
        int p;
        int q;
        boolean r;
        /* synthetic */ Object s;
        int u;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return h0.this.k1(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$refresh$2", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18}, l = {542, 545, 546, 575, 619, 626, 632, 637, 643, 647, 649, 651, 659, 663, 668, 670, 676, 690, 697}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "item", "expItem", "previousItem", "expItemStatus", "$i$a$-runCatching-MyExperienceDetailViewModel$refresh$2$1", "$this$withContext", "it", "customError", "$i$a$-onFailure-MyExperienceDetailViewModel$refresh$2$2", "$this$withContext", "it", "customError", "$i$a$-onFailure-MyExperienceDetailViewModel$refresh$2$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$3", "L$4", "I$0", "L$0", "L$3", "L$4", "I$0"}, v = 1)
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        int q;
        int r;
        private /* synthetic */ Object s;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = h0.this.new p(continuation);
            pVar.s = obj;
            return pVar;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x03bb A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:102:0x0406  */
        /* JADX WARN: Code duplicated, block: B:103:0x0408  */
        /* JADX WARN: Code duplicated, block: B:106:0x041a A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0424  */
        /* JADX WARN: Code duplicated, block: B:109:0x0427 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:114:0x0438 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x0447  */
        /* JADX WARN: Code duplicated, block: B:118:0x044a  */
        /* JADX WARN: Code duplicated, block: B:121:0x0452 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:125:0x0469 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:126:0x046a A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:130:0x0486 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:131:0x0487 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:135:0x04a3 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:136:0x04a4 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:141:0x050d  */
        /* JADX WARN: Code duplicated, block: B:142:0x050f A[Catch: all -> 0x0464, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r16
  0x050f: PHI (r0v61 int) = (r0v58 int), (r0v62 int) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r5v15 java.lang.Object) = (r5v14 java.lang.Object), (r5v19 java.lang.Object) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r8v32 ln0.d0) = (r8v26 ln0.d0), (r8v35 ln0.d0) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r9v15 java.lang.Integer) = (r9v11 java.lang.Integer), (r9v17 java.lang.Integer) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r10v13 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v10 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v15 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r11v12 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v10 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v14 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r12v11 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r12v9 com.disney.hkdlfulfillment.data.model.MyExpItem), (r12v13 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r13v8 kotlinx.coroutines.p0) = (r13v6 kotlinx.coroutines.p0), (r13v10 kotlinx.coroutines.p0) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r14v3 pl.h0) = (r14v1 pl.h0), (r14v5 pl.h0) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x050f: PHI (r16v10 boolean) = (r16v8 boolean), (r16v11 boolean) binds: [B:140:0x050b, B:48:0x0228] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:144:0x055f  */
        /* JADX WARN: Code duplicated, block: B:145:0x0561 A[Catch: all -> 0x0464, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r16
  0x0561: PHI (r0v63 int) = (r0v61 int), (r0v64 int) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r5v20 java.lang.Object) = (r5v18 java.lang.Object), (r5v24 java.lang.Object) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r8v36 ln0.d0) = (r8v33 ln0.d0), (r8v39 ln0.d0) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r9v18 java.lang.Integer) = (r9v15 java.lang.Integer), (r9v20 java.lang.Integer) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r10v16 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v13 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v18 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r11v15 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v12 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v17 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r12v14 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r12v11 com.disney.hkdlfulfillment.data.model.MyExpItem), (r12v16 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r13v11 kotlinx.coroutines.p0) = (r13v8 kotlinx.coroutines.p0), (r13v13 kotlinx.coroutines.p0) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r14v6 pl.h0) = (r14v3 pl.h0), (r14v8 pl.h0) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE]
  0x0561: PHI (r16v12 boolean) = (r16v10 boolean), (r16v13 boolean) binds: [B:143:0x055d, B:45:0x0201] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:147:0x05a3  */
        /* JADX WARN: Code duplicated, block: B:148:0x05a5 A[Catch: all -> 0x0464, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r16
  0x05a5: PHI (r0v65 int) = (r0v63 int), (r0v66 int) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r5v25 java.lang.Object) = (r5v23 java.lang.Object), (r5v29 java.lang.Object) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r8v40 ln0.d0) = (r8v37 ln0.d0), (r8v43 ln0.d0) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r9v21 java.lang.Integer) = (r9v18 java.lang.Integer), (r9v23 java.lang.Integer) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r10v19 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v16 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v21 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r11v18 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v15 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v20 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r12v17 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r12v14 com.disney.hkdlfulfillment.data.model.MyExpItem), (r12v19 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r13v14 kotlinx.coroutines.p0) = (r13v11 kotlinx.coroutines.p0), (r13v16 kotlinx.coroutines.p0) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r14v9 pl.h0) = (r14v6 pl.h0), (r14v11 pl.h0) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE]
  0x05a5: PHI (r16v14 boolean) = (r16v12 boolean), (r16v15 boolean) binds: [B:146:0x05a1, B:42:0x01da] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:150:0x05e4  */
        /* JADX WARN: Code duplicated, block: B:151:0x05e6 A[Catch: all -> 0x0464, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r16
  0x05e6: PHI (r0v67 int) = (r0v65 int), (r0v68 int) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r5v30 java.lang.Object) = (r5v28 java.lang.Object), (r5v34 java.lang.Object) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r8v44 ln0.d0) = (r8v41 ln0.d0), (r8v47 ln0.d0) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r9v24 java.lang.Integer) = (r9v21 java.lang.Integer), (r9v26 java.lang.Integer) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r10v22 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v19 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v24 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r11v21 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v18 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v23 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r12v20 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r12v17 com.disney.hkdlfulfillment.data.model.MyExpItem), (r12v22 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r13v17 kotlinx.coroutines.p0) = (r13v14 kotlinx.coroutines.p0), (r13v19 kotlinx.coroutines.p0) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r14v12 pl.h0) = (r14v9 pl.h0), (r14v14 pl.h0) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE]
  0x05e6: PHI (r16v16 boolean) = (r16v14 boolean), (r16v17 boolean) binds: [B:149:0x05e2, B:39:0x01b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:153:0x0629  */
        /* JADX WARN: Code duplicated, block: B:154:0x062b A[Catch: all -> 0x0464, PHI: r0 r5 r8 r9 r10 r11 r12 r13 r14 r16
  0x062b: PHI (r0v69 int) = (r0v67 int), (r0v70 int) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r5v35 java.lang.Object) = (r5v33 java.lang.Object), (r5v37 java.lang.Object) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r8v48 ln0.d0) = (r8v45 ln0.d0), (r8v56 ln0.d0) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r9v27 java.lang.Integer) = (r9v24 java.lang.Integer), (r9v30 java.lang.Integer) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r10v25 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v22 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v28 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r11v24 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v21 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v27 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r12v23 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r12v20 com.disney.hkdlfulfillment.data.model.MyExpItem), (r12v26 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r13v20 kotlinx.coroutines.p0) = (r13v17 kotlinx.coroutines.p0), (r13v23 kotlinx.coroutines.p0) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r14v15 pl.h0) = (r14v12 pl.h0), (r14v17 pl.h0) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x062b: PHI (r16v18 boolean) = (r16v16 boolean), (r16v19 boolean) binds: [B:152:0x0627, B:36:0x018c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:156:0x066c  */
        /* JADX WARN: Code duplicated, block: B:157:0x066e  */
        /* JADX WARN: Code duplicated, block: B:160:0x06ab  */
        /* JADX WARN: Code duplicated, block: B:161:0x06ad A[Catch: all -> 0x0464, PHI: r0 r4 r5 r8 r9 r10 r11 r12 r13 r16
  0x06ad: PHI (r0v73 int) = (r0v71 int), (r0v74 int) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r4v17 ln0.d0) = (r4v13 ln0.d0), (r4v20 ln0.d0) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r5v47 java.lang.Object) = (r5v45 java.lang.Object), (r5v51 java.lang.Object) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r8v60 java.lang.Integer) = (r8v57 java.lang.Integer), (r8v62 java.lang.Integer) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r9v34 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r9v31 com.disney.hkdlfulfillment.data.model.MyExpItem), (r9v36 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r10v32 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v29 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v34 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r11v31 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v28 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v33 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r12v30 kotlinx.coroutines.p0) = (r12v27 kotlinx.coroutines.p0), (r12v32 kotlinx.coroutines.p0) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r13v27 pl.h0) = (r13v24 pl.h0), (r13v29 pl.h0) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x06ad: PHI (r16v22 boolean) = (r16v20 boolean), (r16v23 boolean) binds: [B:159:0x06a9, B:30:0x013d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:163:0x06f8  */
        /* JADX WARN: Code duplicated, block: B:164:0x06fa A[Catch: all -> 0x0464, PHI: r0 r4 r5 r8 r9 r10 r11 r12 r13 r16
  0x06fa: PHI (r0v75 int) = (r0v73 int), (r0v76 int) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r4v21 ln0.d0) = (r4v18 ln0.d0), (r4v24 ln0.d0) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r5v52 java.lang.Object) = (r5v50 java.lang.Object), (r5v56 java.lang.Object) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r8v63 java.lang.Integer) = (r8v60 java.lang.Integer), (r8v65 java.lang.Integer) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r9v37 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r9v34 com.disney.hkdlfulfillment.data.model.MyExpItem), (r9v39 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r10v35 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v32 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v37 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r11v34 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v31 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v36 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r12v33 kotlinx.coroutines.p0) = (r12v30 kotlinx.coroutines.p0), (r12v35 kotlinx.coroutines.p0) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r13v30 pl.h0) = (r13v27 pl.h0), (r13v32 pl.h0) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x06fa: PHI (r16v24 boolean) = (r16v22 boolean), (r16v25 boolean) binds: [B:162:0x06f6, B:27:0x0116] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:166:0x0741  */
        /* JADX WARN: Code duplicated, block: B:167:0x0743 A[Catch: all -> 0x0464, PHI: r0 r4 r5 r8 r9 r10 r11 r12 r13 r16
  0x0743: PHI (r0v77 int) = (r0v75 int), (r0v78 int) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r4v25 ln0.d0) = (r4v22 ln0.d0), (r4v28 ln0.d0) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r5v57 java.lang.Object) = (r5v55 java.lang.Object), (r5v61 java.lang.Object) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r8v66 java.lang.Integer) = (r8v63 java.lang.Integer), (r8v68 java.lang.Integer) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r9v40 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r9v37 com.disney.hkdlfulfillment.data.model.MyExpItem), (r9v42 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r10v38 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v35 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v40 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r11v37 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v34 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v39 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r12v36 kotlinx.coroutines.p0) = (r12v33 kotlinx.coroutines.p0), (r12v38 kotlinx.coroutines.p0) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r13v33 pl.h0) = (r13v30 pl.h0), (r13v35 pl.h0) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x0743: PHI (r16v26 boolean) = (r16v24 boolean), (r16v27 boolean) binds: [B:165:0x073f, B:24:0x00ef] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:169:0x078a  */
        /* JADX WARN: Code duplicated, block: B:170:0x078c A[Catch: all -> 0x0464, PHI: r0 r4 r5 r8 r9 r10 r11 r12 r13 r16
  0x078c: PHI (r0v79 int) = (r0v77 int), (r0v80 int) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r4v29 ln0.d0) = (r4v26 ln0.d0), (r4v38 ln0.d0) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r5v62 java.lang.Object) = (r5v60 java.lang.Object), (r5v65 java.lang.Object) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r8v69 java.lang.Integer) = (r8v66 java.lang.Integer), (r8v72 java.lang.Integer) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r9v43 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r9v40 com.disney.hkdlfulfillment.data.model.MyExpItem), (r9v46 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r10v41 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r10v38 com.disney.hkdlfulfillment.data.model.MyExpItem), (r10v44 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r11v40 com.disney.hkdlfulfillment.data.model.MyExpItem) = (r11v37 com.disney.hkdlfulfillment.data.model.MyExpItem), (r11v43 com.disney.hkdlfulfillment.data.model.MyExpItem) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r12v39 kotlinx.coroutines.p0) = (r12v36 kotlinx.coroutines.p0), (r12v42 kotlinx.coroutines.p0) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r13v36 pl.h0) = (r13v33 pl.h0), (r13v38 pl.h0) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x078c: PHI (r16v28 boolean) = (r16v26 boolean), (r16v29 boolean) binds: [B:168:0x0788, B:21:0x00c8] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:172:0x0795 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:174:0x07d4  */
        /* JADX WARN: Code duplicated, block: B:175:0x07d6  */
        /* JADX WARN: Code duplicated, block: B:177:0x07e0 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:179:0x081b  */
        /* JADX WARN: Code duplicated, block: B:182:0x0862  */
        /* JADX WARN: Code duplicated, block: B:183:0x0864 A[Catch: all -> 0x0464, PHI: r0 r16
  0x0864: PHI (r0v88 pl.h0) = (r0v83 pl.h0), (r0v102 pl.h0) binds: [B:181:0x0860, B:10:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0864: PHI (r16v33 boolean) = (r16v30 boolean), (r16v34 boolean) binds: [B:181:0x0860, B:10:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:185:0x0875  */
        /* JADX WARN: Code duplicated, block: B:186:0x0876 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:183:0x0864, B:188:0x0884, B:186:0x0876, B:187:0x0883, B:180:0x081d, B:170:0x078c, B:172:0x0795, B:177:0x07e0, B:167:0x0743, B:164:0x06fa, B:161:0x06ad, B:158:0x0674, B:154:0x062b, B:151:0x05e6, B:148:0x05a5, B:145:0x0561, B:142:0x050f, B:139:0x04bd, B:136:0x04a4, B:138:0x04ac, B:131:0x0487, B:133:0x048f, B:126:0x046a, B:128:0x0472, B:119:0x044c, B:121:0x0452), top: B:234:0x044c }] */
        /* JADX WARN: Code duplicated, block: B:193:0x089d  */
        /* JADX WARN: Code duplicated, block: B:195:0x08a8  */
        /* JADX WARN: Code duplicated, block: B:196:0x08ac  */
        /* JADX WARN: Code duplicated, block: B:198:0x08af  */
        /* JADX WARN: Code duplicated, block: B:200:0x08b6  */
        /* JADX WARN: Code duplicated, block: B:201:0x08ba  */
        /* JADX WARN: Code duplicated, block: B:204:0x08bf  */
        /* JADX WARN: Code duplicated, block: B:207:0x08ff  */
        /* JADX WARN: Code duplicated, block: B:210:0x0906  */
        /* JADX WARN: Code duplicated, block: B:212:0x090a  */
        /* JADX WARN: Code duplicated, block: B:228:0x09af  */
        /* JADX WARN: Code duplicated, block: B:87:0x0352  */
        /* JADX WARN: Code duplicated, block: B:88:0x0354 A[Catch: all -> 0x0063, PHI: r0 r8 r9
  0x0354: PHI (r0v47 int) = (r0v45 int), (r0v48 int) binds: [B:86:0x0350, B:56:0x0261] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r8v15 kotlinx.coroutines.p0) = (r8v12 kotlinx.coroutines.p0), (r8v17 kotlinx.coroutines.p0) binds: [B:86:0x0350, B:56:0x0261] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r9v4 pl.h0) = (r9v1 pl.h0), (r9v6 pl.h0) binds: [B:86:0x0350, B:56:0x0261] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x0379  */
        /* JADX WARN: Code duplicated, block: B:91:0x037b A[Catch: all -> 0x0063, PHI: r0 r8 r9 r10
  0x037b: PHI (r0v49 int) = (r0v47 int), (r0v57 int) binds: [B:89:0x0377, B:54:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x037b: PHI (r8v18 kotlinx.coroutines.p0) = (r8v15 kotlinx.coroutines.p0), (r8v21 kotlinx.coroutines.p0) binds: [B:89:0x0377, B:54:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x037b: PHI (r9v7 pl.h0) = (r9v4 pl.h0), (r9v9 pl.h0) binds: [B:89:0x0377, B:54:0x0253] A[DONT_GENERATE, DONT_INLINE]
  0x037b: PHI (r10v6 java.lang.Object) = (r10v5 java.lang.Object), (r10v8 java.lang.Object) binds: [B:89:0x0377, B:54:0x0253] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x037f A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x039c A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x03aa A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:9:0x005c, B:14:0x0082, B:17:0x00a0, B:20:0x00c5, B:23:0x00ec, B:26:0x0113, B:29:0x013a, B:32:0x0161, B:35:0x0189, B:38:0x01b0, B:41:0x01d7, B:44:0x01fe, B:47:0x0225, B:50:0x023c, B:104:0x040b, B:106:0x041a, B:110:0x0429, B:114:0x0438, B:53:0x0250, B:91:0x037b, B:93:0x037f, B:95:0x039c, B:96:0x03a1, B:98:0x03aa, B:99:0x03af, B:100:0x03bb, B:56:0x0261, B:88:0x0354, B:59:0x0270, B:85:0x0331, B:62:0x027a, B:64:0x028c, B:67:0x02a0, B:69:0x02bb, B:70:0x02c4, B:72:0x02ca, B:74:0x02e7, B:75:0x02ec, B:77:0x02f5, B:78:0x02fa, B:79:0x0305, B:81:0x0311), top: B:233:0x0012 }] */
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object obj2;
            h0 h0Var;
            Throwable th;
            CancellationException cancellationException;
            CustomError customError;
            kn0.g gVar;
            Unit unit;
            Object obj3;
            Object obj4;
            h0 h0Var2;
            kn0.g gVar2;
            Unit unit2;
            Object obj5;
            h0 h0Var3;
            h0 h0Var4;
            kotlinx.coroutines.p0 p0Var;
            int i;
            il.o myExperienceUseCase;
            Object objA;
            MyExpItem myExpItem;
            Object objA2;
            kotlinx.coroutines.p0 p0Var2;
            h0 h0Var5;
            MyExpItem myExpItem2;
            kotlinx.coroutines.f2 f2Var;
            kotlinx.coroutines.f2 f2Var2;
            MyExpItem myExpItem3;
            MyExpItem myExpItem4;
            Integer numBoxInt;
            ln0.d0 d0Var;
            Object objC;
            ln0.d0 d0Var2;
            Object objB;
            ln0.d0 d0Var3;
            Object objA3;
            ln0.d0 d0Var4;
            Object objC2;
            ln0.d0 d0Var5;
            Object objA4;
            ln0.d0 d0Var6;
            Object objA5;
            Integer num;
            MyExpItem myExpItem5;
            MyExpItem myExpItem6;
            MyExpItem myExpItem7;
            kotlinx.coroutines.p0 p0Var3;
            h0 h0Var6;
            ln0.d0 d0Var7;
            Object objM0;
            ln0.d0 d0Var8;
            Object objD1;
            ln0.d0 d0Var9;
            Object objA6;
            ln0.d0 d0Var10;
            Object objB2;
            kn0.g gVar3;
            Unit unit3;
            Integer num2;
            MyExpItem myExpItem8;
            MyExpItem myExpItem9;
            MyExpItem myExpItem10;
            kotlinx.coroutines.p0 p0Var4;
            h0 h0Var7;
            kn0.g gVar4;
            Unit unit4;
            h0 h0Var8;
            kotlinx.coroutines.p0 p0Var5 = (kotlinx.coroutines.p0) this.s;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.r) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        h0Var4 = h0.this;
                        Result.Companion companion = Result.Companion;
                        if (!((Boolean) h0Var4._isCallingApi.getValue()).booleanValue() && !((Boolean) h0Var4._isLoggingIn.getValue()).booleanValue()) {
                            h0Var4._isCallingApi.setValue(Boxing.boxBoolean(true));
                            if (((Boolean) h0Var4._isFirstTimeCallApi.getValue()).booleanValue()) {
                                h0Var4._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                            }
                            if (h0Var4.transactionId == null) {
                                h0Var4._emptyViewState.setValue(EmptyStatus.SystemError);
                                h0Var4.crashHelper.recordHandledException(new Exception("transaction id is null"));
                                kotlinx.coroutines.f2 f2Var3 = h0Var4.pollingMyExperienceJob;
                                if (f2Var3 != null) {
                                    kotlinx.coroutines.f2.a.b(f2Var3, (CancellationException) null, 1, (Object) null);
                                    Unit unit5 = Unit.INSTANCE;
                                }
                                h0Var4.pollingMyExperienceJob = null;
                                kotlinx.coroutines.f2 f2Var4 = h0Var4.waitTimePollingJob;
                                if (f2Var4 != null) {
                                    kotlinx.coroutines.f2.a.b(f2Var4, (CancellationException) null, 1, (Object) null);
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                h0Var4.waitTimePollingJob = null;
                                h0Var4.q1(h0Var4.isPendingStatusUpdate);
                            } else {
                                if (Intrinsics.areEqual(h0Var4.entryPoint, "payment-success")) {
                                    String str = h0Var4.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var4;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.q = 0;
                                    this.r = 1;
                                    if (h0Var4.k1(str, this) == coroutine_suspended) {
                                    }
                                }
                                p0Var = p0Var5;
                                i = 0;
                                myExperienceUseCase = h0Var4.fulfillmentUseCaseManager.getMyExperienceUseCase();
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var4;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.q = i;
                                this.r = 2;
                                if (myExperienceUseCase.m(this) == coroutine_suspended) {
                                    il.e myExperienceDetailUseCase = h0Var4.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                    String str2 = h0Var4.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var4;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                                    this.q = i;
                                    this.r = 3;
                                    objA = myExperienceDetailUseCase.a(str2, this);
                                    if (objA != coroutine_suspended) {
                                        myExpItem = (MyExpItem) objA;
                                        if (myExpItem == null) {
                                            h0Var4._emptyViewState.setValue(EmptyStatus.SystemError);
                                            h0Var4.crashHelper.recordHandledException(new Exception("my experience detail item is null"));
                                            f2Var = h0Var4.pollingMyExperienceJob;
                                            if (f2Var != null) {
                                                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                                                Unit unit7 = Unit.INSTANCE;
                                            }
                                            h0Var4.pollingMyExperienceJob = null;
                                            f2Var2 = h0Var4.waitTimePollingJob;
                                            if (f2Var2 != null) {
                                                kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                                                Unit unit8 = Unit.INSTANCE;
                                            }
                                            h0Var4.waitTimePollingJob = null;
                                            h0Var4.q1(h0Var4.isPendingStatusUpdate);
                                        } else {
                                            h0Var4.commonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
                                            h0Var4._toolbarTitle.setValue(h0Var4.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.detail_nav_bar.text"));
                                            il.y redemptionStatusUseCase = h0Var4.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                            String str3 = h0Var4.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var4;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                                            this.l = myExpItem;
                                            this.q = i;
                                            this.r = 4;
                                            objA2 = redemptionStatusUseCase.a(str3, this);
                                            if (objA2 == coroutine_suspended) {
                                                p0Var2 = p0Var;
                                                h0Var5 = h0Var4;
                                                myExpItem2 = myExpItem;
                                                myExpItem3 = (MyExpItem) objA2;
                                                myExpItem4 = (MyExpItem) h0Var5._analyticTrackingItem.getValue();
                                                if (myExpItem3 != null) {
                                                    numBoxInt = Boxing.boxInt(el.a.b(myExpItem3));
                                                } else {
                                                    numBoxInt = null;
                                                }
                                                if (myExpItem4 == null && (myExpItem3 == null || el.a.b(myExpItem4) == el.a.b(myExpItem3))) {
                                                    z = false;
                                                } else {
                                                    al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                                    if (numBoxInt == null) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                        try {
                                                            if (numBoxInt.intValue() == 10) {
                                                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            Result.Companion companion2 = Result.Companion;
                                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                        }
                                                    }
                                                    if (numBoxInt == null && numBoxInt.intValue() == 20) {
                                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                                    } else if (numBoxInt == null && numBoxInt.intValue() == 30) {
                                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                                    } else if (numBoxInt == null && numBoxInt.intValue() == 40) {
                                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                                    }
                                                }
                                                h0Var5._analyticTrackingItem.setValue(myExpItem3);
                                                d0Var = h0Var5._redemptionStatusDisplayModel;
                                                il.y redemptionStatusUseCase2 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                                boolean zBooleanValue = ((Boolean) h0Var5._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue();
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var5;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                this.l = myExpItem2;
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                this.p = d0Var;
                                                this.q = i;
                                                this.r = 5;
                                                objC = redemptionStatusUseCase2.c(zBooleanValue, myExpItem3, this);
                                                if (objC != coroutine_suspended) {
                                                    d0Var.setValue(objC);
                                                    d0Var2 = h0Var5._qrCodePopupDisplayModel;
                                                    il.y redemptionStatusUseCase3 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                                    String str4 = h0Var5.transactionId;
                                                    boolean zBooleanValue2 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var5;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                    this.l = myExpItem2;
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                    this.p = d0Var2;
                                                    this.q = i;
                                                    this.r = 6;
                                                    objB = redemptionStatusUseCase3.b(str4, zBooleanValue2, this);
                                                    if (objB == coroutine_suspended) {
                                                        d0Var2.setValue(objB);
                                                        d0Var3 = h0Var5._alertMessageFlow;
                                                        il.c myExpAlertMessageUseCase = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                                                        String str5 = h0Var5.transactionId;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var5;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                        this.l = myExpItem2;
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                        this.p = d0Var3;
                                                        this.q = i;
                                                        this.r = 7;
                                                        objA3 = myExpAlertMessageUseCase.a(str5, this);
                                                        if (objA3 != coroutine_suspended) {
                                                            d0Var3.setValue(objA3);
                                                            d0Var4 = h0Var5._pickUpStatusFlow;
                                                            il.e myExperienceDetailUseCase2 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var5;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                            this.l = myExpItem2;
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                            this.p = d0Var4;
                                                            this.q = i;
                                                            this.r = 8;
                                                            objC2 = myExperienceDetailUseCase2.c(myExpItem2, this);
                                                            if (objC2 == coroutine_suspended) {
                                                                d0Var4.setValue(objC2);
                                                                d0Var5 = h0Var5._noteSectionDisplayModel;
                                                                il.i myExperienceNoteSectionUseCase = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                                                String str6 = h0Var5.transactionId;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var5;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                                this.l = myExpItem2;
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                                this.p = d0Var5;
                                                                this.q = i;
                                                                this.r = 9;
                                                                objA4 = myExperienceNoteSectionUseCase.a(str6, this);
                                                                if (objA4 != coroutine_suspended) {
                                                                    d0Var5.setValue(objA4);
                                                                    d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                                                    il.u prepareFoodSectionUseCase = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                                                    String str7 = h0Var5.transactionId;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var5;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                                    this.l = myExpItem2;
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                                    this.p = d0Var6;
                                                                    this.q = i;
                                                                    this.r = 10;
                                                                    objA5 = prepareFoodSectionUseCase.a(str7, this);
                                                                    if (objA5 == coroutine_suspended) {
                                                                        num = numBoxInt;
                                                                        myExpItem5 = myExpItem4;
                                                                        myExpItem6 = myExpItem3;
                                                                        myExpItem7 = myExpItem2;
                                                                        p0Var3 = p0Var2;
                                                                        h0Var6 = h0Var5;
                                                                        d0Var6.setValue(objA5);
                                                                        d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var6;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                        this.l = myExpItem7;
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                        this.p = d0Var7;
                                                                        this.q = i;
                                                                        this.r = 11;
                                                                        objM0 = h0Var6.M0(myExpItem7, this);
                                                                        if (objM0 != coroutine_suspended) {
                                                                            d0Var7.setValue(objM0);
                                                                            d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                                            il.e myExperienceDetailUseCase3 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                                            il.a0 translationUseCase = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = h0Var6;
                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                            this.p = d0Var8;
                                                                            this.q = i;
                                                                            this.r = 12;
                                                                            objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase3, translationUseCase, this);
                                                                            if (objD1 == coroutine_suspended) {
                                                                                d0Var8.setValue(objD1);
                                                                                d0Var9 = h0Var6._serveMethodDisplayModel;
                                                                                il.k myExperienceServeMethodUseCase = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                                                String str8 = h0Var6.transactionId;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = h0Var6;
                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                this.p = d0Var9;
                                                                                this.q = i;
                                                                                this.r = 13;
                                                                                objA6 = myExperienceServeMethodUseCase.a(str8, this);
                                                                                if (objA6 != coroutine_suspended) {
                                                                                    d0Var9.setValue(objA6);
                                                                                    d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                                                    il.g myExperienceMyOrderSectionUseCase = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                                                    String str9 = h0Var6.transactionId;
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = h0Var6;
                                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                    this.p = d0Var10;
                                                                                    this.q = i;
                                                                                    this.r = 14;
                                                                                    objB2 = myExperienceMyOrderSectionUseCase.b(str9, this);
                                                                                    if (objB2 == coroutine_suspended) {
                                                                                        d0Var10.setValue(objB2);
                                                                                        if (h0Var6.isNotificationPermissionDialogPop) {
                                                                                            gVar3 = h0Var6._checkPermissionEvent;
                                                                                            unit3 = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = h0Var6;
                                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                            this.p = null;
                                                                                            this.q = i;
                                                                                            this.r = 16;
                                                                                            if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                                                num2 = num;
                                                                                                myExpItem8 = myExpItem5;
                                                                                                myExpItem9 = myExpItem6;
                                                                                                myExpItem10 = myExpItem7;
                                                                                                p0Var4 = p0Var3;
                                                                                                h0Var7 = h0Var6;
                                                                                                Integer num3 = num2;
                                                                                                int i2 = i;
                                                                                                h0Var8 = h0Var7;
                                                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = h0Var8;
                                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                                this.o = SpillingKt.nullOutSpilledVariable(num3);
                                                                                                this.q = i2;
                                                                                                this.r = 17;
                                                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                                    }
                                                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                                    h0Var = h0.this;
                                                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                                                    if (th != null) {
                                                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                                        if (th instanceof CancellationException) {
                                                                                                            cancellationException = (CancellationException) th;
                                                                                                        } else {
                                                                                                            cancellationException = null;
                                                                                                        }
                                                                                                        if (cancellationException == null) {
                                                                                                            th.getLocalizedMessage();
                                                                                                            if (th instanceof CustomError) {
                                                                                                                customError = (CustomError) th;
                                                                                                            } else {
                                                                                                                customError = null;
                                                                                                            }
                                                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                                                unit2 = Unit.INSTANCE;
                                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                                this.j = obj2;
                                                                                                                this.k = h0Var;
                                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                                this.n = null;
                                                                                                                this.o = null;
                                                                                                                this.p = null;
                                                                                                                this.q = z ? 1 : 0;
                                                                                                                this.r = 18;
                                                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                                    obj5 = obj2;
                                                                                                                    h0Var3 = h0Var;
                                                                                                                    h0Var = h0Var3;
                                                                                                                    obj2 = obj5;
                                                                                                                    obj3 = null;
                                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (customError instanceof SessionExpiredError) {
                                                                                                                }
                                                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                                                unit = Unit.INSTANCE;
                                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                                this.j = obj2;
                                                                                                                this.k = h0Var;
                                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                                obj3 = null;
                                                                                                                this.n = null;
                                                                                                                this.o = null;
                                                                                                                this.p = null;
                                                                                                                this.q = 0;
                                                                                                                this.r = 19;
                                                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                                    obj4 = obj2;
                                                                                                                    h0Var2 = h0Var;
                                                                                                                    h0Var = h0Var2;
                                                                                                                    obj2 = obj4;
                                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    return Result.box-impl(obj2);
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            h0Var6.isNotificationPermissionDialogPop = true;
                                                                                            gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                                            unit4 = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = h0Var6;
                                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                            this.p = null;
                                                                                            this.q = i;
                                                                                            this.r = 15;
                                                                                            if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                                                num2 = num;
                                                                                                myExpItem8 = myExpItem5;
                                                                                                myExpItem9 = myExpItem6;
                                                                                                myExpItem10 = myExpItem7;
                                                                                                p0Var4 = p0Var3;
                                                                                                h0Var7 = h0Var6;
                                                                                                Integer num4 = num2;
                                                                                                int i3 = i;
                                                                                                h0Var8 = h0Var7;
                                                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = h0Var8;
                                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                                this.o = SpillingKt.nullOutSpilledVariable(num4);
                                                                                                this.q = i3;
                                                                                                this.r = 17;
                                                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                                    }
                                                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                                    h0Var = h0.this;
                                                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                                                    if (th != null) {
                                                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                                        if (th instanceof CancellationException) {
                                                                                                            cancellationException = (CancellationException) th;
                                                                                                        } else {
                                                                                                            cancellationException = null;
                                                                                                        }
                                                                                                        if (cancellationException == null) {
                                                                                                            th.getLocalizedMessage();
                                                                                                            if (th instanceof CustomError) {
                                                                                                                customError = (CustomError) th;
                                                                                                            } else {
                                                                                                                customError = null;
                                                                                                            }
                                                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                                                unit2 = Unit.INSTANCE;
                                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                                this.j = obj2;
                                                                                                                this.k = h0Var;
                                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                                this.n = null;
                                                                                                                this.o = null;
                                                                                                                this.p = null;
                                                                                                                this.q = z ? 1 : 0;
                                                                                                                this.r = 18;
                                                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                                    obj5 = obj2;
                                                                                                                    h0Var3 = h0Var;
                                                                                                                    h0Var = h0Var3;
                                                                                                                    obj2 = obj5;
                                                                                                                    obj3 = null;
                                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                                }
                                                                                                            } else if (!(customError instanceof SessionExpiredError) || (customError instanceof ForbiddenError)) {
                                                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                                                unit = Unit.INSTANCE;
                                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                                this.j = obj2;
                                                                                                                this.k = h0Var;
                                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                                obj3 = null;
                                                                                                                this.n = null;
                                                                                                                this.o = null;
                                                                                                                this.p = null;
                                                                                                                this.q = 0;
                                                                                                                this.r = 19;
                                                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                                    obj4 = obj2;
                                                                                                                    h0Var2 = h0Var;
                                                                                                                    h0Var = h0Var2;
                                                                                                                    obj2 = obj4;
                                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (customError instanceof NotFoundError) {
                                                                                                                    h0Var._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                                                                                                                    h0Var._emptyViewState.setValue(EmptyStatus.FoodOrderListEmpty);
                                                                                                                } else if (((Boolean) h0Var._isFirstTimeCallApi.getValue()).booleanValue()) {
                                                                                                                    h0Var._emptyViewState.setValue(EmptyStatus.SystemError);
                                                                                                                    h0Var.crashHelper.recordHandledException(new Exception("Unexpected error :" + (customError != null ? customError.getLocalizedMessage() : null)));
                                                                                                                }
                                                                                                                obj3 = null;
                                                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    return Result.box-impl(obj2);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        z = false;
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        h0Var = h0.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            h0Var.q1(h0Var.isPendingStatusUpdate);
                            if (th instanceof CancellationException) {
                                cancellationException = (CancellationException) th;
                            } else {
                                cancellationException = null;
                            }
                            if (cancellationException == null) {
                                th.getLocalizedMessage();
                                if (th instanceof CustomError) {
                                    customError = (CustomError) th;
                                } else {
                                    customError = null;
                                }
                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    gVar2 = h0Var._routeToLoginEvent;
                                    unit2 = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = obj2;
                                    this.k = h0Var;
                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                    this.n = null;
                                    this.o = null;
                                    this.p = null;
                                    this.q = z ? 1 : 0;
                                    this.r = 18;
                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                        obj5 = obj2;
                                        h0Var3 = h0Var;
                                        h0Var = h0Var3;
                                        obj2 = obj5;
                                        obj3 = null;
                                        h0Var._analyticTrackingItem.setValue(obj3);
                                    }
                                } else {
                                    if (customError instanceof SessionExpiredError) {
                                    }
                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    gVar = h0Var._routeToLoginEvent;
                                    unit = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = obj2;
                                    this.k = h0Var;
                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                    obj3 = null;
                                    this.n = null;
                                    this.o = null;
                                    this.p = null;
                                    this.q = 0;
                                    this.r = 19;
                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                        obj4 = obj2;
                                        h0Var2 = h0Var;
                                        h0Var = h0Var2;
                                        obj2 = obj4;
                                        h0Var._analyticTrackingItem.setValue(obj3);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        }
                        return Result.box-impl(obj2);
                    case 1:
                        i = this.q;
                        p0Var = (kotlinx.coroutines.p0) this.k;
                        h0Var4 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        myExperienceUseCase = h0Var4.fulfillmentUseCaseManager.getMyExperienceUseCase();
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var4;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.q = i;
                        this.r = 2;
                        if (myExperienceUseCase.m(this) == coroutine_suspended) {
                            il.e myExperienceDetailUseCase4 = h0Var4.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                            String str10 = h0Var4.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var4;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.q = i;
                            this.r = 3;
                            objA = myExperienceDetailUseCase4.a(str10, this);
                            if (objA != coroutine_suspended) {
                                myExpItem = (MyExpItem) objA;
                                if (myExpItem == null) {
                                    h0Var4._emptyViewState.setValue(EmptyStatus.SystemError);
                                    h0Var4.crashHelper.recordHandledException(new Exception("my experience detail item is null"));
                                    f2Var = h0Var4.pollingMyExperienceJob;
                                    if (f2Var != null) {
                                        kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                                        Unit unit9 = Unit.INSTANCE;
                                    }
                                    h0Var4.pollingMyExperienceJob = null;
                                    f2Var2 = h0Var4.waitTimePollingJob;
                                    if (f2Var2 != null) {
                                        kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                                        Unit unit10 = Unit.INSTANCE;
                                    }
                                    h0Var4.waitTimePollingJob = null;
                                    h0Var4.q1(h0Var4.isPendingStatusUpdate);
                                    z = false;
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    h0Var = h0.this;
                                    th = Result.exceptionOrNull-impl(obj2);
                                    if (th != null) {
                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                        if (th instanceof CancellationException) {
                                            cancellationException = (CancellationException) th;
                                        } else {
                                            cancellationException = null;
                                        }
                                        if (cancellationException == null) {
                                            th.getLocalizedMessage();
                                            if (th instanceof CustomError) {
                                                customError = (CustomError) th;
                                            } else {
                                                customError = null;
                                            }
                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar2 = h0Var._routeToLoginEvent;
                                                unit2 = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = z ? 1 : 0;
                                                this.r = 18;
                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                    obj5 = obj2;
                                                    h0Var3 = h0Var;
                                                    h0Var = h0Var3;
                                                    obj2 = obj5;
                                                    obj3 = null;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            } else {
                                                if (customError instanceof SessionExpiredError) {
                                                }
                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar = h0Var._routeToLoginEvent;
                                                unit = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                obj3 = null;
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = 0;
                                                this.r = 19;
                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                    obj4 = obj2;
                                                    h0Var2 = h0Var;
                                                    h0Var = h0Var2;
                                                    obj2 = obj4;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    return Result.box-impl(obj2);
                                }
                                h0Var4.commonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
                                h0Var4._toolbarTitle.setValue(h0Var4.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.detail_nav_bar.text"));
                                il.y redemptionStatusUseCase4 = h0Var4.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                String str11 = h0Var4.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var4;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                                this.l = myExpItem;
                                this.q = i;
                                this.r = 4;
                                objA2 = redemptionStatusUseCase4.a(str11, this);
                                if (objA2 == coroutine_suspended) {
                                    p0Var2 = p0Var;
                                    h0Var5 = h0Var4;
                                    myExpItem2 = myExpItem;
                                    myExpItem3 = (MyExpItem) objA2;
                                    myExpItem4 = (MyExpItem) h0Var5._analyticTrackingItem.getValue();
                                    if (myExpItem3 != null) {
                                        numBoxInt = Boxing.boxInt(el.a.b(myExpItem3));
                                    } else {
                                        numBoxInt = null;
                                    }
                                    if (myExpItem4 == null) {
                                        al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                        if (numBoxInt == null) {
                                            z = false;
                                        } else {
                                            z = false;
                                            if (numBoxInt.intValue() == 10) {
                                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                            }
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                        }
                                    } else {
                                        al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                        if (numBoxInt == null) {
                                            z = false;
                                        } else {
                                            z = false;
                                            if (numBoxInt.intValue() == 10) {
                                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                            }
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                        }
                                        if (numBoxInt == null) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                        }
                                    }
                                    h0Var5._analyticTrackingItem.setValue(myExpItem3);
                                    d0Var = h0Var5._redemptionStatusDisplayModel;
                                    il.y redemptionStatusUseCase5 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                    boolean zBooleanValue3 = ((Boolean) h0Var5._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue();
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var;
                                    this.q = i;
                                    this.r = 5;
                                    objC = redemptionStatusUseCase5.c(zBooleanValue3, myExpItem3, this);
                                    if (objC != coroutine_suspended) {
                                        d0Var.setValue(objC);
                                        d0Var2 = h0Var5._qrCodePopupDisplayModel;
                                        il.y redemptionStatusUseCase6 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                        String str12 = h0Var5.transactionId;
                                        boolean zBooleanValue4 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var5;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.l = myExpItem2;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                        this.p = d0Var2;
                                        this.q = i;
                                        this.r = 6;
                                        objB = redemptionStatusUseCase6.b(str12, zBooleanValue4, this);
                                        if (objB == coroutine_suspended) {
                                            d0Var2.setValue(objB);
                                            d0Var3 = h0Var5._alertMessageFlow;
                                            il.c myExpAlertMessageUseCase2 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                                            String str13 = h0Var5.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var5;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.l = myExpItem2;
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                            this.p = d0Var3;
                                            this.q = i;
                                            this.r = 7;
                                            objA3 = myExpAlertMessageUseCase2.a(str13, this);
                                            if (objA3 != coroutine_suspended) {
                                                d0Var3.setValue(objA3);
                                                d0Var4 = h0Var5._pickUpStatusFlow;
                                                il.e myExperienceDetailUseCase5 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var5;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                this.l = myExpItem2;
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                this.p = d0Var4;
                                                this.q = i;
                                                this.r = 8;
                                                objC2 = myExperienceDetailUseCase5.c(myExpItem2, this);
                                                if (objC2 == coroutine_suspended) {
                                                    d0Var4.setValue(objC2);
                                                    d0Var5 = h0Var5._noteSectionDisplayModel;
                                                    il.i myExperienceNoteSectionUseCase2 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                                    String str14 = h0Var5.transactionId;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var5;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                    this.l = myExpItem2;
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                    this.p = d0Var5;
                                                    this.q = i;
                                                    this.r = 9;
                                                    objA4 = myExperienceNoteSectionUseCase2.a(str14, this);
                                                    if (objA4 != coroutine_suspended) {
                                                        d0Var5.setValue(objA4);
                                                        d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                                        il.u prepareFoodSectionUseCase2 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                                        String str15 = h0Var5.transactionId;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var5;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                        this.l = myExpItem2;
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                        this.p = d0Var6;
                                                        this.q = i;
                                                        this.r = 10;
                                                        objA5 = prepareFoodSectionUseCase2.a(str15, this);
                                                        if (objA5 == coroutine_suspended) {
                                                            num = numBoxInt;
                                                            myExpItem5 = myExpItem4;
                                                            myExpItem6 = myExpItem3;
                                                            myExpItem7 = myExpItem2;
                                                            p0Var3 = p0Var2;
                                                            h0Var6 = h0Var5;
                                                            d0Var6.setValue(objA5);
                                                            d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = myExpItem7;
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = d0Var7;
                                                            this.q = i;
                                                            this.r = 11;
                                                            objM0 = h0Var6.M0(myExpItem7, this);
                                                            if (objM0 != coroutine_suspended) {
                                                                d0Var7.setValue(objM0);
                                                                d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                                il.e myExperienceDetailUseCase6 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                                il.a0 translationUseCase2 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var6;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                this.p = d0Var8;
                                                                this.q = i;
                                                                this.r = 12;
                                                                objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase6, translationUseCase2, this);
                                                                if (objD1 == coroutine_suspended) {
                                                                    d0Var8.setValue(objD1);
                                                                    d0Var9 = h0Var6._serveMethodDisplayModel;
                                                                    il.k myExperienceServeMethodUseCase2 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                                    String str16 = h0Var6.transactionId;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var6;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                    this.p = d0Var9;
                                                                    this.q = i;
                                                                    this.r = 13;
                                                                    objA6 = myExperienceServeMethodUseCase2.a(str16, this);
                                                                    if (objA6 != coroutine_suspended) {
                                                                        d0Var9.setValue(objA6);
                                                                        d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                                        il.g myExperienceMyOrderSectionUseCase2 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                                        String str17 = h0Var6.transactionId;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var6;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                        this.p = d0Var10;
                                                                        this.q = i;
                                                                        this.r = 14;
                                                                        objB2 = myExperienceMyOrderSectionUseCase2.b(str17, this);
                                                                        if (objB2 == coroutine_suspended) {
                                                                            d0Var10.setValue(objB2);
                                                                            if (h0Var6.isNotificationPermissionDialogPop) {
                                                                                h0Var6.isNotificationPermissionDialogPop = true;
                                                                                gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                                unit4 = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = h0Var6;
                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                this.p = null;
                                                                                this.q = i;
                                                                                this.r = 15;
                                                                                if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                                    num2 = num;
                                                                                    myExpItem8 = myExpItem5;
                                                                                    myExpItem9 = myExpItem6;
                                                                                    myExpItem10 = myExpItem7;
                                                                                    p0Var4 = p0Var3;
                                                                                    h0Var7 = h0Var6;
                                                                                    Integer num5 = num2;
                                                                                    int i4 = i;
                                                                                    h0Var8 = h0Var7;
                                                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = h0Var8;
                                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                    this.o = SpillingKt.nullOutSpilledVariable(num5);
                                                                                    this.q = i4;
                                                                                    this.r = 17;
                                                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                        }
                                                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                        h0Var = h0.this;
                                                                                        th = Result.exceptionOrNull-impl(obj2);
                                                                                        if (th != null) {
                                                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                            if (th instanceof CancellationException) {
                                                                                                cancellationException = (CancellationException) th;
                                                                                            } else {
                                                                                                cancellationException = null;
                                                                                            }
                                                                                            if (cancellationException == null) {
                                                                                                th.getLocalizedMessage();
                                                                                                if (th instanceof CustomError) {
                                                                                                    customError = (CustomError) th;
                                                                                                } else {
                                                                                                    customError = null;
                                                                                                }
                                                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                                                    unit2 = Unit.INSTANCE;
                                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                    this.j = obj2;
                                                                                                    this.k = h0Var;
                                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                    this.n = null;
                                                                                                    this.o = null;
                                                                                                    this.p = null;
                                                                                                    this.q = z ? 1 : 0;
                                                                                                    this.r = 18;
                                                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                        obj5 = obj2;
                                                                                                        h0Var3 = h0Var;
                                                                                                        h0Var = h0Var3;
                                                                                                        obj2 = obj5;
                                                                                                        obj3 = null;
                                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (customError instanceof SessionExpiredError) {
                                                                                                    }
                                                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                    gVar = h0Var._routeToLoginEvent;
                                                                                                    unit = Unit.INSTANCE;
                                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                    this.j = obj2;
                                                                                                    this.k = h0Var;
                                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                    obj3 = null;
                                                                                                    this.n = null;
                                                                                                    this.o = null;
                                                                                                    this.p = null;
                                                                                                    this.q = 0;
                                                                                                    this.r = 19;
                                                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                        obj4 = obj2;
                                                                                                        h0Var2 = h0Var;
                                                                                                        h0Var = h0Var2;
                                                                                                        obj2 = obj4;
                                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                        return Result.box-impl(obj2);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                gVar3 = h0Var6._checkPermissionEvent;
                                                                                unit3 = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = h0Var6;
                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                                this.p = null;
                                                                                this.q = i;
                                                                                this.r = 16;
                                                                                if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                                    num2 = num;
                                                                                    myExpItem8 = myExpItem5;
                                                                                    myExpItem9 = myExpItem6;
                                                                                    myExpItem10 = myExpItem7;
                                                                                    p0Var4 = p0Var3;
                                                                                    h0Var7 = h0Var6;
                                                                                    Integer num6 = num2;
                                                                                    int i5 = i;
                                                                                    h0Var8 = h0Var7;
                                                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = h0Var8;
                                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                    this.o = SpillingKt.nullOutSpilledVariable(num6);
                                                                                    this.q = i5;
                                                                                    this.r = 17;
                                                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                        }
                                                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                        h0Var = h0.this;
                                                                                        th = Result.exceptionOrNull-impl(obj2);
                                                                                        if (th != null) {
                                                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                            if (th instanceof CancellationException) {
                                                                                                cancellationException = (CancellationException) th;
                                                                                            } else {
                                                                                                cancellationException = null;
                                                                                            }
                                                                                            if (cancellationException == null) {
                                                                                                th.getLocalizedMessage();
                                                                                                if (th instanceof CustomError) {
                                                                                                    customError = (CustomError) th;
                                                                                                } else {
                                                                                                    customError = null;
                                                                                                }
                                                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                                                    unit2 = Unit.INSTANCE;
                                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                    this.j = obj2;
                                                                                                    this.k = h0Var;
                                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                    this.n = null;
                                                                                                    this.o = null;
                                                                                                    this.p = null;
                                                                                                    this.q = z ? 1 : 0;
                                                                                                    this.r = 18;
                                                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                        obj5 = obj2;
                                                                                                        h0Var3 = h0Var;
                                                                                                        h0Var = h0Var3;
                                                                                                        obj2 = obj5;
                                                                                                        obj3 = null;
                                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                    }
                                                                                                } else {
                                                                                                    if (customError instanceof SessionExpiredError) {
                                                                                                    }
                                                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                    gVar = h0Var._routeToLoginEvent;
                                                                                                    unit = Unit.INSTANCE;
                                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                    this.j = obj2;
                                                                                                    this.k = h0Var;
                                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                    obj3 = null;
                                                                                                    this.n = null;
                                                                                                    this.o = null;
                                                                                                    this.p = null;
                                                                                                    this.q = 0;
                                                                                                    this.r = 19;
                                                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                        obj4 = obj2;
                                                                                                        h0Var2 = h0Var;
                                                                                                        h0Var = h0Var2;
                                                                                                        obj2 = obj4;
                                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                        return Result.box-impl(obj2);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        i = this.q;
                        p0Var = (kotlinx.coroutines.p0) this.k;
                        h0Var4 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        il.e myExperienceDetailUseCase7 = h0Var4.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                        String str18 = h0Var4.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var4;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.q = i;
                        this.r = 3;
                        objA = myExperienceDetailUseCase7.a(str18, this);
                        if (objA != coroutine_suspended) {
                            myExpItem = (MyExpItem) objA;
                            if (myExpItem == null) {
                                h0Var4._emptyViewState.setValue(EmptyStatus.SystemError);
                                h0Var4.crashHelper.recordHandledException(new Exception("my experience detail item is null"));
                                f2Var = h0Var4.pollingMyExperienceJob;
                                if (f2Var != null) {
                                    kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                                    Unit unit11 = Unit.INSTANCE;
                                }
                                h0Var4.pollingMyExperienceJob = null;
                                f2Var2 = h0Var4.waitTimePollingJob;
                                if (f2Var2 != null) {
                                    kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                                    Unit unit12 = Unit.INSTANCE;
                                }
                                h0Var4.waitTimePollingJob = null;
                                h0Var4.q1(h0Var4.isPendingStatusUpdate);
                                z = false;
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                h0Var = h0.this;
                                th = Result.exceptionOrNull-impl(obj2);
                                if (th != null) {
                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                    if (th instanceof CancellationException) {
                                        cancellationException = (CancellationException) th;
                                    } else {
                                        cancellationException = null;
                                    }
                                    if (cancellationException == null) {
                                        th.getLocalizedMessage();
                                        if (th instanceof CustomError) {
                                            customError = (CustomError) th;
                                        } else {
                                            customError = null;
                                        }
                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                            gVar2 = h0Var._routeToLoginEvent;
                                            unit2 = Unit.INSTANCE;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = obj2;
                                            this.k = h0Var;
                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                            this.n = null;
                                            this.o = null;
                                            this.p = null;
                                            this.q = z ? 1 : 0;
                                            this.r = 18;
                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                obj5 = obj2;
                                                h0Var3 = h0Var;
                                                h0Var = h0Var3;
                                                obj2 = obj5;
                                                obj3 = null;
                                                h0Var._analyticTrackingItem.setValue(obj3);
                                            }
                                        } else {
                                            if (customError instanceof SessionExpiredError) {
                                            }
                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                            gVar = h0Var._routeToLoginEvent;
                                            unit = Unit.INSTANCE;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = obj2;
                                            this.k = h0Var;
                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                            obj3 = null;
                                            this.n = null;
                                            this.o = null;
                                            this.p = null;
                                            this.q = 0;
                                            this.r = 19;
                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                obj4 = obj2;
                                                h0Var2 = h0Var;
                                                h0Var = h0Var2;
                                                obj2 = obj4;
                                                h0Var._analyticTrackingItem.setValue(obj3);
                                            }
                                        }
                                    }
                                    break;
                                }
                                return Result.box-impl(obj2);
                            }
                            h0Var4.commonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
                            h0Var4._toolbarTitle.setValue(h0Var4.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.detail_nav_bar.text"));
                            il.y redemptionStatusUseCase7 = h0Var4.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                            String str19 = h0Var4.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var4;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.l = myExpItem;
                            this.q = i;
                            this.r = 4;
                            objA2 = redemptionStatusUseCase7.a(str19, this);
                            if (objA2 == coroutine_suspended) {
                                p0Var2 = p0Var;
                                h0Var5 = h0Var4;
                                myExpItem2 = myExpItem;
                                myExpItem3 = (MyExpItem) objA2;
                                myExpItem4 = (MyExpItem) h0Var5._analyticTrackingItem.getValue();
                                if (myExpItem3 != null) {
                                    numBoxInt = Boxing.boxInt(el.a.b(myExpItem3));
                                } else {
                                    numBoxInt = null;
                                }
                                if (myExpItem4 == null) {
                                    al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                    if (numBoxInt == null) {
                                        z = false;
                                    } else {
                                        z = false;
                                        if (numBoxInt.intValue() == 10) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                        }
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                    }
                                } else {
                                    al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                    if (numBoxInt == null) {
                                        z = false;
                                    } else {
                                        z = false;
                                        if (numBoxInt.intValue() == 10) {
                                            h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                        }
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                    }
                                    if (numBoxInt == null) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                    }
                                }
                                h0Var5._analyticTrackingItem.setValue(myExpItem3);
                                d0Var = h0Var5._redemptionStatusDisplayModel;
                                il.y redemptionStatusUseCase8 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                boolean zBooleanValue5 = ((Boolean) h0Var5._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue();
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var;
                                this.q = i;
                                this.r = 5;
                                objC = redemptionStatusUseCase8.c(zBooleanValue5, myExpItem3, this);
                                if (objC != coroutine_suspended) {
                                    d0Var.setValue(objC);
                                    d0Var2 = h0Var5._qrCodePopupDisplayModel;
                                    il.y redemptionStatusUseCase9 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                    String str110 = h0Var5.transactionId;
                                    boolean zBooleanValue6 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var2;
                                    this.q = i;
                                    this.r = 6;
                                    objB = redemptionStatusUseCase9.b(str110, zBooleanValue6, this);
                                    if (objB == coroutine_suspended) {
                                        d0Var2.setValue(objB);
                                        d0Var3 = h0Var5._alertMessageFlow;
                                        il.c myExpAlertMessageUseCase3 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                                        String str111 = h0Var5.transactionId;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var5;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.l = myExpItem2;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                        this.p = d0Var3;
                                        this.q = i;
                                        this.r = 7;
                                        objA3 = myExpAlertMessageUseCase3.a(str111, this);
                                        if (objA3 != coroutine_suspended) {
                                            d0Var3.setValue(objA3);
                                            d0Var4 = h0Var5._pickUpStatusFlow;
                                            il.e myExperienceDetailUseCase8 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var5;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.l = myExpItem2;
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                            this.p = d0Var4;
                                            this.q = i;
                                            this.r = 8;
                                            objC2 = myExperienceDetailUseCase8.c(myExpItem2, this);
                                            if (objC2 == coroutine_suspended) {
                                                d0Var4.setValue(objC2);
                                                d0Var5 = h0Var5._noteSectionDisplayModel;
                                                il.i myExperienceNoteSectionUseCase3 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                                String str112 = h0Var5.transactionId;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var5;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                this.l = myExpItem2;
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                this.p = d0Var5;
                                                this.q = i;
                                                this.r = 9;
                                                objA4 = myExperienceNoteSectionUseCase3.a(str112, this);
                                                if (objA4 != coroutine_suspended) {
                                                    d0Var5.setValue(objA4);
                                                    d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                                    il.u prepareFoodSectionUseCase3 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                                    String str113 = h0Var5.transactionId;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var5;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                    this.l = myExpItem2;
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                    this.p = d0Var6;
                                                    this.q = i;
                                                    this.r = 10;
                                                    objA5 = prepareFoodSectionUseCase3.a(str113, this);
                                                    if (objA5 == coroutine_suspended) {
                                                        num = numBoxInt;
                                                        myExpItem5 = myExpItem4;
                                                        myExpItem6 = myExpItem3;
                                                        myExpItem7 = myExpItem2;
                                                        p0Var3 = p0Var2;
                                                        h0Var6 = h0Var5;
                                                        d0Var6.setValue(objA5);
                                                        d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = myExpItem7;
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = d0Var7;
                                                        this.q = i;
                                                        this.r = 11;
                                                        objM0 = h0Var6.M0(myExpItem7, this);
                                                        if (objM0 != coroutine_suspended) {
                                                            d0Var7.setValue(objM0);
                                                            d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                            il.e myExperienceDetailUseCase9 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                            il.a0 translationUseCase3 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = d0Var8;
                                                            this.q = i;
                                                            this.r = 12;
                                                            objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase9, translationUseCase3, this);
                                                            if (objD1 == coroutine_suspended) {
                                                                d0Var8.setValue(objD1);
                                                                d0Var9 = h0Var6._serveMethodDisplayModel;
                                                                il.k myExperienceServeMethodUseCase3 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                                String str114 = h0Var6.transactionId;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var6;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                this.p = d0Var9;
                                                                this.q = i;
                                                                this.r = 13;
                                                                objA6 = myExperienceServeMethodUseCase3.a(str114, this);
                                                                if (objA6 != coroutine_suspended) {
                                                                    d0Var9.setValue(objA6);
                                                                    d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                                    il.g myExperienceMyOrderSectionUseCase3 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                                    String str115 = h0Var6.transactionId;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var6;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                    this.p = d0Var10;
                                                                    this.q = i;
                                                                    this.r = 14;
                                                                    objB2 = myExperienceMyOrderSectionUseCase3.b(str115, this);
                                                                    if (objB2 == coroutine_suspended) {
                                                                        d0Var10.setValue(objB2);
                                                                        if (h0Var6.isNotificationPermissionDialogPop) {
                                                                            h0Var6.isNotificationPermissionDialogPop = true;
                                                                            gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                            unit4 = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = h0Var6;
                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                            this.p = null;
                                                                            this.q = i;
                                                                            this.r = 15;
                                                                            if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                                num2 = num;
                                                                                myExpItem8 = myExpItem5;
                                                                                myExpItem9 = myExpItem6;
                                                                                myExpItem10 = myExpItem7;
                                                                                p0Var4 = p0Var3;
                                                                                h0Var7 = h0Var6;
                                                                                Integer num7 = num2;
                                                                                int i6 = i;
                                                                                h0Var8 = h0Var7;
                                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = h0Var8;
                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                this.o = SpillingKt.nullOutSpilledVariable(num7);
                                                                                this.q = i6;
                                                                                this.r = 17;
                                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                    }
                                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                    h0Var = h0.this;
                                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                                    if (th != null) {
                                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                        if (th instanceof CancellationException) {
                                                                                            cancellationException = (CancellationException) th;
                                                                                        } else {
                                                                                            cancellationException = null;
                                                                                        }
                                                                                        if (cancellationException == null) {
                                                                                            th.getLocalizedMessage();
                                                                                            if (th instanceof CustomError) {
                                                                                                customError = (CustomError) th;
                                                                                            } else {
                                                                                                customError = null;
                                                                                            }
                                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                                unit2 = Unit.INSTANCE;
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = obj2;
                                                                                                this.k = h0Var;
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                this.n = null;
                                                                                                this.o = null;
                                                                                                this.p = null;
                                                                                                this.q = z ? 1 : 0;
                                                                                                this.r = 18;
                                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                    obj5 = obj2;
                                                                                                    h0Var3 = h0Var;
                                                                                                    h0Var = h0Var3;
                                                                                                    obj2 = obj5;
                                                                                                    obj3 = null;
                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                }
                                                                                            } else {
                                                                                                if (customError instanceof SessionExpiredError) {
                                                                                                }
                                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                                unit = Unit.INSTANCE;
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = obj2;
                                                                                                this.k = h0Var;
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                obj3 = null;
                                                                                                this.n = null;
                                                                                                this.o = null;
                                                                                                this.p = null;
                                                                                                this.q = 0;
                                                                                                this.r = 19;
                                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                    obj4 = obj2;
                                                                                                    h0Var2 = h0Var;
                                                                                                    h0Var = h0Var2;
                                                                                                    obj2 = obj4;
                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    return Result.box-impl(obj2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            gVar3 = h0Var6._checkPermissionEvent;
                                                                            unit3 = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = h0Var6;
                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                            this.p = null;
                                                                            this.q = i;
                                                                            this.r = 16;
                                                                            if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                                num2 = num;
                                                                                myExpItem8 = myExpItem5;
                                                                                myExpItem9 = myExpItem6;
                                                                                myExpItem10 = myExpItem7;
                                                                                p0Var4 = p0Var3;
                                                                                h0Var7 = h0Var6;
                                                                                Integer num8 = num2;
                                                                                int i7 = i;
                                                                                h0Var8 = h0Var7;
                                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = h0Var8;
                                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                                this.o = SpillingKt.nullOutSpilledVariable(num8);
                                                                                this.q = i7;
                                                                                this.r = 17;
                                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                    }
                                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                    h0Var = h0.this;
                                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                                    if (th != null) {
                                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                        if (th instanceof CancellationException) {
                                                                                            cancellationException = (CancellationException) th;
                                                                                        } else {
                                                                                            cancellationException = null;
                                                                                        }
                                                                                        if (cancellationException == null) {
                                                                                            th.getLocalizedMessage();
                                                                                            if (th instanceof CustomError) {
                                                                                                customError = (CustomError) th;
                                                                                            } else {
                                                                                                customError = null;
                                                                                            }
                                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                                unit2 = Unit.INSTANCE;
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = obj2;
                                                                                                this.k = h0Var;
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                this.n = null;
                                                                                                this.o = null;
                                                                                                this.p = null;
                                                                                                this.q = z ? 1 : 0;
                                                                                                this.r = 18;
                                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                    obj5 = obj2;
                                                                                                    h0Var3 = h0Var;
                                                                                                    h0Var = h0Var3;
                                                                                                    obj2 = obj5;
                                                                                                    obj3 = null;
                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                }
                                                                                            } else {
                                                                                                if (customError instanceof SessionExpiredError) {
                                                                                                }
                                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                                unit = Unit.INSTANCE;
                                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                                this.j = obj2;
                                                                                                this.k = h0Var;
                                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                                obj3 = null;
                                                                                                this.n = null;
                                                                                                this.o = null;
                                                                                                this.p = null;
                                                                                                this.q = 0;
                                                                                                this.r = 19;
                                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                    obj4 = obj2;
                                                                                                    h0Var2 = h0Var;
                                                                                                    h0Var = h0Var2;
                                                                                                    obj2 = obj4;
                                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    return Result.box-impl(obj2);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        i = this.q;
                        p0Var = (kotlinx.coroutines.p0) this.k;
                        h0Var4 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        objA = obj;
                        myExpItem = (MyExpItem) objA;
                        if (myExpItem == null) {
                            h0Var4._emptyViewState.setValue(EmptyStatus.SystemError);
                            h0Var4.crashHelper.recordHandledException(new Exception("my experience detail item is null"));
                            f2Var = h0Var4.pollingMyExperienceJob;
                            if (f2Var != null) {
                                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                                Unit unit13 = Unit.INSTANCE;
                            }
                            h0Var4.pollingMyExperienceJob = null;
                            f2Var2 = h0Var4.waitTimePollingJob;
                            if (f2Var2 != null) {
                                kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                                Unit unit14 = Unit.INSTANCE;
                            }
                            h0Var4.waitTimePollingJob = null;
                            h0Var4.q1(h0Var4.isPendingStatusUpdate);
                            z = false;
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            h0Var = h0.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                if (th instanceof CancellationException) {
                                    cancellationException = (CancellationException) th;
                                } else {
                                    cancellationException = null;
                                }
                                if (cancellationException == null) {
                                    th.getLocalizedMessage();
                                    if (th instanceof CustomError) {
                                        customError = (CustomError) th;
                                    } else {
                                        customError = null;
                                    }
                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar2 = h0Var._routeToLoginEvent;
                                        unit2 = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = z ? 1 : 0;
                                        this.r = 18;
                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                            obj5 = obj2;
                                            h0Var3 = h0Var;
                                            h0Var = h0Var3;
                                            obj2 = obj5;
                                            obj3 = null;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    } else {
                                        if (customError instanceof SessionExpiredError) {
                                        }
                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar = h0Var._routeToLoginEvent;
                                        unit = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        obj3 = null;
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = 0;
                                        this.r = 19;
                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                            obj4 = obj2;
                                            h0Var2 = h0Var;
                                            h0Var = h0Var2;
                                            obj2 = obj4;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    }
                                }
                                break;
                            }
                            return Result.box-impl(obj2);
                        }
                        h0Var4.commonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
                        h0Var4._toolbarTitle.setValue(h0Var4.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.detail_nav_bar.text"));
                        il.y redemptionStatusUseCase10 = h0Var4.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                        String str116 = h0Var4.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var4;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.l = myExpItem;
                        this.q = i;
                        this.r = 4;
                        objA2 = redemptionStatusUseCase10.a(str116, this);
                        if (objA2 == coroutine_suspended) {
                            p0Var2 = p0Var;
                            h0Var5 = h0Var4;
                            myExpItem2 = myExpItem;
                            myExpItem3 = (MyExpItem) objA2;
                            myExpItem4 = (MyExpItem) h0Var5._analyticTrackingItem.getValue();
                            if (myExpItem3 != null) {
                                numBoxInt = Boxing.boxInt(el.a.b(myExpItem3));
                            } else {
                                numBoxInt = null;
                            }
                            if (myExpItem4 == null) {
                                al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                if (numBoxInt == null) {
                                    z = false;
                                } else {
                                    z = false;
                                    if (numBoxInt.intValue() == 10) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                    }
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                }
                            } else {
                                al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                                if (numBoxInt == null) {
                                    z = false;
                                } else {
                                    z = false;
                                    if (numBoxInt.intValue() == 10) {
                                        h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                    }
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                                }
                                if (numBoxInt == null) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                                }
                            }
                            h0Var5._analyticTrackingItem.setValue(myExpItem3);
                            d0Var = h0Var5._redemptionStatusDisplayModel;
                            il.y redemptionStatusUseCase11 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                            boolean zBooleanValue7 = ((Boolean) h0Var5._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue();
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var;
                            this.q = i;
                            this.r = 5;
                            objC = redemptionStatusUseCase11.c(zBooleanValue7, myExpItem3, this);
                            if (objC != coroutine_suspended) {
                                d0Var.setValue(objC);
                                d0Var2 = h0Var5._qrCodePopupDisplayModel;
                                il.y redemptionStatusUseCase12 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                                String str117 = h0Var5.transactionId;
                                boolean zBooleanValue8 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var2;
                                this.q = i;
                                this.r = 6;
                                objB = redemptionStatusUseCase12.b(str117, zBooleanValue8, this);
                                if (objB == coroutine_suspended) {
                                    d0Var2.setValue(objB);
                                    d0Var3 = h0Var5._alertMessageFlow;
                                    il.c myExpAlertMessageUseCase4 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                                    String str118 = h0Var5.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var3;
                                    this.q = i;
                                    this.r = 7;
                                    objA3 = myExpAlertMessageUseCase4.a(str118, this);
                                    if (objA3 != coroutine_suspended) {
                                        d0Var3.setValue(objA3);
                                        d0Var4 = h0Var5._pickUpStatusFlow;
                                        il.e myExperienceDetailUseCase10 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var5;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.l = myExpItem2;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                        this.p = d0Var4;
                                        this.q = i;
                                        this.r = 8;
                                        objC2 = myExperienceDetailUseCase10.c(myExpItem2, this);
                                        if (objC2 == coroutine_suspended) {
                                            d0Var4.setValue(objC2);
                                            d0Var5 = h0Var5._noteSectionDisplayModel;
                                            il.i myExperienceNoteSectionUseCase4 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                            String str119 = h0Var5.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var5;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.l = myExpItem2;
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                            this.p = d0Var5;
                                            this.q = i;
                                            this.r = 9;
                                            objA4 = myExperienceNoteSectionUseCase4.a(str119, this);
                                            if (objA4 != coroutine_suspended) {
                                                d0Var5.setValue(objA4);
                                                d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                                il.u prepareFoodSectionUseCase4 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                                String str1110 = h0Var5.transactionId;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var5;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                                this.l = myExpItem2;
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                                this.p = d0Var6;
                                                this.q = i;
                                                this.r = 10;
                                                objA5 = prepareFoodSectionUseCase4.a(str1110, this);
                                                if (objA5 == coroutine_suspended) {
                                                    num = numBoxInt;
                                                    myExpItem5 = myExpItem4;
                                                    myExpItem6 = myExpItem3;
                                                    myExpItem7 = myExpItem2;
                                                    p0Var3 = p0Var2;
                                                    h0Var6 = h0Var5;
                                                    d0Var6.setValue(objA5);
                                                    d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = myExpItem7;
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = d0Var7;
                                                    this.q = i;
                                                    this.r = 11;
                                                    objM0 = h0Var6.M0(myExpItem7, this);
                                                    if (objM0 != coroutine_suspended) {
                                                        d0Var7.setValue(objM0);
                                                        d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                        il.e myExperienceDetailUseCase11 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                        il.a0 translationUseCase4 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = d0Var8;
                                                        this.q = i;
                                                        this.r = 12;
                                                        objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase11, translationUseCase4, this);
                                                        if (objD1 == coroutine_suspended) {
                                                            d0Var8.setValue(objD1);
                                                            d0Var9 = h0Var6._serveMethodDisplayModel;
                                                            il.k myExperienceServeMethodUseCase4 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                            String str1111 = h0Var6.transactionId;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = d0Var9;
                                                            this.q = i;
                                                            this.r = 13;
                                                            objA6 = myExperienceServeMethodUseCase4.a(str1111, this);
                                                            if (objA6 != coroutine_suspended) {
                                                                d0Var9.setValue(objA6);
                                                                d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                                il.g myExperienceMyOrderSectionUseCase4 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                                String str1112 = h0Var6.transactionId;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var6;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                this.p = d0Var10;
                                                                this.q = i;
                                                                this.r = 14;
                                                                objB2 = myExperienceMyOrderSectionUseCase4.b(str1112, this);
                                                                if (objB2 == coroutine_suspended) {
                                                                    d0Var10.setValue(objB2);
                                                                    if (h0Var6.isNotificationPermissionDialogPop) {
                                                                        h0Var6.isNotificationPermissionDialogPop = true;
                                                                        gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                        unit4 = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var6;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                        this.p = null;
                                                                        this.q = i;
                                                                        this.r = 15;
                                                                        if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                            num2 = num;
                                                                            myExpItem8 = myExpItem5;
                                                                            myExpItem9 = myExpItem6;
                                                                            myExpItem10 = myExpItem7;
                                                                            p0Var4 = p0Var3;
                                                                            h0Var7 = h0Var6;
                                                                            Integer num9 = num2;
                                                                            int i8 = i;
                                                                            h0Var8 = h0Var7;
                                                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                            h0Var8._emptyViewState.setValue((Object) null);
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = h0Var8;
                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                            this.o = SpillingKt.nullOutSpilledVariable(num9);
                                                                            this.q = i8;
                                                                            this.r = 17;
                                                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                }
                                                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                h0Var = h0.this;
                                                                                th = Result.exceptionOrNull-impl(obj2);
                                                                                if (th != null) {
                                                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                    if (th instanceof CancellationException) {
                                                                                        cancellationException = (CancellationException) th;
                                                                                    } else {
                                                                                        cancellationException = null;
                                                                                    }
                                                                                    if (cancellationException == null) {
                                                                                        th.getLocalizedMessage();
                                                                                        if (th instanceof CustomError) {
                                                                                            customError = (CustomError) th;
                                                                                        } else {
                                                                                            customError = null;
                                                                                        }
                                                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                            gVar2 = h0Var._routeToLoginEvent;
                                                                                            unit2 = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = obj2;
                                                                                            this.k = h0Var;
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                            this.n = null;
                                                                                            this.o = null;
                                                                                            this.p = null;
                                                                                            this.q = z ? 1 : 0;
                                                                                            this.r = 18;
                                                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                obj5 = obj2;
                                                                                                h0Var3 = h0Var;
                                                                                                h0Var = h0Var3;
                                                                                                obj2 = obj5;
                                                                                                obj3 = null;
                                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                                            }
                                                                                        } else {
                                                                                            if (customError instanceof SessionExpiredError) {
                                                                                            }
                                                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                            gVar = h0Var._routeToLoginEvent;
                                                                                            unit = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = obj2;
                                                                                            this.k = h0Var;
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                            obj3 = null;
                                                                                            this.n = null;
                                                                                            this.o = null;
                                                                                            this.p = null;
                                                                                            this.q = 0;
                                                                                            this.r = 19;
                                                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                obj4 = obj2;
                                                                                                h0Var2 = h0Var;
                                                                                                h0Var = h0Var2;
                                                                                                obj2 = obj4;
                                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                return Result.box-impl(obj2);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        gVar3 = h0Var6._checkPermissionEvent;
                                                                        unit3 = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var6;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                        this.p = null;
                                                                        this.q = i;
                                                                        this.r = 16;
                                                                        if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                            num2 = num;
                                                                            myExpItem8 = myExpItem5;
                                                                            myExpItem9 = myExpItem6;
                                                                            myExpItem10 = myExpItem7;
                                                                            p0Var4 = p0Var3;
                                                                            h0Var7 = h0Var6;
                                                                            Integer num10 = num2;
                                                                            int i9 = i;
                                                                            h0Var8 = h0Var7;
                                                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                            h0Var8._emptyViewState.setValue((Object) null);
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = h0Var8;
                                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                            this.o = SpillingKt.nullOutSpilledVariable(num10);
                                                                            this.q = i9;
                                                                            this.r = 17;
                                                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                                }
                                                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                                h0Var = h0.this;
                                                                                th = Result.exceptionOrNull-impl(obj2);
                                                                                if (th != null) {
                                                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                    if (th instanceof CancellationException) {
                                                                                        cancellationException = (CancellationException) th;
                                                                                    } else {
                                                                                        cancellationException = null;
                                                                                    }
                                                                                    if (cancellationException == null) {
                                                                                        th.getLocalizedMessage();
                                                                                        if (th instanceof CustomError) {
                                                                                            customError = (CustomError) th;
                                                                                        } else {
                                                                                            customError = null;
                                                                                        }
                                                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                            gVar2 = h0Var._routeToLoginEvent;
                                                                                            unit2 = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = obj2;
                                                                                            this.k = h0Var;
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                            this.n = null;
                                                                                            this.o = null;
                                                                                            this.p = null;
                                                                                            this.q = z ? 1 : 0;
                                                                                            this.r = 18;
                                                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                                obj5 = obj2;
                                                                                                h0Var3 = h0Var;
                                                                                                h0Var = h0Var3;
                                                                                                obj2 = obj5;
                                                                                                obj3 = null;
                                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                                            }
                                                                                        } else {
                                                                                            if (customError instanceof SessionExpiredError) {
                                                                                            }
                                                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                            gVar = h0Var._routeToLoginEvent;
                                                                                            unit = Unit.INSTANCE;
                                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                            this.j = obj2;
                                                                                            this.k = h0Var;
                                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                            obj3 = null;
                                                                                            this.n = null;
                                                                                            this.o = null;
                                                                                            this.p = null;
                                                                                            this.q = 0;
                                                                                            this.r = 19;
                                                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                                obj4 = obj2;
                                                                                                h0Var2 = h0Var;
                                                                                                h0Var = h0Var2;
                                                                                                obj2 = obj4;
                                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                return Result.box-impl(obj2);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 4:
                        i = this.q;
                        MyExpItem myExpItem11 = (MyExpItem) this.l;
                        kotlinx.coroutines.p0 p0Var6 = (kotlinx.coroutines.p0) this.k;
                        h0 h0Var9 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        objA2 = obj;
                        myExpItem2 = myExpItem11;
                        p0Var2 = p0Var6;
                        h0Var5 = h0Var9;
                        myExpItem3 = (MyExpItem) objA2;
                        myExpItem4 = (MyExpItem) h0Var5._analyticTrackingItem.getValue();
                        if (myExpItem3 != null) {
                            numBoxInt = Boxing.boxInt(el.a.b(myExpItem3));
                        } else {
                            numBoxInt = null;
                        }
                        if (myExpItem4 == null) {
                            al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                            if (numBoxInt == null) {
                                z = false;
                            } else {
                                z = false;
                                if (numBoxInt.intValue() == 10) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                }
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                            }
                        } else {
                            al.a.a.a(h0Var5.analyticsTracker, numBoxInt);
                            if (numBoxInt == null) {
                                z = false;
                            } else {
                                z = false;
                                if (numBoxInt.intValue() == 10) {
                                    h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "readyForYourFood?")));
                                }
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "preparingYourFood")));
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "pickUpCounter")));
                            }
                            if (numBoxInt == null) {
                                h0Var5.analyticsTracker.trackPage("mobileorder/myfoodorder", MapsKt.mapOf(TuplesKt.to("Page.variant", "enjoyYourMeal")));
                            }
                        }
                        h0Var5._analyticTrackingItem.setValue(myExpItem3);
                        d0Var = h0Var5._redemptionStatusDisplayModel;
                        il.y redemptionStatusUseCase13 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                        boolean zBooleanValue9 = ((Boolean) h0Var5._isShowTxnIdInRedemptionQrCode.getValue()).booleanValue();
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var;
                        this.q = i;
                        this.r = 5;
                        objC = redemptionStatusUseCase13.c(zBooleanValue9, myExpItem3, this);
                        if (objC != coroutine_suspended) {
                            d0Var.setValue(objC);
                            d0Var2 = h0Var5._qrCodePopupDisplayModel;
                            il.y redemptionStatusUseCase14 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                            String str1113 = h0Var5.transactionId;
                            boolean zBooleanValue10 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var2;
                            this.q = i;
                            this.r = 6;
                            objB = redemptionStatusUseCase14.b(str1113, zBooleanValue10, this);
                            if (objB == coroutine_suspended) {
                                d0Var2.setValue(objB);
                                d0Var3 = h0Var5._alertMessageFlow;
                                il.c myExpAlertMessageUseCase5 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                                String str1114 = h0Var5.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var3;
                                this.q = i;
                                this.r = 7;
                                objA3 = myExpAlertMessageUseCase5.a(str1114, this);
                                if (objA3 != coroutine_suspended) {
                                    d0Var3.setValue(objA3);
                                    d0Var4 = h0Var5._pickUpStatusFlow;
                                    il.e myExperienceDetailUseCase12 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var4;
                                    this.q = i;
                                    this.r = 8;
                                    objC2 = myExperienceDetailUseCase12.c(myExpItem2, this);
                                    if (objC2 == coroutine_suspended) {
                                        d0Var4.setValue(objC2);
                                        d0Var5 = h0Var5._noteSectionDisplayModel;
                                        il.i myExperienceNoteSectionUseCase5 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                        String str1115 = h0Var5.transactionId;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var5;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.l = myExpItem2;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                        this.p = d0Var5;
                                        this.q = i;
                                        this.r = 9;
                                        objA4 = myExperienceNoteSectionUseCase5.a(str1115, this);
                                        if (objA4 != coroutine_suspended) {
                                            d0Var5.setValue(objA4);
                                            d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                            il.u prepareFoodSectionUseCase5 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                            String str1116 = h0Var5.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var5;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                            this.l = myExpItem2;
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                            this.p = d0Var6;
                                            this.q = i;
                                            this.r = 10;
                                            objA5 = prepareFoodSectionUseCase5.a(str1116, this);
                                            if (objA5 == coroutine_suspended) {
                                                num = numBoxInt;
                                                myExpItem5 = myExpItem4;
                                                myExpItem6 = myExpItem3;
                                                myExpItem7 = myExpItem2;
                                                p0Var3 = p0Var2;
                                                h0Var6 = h0Var5;
                                                d0Var6.setValue(objA5);
                                                d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = myExpItem7;
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = d0Var7;
                                                this.q = i;
                                                this.r = 11;
                                                objM0 = h0Var6.M0(myExpItem7, this);
                                                if (objM0 != coroutine_suspended) {
                                                    d0Var7.setValue(objM0);
                                                    d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                    il.e myExperienceDetailUseCase13 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                    il.a0 translationUseCase5 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = d0Var8;
                                                    this.q = i;
                                                    this.r = 12;
                                                    objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase13, translationUseCase5, this);
                                                    if (objD1 == coroutine_suspended) {
                                                        d0Var8.setValue(objD1);
                                                        d0Var9 = h0Var6._serveMethodDisplayModel;
                                                        il.k myExperienceServeMethodUseCase5 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                        String str1117 = h0Var6.transactionId;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = d0Var9;
                                                        this.q = i;
                                                        this.r = 13;
                                                        objA6 = myExperienceServeMethodUseCase5.a(str1117, this);
                                                        if (objA6 != coroutine_suspended) {
                                                            d0Var9.setValue(objA6);
                                                            d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                            il.g myExperienceMyOrderSectionUseCase5 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                            String str1118 = h0Var6.transactionId;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = d0Var10;
                                                            this.q = i;
                                                            this.r = 14;
                                                            objB2 = myExperienceMyOrderSectionUseCase5.b(str1118, this);
                                                            if (objB2 == coroutine_suspended) {
                                                                d0Var10.setValue(objB2);
                                                                if (h0Var6.isNotificationPermissionDialogPop) {
                                                                    h0Var6.isNotificationPermissionDialogPop = true;
                                                                    gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                    unit4 = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var6;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                    this.p = null;
                                                                    this.q = i;
                                                                    this.r = 15;
                                                                    if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                        num2 = num;
                                                                        myExpItem8 = myExpItem5;
                                                                        myExpItem9 = myExpItem6;
                                                                        myExpItem10 = myExpItem7;
                                                                        p0Var4 = p0Var3;
                                                                        h0Var7 = h0Var6;
                                                                        Integer num11 = num2;
                                                                        int i10 = i;
                                                                        h0Var8 = h0Var7;
                                                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                        h0Var8._emptyViewState.setValue((Object) null);
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var8;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num11);
                                                                        this.q = i10;
                                                                        this.r = 17;
                                                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                            }
                                                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                            h0Var = h0.this;
                                                                            th = Result.exceptionOrNull-impl(obj2);
                                                                            if (th != null) {
                                                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                if (th instanceof CancellationException) {
                                                                                    cancellationException = (CancellationException) th;
                                                                                } else {
                                                                                    cancellationException = null;
                                                                                }
                                                                                if (cancellationException == null) {
                                                                                    th.getLocalizedMessage();
                                                                                    if (th instanceof CustomError) {
                                                                                        customError = (CustomError) th;
                                                                                    } else {
                                                                                        customError = null;
                                                                                    }
                                                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                        gVar2 = h0Var._routeToLoginEvent;
                                                                                        unit2 = Unit.INSTANCE;
                                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                        this.j = obj2;
                                                                                        this.k = h0Var;
                                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                        this.n = null;
                                                                                        this.o = null;
                                                                                        this.p = null;
                                                                                        this.q = z ? 1 : 0;
                                                                                        this.r = 18;
                                                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                            obj5 = obj2;
                                                                                            h0Var3 = h0Var;
                                                                                            h0Var = h0Var3;
                                                                                            obj2 = obj5;
                                                                                            obj3 = null;
                                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                                        }
                                                                                    } else {
                                                                                        if (customError instanceof SessionExpiredError) {
                                                                                        }
                                                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                        gVar = h0Var._routeToLoginEvent;
                                                                                        unit = Unit.INSTANCE;
                                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                        this.j = obj2;
                                                                                        this.k = h0Var;
                                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                        obj3 = null;
                                                                                        this.n = null;
                                                                                        this.o = null;
                                                                                        this.p = null;
                                                                                        this.q = 0;
                                                                                        this.r = 19;
                                                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                            obj4 = obj2;
                                                                                            h0Var2 = h0Var;
                                                                                            h0Var = h0Var2;
                                                                                            obj2 = obj4;
                                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            }
                                                                            return Result.box-impl(obj2);
                                                                        }
                                                                    }
                                                                } else {
                                                                    gVar3 = h0Var6._checkPermissionEvent;
                                                                    unit3 = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var6;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                    this.p = null;
                                                                    this.q = i;
                                                                    this.r = 16;
                                                                    if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                        num2 = num;
                                                                        myExpItem8 = myExpItem5;
                                                                        myExpItem9 = myExpItem6;
                                                                        myExpItem10 = myExpItem7;
                                                                        p0Var4 = p0Var3;
                                                                        h0Var7 = h0Var6;
                                                                        Integer num12 = num2;
                                                                        int i11 = i;
                                                                        h0Var8 = h0Var7;
                                                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                        h0Var8._emptyViewState.setValue((Object) null);
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = h0Var8;
                                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                        this.o = SpillingKt.nullOutSpilledVariable(num12);
                                                                        this.q = i11;
                                                                        this.r = 17;
                                                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                            }
                                                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                            h0Var = h0.this;
                                                                            th = Result.exceptionOrNull-impl(obj2);
                                                                            if (th != null) {
                                                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                                if (th instanceof CancellationException) {
                                                                                    cancellationException = (CancellationException) th;
                                                                                } else {
                                                                                    cancellationException = null;
                                                                                }
                                                                                if (cancellationException == null) {
                                                                                    th.getLocalizedMessage();
                                                                                    if (th instanceof CustomError) {
                                                                                        customError = (CustomError) th;
                                                                                    } else {
                                                                                        customError = null;
                                                                                    }
                                                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                        gVar2 = h0Var._routeToLoginEvent;
                                                                                        unit2 = Unit.INSTANCE;
                                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                        this.j = obj2;
                                                                                        this.k = h0Var;
                                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                        this.n = null;
                                                                                        this.o = null;
                                                                                        this.p = null;
                                                                                        this.q = z ? 1 : 0;
                                                                                        this.r = 18;
                                                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                            obj5 = obj2;
                                                                                            h0Var3 = h0Var;
                                                                                            h0Var = h0Var3;
                                                                                            obj2 = obj5;
                                                                                            obj3 = null;
                                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                                        }
                                                                                    } else {
                                                                                        if (customError instanceof SessionExpiredError) {
                                                                                        }
                                                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                        gVar = h0Var._routeToLoginEvent;
                                                                                        unit = Unit.INSTANCE;
                                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                        this.j = obj2;
                                                                                        this.k = h0Var;
                                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                        obj3 = null;
                                                                                        this.n = null;
                                                                                        this.o = null;
                                                                                        this.p = null;
                                                                                        this.q = 0;
                                                                                        this.r = 19;
                                                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                            obj4 = obj2;
                                                                                            h0Var2 = h0Var;
                                                                                            h0Var = h0Var2;
                                                                                            obj2 = obj4;
                                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                break;
                                                                            }
                                                                            return Result.box-impl(obj2);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 5:
                        i = this.q;
                        d0Var = (ln0.d0) this.p;
                        numBoxInt = (Integer) this.o;
                        myExpItem4 = (MyExpItem) this.n;
                        myExpItem3 = (MyExpItem) this.m;
                        myExpItem2 = (MyExpItem) this.l;
                        p0Var2 = (kotlinx.coroutines.p0) this.k;
                        h0Var5 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objC = obj;
                        d0Var.setValue(objC);
                        d0Var2 = h0Var5._qrCodePopupDisplayModel;
                        il.y redemptionStatusUseCase15 = h0Var5.fulfillmentUseCaseManager.getRedemptionStatusUseCase();
                        String str1119 = h0Var5.transactionId;
                        boolean zBooleanValue11 = ((Boolean) h0Var5._isShowTxnIdInPopup.getValue()).booleanValue();
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var2;
                        this.q = i;
                        this.r = 6;
                        objB = redemptionStatusUseCase15.b(str1119, zBooleanValue11, this);
                        if (objB == coroutine_suspended) {
                            d0Var2.setValue(objB);
                            d0Var3 = h0Var5._alertMessageFlow;
                            il.c myExpAlertMessageUseCase6 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                            String str11110 = h0Var5.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var3;
                            this.q = i;
                            this.r = 7;
                            objA3 = myExpAlertMessageUseCase6.a(str11110, this);
                            if (objA3 != coroutine_suspended) {
                                d0Var3.setValue(objA3);
                                d0Var4 = h0Var5._pickUpStatusFlow;
                                il.e myExperienceDetailUseCase14 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var4;
                                this.q = i;
                                this.r = 8;
                                objC2 = myExperienceDetailUseCase14.c(myExpItem2, this);
                                if (objC2 == coroutine_suspended) {
                                    d0Var4.setValue(objC2);
                                    d0Var5 = h0Var5._noteSectionDisplayModel;
                                    il.i myExperienceNoteSectionUseCase6 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                    String str11111 = h0Var5.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var5;
                                    this.q = i;
                                    this.r = 9;
                                    objA4 = myExperienceNoteSectionUseCase6.a(str11111, this);
                                    if (objA4 != coroutine_suspended) {
                                        d0Var5.setValue(objA4);
                                        d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                        il.u prepareFoodSectionUseCase6 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                        String str11112 = h0Var5.transactionId;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var5;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        this.l = myExpItem2;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                        this.p = d0Var6;
                                        this.q = i;
                                        this.r = 10;
                                        objA5 = prepareFoodSectionUseCase6.a(str11112, this);
                                        if (objA5 == coroutine_suspended) {
                                            num = numBoxInt;
                                            myExpItem5 = myExpItem4;
                                            myExpItem6 = myExpItem3;
                                            myExpItem7 = myExpItem2;
                                            p0Var3 = p0Var2;
                                            h0Var6 = h0Var5;
                                            d0Var6.setValue(objA5);
                                            d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = myExpItem7;
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = d0Var7;
                                            this.q = i;
                                            this.r = 11;
                                            objM0 = h0Var6.M0(myExpItem7, this);
                                            if (objM0 != coroutine_suspended) {
                                                d0Var7.setValue(objM0);
                                                d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                                il.e myExperienceDetailUseCase15 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                                il.a0 translationUseCase6 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = d0Var8;
                                                this.q = i;
                                                this.r = 12;
                                                objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase15, translationUseCase6, this);
                                                if (objD1 == coroutine_suspended) {
                                                    d0Var8.setValue(objD1);
                                                    d0Var9 = h0Var6._serveMethodDisplayModel;
                                                    il.k myExperienceServeMethodUseCase6 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                    String str11113 = h0Var6.transactionId;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = d0Var9;
                                                    this.q = i;
                                                    this.r = 13;
                                                    objA6 = myExperienceServeMethodUseCase6.a(str11113, this);
                                                    if (objA6 != coroutine_suspended) {
                                                        d0Var9.setValue(objA6);
                                                        d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                        il.g myExperienceMyOrderSectionUseCase6 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                        String str11114 = h0Var6.transactionId;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = d0Var10;
                                                        this.q = i;
                                                        this.r = 14;
                                                        objB2 = myExperienceMyOrderSectionUseCase6.b(str11114, this);
                                                        if (objB2 == coroutine_suspended) {
                                                            d0Var10.setValue(objB2);
                                                            if (h0Var6.isNotificationPermissionDialogPop) {
                                                                h0Var6.isNotificationPermissionDialogPop = true;
                                                                gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                                unit4 = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var6;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                this.p = null;
                                                                this.q = i;
                                                                this.r = 15;
                                                                if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                    num2 = num;
                                                                    myExpItem8 = myExpItem5;
                                                                    myExpItem9 = myExpItem6;
                                                                    myExpItem10 = myExpItem7;
                                                                    p0Var4 = p0Var3;
                                                                    h0Var7 = h0Var6;
                                                                    Integer num13 = num2;
                                                                    int i12 = i;
                                                                    h0Var8 = h0Var7;
                                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var8;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num13);
                                                                    this.q = i12;
                                                                    this.r = 17;
                                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                        }
                                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                        h0Var = h0.this;
                                                                        th = Result.exceptionOrNull-impl(obj2);
                                                                        if (th != null) {
                                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                            if (th instanceof CancellationException) {
                                                                                cancellationException = (CancellationException) th;
                                                                            } else {
                                                                                cancellationException = null;
                                                                            }
                                                                            if (cancellationException == null) {
                                                                                th.getLocalizedMessage();
                                                                                if (th instanceof CustomError) {
                                                                                    customError = (CustomError) th;
                                                                                } else {
                                                                                    customError = null;
                                                                                }
                                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                                    unit2 = Unit.INSTANCE;
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = obj2;
                                                                                    this.k = h0Var;
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                    this.n = null;
                                                                                    this.o = null;
                                                                                    this.p = null;
                                                                                    this.q = z ? 1 : 0;
                                                                                    this.r = 18;
                                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                        obj5 = obj2;
                                                                                        h0Var3 = h0Var;
                                                                                        h0Var = h0Var3;
                                                                                        obj2 = obj5;
                                                                                        obj3 = null;
                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                    }
                                                                                } else {
                                                                                    if (customError instanceof SessionExpiredError) {
                                                                                    }
                                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                    gVar = h0Var._routeToLoginEvent;
                                                                                    unit = Unit.INSTANCE;
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = obj2;
                                                                                    this.k = h0Var;
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                    obj3 = null;
                                                                                    this.n = null;
                                                                                    this.o = null;
                                                                                    this.p = null;
                                                                                    this.q = 0;
                                                                                    this.r = 19;
                                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                        obj4 = obj2;
                                                                                        h0Var2 = h0Var;
                                                                                        h0Var = h0Var2;
                                                                                        obj2 = obj4;
                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        }
                                                                        return Result.box-impl(obj2);
                                                                    }
                                                                }
                                                            } else {
                                                                gVar3 = h0Var6._checkPermissionEvent;
                                                                unit3 = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var6;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                                this.p = null;
                                                                this.q = i;
                                                                this.r = 16;
                                                                if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                    num2 = num;
                                                                    myExpItem8 = myExpItem5;
                                                                    myExpItem9 = myExpItem6;
                                                                    myExpItem10 = myExpItem7;
                                                                    p0Var4 = p0Var3;
                                                                    h0Var7 = h0Var6;
                                                                    Integer num14 = num2;
                                                                    int i13 = i;
                                                                    h0Var8 = h0Var7;
                                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = h0Var8;
                                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                    this.o = SpillingKt.nullOutSpilledVariable(num14);
                                                                    this.q = i13;
                                                                    this.r = 17;
                                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                        }
                                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                        h0Var = h0.this;
                                                                        th = Result.exceptionOrNull-impl(obj2);
                                                                        if (th != null) {
                                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                            if (th instanceof CancellationException) {
                                                                                cancellationException = (CancellationException) th;
                                                                            } else {
                                                                                cancellationException = null;
                                                                            }
                                                                            if (cancellationException == null) {
                                                                                th.getLocalizedMessage();
                                                                                if (th instanceof CustomError) {
                                                                                    customError = (CustomError) th;
                                                                                } else {
                                                                                    customError = null;
                                                                                }
                                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                                    unit2 = Unit.INSTANCE;
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = obj2;
                                                                                    this.k = h0Var;
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                    this.n = null;
                                                                                    this.o = null;
                                                                                    this.p = null;
                                                                                    this.q = z ? 1 : 0;
                                                                                    this.r = 18;
                                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                        obj5 = obj2;
                                                                                        h0Var3 = h0Var;
                                                                                        h0Var = h0Var3;
                                                                                        obj2 = obj5;
                                                                                        obj3 = null;
                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                    }
                                                                                } else {
                                                                                    if (customError instanceof SessionExpiredError) {
                                                                                    }
                                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                    gVar = h0Var._routeToLoginEvent;
                                                                                    unit = Unit.INSTANCE;
                                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                    this.j = obj2;
                                                                                    this.k = h0Var;
                                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                    obj3 = null;
                                                                                    this.n = null;
                                                                                    this.o = null;
                                                                                    this.p = null;
                                                                                    this.q = 0;
                                                                                    this.r = 19;
                                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                        obj4 = obj2;
                                                                                        h0Var2 = h0Var;
                                                                                        h0Var = h0Var2;
                                                                                        obj2 = obj4;
                                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            break;
                                                                        }
                                                                        return Result.box-impl(obj2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 6:
                        i = this.q;
                        d0Var2 = (ln0.d0) this.p;
                        numBoxInt = (Integer) this.o;
                        myExpItem4 = (MyExpItem) this.n;
                        myExpItem3 = (MyExpItem) this.m;
                        myExpItem2 = (MyExpItem) this.l;
                        p0Var2 = (kotlinx.coroutines.p0) this.k;
                        h0Var5 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objB = obj;
                        d0Var2.setValue(objB);
                        d0Var3 = h0Var5._alertMessageFlow;
                        il.c myExpAlertMessageUseCase7 = h0Var5.fulfillmentUseCaseManager.getMyExpAlertMessageUseCase();
                        String str11115 = h0Var5.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var3;
                        this.q = i;
                        this.r = 7;
                        objA3 = myExpAlertMessageUseCase7.a(str11115, this);
                        if (objA3 != coroutine_suspended) {
                            d0Var3.setValue(objA3);
                            d0Var4 = h0Var5._pickUpStatusFlow;
                            il.e myExperienceDetailUseCase16 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var4;
                            this.q = i;
                            this.r = 8;
                            objC2 = myExperienceDetailUseCase16.c(myExpItem2, this);
                            if (objC2 == coroutine_suspended) {
                                d0Var4.setValue(objC2);
                                d0Var5 = h0Var5._noteSectionDisplayModel;
                                il.i myExperienceNoteSectionUseCase7 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                                String str11116 = h0Var5.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var5;
                                this.q = i;
                                this.r = 9;
                                objA4 = myExperienceNoteSectionUseCase7.a(str11116, this);
                                if (objA4 != coroutine_suspended) {
                                    d0Var5.setValue(objA4);
                                    d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                    il.u prepareFoodSectionUseCase7 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                    String str11117 = h0Var5.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var5;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                    this.l = myExpItem2;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                    this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                    this.p = d0Var6;
                                    this.q = i;
                                    this.r = 10;
                                    objA5 = prepareFoodSectionUseCase7.a(str11117, this);
                                    if (objA5 == coroutine_suspended) {
                                        num = numBoxInt;
                                        myExpItem5 = myExpItem4;
                                        myExpItem6 = myExpItem3;
                                        myExpItem7 = myExpItem2;
                                        p0Var3 = p0Var2;
                                        h0Var6 = h0Var5;
                                        d0Var6.setValue(objA5);
                                        d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = myExpItem7;
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = d0Var7;
                                        this.q = i;
                                        this.r = 11;
                                        objM0 = h0Var6.M0(myExpItem7, this);
                                        if (objM0 != coroutine_suspended) {
                                            d0Var7.setValue(objM0);
                                            d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                            il.e myExperienceDetailUseCase17 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                            il.a0 translationUseCase7 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = d0Var8;
                                            this.q = i;
                                            this.r = 12;
                                            objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase17, translationUseCase7, this);
                                            if (objD1 == coroutine_suspended) {
                                                d0Var8.setValue(objD1);
                                                d0Var9 = h0Var6._serveMethodDisplayModel;
                                                il.k myExperienceServeMethodUseCase7 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                                String str11118 = h0Var6.transactionId;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = d0Var9;
                                                this.q = i;
                                                this.r = 13;
                                                objA6 = myExperienceServeMethodUseCase7.a(str11118, this);
                                                if (objA6 != coroutine_suspended) {
                                                    d0Var9.setValue(objA6);
                                                    d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                    il.g myExperienceMyOrderSectionUseCase7 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                    String str11119 = h0Var6.transactionId;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = d0Var10;
                                                    this.q = i;
                                                    this.r = 14;
                                                    objB2 = myExperienceMyOrderSectionUseCase7.b(str11119, this);
                                                    if (objB2 == coroutine_suspended) {
                                                        d0Var10.setValue(objB2);
                                                        if (h0Var6.isNotificationPermissionDialogPop) {
                                                            h0Var6.isNotificationPermissionDialogPop = true;
                                                            gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                            unit4 = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = null;
                                                            this.q = i;
                                                            this.r = 15;
                                                            if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                                num2 = num;
                                                                myExpItem8 = myExpItem5;
                                                                myExpItem9 = myExpItem6;
                                                                myExpItem10 = myExpItem7;
                                                                p0Var4 = p0Var3;
                                                                h0Var7 = h0Var6;
                                                                Integer num15 = num2;
                                                                int i14 = i;
                                                                h0Var8 = h0Var7;
                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var8;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num15);
                                                                this.q = i14;
                                                                this.r = 17;
                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                    }
                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                    h0Var = h0.this;
                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                    if (th != null) {
                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                        if (th instanceof CancellationException) {
                                                                            cancellationException = (CancellationException) th;
                                                                        } else {
                                                                            cancellationException = null;
                                                                        }
                                                                        if (cancellationException == null) {
                                                                            th.getLocalizedMessage();
                                                                            if (th instanceof CustomError) {
                                                                                customError = (CustomError) th;
                                                                            } else {
                                                                                customError = null;
                                                                            }
                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                unit2 = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = obj2;
                                                                                this.k = h0Var;
                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                this.n = null;
                                                                                this.o = null;
                                                                                this.p = null;
                                                                                this.q = z ? 1 : 0;
                                                                                this.r = 18;
                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                    obj5 = obj2;
                                                                                    h0Var3 = h0Var;
                                                                                    h0Var = h0Var3;
                                                                                    obj2 = obj5;
                                                                                    obj3 = null;
                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                }
                                                                            } else {
                                                                                if (customError instanceof SessionExpiredError) {
                                                                                }
                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                unit = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = obj2;
                                                                                this.k = h0Var;
                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                obj3 = null;
                                                                                this.n = null;
                                                                                this.o = null;
                                                                                this.p = null;
                                                                                this.q = 0;
                                                                                this.r = 19;
                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                    obj4 = obj2;
                                                                                    h0Var2 = h0Var;
                                                                                    h0Var = h0Var2;
                                                                                    obj2 = obj4;
                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                    return Result.box-impl(obj2);
                                                                }
                                                            }
                                                        } else {
                                                            gVar3 = h0Var6._checkPermissionEvent;
                                                            unit3 = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var6;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                                            this.p = null;
                                                            this.q = i;
                                                            this.r = 16;
                                                            if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                                num2 = num;
                                                                myExpItem8 = myExpItem5;
                                                                myExpItem9 = myExpItem6;
                                                                myExpItem10 = myExpItem7;
                                                                p0Var4 = p0Var3;
                                                                h0Var7 = h0Var6;
                                                                Integer num16 = num2;
                                                                int i15 = i;
                                                                h0Var8 = h0Var7;
                                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                                h0Var8._emptyViewState.setValue((Object) null);
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = h0Var8;
                                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                                this.o = SpillingKt.nullOutSpilledVariable(num16);
                                                                this.q = i15;
                                                                this.r = 17;
                                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                    }
                                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                    h0Var = h0.this;
                                                                    th = Result.exceptionOrNull-impl(obj2);
                                                                    if (th != null) {
                                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                        if (th instanceof CancellationException) {
                                                                            cancellationException = (CancellationException) th;
                                                                        } else {
                                                                            cancellationException = null;
                                                                        }
                                                                        if (cancellationException == null) {
                                                                            th.getLocalizedMessage();
                                                                            if (th instanceof CustomError) {
                                                                                customError = (CustomError) th;
                                                                            } else {
                                                                                customError = null;
                                                                            }
                                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                                unit2 = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = obj2;
                                                                                this.k = h0Var;
                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                this.n = null;
                                                                                this.o = null;
                                                                                this.p = null;
                                                                                this.q = z ? 1 : 0;
                                                                                this.r = 18;
                                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                    obj5 = obj2;
                                                                                    h0Var3 = h0Var;
                                                                                    h0Var = h0Var3;
                                                                                    obj2 = obj5;
                                                                                    obj3 = null;
                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                }
                                                                            } else {
                                                                                if (customError instanceof SessionExpiredError) {
                                                                                }
                                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                                gVar = h0Var._routeToLoginEvent;
                                                                                unit = Unit.INSTANCE;
                                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                                this.j = obj2;
                                                                                this.k = h0Var;
                                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                                obj3 = null;
                                                                                this.n = null;
                                                                                this.o = null;
                                                                                this.p = null;
                                                                                this.q = 0;
                                                                                this.r = 19;
                                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                    obj4 = obj2;
                                                                                    h0Var2 = h0Var;
                                                                                    h0Var = h0Var2;
                                                                                    obj2 = obj4;
                                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                    return Result.box-impl(obj2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 7:
                        i = this.q;
                        d0Var3 = (ln0.d0) this.p;
                        numBoxInt = (Integer) this.o;
                        myExpItem4 = (MyExpItem) this.n;
                        myExpItem3 = (MyExpItem) this.m;
                        myExpItem2 = (MyExpItem) this.l;
                        p0Var2 = (kotlinx.coroutines.p0) this.k;
                        h0Var5 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objA3 = obj;
                        d0Var3.setValue(objA3);
                        d0Var4 = h0Var5._pickUpStatusFlow;
                        il.e myExperienceDetailUseCase18 = h0Var5.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var4;
                        this.q = i;
                        this.r = 8;
                        objC2 = myExperienceDetailUseCase18.c(myExpItem2, this);
                        if (objC2 == coroutine_suspended) {
                            d0Var4.setValue(objC2);
                            d0Var5 = h0Var5._noteSectionDisplayModel;
                            il.i myExperienceNoteSectionUseCase8 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                            String str111110 = h0Var5.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var5;
                            this.q = i;
                            this.r = 9;
                            objA4 = myExperienceNoteSectionUseCase8.a(str111110, this);
                            if (objA4 != coroutine_suspended) {
                                d0Var5.setValue(objA4);
                                d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                                il.u prepareFoodSectionUseCase8 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                                String str111111 = h0Var5.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var5;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = myExpItem2;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                                this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                                this.p = d0Var6;
                                this.q = i;
                                this.r = 10;
                                objA5 = prepareFoodSectionUseCase8.a(str111111, this);
                                if (objA5 == coroutine_suspended) {
                                    num = numBoxInt;
                                    myExpItem5 = myExpItem4;
                                    myExpItem6 = myExpItem3;
                                    myExpItem7 = myExpItem2;
                                    p0Var3 = p0Var2;
                                    h0Var6 = h0Var5;
                                    d0Var6.setValue(objA5);
                                    d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = myExpItem7;
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = d0Var7;
                                    this.q = i;
                                    this.r = 11;
                                    objM0 = h0Var6.M0(myExpItem7, this);
                                    if (objM0 != coroutine_suspended) {
                                        d0Var7.setValue(objM0);
                                        d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                        il.e myExperienceDetailUseCase19 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                        il.a0 translationUseCase8 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = d0Var8;
                                        this.q = i;
                                        this.r = 12;
                                        objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase19, translationUseCase8, this);
                                        if (objD1 == coroutine_suspended) {
                                            d0Var8.setValue(objD1);
                                            d0Var9 = h0Var6._serveMethodDisplayModel;
                                            il.k myExperienceServeMethodUseCase8 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                            String str111112 = h0Var6.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = d0Var9;
                                            this.q = i;
                                            this.r = 13;
                                            objA6 = myExperienceServeMethodUseCase8.a(str111112, this);
                                            if (objA6 != coroutine_suspended) {
                                                d0Var9.setValue(objA6);
                                                d0Var10 = h0Var6._myOrderItemDisplayModel;
                                                il.g myExperienceMyOrderSectionUseCase8 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                                String str111113 = h0Var6.transactionId;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = d0Var10;
                                                this.q = i;
                                                this.r = 14;
                                                objB2 = myExperienceMyOrderSectionUseCase8.b(str111113, this);
                                                if (objB2 == coroutine_suspended) {
                                                    d0Var10.setValue(objB2);
                                                    if (h0Var6.isNotificationPermissionDialogPop) {
                                                        h0Var6.isNotificationPermissionDialogPop = true;
                                                        gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                        unit4 = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = null;
                                                        this.q = i;
                                                        this.r = 15;
                                                        if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                            num2 = num;
                                                            myExpItem8 = myExpItem5;
                                                            myExpItem9 = myExpItem6;
                                                            myExpItem10 = myExpItem7;
                                                            p0Var4 = p0Var3;
                                                            h0Var7 = h0Var6;
                                                            Integer num17 = num2;
                                                            int i16 = i;
                                                            h0Var8 = h0Var7;
                                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                            h0Var8._emptyViewState.setValue((Object) null);
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var8;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num17);
                                                            this.q = i16;
                                                            this.r = 17;
                                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                }
                                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                h0Var = h0.this;
                                                                th = Result.exceptionOrNull-impl(obj2);
                                                                if (th != null) {
                                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                    if (th instanceof CancellationException) {
                                                                        cancellationException = (CancellationException) th;
                                                                    } else {
                                                                        cancellationException = null;
                                                                    }
                                                                    if (cancellationException == null) {
                                                                        th.getLocalizedMessage();
                                                                        if (th instanceof CustomError) {
                                                                            customError = (CustomError) th;
                                                                        } else {
                                                                            customError = null;
                                                                        }
                                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                            gVar2 = h0Var._routeToLoginEvent;
                                                                            unit2 = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = obj2;
                                                                            this.k = h0Var;
                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                            this.n = null;
                                                                            this.o = null;
                                                                            this.p = null;
                                                                            this.q = z ? 1 : 0;
                                                                            this.r = 18;
                                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                obj5 = obj2;
                                                                                h0Var3 = h0Var;
                                                                                h0Var = h0Var3;
                                                                                obj2 = obj5;
                                                                                obj3 = null;
                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                            }
                                                                        } else {
                                                                            if (customError instanceof SessionExpiredError) {
                                                                            }
                                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                            gVar = h0Var._routeToLoginEvent;
                                                                            unit = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = obj2;
                                                                            this.k = h0Var;
                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                            obj3 = null;
                                                                            this.n = null;
                                                                            this.o = null;
                                                                            this.p = null;
                                                                            this.q = 0;
                                                                            this.r = 19;
                                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                obj4 = obj2;
                                                                                h0Var2 = h0Var;
                                                                                h0Var = h0Var2;
                                                                                obj2 = obj4;
                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                return Result.box-impl(obj2);
                                                            }
                                                        }
                                                    } else {
                                                        gVar3 = h0Var6._checkPermissionEvent;
                                                        unit3 = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var6;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                                        this.p = null;
                                                        this.q = i;
                                                        this.r = 16;
                                                        if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                            num2 = num;
                                                            myExpItem8 = myExpItem5;
                                                            myExpItem9 = myExpItem6;
                                                            myExpItem10 = myExpItem7;
                                                            p0Var4 = p0Var3;
                                                            h0Var7 = h0Var6;
                                                            Integer num18 = num2;
                                                            int i17 = i;
                                                            h0Var8 = h0Var7;
                                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                            h0Var8._emptyViewState.setValue((Object) null);
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = h0Var8;
                                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                            this.o = SpillingKt.nullOutSpilledVariable(num18);
                                                            this.q = i17;
                                                            this.r = 17;
                                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                                }
                                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                                h0Var = h0.this;
                                                                th = Result.exceptionOrNull-impl(obj2);
                                                                if (th != null) {
                                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                    if (th instanceof CancellationException) {
                                                                        cancellationException = (CancellationException) th;
                                                                    } else {
                                                                        cancellationException = null;
                                                                    }
                                                                    if (cancellationException == null) {
                                                                        th.getLocalizedMessage();
                                                                        if (th instanceof CustomError) {
                                                                            customError = (CustomError) th;
                                                                        } else {
                                                                            customError = null;
                                                                        }
                                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                            gVar2 = h0Var._routeToLoginEvent;
                                                                            unit2 = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = obj2;
                                                                            this.k = h0Var;
                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                            this.n = null;
                                                                            this.o = null;
                                                                            this.p = null;
                                                                            this.q = z ? 1 : 0;
                                                                            this.r = 18;
                                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                                obj5 = obj2;
                                                                                h0Var3 = h0Var;
                                                                                h0Var = h0Var3;
                                                                                obj2 = obj5;
                                                                                obj3 = null;
                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                            }
                                                                        } else {
                                                                            if (customError instanceof SessionExpiredError) {
                                                                            }
                                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                            gVar = h0Var._routeToLoginEvent;
                                                                            unit = Unit.INSTANCE;
                                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                            this.j = obj2;
                                                                            this.k = h0Var;
                                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                            obj3 = null;
                                                                            this.n = null;
                                                                            this.o = null;
                                                                            this.p = null;
                                                                            this.q = 0;
                                                                            this.r = 19;
                                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                                obj4 = obj2;
                                                                                h0Var2 = h0Var;
                                                                                h0Var = h0Var2;
                                                                                obj2 = obj4;
                                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                return Result.box-impl(obj2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 8:
                        i = this.q;
                        d0Var4 = (ln0.d0) this.p;
                        numBoxInt = (Integer) this.o;
                        myExpItem4 = (MyExpItem) this.n;
                        myExpItem3 = (MyExpItem) this.m;
                        myExpItem2 = (MyExpItem) this.l;
                        p0Var2 = (kotlinx.coroutines.p0) this.k;
                        h0Var5 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objC2 = obj;
                        d0Var4.setValue(objC2);
                        d0Var5 = h0Var5._noteSectionDisplayModel;
                        il.i myExperienceNoteSectionUseCase9 = h0Var5.fulfillmentUseCaseManager.getMyExperienceNoteSectionUseCase();
                        String str111114 = h0Var5.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var5;
                        this.q = i;
                        this.r = 9;
                        objA4 = myExperienceNoteSectionUseCase9.a(str111114, this);
                        if (objA4 != coroutine_suspended) {
                            d0Var5.setValue(objA4);
                            d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                            il.u prepareFoodSectionUseCase9 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                            String str111115 = h0Var5.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var5;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = myExpItem2;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                            this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                            this.p = d0Var6;
                            this.q = i;
                            this.r = 10;
                            objA5 = prepareFoodSectionUseCase9.a(str111115, this);
                            if (objA5 == coroutine_suspended) {
                                num = numBoxInt;
                                myExpItem5 = myExpItem4;
                                myExpItem6 = myExpItem3;
                                myExpItem7 = myExpItem2;
                                p0Var3 = p0Var2;
                                h0Var6 = h0Var5;
                                d0Var6.setValue(objA5);
                                d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = myExpItem7;
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = d0Var7;
                                this.q = i;
                                this.r = 11;
                                objM0 = h0Var6.M0(myExpItem7, this);
                                if (objM0 != coroutine_suspended) {
                                    d0Var7.setValue(objM0);
                                    d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                    il.e myExperienceDetailUseCase110 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                    il.a0 translationUseCase9 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = d0Var8;
                                    this.q = i;
                                    this.r = 12;
                                    objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase110, translationUseCase9, this);
                                    if (objD1 == coroutine_suspended) {
                                        d0Var8.setValue(objD1);
                                        d0Var9 = h0Var6._serveMethodDisplayModel;
                                        il.k myExperienceServeMethodUseCase9 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                        String str111116 = h0Var6.transactionId;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = d0Var9;
                                        this.q = i;
                                        this.r = 13;
                                        objA6 = myExperienceServeMethodUseCase9.a(str111116, this);
                                        if (objA6 != coroutine_suspended) {
                                            d0Var9.setValue(objA6);
                                            d0Var10 = h0Var6._myOrderItemDisplayModel;
                                            il.g myExperienceMyOrderSectionUseCase9 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                            String str111117 = h0Var6.transactionId;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = d0Var10;
                                            this.q = i;
                                            this.r = 14;
                                            objB2 = myExperienceMyOrderSectionUseCase9.b(str111117, this);
                                            if (objB2 == coroutine_suspended) {
                                                d0Var10.setValue(objB2);
                                                if (h0Var6.isNotificationPermissionDialogPop) {
                                                    h0Var6.isNotificationPermissionDialogPop = true;
                                                    gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                    unit4 = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = null;
                                                    this.q = i;
                                                    this.r = 15;
                                                    if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                        num2 = num;
                                                        myExpItem8 = myExpItem5;
                                                        myExpItem9 = myExpItem6;
                                                        myExpItem10 = myExpItem7;
                                                        p0Var4 = p0Var3;
                                                        h0Var7 = h0Var6;
                                                        Integer num19 = num2;
                                                        int i18 = i;
                                                        h0Var8 = h0Var7;
                                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                        h0Var8._emptyViewState.setValue((Object) null);
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var8;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num19);
                                                        this.q = i18;
                                                        this.r = 17;
                                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                            }
                                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                            h0Var = h0.this;
                                                            th = Result.exceptionOrNull-impl(obj2);
                                                            if (th != null) {
                                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                if (th instanceof CancellationException) {
                                                                    cancellationException = (CancellationException) th;
                                                                } else {
                                                                    cancellationException = null;
                                                                }
                                                                if (cancellationException == null) {
                                                                    th.getLocalizedMessage();
                                                                    if (th instanceof CustomError) {
                                                                        customError = (CustomError) th;
                                                                    } else {
                                                                        customError = null;
                                                                    }
                                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                        gVar2 = h0Var._routeToLoginEvent;
                                                                        unit2 = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = obj2;
                                                                        this.k = h0Var;
                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                        this.n = null;
                                                                        this.o = null;
                                                                        this.p = null;
                                                                        this.q = z ? 1 : 0;
                                                                        this.r = 18;
                                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                            obj5 = obj2;
                                                                            h0Var3 = h0Var;
                                                                            h0Var = h0Var3;
                                                                            obj2 = obj5;
                                                                            obj3 = null;
                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                        }
                                                                    } else {
                                                                        if (customError instanceof SessionExpiredError) {
                                                                        }
                                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                        gVar = h0Var._routeToLoginEvent;
                                                                        unit = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = obj2;
                                                                        this.k = h0Var;
                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                        obj3 = null;
                                                                        this.n = null;
                                                                        this.o = null;
                                                                        this.p = null;
                                                                        this.q = 0;
                                                                        this.r = 19;
                                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                                            obj4 = obj2;
                                                                            h0Var2 = h0Var;
                                                                            h0Var = h0Var2;
                                                                            obj2 = obj4;
                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            return Result.box-impl(obj2);
                                                        }
                                                    }
                                                } else {
                                                    gVar3 = h0Var6._checkPermissionEvent;
                                                    unit3 = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var6;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                                    this.p = null;
                                                    this.q = i;
                                                    this.r = 16;
                                                    if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                        num2 = num;
                                                        myExpItem8 = myExpItem5;
                                                        myExpItem9 = myExpItem6;
                                                        myExpItem10 = myExpItem7;
                                                        p0Var4 = p0Var3;
                                                        h0Var7 = h0Var6;
                                                        Integer num110 = num2;
                                                        int i19 = i;
                                                        h0Var8 = h0Var7;
                                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                        h0Var8._emptyViewState.setValue((Object) null);
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = h0Var8;
                                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                        this.o = SpillingKt.nullOutSpilledVariable(num110);
                                                        this.q = i19;
                                                        this.r = 17;
                                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                            }
                                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                            h0Var = h0.this;
                                                            th = Result.exceptionOrNull-impl(obj2);
                                                            if (th != null) {
                                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                                if (th instanceof CancellationException) {
                                                                    cancellationException = (CancellationException) th;
                                                                } else {
                                                                    cancellationException = null;
                                                                }
                                                                if (cancellationException == null) {
                                                                    th.getLocalizedMessage();
                                                                    if (th instanceof CustomError) {
                                                                        customError = (CustomError) th;
                                                                    } else {
                                                                        customError = null;
                                                                    }
                                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                        gVar2 = h0Var._routeToLoginEvent;
                                                                        unit2 = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = obj2;
                                                                        this.k = h0Var;
                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                        this.n = null;
                                                                        this.o = null;
                                                                        this.p = null;
                                                                        this.q = z ? 1 : 0;
                                                                        this.r = 18;
                                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                            obj5 = obj2;
                                                                            h0Var3 = h0Var;
                                                                            h0Var = h0Var3;
                                                                            obj2 = obj5;
                                                                            obj3 = null;
                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                        }
                                                                    } else {
                                                                        if (customError instanceof SessionExpiredError) {
                                                                        }
                                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                        gVar = h0Var._routeToLoginEvent;
                                                                        unit = Unit.INSTANCE;
                                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                        this.j = obj2;
                                                                        this.k = h0Var;
                                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                        obj3 = null;
                                                                        this.n = null;
                                                                        this.o = null;
                                                                        this.p = null;
                                                                        this.q = 0;
                                                                        this.r = 19;
                                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                                            obj4 = obj2;
                                                                            h0Var2 = h0Var;
                                                                            h0Var = h0Var2;
                                                                            obj2 = obj4;
                                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                            return Result.box-impl(obj2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 9:
                        i = this.q;
                        d0Var5 = (ln0.d0) this.p;
                        numBoxInt = (Integer) this.o;
                        myExpItem4 = (MyExpItem) this.n;
                        myExpItem3 = (MyExpItem) this.m;
                        myExpItem2 = (MyExpItem) this.l;
                        p0Var2 = (kotlinx.coroutines.p0) this.k;
                        h0Var5 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objA4 = obj;
                        d0Var5.setValue(objA4);
                        d0Var6 = h0Var5._prepareFoodSectionDisplayModel;
                        il.u prepareFoodSectionUseCase10 = h0Var5.fulfillmentUseCaseManager.getPrepareFoodSectionUseCase();
                        String str111118 = h0Var5.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var5;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = myExpItem2;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem3);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem4);
                        this.o = SpillingKt.nullOutSpilledVariable(numBoxInt);
                        this.p = d0Var6;
                        this.q = i;
                        this.r = 10;
                        objA5 = prepareFoodSectionUseCase10.a(str111118, this);
                        if (objA5 == coroutine_suspended) {
                            num = numBoxInt;
                            myExpItem5 = myExpItem4;
                            myExpItem6 = myExpItem3;
                            myExpItem7 = myExpItem2;
                            p0Var3 = p0Var2;
                            h0Var6 = h0Var5;
                            d0Var6.setValue(objA5);
                            d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = myExpItem7;
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = d0Var7;
                            this.q = i;
                            this.r = 11;
                            objM0 = h0Var6.M0(myExpItem7, this);
                            if (objM0 != coroutine_suspended) {
                                d0Var7.setValue(objM0);
                                d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                                il.e myExperienceDetailUseCase111 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                                il.a0 translationUseCase10 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = d0Var8;
                                this.q = i;
                                this.r = 12;
                                objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase111, translationUseCase10, this);
                                if (objD1 == coroutine_suspended) {
                                    d0Var8.setValue(objD1);
                                    d0Var9 = h0Var6._serveMethodDisplayModel;
                                    il.k myExperienceServeMethodUseCase10 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                    String str111119 = h0Var6.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = d0Var9;
                                    this.q = i;
                                    this.r = 13;
                                    objA6 = myExperienceServeMethodUseCase10.a(str111119, this);
                                    if (objA6 != coroutine_suspended) {
                                        d0Var9.setValue(objA6);
                                        d0Var10 = h0Var6._myOrderItemDisplayModel;
                                        il.g myExperienceMyOrderSectionUseCase10 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                        String str1111110 = h0Var6.transactionId;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = d0Var10;
                                        this.q = i;
                                        this.r = 14;
                                        objB2 = myExperienceMyOrderSectionUseCase10.b(str1111110, this);
                                        if (objB2 == coroutine_suspended) {
                                            d0Var10.setValue(objB2);
                                            if (h0Var6.isNotificationPermissionDialogPop) {
                                                h0Var6.isNotificationPermissionDialogPop = true;
                                                gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                                unit4 = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = null;
                                                this.q = i;
                                                this.r = 15;
                                                if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                    num2 = num;
                                                    myExpItem8 = myExpItem5;
                                                    myExpItem9 = myExpItem6;
                                                    myExpItem10 = myExpItem7;
                                                    p0Var4 = p0Var3;
                                                    h0Var7 = h0Var6;
                                                    Integer num111 = num2;
                                                    int i110 = i;
                                                    h0Var8 = h0Var7;
                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var8;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num111);
                                                    this.q = i110;
                                                    this.r = 17;
                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                        }
                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                        h0Var = h0.this;
                                                        th = Result.exceptionOrNull-impl(obj2);
                                                        if (th != null) {
                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                            if (th instanceof CancellationException) {
                                                                cancellationException = (CancellationException) th;
                                                            } else {
                                                                cancellationException = null;
                                                            }
                                                            if (cancellationException == null) {
                                                                th.getLocalizedMessage();
                                                                if (th instanceof CustomError) {
                                                                    customError = (CustomError) th;
                                                                } else {
                                                                    customError = null;
                                                                }
                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                    unit2 = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = obj2;
                                                                    this.k = h0Var;
                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                    this.n = null;
                                                                    this.o = null;
                                                                    this.p = null;
                                                                    this.q = z ? 1 : 0;
                                                                    this.r = 18;
                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                        obj5 = obj2;
                                                                        h0Var3 = h0Var;
                                                                        h0Var = h0Var3;
                                                                        obj2 = obj5;
                                                                        obj3 = null;
                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                    }
                                                                } else {
                                                                    if (customError instanceof SessionExpiredError) {
                                                                    }
                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                    gVar = h0Var._routeToLoginEvent;
                                                                    unit = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = obj2;
                                                                    this.k = h0Var;
                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                    obj3 = null;
                                                                    this.n = null;
                                                                    this.o = null;
                                                                    this.p = null;
                                                                    this.q = 0;
                                                                    this.r = 19;
                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                        obj4 = obj2;
                                                                        h0Var2 = h0Var;
                                                                        h0Var = h0Var2;
                                                                        obj2 = obj4;
                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        return Result.box-impl(obj2);
                                                    }
                                                }
                                            } else {
                                                gVar3 = h0Var6._checkPermissionEvent;
                                                unit3 = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var6;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                                this.p = null;
                                                this.q = i;
                                                this.r = 16;
                                                if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                    num2 = num;
                                                    myExpItem8 = myExpItem5;
                                                    myExpItem9 = myExpItem6;
                                                    myExpItem10 = myExpItem7;
                                                    p0Var4 = p0Var3;
                                                    h0Var7 = h0Var6;
                                                    Integer num112 = num2;
                                                    int i111 = i;
                                                    h0Var8 = h0Var7;
                                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                    h0Var8._emptyViewState.setValue((Object) null);
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = h0Var8;
                                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                    this.o = SpillingKt.nullOutSpilledVariable(num112);
                                                    this.q = i111;
                                                    this.r = 17;
                                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                        }
                                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                        h0Var = h0.this;
                                                        th = Result.exceptionOrNull-impl(obj2);
                                                        if (th != null) {
                                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                                            if (th instanceof CancellationException) {
                                                                cancellationException = (CancellationException) th;
                                                            } else {
                                                                cancellationException = null;
                                                            }
                                                            if (cancellationException == null) {
                                                                th.getLocalizedMessage();
                                                                if (th instanceof CustomError) {
                                                                    customError = (CustomError) th;
                                                                } else {
                                                                    customError = null;
                                                                }
                                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                    gVar2 = h0Var._routeToLoginEvent;
                                                                    unit2 = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = obj2;
                                                                    this.k = h0Var;
                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                    this.n = null;
                                                                    this.o = null;
                                                                    this.p = null;
                                                                    this.q = z ? 1 : 0;
                                                                    this.r = 18;
                                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                        obj5 = obj2;
                                                                        h0Var3 = h0Var;
                                                                        h0Var = h0Var3;
                                                                        obj2 = obj5;
                                                                        obj3 = null;
                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                    }
                                                                } else {
                                                                    if (customError instanceof SessionExpiredError) {
                                                                    }
                                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                    gVar = h0Var._routeToLoginEvent;
                                                                    unit = Unit.INSTANCE;
                                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                    this.j = obj2;
                                                                    this.k = h0Var;
                                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                    obj3 = null;
                                                                    this.n = null;
                                                                    this.o = null;
                                                                    this.p = null;
                                                                    this.q = 0;
                                                                    this.r = 19;
                                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                                        obj4 = obj2;
                                                                        h0Var2 = h0Var;
                                                                        h0Var = h0Var2;
                                                                        obj2 = obj4;
                                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        return Result.box-impl(obj2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 10:
                        i = this.q;
                        ln0.d0 d0Var11 = (ln0.d0) this.p;
                        num = (Integer) this.o;
                        myExpItem5 = (MyExpItem) this.n;
                        myExpItem6 = (MyExpItem) this.m;
                        myExpItem7 = (MyExpItem) this.l;
                        p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        d0Var6 = d0Var11;
                        objA5 = obj;
                        d0Var6.setValue(objA5);
                        d0Var7 = h0Var6._fulfillmentLocationDisplayModel;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var6;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.l = myExpItem7;
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                        this.o = SpillingKt.nullOutSpilledVariable(num);
                        this.p = d0Var7;
                        this.q = i;
                        this.r = 11;
                        objM0 = h0Var6.M0(myExpItem7, this);
                        if (objM0 != coroutine_suspended) {
                            d0Var7.setValue(objM0);
                            d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                            il.e myExperienceDetailUseCase112 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                            il.a0 translationUseCase11 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = d0Var8;
                            this.q = i;
                            this.r = 12;
                            objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase112, translationUseCase11, this);
                            if (objD1 == coroutine_suspended) {
                                d0Var8.setValue(objD1);
                                d0Var9 = h0Var6._serveMethodDisplayModel;
                                il.k myExperienceServeMethodUseCase11 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                                String str1111111 = h0Var6.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = d0Var9;
                                this.q = i;
                                this.r = 13;
                                objA6 = myExperienceServeMethodUseCase11.a(str1111111, this);
                                if (objA6 != coroutine_suspended) {
                                    d0Var9.setValue(objA6);
                                    d0Var10 = h0Var6._myOrderItemDisplayModel;
                                    il.g myExperienceMyOrderSectionUseCase11 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                    String str1111112 = h0Var6.transactionId;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = d0Var10;
                                    this.q = i;
                                    this.r = 14;
                                    objB2 = myExperienceMyOrderSectionUseCase11.b(str1111112, this);
                                    if (objB2 == coroutine_suspended) {
                                        d0Var10.setValue(objB2);
                                        if (h0Var6.isNotificationPermissionDialogPop) {
                                            h0Var6.isNotificationPermissionDialogPop = true;
                                            gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                            unit4 = Unit.INSTANCE;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = null;
                                            this.q = i;
                                            this.r = 15;
                                            if (gVar4.o(unit4, this) != coroutine_suspended) {
                                                num2 = num;
                                                myExpItem8 = myExpItem5;
                                                myExpItem9 = myExpItem6;
                                                myExpItem10 = myExpItem7;
                                                p0Var4 = p0Var3;
                                                h0Var7 = h0Var6;
                                                Integer num113 = num2;
                                                int i112 = i;
                                                h0Var8 = h0Var7;
                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                h0Var8._emptyViewState.setValue((Object) null);
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var8;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                this.o = SpillingKt.nullOutSpilledVariable(num113);
                                                this.q = i112;
                                                this.r = 17;
                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                    }
                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                    h0Var = h0.this;
                                                    th = Result.exceptionOrNull-impl(obj2);
                                                    if (th != null) {
                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                        if (th instanceof CancellationException) {
                                                            cancellationException = (CancellationException) th;
                                                        } else {
                                                            cancellationException = null;
                                                        }
                                                        if (cancellationException == null) {
                                                            th.getLocalizedMessage();
                                                            if (th instanceof CustomError) {
                                                                customError = (CustomError) th;
                                                            } else {
                                                                customError = null;
                                                            }
                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                unit2 = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = obj2;
                                                                this.k = h0Var;
                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                this.n = null;
                                                                this.o = null;
                                                                this.p = null;
                                                                this.q = z ? 1 : 0;
                                                                this.r = 18;
                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                    obj5 = obj2;
                                                                    h0Var3 = h0Var;
                                                                    h0Var = h0Var3;
                                                                    obj2 = obj5;
                                                                    obj3 = null;
                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                }
                                                            } else {
                                                                if (customError instanceof SessionExpiredError) {
                                                                }
                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                gVar = h0Var._routeToLoginEvent;
                                                                unit = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = obj2;
                                                                this.k = h0Var;
                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                obj3 = null;
                                                                this.n = null;
                                                                this.o = null;
                                                                this.p = null;
                                                                this.q = 0;
                                                                this.r = 19;
                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                    obj4 = obj2;
                                                                    h0Var2 = h0Var;
                                                                    h0Var = h0Var2;
                                                                    obj2 = obj4;
                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    return Result.box-impl(obj2);
                                                }
                                            }
                                        } else {
                                            gVar3 = h0Var6._checkPermissionEvent;
                                            unit3 = Unit.INSTANCE;
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var6;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                            this.o = SpillingKt.nullOutSpilledVariable(num);
                                            this.p = null;
                                            this.q = i;
                                            this.r = 16;
                                            if (gVar3.o(unit3, this) != coroutine_suspended) {
                                                num2 = num;
                                                myExpItem8 = myExpItem5;
                                                myExpItem9 = myExpItem6;
                                                myExpItem10 = myExpItem7;
                                                p0Var4 = p0Var3;
                                                h0Var7 = h0Var6;
                                                Integer num114 = num2;
                                                int i113 = i;
                                                h0Var8 = h0Var7;
                                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                                h0Var8._emptyViewState.setValue((Object) null);
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = h0Var8;
                                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                                this.o = SpillingKt.nullOutSpilledVariable(num114);
                                                this.q = i113;
                                                this.r = 17;
                                                if (h0Var8.H0(this) == coroutine_suspended) {
                                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                    }
                                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                    h0Var = h0.this;
                                                    th = Result.exceptionOrNull-impl(obj2);
                                                    if (th != null) {
                                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                                        if (th instanceof CancellationException) {
                                                            cancellationException = (CancellationException) th;
                                                        } else {
                                                            cancellationException = null;
                                                        }
                                                        if (cancellationException == null) {
                                                            th.getLocalizedMessage();
                                                            if (th instanceof CustomError) {
                                                                customError = (CustomError) th;
                                                            } else {
                                                                customError = null;
                                                            }
                                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                gVar2 = h0Var._routeToLoginEvent;
                                                                unit2 = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = obj2;
                                                                this.k = h0Var;
                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                this.n = null;
                                                                this.o = null;
                                                                this.p = null;
                                                                this.q = z ? 1 : 0;
                                                                this.r = 18;
                                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                    obj5 = obj2;
                                                                    h0Var3 = h0Var;
                                                                    h0Var = h0Var3;
                                                                    obj2 = obj5;
                                                                    obj3 = null;
                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                }
                                                            } else {
                                                                if (customError instanceof SessionExpiredError) {
                                                                }
                                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                                gVar = h0Var._routeToLoginEvent;
                                                                unit = Unit.INSTANCE;
                                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                                this.j = obj2;
                                                                this.k = h0Var;
                                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                                obj3 = null;
                                                                this.n = null;
                                                                this.o = null;
                                                                this.p = null;
                                                                this.q = 0;
                                                                this.r = 19;
                                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                                    obj4 = obj2;
                                                                    h0Var2 = h0Var;
                                                                    h0Var = h0Var2;
                                                                    obj2 = obj4;
                                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    return Result.box-impl(obj2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 11:
                        i = this.q;
                        d0Var7 = (ln0.d0) this.p;
                        num = (Integer) this.o;
                        myExpItem5 = (MyExpItem) this.n;
                        myExpItem6 = (MyExpItem) this.m;
                        myExpItem7 = (MyExpItem) this.l;
                        p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objM0 = obj;
                        d0Var7.setValue(objM0);
                        d0Var8 = h0Var6._pickupLocationDisplayModelFlow;
                        il.e myExperienceDetailUseCase113 = h0Var6.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
                        il.a0 translationUseCase12 = h0Var6.fulfillmentUseCaseManager.getTranslationUseCase();
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var6;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                        this.o = SpillingKt.nullOutSpilledVariable(num);
                        this.p = d0Var8;
                        this.q = i;
                        this.r = 12;
                        objD1 = h0Var6.d1(myExpItem7, myExperienceDetailUseCase113, translationUseCase12, this);
                        if (objD1 == coroutine_suspended) {
                            d0Var8.setValue(objD1);
                            d0Var9 = h0Var6._serveMethodDisplayModel;
                            il.k myExperienceServeMethodUseCase12 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                            String str1111113 = h0Var6.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = d0Var9;
                            this.q = i;
                            this.r = 13;
                            objA6 = myExperienceServeMethodUseCase12.a(str1111113, this);
                            if (objA6 != coroutine_suspended) {
                                d0Var9.setValue(objA6);
                                d0Var10 = h0Var6._myOrderItemDisplayModel;
                                il.g myExperienceMyOrderSectionUseCase12 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                                String str1111114 = h0Var6.transactionId;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = d0Var10;
                                this.q = i;
                                this.r = 14;
                                objB2 = myExperienceMyOrderSectionUseCase12.b(str1111114, this);
                                if (objB2 == coroutine_suspended) {
                                    d0Var10.setValue(objB2);
                                    if (h0Var6.isNotificationPermissionDialogPop) {
                                        h0Var6.isNotificationPermissionDialogPop = true;
                                        gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                        unit4 = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = null;
                                        this.q = i;
                                        this.r = 15;
                                        if (gVar4.o(unit4, this) != coroutine_suspended) {
                                            num2 = num;
                                            myExpItem8 = myExpItem5;
                                            myExpItem9 = myExpItem6;
                                            myExpItem10 = myExpItem7;
                                            p0Var4 = p0Var3;
                                            h0Var7 = h0Var6;
                                            Integer num115 = num2;
                                            int i114 = i;
                                            h0Var8 = h0Var7;
                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                            h0Var8._emptyViewState.setValue((Object) null);
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var8;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                            this.o = SpillingKt.nullOutSpilledVariable(num115);
                                            this.q = i114;
                                            this.r = 17;
                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                }
                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                h0Var = h0.this;
                                                th = Result.exceptionOrNull-impl(obj2);
                                                if (th != null) {
                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                    if (th instanceof CancellationException) {
                                                        cancellationException = (CancellationException) th;
                                                    } else {
                                                        cancellationException = null;
                                                    }
                                                    if (cancellationException == null) {
                                                        th.getLocalizedMessage();
                                                        if (th instanceof CustomError) {
                                                            customError = (CustomError) th;
                                                        } else {
                                                            customError = null;
                                                        }
                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                            gVar2 = h0Var._routeToLoginEvent;
                                                            unit2 = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = obj2;
                                                            this.k = h0Var;
                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                            this.n = null;
                                                            this.o = null;
                                                            this.p = null;
                                                            this.q = z ? 1 : 0;
                                                            this.r = 18;
                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                obj5 = obj2;
                                                                h0Var3 = h0Var;
                                                                h0Var = h0Var3;
                                                                obj2 = obj5;
                                                                obj3 = null;
                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                            }
                                                        } else {
                                                            if (customError instanceof SessionExpiredError) {
                                                            }
                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                            gVar = h0Var._routeToLoginEvent;
                                                            unit = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = obj2;
                                                            this.k = h0Var;
                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                            obj3 = null;
                                                            this.n = null;
                                                            this.o = null;
                                                            this.p = null;
                                                            this.q = 0;
                                                            this.r = 19;
                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                obj4 = obj2;
                                                                h0Var2 = h0Var;
                                                                h0Var = h0Var2;
                                                                obj2 = obj4;
                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                return Result.box-impl(obj2);
                                            }
                                        }
                                    } else {
                                        gVar3 = h0Var6._checkPermissionEvent;
                                        unit3 = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var6;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                        this.o = SpillingKt.nullOutSpilledVariable(num);
                                        this.p = null;
                                        this.q = i;
                                        this.r = 16;
                                        if (gVar3.o(unit3, this) != coroutine_suspended) {
                                            num2 = num;
                                            myExpItem8 = myExpItem5;
                                            myExpItem9 = myExpItem6;
                                            myExpItem10 = myExpItem7;
                                            p0Var4 = p0Var3;
                                            h0Var7 = h0Var6;
                                            Integer num116 = num2;
                                            int i115 = i;
                                            h0Var8 = h0Var7;
                                            h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                            h0Var8._emptyViewState.setValue((Object) null);
                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                            this.j = h0Var8;
                                            this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                            this.o = SpillingKt.nullOutSpilledVariable(num116);
                                            this.q = i115;
                                            this.r = 17;
                                            if (h0Var8.H0(this) == coroutine_suspended) {
                                                h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                                if (!kl.b.a(h0Var8.applicationContext)) {
                                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                                }
                                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                                h0Var = h0.this;
                                                th = Result.exceptionOrNull-impl(obj2);
                                                if (th != null) {
                                                    h0Var.q1(h0Var.isPendingStatusUpdate);
                                                    if (th instanceof CancellationException) {
                                                        cancellationException = (CancellationException) th;
                                                    } else {
                                                        cancellationException = null;
                                                    }
                                                    if (cancellationException == null) {
                                                        th.getLocalizedMessage();
                                                        if (th instanceof CustomError) {
                                                            customError = (CustomError) th;
                                                        } else {
                                                            customError = null;
                                                        }
                                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                            gVar2 = h0Var._routeToLoginEvent;
                                                            unit2 = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = obj2;
                                                            this.k = h0Var;
                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                            this.n = null;
                                                            this.o = null;
                                                            this.p = null;
                                                            this.q = z ? 1 : 0;
                                                            this.r = 18;
                                                            if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                                obj5 = obj2;
                                                                h0Var3 = h0Var;
                                                                h0Var = h0Var3;
                                                                obj2 = obj5;
                                                                obj3 = null;
                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                            }
                                                        } else {
                                                            if (customError instanceof SessionExpiredError) {
                                                            }
                                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                            gVar = h0Var._routeToLoginEvent;
                                                            unit = Unit.INSTANCE;
                                                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                            this.j = obj2;
                                                            this.k = h0Var;
                                                            this.l = SpillingKt.nullOutSpilledVariable(th);
                                                            this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                            obj3 = null;
                                                            this.n = null;
                                                            this.o = null;
                                                            this.p = null;
                                                            this.q = 0;
                                                            this.r = 19;
                                                            if (gVar.o(unit, this) != coroutine_suspended) {
                                                                obj4 = obj2;
                                                                h0Var2 = h0Var;
                                                                h0Var = h0Var2;
                                                                obj2 = obj4;
                                                                h0Var._analyticTrackingItem.setValue(obj3);
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                return Result.box-impl(obj2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 12:
                        i = this.q;
                        d0Var8 = (ln0.d0) this.p;
                        num = (Integer) this.o;
                        myExpItem5 = (MyExpItem) this.n;
                        myExpItem6 = (MyExpItem) this.m;
                        myExpItem7 = (MyExpItem) this.l;
                        p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objD1 = obj;
                        d0Var8.setValue(objD1);
                        d0Var9 = h0Var6._serveMethodDisplayModel;
                        il.k myExperienceServeMethodUseCase13 = h0Var6.fulfillmentUseCaseManager.getMyExperienceServeMethodUseCase();
                        String str1111115 = h0Var6.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var6;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                        this.o = SpillingKt.nullOutSpilledVariable(num);
                        this.p = d0Var9;
                        this.q = i;
                        this.r = 13;
                        objA6 = myExperienceServeMethodUseCase13.a(str1111115, this);
                        if (objA6 != coroutine_suspended) {
                            d0Var9.setValue(objA6);
                            d0Var10 = h0Var6._myOrderItemDisplayModel;
                            il.g myExperienceMyOrderSectionUseCase13 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                            String str1111116 = h0Var6.transactionId;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = d0Var10;
                            this.q = i;
                            this.r = 14;
                            objB2 = myExperienceMyOrderSectionUseCase13.b(str1111116, this);
                            if (objB2 == coroutine_suspended) {
                                d0Var10.setValue(objB2);
                                if (h0Var6.isNotificationPermissionDialogPop) {
                                    h0Var6.isNotificationPermissionDialogPop = true;
                                    gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                    unit4 = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = null;
                                    this.q = i;
                                    this.r = 15;
                                    if (gVar4.o(unit4, this) != coroutine_suspended) {
                                        num2 = num;
                                        myExpItem8 = myExpItem5;
                                        myExpItem9 = myExpItem6;
                                        myExpItem10 = myExpItem7;
                                        p0Var4 = p0Var3;
                                        h0Var7 = h0Var6;
                                        Integer num117 = num2;
                                        int i116 = i;
                                        h0Var8 = h0Var7;
                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                        h0Var8._emptyViewState.setValue((Object) null);
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var8;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                        this.o = SpillingKt.nullOutSpilledVariable(num117);
                                        this.q = i116;
                                        this.r = 17;
                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                            }
                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                            h0Var = h0.this;
                                            th = Result.exceptionOrNull-impl(obj2);
                                            if (th != null) {
                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                if (th instanceof CancellationException) {
                                                    cancellationException = (CancellationException) th;
                                                } else {
                                                    cancellationException = null;
                                                }
                                                if (cancellationException == null) {
                                                    th.getLocalizedMessage();
                                                    if (th instanceof CustomError) {
                                                        customError = (CustomError) th;
                                                    } else {
                                                        customError = null;
                                                    }
                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                        gVar2 = h0Var._routeToLoginEvent;
                                                        unit2 = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = obj2;
                                                        this.k = h0Var;
                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                        this.n = null;
                                                        this.o = null;
                                                        this.p = null;
                                                        this.q = z ? 1 : 0;
                                                        this.r = 18;
                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                            obj5 = obj2;
                                                            h0Var3 = h0Var;
                                                            h0Var = h0Var3;
                                                            obj2 = obj5;
                                                            obj3 = null;
                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                        }
                                                    } else {
                                                        if (customError instanceof SessionExpiredError) {
                                                        }
                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                        gVar = h0Var._routeToLoginEvent;
                                                        unit = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = obj2;
                                                        this.k = h0Var;
                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                        obj3 = null;
                                                        this.n = null;
                                                        this.o = null;
                                                        this.p = null;
                                                        this.q = 0;
                                                        this.r = 19;
                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                            obj4 = obj2;
                                                            h0Var2 = h0Var;
                                                            h0Var = h0Var2;
                                                            obj2 = obj4;
                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            return Result.box-impl(obj2);
                                        }
                                    }
                                } else {
                                    gVar3 = h0Var6._checkPermissionEvent;
                                    unit3 = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var6;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                    this.o = SpillingKt.nullOutSpilledVariable(num);
                                    this.p = null;
                                    this.q = i;
                                    this.r = 16;
                                    if (gVar3.o(unit3, this) != coroutine_suspended) {
                                        num2 = num;
                                        myExpItem8 = myExpItem5;
                                        myExpItem9 = myExpItem6;
                                        myExpItem10 = myExpItem7;
                                        p0Var4 = p0Var3;
                                        h0Var7 = h0Var6;
                                        Integer num118 = num2;
                                        int i117 = i;
                                        h0Var8 = h0Var7;
                                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                        h0Var8._emptyViewState.setValue((Object) null);
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = h0Var8;
                                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                        this.o = SpillingKt.nullOutSpilledVariable(num118);
                                        this.q = i117;
                                        this.r = 17;
                                        if (h0Var8.H0(this) == coroutine_suspended) {
                                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                            if (!kl.b.a(h0Var8.applicationContext)) {
                                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                            }
                                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                                            h0Var = h0.this;
                                            th = Result.exceptionOrNull-impl(obj2);
                                            if (th != null) {
                                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                                if (th instanceof CancellationException) {
                                                    cancellationException = (CancellationException) th;
                                                } else {
                                                    cancellationException = null;
                                                }
                                                if (cancellationException == null) {
                                                    th.getLocalizedMessage();
                                                    if (th instanceof CustomError) {
                                                        customError = (CustomError) th;
                                                    } else {
                                                        customError = null;
                                                    }
                                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                        gVar2 = h0Var._routeToLoginEvent;
                                                        unit2 = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = obj2;
                                                        this.k = h0Var;
                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                        this.n = null;
                                                        this.o = null;
                                                        this.p = null;
                                                        this.q = z ? 1 : 0;
                                                        this.r = 18;
                                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                            obj5 = obj2;
                                                            h0Var3 = h0Var;
                                                            h0Var = h0Var3;
                                                            obj2 = obj5;
                                                            obj3 = null;
                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                        }
                                                    } else {
                                                        if (customError instanceof SessionExpiredError) {
                                                        }
                                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                        gVar = h0Var._routeToLoginEvent;
                                                        unit = Unit.INSTANCE;
                                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                        this.j = obj2;
                                                        this.k = h0Var;
                                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                        obj3 = null;
                                                        this.n = null;
                                                        this.o = null;
                                                        this.p = null;
                                                        this.q = 0;
                                                        this.r = 19;
                                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                                            obj4 = obj2;
                                                            h0Var2 = h0Var;
                                                            h0Var = h0Var2;
                                                            obj2 = obj4;
                                                            h0Var._analyticTrackingItem.setValue(obj3);
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                            return Result.box-impl(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 13:
                        i = this.q;
                        d0Var9 = (ln0.d0) this.p;
                        num = (Integer) this.o;
                        myExpItem5 = (MyExpItem) this.n;
                        myExpItem6 = (MyExpItem) this.m;
                        myExpItem7 = (MyExpItem) this.l;
                        p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objA6 = obj;
                        d0Var9.setValue(objA6);
                        d0Var10 = h0Var6._myOrderItemDisplayModel;
                        il.g myExperienceMyOrderSectionUseCase14 = h0Var6.fulfillmentUseCaseManager.getMyExperienceMyOrderSectionUseCase();
                        String str1111117 = h0Var6.transactionId;
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var6;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                        this.o = SpillingKt.nullOutSpilledVariable(num);
                        this.p = d0Var10;
                        this.q = i;
                        this.r = 14;
                        objB2 = myExperienceMyOrderSectionUseCase14.b(str1111117, this);
                        if (objB2 == coroutine_suspended) {
                            d0Var10.setValue(objB2);
                            if (h0Var6.isNotificationPermissionDialogPop) {
                                h0Var6.isNotificationPermissionDialogPop = true;
                                gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                                unit4 = Unit.INSTANCE;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = null;
                                this.q = i;
                                this.r = 15;
                                if (gVar4.o(unit4, this) != coroutine_suspended) {
                                    num2 = num;
                                    myExpItem8 = myExpItem5;
                                    myExpItem9 = myExpItem6;
                                    myExpItem10 = myExpItem7;
                                    p0Var4 = p0Var3;
                                    h0Var7 = h0Var6;
                                    Integer num119 = num2;
                                    int i118 = i;
                                    h0Var8 = h0Var7;
                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                    h0Var8._emptyViewState.setValue((Object) null);
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var8;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                    this.o = SpillingKt.nullOutSpilledVariable(num119);
                                    this.q = i118;
                                    this.r = 17;
                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                        }
                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                        h0Var = h0.this;
                                        th = Result.exceptionOrNull-impl(obj2);
                                        if (th != null) {
                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                            if (th instanceof CancellationException) {
                                                cancellationException = (CancellationException) th;
                                            } else {
                                                cancellationException = null;
                                            }
                                            if (cancellationException == null) {
                                                th.getLocalizedMessage();
                                                if (th instanceof CustomError) {
                                                    customError = (CustomError) th;
                                                } else {
                                                    customError = null;
                                                }
                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                    gVar2 = h0Var._routeToLoginEvent;
                                                    unit2 = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = obj2;
                                                    this.k = h0Var;
                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                    this.n = null;
                                                    this.o = null;
                                                    this.p = null;
                                                    this.q = z ? 1 : 0;
                                                    this.r = 18;
                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                        obj5 = obj2;
                                                        h0Var3 = h0Var;
                                                        h0Var = h0Var3;
                                                        obj2 = obj5;
                                                        obj3 = null;
                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                    }
                                                } else {
                                                    if (customError instanceof SessionExpiredError) {
                                                    }
                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                    gVar = h0Var._routeToLoginEvent;
                                                    unit = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = obj2;
                                                    this.k = h0Var;
                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                    obj3 = null;
                                                    this.n = null;
                                                    this.o = null;
                                                    this.p = null;
                                                    this.q = 0;
                                                    this.r = 19;
                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                        obj4 = obj2;
                                                        h0Var2 = h0Var;
                                                        h0Var = h0Var2;
                                                        obj2 = obj4;
                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        return Result.box-impl(obj2);
                                    }
                                }
                            } else {
                                gVar3 = h0Var6._checkPermissionEvent;
                                unit3 = Unit.INSTANCE;
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var6;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                                this.o = SpillingKt.nullOutSpilledVariable(num);
                                this.p = null;
                                this.q = i;
                                this.r = 16;
                                if (gVar3.o(unit3, this) != coroutine_suspended) {
                                    num2 = num;
                                    myExpItem8 = myExpItem5;
                                    myExpItem9 = myExpItem6;
                                    myExpItem10 = myExpItem7;
                                    p0Var4 = p0Var3;
                                    h0Var7 = h0Var6;
                                    Integer num1110 = num2;
                                    int i119 = i;
                                    h0Var8 = h0Var7;
                                    h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                    h0Var8._emptyViewState.setValue((Object) null);
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = h0Var8;
                                    this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                    this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                    this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                    this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                    this.o = SpillingKt.nullOutSpilledVariable(num1110);
                                    this.q = i119;
                                    this.r = 17;
                                    if (h0Var8.H0(this) == coroutine_suspended) {
                                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                        if (!kl.b.a(h0Var8.applicationContext)) {
                                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                        }
                                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                                        h0Var = h0.this;
                                        th = Result.exceptionOrNull-impl(obj2);
                                        if (th != null) {
                                            h0Var.q1(h0Var.isPendingStatusUpdate);
                                            if (th instanceof CancellationException) {
                                                cancellationException = (CancellationException) th;
                                            } else {
                                                cancellationException = null;
                                            }
                                            if (cancellationException == null) {
                                                th.getLocalizedMessage();
                                                if (th instanceof CustomError) {
                                                    customError = (CustomError) th;
                                                } else {
                                                    customError = null;
                                                }
                                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                    gVar2 = h0Var._routeToLoginEvent;
                                                    unit2 = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = obj2;
                                                    this.k = h0Var;
                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                    this.n = null;
                                                    this.o = null;
                                                    this.p = null;
                                                    this.q = z ? 1 : 0;
                                                    this.r = 18;
                                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                        obj5 = obj2;
                                                        h0Var3 = h0Var;
                                                        h0Var = h0Var3;
                                                        obj2 = obj5;
                                                        obj3 = null;
                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                    }
                                                } else {
                                                    if (customError instanceof SessionExpiredError) {
                                                    }
                                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                    gVar = h0Var._routeToLoginEvent;
                                                    unit = Unit.INSTANCE;
                                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                    this.j = obj2;
                                                    this.k = h0Var;
                                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                    obj3 = null;
                                                    this.n = null;
                                                    this.o = null;
                                                    this.p = null;
                                                    this.q = 0;
                                                    this.r = 19;
                                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                                        obj4 = obj2;
                                                        h0Var2 = h0Var;
                                                        h0Var = h0Var2;
                                                        obj2 = obj4;
                                                        h0Var._analyticTrackingItem.setValue(obj3);
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        return Result.box-impl(obj2);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 14:
                        i = this.q;
                        d0Var10 = (ln0.d0) this.p;
                        num = (Integer) this.o;
                        myExpItem5 = (MyExpItem) this.n;
                        myExpItem6 = (MyExpItem) this.m;
                        myExpItem7 = (MyExpItem) this.l;
                        p0Var3 = (kotlinx.coroutines.p0) this.k;
                        h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        objB2 = obj;
                        d0Var10.setValue(objB2);
                        if (h0Var6.isNotificationPermissionDialogPop) {
                            h0Var6.isNotificationPermissionDialogPop = true;
                            gVar4 = h0Var6._showNotificationPermissionDialogEvent;
                            unit4 = Unit.INSTANCE;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = null;
                            this.q = i;
                            this.r = 15;
                            if (gVar4.o(unit4, this) != coroutine_suspended) {
                                num2 = num;
                                myExpItem8 = myExpItem5;
                                myExpItem9 = myExpItem6;
                                myExpItem10 = myExpItem7;
                                p0Var4 = p0Var3;
                                h0Var7 = h0Var6;
                                Integer num1111 = num2;
                                int i1110 = i;
                                h0Var8 = h0Var7;
                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                h0Var8._emptyViewState.setValue((Object) null);
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var8;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                this.o = SpillingKt.nullOutSpilledVariable(num1111);
                                this.q = i1110;
                                this.r = 17;
                                if (h0Var8.H0(this) == coroutine_suspended) {
                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                    }
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    h0Var = h0.this;
                                    th = Result.exceptionOrNull-impl(obj2);
                                    if (th != null) {
                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                        if (th instanceof CancellationException) {
                                            cancellationException = (CancellationException) th;
                                        } else {
                                            cancellationException = null;
                                        }
                                        if (cancellationException == null) {
                                            th.getLocalizedMessage();
                                            if (th instanceof CustomError) {
                                                customError = (CustomError) th;
                                            } else {
                                                customError = null;
                                            }
                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar2 = h0Var._routeToLoginEvent;
                                                unit2 = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = z ? 1 : 0;
                                                this.r = 18;
                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                    obj5 = obj2;
                                                    h0Var3 = h0Var;
                                                    h0Var = h0Var3;
                                                    obj2 = obj5;
                                                    obj3 = null;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            } else {
                                                if (customError instanceof SessionExpiredError) {
                                                }
                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar = h0Var._routeToLoginEvent;
                                                unit = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                obj3 = null;
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = 0;
                                                this.r = 19;
                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                    obj4 = obj2;
                                                    h0Var2 = h0Var;
                                                    h0Var = h0Var2;
                                                    obj2 = obj4;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    return Result.box-impl(obj2);
                                }
                            }
                        } else {
                            gVar3 = h0Var6._checkPermissionEvent;
                            unit3 = Unit.INSTANCE;
                            this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                            this.j = h0Var6;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.l = SpillingKt.nullOutSpilledVariable(myExpItem7);
                            this.m = SpillingKt.nullOutSpilledVariable(myExpItem6);
                            this.n = SpillingKt.nullOutSpilledVariable(myExpItem5);
                            this.o = SpillingKt.nullOutSpilledVariable(num);
                            this.p = null;
                            this.q = i;
                            this.r = 16;
                            if (gVar3.o(unit3, this) != coroutine_suspended) {
                                num2 = num;
                                myExpItem8 = myExpItem5;
                                myExpItem9 = myExpItem6;
                                myExpItem10 = myExpItem7;
                                p0Var4 = p0Var3;
                                h0Var7 = h0Var6;
                                Integer num1112 = num2;
                                int i1111 = i;
                                h0Var8 = h0Var7;
                                h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                                h0Var8._emptyViewState.setValue((Object) null);
                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                this.j = h0Var8;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                                this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                                this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                                this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                                this.o = SpillingKt.nullOutSpilledVariable(num1112);
                                this.q = i1111;
                                this.r = 17;
                                if (h0Var8.H0(this) == coroutine_suspended) {
                                    h0Var8.q1(h0Var8.isPendingStatusUpdate);
                                    if (!kl.b.a(h0Var8.applicationContext)) {
                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                    }
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    h0Var = h0.this;
                                    th = Result.exceptionOrNull-impl(obj2);
                                    if (th != null) {
                                        h0Var.q1(h0Var.isPendingStatusUpdate);
                                        if (th instanceof CancellationException) {
                                            cancellationException = (CancellationException) th;
                                        } else {
                                            cancellationException = null;
                                        }
                                        if (cancellationException == null) {
                                            th.getLocalizedMessage();
                                            if (th instanceof CustomError) {
                                                customError = (CustomError) th;
                                            } else {
                                                customError = null;
                                            }
                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar2 = h0Var._routeToLoginEvent;
                                                unit2 = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = z ? 1 : 0;
                                                this.r = 18;
                                                if (gVar2.o(unit2, this) != coroutine_suspended) {
                                                    obj5 = obj2;
                                                    h0Var3 = h0Var;
                                                    h0Var = h0Var3;
                                                    obj2 = obj5;
                                                    obj3 = null;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            } else {
                                                if (customError instanceof SessionExpiredError) {
                                                }
                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                gVar = h0Var._routeToLoginEvent;
                                                unit = Unit.INSTANCE;
                                                this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                                this.j = obj2;
                                                this.k = h0Var;
                                                this.l = SpillingKt.nullOutSpilledVariable(th);
                                                this.m = SpillingKt.nullOutSpilledVariable(customError);
                                                obj3 = null;
                                                this.n = null;
                                                this.o = null;
                                                this.p = null;
                                                this.q = 0;
                                                this.r = 19;
                                                if (gVar.o(unit, this) != coroutine_suspended) {
                                                    obj4 = obj2;
                                                    h0Var2 = h0Var;
                                                    h0Var = h0Var2;
                                                    obj2 = obj4;
                                                    h0Var._analyticTrackingItem.setValue(obj3);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    return Result.box-impl(obj2);
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 15:
                        i = this.q;
                        num2 = (Integer) this.o;
                        myExpItem8 = (MyExpItem) this.n;
                        myExpItem9 = (MyExpItem) this.m;
                        myExpItem10 = (MyExpItem) this.l;
                        p0Var4 = (kotlinx.coroutines.p0) this.k;
                        h0Var7 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        Integer num1113 = num2;
                        int i1112 = i;
                        h0Var8 = h0Var7;
                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                        h0Var8._emptyViewState.setValue((Object) null);
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var8;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                        this.o = SpillingKt.nullOutSpilledVariable(num1113);
                        this.q = i1112;
                        this.r = 17;
                        if (h0Var8.H0(this) == coroutine_suspended) {
                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                            if (!kl.b.a(h0Var8.applicationContext)) {
                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            h0Var = h0.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                if (th instanceof CancellationException) {
                                    cancellationException = (CancellationException) th;
                                } else {
                                    cancellationException = null;
                                }
                                if (cancellationException == null) {
                                    th.getLocalizedMessage();
                                    if (th instanceof CustomError) {
                                        customError = (CustomError) th;
                                    } else {
                                        customError = null;
                                    }
                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar2 = h0Var._routeToLoginEvent;
                                        unit2 = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = z ? 1 : 0;
                                        this.r = 18;
                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                            obj5 = obj2;
                                            h0Var3 = h0Var;
                                            h0Var = h0Var3;
                                            obj2 = obj5;
                                            obj3 = null;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    } else {
                                        if (customError instanceof SessionExpiredError) {
                                        }
                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar = h0Var._routeToLoginEvent;
                                        unit = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        obj3 = null;
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = 0;
                                        this.r = 19;
                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                            obj4 = obj2;
                                            h0Var2 = h0Var;
                                            h0Var = h0Var2;
                                            obj2 = obj4;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    }
                                }
                                break;
                            }
                            return Result.box-impl(obj2);
                        }
                        return coroutine_suspended;
                    case 16:
                        i = this.q;
                        num2 = (Integer) this.o;
                        myExpItem8 = (MyExpItem) this.n;
                        myExpItem9 = (MyExpItem) this.m;
                        myExpItem10 = (MyExpItem) this.l;
                        p0Var4 = (kotlinx.coroutines.p0) this.k;
                        h0Var7 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        Integer num1114 = num2;
                        int i1113 = i;
                        h0Var8 = h0Var7;
                        h0Var8._isFirstTimeCallApi.setValue(Boxing.boxBoolean(z));
                        h0Var8._emptyViewState.setValue((Object) null);
                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                        this.j = h0Var8;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var4);
                        this.l = SpillingKt.nullOutSpilledVariable(myExpItem10);
                        this.m = SpillingKt.nullOutSpilledVariable(myExpItem9);
                        this.n = SpillingKt.nullOutSpilledVariable(myExpItem8);
                        this.o = SpillingKt.nullOutSpilledVariable(num1114);
                        this.q = i1113;
                        this.r = 17;
                        if (h0Var8.H0(this) == coroutine_suspended) {
                            h0Var8.q1(h0Var8.isPendingStatusUpdate);
                            if (!kl.b.a(h0Var8.applicationContext)) {
                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            h0Var = h0.this;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                h0Var.q1(h0Var.isPendingStatusUpdate);
                                if (th instanceof CancellationException) {
                                    cancellationException = (CancellationException) th;
                                } else {
                                    cancellationException = null;
                                }
                                if (cancellationException == null) {
                                    th.getLocalizedMessage();
                                    if (th instanceof CustomError) {
                                        customError = (CustomError) th;
                                    } else {
                                        customError = null;
                                    }
                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar2 = h0Var._routeToLoginEvent;
                                        unit2 = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = z ? 1 : 0;
                                        this.r = 18;
                                        if (gVar2.o(unit2, this) != coroutine_suspended) {
                                            obj5 = obj2;
                                            h0Var3 = h0Var;
                                            h0Var = h0Var3;
                                            obj2 = obj5;
                                            obj3 = null;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    } else {
                                        if (customError instanceof SessionExpiredError) {
                                        }
                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        gVar = h0Var._routeToLoginEvent;
                                        unit = Unit.INSTANCE;
                                        this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                        this.j = obj2;
                                        this.k = h0Var;
                                        this.l = SpillingKt.nullOutSpilledVariable(th);
                                        this.m = SpillingKt.nullOutSpilledVariable(customError);
                                        obj3 = null;
                                        this.n = null;
                                        this.o = null;
                                        this.p = null;
                                        this.q = 0;
                                        this.r = 19;
                                        if (gVar.o(unit, this) != coroutine_suspended) {
                                            obj4 = obj2;
                                            h0Var2 = h0Var;
                                            h0Var = h0Var2;
                                            obj2 = obj4;
                                            h0Var._analyticTrackingItem.setValue(obj3);
                                        }
                                    }
                                }
                                break;
                            }
                            return Result.box-impl(obj2);
                        }
                        return coroutine_suspended;
                    case 17:
                        h0Var8 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        z = false;
                        h0Var8.q1(h0Var8.isPendingStatusUpdate);
                        if (!kl.b.a(h0Var8.applicationContext)) {
                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                        }
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        h0Var = h0.this;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            h0Var.q1(h0Var.isPendingStatusUpdate);
                            if (th instanceof CancellationException) {
                                cancellationException = (CancellationException) th;
                            } else {
                                cancellationException = null;
                            }
                            if (cancellationException == null) {
                                th.getLocalizedMessage();
                                if (th instanceof CustomError) {
                                    customError = (CustomError) th;
                                } else {
                                    customError = null;
                                }
                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                    if (customError instanceof SessionExpiredError) {
                                    }
                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    gVar = h0Var._routeToLoginEvent;
                                    unit = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = obj2;
                                    this.k = h0Var;
                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                    obj3 = null;
                                    this.n = null;
                                    this.o = null;
                                    this.p = null;
                                    this.q = 0;
                                    this.r = 19;
                                    if (gVar.o(unit, this) != coroutine_suspended) {
                                        obj4 = obj2;
                                        h0Var2 = h0Var;
                                        h0Var = h0Var2;
                                        obj2 = obj4;
                                        h0Var._analyticTrackingItem.setValue(obj3);
                                    }
                                    break;
                                } else {
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    gVar2 = h0Var._routeToLoginEvent;
                                    unit2 = Unit.INSTANCE;
                                    this.s = SpillingKt.nullOutSpilledVariable(p0Var5);
                                    this.j = obj2;
                                    this.k = h0Var;
                                    this.l = SpillingKt.nullOutSpilledVariable(th);
                                    this.m = SpillingKt.nullOutSpilledVariable(customError);
                                    this.n = null;
                                    this.o = null;
                                    this.p = null;
                                    this.q = z ? 1 : 0;
                                    this.r = 18;
                                    if (gVar2.o(unit2, this) != coroutine_suspended) {
                                        obj5 = obj2;
                                        h0Var3 = h0Var;
                                        h0Var = h0Var3;
                                        obj2 = obj5;
                                        obj3 = null;
                                        h0Var._analyticTrackingItem.setValue(obj3);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        }
                        return Result.box-impl(obj2);
                    case 18:
                        h0Var3 = (h0) this.k;
                        obj5 = this.j;
                        ResultKt.throwOnFailure(obj);
                        h0Var = h0Var3;
                        obj2 = obj5;
                        obj3 = null;
                        h0Var._analyticTrackingItem.setValue(obj3);
                        return Result.box-impl(obj2);
                    case 19:
                        h0Var2 = (h0) this.k;
                        obj4 = this.j;
                        ResultKt.throwOnFailure(obj);
                        obj3 = null;
                        h0Var = h0Var2;
                        obj2 = obj4;
                        h0Var._analyticTrackingItem.setValue(obj3);
                        return Result.box-impl(obj2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$retry$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {406}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[EmptyStatus.values().length];
                try {
                    iArr[EmptyStatus.FoodOrderListEmpty.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EmptyStatus.SystemError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new q(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EmptyStatus emptyStatus = (EmptyStatus) h0.this._emptyViewState.getValue();
                int i2 = emptyStatus == null ? -1 : a.a[emptyStatus.ordinal()];
                if (i2 == 1) {
                    kn0.g gVar = h0.this._routeToExternalPageEvent;
                    String strA = h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.empty.url");
                    this.j = 1;
                    if (gVar.o(strA, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 2) {
                    h0.this._isFirstTimeCallApi.setValue(Boxing.boxBoolean(true));
                    h0.s1(h0.this, false, 1, null);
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$setDidPauseState$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class r extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new r(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._didPauseState.setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$setDidResumeState$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class s extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new s(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._didPauseState.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$startPollingMyExperience$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class t extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$startPollingMyExperience$1$1", f = "MyExperienceDetailViewModel.kt", i = {0, 1}, l = {378, 379}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ h0 l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0 h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, continuation);
                aVar.k = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0022  */
            /* JADX WARN: Code duplicated, block: B:13:0x0028  */
            /* JADX WARN: Code duplicated, block: B:16:0x0036  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0047 -> B:11:0x0022). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = r7.k
                    kotlinx.coroutines.p0 r0 = (kotlinx.coroutines.p0) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r7.j
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L1f
                    if (r2 == r4) goto L1b
                    if (r2 != r3) goto L13
                    goto L1f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1b:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L36
                L1f:
                    kotlin.ResultKt.throwOnFailure(r8)
                L22:
                    boolean r8 = kotlinx.coroutines.q0.i(r0)
                    if (r8 == 0) goto L4a
                    pl.h0 r8 = r7.l
                    r7.k = r0
                    r7.j = r4
                    r2 = 0
                    java.lang.Object r8 = pl.h0.m1(r8, r2, r7, r4, r2)
                    if (r8 != r1) goto L36
                    goto L49
                L36:
                    pl.h0 r8 = r7.l
                    int r8 = pl.h0.N(r8)
                    int r8 = r8 * 1000
                    long r5 = (long) r8
                    r7.k = r0
                    r7.j = r3
                    java.lang.Object r8 = kotlinx.coroutines.z0.b(r5, r7)
                    if (r8 != r1) goto L22
                L49:
                    return r1
                L4a:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: pl.h0.t.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new t(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.f2 f2Var = h0.this.pollingMyExperienceJob;
            if (f2Var != null) {
                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            h0.this.pollingMyExperienceJob = null;
            h0 h0Var = h0.this;
            h0Var.pollingMyExperienceJob = kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(h0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(h0.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$startWaitTimePolling$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class u extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$startWaitTimePolling$1$1", f = "MyExperienceDetailViewModel.kt", i = {0, 0, 0, 1, 2}, l = {345, 351, 353}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceDetailViewModel$startWaitTimePolling$1$1$1", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "I$0", "L$0", "L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            Object j;
            int k;
            int l;
            private /* synthetic */ Object m;
            final /* synthetic */ h0 n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0 h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.n = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.n, continuation);
                aVar.m = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0035  */
            /* JADX WARN: Code duplicated, block: B:19:0x003b  */
            /* JADX WARN: Code duplicated, block: B:30:0x0082  */
            /* JADX WARN: Code duplicated, block: B:31:0x0083 A[Catch: all -> 0x0030, PHI: r10
  0x0083: PHI (r10v13 java.lang.Object) = (r10v27 java.lang.Object), (r10v0 java.lang.Object) binds: [B:29:0x0080, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:28:0x0061, B:31:0x0083, B:12:0x002c), top: B:49:0x002c }] */
            /* JADX WARN: Code duplicated, block: B:36:0x009a  */
            /* JADX WARN: Code duplicated, block: B:39:0x009f  */
            /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[PHI: r2 r10
  0x00c5: PHI (r2v7 ln0.d0) = (r2v3 ln0.d0), (r2v11 ln0.d0) binds: [B:42:0x00c2, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r10v28 java.lang.Object) = (r10v11 java.lang.Object), (r10v0 java.lang.Object) binds: [B:42:0x00c2, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:47:0x00de A[ADDED_TO_REGION] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00db -> B:17:0x0035). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 225
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: pl.h0.u.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new u(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) h0.this._isResourceReady.getValue()).booleanValue() && h0.this.transactionId != null) {
                kotlinx.coroutines.f2 f2Var = h0.this.waitTimePollingJob;
                if (f2Var != null) {
                    kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                h0.this.waitTimePollingJob = null;
                h0 h0Var = h0.this;
                h0Var.waitTimePollingJob = kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(h0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(h0.this, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$trackPushNotificationBar$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class v extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new v(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this.analyticsTracker.trackAction(null, "turnOnPushNotification");
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailViewModel$updatePermissionStatus$1", f = "MyExperienceDetailViewModel.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class w extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(boolean z, Continuation<? super w> continuation) {
            super(2, continuation);
            this.l = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new w(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h0 h0Var = h0.this;
                boolean z = this.l;
                this.j = 1;
                if (h0Var.Q0(z, this) == coroutine_suspended) {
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

    public h0(Context context, String str, String str2, HKDLCommonResourceManager hKDLCommonResourceManager, hl.g gVar, MaintenanceUseCase maintenanceUseCase, StoreTypeUseCase storeTypeUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(gVar, "fulfillmentUseCaseManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(storeTypeUseCase, "storeTypeUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.transactionId = str;
        this.entryPoint = str2;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.fulfillmentUseCaseManager = gVar;
        this.maintenanceUseCase = maintenanceUseCase;
        this.storeTypeUseCase = storeTypeUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        Boolean bool = Boolean.FALSE;
        ln0.d0<Boolean> d0VarA = ln0.s0.a(bool);
        this._isShowPopup = d0VarA;
        this.isShowPopup = d0VarA;
        this._isShowTxnIdInPopup = ln0.s0.a(bool);
        this._isShowTxnIdInRedemptionQrCode = ln0.s0.a(bool);
        this._isCallingApi = ln0.s0.a(bool);
        this._isFirstTimeCallApi = ln0.s0.a(Boolean.TRUE);
        ln0.d0<String> d0VarA2 = ln0.s0.a(C4Constants.LogDomain.DEFAULT);
        this._toolbarTitle = d0VarA2;
        this.toolbarTitle = ln0.k.c(d0VarA2);
        ln0.d0<AlertMessageBarDisplayModel> d0VarA3 = ln0.s0.a((Object) null);
        this._alertMessageFlow = d0VarA3;
        this.alertMessageFlow = ln0.k.c(d0VarA3);
        ln0.d0<RedemptionStatusDisplayModel> d0VarA4 = ln0.s0.a((Object) null);
        this._redemptionStatusDisplayModel = d0VarA4;
        this.redemptionStatusDisplayModel = ln0.k.c(d0VarA4);
        ln0.d0<Pair<String, RedemptionStatusDisplayModel>> d0VarA5 = ln0.s0.a((Object) null);
        this._qrCodePopupDisplayModel = d0VarA5;
        this.qrCodePopupDisplayModel = ln0.k.c(d0VarA5);
        ln0.d0<PickUpStatusDisplayModel> d0VarA6 = ln0.s0.a((Object) null);
        this._pickUpStatusFlow = d0VarA6;
        this.pickUpStatusFlow = ln0.k.c(d0VarA6);
        ln0.d0<AlertMessageBarDisplayModel> d0VarA7 = ln0.s0.a((Object) null);
        this._noteSectionDisplayModel = d0VarA7;
        this.noteSectionDisplayModel = ln0.k.c(d0VarA7);
        ln0.d0<PrepareFoodSectionDisplayModel> d0VarA8 = ln0.s0.a((Object) null);
        this._prepareFoodSectionDisplayModel = d0VarA8;
        this.prepareFoodSectionDisplayModel = ln0.k.c(d0VarA8);
        ln0.d0<PickupLocationDisplayModel> d0VarA9 = ln0.s0.a((Object) null);
        this._pickupLocationDisplayModelFlow = d0VarA9;
        this.pickupLocationDisplayModelFlow = ln0.k.c(d0VarA9);
        ln0.d0<FulfillmentLocationDisplayModel> d0VarA10 = ln0.s0.a((Object) null);
        this._fulfillmentLocationDisplayModel = d0VarA10;
        this.fulfillmentLocationDisplayModel = ln0.k.c(d0VarA10);
        ln0.d0<ServeMethodDisplayModel> d0VarA11 = ln0.s0.a((Object) null);
        this._serveMethodDisplayModel = d0VarA11;
        this.serveMethodDisplayModel = ln0.k.c(d0VarA11);
        ln0.d0<MyOrderSectionDisplayModel> d0VarA12 = ln0.s0.a((Object) null);
        this._myOrderItemDisplayModel = d0VarA12;
        this.myOrderItemDisplayModel = ln0.k.c(d0VarA12);
        ln0.d0<EmptyStatus> d0VarA13 = ln0.s0.a((Object) null);
        this._emptyViewState = d0VarA13;
        this.emptyViewState = d0VarA13;
        ln0.d0<LoadingState> d0VarA14 = ln0.s0.a((Object) null);
        this._loadingState = d0VarA14;
        this.loadingState = d0VarA14;
        this.waitTimePollingInterval = 300;
        this.pollingMyExperienceInterval = 10;
        kn0.g<Unit> gVarB = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToLoginEvent = gVarB;
        this.routeToLoginEvent = ln0.k.W(gVarB);
        this._isLoggingIn = ln0.s0.a(bool);
        this._isResourceReady = ln0.s0.a(bool);
        this._routeToListingPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToOrderHistoryPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToExternalPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<String> gVarB2 = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToMaintenanceEvent = gVarB2;
        this.routeToMaintenanceEvent = ln0.k.W(gVarB2);
        this._displayErrorBannerEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showNotificationPermissionDialogEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._checkPermissionEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.isResourceUpdated = androidx.lifecycle.q.a(androidx.lifecycle.q1.e(hKDLCommonResourceManager.isResourceUpdated()));
        ln0.d0<NotificationDisplayModel> d0VarA15 = ln0.s0.a((Object) null);
        this._notificationPermissionDisplayModel = d0VarA15;
        this.notificationPermissionDisplayModel = ln0.k.c(d0VarA15);
        this._analyticTrackingItem = ln0.s0.a((Object) null);
        this._didPauseState = ln0.s0.a(bool);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H0(Continuation<? super Unit> continuation) throws Exception {
        c cVar;
        String txnhubId;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.m = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!this.isPendingStatusUpdate) {
                return Unit.INSTANCE;
            }
            MyExpItem myExpItem = (MyExpItem) this._analyticTrackingItem.getValue();
            if (myExpItem == null || (txnhubId = myExpItem.getTxnhubId()) == null) {
                return Unit.INSTANCE;
            }
            il.e myExperienceDetailUseCase = this.fulfillmentUseCaseManager.getMyExperienceDetailUseCase();
            cVar.j = SpillingKt.nullOutSpilledVariable(txnhubId);
            cVar.m = 1;
            objA = myExperienceDetailUseCase.a(txnhubId, cVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        MyExpItem myExpItem2 = (MyExpItem) objA;
        if (myExpItem2 == null || el.a.b(myExpItem2) != 10) {
            this.isPendingStatusUpdate = false;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M0(MyExpItem myExpItem, Continuation<? super FulfillmentLocationDisplayModel> continuation) {
        d dVar;
        String strA;
        Object obj;
        String str;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.p = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj2 = dVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.p;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            strA = this.fulfillmentUseCaseManager.getTranslationUseCase().a("store_confirm.label.delivery.text");
            String strC = el.a.c(myExpItem);
            if (strC != null && strC.length() != 0) {
                dVar.j = SpillingKt.nullOutSpilledVariable(myExpItem);
                dVar.k = myExpItem;
                dVar.l = strA;
                dVar.m = strC;
                dVar.p = 1;
                Object objB1 = b1(myExpItem, dVar);
                if (objB1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objB1;
                str = strC;
            }
            return null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) dVar.m;
        String str2 = (String) dVar.l;
        MyExpItem myExpItem2 = (MyExpItem) dVar.k;
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        strA = str2;
        myExpItem = myExpItem2;
        if (obj == StoreType.STT && el.a.b(myExpItem) == 20) {
            return new FulfillmentLocationDisplayModel(strA, str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b1(MyExpItem myExpItem, Continuation<? super StoreType> continuation) {
        f fVar;
        String storeCode;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.o = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object storeTypeFromPoiLocation = fVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.o;
        if (i3 == 0) {
            ResultKt.throwOnFailure(storeTypeFromPoiLocation);
            OnePlatformListing onePlatformListingA = this.fulfillmentUseCaseManager.getConfigProductListUseCase().a(myExpItem.getPoiCode());
            String poiLocationConfigUrl = (onePlatformListingA == null || (storeCode = onePlatformListingA.getStoreCode()) == null) ? null : OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode);
            StoreTypeUseCase storeTypeUseCase = this.storeTypeUseCase;
            fVar.j = SpillingKt.nullOutSpilledVariable(myExpItem);
            fVar.k = SpillingKt.nullOutSpilledVariable(myExpItem);
            fVar.l = SpillingKt.nullOutSpilledVariable(poiLocationConfigUrl);
            fVar.o = 1;
            storeTypeFromPoiLocation = storeTypeUseCase.getStoreTypeFromPoiLocation(poiLocationConfigUrl, fVar);
            if (storeTypeFromPoiLocation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(storeTypeFromPoiLocation);
        }
        return (StoreType) storeTypeFromPoiLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x014d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0157  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x010e, please report this as an issue */
    public final Object d1(MyExpItem myExpItem, il.e eVar, il.a0 a0Var, Continuation<? super PickupLocationDisplayModel> continuation) {
        g gVar;
        il.e eVar2;
        Object obj;
        il.a0 a0Var2;
        MyExpItem myExpItem2;
        il.e eVar3;
        String strA;
        String strA2;
        Object objB;
        il.a0 a0Var3;
        String str;
        il.e eVar4;
        String str2;
        String str3;
        String str4;
        il.a0 a0Var4;
        String str5;
        MyExpItem myExpItem3 = myExpItem;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.s = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objH = gVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.s;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objH);
            gVar.j = myExpItem3;
            eVar2 = eVar;
            gVar.k = eVar2;
            gVar.l = a0Var;
            gVar.s = 1;
            Object objB1 = b1(myExpItem3, gVar);
            if (objB1 != coroutine_suspended) {
                obj = objB1;
                a0Var2 = a0Var;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            a0Var2 = (il.a0) gVar.l;
            il.e eVar5 = (il.e) gVar.k;
            MyExpItem myExpItem4 = (MyExpItem) gVar.j;
            ResultKt.throwOnFailure(objH);
            eVar2 = eVar5;
            myExpItem3 = myExpItem4;
            obj = objH;
        } else {
            if (i3 == 2) {
                a0Var2 = (il.a0) gVar.l;
                eVar3 = (il.e) gVar.k;
                MyExpItem myExpItem5 = (MyExpItem) gVar.j;
                ResultKt.throwOnFailure(objH);
                myExpItem2 = myExpItem5;
                if (((Boolean) objH).booleanValue()) {
                    strA = a0Var2.a("store_listing.title.storename.text");
                    strA2 = a0Var2.a("pickup_location.label.pickup_counter_symbol.text");
                    gVar.j = myExpItem2;
                    gVar.k = eVar3;
                    gVar.l = a0Var2;
                    gVar.m = strA;
                    gVar.n = strA2;
                    gVar.s = 3;
                    objB = eVar3.b(myExpItem2, gVar);
                    if (objB != coroutine_suspended) {
                        a0Var3 = a0Var2;
                        str = strA2;
                        eVar4 = eVar3;
                        str2 = strA;
                        objH = objB;
                        str3 = (String) objH;
                        if (str3.length() > 0) {
                            str4 = str2 + str + str3;
                        } else {
                            str4 = str2;
                        }
                        gVar.j = SpillingKt.nullOutSpilledVariable(myExpItem2);
                        gVar.k = SpillingKt.nullOutSpilledVariable(eVar4);
                        gVar.l = a0Var3;
                        gVar.m = SpillingKt.nullOutSpilledVariable(str2);
                        gVar.n = SpillingKt.nullOutSpilledVariable(str);
                        gVar.o = SpillingKt.nullOutSpilledVariable(str3);
                        gVar.p = str4;
                        gVar.s = 4;
                        objH = eVar4.h(myExpItem2, gVar);
                        if (objH != coroutine_suspended) {
                            a0Var4 = a0Var3;
                            str5 = str4;
                        }
                    }
                    return coroutine_suspended;
                }
                return null;
            }
            if (i3 == 3) {
                str = (String) gVar.n;
                str2 = (String) gVar.m;
                a0Var3 = (il.a0) gVar.l;
                eVar4 = (il.e) gVar.k;
                myExpItem2 = (MyExpItem) gVar.j;
                ResultKt.throwOnFailure(objH);
                str3 = (String) objH;
                if (str3.length() > 0) {
                    str4 = str2 + str + str3;
                } else {
                    str4 = str2;
                }
                gVar.j = SpillingKt.nullOutSpilledVariable(myExpItem2);
                gVar.k = SpillingKt.nullOutSpilledVariable(eVar4);
                gVar.l = a0Var3;
                gVar.m = SpillingKt.nullOutSpilledVariable(str2);
                gVar.n = SpillingKt.nullOutSpilledVariable(str);
                gVar.o = SpillingKt.nullOutSpilledVariable(str3);
                gVar.p = str4;
                gVar.s = 4;
                objH = eVar4.h(myExpItem2, gVar);
                if (objH != coroutine_suspended) {
                    a0Var4 = a0Var3;
                    str5 = str4;
                }
                return coroutine_suspended;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str6 = (String) gVar.p;
            a0Var4 = (il.a0) gVar.l;
            ResultKt.throwOnFailure(objH);
            str5 = str6;
        }
        String strA3 = ((Boolean) objH).booleanValue() ? a0Var4.a("store_listing.image.pickup_counter.url") : null;
        return new PickupLocationDisplayModel(new IconTitleDisplayModel(a0Var4.a("my_exp.title.pickup_location.text"), 0, 0, Boxing.boxInt(zk.b.g), 0, bl.a.MY_EXP_TEXT_PICKUP_LOCATION_TITLE.getValue(), bl.a.MY_EXP_ICON_PICKUP_LOCATION.getValue(), 22, (DefaultConstructorMarker) null), new SectionDisplayModel(str5, null, strA3, bl.a.MY_EXP_TEXT_PICKUP_LOCATION_NAME.getValue(), null, bl.a.MY_EXP_IMAGE_PICKUP_LOCATION.getValue(), 16, null), null, 4, null);
        if (obj != StoreType.STT) {
            gVar.j = myExpItem3;
            gVar.k = eVar2;
            gVar.l = a0Var2;
            gVar.s = 2;
            Object objG = eVar2.g(myExpItem3, gVar);
            if (objG != coroutine_suspended) {
                myExpItem2 = myExpItem3;
                eVar3 = eVar2;
                objH = objG;
                if (((Boolean) objH).booleanValue()) {
                    strA = a0Var2.a("store_listing.title.storename.text");
                    strA2 = a0Var2.a("pickup_location.label.pickup_counter_symbol.text");
                    gVar.j = myExpItem2;
                    gVar.k = eVar3;
                    gVar.l = a0Var2;
                    gVar.m = strA;
                    gVar.n = strA2;
                    gVar.s = 3;
                    objB = eVar3.b(myExpItem2, gVar);
                    if (objB != coroutine_suspended) {
                        a0Var3 = a0Var2;
                        str = strA2;
                        eVar4 = eVar3;
                        str2 = strA;
                        objH = objB;
                        str3 = (String) objH;
                        if (str3.length() > 0) {
                            str4 = str2 + str + str3;
                        } else {
                            str4 = str2;
                        }
                        gVar.j = SpillingKt.nullOutSpilledVariable(myExpItem2);
                        gVar.k = SpillingKt.nullOutSpilledVariable(eVar4);
                        gVar.l = a0Var3;
                        gVar.m = SpillingKt.nullOutSpilledVariable(str2);
                        gVar.n = SpillingKt.nullOutSpilledVariable(str);
                        gVar.o = SpillingKt.nullOutSpilledVariable(str3);
                        gVar.p = str4;
                        gVar.s = 4;
                        objH = eVar4.h(myExpItem2, gVar);
                        if (objH != coroutine_suspended) {
                            a0Var4 = a0Var3;
                            str5 = str4;
                            if (((Boolean) objH).booleanValue()) {
                            }
                            return new PickupLocationDisplayModel(new IconTitleDisplayModel(a0Var4.a("my_exp.title.pickup_location.text"), 0, 0, Boxing.boxInt(zk.b.g), 0, bl.a.MY_EXP_TEXT_PICKUP_LOCATION_TITLE.getValue(), bl.a.MY_EXP_ICON_PICKUP_LOCATION.getValue(), 22, (DefaultConstructorMarker) null), new SectionDisplayModel(str5, null, strA3, bl.a.MY_EXP_TEXT_PICKUP_LOCATION_NAME.getValue(), null, bl.a.MY_EXP_IMAGE_PICKUP_LOCATION.getValue(), 16, null), null, 4, null);
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
        return null;
    }

    public static /* synthetic */ Object m1(h0 h0Var, kotlinx.coroutines.l0 l0Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l0Var = kotlinx.coroutines.g1.b();
        }
        return h0Var.l1(l0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q1(boolean isPendingStatusUpdate) {
        if (!isPendingStatusUpdate) {
            this._loadingState.setValue(LoadingState.Completed.INSTANCE);
        }
        this._isCallingApi.setValue(Boolean.FALSE);
    }

    public static /* synthetic */ void s1(h0 h0Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        h0Var.r1(z);
    }

    public final StateFlow<AlertMessageBarDisplayModel> I0() {
        return this.alertMessageFlow;
    }

    public final ln0.i<Unit> J0() {
        return ln0.k.W(this._checkPermissionEvent);
    }

    public final ln0.i<Pair<String, String>> K0() {
        return ln0.k.W(this._displayErrorBannerEvent);
    }

    public final StateFlow<FulfillmentLocationDisplayModel> N0() {
        return this.fulfillmentLocationDisplayModel;
    }

    public final StateFlow<MyOrderSectionDisplayModel> O0() {
        return this.myOrderItemDisplayModel;
    }

    public final StateFlow<AlertMessageBarDisplayModel> P0() {
        return this.noteSectionDisplayModel;
    }

    public final Object Q0(boolean z, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.b(), new e(z, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final StateFlow<NotificationDisplayModel> R0() {
        return this.notificationPermissionDisplayModel;
    }

    public final StateFlow<PickUpStatusDisplayModel> S0() {
        return this.pickUpStatusFlow;
    }

    public final StateFlow<PickupLocationDisplayModel> T0() {
        return this.pickupLocationDisplayModelFlow;
    }

    public final StateFlow<PrepareFoodSectionDisplayModel> U0() {
        return this.prepareFoodSectionDisplayModel;
    }

    public final StateFlow<Pair<String, RedemptionStatusDisplayModel>> V0() {
        return this.qrCodePopupDisplayModel;
    }

    public final StateFlow<RedemptionStatusDisplayModel> W0() {
        return this.redemptionStatusDisplayModel;
    }

    public final ln0.i<String> X0() {
        return ln0.k.W(this._routeToExternalPageEvent);
    }

    public final ln0.i<Unit> Y0() {
        return ln0.k.W(this._routeToListingPageEvent);
    }

    public final ln0.i<String> Z0() {
        return ln0.k.W(this._routeToOrderHistoryPageEvent);
    }

    public final ln0.i<Unit> a1() {
        return ln0.k.W(this._showNotificationPermissionDialogEvent);
    }

    public final StateFlow<Boolean> c1() {
        return this.isShowPopup;
    }

    public final void e1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), kotlinx.coroutines.g1.b(), (kotlinx.coroutines.r0) null, new h(null), 2, (Object) null);
    }

    public final void f1(boolean isFromPopUpPage) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(isFromPopUpPage, null), 3, (Object) null);
    }

    public final void g1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(null), 3, (Object) null);
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final ln0.i<Unit> getRouteToLoginEvent() {
        return this.routeToLoginEvent;
    }

    public final ln0.i<String> getRouteToMaintenanceEvent() {
        return this.routeToMaintenanceEvent;
    }

    public final StateFlow<ServeMethodDisplayModel> getServeMethodDisplayModel() {
        return this.serveMethodDisplayModel;
    }

    public final StateFlow<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final void h1(boolean fromIcon) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(fromIcon, null), 3, (Object) null);
    }

    public final void i1(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(orderId, null), 3, (Object) null);
    }

    public final ln0.i<CommonResourceStatus> isResourceUpdated() {
        return this.isResourceUpdated;
    }

    public final void j1(bb.e.c state, String url, String source) {
        Intrinsics.checkNotNullParameter(state, "state");
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(state, source, url, this, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:47:0x013c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x011e -> B:43:0x012e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k1(java.lang.String r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pl.h0.k1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object l1(kotlinx.coroutines.l0 l0Var, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(l0Var, new p(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final void n1() {
        t1();
    }

    public final void o1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new r(null), 3, (Object) null);
    }

    public final void onLoginSuccess() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), kotlinx.coroutines.g1.b(), (kotlinx.coroutines.r0) null, new n(null), 2, (Object) null);
    }

    public final void p1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new s(null), 3, (Object) null);
    }

    public final void r1(boolean triggerByOnResume) {
        if ((!triggerByOnResume || ((Boolean) this._didPauseState.getValue()).booleanValue()) && ((Boolean) this._isResourceReady.getValue()).booleanValue()) {
            if (this.pollingMyExperienceJob == null || this.waitTimePollingJob == null) {
                t1();
                u1();
            }
        }
    }

    public final void retry() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new q(null), 3, (Object) null);
    }

    public final void setLoading() {
        this._loadingState.h(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
    }

    public final void t1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), kotlinx.coroutines.g1.b(), (kotlinx.coroutines.r0) null, new t(null), 2, (Object) null);
    }

    public final void u1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), kotlinx.coroutines.g1.b(), (kotlinx.coroutines.r0) null, new u(null), 2, (Object) null);
    }

    public final void v1() {
        kotlinx.coroutines.f2 f2Var = this.pollingMyExperienceJob;
        if (f2Var != null) {
            kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingMyExperienceJob = null;
        kotlinx.coroutines.f2 f2Var2 = this.waitTimePollingJob;
        if (f2Var2 != null) {
            kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
        }
        this.waitTimePollingJob = null;
    }

    public final void w1() {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new v(null), 3, (Object) null);
    }

    public final void x1(boolean isGranted) {
        kotlinx.coroutines.i.d(androidx.lifecycle.s1.a(this), kotlinx.coroutines.g1.b(), (kotlinx.coroutines.r0) null, new w(isGranted, null), 2, (Object) null);
    }
}
