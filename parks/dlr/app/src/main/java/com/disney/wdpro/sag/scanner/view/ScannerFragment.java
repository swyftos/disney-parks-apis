package com.disney.wdpro.sag.scanner.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.recommender.ui.conflicts.ConflictGuestAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.GetItemBySkuFragment;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.common.OnBackButtonPressedListener;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuAccessibilityModel;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoInfo;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.databinding.FragmentScannerBinding;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeFragment;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.scanner.decoder.DecoderActivity;
import com.disney.wdpro.sag.scanner.decoder.DecoderActivityHandler;
import com.disney.wdpro.sag.scanner.di.ScannerModule;
import com.disney.wdpro.sag.scanner.model.ScannerContentModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelperErrorDesc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Õ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002Õ\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0019\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u001b\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010!\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b>\u0010\u0017J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u000205H\u0016¢\u0006\u0004\b@\u00108J/\u0010E\u001a\u00020\b2\u0006\u0010?\u001a\u0002052\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010D\u001a\u00020AH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\b2\u0006\u0010?\u001a\u000205H\u0016¢\u0006\u0004\bG\u00108J\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ#\u0010Q\u001a\u00020\b2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010\u0019\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bQ\u0010RJ+\u0010Y\u001a\u00020X2\u0006\u0010T\u001a\u00020S2\b\u0010V\u001a\u0004\u0018\u00010U2\b\u0010W\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\u0007J\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010\u0007J\u000f\u0010]\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010\u0007J!\u0010_\u001a\u00020\b2\u0006\u0010^\u001a\u00020X2\b\u0010W\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0016¢\u0006\u0004\ba\u0010\u0007J'\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020b2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\bd\u0010eJ\u0019\u0010g\u001a\u00020\b2\b\u0010f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bg\u0010\u0017J'\u0010i\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010h\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\bi\u0010\u001cJ)\u0010j\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bj\u0010\u001cJ'\u0010o\u001a\u00020\b2\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020\u000e2\u0006\u0010n\u001a\u00020\u000eH\u0016¢\u0006\u0004\bo\u0010pJ+\u0010q\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bq\u0010\u001cJ!\u0010u\u001a\u00020\b2\b\u0010s\u001a\u0004\u0018\u00010r2\u0006\u0010t\u001a\u00020\u000eH\u0016¢\u0006\u0004\bu\u0010vJ1\u0010{\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010w\u001a\u00020\u00142\b\u0010y\u001a\u0004\u0018\u00010x2\u0006\u0010z\u001a\u00020\u000eH\u0016¢\u0006\u0004\b{\u0010|J\u0019\u0010}\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b}\u0010\u0017J\u000f\u0010~\u001a\u00020\bH\u0016¢\u0006\u0004\b~\u0010\u0007J\u000f\u0010\u007f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u007f\u0010\u0007J\u0011\u0010\u0080\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0007J\u0011\u0010\u0081\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0007J\u001e\u0010\u0084\u0001\u001a\u00020\b2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0007J\u0011\u0010\u0087\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0007J\u001b\u0010\u0089\u0001\u001a\u00020\b2\u0007\u0010*\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R&\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0005\bL\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010M\"\u0006\b\u008d\u0001\u0010\u008e\u0001R)\u0010\u008f\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R1\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0095\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R*\u0010¥\u0001\u001a\u00030¤\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R*\u0010¬\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R!\u0010¶\u0001\u001a\u00030\u0096\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R#\u0010¼\u0001\u001a\f\u0012\u0005\u0012\u00030»\u0001\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R#\u0010Å\u0001\u001a\u0005\u0018\u00010Á\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010³\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R!\u0010Ê\u0001\u001a\u00030Æ\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0001\u0010³\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R\u0019\u0010Ë\u0001\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001a\u0010Ð\u0001\u001a\u0005\u0018\u00010Í\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001¨\u0006Ö\u0001"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerFragment;", "Lcom/disney/wdpro/sag/base/GetItemBySkuFragment;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/disney/wdpro/sag/scanner/view/ScannerListener;", "Lcom/disney/wdpro/sag/common/OnBackButtonPressedListener;", "<init>", "()V", "", "pauseScanner", "resumeScanner", "resumeScannerAndScanMode", "checkCameraPermission", "initViews", "", "isFirstScreenOfScannerFlow", "navigateToManualEnterCode", "(Z)V", "initBarcodeFormats", "initObservers", "", "text", "openLoader", "(Ljava/lang/String;)V", "title", "barcode", "message", "showErrorLoadingProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/dialog/c$c;", "hierarchy", "Lkotlin/Function0;", "onRetry", "showErrorBannerScanner", "(Ljava/lang/String;Lcom/disney/wdpro/support/dialog/c$c;Lkotlin/jvm/functions/Function0;)V", "enabledFlash", "enableFlash", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;", "state", "handleScreenState", "(Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerStates;)V", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;", "event", "handleEvents", "(Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel$ScannerEvents;)V", "Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;", "contentModel", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "accessibilityModel", "updateUI", "(Lcom/disney/wdpro/sag/scanner/model/ScannerContentModel;Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;)V", "getAccessibilityContentForFlash", "(Z)Ljava/lang/String;", "Landroid/view/SurfaceHolder;", "surfaceHolder", "initCamera", "(Landroid/view/SurfaceHolder;)V", "Landroid/os/Bundle;", "bundle", "validateUIConfigurationParameters", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "code", "handleScanResult", "holder", "surfaceCreated", "", "format", "width", "height", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "cameraManager", "()Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "Lcom/google/zxing/r;", "rawResult", "Landroid/graphics/Bitmap;", "handleDecode", "(Lcom/google/zxing/r;Landroid/graphics/Bitmap;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onPause", "onResume", "onDestroy", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "inject", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "restrictions", "onProductRestrictions", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;Ljava/lang/String;Ljava/lang/String;)V", "copy", "onLoadingDataState", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "onErrorLoadingProduct", "onNoConnectionError", "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "showAddToBagCTA", "isPriceCheckerFlow", "onPriceCheckedSuccessfully", "(Lcom/disney/wdpro/sag/data/model/BagItem;ZZ)V", "onErrorGettingProductPrice", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "cartSession", "refreshCartWhenReturn", "setResultToActivity", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Z)V", "facilityId", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "storeSettings", "isPriceCheck", "addItemToMMCCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Z)V", "onScanSuccess", "onScanTimeOut", "onScanError", "onBeginCameraView", "onStartCameraViewSuccess", "", "throwable", "onStartCameraViewError", "(Ljava/lang/Throwable;)V", "onBackPressed", "setResultForRefreshing", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;", "updateBubbleNumberOfItems", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;)V", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "getCameraManager", "setCameraManager", "(Lcom/disney/wdpro/sag/scanner/camera/CameraManager;)V", "listener", "Lcom/disney/wdpro/sag/scanner/view/ScannerListener;", "getListener", "()Lcom/disney/wdpro/sag/scanner/view/ScannerListener;", "setListener", "(Lcom/disney/wdpro/sag/scanner/view/ScannerListener;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "getCrashHelper", "()Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "setCrashHelper", "(Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;)V", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "repository", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "getRepository", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "setRepository", "(Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;)V", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "setCopyProvider", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "scannerViewModel$delegate", "Lkotlin/Lazy;", "getScannerViewModel", "()Lcom/disney/wdpro/sag/scanner/view/ScannerViewModel;", "scannerViewModel", "Lcom/disney/wdpro/sag/databinding/FragmentScannerBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentScannerBinding;", "", "Lcom/google/zxing/a;", "decodeFormats", "Ljava/util/Collection;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler;", "handler", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivityHandler;", "Landroid/graphics/Rect;", "framingRect$delegate", "getFramingRect", "()Landroid/graphics/Rect;", "framingRect", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader$delegate", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "fullScreenLoader", "root", "Landroid/view/View;", "Landroidx/compose/ui/platform/ComposeView;", "getBagBubbleComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "bagBubbleComposeView", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getGetItemBySkuParentViewModel", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "getItemBySkuParentViewModel", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScannerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerFragment.kt\ncom/disney/wdpro/sag/scanner/view/ScannerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n1617#2,9:672\n1869#2:681\n1870#2:683\n1626#2:684\n1#3:682\n*S KotlinDebug\n*F\n+ 1 ScannerFragment.kt\ncom/disney/wdpro/sag/scanner/view/ScannerFragment\n*L\n277#1:672,9\n277#1:681\n277#1:683\n277#1:684\n277#1:682\n*E\n"})
public final class ScannerFragment extends GetItemBySkuFragment implements DecoderActivity, SurfaceHolder.Callback, ScannerListener, OnBackButtonPressedListener {

    @NotNull
    public static final String ARG_COOLDOWN_IN_MILLIS = "COOLDOWN_MILLIS";

    @NotNull
    public static final String ERROR_DETAIL_ALCOHOL_OR_TABACO_PRODUCT = "Alcohol or Tobacco product restriction";

    @NotNull
    public static final String ERROR_DETAIL_MAX_QUANTITY = "Reached the quantity limit for this merchandise";

    @NotNull
    public static final String ERROR_DETAIL_NO_CAMERA_SETTINGS = "Unable to get Camera current settings";

    @NotNull
    public static final String ERROR_DETAIL_NO_INTERNET_CONECTION = "No internet connection";

    @NotNull
    public static final String HEIGHT_KEY = "scannerHeight";

    @NotNull
    public static final String LEFT_COORDINATE_KEY = "leftCoordinate";

    @NotNull
    public static final String TOP_COORDINATE_KEY = "topCoordinate";

    @NotNull
    public static final String WIDTH_KEY = "scannerWidth";
    private FragmentScannerBinding binding;

    @Inject
    public CameraManager cameraManager;

    @Inject
    public ScanAndGoCopyProvider copyProvider;

    @Inject
    public ScanAndGoCrashHelper crashHelper;

    @Nullable
    private Collection<? extends com.google.zxing.a> decodeFormats;

    @Nullable
    private DecoderActivityHandler handler;

    @Inject
    public ScannerListener listener;

    @Inject
    public ScanAndGoRepository repository;
    private View root;

    @Inject
    public com.disney.wdpro.fnb.commons.k<ScannerViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: scannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy scannerViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.j
        public final Object invoke() {
            return ScannerFragment.scannerViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: framingRect$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy framingRect = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.scanner.view.k
        public final Object invoke() {
            return ScannerFragment.framingRect_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: fullScreenLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenLoader = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.sag.scanner.view.l
        public final Object invoke() {
            return ScannerFragment.fullScreenLoader_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/scanner/view/ScannerFragment$Companion;", "", "<init>", "()V", "WIDTH_KEY", "", "HEIGHT_KEY", "TOP_COORDINATE_KEY", "LEFT_COORDINATE_KEY", "ERROR_DETAIL_ALCOHOL_OR_TABACO_PRODUCT", "ERROR_DETAIL_MAX_QUANTITY", "ERROR_DETAIL_NO_INTERNET_CONECTION", "ERROR_DETAIL_NO_CAMERA_SETTINGS", "ARG_COOLDOWN_IN_MILLIS", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "displayMetrics", "Landroid/util/DisplayMetrics;", "cooldownInMillis", "", "getScanConfiguration", "Lcom/disney/wdpro/sag/scanner/view/ScannerFragment;", "width", "", "height", "topLeftX", "topLeftY", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, DisplayMetrics displayMetrics, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = ConflictGuestAdapter.ACCESSIBILITY_ANNOUNCEMENT_DELAY;
            }
            return companion.createNavigationEntry(displayMetrics, j);
        }

        private final ScannerFragment getScanConfiguration(int width, int height, int topLeftX, int topLeftY) {
            Bundle bundle = new Bundle();
            bundle.putInt(ScannerFragment.WIDTH_KEY, width);
            bundle.putInt(ScannerFragment.HEIGHT_KEY, height);
            bundle.putInt(ScannerFragment.TOP_COORDINATE_KEY, topLeftY);
            bundle.putInt(ScannerFragment.LEFT_COORDINATE_KEY, topLeftX);
            ScannerFragment scannerFragment = new ScannerFragment();
            scannerFragment.setArguments(bundle);
            return scannerFragment;
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull DisplayMetrics displayMetrics, long cooldownInMillis) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            ScannerFragment scanConfiguration = getScanConfiguration(displayMetrics.widthPixels, displayMetrics.heightPixels, 0, 0);
            Bundle arguments = scanConfiguration.getArguments();
            if (arguments != null) {
                arguments.putLong(ScannerFragment.ARG_COOLDOWN_IN_MILLIS, cooldownInMillis);
            }
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(scanConfiguration).withAnimations(new com.disney.wdpro.support.anim.e()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GetItemBySkuParentViewModel.ProductRestrictions.values().length];
            try {
                iArr[GetItemBySkuParentViewModel.ProductRestrictions.ALCOHOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GetItemBySkuParentViewModel.ProductRestrictions.MAX_QUANTITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void checkCameraPermission() {
        if (jm.g.b(this, jm.f.CAMERA)) {
            ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_SCAN_NO_CAMERA_PERMISSION, null, null, 6, null);
            finishActivity();
        }
    }

    private final void enableFlash(boolean enabledFlash) {
        getScannerViewModel().onFlashLightBegin(enabledFlash);
        int i = enabledFlash ? R.drawable.ic_sng_flash_on : R.drawable.ic_sng_flash_off;
        FragmentScannerBinding fragmentScannerBinding = this.binding;
        FragmentScannerBinding fragmentScannerBinding2 = null;
        if (fragmentScannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding = null;
        }
        fragmentScannerBinding.flashButton.setImageResource(i);
        FragmentScannerBinding fragmentScannerBinding3 = this.binding;
        if (fragmentScannerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScannerBinding2 = fragmentScannerBinding3;
        }
        fragmentScannerBinding2.flashButton.setContentDescription(getAccessibilityContentForFlash(enabledFlash));
        Pair<Boolean, Throwable> pairEnableFlash = getCameraManager().enableFlash(enabledFlash);
        if (((Boolean) pairEnableFlash.getFirst()).booleanValue()) {
            getScannerViewModel().onFlashLightSuccess(enabledFlash);
        } else {
            getScannerViewModel().onFlashLightError(enabledFlash, (Throwable) pairEnableFlash.getSecond());
            ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_CAMERA_SETTINGS, null, ERROR_DETAIL_NO_CAMERA_SETTINGS, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect framingRect_delegate$lambda$0(ScannerFragment scannerFragment) {
        r activity = scannerFragment.getActivity();
        Object systemService = activity != null ? activity.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point();
        if (defaultDisplay != null) {
            defaultDisplay.getSize(point);
        }
        Bundle bundleValidateUIConfigurationParameters = scannerFragment.validateUIConfigurationParameters(scannerFragment.getArguments());
        if (bundleValidateUIConfigurationParameters != null) {
            return new Rect(bundleValidateUIConfigurationParameters.getInt(LEFT_COORDINATE_KEY), bundleValidateUIConfigurationParameters.getInt(TOP_COORDINATE_KEY), bundleValidateUIConfigurationParameters.getInt(LEFT_COORDINATE_KEY) + bundleValidateUIConfigurationParameters.getInt(WIDTH_KEY), bundleValidateUIConfigurationParameters.getInt(TOP_COORDINATE_KEY) + bundleValidateUIConfigurationParameters.getInt(HEIGHT_KEY));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenLoaderDialogFragment fullScreenLoader_delegate$lambda$0() {
        return FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(Integer.valueOf(R.string.loading), Integer.valueOf(R.color.scango_scanner_black_transparent), FullScreenLoaderDialogFragment.LoaderPosition.CENTER);
    }

    private final String getAccessibilityContentForFlash(boolean enabledFlash) {
        if (enabledFlash) {
            String string = getString(R.string.scanngo_accessibility_flash_button_on);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getString(R.string.scanngo_accessibility_flash_button_off);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final Rect getFramingRect() {
        return (Rect) this.framingRect.getValue();
    }

    private final ScannerViewModel getScannerViewModel() {
        return (ScannerViewModel) this.scannerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleEvents(ScannerViewModel.ScannerEvents event) throws NoWhenBranchMatchedException {
        if (event instanceof ScannerViewModel.ScannerEvents.ToggleFlashLight) {
            enableFlash(((ScannerViewModel.ScannerEvents.ToggleFlashLight) event).getEnabled());
            return;
        }
        if (event instanceof ScannerViewModel.ScannerEvents.FlashLightError) {
            ScannerViewModel.ScannerEvents.FlashLightError flashLightError = (ScannerViewModel.ScannerEvents.FlashLightError) event;
            GetItemBySkuFragment.showErrorBanner$default(this, flashLightError.getTitle(), flashLightError.getDetail(), null, null, null, 28, null);
        } else {
            if (!(event instanceof ScannerViewModel.ScannerEvents.ScannerCameraError)) {
                throw new NoWhenBranchMatchedException();
            }
            ScannerViewModel.ScannerEvents.ScannerCameraError scannerCameraError = (ScannerViewModel.ScannerEvents.ScannerCameraError) event;
            GetItemBySkuFragment.showErrorBanner$default(this, scannerCameraError.getTitle(), scannerCameraError.getDetail(), null, null, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.a
                public final Object invoke() {
                    return ScannerFragment.handleEvents$lambda$0(this.a);
                }
            }, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleEvents$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.navigateToManualEnterCode(true);
        return Unit.INSTANCE;
    }

    private final void handleScanResult(String code) {
        dismissPriceCheckerDialog();
        if (code == null || TextUtils.isEmpty(code)) {
            getListener().onScanError();
        } else {
            getListener().onScanSuccess(code);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleScreenState(ScannerViewModel.ScannerStates state) throws NoWhenBranchMatchedException {
        if (!(state instanceof ScannerViewModel.ScannerStates.SetUI)) {
            throw new NoWhenBranchMatchedException();
        }
        ScannerViewModel.ScannerStates.SetUI setUI = (ScannerViewModel.ScannerStates.SetUI) state;
        updateUI(setUI.getContentModel(), setUI.getAccessibilityModel());
    }

    private final void initBarcodeFormats() {
        List<String> supportedBarcodeFormats;
        com.google.zxing.a aVarValueOf;
        ScanAndGoInfo.Config scanAndGoConfiguration = getRepository().getScanAndGoConfiguration();
        ArrayList arrayList = null;
        if (scanAndGoConfiguration != null && (supportedBarcodeFormats = scanAndGoConfiguration.getSupportedBarcodeFormats()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = supportedBarcodeFormats.iterator();
            while (it.hasNext()) {
                try {
                    aVarValueOf = com.google.zxing.a.valueOf((String) it.next());
                } catch (IllegalArgumentException unused) {
                    aVarValueOf = null;
                }
                if (aVarValueOf != null) {
                    arrayList2.add(aVarValueOf);
                }
            }
            arrayList = arrayList2;
        }
        this.decodeFormats = arrayList;
    }

    private final void initCamera(SurfaceHolder surfaceHolder) {
        try {
            onBeginCameraView();
            getCameraManager().openDriver(surfaceHolder, getFramingRect());
            if (this.handler == null) {
                this.handler = new DecoderActivityHandler(this, this.decodeFormats, getCameraManager());
            }
            onStartCameraViewSuccess();
        } catch (IOException e) {
            getListener().onStartCameraViewError(e);
        } catch (RuntimeException e2) {
            getListener().onStartCameraViewError(e2);
        }
        FragmentScannerBinding fragmentScannerBinding = this.binding;
        if (fragmentScannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding = null;
        }
        ImageButton imageButton = fragmentScannerBinding.flashButton;
        Intrinsics.checkNotNullExpressionValue(imageButton, "flashButton");
        ViewExtensionsKt.makeVisibleElseGone(imageButton, getCameraManager().isFlashSupported());
    }

    private final void initObservers() {
        getLifecycle().a(getScannerViewModel());
        ScannerViewModel scannerViewModel = getScannerViewModel();
        scannerViewModel.getScannerEventsLiveData().removeObservers(getViewLifecycleOwner());
        scannerViewModel.getScannerEventsLiveData().observe(getViewLifecycleOwner(), new ScannerFragment$sam$androidx_lifecycle_Observer$0(new ScannerFragment$initObservers$1$1(this)));
        scannerViewModel.getScreenStateLiveData().removeObservers(getViewLifecycleOwner());
        scannerViewModel.getScreenStateLiveData().observe(getViewLifecycleOwner(), new ScannerFragment$sam$androidx_lifecycle_Observer$0(new ScannerFragment$initObservers$1$2(this)));
    }

    private final void initViews() {
        Window window;
        r activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE);
        }
        getHeaderManager().hideActionBarHeaderNoAnimation();
        FragmentScannerBinding fragmentScannerBinding = this.binding;
        FragmentScannerBinding fragmentScannerBinding2 = null;
        if (fragmentScannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding = null;
        }
        fragmentScannerBinding.flashButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.scanner.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerFragment.initViews$lambda$0(this.a, view);
            }
        });
        FragmentScannerBinding fragmentScannerBinding3 = this.binding;
        if (fragmentScannerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding3 = null;
        }
        fragmentScannerBinding3.linearManualEnterCode.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.scanner.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScannerFragment.navigateToManualEnterCode$default(this.a, false, 1, null);
            }
        });
        FragmentScannerBinding fragmentScannerBinding4 = this.binding;
        if (fragmentScannerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding4 = null;
        }
        TextView textView = fragmentScannerBinding4.closeButton;
        Intrinsics.checkNotNullExpressionValue(textView, "closeButton");
        ViewExtKt.u(textView, ScanAndGoConstantsKt.BUTTON_ROLE, (String) null, 2, (Object) null);
        FragmentScannerBinding fragmentScannerBinding5 = this.binding;
        if (fragmentScannerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScannerBinding2 = fragmentScannerBinding5;
        }
        fragmentScannerBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.scanner.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$0(ScannerFragment scannerFragment, View view) {
        scannerFragment.getScannerViewModel().toggleFlashState();
    }

    private final void navigateToManualEnterCode(boolean isFirstScreenOfScannerFlow) {
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.OPEN_MANUAL_SEARCH, null, null, null, null, 30, null);
        getNavigator().o(ManualEnterCodeFragment.INSTANCE.createNavigationEntry(isFirstScreenOfScannerFlow));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void navigateToManualEnterCode$default(ScannerFragment scannerFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        scannerFragment.navigateToManualEnterCode(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorGettingProductPrice$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.resumeScannerAndScanMode();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNoConnectionError$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.resumeScannerAndScanMode();
        return Unit.INSTANCE;
    }

    private final void openLoader(String text) {
        addLoaderFragment(text, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.b
            public final Object invoke() {
                return ScannerFragment.openLoader$lambda$0(this.a);
            }
        });
    }

    static /* synthetic */ void openLoader$default(ScannerFragment scannerFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        scannerFragment.openLoader(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openLoader$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.pauseScanner();
        scannerFragment.getScannerViewModel().pauseScanMode();
        return Unit.INSTANCE;
    }

    private final void pauseScanner() {
        DecoderActivityHandler decoderActivityHandler = this.handler;
        FragmentScannerBinding fragmentScannerBinding = null;
        if (decoderActivityHandler != null) {
            if (decoderActivityHandler != null) {
                decoderActivityHandler.quitSynchronously();
            }
            this.handler = null;
        }
        FragmentScannerBinding fragmentScannerBinding2 = this.binding;
        if (fragmentScannerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding2 = null;
        }
        if (fragmentScannerBinding2.previewView != null && !getScannerViewModel().getHasSurface()) {
            FragmentScannerBinding fragmentScannerBinding3 = this.binding;
            if (fragmentScannerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScannerBinding = fragmentScannerBinding3;
            }
            fragmentScannerBinding.previewView.getHolder().removeCallback(this);
        }
        getScannerViewModel().pauseScanMode();
    }

    private final void resumeScanner() {
        FragmentScannerBinding fragmentScannerBinding = this.binding;
        FragmentScannerBinding fragmentScannerBinding2 = null;
        if (fragmentScannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding = null;
        }
        if (fragmentScannerBinding.previewView != null) {
            if (getScannerViewModel().getHasSurface()) {
                FragmentScannerBinding fragmentScannerBinding3 = this.binding;
                if (fragmentScannerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentScannerBinding2 = fragmentScannerBinding3;
                }
                initCamera(fragmentScannerBinding2.previewView.getHolder());
                return;
            }
            FragmentScannerBinding fragmentScannerBinding4 = this.binding;
            if (fragmentScannerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentScannerBinding2 = fragmentScannerBinding4;
            }
            fragmentScannerBinding2.previewView.getHolder().addCallback(this);
        }
    }

    private final void resumeScannerAndScanMode() {
        resumeScanner();
        ScannerViewModel.resumeScanMode$default(getScannerViewModel(), false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScannerViewModel scannerViewModel_delegate$lambda$0(ScannerFragment scannerFragment) {
        return (ScannerViewModel) v1.d(scannerFragment, scannerFragment.getViewModelFactory()).a(ScannerViewModel.class);
    }

    private final void showErrorBannerScanner(String message, com.disney.wdpro.support.dialog.c.c hierarchy, Function0<Unit> onRetry) {
        removeLoaderFragment();
        Context context = getContext();
        showErrorBanner(context != null ? context.getString(R.string.empty_string) : null, message, hierarchy, onRetry, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.e
            public final Object invoke() {
                return ScannerFragment.showErrorBannerScanner$lambda$0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showErrorBannerScanner$default(ScannerFragment scannerFragment, String str, com.disney.wdpro.support.dialog.c.c cVar, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            cVar = com.disney.wdpro.support.dialog.c.c.SERVICE_ERROR;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        scannerFragment.showErrorBannerScanner(str, cVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showErrorBannerScanner$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.resumeScannerAndScanMode();
        return Unit.INSTANCE;
    }

    private final void showErrorLoadingProduct(String title, String barcode, String message) {
        removeLoaderFragment();
        GetItemBySkuFragment.showErrorBanner$default(this, title, message, null, null, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.c
            public final Object invoke() {
                return ScannerFragment.showErrorLoadingProduct$lambda$0(this.a);
            }
        }, 12, null);
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, null, title, message, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showErrorLoadingProduct$lambda$0(ScannerFragment scannerFragment) {
        scannerFragment.resumeScannerAndScanMode();
        return Unit.INSTANCE;
    }

    private final void updateUI(ScannerContentModel contentModel, GetItemBySkuAccessibilityModel accessibilityModel) {
        FragmentScannerBinding fragmentScannerBinding = this.binding;
        FragmentScannerBinding fragmentScannerBinding2 = null;
        if (fragmentScannerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding = null;
        }
        TextView textView = fragmentScannerBinding.scannerTitle;
        textView.setText(contentModel.getTitleHeader());
        textView.setContentDescription(contentModel.getTitleHeader());
        Intrinsics.checkNotNull(textView);
        String string = getString(R.string.scanngo_accessibility_heading);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ViewExtKt.u(textView, string, (String) null, 2, (Object) null);
        FragmentScannerBinding fragmentScannerBinding3 = this.binding;
        if (fragmentScannerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding3 = null;
        }
        fragmentScannerBinding3.textManualEnterCode.setText(contentModel.getTypeBarcode());
        FragmentScannerBinding fragmentScannerBinding4 = this.binding;
        if (fragmentScannerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding4 = null;
        }
        LinearLayout linearLayout = fragmentScannerBinding4.linearManualEnterCode;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "linearManualEnterCode");
        ViewExtKt.u(linearLayout, ScanAndGoConstantsKt.BUTTON_ROLE, (String) null, 2, (Object) null);
        FragmentScannerBinding fragmentScannerBinding5 = this.binding;
        if (fragmentScannerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBinding5 = null;
        }
        fragmentScannerBinding5.linearManualEnterCode.setContentDescription(contentModel.getTypeBarcode());
        FragmentScannerBinding fragmentScannerBinding6 = this.binding;
        if (fragmentScannerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentScannerBinding2 = fragmentScannerBinding6;
        }
        TextView textView2 = fragmentScannerBinding2.closeButton;
        Intrinsics.checkNotNullExpressionValue(textView2, "closeButton");
        ViewExtensionsKt.makeVisibleElseGone(textView2, contentModel.getShowDismissIcon());
        updateBubbleNumberOfItems(new GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems(contentModel.getBubbleNumberOfItems(), accessibilityModel.getNumberOfItemsItemsInBag(), accessibilityModel.getRoleForBagIcon()));
    }

    private final Bundle validateUIConfigurationParameters(Bundle bundle) {
        if (bundle != null && bundle.containsKey(WIDTH_KEY) && bundle.containsKey(HEIGHT_KEY) && bundle.containsKey(LEFT_COORDINATE_KEY) && bundle.containsKey(TOP_COORDINATE_KEY)) {
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        View view = this.root;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view = null;
        }
        bundle2.putInt(WIDTH_KEY, view.getWidth());
        View view3 = this.root;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            view2 = view3;
        }
        bundle2.putInt(HEIGHT_KEY, view2.getHeight());
        bundle2.putInt(TOP_COORDINATE_KEY, 0);
        bundle2.putInt(LEFT_COORDINATE_KEY, 0);
        return bundle;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void addItemToMMCCart(@NotNull String barcode, @NotNull String facilityId, @Nullable StoreSettings storeSettings, boolean isPriceCheck) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        pauseScanner();
        removeLoaderFragment();
        getCameraManager().closeDriver();
        super.addItemToMMCCart(barcode, facilityId, storeSettings, isPriceCheck);
    }

    @Override // com.disney.wdpro.sag.scanner.decoder.DecoderActivity
    @NotNull
    public CameraManager cameraManager() {
        return getCameraManager();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    @Nullable
    public ComposeView getBagBubbleComposeView() {
        View view = getView();
        if (view != null) {
            return view.findViewById(R.id.bagButtonIconCompose);
        }
        return null;
    }

    @NotNull
    public final CameraManager getCameraManager() {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager != null) {
            return cameraManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
        return null;
    }

    @NotNull
    public final ScanAndGoCopyProvider getCopyProvider() {
        ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
        if (scanAndGoCopyProvider != null) {
            return scanAndGoCopyProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("copyProvider");
        return null;
    }

    @NotNull
    public final ScanAndGoCrashHelper getCrashHelper() {
        ScanAndGoCrashHelper scanAndGoCrashHelper = this.crashHelper;
        if (scanAndGoCrashHelper != null) {
            return scanAndGoCrashHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @NotNull
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return (FullScreenLoaderDialogFragment) this.fullScreenLoader.getValue();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    @NotNull
    public GetItemBySkuParentViewModel getGetItemBySkuParentViewModel() {
        return getScannerViewModel();
    }

    @Override // com.disney.wdpro.sag.scanner.decoder.DecoderActivity
    @Nullable
    public Handler getHandler() {
        return this.handler;
    }

    @NotNull
    public final ScannerListener getListener() {
        ScannerListener scannerListener = this.listener;
        if (scannerListener != null) {
            return scannerListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    @NotNull
    public final ScanAndGoRepository getRepository() {
        ScanAndGoRepository scanAndGoRepository = this.repository;
        if (scanAndGoRepository != null) {
            return scanAndGoRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<ScannerViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<ScannerViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.sag.scanner.decoder.DecoderActivity
    public void handleDecode(@Nullable com.google.zxing.r rawResult, @Nullable Bitmap barcode) {
        if (getScannerViewModel().getScanMode() != ScannerViewModel.ScannerMode.SuspendedScanMode) {
            handleScanResult(rawResult != null ? rawResult.f() : null);
        }
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void inject() {
        getScanAndGoComponent().getScannerSubComponentBuilder().scanModule(new ScannerModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.sag.common.OnBackButtonPressedListener
    public void onBackPressed() {
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.EXIT_SCANNER, null, null, null, null, 30, null);
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onBeginCameraView() {
        getScannerViewModel().onScannerCameraViewBegin();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentScannerBinding fragmentScannerBindingInflate = FragmentScannerBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentScannerBindingInflate, "inflate(...)");
        this.binding = fragmentScannerBindingInflate;
        if (fragmentScannerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentScannerBindingInflate = null;
        }
        ConstraintLayout root = fragmentScannerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.root = root;
        if (root != null) {
            return root;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onDestroy() {
        getCameraManager().closeDriver();
        super.onDestroy();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onErrorGettingProductPrice(@Nullable String title, @NotNull String message, @Nullable String barcode) {
        Intrinsics.checkNotNullParameter(message, "message");
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, null, title, message, 4, null);
        GetItemBySkuFragment.showErrorBanner$default(this, title, message, null, null, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.d
            public final Object invoke() {
                return ScannerFragment.onErrorGettingProductPrice$lambda$0(this.a);
            }
        }, 12, null);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onErrorLoadingProduct(@NotNull String title, @NotNull String sku, @NotNull String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        Intrinsics.checkNotNullParameter(message, "message");
        removeLoaderFragment();
        showErrorLoadingProduct(title, sku, message);
        ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_SCAN_SKU_LOOK_UP_FAILED, sku, null, 4, null);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onLoadingDataState(@Nullable String copy) {
        openLoader(copy);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onNoConnectionError(@NotNull String title, @NotNull String message, @Nullable String barcode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        removeLoaderFragment();
        GetItemBySkuFragment.showErrorBanner$default(this, title, message, null, null, new Function0() { // from class: com.disney.wdpro.sag.scanner.view.f
            public final Object invoke() {
                return ScannerFragment.onNoConnectionError$lambda$0(this.a);
            }
        }, 12, null);
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, null, title, message, 4, null);
        ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_SCAN_OTHER, null, ERROR_DETAIL_NO_INTERNET_CONECTION, 2, null);
    }

    public void onPause() {
        super.onPause();
        pauseScanner();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onPriceCheckedSuccessfully(@NotNull BagItem product, boolean showAddToBagCTA, boolean isPriceCheckerFlow) {
        Intrinsics.checkNotNullParameter(product, "product");
        resumeScanner();
        removeLoaderFragment();
        showPriceCheckerDialog(product, showAddToBagCTA, isPriceCheckerFlow);
        ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_SUCCESSFUL, product.getSku(), null, null, null, 28, null);
        getScannerViewModel().resumeScanMode(true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onProductRestrictions(@NotNull GetItemBySkuParentViewModel.ProductRestrictions restrictions, @NotNull String message, @NotNull String barcode) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(restrictions, "restrictions");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        int i = WhenMappings.$EnumSwitchMapping$0[restrictions.ordinal()];
        if (i == 1) {
            showErrorBannerScanner$default(this, message, null, null, 6, null);
            ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, null, null, message, 12, null);
            ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_SCAN_OTHER, null, ERROR_DETAIL_ALCOHOL_OR_TABACO_PRODUCT, 2, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            showErrorBannerScanner$default(this, message, null, null, 6, null);
            ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_ERROR, barcode, null, null, message, 12, null);
            ScanAndGoCrashHelper.recordScannerError$default(getCrashHelper(), ScanAndGoCrashHelperErrorDesc.SCANNER_SCAN_OTHER, null, ERROR_DETAIL_MAX_QUANTITY, 2, null);
        }
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onResume() {
        super.onResume();
        resumeScannerAndScanMode();
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onScanError() {
        getScannerViewModel().onScannerCameraError();
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onScanSuccess(@Nullable String code) {
        if (code != null) {
            getScannerViewModel().getItemBySku(code);
        }
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onScanTimeOut() {
        getScannerViewModel().onScannerCameraError();
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onStartCameraViewError(@Nullable Throwable throwable) {
        getScannerViewModel().onScannerCameraViewError(throwable);
    }

    @Override // com.disney.wdpro.sag.scanner.view.ScannerListener
    public void onStartCameraViewSuccess() {
        getScannerViewModel().onScannerCameraViewSuccess();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initBarcodeFormats();
        checkCameraPermission();
        initViews();
        initObservers();
        Bundle arguments = getArguments();
        getScannerViewModel().start(arguments != null ? Long.valueOf(arguments.getLong(ARG_COOLDOWN_IN_MILLIS)) : null);
    }

    public final void setCameraManager(@NotNull CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "<set-?>");
        this.cameraManager = cameraManager;
    }

    public final void setCopyProvider(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "<set-?>");
        this.copyProvider = scanAndGoCopyProvider;
    }

    public final void setCrashHelper(@NotNull ScanAndGoCrashHelper scanAndGoCrashHelper) {
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "<set-?>");
        this.crashHelper = scanAndGoCrashHelper;
    }

    public final void setListener(@NotNull ScannerListener scannerListener) {
        Intrinsics.checkNotNullParameter(scannerListener, "<set-?>");
        this.listener = scannerListener;
    }

    public final void setRepository(@NotNull ScanAndGoRepository scanAndGoRepository) {
        Intrinsics.checkNotNullParameter(scanAndGoRepository, "<set-?>");
        this.repository = scanAndGoRepository;
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void setResultForRefreshing() {
        getScannerViewModel().recordGoToShoppingBag();
        super.setResultForRefreshing();
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void setResultToActivity(@Nullable CartSession cartSession, boolean refreshCartWhenReturn) {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartItemWithDiscounts cartItemWithDiscounts;
        pauseScanner();
        removeLoaderFragment();
        if (cartSession != null && (cart = cartSession.getCart()) != null && (cartItems = cart.getCartItems()) != null && (cartItemWithDiscounts = (CartItemWithDiscounts) CollectionsKt.firstOrNull(cartItems)) != null) {
            ScannerViewModel.handleAnalytics$default(getScannerViewModel(), ScannerViewModel.AnalyticsStatesAndActions.SCANNED_SUCCESSFUL, cartItemWithDiscounts.getSku(), null, null, null, 28, null);
        }
        super.setResultToActivity(cartSession, refreshCartWhenReturn);
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<ScannerViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getScannerViewModel().getHasSurface()) {
            return;
        }
        getScannerViewModel().setHasSurface(true);
        initCamera(holder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        getScannerViewModel().setHasSurface(false);
    }

    @Override // com.disney.wdpro.sag.base.GetItemBySkuFragment
    public void updateBubbleNumberOfItems(@NotNull GetItemBySkuParentViewModel.GetItemBySkuEvents.UpdateNumberOfItems event) {
        Intrinsics.checkNotNullParameter(event, "event");
        removeLoaderFragment();
        resumeScannerAndScanMode();
        super.updateBubbleNumberOfItems(event);
    }
}
